package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.PureWhite
import com.example.ui.theme.RadiantRed
import com.example.ui.theme.SoftGray
import com.example.ui.viewmodel.BookingViewModel

// Custom Modifier for Blue Glow Gradient Background
fun Modifier.blueGlowBackground() = this.drawBehind {
    val gradientBrush = Brush.radialGradient(
        colors = listOf(Color(0x3000D2FF), Color.Transparent),
        center = Offset(size.width / 2f, 0f),
        radius = size.width * 1.2f
    )
    drawRect(color = Color.Black)
    drawRect(brush = gradientBrush)
}

// Glassmorphic Card Styling
@Composable
fun GlassCard(
    modifier: Modifier = Modifier,
    borderWidth: Float = 1f,
    content: @Composable ColumnScope.() -> Unit
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF16161C).copy(alpha = 0.85f)
        ),
        border = BorderStroke(
            width = borderWidth.dp,
            brush = Brush.verticalGradient(
                listOf(ElectricBlue.copy(alpha = 0.3f), Color.Transparent)
            )
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            content()
        }
    }
}

// ==========================================
// 1. HOME SCREEN
// ==========================================
@Composable
fun HomeScreen(
    viewModel: BookingViewModel,
    onNavigateToBook: () -> Unit,
    onNavigateToServices: () -> Unit
) {
    val context = LocalContext.current
    val scrollState = rememberScrollState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .blueGlowBackground()
            .verticalScroll(scrollState)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 80.dp)
        ) {
            // Hero Image Header
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(240.dp)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.ac_hero_banner_1784392617515),
                    contentDescription = "Premium Air Conditioner",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
                // Overlay gradient for Matte Black blend
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                listOf(Color.Transparent, Color.Black)
                            )
                        )
                )

                // Overlay Title
                Column(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(16.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .background(RadiantRed, RoundedCornerShape(4.dp))
                            .padding(horizontal = 8.dp, vertical = 2.dp)
                    ) {
                        Text(
                            text = "PREMIUM SERVICES",
                            color = PureWhite,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "MANGALMURTI AIRCON",
                        color = PureWhite,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                    Text(
                        text = "Complete AC Solutions Under One Roof.",
                        color = ElectricBlue,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Action Buttons
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Button(
                    onClick = onNavigateToBook,
                    colors = ButtonDefaults.buttonColors(containerColor = RadiantRed),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .weight(1.2f)
                        .height(52.dp)
                        .testTag("home_book_button")
                ) {
                    Icon(Icons.Default.Build, contentDescription = null, tint = PureWhite)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Book Service", color = PureWhite, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                }

                Button(
                    onClick = { viewModel.callCustomer(context, "+919137145136") },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1E1E24)),
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, ElectricBlue.copy(alpha = 0.5f)),
                    modifier = Modifier
                        .weight(1f)
                        .height(52.dp)
                        .testTag("home_call_button")
                ) {
                    Icon(Icons.Default.Phone, contentDescription = null, tint = ElectricBlue)
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Call Now", color = PureWhite, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // WhatsApp Direct Floating CTA
            Button(
                onClick = { viewModel.openWhatsApp(context, "+919137145136", "Hello MANGALMURTI AIRCON, I would like to query about AC service.") },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF25D366)),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .height(50.dp)
                    .testTag("home_whatsapp_button")
            ) {
                Icon(Icons.Default.Chat, contentDescription = null, tint = PureWhite)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Chat on WhatsApp", color = PureWhite, fontWeight = FontWeight.Bold)
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Animated / Beautiful Counter Cards
            Text(
                text = "Our Achievements",
                color = PureWhite,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                CounterCard(title = "Happy Clients", value = "500+", icon = Icons.Default.ThumbUp, modifier = Modifier.weight(1f))
                CounterCard(title = "Experience", value = "10+ Yrs", icon = Icons.Default.Star, modifier = Modifier.weight(1f))
                CounterCard(title = "Technicians", value = "15+", icon = Icons.Default.Engineering, modifier = Modifier.weight(1f))
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Why Choose Us
            Text(
                text = "Why Choose Us",
                color = PureWhite,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
            Spacer(modifier = Modifier.height(12.dp))

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                WhyChooseUsRow(title = "Experienced Technicians", desc = "Well-trained and certified AC experts for premium maintenance.", icon = Icons.Default.Engineering)
                WhyChooseUsRow(title = "Affordable Pricing", desc = "No hidden charges, honest billing, genuine rates.", icon = Icons.Default.CurrencyRupee)
                WhyChooseUsRow(title = "Same Day Doorstep Service", desc = "Fast dispatch system ensures repair on the same day.", icon = Icons.Default.Speed)
                WhyChooseUsRow(title = "Genuine Spare Parts", desc = "100% genuine parts replacements with warranty.", icon = Icons.Default.Verified)
                WhyChooseUsRow(title = "24×7 Emergency Support", desc = "Always ready to assist you, day or night.", icon = Icons.Default.SupportAgent)
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Owner Spot
            GlassCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(56.dp)
                            .clip(RoundedCornerShape(28.dp))
                            .background(ElectricBlue.copy(alpha = 0.2f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.Person, contentDescription = "Owner", tint = ElectricBlue, modifier = Modifier.size(32.dp))
                    }
                    Column {
                        Text("Anand Maurya", color = PureWhite, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                        Text("Business Owner & AC Expert", color = SoftGray, fontSize = 12.sp)
                        Text("Dombivli, Maharashtra, India", color = ElectricBlue, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
                    }
                }
            }
        }
    }
}

@Composable
fun CounterCard(title: String, value: String, icon: ImageVector, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF131316))
    ) {
        Column(
            modifier = Modifier
                .padding(12.dp)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(icon, contentDescription = null, tint = ElectricBlue, modifier = Modifier.size(24.dp))
            Spacer(modifier = Modifier.height(8.dp))
            Text(value, color = PureWhite, fontSize = 20.sp, fontWeight = FontWeight.ExtraBold)
            Text(title, color = SoftGray, fontSize = 11.sp, textAlign = TextAlign.Center)
        }
    }
}

@Composable
fun WhyChooseUsRow(title: String, desc: String, icon: ImageVector) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(Color(0xFF0F0F12))
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(ElectricBlue.copy(alpha = 0.15f)),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, contentDescription = null, tint = ElectricBlue, modifier = Modifier.size(20.dp))
        }
        Column(modifier = Modifier.weight(1f)) {
            Text(title, color = PureWhite, fontWeight = FontWeight.Bold, fontSize = 14.sp)
            Text(desc, color = SoftGray, fontSize = 12.sp)
        }
    }
}

// ==========================================
// 2. SERVICES SCREEN
// ==========================================
data class ACService(
    val title: String,
    val description: String,
    val priceText: String,
    val icon: ImageVector
)

@Composable
fun ServicesScreen(
    onBookService: (String) -> Unit
) {
    val serviceList = listOf(
        ACService("AC Installation", "Professional mounting and secure connection with vacuuming.", "Starting at ₹799", Icons.Default.GridOn),
        ACService("Split AC Service", "Deep water jet pump cleaning of indoor/outdoor units.", "Starting at ₹499", Icons.Default.AcUnit),
        ACService("Window AC Service", "Complete coil cleaning, air filter and motor oil check.", "Starting at ₹399", Icons.Default.FilterFrames),
        ACService("AC Repair", "Troubleshooting compressor issues, fan errors, or PCB repair.", "Inspection at ₹199", Icons.Default.Build),
        ACService("Gas Filling", "Safe environment-friendly R32/R410 leakage detection & gas top-up.", "Starting at ₹1,499", Icons.Default.LocalGasStation),
        ACService("AMC Plan", "Annual Maintenance Contract: 4 deep cleanings + unlimited calls.", "Plans from ₹2,999", Icons.Default.CalendarToday),
        ACService("AC Shifting", "Precise dismantle and relocation with full pipe layout checks.", "Starting at ₹1,199", Icons.Default.CompareArrows),
        ACService("Commercial AC Service", "Premium cassette, VRF, and ductable AC maintenance for offices.", "Quote on Call", Icons.Default.Business),
        ACService("AC Servicing", "Regular filter wash, drain pipe clearance, temperature verification.", "Starting at ₹299", Icons.Default.ElectricalServices)
    )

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
            Text(
                text = "Our AC Solutions",
                color = PureWhite,
                fontSize = 22.sp,
                fontWeight = FontWeight.ExtraBold,
                modifier = Modifier.padding(16.dp)
            )

            LazyVerticalGrid(
                columns = GridCells.Fixed(1),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(serviceList) { service ->
                    GlassCard(modifier = Modifier.fillMaxWidth()) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(48.dp)
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(ElectricBlue.copy(alpha = 0.15f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(service.icon, contentDescription = null, tint = ElectricBlue, modifier = Modifier.size(24.dp))
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(service.title, color = PureWhite, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                                Text(service.description, color = SoftGray, fontSize = 12.sp)
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(service.priceText, color = ElectricBlue, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                            }
                        }
                        Spacer(modifier = Modifier.height(12.dp))
                        Button(
                            onClick = { onBookService(service.title) },
                            colors = ButtonDefaults.buttonColors(containerColor = RadiantRed),
                            modifier = Modifier.align(Alignment.End),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text("Book Now", color = PureWhite, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                        }
                    }
                }
            }
        }
    }
}

// ==========================================
// 3. ABOUT US SCREEN
// ==========================================
@Composable
fun AboutUsScreen() {
    val scrollState = rememberScrollState()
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
                .padding(bottom = 80.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "About Us",
                color = PureWhite,
                fontSize = 24.sp,
                fontWeight = FontWeight.ExtraBold,
                modifier = Modifier.align(Alignment.Start)
            )
            Spacer(modifier = Modifier.height(16.dp))

            GlassCard(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "MANGALMURTI AIRCON",
                    color = ElectricBlue,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Established with a goal of delivering the highest quality cooling solutions, MANGALMURTI AIRCON is a trusted name in Dombivli and across Maharashtra. Owned and managed by Anand Maurya, our company offers complete air conditioning sales, service, installation, and repairs under one roof.",
                    color = PureWhite,
                    fontSize = 14.sp,
                    lineHeight = 22.sp
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            GlassCard(modifier = Modifier.fillMaxWidth()) {
                Text("Our Business Philosophy", color = ElectricBlue, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Spacer(modifier = Modifier.height(8.dp))
                BulletPoint(text = "Uncompromising technician experience and skill.")
                BulletPoint(text = "Complete transparency in replacement of parts.")
                BulletPoint(text = "Speedy doorstep dispatch within hours of booking.")
                BulletPoint(text = "Round-the-clock emergency assistance.")
            }

            Spacer(modifier = Modifier.height(16.dp))

            GlassCard(modifier = Modifier.fillMaxWidth()) {
                Text("Owner Profile", color = ElectricBlue, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Spacer(modifier = Modifier.height(12.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(64.dp)
                            .clip(RoundedCornerShape(32.dp))
                            .background(Color.Black),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.SupportAgent, contentDescription = "Anand Maurya", tint = ElectricBlue, modifier = Modifier.size(36.dp))
                    }
                    Column {
                        Text("Anand Maurya", color = PureWhite, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                        Text("Founder & Lead Engineer", color = SoftGray, fontSize = 13.sp)
                        Text("+91 9137145136", color = ElectricBlue, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

@Composable
fun BulletPoint(text: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.Top,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text("•", color = ElectricBlue, fontSize = 18.sp, fontWeight = FontWeight.Bold)
        Text(text, color = PureWhite, fontSize = 13.sp, lineHeight = 18.sp)
    }
}

// ==========================================
// 4. GALLERY SCREEN
// ==========================================
@Composable
fun GalleryScreen() {
    val listState = rememberScrollState()
    Box(
        modifier = Modifier
            .fillMaxSize()
            .blueGlowBackground()
            .verticalScroll(listState)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
                .padding(bottom = 80.dp)
        ) {
            Text(
                text = "Our Work Gallery",
                color = PureWhite,
                fontSize = 22.sp,
                fontWeight = FontWeight.ExtraBold
            )
            Text(
                text = "Real pictures of our AC repairs and installation work",
                color = SoftGray,
                fontSize = 12.sp
            )
            Spacer(modifier = Modifier.height(16.dp))

            // Large technician photo
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(240.dp),
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, ElectricBlue.copy(alpha = 0.3f))
            ) {
                Box {
                    Image(
                        painter = painterResource(id = R.drawable.technician_servicing_1784392632733),
                        contentDescription = "Technician at Work",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.verticalGradient(
                                    listOf(Color.Transparent, Color.Black.copy(alpha = 0.8f))
                                )
                            )
                    )
                    Text(
                        text = "Expert On-Site AC Diagnosis",
                        color = PureWhite,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(16.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Custom Work Showcase Grid Mockups
            Text("Completed AC Repairs & Cleanups", color = ElectricBlue, fontWeight = FontWeight.Bold, fontSize = 15.sp)
            Spacer(modifier = Modifier.height(8.dp))

            GalleryItem(
                title = "Before & After Servicing",
                desc = "Blocked mud and soot cleared from indoor fan evaporator using deep pressure jet pump wash.",
                status = "Clean & Safe"
            )
            Spacer(modifier = Modifier.height(12.dp))

            GalleryItem(
                title = "Premium Multi-Split Installation",
                desc = "Copper pipe routing wrapped with insulation tape, mounted neatly on anti-vibration rubber pads.",
                status = "Completed Works"
            )
        }
    }
}

@Composable
fun GalleryItem(title: String, desc: String, status: String) {
    GlassCard(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(60.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color.Black),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.AcUnit, contentDescription = null, tint = ElectricBlue, modifier = Modifier.size(28.dp))
            }
            Column(modifier = Modifier.weight(1f)) {
                Box(
                    modifier = Modifier
                        .background(ElectricBlue.copy(alpha = 0.15f), RoundedCornerShape(4.dp))
                        .padding(horizontal = 6.dp, vertical = 2.dp)
                ) {
                    Text(status, color = ElectricBlue, fontSize = 9.sp, fontWeight = FontWeight.Bold)
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(title, color = PureWhite, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                Text(desc, color = SoftGray, fontSize = 12.sp)
            }
        }
    }
}

// ==========================================
// 5. REVIEWS SCREEN
// ==========================================
data class UserReview(
    val name: String,
    val rating: Int,
    val date: String,
    val reviewText: String
)

@Composable
fun ReviewsScreen() {
    val reviewList = listOf(
        UserReview("Rohan Sharma", 5, "2 days ago", "Excellent AC gas filling service in Dombivli! Anand was highly experienced. He checked leaks before filling. Price was genuine."),
        UserReview("Priya Patil", 5, "1 week ago", "My split AC was not cooling at all. Booked service and technician arrived within 2 hours. Jet cleaning cleared all mud. Now it cools super fast."),
        UserReview("Aniket Maurya", 5, "2 weeks ago", "Very professional installation of Daikin Window AC. Perfect fitting, clean workmanship, highly recommended!"),
        UserReview("Sneha Deshmukh", 5, "3 weeks ago", "Best pricing in AMC contract. Handled 4 split ACs in our office extremely well. Polite technicians and on-time service."),
        UserReview("Vikram Singh", 5, "1 month ago", "Experienced team, same day service, and genuine parts used. No extra hidden costs. Completely trusted.")
    )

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
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(text = "Customer Reviews", color = PureWhite, fontSize = 22.sp, fontWeight = FontWeight.ExtraBold)
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("4.9", color = ElectricBlue, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.width(4.dp))
                        repeat(5) {
                            Icon(Icons.Default.Star, contentDescription = null, tint = Color(0xFFFFB300), modifier = Modifier.size(14.dp))
                        }
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("(180+ Google Reviews)", color = SoftGray, fontSize = 12.sp)
                    }
                }
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(RoundedCornerShape(22.dp))
                        .background(ElectricBlue.copy(alpha = 0.15f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.RateReview, contentDescription = null, tint = ElectricBlue)
                }
            }

            LazyColumn(
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 4.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(reviewList) { review ->
                    GlassCard(modifier = Modifier.fillMaxWidth()) {
                        Row(
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(36.dp)
                                        .clip(RoundedCornerShape(18.dp))
                                        .background(Color.Black),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = review.name.firstOrNull()?.toString() ?: "",
                                        color = ElectricBlue,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                Column {
                                    Text(review.name, color = PureWhite, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                                    Text(review.date, color = SoftGray, fontSize = 11.sp)
                                }
                            }

                            // Stars
                            Row {
                                repeat(review.rating) {
                                    Icon(Icons.Default.Star, contentDescription = null, tint = Color(0xFFFFB300), modifier = Modifier.size(12.dp))
                                }
                            }
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = review.reviewText,
                            color = PureWhite,
                            fontSize = 13.sp,
                            lineHeight = 18.sp
                        )
                    }
                }
            }
        }
    }
}

// ==========================================
// 6. LEGAL & FAQ SCREENS
// ==========================================
@Composable
fun FAQScreen() {
    val faqs = listOf(
        "How often should I service my AC?" to "Ideally, we recommend servicing your split or window AC twice a year (once before summers and once after summers) to maintain cooling efficiency and clean indoor air.",
        "Why is my split AC leaking water inside?" to "Inner water leaking is mostly caused by a blocked drain pipe or dirt buildup in the drain tray. Our deep jet pump service clears this completely.",
        "How much gas filling charge is there?" to "Gas filling starting rate is ₹1,499. The final price depends on whether it's a complete fill (post leakage welding) or a top-up, and the gas type (R32, R22, or R410).",
        "Do you provide warranties on spare parts?" to "Yes, we provide 30 days to 90 days of guarantee on genuine spare parts replacements depending on the component."
    )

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
            Text(
                text = "Frequently Asked Questions",
                color = PureWhite,
                fontSize = 22.sp,
                fontWeight = FontWeight.ExtraBold,
                modifier = Modifier.padding(16.dp)
            )

            LazyColumn(
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 4.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(faqs) { faq ->
                    var expanded by remember { mutableStateOf(false) }
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { expanded = !expanded },
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFF131316))
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = faq.first,
                                    color = PureWhite,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 14.sp,
                                    modifier = Modifier.weight(1f)
                                )
                                Icon(
                                    imageVector = if (expanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                                    contentDescription = null,
                                    tint = ElectricBlue
                                )
                            }
                            AnimatedVisibility(visible = expanded) {
                                Column {
                                    Spacer(modifier = Modifier.height(8.dp))
                                    Text(
                                        text = faq.second,
                                        color = SoftGray,
                                        fontSize = 13.sp,
                                        lineHeight = 18.sp
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun PrivacyPolicyScreen() {
    val scrollState = rememberScrollState()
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
                .padding(bottom = 80.dp)
        ) {
            Text("Privacy Policy", color = PureWhite, fontSize = 22.sp, fontWeight = FontWeight.ExtraBold)
            Spacer(modifier = Modifier.height(12.dp))
            GlassCard(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "Welcome to MANGALMURTI AIRCON. Your privacy is critical to us. When you register a service booking on our app or contact us, we collect details such as Name, Address, Mobile, and Email to process and assign technicians.\n\nWe do not share your private addresses or location metrics with third-party networks. All bookings are protected and stored in our encrypted offline database system accessible only by the administrative staff.",
                    color = SoftGray,
                    fontSize = 13.sp,
                    lineHeight = 20.sp
                )
            }
        }
    }
}

@Composable
fun TermsAndConditionsScreen() {
    val scrollState = rememberScrollState()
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
                .padding(bottom = 80.dp)
        ) {
            Text("Terms & Conditions", color = PureWhite, fontSize = 22.sp, fontWeight = FontWeight.ExtraBold)
            Spacer(modifier = Modifier.height(12.dp))
            GlassCard(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "By submitting a booking with MANGALMURTI AIRCON, you agree to the following conditions:\n\n" +
                    "1. Technician Access: You will grant reasonable room access to our certified experts at the scheduled time.\n" +
                    "2. Quotations: Final estimates will be detailed on-site prior to replacement of core spare parts.\n" +
                    "3. Service Warranties: All replacements carry standard warranties which must be verified with the assigned service representative.",
                    color = SoftGray,
                    fontSize = 13.sp,
                    lineHeight = 20.sp
                )
            }
        }
    }
}
