package com.example.submissiondicodinggithub.ui.detail

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.submissiondicodinggithub.data.respons.DetailUserResponse
import com.example.submissiondicodinggithub.data.respons.ItemsItem
import com.example.submissiondicodinggithub.data.retrofit.ApiConfig
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class UserDetailViewModel : ViewModel() {
    private val _userDetails = MutableLiveData<DetailUserResponse>()
    val userdetail: LiveData<DetailUserResponse> = _userDetails

    private val _userFollowers = MutableLiveData<List<ItemsItem>>()
    val userFollower: LiveData<List<ItemsItem>> = _userFollowers

    private val _userFollowings = MutableLiveData<List<ItemsItem>>()
    val userFollowing : LiveData<List<ItemsItem>> = _userFollowings

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    companion object{
        private const val TAG = "UserDetailViewModel"
    }

    fun finduserDetail(user: String){
        _isLoading.value = true
        val client = ApiConfig.getApiService().getDetailAkun(user)
        client.enqueue(object : Callback<DetailUserResponse>{
            override fun onResponse(
                call: Call<DetailUserResponse>,
                response: Response<DetailUserResponse>
            ) {
                _isLoading.value = false
                if (response.isSuccessful){
                    _userDetails.value = response.body()
                } else {
                    Log.e(TAG, "onFailure: ${response.message()}")
                }
            }

            override fun onFailure(call: Call<DetailUserResponse>, t: Throwable) {
                _isLoading.value = false
                Log.e(TAG, "onFailure: ${t.message.toString()}")
            }
        })
    }

    fun findFollower(user: String){
        _isLoading.value = true
        val client = ApiConfig.getApiService().getPengikut(user)
        client.enqueue(object : Callback<List<ItemsItem>>{
            override fun onResponse(
                call: Call<List<ItemsItem>>,
                response: Response<List<ItemsItem>>
            ) {
                _isLoading.value = false
                if (response.isSuccessful){
                    _userFollowers.value = response.body()
                } else {
                    Log.e(TAG, "onFailure: find follower ${response.message()}")
                }
            }

            override fun onFailure(call: Call<List<ItemsItem>>, t: Throwable) {
                Log.e(TAG, "onFailure: ${t.message.toString()}")
            }
        })
    }

    fun findFollowing(user: String){
        _isLoading.value = true
        val client = ApiConfig.getApiService().getMengikuti(user)
        client.enqueue(object : Callback<List<ItemsItem>>{
            override fun onResponse(
                call: Call<List<ItemsItem>>,
                response: Response<List<ItemsItem>>
            ) {
                _isLoading.value = false
                if (response.isSuccessful){
                    _userFollowings.value = response.body()
                } else {
                    Log.e(TAG, "onFailure: find following ${response.message()}")
                }
            }

            override fun onFailure(call: Call<List<ItemsItem>>, t: Throwable) {
                Log.e(TAG, "onFailure: ${t.message.toString()}")
            }
        })
    }
}