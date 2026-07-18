package com.example.ui.screens

import android.widget.Toast
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.Booking
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.PureWhite
import com.example.ui.theme.RadiantRed
import com.example.ui.theme.SoftGray
import com.example.ui.viewmodel.BookingViewModel
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun AdminLoginScreen(
    viewModel: BookingViewModel,
    onLoginSuccess: () -> Unit
) {
    val context = LocalContext.current
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var loginError by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .blueGlowBackground(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(72.dp)
                    .clip(RoundedCornerShape(36.dp))
                    .background(ElectricBlue.copy(alpha = 0.15f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.AdminPanelSettings, contentDescription = null, tint = ElectricBlue, modifier = Modifier.size(44.dp))
            }

            Text(
                text = "Secure Admin Portal",
                color = PureWhite,
                fontSize = 22.sp,
                fontWeight = FontWeight.ExtraBold
            )
            Text(
                text = "Enter credentials to access MANGALMURTI bookings",
                color = SoftGray,
                fontSize = 12.sp,
                textAlign = TextAlign.Center
            )

            GlassCard(modifier = Modifier.fillMaxWidth()) {
                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = username,
                    onValueChange = { username = it; loginError = false },
                    label = { Text("Username") },
                    isError = loginError,
                    modifier = Modifier.fillMaxWidth().testTag("admin_username_input"),
                    colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = ElectricBlue),
                    shape = RoundedCornerShape(12.dp)
                )

                Spacer(modifier = Modifier.height(10.dp))

                OutlinedTextField(
                    value = password,
                    onValueChange = { password = it; loginError = false },
                    label = { Text("Password") },
                    visualTransformation = PasswordVisualTransformation(),
                    isError = loginError,
                    modifier = Modifier.fillMaxWidth().testTag("admin_password_input"),
                    colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = ElectricBlue),
                    shape = RoundedCornerShape(12.dp),
                    supportingText = {
                        if (loginError) {
                            Text("Invalid username or password", color = RadiantRed)
                        } else {
                            Text("Use default: admin / admin123", color = SoftGray)
                        }
                    }
                )

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = {
                        if (viewModel.loginAdmin(username, password)) {
                            Toast.makeText(context, "Welcome back, Admin!", Toast.LENGTH_SHORT).show()
                            onLoginSuccess()
                        } else {
                            loginError = true
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = RadiantRed),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                        .testTag("admin_login_submit_button"),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("Secure Login", color = PureWhite, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                }
            }
        }
    }
}

@Composable
fun AdminDashboardScreen(
    viewModel: BookingViewModel,
    onLogout: () -> Unit
) {
    val context = LocalContext.current
    val stats by viewModel.stats.collectAsState()
    val bookingsList by viewModel.filteredBookings.collectAsState()
    val searchQuery by viewModel.searchQuery.collectAsState()

    var selectedBookingForDetail by remember { mutableStateOf<Booking?>(null) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .blueGlowBackground()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = 80.dp)
        ) {
            // Dashboard Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("Admin Console", color = PureWhite, fontSize = 22.sp, fontWeight = FontWeight.ExtraBold)
                    Text("Real-time AC booking pipeline", color = SoftGray, fontSize = 12.sp)
                }
                IconButton(
                    onClick = {
                        viewModel.logoutAdmin()
                        onLogout()
                    },
                    modifier = Modifier.testTag("admin_logout_button")
                ) {
                    Icon(Icons.Default.Logout, contentDescription = "Logout", tint = RadiantRed)
                }
            }

            // Stat Cards Row Grid
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    AdminStatCard(title = "Total Bookings", count = stats.total, color = ElectricBlue, modifier = Modifier.weight(1f))
                    AdminStatCard(title = "Today's", count = stats.today, color = Color(0xFFFFCC00), modifier = Modifier.weight(1f))
                    AdminStatCard(title = "Pending", count = stats.pending, color = Color(0xFFE28743), modifier = Modifier.weight(1f))
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    AdminStatCard(title = "Accepted", count = stats.accepted, color = Color(0xFF3498DB), modifier = Modifier.weight(1f))
                    AdminStatCard(title = "Completed", count = stats.completed, color = Color(0xFF2ECC71), modifier = Modifier.weight(1f))
                    AdminStatCard(title = "Cancelled", count = stats.cancelled, color = RadiantRed, modifier = Modifier.weight(1f))
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Search Bar
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { viewModel.updateSearchQuery(it) },
                label = { Text("Search customer, phone, brand...") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = SoftGray) },
                trailingIcon = {
                    if (searchQuery.isNotEmpty()) {
                        IconButton(onClick = { viewModel.updateSearchQuery("") }) {
                            Icon(Icons.Default.Clear, contentDescription = "Clear", tint = SoftGray)
                        }
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .testTag("admin_search_bar"),
                colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = ElectricBlue),
                shape = RoundedCornerShape(12.dp)
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Bookings List Section
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("All Bookings (${bookingsList.size})", color = PureWhite, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                Text("Tap card to manage details", color = SoftGray, fontSize = 11.sp)
            }

            if (bookingsList.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .padding(16.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
                        Icon(Icons.Default.FilterListOff, contentDescription = null, tint = SoftGray, modifier = Modifier.size(48.dp))
                        Spacer(modifier = Modifier.height(12.dp))
                        Text("No matching bookings found.", color = SoftGray, fontSize = 14.sp)
                    }
                }
            } else {
                LazyColumn(
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 4.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    items(bookingsList, key = { it.id }) { booking ->
                        BookingAdminCard(
                            booking = booking,
                            onCardClick = { selectedBookingForDetail = booking },
                            onCall = { viewModel.callCustomer(context, booking.mobileNumber) },
                            onEmail = { viewModel.emailCustomer(context, booking) },
                            onStatusChange = { newStatus -> viewModel.updateBookingStatus(booking.id, newStatus) },
                            onDelete = { viewModel.deleteBooking(booking.id) }
                        )
                    }
                }
            }
        }
    }

    // Detail & Status update Modal dialog
    if (selectedBookingForDetail != null) {
        val booking = selectedBookingForDetail!!
        AlertDialog(
            onDismissRequest = { selectedBookingForDetail = null },
            title = {
                Text(
                    text = "Customer Booking Sheet",
                    color = PureWhite,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 18.sp
                )
            },
            text = {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    DetailRow(label = "Customer Name", value = booking.customerName)
                    DetailRow(label = "Mobile Phone", value = booking.mobileNumber)
                    DetailRow(label = "Email Address", value = booking.emailAddress.ifEmpty { "N/A" })
                    DetailRow(label = "Complete Address", value = booking.completeAddress)
                    DetailRow(label = "Landmark", value = booking.landmark)
                    DetailRow(label = "City / Pincode", value = "${booking.city} - ${booking.pinCode}")
                    DetailRow(label = "AC Setup", value = "${booking.acType} (${booking.acBrand})")
                    DetailRow(label = "Service Required", value = booking.serviceRequired)
                    DetailRow(label = "Issue Decription", value = booking.problemDescription)
                    DetailRow(label = "Date & Time", value = "${booking.preferredDate} at ${booking.preferredTime}")
                    DetailRow(label = "Current Status", value = booking.status)
                    DetailRow(
                        label = "Booking Time",
                        value = SimpleDateFormat("dd-MM-yyyy hh:mm a", Locale.getDefault()).format(Date(booking.bookingTimestamp))
                    )
                    
                    if (booking.photoUri != null) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(Color.Black, RoundedCornerShape(8.dp))
                                .padding(8.dp)
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                Icon(Icons.Default.Photo, contentDescription = null, tint = ElectricBlue)
                                Text("AC Fault Photo Attached", color = PureWhite, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                    }

                    Divider(color = SoftGray.copy(alpha = 0.2f), modifier = Modifier.padding(vertical = 4.dp))

                    Text("Update Flow Status:", color = ElectricBlue, fontWeight = FontWeight.Bold, fontSize = 13.sp)

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        StatusFlowButton(label = "Accept", targetStatus = "Accepted", booking = booking, viewModel = viewModel, onUpdate = { selectedBookingForDetail = it })
                        StatusFlowButton(label = "Assign Tech", targetStatus = "Technician Assigned", booking = booking, viewModel = viewModel, onUpdate = { selectedBookingForDetail = it })
                        StatusFlowButton(label = "Complete", targetStatus = "Completed", booking = booking, viewModel = viewModel, onUpdate = { selectedBookingForDetail = it })
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        StatusFlowButton(label = "Cancel", targetStatus = "Cancelled", booking = booking, viewModel = viewModel, onUpdate = { selectedBookingForDetail = it })
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = { selectedBookingForDetail = null },
                    colors = ButtonDefaults.buttonColors(containerColor = ElectricBlue)
                ) {
                    Text("Done", color = Color.Black, fontWeight = FontWeight.Bold)
                }
            },
            containerColor = Color(0xFF131317),
            shape = RoundedCornerShape(16.dp)
        )
    }
}

@Composable
fun StatusFlowButton(
    label: String,
    targetStatus: String,
    booking: Booking,
    viewModel: BookingViewModel,
    onUpdate: (Booking) -> Unit
) {
    Button(
        onClick = {
            viewModel.updateBookingStatus(booking.id, targetStatus)
            onUpdate(booking.copy(status = targetStatus))
        },
        colors = ButtonDefaults.buttonColors(
            containerColor = if (booking.status == targetStatus) ElectricBlue else Color(0xFF1E1E24)
        ),
        shape = RoundedCornerShape(6.dp),
        modifier = Modifier.height(36.dp),
        contentPadding = PaddingValues(horizontal = 8.dp)
    ) {
        Text(
            text = label,
            fontSize = 11.sp,
            color = if (booking.status == targetStatus) Color.Black else PureWhite,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun DetailRow(label: String, value: String) {
    Column {
        Text(label, color = SoftGray, fontSize = 10.sp)
        Text(value, color = PureWhite, fontSize = 13.sp, fontWeight = FontWeight.Medium)
    }
}

@Composable
fun AdminStatCard(title: String, count: Int, color: Color, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF111114))
    ) {
        Column(
            modifier = Modifier.padding(10.dp),
            horizontalAlignment = Alignment.Start
        ) {
            Text(title, color = SoftGray, fontSize = 10.sp)
            Spacer(modifier = Modifier.height(2.dp))
            Text(count.toString(), color = color, fontSize = 18.sp, fontWeight = FontWeight.ExtraBold)
        }
    }
}

@Composable
fun BookingAdminCard(
    booking: Booking,
    onCardClick: () -> Unit,
    onCall: () -> Unit,
    onEmail: () -> Unit,
    onStatusChange: (String) -> Unit,
    onDelete: () -> Unit
) {
    val statusColor = when (booking.status.lowercase()) {
        "pending" -> Color(0xFFE28743)
        "accepted" -> Color(0xFF3498DB)
        "technician assigned" -> Color(0xFF9B59B6)
        "completed" -> Color(0xFF2ECC71)
        else -> RadiantRed
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onCardClick() },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF15151A)),
        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.05f))
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column {
                    Text(booking.customerName, color = PureWhite, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                    Text(booking.serviceRequired, color = ElectricBlue, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                }

                Box(
                    modifier = Modifier
                        .background(statusColor.copy(alpha = 0.15f), RoundedCornerShape(4.dp))
                        .padding(horizontal = 8.dp, vertical = 2.dp)
                ) {
                    Text(booking.status, color = statusColor, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text("Address: ${booking.completeAddress}", color = SoftGray, fontSize = 11.sp)
            Text("Date: ${booking.preferredDate} at ${booking.preferredTime}", color = SoftGray, fontSize = 11.sp)

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    // Call Direct
                    IconButton(
                        onClick = onCall,
                        modifier = Modifier
                            .size(36.dp)
                            .background(Color(0xFF1E1E24), RoundedCornerShape(6.dp))
                    ) {
                        Icon(Icons.Default.Phone, contentDescription = null, tint = ElectricBlue, modifier = Modifier.size(16.dp))
                    }

                    // Email Direct
                    IconButton(
                        onClick = onEmail,
                        modifier = Modifier
                            .size(36.dp)
                            .background(Color(0xFF1E1E24), RoundedCornerShape(6.dp))
                    ) {
                        Icon(Icons.Default.Email, contentDescription = null, tint = ElectricBlue, modifier = Modifier.size(16.dp))
                    }
                }

                // Delete Button
                IconButton(
                    onClick = onDelete,
                    modifier = Modifier
                        .size(36.dp)
                        .background(RadiantRed.copy(alpha = 0.15f), RoundedCornerShape(6.dp))
                        .testTag("booking_delete_button")
                ) {
                    Icon(Icons.Default.Delete, contentDescription = "Delete", tint = RadiantRed, modifier = Modifier.size(16.dp))
                }
            }
        }
    }
}
