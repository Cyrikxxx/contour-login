package com.example.kwork.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.Canvas
import com.example.kwork.ui.theme.KworkTheme

@Composable
fun LoginScreen(modifier: Modifier = Modifier) {
    // Local UI state only — no business logic, values are mocked.
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .systemBarsPadding()
            .padding(horizontal = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.weight(0.9f))

        // --- Logo + wordmark ---
        ContourLogo(
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.size(150.dp)
        )
        Spacer(Modifier.height(12.dp))
        Text(
            text = "CONTOUR",
            color = MaterialTheme.colorScheme.onBackground,
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 6.sp
        )
        Text(
            text = "VIDEO",
            color = MaterialTheme.colorScheme.onBackground,
            fontSize = 13.sp,
            fontWeight = FontWeight.Normal,
            letterSpacing = 4.sp
        )

        Spacer(Modifier.weight(0.9f))

        // --- Fields ---
        FieldLabel("E-mail")
        LoginTextField(
            value = email,
            onValueChange = { email = it },
            placeholder = "E-mail",
            keyboardType = KeyboardType.Email
        )

        Spacer(Modifier.height(16.dp))

        FieldLabel("Password")
        LoginTextField(
            value = password,
            onValueChange = { password = it },
            placeholder = "Password",
            keyboardType = KeyboardType.Password,
            isPassword = true
        )

        Spacer(Modifier.height(40.dp))

        // --- Buttons ---
        Button(
            onClick = { /* mock */ },
            modifier = Modifier
                .fillMaxWidth(0.62f)
                .height(52.dp),
            shape = RoundedCornerShape(50),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            )
        ) {
            Text("Log-in", fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
        }

        Spacer(Modifier.height(12.dp))

        Button(
            onClick = { /* mock */ },
            modifier = Modifier
                .fillMaxWidth(0.62f)
                .height(52.dp),
            shape = RoundedCornerShape(50),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.secondaryContainer,
                contentColor = MaterialTheme.colorScheme.onSecondaryContainer
            )
        ) {
            Text("Continue with Google", fontSize = 15.sp)
        }

        Spacer(Modifier.weight(1.6f))
    }
}

@Composable
private fun FieldLabel(text: String) {
    Text(
        text = text,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        fontSize = 14.sp,
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 4.dp, bottom = 6.dp)
    )
}

@Composable
private fun LoginTextField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    keyboardType: KeyboardType,
    isPassword: Boolean = false
) {
    TextField(
        value = value,
        onValueChange = onValueChange,
        modifier = Modifier.fillMaxWidth(),
        placeholder = { Text(placeholder) },
        singleLine = true,
        shape = RoundedCornerShape(50),
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        visualTransformation =
            if (isPassword) PasswordVisualTransformation() else VisualTransformation.None,
        colors = TextFieldDefaults.colors(
            focusedContainerColor = MaterialTheme.colorScheme.surfaceVariant,
            unfocusedContainerColor = MaterialTheme.colorScheme.surfaceVariant,
            focusedTextColor = MaterialTheme.colorScheme.onSurface,
            unfocusedTextColor = MaterialTheme.colorScheme.onSurface,
            focusedPlaceholderColor = MaterialTheme.colorScheme.onSurface,
            unfocusedPlaceholderColor = MaterialTheme.colorScheme.onSurface,
            cursorColor = MaterialTheme.colorScheme.onSurface,
            // Hide the underline indicator so the field reads as a clean pill.
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
            disabledIndicatorColor = Color.Transparent
        )
    )
}

/**
 * "Scan / lens" logo: an open ring with a center dot and a cluster of
 * squares dispersing to the right. Drawn with Canvas so it tints from a
 * single [color] and stays crisp at any size.
 */
@Composable
private fun ContourLogo(color: Color, modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val cx = w * 0.42f
        val cy = h * 0.5f
        val radius = w * 0.30f
        val ring = w * 0.055f

        // Open ring (gap on the right where the pixels spill out).
        drawArc(
            color = color,
            startAngle = 40f,
            sweepAngle = 280f,
            useCenter = false,
            topLeft = Offset(cx - radius, cy - radius),
            size = Size(radius * 2, radius * 2),
            style = Stroke(width = ring)
        )

        // Center dot.
        drawCircle(color = color, radius = w * 0.045f, center = Offset(cx, cy))

        // Dispersing pixel cluster to the right of the center dot.
        val unit = w * 0.075f          // grid step
        val square = unit * 0.62f      // square side
        val originX = cx + unit * 1.4f
        // grid[row] with columns marked as filled — center row is the "beam".
        val grid = listOf(
            intArrayOf(0, 0, 1, 0), // r = -2
            intArrayOf(1, 1, 0, 0), // r = -1
            intArrayOf(1, 1, 1, 1), // r =  0 (aligned with center dot)
            intArrayOf(1, 1, 0, 0), // r = +1
            intArrayOf(0, 0, 1, 0)  // r = +2
        )
        grid.forEachIndexed { rowIndex, cols ->
            val row = rowIndex - 2
            cols.forEachIndexed { col, filled ->
                if (filled == 1) {
                    val px = originX + col * unit
                    val py = cy + row * unit
                    drawRect(
                        color = color,
                        topLeft = Offset(px - square / 2, py - square / 2),
                        size = Size(square, square)
                    )
                }
            }
        }
    }
}

@Preview(name = "Login • Dark", showBackground = true)
@Composable
private fun LoginScreenDarkPreview() {
    KworkTheme(darkTheme = true) {
        LoginScreen()
    }
}

@Preview(name = "Login • Light", showBackground = true)
@Composable
private fun LoginScreenLightPreview() {
    KworkTheme(darkTheme = false) {
        LoginScreen()
    }
}
