package com.example.data

import kotlinx.coroutines.flow.Flow

class BookingRepository(private val bookingDao: BookingDao) {
    val allBookings: Flow<List<Booking>> = bookingDao.getAllBookings()

    fun getBookingById(id: Int): Flow<Booking?> = bookingDao.getBookingById(id)

    suspend fun insert(booking: Booking): Long = bookingDao.insertBooking(booking)

    suspend fun update(booking: Booking) = bookingDao.updateBooking(booking)

    suspend fun delete(booking: Booking) = bookingDao.deleteBooking(booking)

    suspend fun deleteById(id: Int) = bookingDao.deleteBookingById(id)
}
