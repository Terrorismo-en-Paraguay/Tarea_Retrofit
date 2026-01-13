package com.example.tarearetrofit.repository

import com.example.tarearetrofit.recyclerview.Character
import com.example.tarearetrofit.retrofit.StarWarsApi

class FilmProvider(private val api: StarWarsApi) {
    suspend fun getCharacter(id: Int): Result<com.example.tarearetrofit.recyclerview.Character>
    {
        try
        {
            val character: com.example.tarearetrofit.recyclerview.Character = api.getCharacter(id)
            return Result.success(character)
        }
        catch (e: Exception)
        {
            return Result.failure(e)
        }
    }


    suspend fun getCharacters(id: Int): Result<List<com.example.tarearetrofit.recyclerview.Character>>{
        try{
            val lista : MutableList<com.example.tarearetrofit.recyclerview.Character> = mutableListOf()
            for (i in 1..id){
                val character: Character = api.getCharacter(i)
                lista.add(character)
            }
            return Result.success(lista)
        }catch (e: Exception){
            return Result.failure(e)
        }
    }
}