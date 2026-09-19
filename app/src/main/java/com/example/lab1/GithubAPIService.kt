package com.example.lab1
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import com.example.lab1.GithubAPI
import com.example.lab1.GithubAPIService
import com.example.lab1.IssueComment
import com.example.lab1.PullRequest
import okhttp3.OkHttpClient

import retrofit2.create

object GithubAPIService {

    private val baseUrl = "https://api.github.com/"

    /*
        Retrofit.Builder() creates a Retrofit object.
        .baseUrl() method states that all API requests start with a specific address, in our case it's "https://api.github.com/".
        .addConverterFactory( GsonCon.. .create() ) takes the JSON object sent by github, converts it to Kotlin data classes. Although we never specify
        which type of data class the conversion should happen to, Retrofit can apparently tell by the return type of the methods defined undder the
        interface that we want it to implement. For example, the return type for the method that fethces pull requests is List<PullRequest>.


        GithubAPI::class.java commands Retrofit to create an implementation of methods inside GithubAPI interface.

        lazy keyword means "do not create a connection with the API until we need it." This ensures android doesn't automatically
        create a connection as soon as this file is loaded.

        the "api" varaible here is what is returned from the .create() method.
        .create() method comes from Retrofit. Retrofit creates an object that impelents the GithubAPI interface and returns that object.
        Therefore, we can do api dot iterface's methods.

        client variable, creates a http client to be used during api calls.
     */
    private val client = OkHttpClient.Builder()
        .addInterceptor(RequestHandler()).build()


    val api: GithubAPI by lazy {
        Retrofit.Builder()

            .baseUrl(baseUrl).client(client).addConverterFactory(GsonConverterFactory.create()).build().create(GithubAPI::class.java);


    }
}