package com.example.ui.viewmodel

import android.app.Application
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.Booking
import com.example.data.BookingDatabase
import com.example.data.BookingRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

class BookingViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: BookingRepository
    
    // Admin login states
    private val _isAdminLoggedIn = MutableStateFlow(false)
    val isAdminLoggedIn: StateFlow<Boolean> = _isAdminLoggedIn.asStateFlow()

    // Search and filter query
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    init {
        val database = BookingDatabase.getDatabase(application)
        repository = BookingRepository(database.bookingDao())
    }

    // All bookings from DB
    val bookings: StateFlow<List<Booking>> = repository.allBookings
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    // Filtered bookings
    val filteredBookings: StateFlow<List<Booking>> = combine(bookings, searchQuery) { list, query ->
        if (query.isEmpty()) {
            list
        } else {
            list.filter {
                it.customerName.contains(query, ignoreCase = true) ||
                it.mobileNumber.contains(query, ignoreCase = true) ||
                it.acBrand.contains(query, ignoreCase = true) ||
                it.serviceRequired.contains(query, ignoreCase = true) ||
                it.completeAddress.contains(query, ignoreCase = true)
            }
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    // Dashboard Statistics
    val stats: StateFlow<BookingStats> = bookings.map { list ->
        val total = list.size
        val todayStart = getStartOfToday().timeInMillis
        val todayCount = list.count { it.bookingTimestamp >= todayStart }
        val pending = list.count { it.status.equals("Pending", ignoreCase = true) }
        val accepted = list.count { it.status.equals("Accepted", ignoreCase = true) }
        val completed = list.count { it.status.equals("Completed", ignoreCase = true) }
        val cancelled = list.count { it.status.equals("Cancelled", ignoreCase = true) }

        BookingStats(
            total = total,
            today = todayCount,
            pending = pending,
            accepted = accepted,
            completed = completed,
            cancelled = cancelled
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = BookingStats()
    )

    fun loginAdmin(username: String, password: String): Boolean {
        // Simple secure hardcoded check
        val success = username.trim().equals("admin", ignoreCase = true) && password == "admin123"
        _isAdminLoggedIn.value = success
        return success
    }

    fun logoutAdmin() {
        _isAdminLoggedIn.value = false
    }

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun addBooking(booking: Booking, onComplete: (Long) -> Unit) {
        viewModelScope.launch {
            val id = repository.insert(booking)
            onComplete(id)
        }
    }

    fun updateBookingStatus(bookingId: Int, newStatus: String) {
        viewModelScope.launch {
            val list = bookings.value
            val bookingToUpdate = list.find { it.id == bookingId }
            if (bookingToUpdate != null) {
                repository.update(bookingToUpdate.copy(status = newStatus))
            }
        }
    }

    fun deleteBooking(bookingId: Int) {
        viewModelScope.launch {
            repository.deleteById(bookingId)
        }
    }

    // Helper functions for action intents
    fun callCustomer(context: Context, phone: String) {
        try {
            val intent = Intent(Intent.ACTION_DIAL).apply {
                data = Uri.parse("tel:$phone")
            }
            context.startActivity(intent)
        } catch (e: Exception) {
            Toast.makeText(context, "Cannot launch phone dialer", Toast.LENGTH_SHORT).show()
        }
    }

    fun emailCustomer(context: Context, booking: Booking) {
        try {
            val subject = Uri.encode("✅ Booking Confirmed – MANGALMURTI AIRCON")
            val body = Uri.encode(
                "Dear ${booking.customerName},\n\n" +
                "Thank you for booking with MANGALMURTI AIRCON.\n\n" +
                "Your booking details:\n" +
                "Service: ${booking.serviceRequired}\n" +
                "AC Type: ${booking.acType} (${booking.acBrand})\n" +
                "Appointment: ${booking.preferredDate} at ${booking.preferredTime}\n\n" +
                "Your booking status has been updated to: ${booking.status}.\n" +
                "Our team will contact you shortly to confirm your appointment.\n\n" +
                "Regards,\n" +
                "MANGALMURTI AIRCON\n" +
                "Phone: +91 9137145136\n" +
                "Email: mangalmurtiaircon@gmail.com"
            )
            val intent = Intent(Intent.ACTION_SENDTO).apply {
                data = Uri.parse("mailto:${booking.emailAddress}?subject=$subject&body=$body")
            }
            context.startActivity(intent)
        } catch (e: Exception) {
            Toast.makeText(context, "Cannot launch email app", Toast.LENGTH_SHORT).show()
        }
    }

    fun openWhatsApp(context: Context, phone: String = "+919137145136", text: String = "Hello Mangalmurti Aircon, I need AC assistance.") {
        try {
            val url = "https://api.whatsapp.com/send?phone=${phone.replace("+", "")}&text=${Uri.encode(text)}"
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
            context.startActivity(intent)
        } catch (e: Exception) {
            Toast.makeText(context, "WhatsApp is not installed", Toast.LENGTH_SHORT).show()
        }
    }

    fun sendBookingEmailToOwner(context: Context, booking: Booking) {
        try {
            val bookingTime = SimpleDateFormat("dd-MM-yyyy hh:mm a", Locale.getDefault()).format(Date(booking.bookingTimestamp))
            val subject = Uri.encode("🔔 New AC Service Booking – MANGALMURTI AIRCON")
            val body = Uri.encode(
                "Customer Name: ${booking.customerName}\n" +
                "Mobile Number: ${booking.mobileNumber}\n" +
                "Email: ${booking.emailAddress}\n" +
                "Address: ${booking.completeAddress}\n" +
                "Landmark: ${booking.landmark}\n" +
                "City: ${booking.city}\n" +
                "PIN Code: ${booking.pinCode}\n" +
                "AC Type: ${booking.acType}\n" +
                "AC Brand: ${booking.acBrand}\n" +
                "Service Required: ${booking.serviceRequired}\n" +
                "Problem Description: ${booking.problemDescription}\n" +
                "Preferred Date: ${booking.preferredDate}\n" +
                "Preferred Time: ${booking.preferredTime}\n" +
                "Booking Date & Time: $bookingTime\n" +
                "Status: ${booking.status}"
            )
            val intent = Intent(Intent.ACTION_SENDTO).apply {
                data = Uri.parse("mailto:mangalmurtiaircon@gmail.com?subject=$subject&body=$body")
            }
            context.startActivity(intent)
        } catch (e: Exception) {
            Toast.makeText(context, "Cannot launch mail app to notify owner", Toast.LENGTH_SHORT).show()
        }
    }

    private fun getStartOfToday(): Calendar {
        val cal = Calendar.getInstance()
        cal.set(Calendar.HOUR_OF_DAY, 0)
        cal.set(Calendar.MINUTE, 0)
        cal.set(Calendar.SECOND, 0)
        cal.set(Calendar.MILLISECOND, 0)
        return cal
    }
}

data class BookingStats(
    val total: Int = 0,
    val today: Int = 0,
    val pending: Int = 0,
    val accepted: Int = 0,
    val completed: Int = 0,
    val cancelled: Int = 0
)
