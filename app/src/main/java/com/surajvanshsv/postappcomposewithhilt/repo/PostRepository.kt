package com.surajvanshsv.postappcomposewithhilt.repo

import com.surajvanshsv.postappcomposewithhilt.retrofit.ApiInterface
import com.surajvanshsv.postappcomposewithhilt.retrofit.Post
import javax.inject.Inject

class PostRepository @Inject constructor(
    private val apiInterface: ApiInterface
) {

    suspend fun getPosts() : List<Post>{
        return apiInterface.getPosts()
    }

}