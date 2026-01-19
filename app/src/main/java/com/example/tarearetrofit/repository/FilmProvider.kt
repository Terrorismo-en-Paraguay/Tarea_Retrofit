package com.example.tarearetrofit.repository

import android.net.Uri
import com.example.tarearetrofit.recyclerview.Character
import com.example.tarearetrofit.recyclerview.Film
import com.example.tarearetrofit.retrofit.StarWarsApi

class FilmProvider(private val api: StarWarsApi) {
    suspend fun getFilm(id: Int): Result<com.example.tarearetrofit.recyclerview.Film>
    {
        try
        {
            val character: com.example.tarearetrofit.recyclerview.Film = api.getFilm(id)
            return Result.success(character)
        }
        catch (e: Exception)
        {
            return Result.failure(e)
        }
    }


    suspend fun getFilms(id: ArrayList<String>): Result<List<com.example.tarearetrofit.recyclerview.Film>>{
        try{
            val lista : MutableList<com.example.tarearetrofit.recyclerview.Film> = mutableListOf()
            for (film in id) {
                val idd = Uri.parse(film)
                val segments = idd.pathSegments
                if (segments.isNotEmpty()){
                    val idstr = segments.last()
                    val films: Film = api.getFilm(idstr.toInt())
                    lista.add(films)
                }

            }
            return Result.success(lista)
        }catch (e: Exception){
            return Result.failure(e)
        }
    }
}