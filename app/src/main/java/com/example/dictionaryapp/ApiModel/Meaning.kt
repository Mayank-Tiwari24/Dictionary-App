package com.example.dictionaryapp.ApiModel

data class Meaning(
    val definitions: List<Definition>,
    val partOfSpeech: String
)