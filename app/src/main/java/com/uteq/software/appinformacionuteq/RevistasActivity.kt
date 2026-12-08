package com.uteq.software.appinformacionuteq
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.uteq.software.appinformacionuteq.adapter.RevistaAdapter
import com.uteq.software.appinformacionuteq.data.Api
import com.uteq.software.appinformacionuteq.data.configurarLista
import com.uteq.software.appinformacionuteq.model.Revista
import org.json.JSONArray

class RevistasActivity:AppCompatActivity(){private val datos=mutableListOf<Revista>();private val adaptador=RevistaAdapter(datos);override fun onCreate(b:Bundle?){super.onCreate(b);configurarLista("Revistas científicas",adaptador){cargar()};cargar()};private fun cargar(){val estado=findViewById<TextView>(R.id.estado);estado.text="Cargando revistas…";Api.cancelar(this,this);Api.get(this,this,"journals.php",{arr->datos.clear();for(i in 0 until arr.length())arr.optJSONObject(i)?.let{datos.add(Revista.desde(it))};adaptador.notifyDataSetChanged();estado.text=if(datos.isEmpty())"Sin revistas · Tocar para actualizar" else "${datos.size} revistas · Tocar para actualizar"},{estado.text="$it · Tocar para reintentar"})};override fun onDestroy(){Api.cancelar(this,this);super.onDestroy()}}
