package com.surajvanshsv.postappcomposewithhilt.retrofit

import retrofit2.http.GET

interface ApiInterface {

    @GET("posts")
    suspend fun getPosts() : List<Post>

}