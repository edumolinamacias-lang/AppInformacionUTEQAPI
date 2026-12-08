package com.uteq.software.appinformacionuteq.adapter
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.uteq.software.appinformacionuteq.*
import com.uteq.software.appinformacionuteq.model.Issue

class IssueAdapter(private val datos:List<Issue>):RecyclerView.Adapter<IssueAdapter.Holder>(){
 class Holder(v:View):RecyclerView.ViewHolder(v){val titulo:TextView=v.findViewById(R.id.titulo);val meta:TextView=v.findViewById(R.id.meta);val fecha:TextView=v.findViewById(R.id.fecha);val doi:TextView=v.findViewById(R.id.doi);val portada:ImageView=v.findViewById(R.id.portada)}
 override fun onCreateViewHolder(p:ViewGroup,t:Int)=Holder(LayoutInflater.from(p.context).inflate(R.layout.item_issue,p,false));override fun getItemCount()=datos.size
 override fun onBindViewHolder(h:Holder,pos:Int){val x=datos[pos];h.titulo.text=x.titulo;h.meta.text="Vol. ${x.volumen} · Núm. ${x.numero} · ${x.anio}";h.fecha.text=x.fecha;h.doi.text=x.doi;Glide.with(h.portada).load(x.portada).placeholder(android.R.drawable.ic_menu_gallery).error(android.R.drawable.ic_menu_gallery).into(h.portada);h.itemView.setOnClickListener{it.context.startActivity(Intent(it.context,PubsActivity::class.java).putExtra("issue_id",x.id).putExtra("titulo",x.titulo))}}
}
