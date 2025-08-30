package br.com.fiap.navegar.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import br.com.fiap.navegar.ui.theme.NavegarTheme


@Composable
fun HomeScreen(
    controleNavegacao: NavHostController
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF2196F3))
    ){
        Text(
            modifier = Modifier
                .safeContentPadding(),
            text = "Tela home",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White

        )
        Button(
            onClick = {
                controleNavegacao.navigate("produtos")
            },
            modifier = Modifier
                .align(Alignment.Center)
        ) {
            Text(
                text = "Ir para produtos"
            )
        }
    }
}

@Preview
@Composable
private fun HomeScreenPreview() {
    NavegarTheme {
        //HomeScreen(controleNavegacao)
    }
}