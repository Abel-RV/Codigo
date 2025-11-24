package com.codelab.proyectoab.ui.screens

import android.widget.Toast
import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.codelab.proyectoab.MainScreen
import com.codelab.proyectoab.R
import java.nio.file.WatchEvent

@Composable
fun inicioScreen(){
        val context = LocalContext.current
        Column(modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 50.dp, vertical = 50.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Image(
                        painter = painterResource(R.drawable.albacete_balompie),
                        contentDescription = null,
                        modifier = Modifier.height(120.dp).width(120.dp)
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                        text = stringResource(R.string.titulo_inicio),
                        style = MaterialTheme.typography.headlineMedium
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                        text = stringResource(R.string.descripcion_inicio),
                        style = MaterialTheme.typography.bodyMedium
                )
                Spacer(modifier = Modifier.height(16.dp))


                Text(
                        text = stringResource(R.string.anio_fundacion),
                        style = MaterialTheme.typography.bodySmall
                )
                Text(
                        text = stringResource(R.string.numero_socios),
                        style = MaterialTheme.typography.bodySmall
                )
                Text(
                        text = stringResource(R.string.nombre_estadio),
                        style = MaterialTheme.typography.bodySmall
                )

                Spacer(modifier = Modifier.height(16.dp))

                Button(onClick = {
                        Toast.makeText(context,"Aqui se deberia mostrar la plantilla, pero todavia no lo hace",
                                Toast.LENGTH_SHORT).show()
                }, modifier = Modifier.fillMaxWidth().heightIn(min=48.dp)) {
                        Text(stringResource(R.string.boton_ver_plantilla))
                }



        }
}