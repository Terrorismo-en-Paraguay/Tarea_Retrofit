package com.example.tarearetrofit.repository

import com.example.tarearetrofit.retrofit.StarWarsApi
import com.example.tarearetrofit.recyclerview.Character

class CharacterProvider(private val api: StarWarsApi)
{
    suspend fun getCharacter(id: Int): Result<Character>
    {
        try
        {
            val character: Character = api.getCharacter(id)
            return Result.success(character)
        }
        catch (e: Exception)
        {
            return Result.failure(e)
        }
    }


    suspend fun getCharacters(id: Int): Result<List<Character>>{
        try{
            val lista : MutableList<Character> = mutableListOf()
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