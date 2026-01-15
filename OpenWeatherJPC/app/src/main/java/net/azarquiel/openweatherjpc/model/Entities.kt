package net.azarquiel.openweatherjpc.model

import com.google.gson.annotations.SerializedName

data class JsonGrande(
    var list:List<Dia>
)
data class Dia(
    var dt_txt: String,
    var main: Temperatura,
    var weather: List<PronoIco>,
    @SerializedName("lluvia")
    var pop: Double)
data class Temperatura(var temp_max: Double, var temp_min: Double)
data class PronoIco(var description:String, var icon:String)