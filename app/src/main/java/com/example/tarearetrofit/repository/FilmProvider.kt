package com.example.tarearetrofit.repository

import com.example.tarearetrofit.recyclerview.Character
import com.example.tarearetrofit.recyclerview.Film
import com.example.tarearetrofit.retrofit.StarWarsApi

class FilmProvider(private val api: StarWarsApi) {
    suspend fun getFilm(id: Int): Result<com.example.tarearetrofit.recyclerview.Film>
    {
        try
        {
            val character: com.example.tarearetrofit.recyclerview.Film = api.getFilms(id)
            return Result.success(character)
        }
        catch (e: Exception)
        {
            return Result.failure(e)
        }
    }


    suspend fun getFilms(id: Int): Result<List<com.example.tarearetrofit.recyclerview.Film>>{
        try{
            val lista : MutableList<com.example.tarearetrofit.recyclerview.Film> = mutableListOf()
            for (i in 1..id){
                val character: Film = api.getFilms(i)
                lista.add(character)
            }
            return Result.success(lista)
        }catch (e: Exception){
            return Result.failure(e)
        }
    }
}