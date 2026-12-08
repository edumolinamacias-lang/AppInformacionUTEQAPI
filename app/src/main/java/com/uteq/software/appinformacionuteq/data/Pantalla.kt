package com.uteq.software.appinformacionuteq.data

import android.view.View
import android.widget.ImageButton
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.uteq.software.appinformacionuteq.R

fun AppCompatActivity.configurarLista(
    titulo: String,
    adaptador: RecyclerView.Adapter<*>,
    recargar: () -> Unit
) {
    setContentView(R.layout.activity_lista)
    findViewById<TextView>(R.id.encabezado).text = titulo

    // La pantalla principal no muestra flecha; las pantallas internas sí.
    findViewById<ImageButton>(R.id.btnVolver).apply {
        visibility = if (this@configurarLista.isTaskRoot) View.GONE else View.VISIBLE
        setOnClickListener { this@configurarLista.finish() }
    }

    findViewById<TextView>(R.id.estado).setOnClickListener { recargar() }
    findViewById<RecyclerView>(R.id.lista).apply {
        layoutManager = LinearLayoutManager(this@configurarLista)
        adapter = adaptador
        setHasFixedSize(false)
    }
}
