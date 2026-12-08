package com.uteq.software.appinformacionuteq.adapter
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.core.text.HtmlCompat
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.uteq.software.appinformacionuteq.*
import com.uteq.software.appinformacionuteq.model.Revista

class RevistaAdapter(private val datos:List<Revista>):RecyclerView.Adapter<RevistaAdapter.Holder>(){
 class Holder(v:View):RecyclerView.ViewHolder(v){val titulo:TextView=v.findViewById(R.id.titulo);val sigla:TextView=v.findViewById(R.id.sigla);val descripcion:TextView=v.findViewById(R.id.descripcion);val portada:ImageView=v.findViewById(R.id.portada)}
 override fun onCreateViewHolder(p:ViewGroup,t:Int)=Holder(LayoutInflater.from(p.context).inflate(R.layout.item_revista,p,false));override fun getItemCount()=datos.size
 override fun onBindViewHolder(h:Holder,pos:Int){val x=datos[pos];h.titulo.text=x.nombre;h.sigla.text=x.sigla.uppercase();h.descripcion.text=HtmlCompat.fromHtml(x.descripcion,HtmlCompat.FROM_HTML_MODE_LEGACY).toString();Glide.with(h.portada).load(x.portada).placeholder(android.R.drawable.ic_menu_gallery).error(android.R.drawable.ic_menu_gallery).into(h.portada);h.itemView.setOnClickListener{it.context.startActivity(Intent(it.context,IssuesActivity::class.java).putExtra("journal_id",x.id).putExtra("titulo",x.nombre))}}
}
