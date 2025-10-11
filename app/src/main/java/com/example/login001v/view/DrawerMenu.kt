package com.example.login001v.view

import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Agriculture
import androidx.compose.material.icons.filled.Cookie
import androidx.compose.material.icons.filled.Fastfood
import androidx.compose.material.icons.filled.LunchDining
import androidx.compose.material.icons.filled.Whatshot
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable

fun DrawerMenu(
    username:String,
    navController: NavController
) { //inicio fun drawer

    Column(
        modifier = Modifier.fillMaxSize()
    ){ //inicio contenido column
        Box( //inicio box
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp) //densidad de pixeles
                .background(MaterialTheme.colorScheme.primary) //del theme, q es el package
        ) { //inicio contenido box
            Text(
                text = "Categorías user: $username"
                , style = MaterialTheme.typography.headlineSmall
                , color = MaterialTheme.colorScheme.onPrimary
                , modifier = Modifier
                                .align(Alignment.BottomStart)
            )
        }//fin box
    //items del column
        //LazyColumn: Lista de elementos que se desplazan verticalmente
        LazyColumn(modifier = Modifier.weight(1f)){
            item { //item 1
                NavigationDrawerItem(
                    label = {Text("anborguesa klasica")}
                    ,selected = false
                    , onClick = {
                        val nombre = Uri.encode( "anborguesa klasica")
                        val precio = "5000"
                        navController.navigate("ProductoFormScreen/$nombre/$precio") //envia los parametros y navega a esa pagina lol
                    }//fin onclick
                    ,icon = { Icon(Icons.Default.Fastfood, contentDescription = "klasica") }
                )//fin navigation
            } //fin item 1

            item { //item 2
                NavigationDrawerItem(
                    label = {Text("anborguesa MRD")}
                    ,selected = false
                    , onClick = {
                        val nombre = Uri.encode( "anborguesa MRD")
                        val precio = "1000"
                        navController.navigate("ProductoFormScreen/$nombre/$precio") //envia los parametros y navega a esa pagina lol
                    }//fin onclick
                    ,icon = { Icon(Icons.Default.LunchDining, contentDescription = "MRD") }
                )//fin navigation
            } //fin item 2

            item { //item 3
                NavigationDrawerItem(
                    label = {Text("anborguesa bakan")}
                    ,selected = false
                    , onClick = {
                        val nombre = Uri.encode( "anborguesa bakan")
                        val precio = "7000"
                        navController.navigate("ProductoFormScreen/$nombre/$precio") //envia los parametros y navega a esa pagina lol
                    }//fin onclick
                    ,icon = { Icon(Icons.Default.Cookie, contentDescription = "bakan") }
                )//fin navigation
            } //fin item 3

            item { //item 4
                NavigationDrawerItem(
                    label = {Text("anborguesa ctm")}
                    ,selected = false
                    , onClick = {
                        val nombre = Uri.encode( "anborguesa ctm")
                        val precio = "6500"
                        navController.navigate("ProductoFormScreen/$nombre/$precio") //envia los parametros y navega a esa pagina lol
                    }//fin onclick
                    ,icon = { Icon(Icons.Default.Whatshot, contentDescription = "ctm") }
                )//fin navigation
            } //fin item 4

            item { //item 5
                NavigationDrawerItem(
                    label = {Text("anborguesa BBC")}
                    ,selected = false
                    , onClick = {
                        val nombre = Uri.encode( "anborguesa BBC")
                        val precio = "8000"
                        navController.navigate("ProductoFormScreen/$nombre/$precio") //envia los parametros y navega a esa pagina lol
                    }//fin onclick
                    ,icon = { Icon(Icons.Default.Agriculture, contentDescription = "BBC") }
                )//fin navigation
            } //fin item 5

        }//fin lazy 1

        //Footer
        Text(
            text="@ 2025 burgir app"
            , style = MaterialTheme.typography.bodySmall
            , modifier = Modifier
                .fillMaxWidth()
                .padding(15.dp)
            , textAlign = TextAlign.Center
        )

    }//fin column

} //fin fun drawermenu


@Preview(showBackground = true)
@Composable


fun DrawerMenuPreview(){
    val navController = androidx.navigation.compose.rememberNavController()
    DrawerMenu(username = "Usuario Prueba", navController = navController)
}