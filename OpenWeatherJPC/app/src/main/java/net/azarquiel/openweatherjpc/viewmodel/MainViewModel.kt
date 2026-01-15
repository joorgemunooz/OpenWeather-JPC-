package net.azarquiel.openweatherjpc.viewmodel

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import kotlinx.coroutines.Dispatchers.Main
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import net.azarquiel.openweatherjpc.model.Dia
import net.azarquiel.openweatherjpc.model.JsonGrande
import java.net.URL


class MainViewModel: ViewModel() {
    private val _dias = MutableLiveData<List<Dia>>()
    val dias: LiveData<List<Dia>> = _dias

    init {
        getDias()
    }

    private fun getDias() {
        GlobalScope.launch {
            val jsonTxt = URL("https://api.openweathermap.org/data/2.5/forecast?q=Toledo,es&units=metric&mode=json&APPID=601c9db344b44f9774ef76a4c07979b1&lang=sp").readText(Charsets.UTF_8)

            launch(Main) {
                // hacer algo con el objeto json
                val jsonGrande: JsonGrande? = Gson().fromJson(jsonTxt, JsonGrande::class.java)
                Log.d("jorge", jsonGrande!!.list[0].toString())
                _dias.value = jsonGrande!!.list
            }
        }

    }
}