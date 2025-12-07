package com.example.submissiondicodinggithub.data.retrofit

import com.example.submissiondicodinggithub.data.respons.DetailUserResponse
import com.example.submissiondicodinggithub.data.respons.GithubResponse
import com.example.submissiondicodinggithub.data.respons.ItemsItem
import retrofit2.Call
import retrofit2.http.*

interface ApiService {

    @GET("search/users")
    fun getAkun(@Query("q") query: String): Call<GithubResponse>

    @GET("users/{username}")
    fun getDetailAkun(@Path("username") username: String): Call<DetailUserResponse>

    @GET("users/{username}/followers")
    fun getPengikut(@Path("username") username: String): Call<List<ItemsItem>>

    @GET("users/{username}/following")
    fun getMengikuti(@Path("username") username: String): Call<List<ItemsItem>>




}