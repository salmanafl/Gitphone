package com.example.submissiondicodinggithub.ui

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.submissiondicodinggithub.data.respons.GithubResponse
import com.example.submissiondicodinggithub.data.respons.ItemsItem
import com.example.submissiondicodinggithub.data.retrofit.ApiConfig
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainViewModel : ViewModel(){

    private val _akun = MutableLiveData<List<ItemsItem>>()
    val AKUN: LiveData<List<ItemsItem>> = _akun

    private val _isloading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isloading

    private var Akun = MutableLiveData<String>()

    companion object{
        private const val TAG = "MainViewModel"
        private const val USERNAME = "salman"
    }

    init {
        findAkun(USERNAME)
    }

    fun setAkun(namaAkun: String){
        Akun.value = namaAkun
        findAkun(namaAkun)
    }

    private fun findAkun(akun: String){
        _isloading.value = true
        val client = ApiConfig.getApiService().getAkun(akun)
        client.enqueue(object : Callback<GithubResponse> {
            override fun onResponse(
                call: Call<GithubResponse>,
                response: Response<GithubResponse>
            ) {
                _isloading.value = false
                if (response.isSuccessful){
                    val responseBody = response.body()
                    if (responseBody != null) {
                        _akun.value = response.body()?.items as List<ItemsItem>?
                    }
                } else {
                    Log.e(TAG, "onFailure: ${response.message()}")
                }
            }

            override fun onFailure(call: Call<GithubResponse>, t: Throwable) {
                _isloading.value = false
                Log.e(TAG, "onFailure: ${t.message.toString()}")
            }
        })
    }

}