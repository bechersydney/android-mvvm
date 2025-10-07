package com.project.myproject.boilerplate.core.data

import okhttp3.Interceptor
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.RequestBody.Companion.toRequestBody
import okhttp3.Response
import okio.Buffer
import org.json.JSONObject

class BodyInterceptor : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {
        val originalRequest = chain.request()

        // Only modify if the request has a JSON body
        if (originalRequest.body == null ||
            originalRequest.body?.contentType()?.subtype != "json") {
            return chain.proceed(originalRequest)
        }

        // Read original JSON body
        val buffer = Buffer()
        originalRequest.body!!.writeTo(buffer)
        val oldBodyString = buffer.readUtf8()

        // Parse it and inject your common fields
        val jsonObject = JSONObject(oldBodyString)
        jsonObject.put("api_version", ApiConstant.API_VERSION)
        jsonObject.put("app_version", ApiConstant.APP_VERSION)
        jsonObject.put("device_type", ApiConstant.DEVICE_TYPE)

        // Create new request with modified JSON body
        val newBody = jsonObject.toString()
            .toRequestBody("application/json".toMediaType())

        val newRequest = originalRequest.newBuilder()
            .method(originalRequest.method, newBody)
            .build()

        return chain.proceed(newRequest)
    }
}