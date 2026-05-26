package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Message
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                MotoHomeScreen()
            }
        }
    }
}

@Composable
fun MotoHomeScreen() {
    Box(modifier = Modifier.fillMaxSize()) {
        // High-fidelity background recreating the Moto G8 Plus wallpaper
        Canvas(modifier = Modifier.fillMaxSize()) {
            drawRect(Color(0xFF021B44)) // Dark base

            drawRect(
                brush = Brush.radialGradient(
                    colors = listOf(
                        Color(0xFF00E676), // Bright green
                        Color(0xFF00838F), // Cyan
                        Color.Transparent
                    ),
                    center = Offset(size.width * 0.6f, size.height * 0.45f),
                    radius = size.width * 0.9f
                )
            )

            val center = Offset(size.width * 0.5f, size.height * 0.5f)
            for (i in 1..4) {
                drawCircle(
                    color = Color.White.copy(alpha = 0.05f * (5 - i)),
                    radius = size.width * 0.2f * i,
                    center = center,
                    style = Stroke(width = 6.dp.toPx() + (i * 2))
                )
            }
            // Center drop
            drawCircle(
                color = Color.White.copy(alpha = 0.15f),
                radius = size.width * 0.15f,
                center = center,
                style = Stroke(width = 16.dp.toPx())
            )
            drawArc(
                color = Color.White.copy(alpha = 0.5f),
                startAngle = -45f,
                sweepAngle = 90f,
                useCenter = false,
                topLeft = Offset(center.x - size.width * 0.15f, center.y - size.width * 0.15f),
                size = Size(size.width * 0.3f, size.width * 0.3f),
                style = Stroke(width = 8.dp.toPx(), cap = StrokeCap.Round)
            )
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.systemBars)
                .padding(horizontal = 16.dp, vertical = 24.dp)
        ) {
            // Chrome isolated at top left
            Row(modifier = Modifier.fillMaxWidth()) {
                AppIconWrapper(label = "Chrome") {
                    AppIconCircle(Color.White) { ChromeLogo(Modifier.size(28.dp)) }
                }
            }

            Spacer(modifier = Modifier.weight(0.1f))

            Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                MotoWidget()
            }

            Spacer(modifier = Modifier.weight(1f))

            GoogleSearchBar()

            Spacer(modifier = Modifier.height(32.dp))

            // App Row 1
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                AppIconWrapper("Google") { GoogleFolderIcon() }
                AppIconWrapper("Duo") { AppIconCircle(Color(0xFF1E88E5)) { Icon(Icons.Default.Videocam, null, tint = Color.White) } }
                AppIconWrapper("Moto") { MotoAppIcon() }
                AppIconWrapper("Fotos") { AppIconCircle(Color.White) { FotosLogo(Modifier.size(24.dp)) } }
                AppIconWrapper("Play Store") { AppIconCircle(Color.White) { PlayStoreLogo(Modifier.size(24.dp)) } }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                Icon(Icons.Default.KeyboardArrowUp, null, tint = Color.White.copy(alpha = 0.7f))
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Dock
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                AppIconWrapper(null) { AppIconCircle(Color(0xFF1E88E5)) { Icon(Icons.Default.Phone, null, tint = Color.White) } }
                AppIconWrapper(null) { AppIconCircle(Color(0xFF1E88E5)) { Icon(Icons.AutoMirrored.Filled.Message, null, tint = Color.White) } }
                AppIconWrapper(null) { AppIconCircle(Color.White) { ChromeLogo(Modifier.size(28.dp)) } }
                AppIconWrapper(null) { AppIconCircle(Color.White) { Text("G", color = Color(0xFF4285F4), fontWeight = FontWeight.Bold, fontSize = 28.sp) } }
                AppIconWrapper(null) { AppIconCircle(Color(0xFF1E88E5)) { Icon(Icons.Default.CameraAlt, null, tint = Color.White) } }
            }
        }
    }
}

@Composable
fun MotoWidget() {
    Box(
        modifier = Modifier.size(260.dp),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.size(240.dp)) {
            drawCircle(
                color = Color.White,
                radius = size.width / 2,
                style = Stroke(width = 1.5.dp.toPx())
            )
            drawArc(
                color = Color.White,
                startAngle = 90f,
                sweepAngle = 260f,
                useCenter = false,
                style = Stroke(width = 5.dp.toPx(), cap = StrokeCap.Round)
            )
        }
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                "Editar locais",
                color = Color.White,
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium,
                fontFamily = FontFamily.SansSerif
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                "09:32",
                color = Color.White,
                fontSize = 80.sp,
                fontWeight = FontWeight.ExtraLight,
                letterSpacing = (-2).sp
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                "QUA 23 OUT",
                color = Color.White,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
            )
        }
    }
}

@Composable
fun GoogleSearchBar() {
    Surface(
        shape = RoundedCornerShape(50),
        color = Color.White.copy(alpha = 0.95f),
        modifier = Modifier
            .fillMaxWidth()
            .height(52.dp),
        shadowElevation = 8.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("G", color = Color(0xFF4285F4), fontWeight = FontWeight.ExtraBold, fontSize = 24.sp)
            Spacer(modifier = Modifier.width(16.dp))
            Text("Diga \"Ok Google\"", color = Color.Gray, fontSize = 16.sp)
        }
    }
}

@Composable
fun AppIconWrapper(label: String?, content: @Composable () -> Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.width(64.dp)
    ) {
        content()
        if (label != null) {
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = label,
                color = Color.White,
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium,
                maxLines = 1,
                style = TextStyle(
                    shadow = Shadow(color = Color.Black.copy(alpha = 0.6f), offset = Offset(0f, 2f), blurRadius = 4f)
                )
            )
        }
    }
}

@Composable
fun AppIconCircle(color: Color, content: @Composable () -> Unit) {
    Box(
        modifier = Modifier
            .size(52.dp)
            .background(color, CircleShape)
            .border(1.dp, Color.White.copy(alpha = 0.1f), CircleShape), // subtle rim 
        contentAlignment = Alignment.Center
    ) {
        content()
    }
}

@Composable
fun ChromeLogo(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val radius = size.width / 2
        drawArc(Color(0xFFEA4335), startAngle = 210f, sweepAngle = 120f, useCenter = true)
        drawArc(Color(0xFFFBBC05), startAngle = 330f, sweepAngle = 120f, useCenter = true)
        drawArc(Color(0xFF34A853), startAngle = 90f, sweepAngle = 120f, useCenter = true)
        drawCircle(Color.White, radius = radius * 0.45f)
        drawCircle(Color(0xFF4285F4), radius = radius * 0.35f)
    }
}

@Composable
fun PlayStoreLogo(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val path = Path().apply {
            moveTo(size.width * 0.2f, size.height * 0.1f)
            lineTo(size.width * 0.8f, size.height * 0.5f)
            lineTo(size.width * 0.2f, size.height * 0.9f)
            close()
        }
        drawPath(path, Brush.linearGradient(listOf(Color(0xFF4285F4), Color(0xFF34A853), Color(0xFFFBBC05), Color(0xFFEA4335))))
    }
}

@Composable
fun FotosLogo(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val cw = size.width / 2
        val ch = size.height / 2
        val pw = size.width * 0.4f
        val ph = size.height * 0.18f
        drawRoundRect(Color(0xFFEA4335), topLeft = Offset(cw, ch - pw), size = Size(ph, pw), cornerRadius = CornerRadius(ph/2))
        drawRoundRect(Color(0xFF4285F4), topLeft = Offset(cw - pw, ch - ph), size = Size(pw, ph), cornerRadius = CornerRadius(ph/2))
        drawRoundRect(Color(0xFF34A853), topLeft = Offset(cw - ph, ch), size = Size(ph, pw), cornerRadius = CornerRadius(ph/2))
        drawRoundRect(Color(0xFFFBBC05), topLeft = Offset(cw, ch), size = Size(pw, ph), cornerRadius = CornerRadius(ph/2))
    }
}

@Composable
fun GoogleFolderIcon() {
    AppIconCircle(Color.White.copy(alpha = 0.9f)) {
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                Box(modifier = Modifier.size(10.dp).background(Color(0xFF4285F4), CircleShape))
                Box(modifier = Modifier.size(10.dp).background(Color(0xFFEA4335), CircleShape))
            }
            Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                Box(modifier = Modifier.size(10.dp).background(Color(0xFFFBBC05), CircleShape))
                Box(modifier = Modifier.size(10.dp).background(Color(0xFF34A853), CircleShape))
            }
        }
    }
}

@Composable
fun MotoAppIcon() {
    Box(
        modifier = Modifier
            .size(52.dp)
            .background(Color(0xFF00ACC1), CircleShape)
            .border(2.dp, Color.White.copy(alpha = 0.3f), CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Text("M", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 28.sp, fontFamily = FontFamily.Monospace)
    }
}
