package br.com.fiap.navegar

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavHost
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import br.com.fiap.navegar.screens.HomeScreen
import br.com.fiap.navegar.screens.ProductScreen
import br.com.fiap.navegar.ui.theme.NavegarTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NavegarTheme {
                val controleNavegacao = rememberNavController()
                NavHost(
                    // estamos dizendo ao navcontroller quem é que guarda o histórico de navegação (variável controleNavegacao)
                    navController = controleNavegacao,
                    startDestination = "primeira_tela")
                {
                    composable(route = "primeira_tela") { HomeScreen(controleNavegacao) }
                    composable(route = "produtos") {
                        ProductScreen(
                            controladorDeNavegacao = controleNavegacao,
                            modifier = Modifier
                        )
                    }
                }
            }
        }
    }
}
