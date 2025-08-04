package com.example.dictionaryapp.ApiModel

data class DictionaryModelItem(
    val meanings: List<Meaning>,
    val origin: String,

    val phonetic: String,
    val phonetics: List<Phonetic>,
    val word: String
)