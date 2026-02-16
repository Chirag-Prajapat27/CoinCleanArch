package com.chirag.coincleanarch.data.remote

import android.util.Log
import okhttp3.Interceptor
import okhttp3.Response
import javax.inject.Inject

class ApiLoggerInterceptor @Inject constructor(): Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val request = chain.request()
        Log.d("API Request:", "${request.method} ${request.url}")
        val response = chain.proceed(request)
        val body = response.peekBody(Long.MAX_VALUE).string()
        Log.d("API Response:", body)

        return response
    }
}
