package com.example.playjuegos

import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar

class NewPlayer : AppCompatActivity() {

    // 2. AÑADE EL MÉTODO onCreate PARA CARGAR EL LAYOUT
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Esta línea conecta la clase con el archivo de diseño newplayer.xml
        setContentView(R.layout.newplayer)

        val toolbar: Toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_settings -> {
                Toast.makeText(this, "Has pulsado Ajustes", Toast.LENGTH_SHORT).show()
                true
            }
            R.id.action_buscar -> {
                Toast.makeText(this, "Has pulsado Buscar", Toast.LENGTH_SHORT).show()
                true
            }
            R.id.action_add -> {
                Toast.makeText(this, "Has pulsado Añadir", Toast.LENGTH_SHORT).show()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}
