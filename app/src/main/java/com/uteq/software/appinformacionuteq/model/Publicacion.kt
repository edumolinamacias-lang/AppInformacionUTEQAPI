package com.uteq.software.appinformacionuteq.model
import org.json.JSONObject
import com.uteq.software.appinformacionuteq.Enlaces

data class Publicacion(val titulo:String,val seccion:String,val autores:String,val fecha:String,val doi:String,val resumen:String,val pdf:String,val html:String) {
 companion object {
  fun desde(j:JSONObject):Publicacion {
   val a=j.optJSONArray("authors")
   val autores=(0 until (a?.length()?:0)).mapNotNull { a?.optJSONObject(it)?.optString("nombres") }.filter{it.isNotBlank()}.joinToString(", ")
   return Publicacion(j.optString("title"),j.optString("section"),autores,j.optString("date_published"),j.optString("doi"),j.optString("abstract"),formato(j,"PDF"),formato(j,"HTML"))
  }
  private fun formato(j:JSONObject,tipo:String):String { val g=j.optJSONArray("galeys")?:return ""; for(i in 0 until g.length()){val x=g.optJSONObject(i)?:continue; val u=x.optString("UrlViewGalley"); if(x.optString("label").equals(tipo,true)&&Enlaces.seguro(u)) return u}; return "" }
 }
}
