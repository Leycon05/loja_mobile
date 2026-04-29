package com.example.loja.ui.theme

// Importações necessárias para o funcionamento do tema, cores, tipografia e compatibilidade
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

// Definição das cores para o tema escuro (variantes de roxo e rosa)
val Purple80 = Color(0xFFD0BCFF)
val PurpleGrey80 = Color(0xFFCCC2DC)
val Pink80 = Color(0xFFEFB8C8)

// Definição das cores para o tema claro (tons mais escuros de roxo e rosa)
val Purple40 = Color(0xFF6650a4)
val PurpleGrey40 = Color(0xFF625b71)
val Pink40 = Color(0xFF7D5260)

// Configuração da tipografia padrão do aplicativo
val Typography = Typography(
    bodyLarge = TextStyle(
        fontFamily = FontFamily.Default, // Fonte padrão do sistema
        fontWeight = FontWeight.Normal, // Peso da fonte normal
        fontSize = 16.sp,               // Tamanho do texto em 16sp
        lineHeight = 24.sp,             // Altura da linha em 24sp
        letterSpacing = 0.5.sp          // Espaçamento entre letras
    )
)

// Esquema de cores para o modo escuro
private val DarkColorScheme = darkColorScheme(
    primary = Purple80,      // Cor primária
    secondary = PurpleGrey80, // Cor secundária
    tertiary = Pink80        // Cor terciária para detalhes
)

// Esquema de cores para o modo claro
private val LightColorScheme = lightColorScheme(
    primary = Purple40,      // Cor primária
    secondary = PurpleGrey40, // Cor secundária
    tertiary = Pink40        // Cor terciária para detalhes
)

// Função Composable que define o tema global do aplicativo
@Composable
fun LojaTheme(
    darkTheme: Boolean = isSystemInDarkTheme(), // Detecta se o sistema está no modo escuro
    dynamicColor: Boolean = true,               // Habilita cores dinâmicas (Android 12+)
    content: @Composable () -> Unit             // Conteúdo que será renderizado dentro do tema
) {
    // Lógica para decidir qual esquema de cores usar
    val colorScheme = when {
        // Se cores dinâmicas estiverem ativas e a versão do Android for S (12) ou superior
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            // Usa as cores do sistema Android para criar um tema dinâmico
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        // Se o modo escuro estiver ativo, usa o DarkColorScheme definido acima
        darkTheme -> DarkColorScheme
        // Caso contrário, usa o LightColorScheme
        else -> LightColorScheme
    }

    // Aplica as configurações ao MaterialTheme do Jetpack Compose
    MaterialTheme(
        colorScheme = colorScheme, // Define o esquema de cores escolhido
        typography = Typography,   // Define a tipografia
        content = content          // Renderiza o conteúdo do aplicativo
    )
}