package com.avmstudio.citymanager

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewScreenSizes
import com.avmstudio.citymanager.presentation.ui.theme.CityManagerTheme
import dagger.hilt.android.AndroidEntryPoint

import android.annotation.SuppressLint

import android.widget.Toast

import androidx.annotation.DrawableRes

import androidx.compose.foundation.layout.Box

import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api

import androidx.compose.material3.MaterialTheme

import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults

import androidx.compose.runtime.rememberCoroutineScope

import androidx.compose.ui.Alignment

import androidx.compose.ui.graphics.Color

import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext


import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AssignmentTurnedIn
import androidx.compose.material.icons.filled.Home

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CityManagerTheme {
                CityManagerApp()
            }
        }
    }
}

@PreviewScreenSizes
@Composable
fun CityManagerApp() {
    var currentDestination by rememberSaveable { mutableStateOf(AppDestinations.HOME) }
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    NavigationSuiteScaffold(

        navigationSuiteItems = {
            AppDestinations.entries.forEach {
                item(
                    icon = {
                        when (it.icon) {
                            is Icono.Recurso -> Icon(
                                painter = painterResource(it.icon.id),
                                contentDescription =  it.label
                            )
                            is Icono.Vector -> Icon(
                                imageVector = it.icon.imageVector,
                                contentDescription =  it.label
                            )
                        }
                    },
                    label = { Text(it.label) },
                    selected = it == currentDestination,
                    onClick = { currentDestination = it }
                )
            }
        }
    ) {

        when (currentDestination) {
            AppDestinations.HOME -> MiPantalla("Inicio", currentDestination)
            AppDestinations.FAVORITES -> MiPantalla("Reportes", currentDestination)
            AppDestinations.PROFILE -> MiPantalla("Perfil", currentDestination)
        }



    }
}

@Composable
fun PerfilScreen() {

    //MiPantalla("Perfil")
}

@Composable
fun FavoritosScreen() {

    //MiPantalla("Favoritos")
}

@Composable
fun HomeScreen() {

    //MiPantalla("Inicio")
}
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MiPantalla(pantalla : String, currentDestination: AppDestinations ) {
    val context = LocalContext.current
    Scaffold(
        topBar = {
            TopAppBar(
                title = {Text("$pantalla")},
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = Color.White
                )
            )
        },
        floatingActionButton = {
            when (currentDestination) {
                AppDestinations.HOME -> {

                }

                AppDestinations.FAVORITES -> {
                    FloatingActionButton(
                        onClick = { /* acción */ }
                    ) {
                        Icon(Icons.Default.Add, contentDescription = "Agregar")
                    }
                }
                AppDestinations.PROFILE -> {

                }
            }
        }

    ) {innerPadding ->

        Box(
            modifier = Modifier.fillMaxSize(), // ocupa toda la pantalla
            contentAlignment = Alignment.Center // 🔥 centra todo lo que esté dentro
        ) {

            Button(
                onClick = {
                    Toast.makeText(context, "Click en $pantalla", Toast.LENGTH_SHORT).show()
                }
            ) {
                Text("Hola desde $pantalla")
            }
        }
    }
}

enum class AppDestinations(
    val label: String,
    val icon: Icono,
) {
    HOME("Inicio", Icono.Vector(Icons.Default.Home)),
    FAVORITES("Reportes", Icono.Vector(Icons.Default.AssignmentTurnedIn)),
    PROFILE("Perfil", Icono.Vector(Icons.Default.AccountCircle)),
}
sealed class Icono {
    data class Recurso(@DrawableRes val id: Int) : Icono()
    data class Vector(val imageVector: ImageVector) : Icono()
}


@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    CityManagerTheme {
        Greeting("Android")
    }
}