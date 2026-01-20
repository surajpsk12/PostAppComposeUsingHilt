package com.surajvanshsv.postappcomposewithhilt.di

import com.surajvanshsv.postappcomposewithhilt.retrofit.ApiInterface
import com.surajvanshsv.postappcomposewithhilt.retrofit.RetrofitInstance
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideRetrofitInstance() : RetrofitInstance {
        return RetrofitInstance()
    }

    @Provides
    @Singleton
    fun provideApiService(retrofitInstance: RetrofitInstance) : ApiInterface {
        return retrofitInstance.api
    }

}