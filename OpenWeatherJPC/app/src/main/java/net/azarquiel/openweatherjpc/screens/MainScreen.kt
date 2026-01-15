package net.azarquiel.openweatherjpc.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults.topAppBarColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import net.azarquiel.openweatherjpc.R
import net.azarquiel.openweatherjpc.model.Dia
import net.azarquiel.openweatherjpc.viewmodel.MainViewModel


@Composable
fun MainScreen( viewModel: MainViewModel) {
    Scaffold(
        topBar = { CustomTopBar() },
        content = { padding ->
            CustomContent(padding, viewModel)
        }
    )
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomTopBar() {
    TopAppBar(
        title = { Text(text = "Title") },
        colors = topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primary,
            titleContentColor = MaterialTheme.colorScheme.background
        )
    )
}
@Composable
fun CustomContent(padding: PaddingValues, viewModel: MainViewModel) {
    val dias by viewModel.dias.observeAsState(listOf())
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(padding),)
    {
        // a pintaaarrrr sabiendo que estamos en column
        LazyColumn(
            Modifier.background(colorResource(R.color.azuloscuro)),
        ) {
            items(dias?: emptyList()) { dia ->
                CardDia(dia)
            }
        }

    }
}

@Composable
fun CardDia(dia: Dia) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(6.dp, 3.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = colorResource(R.color.azulc),
            contentColor = colorResource(R.color.azuloscuro)),
    ) {
        Row(
            modifier = Modifier.padding(10.dp).fillMaxWidth(),
        ) {
            AsyncImage(
                model = "http://openweathermap.org/img/wn/${dia.weather[0].icon}@4x.png",
                contentDescription = "Description  Image",
                modifier = Modifier.weight(1.8f)
            )

            Column(
                modifier = Modifier.weight(5f).fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
            )
            {
                Text(
                    text = "${dia.dt_txt}",
                    fontSize = 14.sp
                )
                Text(
                    text = "${dia.weather[0].description}",
                    fontSize = 16.sp
                )

            }
            Column(
                modifier = Modifier.weight(2f),
                horizontalAlignment = Alignment.End,
            )
            {
                Text(
                    text = "${dia.main.temp_max}º",
                    color = Color.Red
                )
                Text(
                    text = "${dia.main.temp_min}º",
                    color = Color.Blue
                )
                Text(text = "${dia.pop}%")
            }
        }
    }
}


