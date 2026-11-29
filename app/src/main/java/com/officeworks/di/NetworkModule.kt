package com.officeworks.di

import com.officeworks.BuildConfig
import com.officeworks.data.remote.CatalogueApi
import com.officeworks.data.repository.CatalogueRepository
import com.officeworks.data.repository.CatalogueRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    @Singleton
    abstract fun bindCatalogueRepository(implementation: CatalogueRepositoryImpl): CatalogueRepository
}

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {
    @Provides
    @Singleton
    fun provideRetrofit(): Retrofit = Retrofit.Builder()
        .baseUrl(BuildConfig.CATALOGUE_API_BASE_URL.trimEnd('/') + "/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    @Provides
    @Singleton
    fun provideCatalogueApi(retrofit: Retrofit): CatalogueApi =
        retrofit.create(CatalogueApi::class.java)
}
