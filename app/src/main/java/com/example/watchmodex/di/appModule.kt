package com.example.watchmodex.di

import com.example.watchmodex.api.ApiService
import com.example.watchmodex.common.BASE_URL
import com.example.watchmodex.repo.Repo
import com.example.watchmodex.repoImpl.RepoImpl
import com.example.watchmodex.viewModel.MyViewModel
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.adapter.rxjava3.RxJava3CallAdapterFactory
import retrofit2.converter.gson.GsonConverterFactory

val appModule = module {


    single<OkHttpClient> {
        val logging = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }
        OkHttpClient.Builder().addInterceptor(logging).build()

    }



    single<Retrofit> {

        Retrofit.Builder().baseUrl(BASE_URL).client(get<OkHttpClient>())
            .addConverterFactory(GsonConverterFactory.create())
            .addCallAdapterFactory(RxJava3CallAdapterFactory.create())
            .build()

    }

    single<ApiService> { get<Retrofit>().create(ApiService::class.java) }

    single<Repo> { RepoImpl(get<ApiService>()) }

    viewModel { MyViewModel(get<Repo>()) }


}