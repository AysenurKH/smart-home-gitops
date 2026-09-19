package com.example.lab1
import com.example.lab1.BuildConfig
import okhttp3.Interceptor
import okhttp3.Response

class RequestHandler : Interceptor{

    override fun intercept(chain: Interceptor.Chain): Response {

        val originalReq = chain.request();
        /*
            This is used for adding headers to the outgoing GET request
         */
        val newRequest = originalReq.newBuilder().addHeader("Authorization", "Bearer ${BuildConfig.GITHUB_TOKEN}").addHeader("Accept", "application/vnd.github+json").build();

        return chain.proceed(newRequest);
    }
}