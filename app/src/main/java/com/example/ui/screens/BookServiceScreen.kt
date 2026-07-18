package com.example.ui.screens

import android.widget.Toast
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookServiceScreen(
    viewModel: BookingViewModel,
    initialService: String = "AC Repair",
    onBookingSuccess: () -> Unit
) {
    val context = LocalContext.current
    val scrollState = rememberScrollState()

    // Form inputs state
    var customerName by remember { mutableStateOf("") }
    var mobileNumber by remember { mutableStateOf("") }
    var emailAddress by remember { mutableStateOf("") }
    var completeAddress by remember { mutableStateOf("") }
    var landmark by remember { mutableStateOf("") }
    var city by remember { mutableStateOf("Dombivli") }
    var pinCode by remember { mutableStateOf("") }
    
    var acType by remember { mutableStateOf("Split AC") }
    var acBrand by remember { mutableStateOf("LG") }
    var serviceRequired by remember { mutableStateOf(initialService) }
    var problemDescription by remember { mutableStateOf("") }
    
    var preferredDate by remember { mutableStateOf("") }
    var preferredTime by remember { mutableStateOf("") }
    var photoUriString by remember { mutableStateOf<String?>(null) }

    // Validation Errors
    var errors by remember { mutableStateOf(mapOf<String, String>()) }

    // Dropdown expanded states
    var acTypeExpanded by remember { mutableStateOf(false) }
    var acBrandExpanded by remember { mutableStateOf(false) }
    var serviceExpanded by remember { mutableStateOf(false) }

    // Dialog showing saved details
    var showSuccessDialog by remember { mutableStateOf(false) }
    var savedBooking by remember { mutableStateOf<Booking?>(null) }

    val acTypes = listOf("Split AC", "Window AC", "Cassette AC", "Tower AC", "Multi-Split AC")
    val acBrands = listOf("LG", "Voltas", "Daikin", "Samsung", "O General", "Carrier", "Panasonic", "Blue Star", "Hitachi", "Other")
    val services = listOf("AC Installation", "Split AC Service", "Window AC Service", "AC Repair", "Gas Filling", "AMC Plan", "AC Shifting", "Commercial AC Service", "AC Servicing")

    // Simple validation
    fun validate(): Boolean {
        val tempErrors = mutableMapOf<String, String>()
        if (customerName.trim().isEmpty()) tempErrors["name"] = "Name is required"
        if (mobileNumber.trim().length < 10) tempErrors["mobile"] = "Enter valid 10-digit number"
        if (completeAddress.trim().isEmpty()) tempErrors["address"] = "Address is required"
        if (landmark.trim().isEmpty()) tempErrors["landmark"] = "Landmark is required"
        if (city.trim().isEmpty()) tempErrors["city"] = "City is required"
        if (pinCode.trim().length != 6) tempErrors["pincode"] = "Enter valid 6-digit PIN code"
        if (problemDescription.trim().isEmpty()) tempErrors["problem"] = "Please describe the problem"
        if (preferredDate.trim().isEmpty()) tempErrors["date"] = "Preferred date is required"
        if (preferredTime.trim().isEmpty()) tempErrors["time"] = "Preferred time is required"

        errors = tempErrors
        return tempErrors.isEmpty()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .blueGlowBackground()
            .verticalScroll(scrollState)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
                .padding(bottom = 90.dp)
        ) {
            Text(
                text = "Book AC Service",
                color = PureWhite,
                fontSize = 24.sp,
                fontWeight = FontWeight.ExtraBold
            )
            Text(
                text = "Complete the form below for fast doorstep assistance",
                color = SoftGray,
                fontSize = 12.sp
            )
            Spacer(modifier = Modifier.height(16.dp))

            GlassCard(modifier = Modifier.fillMaxWidth()) {
                Text("Contact Information", color = ElectricBlue, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                Spacer(modifier = Modifier.height(12.dp))

                // Customer Name
                OutlinedTextField(
                    value = customerName,
                    onValueChange = { customerName = it; errors = errors - "name" },
                    label = { Text("Customer Name *") },
                    isError = errors.containsKey("name"),
                    supportingText = { errors["name"]?.let { Text(it, color = RadiantRed) } },
                    modifier = Modifier.fillMaxWidth().testTag("input_customer_name"),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = ElectricBlue,
                        unfocusedBorderColor = SoftGray.copy(alpha = 0.5f)
                    ),
                    shape = RoundedCornerShape(12.dp)
                )

                // Mobile Number
                OutlinedTextField(
                    value = mobileNumber,
                    onValueChange = { mobileNumber = it; errors = errors - "mobile" },
                    label = { Text("Mobile Number *") },
                    isError = errors.containsKey("mobile"),
                    supportingText = { errors["mobile"]?.let { Text(it, color = RadiantRed) } },
                    modifier = Modifier.fillMaxWidth().testTag("input_mobile_number"),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = ElectricBlue,
                        unfocusedBorderColor = SoftGray.copy(alpha = 0.5f)
                    ),
                    shape = RoundedCornerShape(12.dp)
                )

                // Email Address
                OutlinedTextField(
                    value = emailAddress,
                    onValueChange = { emailAddress = it },
                    label = { Text("Email Address (Optional)") },
                    modifier = Modifier.fillMaxWidth().testTag("input_email"),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = ElectricBlue,
                        unfocusedBorderColor = SoftGray.copy(alpha = 0.5f)
                    ),
                    shape = RoundedCornerShape(12.dp)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            GlassCard(modifier = Modifier.fillMaxWidth()) {
                Text("Address & Location", color = ElectricBlue, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                Spacer(modifier = Modifier.height(12.dp))

                // Complete Address
                OutlinedTextField(
                    value = completeAddress,
                    onValueChange = { completeAddress = it; errors = errors - "address" },
                    label = { Text("Complete Address *") },
                    isError = errors.containsKey("address"),
                    supportingText = { errors["address"]?.let { Text(it, color = RadiantRed) } },
                    modifier = Modifier.fillMaxWidth().testTag("input_address"),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = ElectricBlue,
                        unfocusedBorderColor = SoftGray.copy(alpha = 0.5f)
                    ),
                    shape = RoundedCornerShape(12.dp)
                )

                // Landmark
                OutlinedTextField(
                    value = landmark,
                    onValueChange = { landmark = it; errors = errors - "landmark" },
                    label = { Text("Landmark / Nearby *") },
                    isError = errors.containsKey("landmark"),
                    supportingText = { errors["landmark"]?.let { Text(it, color = RadiantRed) } },
                    modifier = Modifier.fillMaxWidth().testTag("input_landmark"),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = ElectricBlue,
                        unfocusedBorderColor = SoftGray.copy(alpha = 0.5f)
                    ),
                    shape = RoundedCornerShape(12.dp)
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    // City
                    OutlinedTextField(
                        value = city,
                        onValueChange = { city = it; errors = errors - "city" },
                        label = { Text("City *") },
                        isError = errors.containsKey("city"),
                        modifier = Modifier.weight(1f).testTag("input_city"),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = ElectricBlue,
                            unfocusedBorderColor = SoftGray.copy(alpha = 0.5f)
                        ),
                        shape = RoundedCornerShape(12.dp)
                    )

                    // Pin Code
                    OutlinedTextField(
                        value = pinCode,
                        onValueChange = { pinCode = it; errors = errors - "pincode" },
                        label = { Text("PIN Code *") },
                        isError = errors.containsKey("pincode"),
                        modifier = Modifier.weight(1f).testTag("input_pincode"),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = ElectricBlue,
                            unfocusedBorderColor = SoftGray.copy(alpha = 0.5f)
                        ),
                        shape = RoundedCornerShape(12.dp)
                    )
                }
                if (errors.containsKey("pincode")) {
                    Text(errors["pincode"] ?: "", color = RadiantRed, fontSize = 12.sp, modifier = Modifier.padding(start = 8.dp, top = 2.dp))
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            GlassCard(modifier = Modifier.fillMaxWidth()) {
                Text("AC Specifications & Service", color = ElectricBlue, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                Spacer(modifier = Modifier.height(12.dp))

                // AC Type Dropdown
                ExposedDropdownMenuBox(
                    expanded = acTypeExpanded,
                    onExpandedChange = { acTypeExpanded = !acTypeExpanded }
                ) {
                    OutlinedTextField(
                        value = acType,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("AC Type") },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = acTypeExpanded) },
                        modifier = Modifier.menuAnchor().fillMaxWidth().testTag("select_ac_type"),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = ElectricBlue,
                            unfocusedBorderColor = SoftGray.copy(alpha = 0.5f)
                        ),
                        shape = RoundedCornerShape(12.dp)
                    )
                    ExposedDropdownMenu(
                        expanded = acTypeExpanded,
                        onDismissRequest = { acTypeExpanded = false }
                    ) {
                        acTypes.forEach { selectionOption ->
                            DropdownMenuItem(
                                text = { Text(selectionOption) },
                                onClick = {
                                    acType = selectionOption
                                    acTypeExpanded = false
                                }
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // AC Brand Dropdown
                ExposedDropdownMenuBox(
                    expanded = acBrandExpanded,
                    onExpandedChange = { acBrandExpanded = !acBrandExpanded }
                ) {
                    OutlinedTextField(
                        value = acBrand,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("AC Brand") },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = acBrandExpanded) },
                        modifier = Modifier.menuAnchor().fillMaxWidth().testTag("select_ac_brand"),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = ElectricBlue,
                            unfocusedBorderColor = SoftGray.copy(alpha = 0.5f)
                        ),
                        shape = RoundedCornerShape(12.dp)
                    )
                    ExposedDropdownMenu(
                        expanded = acBrandExpanded,
                        onDismissRequest = { acBrandExpanded = false }
                    ) {
                        acBrands.forEach { selectionOption ->
                            DropdownMenuItem(
                                text = { Text(selectionOption) },
                                onClick = {
                                    acBrand = selectionOption
                                    acBrandExpanded = false
                                }
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Service Required Dropdown
                ExposedDropdownMenuBox(
                    expanded = serviceExpanded,
                    onExpandedChange = { serviceExpanded = !serviceExpanded }
                ) {
                    OutlinedTextField(
                        value = serviceRequired,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Service Required") },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = serviceExpanded) },
                        modifier = Modifier.menuAnchor().fillMaxWidth().testTag("select_service_required"),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = ElectricBlue,
                            unfocusedBorderColor = SoftGray.copy(alpha = 0.5f)
                        ),
                        shape = RoundedCornerShape(12.dp)
                    )
                    ExposedDropdownMenu(
                        expanded = serviceExpanded,
                        onDismissRequest = { serviceExpanded = false }
                    ) {
                        services.forEach { selectionOption ->
                            DropdownMenuItem(
                                text = { Text(selectionOption) },
                                onClick = {
                                    serviceRequired = selectionOption
                                    serviceExpanded = false
                                }
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Problem Description
                OutlinedTextField(
                    value = problemDescription,
                    onValueChange = { problemDescription = it; errors = errors - "problem" },
                    label = { Text("Problem Description *") },
                    isError = errors.containsKey("problem"),
                    supportingText = { errors["problem"]?.let { Text(it, color = RadiantRed) } },
                    modifier = Modifier.fillMaxWidth().testTag("input_problem_desc"),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = ElectricBlue,
                        unfocusedBorderColor = SoftGray.copy(alpha = 0.5f)
                    ),
                    shape = RoundedCornerShape(12.dp)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            GlassCard(modifier = Modifier.fillMaxWidth()) {
                Text("Schedule Preference", color = ElectricBlue, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    // Preferred Date (Simplified picker input)
                    OutlinedTextField(
                        value = preferredDate,
                        onValueChange = { preferredDate = it; errors = errors - "date" },
                        placeholder = { Text("e.g. 25-07-2026") },
                        label = { Text("Date *") },
                        isError = errors.containsKey("date"),
                        modifier = Modifier.weight(1f).testTag("input_preferred_date"),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = ElectricBlue,
                            unfocusedBorderColor = SoftGray.copy(alpha = 0.5f)
                        ),
                        shape = RoundedCornerShape(12.dp)
                    )

                    // Preferred Time
                    OutlinedTextField(
                        value = preferredTime,
                        onValueChange = { preferredTime = it; errors = errors - "time" },
                        placeholder = { Text("e.g. 11:00 AM") },
                        label = { Text("Time *") },
                        isError = errors.containsKey("time"),
                        modifier = Modifier.weight(1f).testTag("input_preferred_time"),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = ElectricBlue,
                            unfocusedBorderColor = SoftGray.copy(alpha = 0.5f)
                        ),
                        shape = RoundedCornerShape(12.dp)
                    )
                }
                if (errors.containsKey("date") || errors.containsKey("time")) {
                    Text(
                        text = "Preferred Date and Time are required",
                        color = RadiantRed,
                        fontSize = 12.sp,
                        modifier = Modifier.padding(start = 8.dp, top = 2.dp)
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Photo Upload (Optional mock path)
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            photoUriString = "content://media/external/images/media/mangalmurti_photo_01"
                            Toast.makeText(context, "Demo photo attached successfully!", Toast.LENGTH_SHORT).show()
                        }
                        .background(Color.Black.copy(alpha = 0.3f), RoundedCornerShape(8.dp))
                        .padding(10.dp)
                ) {
                    Icon(Icons.Default.PhotoCamera, contentDescription = null, tint = ElectricBlue)
                    Column {
                        Text(
                            text = if (photoUriString == null) "Attach AC Photo (Optional)" else "✅ Photo Attached Successfully",
                            color = PureWhite,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = if (photoUriString == null) "Tap to attach fault/wiring reference" else "mangalmurti_photo_01.jpg",
                            color = SoftGray,
                            fontSize = 11.sp
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Submit Button
            Button(
                onClick = {
                    if (validate()) {
                        val booking = Booking(
                            customerName = customerName,
                            mobileNumber = mobileNumber,
                            emailAddress = emailAddress,
                            completeAddress = completeAddress,
                            landmark = landmark,
                            city = city,
                            pinCode = pinCode,
                            acType = acType,
                            acBrand = acBrand,
                            serviceRequired = serviceRequired,
                            problemDescription = problemDescription,
                            preferredDate = preferredDate,
                            preferredTime = preferredTime,
                            photoUri = photoUriString,
                            status = "Pending"
                        )
                        viewModel.addBooking(booking) { insertedId ->
                            savedBooking = booking.copy(id = insertedId.toInt())
                            showSuccessDialog = true
                        }
                    } else {
                        Toast.makeText(context, "Please correct the errors in the form", Toast.LENGTH_SHORT).show()
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = RadiantRed),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
                    .testTag("booking_submit_button"),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Confirm & Book Service", color = PureWhite, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            }
        }
    }

    // Success Dialog Dialog containing Owner Email dispatch action
    if (showSuccessDialog && savedBooking != null) {
        val booking = savedBooking!!
        AlertDialog(
            onDismissRequest = {
                showSuccessDialog = false
                onBookingSuccess()
            },
            title = {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Icon(Icons.Default.CheckCircle, contentDescription = null, tint = Color(0xFF25D366))
                    Text("Booking Successful!", color = PureWhite, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                }
            },
            text = {
                Column {
                    Text(
                        text = "Dear ${booking.customerName},",
                        fontWeight = FontWeight.Bold,
                        color = PureWhite
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Your booking for ${booking.serviceRequired} has been saved successfully in our system.\n\n" +
                        "Our team will contact you shortly.\n\n" +
                        "Thank you for choosing MANGALMURTI AIRCON.",
                        color = SoftGray,
                        fontSize = 13.sp
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Color.Black, RoundedCornerShape(8.dp))
                            .padding(8.dp)
                    ) {
                        Text(
                            text = "Note: To notify owner Anand Maurya instantly, tap the button below to dispatch prefilled email.",
                            color = ElectricBlue,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        viewModel.sendBookingEmailToOwner(context, booking)
                        showSuccessDialog = false
                        onBookingSuccess()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = RadiantRed)
                ) {
                    Icon(Icons.Default.Email, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Notify Owner", color = PureWhite)
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        showSuccessDialog = false
                        onBookingSuccess()
                    }
                ) {
                    Text("Close", color = SoftGray)
                }
            },
            containerColor = Color(0xFF16161F),
            shape = RoundedCornerShape(16.dp)
        )
    }
}
