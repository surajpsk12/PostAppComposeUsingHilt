package com.surajvanshsv.postappcomposewithhilt.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.surajvanshsv.postappcomposewithhilt.repo.PostRepository
import com.surajvanshsv.postappcomposewithhilt.retrofit.Post
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class PostViewModel @Inject constructor(
    private val repository: PostRepository
) : ViewModel() {
    // jab hame read only data mill raha to isko pahle private variable me store karte hai ,
// aur uska get() function se usko read karne ka ways dete hia
// stateflow live data ki tarah hia jo value rakhta (view holder)  hia aur emits karta hai jab koi collect karta hai
    // iss private variable ko iss file se sirf update kiya jaa sakta hia , aur koi aur file se nai


    private val _posts = MutableStateFlow<List<Post>>(emptyList()) // private and stores
    val posts : MutableStateFlow<List<Post>> get() = _posts  // public get function to  read values


    init {
        fetchPosts()
    }

    fun fetchPosts(){
        viewModelScope.launch {
            _posts.value  = repository.getPosts()  // repo se get post call kiye aur usko private variable me store kar diye
        }
    }

}