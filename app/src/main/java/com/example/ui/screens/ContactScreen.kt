package com.example.ui.screens

import android.content.Intent
import android.net.Uri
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.PureWhite
import com.example.ui.theme.RadiantRed
import com.example.ui.theme.SoftGray
import com.example.ui.viewmodel.BookingViewModel

@Composable
fun ContactScreen(viewModel: BookingViewModel) {
    val context = LocalContext.current
    val scrollState = rememberScrollState()

    // Form inputs state
    var contactName by remember { mutableStateOf("") }
    var contactPhone by remember { mutableStateOf("") }
    var contactMessage by remember { mutableStateOf("") }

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
                text = "Contact Us",
                color = PureWhite,
                fontSize = 24.sp,
                fontWeight = FontWeight.ExtraBold
            )
            Text(
                text = "Get in touch with Anand Maurya for instant consultations",
                color = SoftGray,
                fontSize = 12.sp
            )
            Spacer(modifier = Modifier.height(16.dp))

            // Direct CTA Cards
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Call CTA
                Card(
                    modifier = Modifier
                        .weight(1f)
                        .clickable { viewModel.callCustomer(context, "+919137145136") },
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF131316))
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(RoundedCornerShape(22.dp))
                                .background(ElectricBlue.copy(alpha = 0.15f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Default.Phone, contentDescription = null, tint = ElectricBlue)
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        Text("Call Us", color = PureWhite, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                        Text("+91 9137145136", color = SoftGray, fontSize = 12.sp)
                    }
                }

                // WhatsApp CTA
                Card(
                    modifier = Modifier
                        .weight(1f)
                        .clickable { viewModel.openWhatsApp(context, "+919137145136", "Hello Mangalmurti Aircon, I have an AC inquiry.") },
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF131316))
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(RoundedCornerShape(22.dp))
                                .background(Color(0x2225D366)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Default.Chat, contentDescription = null, tint = Color(0xFF25D366))
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        Text("WhatsApp", color = PureWhite, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                        Text("Live Chat 24/7", color = SoftGray, fontSize = 12.sp)
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Office Information Card
            GlassCard(modifier = Modifier.fillMaxWidth()) {
                Text("Office Information", color = ElectricBlue, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    verticalAlignment = Alignment.Top,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(Icons.Default.LocationOn, contentDescription = null, tint = RadiantRed, modifier = Modifier.size(20.dp))
                    Column {
                        Text("Address", color = PureWhite, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                        Text(
                            "02, Sudam Patil, Near Shree Ram Hospital, Dombivli (East), Maharashtra, India",
                            color = SoftGray,
                            fontSize = 12.sp,
                            lineHeight = 18.sp
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    verticalAlignment = Alignment.Top,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(Icons.Default.Email, contentDescription = null, tint = ElectricBlue, modifier = Modifier.size(20.dp))
                    Column {
                        Text("Business Email", color = PureWhite, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                        Text("mangalmurtiaircon@gmail.com", color = SoftGray, fontSize = 12.sp)
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    verticalAlignment = Alignment.Top,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(Icons.Default.AccessTime, contentDescription = null, tint = ElectricBlue, modifier = Modifier.size(20.dp))
                    Column {
                        Text("Working Hours", color = PureWhite, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                        Text("Monday - Sunday: 08:00 AM - 10:00 PM\n(Emergency Calls: 24/7 Support)", color = SoftGray, fontSize = 12.sp)
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Google Maps Interactive Mockup Card
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        try {
                            // Intent to launch Google Maps with actual business query address
                            val gmmIntentUri = Uri.parse("geo:0,0?q=Sudam+Patil+Near+Shree+Ram+Hospital+Dombivli")
                            val mapIntent = Intent(Intent.ACTION_VIEW, gmmIntentUri).apply {
                                setPackage("com.google.android.apps.maps")
                            }
                            context.startActivity(mapIntent)
                        } catch (e: Exception) {
                            Toast.makeText(context, "Cannot open Google Maps app", Toast.LENGTH_SHORT).show()
                        }
                    },
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, ElectricBlue.copy(alpha = 0.3f))
            ) {
                Column(
                    modifier = Modifier
                        .background(Color(0xFF0F0F12))
                        .padding(16.dp)
                ) {
                    Row(
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Icon(Icons.Default.Map, contentDescription = null, tint = ElectricBlue)
                            Text("Google Maps Locator", color = PureWhite, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                        }
                        Box(
                            modifier = Modifier
                                .background(RadiantRed, RoundedCornerShape(4.dp))
                                .padding(horizontal = 6.dp, vertical = 2.dp)
                        ) {
                            Text("OPEN MAP", color = PureWhite, fontSize = 9.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                    Spacer(modifier = Modifier.height(10.dp))

                    // Simulated Map Graphic using linear gradients
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(120.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .background(
                                Brush.linearGradient(
                                    listOf(Color(0xFF1E1E24), Color(0xFF121216), Color(0xFF1A2238))
                                )
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(Icons.Default.LocationOn, contentDescription = null, tint = RadiantRed, modifier = Modifier.size(36.dp))
                            Text("Dombivli (East), Maharashtra", color = PureWhite, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                            Text("Click to navigate to Sudam Patil", color = SoftGray, fontSize = 10.sp)
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Quick Inquiry Contact Form
            GlassCard(modifier = Modifier.fillMaxWidth()) {
                Text("Send an Inquiry", color = ElectricBlue, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = contactName,
                    onValueChange = { contactName = it },
                    label = { Text("Your Name") },
                    modifier = Modifier.fillMaxWidth().testTag("contact_input_name"),
                    colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = ElectricBlue),
                    shape = RoundedCornerShape(12.dp)
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = contactPhone,
                    onValueChange = { contactPhone = it },
                    label = { Text("Your Phone") },
                    modifier = Modifier.fillMaxWidth().testTag("contact_input_phone"),
                    colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = ElectricBlue),
                    shape = RoundedCornerShape(12.dp)
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = contactMessage,
                    onValueChange = { contactMessage = it },
                    label = { Text("Message / AC Issue") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(100.dp)
                        .testTag("contact_input_message"),
                    colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = ElectricBlue),
                    shape = RoundedCornerShape(12.dp)
                )

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = {
                        if (contactName.trim().isEmpty() || contactPhone.trim().isEmpty() || contactMessage.trim().isEmpty()) {
                            Toast.makeText(context, "Please complete all inquiry fields", Toast.LENGTH_SHORT).show()
                        } else {
                            // Direct inquiry email simulation
                            val subject = Uri.encode("Inquiry from: $contactName")
                            val body = Uri.encode("Name: $contactName\nPhone: $contactPhone\nMessage: $contactMessage")
                            val intent = Intent(Intent.ACTION_SENDTO).apply {
                                data = Uri.parse("mailto:mangalmurtiaircon@gmail.com?subject=$subject&body=$body")
                            }
                            context.startActivity(intent)
                            Toast.makeText(context, "Inquiry drafted successfully!", Toast.LENGTH_SHORT).show()
                            contactName = ""
                            contactPhone = ""
                            contactMessage = ""
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = RadiantRed),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("contact_submit_button"),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Text("Submit Inquiry", color = PureWhite, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}
