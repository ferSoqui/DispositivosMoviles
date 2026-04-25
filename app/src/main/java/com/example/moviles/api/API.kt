package com.example.moviles.api

import android.util.Log

class API {
    private val service = RetrofitHelper.getRetrofitService()

    suspend fun getImgenAleatoria(): String{
        val response = service.imagenAleatoria()
        val msg: String
        if(response.body()?.status.equals("success")) {
            msg = response.body()?.message ?: ""
        }else{
            msg = "Fail"
        }
        Log.d("API_PRUEBA", "status es" + response.body()?.status)
        Log.d("API_PRUEBA", "message es" + response.body()?.message)
        return msg
    }

    suspend fun getListImagenes(raza : String): List<String> {
        val response = service.listaImagenesDePerrosPorRaza(raza)
        if (response.body()?.status.equals("success")){
            if(response.body()?.message !=null){
                for (url in response.body()?.message!!){
                    Log.d("INFORMACION", "url actual es $url")
                }
            }
            return response.body()?.message ?: emptyList()
        }else{
            return emptyList<String>()
        }
    }



}