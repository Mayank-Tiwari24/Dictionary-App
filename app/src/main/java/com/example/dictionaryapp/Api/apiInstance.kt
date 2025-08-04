package com.example.dictionaryapp.Api

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object apiInstance {

    val baseurl = "https://api.dictionaryapi.dev/"

  private fun getInstance(): Retrofit {
     return Retrofit.Builder().baseUrl(baseurl)
          .addConverterFactory(GsonConverterFactory.create())
          .build()
  }


    val dictionaryapi: apiInterface = getInstance().create(apiInterface::class.java)


}