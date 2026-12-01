package servando.contreras.composepokedex_contrerasjimenezservando.data.retrofit

import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import java.util.concurrent.TimeUnit

object RetrofitClient {
    private const val BASE_URL = "https://pokeapi.co/api/v2"

    private val okHttpClient = OkHttpClient.Builder().connectTimeout(30, TimeUnit.SECONDS).readTimeout(30, TimeUnit.SECONDS).addInterceptor(
        HttpLoggingInterceptor().apply{
            level = HttpLoggingInterceptor.Level.BODY
        }).build()


    private val json = Json{ ignoreUnknownKeys = true }

    val apiService: ApiService by lazy {
        Retrofit.Builder().baseUrl(BASE_URL).client(okHttpClient).addConverterFactory(json.asConverterFactory("application/json".toMediaType())).build().create(
            ApiService::class.java)
    }
}