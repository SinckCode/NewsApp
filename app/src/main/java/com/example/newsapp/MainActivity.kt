package com.example.newsapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.newsapp.ui.theme.NewsAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NewsAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    // 👉 Renderiza TU composable aquí:
                    NewsScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

/* ------------ TU ÚNICO COMPOSABLE DE PANTALLA ------------ */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NewsScreen(modifier: Modifier = Modifier) {
    var query by remember { mutableStateOf("") }
    val selectedTab = 0

    // Datos de ejemplo locales
    data class News(val id: Int, val title: String, val date: String)
    val latestNews = remember {
        listOf(
            News(1, "El presidente de EE.UU. no muestra signos de arrepentimiento...", "feb 08 · 2024"),
            News(2, "Bañarse en la piscina del desierto de Cleopatra", "feb 08 · 2024"),
            News(3, "Gigantes tecnológicos anuncian alianza histórica", "feb 07 · 2024")
        )
    }
    val worldNews = remember {
        listOf(
            News(101, "El presidente de EE.UU. no muestra signos...", "hace 2 h"),
            News(102, "Bañarse en la piscina del desierto de Cleopatra", "hace 5 h"),
            News(103, "Gigantes tecnológicos", "ayer"),
            News(104, "El rover de Marte envía nueva imagen", "ayer"),
            News(105, "Hallazgo arqueológico en Perú", "hace 3 días"),
            News(106, "Nueva ruta marítima polar", "hace 4 días")
        )
    }

    // Helpers locales para no salirnos de "un solo composable" a nivel público
    @Composable
    fun SectionTitle(text: String) {
        Text(
            text = text,
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
            modifier = Modifier.padding(start = 16.dp, top = 16.dp, bottom = 8.dp)
        )
    }
    @Composable
    fun NewsCard(n: News, modifier: Modifier = Modifier) {
        Column(
            modifier = modifier
                .clip(RoundedCornerShape(16.dp))
                .background(MaterialTheme.colorScheme.surfaceVariant)
                .padding(10.dp)
        ) {
            // Placeholder para imagen (se agrega después)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(80.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color(0xFFE5E5E5))
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = n.title,
                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = n.date,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }

    Column(modifier = modifier.fillMaxSize()) {
        // “TopBar” simple como parte del contenido
        TextField(
            value = query,
            onValueChange = { query = it },
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
                .height(48.dp),
            placeholder = { Text("Buscar") },
            singleLine = true,
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Buscar") },
            colors = TextFieldDefaults.colors(
                focusedContainerColor = MaterialTheme.colorScheme.surfaceVariant,
                unfocusedContainerColor = MaterialTheme.colorScheme.surfaceVariant,
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent
            ),
            shape = RoundedCornerShape(24.dp)
        )

        // Tabs
        TabRow(selectedTabIndex = selectedTab, divider = {}) {
            Tab(selected = true, onClick = {}, enabled = true, text = { Text("Noticias") })
            Tab(selected = false, onClick = {}, enabled = false, text = { Text("Eventos") })
            Tab(selected = false, onClick = {}, enabled = false, text = { Text("Clima") })
        }

        // Últimas noticias
        SectionTitle("Últimas noticias")
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(latestNews) { n ->
                NewsCard(
                    n,
                    modifier = Modifier
                        .width(220.dp)
                        .height(140.dp)
                )
            }
        }

        // Alrededor del mundo
        SectionTitle("Alrededor del mundo")
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            items(worldNews) { n ->
                NewsCard(
                    n,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(160.dp)
                )
            }
        }
    }
}

/* Preview */
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun NewsPreview() {
    NewsAppTheme { NewsScreen() }
}
