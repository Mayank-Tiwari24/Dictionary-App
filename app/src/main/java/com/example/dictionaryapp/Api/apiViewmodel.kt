package com.example.dictionaryapp.Api

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dictionaryapp.ApiModel.DictionaryModelItem
import kotlinx.coroutines.launch

class apiViewmodel(
    private val repositry: Repositry = Repositry()
):ViewModel(){
    //cooment

    val wordMeaning = MutableLiveData<List<DictionaryModelItem>>()

    val error = MutableLiveData<String>()

    fun fetchWordMeaning(word:String){
        viewModelScope.launch {

            val result = repositry.getWordMeaning(word)
            result.onSuccess { data ->
                wordMeaning.postValue(data)

            }
            result.onFailure{ error ->
                this@apiViewmodel.error.postValue(error.message)

            }

        }
    }
}