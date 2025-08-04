package com.example.dictionaryapp.Api

import com.example.dictionaryapp.ApiModel.DictionaryModel
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query


interface apiInterface {
    @GET("api/v2/entries/en/{word}")

    suspend fun dictionary(
        @Path("word") word: String
    ):Response<DictionaryModel>

}