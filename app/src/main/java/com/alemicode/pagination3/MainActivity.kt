package com.alemicode.pagination3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.paging.ExperimentalPagingApi
import androidx.paging.LoadState
import androidx.paging.compose.collectAsLazyPagingItems
import coil.compose.AsyncImage
import com.alemicode.pagination3.ui.HomeViewModel
import com.alemicode.pagination3.ui.theme.Pagination3Theme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalPagingApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val homeViewModel: HomeViewModel by viewModels()
            val imageItems = homeViewModel.getAllImages.collectAsLazyPagingItems()
            Pagination3Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Box(
                        modifier =
                            Modifier
                                .fillMaxSize()
                                .padding(innerPadding),
                    ) {
                        LazyColumn {
                            items(imageItems.itemCount) { index ->
                                val item = imageItems[index]
                                item?.let {
                                    AsyncImage(
                                        modifier =
                                            Modifier
                                                .height(300.dp)
                                                .fillMaxWidth()
                                                .border(
                                                    width = 1.dp,
                                                    color = Color.Black,
                                                    shape = RoundedCornerShape(5.dp),
                                                ),
                                        model = it.urls.regular,
                                        contentDescription = it.id,
                                        contentScale = ContentScale.Crop,
                                        placeholder = painterResource(R.drawable.placeholder),
                                    )
                                }
                            }
                            imageItems.apply {
                                when {
                                    loadState.refresh is LoadState.Loading -> {
                                        item { Text("Loading...") }
                                    }

                                    loadState.append is LoadState.Loading -> {
                                        item { Text("Loading More items ...") }
                                    }

                                    loadState.refresh is LoadState.Error -> {
                                        val e = imageItems.loadState.refresh as LoadState.Error
                                        item { Text("Error: ${e.error.localizedMessage}") }
                                    }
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
fun Greeting(
    name: String,
    modifier: Modifier = Modifier,
) {
    Text(
        text = "Hello $name!",
        modifier = modifier,
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Pagination3Theme {
        Greeting("Android")
    }
}