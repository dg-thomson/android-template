package com.android.di

import android.net.ConnectivityManager
import com.android.data.api.ApiCallHandler
import com.android.data.api.ConnectivityChecker
import com.android.data.api.CreditScoreApi
import com.android.data.api.CreditScoreApi.Companion.BASE_URL
import com.android.data.api.SpellsApi
import com.android.data.mapper.CreditReportInfoMapper
import com.android.data.mapper.CreditScoreMapper
import com.android.data.mapper.SpellsListMapper
import com.android.data.repository.CreditScoreRepositoryImpl
import com.android.data.repository.SpellsRepositoryImp
import com.android.data.source.creditScore.CreditScoreRemoteDataSource
import com.android.data.source.creditScore.CreditScoreRemoteDataSourceImpl
import com.android.data.source.creditScore.SpellsListDataSource
import com.android.data.source.creditScore.SpellsListDataSourceImp
import com.android.domain.repository.CreditScoreRepository
import com.android.domain.repository.SpellRepository
import com.squareup.moshi.Moshi
import okhttp3.OkHttpClient
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import java.util.concurrent.TimeUnit

val dataModule = module {
    // Api
    single<OkHttpClient> { buildOkHttpClient() }
    single<CreditScoreApi> { buildRetrofitInstance(client = get()) }
    single<SpellsApi> { buildSpellRetrofitInstance(client = get()) }
    factory { ApiCallHandler(connectivityChecker = get()) }
    factory {
        ConnectivityChecker(
            connectivityManager = androidContext().getSystemService(
                ConnectivityManager::class.java
            )
        )
    }

    // Mapper
    factory { CreditReportInfoMapper() }
    factory { CreditScoreMapper(creditReportInfoMapper = get()) }

    factory { SpellsListMapper() }

    // Repository
    single<CreditScoreRepository> {
        CreditScoreRepositoryImpl(
            creditScoreRemoteDataSource = get(),
            creditScoreMapper = get()
        )
    }

    single<SpellRepository> {
        SpellsRepositoryImp(
            spellsListMapper = get(),
            spellsListDataSource = get()
        )
    }

    // Data Source
    single<CreditScoreRemoteDataSource> {
        CreditScoreRemoteDataSourceImpl(
            creditScoreApi = get(),
            apiCallHandler = get()
        )
    }

    single<SpellsListDataSource> {
        SpellsListDataSourceImp(
            spellsApi = get(),
            apiCallHandler = get()
        )
    }
}

fun buildRetrofitInstance(client: OkHttpClient, baseUrl: String = BASE_URL): CreditScoreApi {
    return Retrofit.Builder()
        .client(client)
        .baseUrl(baseUrl)
        .addConverterFactory(MoshiConverterFactory.create(buildMoshi()))
        .build()
        .create(CreditScoreApi::class.java)
}

fun buildSpellRetrofitInstance(client: OkHttpClient, baseUrl: String = SpellsApi.BASE_URL): SpellsApi {
    return Retrofit.Builder()
        .client(client)
        .baseUrl(baseUrl)
        .addConverterFactory(MoshiConverterFactory.create(buildMoshi()))
        .build()
        .create(SpellsApi::class.java)
}


fun buildOkHttpClient(): OkHttpClient {
    return OkHttpClient.Builder()
        .retryOnConnectionFailure(true)
        .connectTimeout(30, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .writeTimeout(30, TimeUnit.SECONDS)
        .build()
}

fun buildMoshi(): Moshi = Moshi.Builder().build()