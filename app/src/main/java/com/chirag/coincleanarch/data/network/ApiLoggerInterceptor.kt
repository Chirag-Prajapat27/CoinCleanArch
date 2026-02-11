package com.chirag.coincleanarch.data.network

import okhttp3.Interceptor
import okhttp3.Response

class ApiLoggerInterceptor : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val request = chain.request()
        println("API Request: ${request.method} ${request.url}")
        val response = chain.proceed(request)
        val body = response.peekBody(Long.MAX_VALUE).string()
        println("API Response: $body")
        return response
    }
}
