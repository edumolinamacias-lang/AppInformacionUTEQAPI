package com.uteq.software.appinformacionuteq.adapter
import android.app.AlertDialog
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.text.HtmlCompat
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton
import com.uteq.software.appinformacionuteq.*
import com.uteq.software.appinformacionuteq.model.Publicacion

class PublicacionAdapter(private val datos:List<Publicacion>):RecyclerView.Adapter<PublicacionAdapter.Holder>(){
 class Holder(v:View):RecyclerView.ViewHolder(v){val titulo:TextView=v.findViewById(R.id.titulo);val seccion:TextView=v.findViewById(R.id.seccion);val autores:TextView=v.findViewById(R.id.autores);val fecha:TextView=v.findViewById(R.id.fecha);val doi:TextView=v.findViewById(R.id.doi);val pdf:MaterialButton=v.findViewById(R.id.pdf);val html:MaterialButton=v.findViewById(R.id.html)}
 override fun onCreateViewHolder(p:ViewGroup,t:Int)=Holder(LayoutInflater.from(p.context).inflate(R.layout.item_pub,p,false));override fun getItemCount()=datos.size
 override fun onBindViewHolder(h:Holder,pos:Int){val x=datos[pos];h.titulo.text=x.titulo;h.seccion.text=x.seccion;h.autores.text=x.autores;h.fecha.text=x.fecha;h.doi.text=x.doi;h.pdf.isEnabled=x.pdf.isNotBlank();h.html.isEnabled=x.html.isNotBlank();h.pdf.setOnClickListener{Enlaces.descargar(it.context,x.pdf)};h.html.setOnClickListener{it.context.startActivity(Intent(it.context,HtmlActivity::class.java).putExtra("url",x.html))};h.itemView.setOnClickListener{AlertDialog.Builder(it.context).setTitle(x.titulo).setMessage(HtmlCompat.fromHtml(x.resumen,HtmlCompat.FROM_HTML_MODE_LEGACY)).setPositiveButton("Cerrar",null).show()}}
}
