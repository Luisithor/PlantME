package com.utl.dario

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.utl.dario.ui.theme.DarioTheme
import com.utl.dario.R

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            DarioTheme {
                MonsteraCareScreen()
            }
        }
    }
}

val AccentGreen = Color(0xFF4CAF50)
val DarkText = Color(0xFF333333)
val LightGrayText = Color(0xFF666666)
val BackgroundWhite = Color(0xFFFFFFFF)

@Composable
fun MonsteraCareScreen() {
    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(BackgroundWhite)
                .padding(innerPadding)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(id = R.drawable.plant),
                contentDescription = "Monstera Deliciosa",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(300.dp)
                    .clip(RoundedCornerShape(bottomStart = 24.dp, bottomEnd = 24.dp)),
                contentScale = ContentScale.Crop // Recorta la imagen para que llene el espacio
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Monstera Deliciosa",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = DarkText,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 24.dp)
            )

            Text(
                text = "Planta del Queso Suizo",
                fontSize = 18.sp,
                fontWeight = FontWeight.Normal,
                color = LightGrayText,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(top = 4.dp, bottom = 24.dp)
            )

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Acerca de tu Monstera",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = DarkText,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )
                    Text(
                        text = "La Monstera Deliciosa, también conocida como 'Planta del Queso Suizo', es una planta tropical popular por sus grandes hojas brillantes que desarrollan distintivas perforaciones a medida que maduran. Es originaria de las selvas tropicales del sur de México y América Central, lo que la hace ideal para interiores por su adaptabilidad y su belleza escultural.",
                        fontSize = 16.sp,
                        color = LightGrayText,
                        lineHeight = 24.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Tips de Cuidado",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = DarkText,
                        modifier = Modifier.padding(bottom = 12.dp)
                    )

                    CareTip(title = "Luz", description = "Luz brillante e indirecta. Evita el sol directo que puede quemar sus hojas.")
                    CareTip(title = "Riego", description = "Riega cuando los 2-3 cm superiores de la tierra estén secos. Asegúrate de que tenga buen drenaje.")
                    CareTip(title = "Humedad", description = "Disfruta de alta humedad. Rocía sus hojas regularmente o usa un humidificador.")
                    CareTip(title = "Tierra", description = "Sustrato bien drenado y rico en materia orgánica.")
                    CareTip(title = "Temperatura", description = "Ideal entre 18-29°C. No tolera corrientes de aire frío.")
                    CareTip(title = "Limpieza", description = "Limpia el polvo de sus hojas con un paño húmedo para que respiren mejor.")
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
fun CareTip(title: String, description: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            painter = painterResource(id = R.drawable.ic_leaf_solid),
            contentDescription = null, 
            tint = AccentGreen,
            modifier = Modifier.size(24.dp)
        )
        Spacer(modifier = Modifier.width(12.dp))
        Column {
            Text(
                text = title,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = DarkText
            )
            Text(
                text = description,
                fontSize = 14.sp,
                color = LightGrayText,
                lineHeight = 20.sp
            )
        }
    }
}


@Preview(showBackground = true, widthDp = 360)
@Composable
fun MonsteraCarePreview() {
    DarioTheme {
        MonsteraCareScreen()
    }
}