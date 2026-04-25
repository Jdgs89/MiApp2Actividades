package com.miapp.dosactividades

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.miapp.dosactividades.ui.theme.MiAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MiAppTheme {
                ActivityOneScreen(
                    onNavigateToSecond = { nombre ->
                        val intent = Intent(this, SecondActivity::class.java)
                        intent.putExtra(SecondActivity.EXTRA_NOMBRE, nombre)
                        startActivity(intent)
                    }
                )
            }
        }
    }
}

@Composable
fun ActivityOneScreen(
    onNavigateToSecond: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var nombre by remember { mutableStateOf("") }
    var visible by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) { visible = true }

    val alpha by animateFloatAsState(
        targetValue = if (visible) 1f else 0f,
        animationSpec = tween(durationMillis = 800),
        label = "fade"
    )

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF0D1B2A),
                        Color(0xFF1B2838),
                        Color(0xFF0D1B2A)
                    )
                )
            )
    ) {
        // Círculo decorativo superior
        Box(
            modifier = Modifier
                .size(280.dp)
                .offset(x = (-60).dp, y = (-60).dp)
                .clip(RoundedCornerShape(50))
                .background(
                    Brush.radialGradient(
                        colors = listOf(
                            Color(0xFF00E5C7).copy(alpha = 0.15f),
                            Color.Transparent
                        )
                    )
                )
        )

        // Círculo decorativo inferior
        Box(
            modifier = Modifier
                .size(220.dp)
                .align(Alignment.BottomEnd)
                .offset(x = 60.dp, y = 60.dp)
                .clip(RoundedCornerShape(50))
                .background(
                    Brush.radialGradient(
                        colors = listOf(
                            Color(0xFF6C63FF).copy(alpha = 0.12f),
                            Color.Transparent
                        )
                    )
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 28.dp)
                .alpha(alpha),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // Badge "Actividad 1"
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(20.dp))
                    .background(Color(0xFF00E5C7).copy(alpha = 0.15f))
                    .padding(horizontal = 16.dp, vertical = 6.dp)
            ) {
                Text(
                    text = stringResource(R.string.badge_actividad_uno),
                    color = Color(0xFF00E5C7),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold,
                    letterSpacing = 2.sp
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Título principal
            Text(
                text = stringResource(R.string.titulo_bienvenida),
                color = Color.White,
                fontSize = 34.sp,
                fontWeight = FontWeight.ExtraBold,
                textAlign = TextAlign.Center,
                lineHeight = 42.sp
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Subtítulo
            Text(
                text = stringResource(R.string.subtitulo_bienvenida),
                color = Color(0xFFB0BEC5),
                fontSize = 15.sp,
                textAlign = TextAlign.Center,
                lineHeight = 22.sp
            )

            Spacer(modifier = Modifier.height(40.dp))

            // Divisor decorativo
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Box(
                    Modifier
                        .weight(1f)
                        .height(1.dp)
                        .background(Color(0xFF00E5C7).copy(alpha = 0.3f))
                )
                Text(
                    text = "  ✦  ",
                    color = Color(0xFF00E5C7),
                    fontSize = 10.sp
                )
                Box(
                    Modifier
                        .weight(1f)
                        .height(1.dp)
                        .background(Color(0xFF00E5C7).copy(alpha = 0.3f))
                )
            }

            Spacer(modifier = Modifier.height(36.dp))

            // Campo de texto para nombre
            OutlinedTextField(
                value = nombre,
                onValueChange = { nombre = it },
                label = {
                    Text(
                        text = stringResource(R.string.label_nombre),
                        color = Color(0xFF78909C)
                    )
                },
                placeholder = {
                    Text(
                        text = stringResource(R.string.placeholder_nombre),
                        color = Color(0xFF455A64)
                    )
                },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    focusedBorderColor = Color(0xFF00E5C7),
                    unfocusedBorderColor = Color(0xFF37474F),
                    cursorColor = Color(0xFF00E5C7),
                    focusedContainerColor = Color(0xFF0D1B2A).copy(alpha = 0.5f),
                    unfocusedContainerColor = Color(0xFF0D1B2A).copy(alpha = 0.5f)
                ),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(20.dp))

            // Botón principal
            Button(
                onClick = {
                    val nombreFinal = nombre.ifBlank {
                        "Visitante"
                    }
                    onNavigateToSecond(nombreFinal)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF00E5C7)
                ),
                elevation = ButtonDefaults.buttonElevation(
                    defaultElevation = 0.dp,
                    pressedElevation = 4.dp
                )
            ) {
                Text(
                    text = stringResource(R.string.btn_ir_actividad_dos),
                    color = Color(0xFF0D1B2A),
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 0.5.sp
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Hint al usuario
            Text(
                text = stringResource(R.string.hint_nombre_opcional),
                color = Color(0xFF546E7A),
                fontSize = 12.sp,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ActivityOnePreview() {
    MiAppTheme {
        ActivityOneScreen(onNavigateToSecond = {})
    }
}
