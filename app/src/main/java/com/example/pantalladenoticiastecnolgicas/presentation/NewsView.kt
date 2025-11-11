package com.example.pantalladenoticiastecnolgicas.presentation

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.pantalladenoticiastecnolgicas.data.model.Article
import com.example.pantalladenoticiastecnolgicas.ui.theme.PantallaDeNoticiasTecnológicasTheme

@Composable
fun NewsView(
    modifier: Modifier = Modifier,
    padding: PaddingValues,
    viewModel: NewsViewModel = viewModel(),
    autoLoad: Boolean = true
) {
    // observar los estados del ViewModel
    val articles by viewModel.articles.collectAsState()
    val error by viewModel.error.collectAsState()
    val loading by viewModel.loading.collectAsState()

    LaunchedEffect(Unit) {
        if (autoLoad) viewModel.loadArticles()
    }

    //Muestra un indicador de carga mientras se obtienen los datos
    if(loading == true) {
        CircularProgressIndicator(modifier = Modifier.padding(padding).padding(16.dp))
    }

    if (error != null) {
        Text("Error: $error", modifier = modifier.padding(padding).padding(16.dp))
    } else {
        LazyColumn(modifier = modifier.padding(padding)) {
            items(articles) { item ->
                ArticleRowView(article = item)
            }
        }
    }
}

@Composable
fun ArticleRowView(
    article: Article,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Text(text = article.title)
        article.description?.let {
            Text(text = it, modifier = Modifier.padding(top = 4.dp))
        }
    }
    HorizontalDivider()
}

@Preview(showBackground = true)
@Composable
fun NewsViewPreview() {
    PantallaDeNoticiasTecnológicasTheme {
        Scaffold(modifier = Modifier.fillMaxSize()) { paddingValues ->
            // en preview evitamos autoLoad para no ejecutar red
            NewsView(padding = paddingValues, autoLoad = false)
        }
    }
}
