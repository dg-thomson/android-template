package com.android.di

import android.net.ConnectivityManager
import com.android.data.api.ApiCallHandler
import com.android.data.api.ConnectivityChecker
import com.android.data.api.CreditScoreApi
import com.android.data.api.CreditScoreApi.Companion.BASE_URL
import com.android.data.api.DndSpellApi
import com.android.data.mapper.CreditReportInfoMapper
import com.android.data.mapper.CreditScoreMapper
import com.android.data.mapper.DndSpellMapper
import com.android.data.repository.CreditScoreRepositoryImpl
import com.android.data.repository.DndSpellRepositoryImpl
import com.android.data.source.creditScore.CreditScoreRemoteDataSource
import com.android.data.source.creditScore.CreditScoreRemoteDataSourceImpl
import com.android.data.source.dndSpell.DndSpellRemoteDataSource
import com.android.data.source.dndSpell.DndSpellRemoteDataSourceImpl
import com.android.domain.repository.CreditScoreRepository
import com.android.domain.repository.DndSpellRepository
import com.squareup.moshi.Moshi
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import java.util.concurrent.TimeUnit

val dataModule =
    module {
        // Api
        single<OkHttpClient> { buildOkHttpClient() }
        single<CreditScoreApi> { buildRetrofitInstance(client = get()) }
        single<DndSpellApi> { buildDndSpellRetrofitInstance(client = get()) }

        factory { ApiCallHandler(connectivityChecker = get()) }
        factory {
            ConnectivityChecker(
                connectivityManager =
                    androidContext().getSystemService(
                        ConnectivityManager::class.java,
                    ),
            )
        }

        // Mapper
        factory { CreditReportInfoMapper() }
        factory { CreditScoreMapper(creditReportInfoMapper = get()) }
        factory { DndSpellMapper() }

        // Repository
        single<CreditScoreRepository> {
            CreditScoreRepositoryImpl(
                creditScoreRemoteDataSource = get(),
                creditScoreMapper = get(),
            )
        }
        single<DndSpellRepository> {
            DndSpellRepositoryImpl(
                dndSpellRemoteDataSource = get(),
                dndSpellMapper = get(),
            )
        }

        // Data Source
        single<CreditScoreRemoteDataSource> {
            CreditScoreRemoteDataSourceImpl(
                creditScoreApi = get(),
                apiCallHandler = get(),
            )
        }
        single<DndSpellRemoteDataSource> {
            DndSpellRemoteDataSourceImpl(
                dndSpellApi = get(),
                apiCallHandler = get(),
            )
        }
    }

fun buildRetrofitInstance(
    client: OkHttpClient,
    baseUrl: String = BASE_URL,
): CreditScoreApi =
    Retrofit
        .Builder()
        .client(client)
        .baseUrl(baseUrl)
        .addConverterFactory(MoshiConverterFactory.create(buildMoshi()))
        .build()
        .create(CreditScoreApi::class.java)

private val userAgentInterceptor = Interceptor { chain ->
    chain.proceed(
        chain.request().newBuilder()
            .header("User-Agent", System.getProperty("http.agent") ?: "Android")
            .build()
    )
}

fun buildOkHttpClient(): OkHttpClient =
    OkHttpClient
        .Builder()
        .addInterceptor(userAgentInterceptor)
        .retryOnConnectionFailure(true)
        .connectTimeout(30, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .writeTimeout(30, TimeUnit.SECONDS)
        .build()

fun buildDndSpellRetrofitInstance(client: OkHttpClient): DndSpellApi =
    Retrofit
        .Builder()
        .client(client)
        .baseUrl(DndSpellApi.BASE_URL)
        .addConverterFactory(MoshiConverterFactory.create(buildMoshi()))
        .build()
        .create(DndSpellApi::class.java)

fun buildMoshi(): Moshi = Moshi.Builder().build()
