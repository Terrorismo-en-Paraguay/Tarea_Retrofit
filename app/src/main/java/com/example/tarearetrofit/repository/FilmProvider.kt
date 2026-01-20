package com.example.tarearetrofit.repository

import android.net.Uri
import android.util.Log
import android.widget.Toast
import com.example.tarearetrofit.recyclerview.Character
import com.example.tarearetrofit.recyclerview.Film
import com.example.tarearetrofit.retrofit.StarWarsApi
import com.google.android.material.snackbar.Snackbar
import kotlin.toString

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
            Log.d("DEBUG", id.size.toString())
            val lista : ArrayList<Film> = ArrayList()

            for (i in 0..id.size - 1){
                Log.d("DEBUG", i.toString())
                val film = api.getFilm(id.get(i).removePrefix("https://swapi.py4e.com/api/films/").removeSuffix("/").toInt())
                Log.d("DEBUG", film.episode_id.toString())
                lista.add(i, film)
            }

            Log.d("DEBUG", lista.size.toString())

            return Result.success(lista)

        }catch (e: Exception){
            return Result.failure(e)
        }
    }
}