package com.example.dictionaryapp.Api

import com.example.dictionaryapp.ApiModel.DictionaryModel
import com.example.dictionaryapp.ApiModel.DictionaryModelItem
import java.util.Dictionary

class Repositry {

   suspend fun getWordMeaning(word:String) : Result<List<DictionaryModelItem>> {
        return try {

            val response = apiInstance.dictionaryapi.dictionary(word)

            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!)
            } else{
                Result.failure(Exception("Failed to fetch word meaning"))
            }
        } catch (e: Exception) {
            Result.failure(e)
            }
        }
    }
