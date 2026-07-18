package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.io.Serializable

@Entity(tableName = "bookings")
data class Booking(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val customerName: String,
    val mobileNumber: String,
    val emailAddress: String,
    val completeAddress: String,
    val landmark: String,
    val city: String,
    val pinCode: String,
    val acType: String, // Split / Window
    val acBrand: String, // LG, Voltas, Daikin, etc.
    val serviceRequired: String, // AC Installation, Gas Filling, AC Servicing, AMC, AC Shifting, Commercial AC Service, AC Repair
    val problemDescription: String,
    val preferredDate: String,
    val preferredTime: String,
    val photoUri: String? = null,
    val status: String = "Pending", // Pending, Accepted, Technician Assigned, Completed, Cancelled
    val bookingTimestamp: Long = System.currentTimeMillis()
) : Serializable
