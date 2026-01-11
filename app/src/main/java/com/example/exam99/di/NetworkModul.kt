package com.example.exam99.di

import com.example.exam99.data.remote.AuthApi
import com.example.exam99.data.remote.AuthApiService
import com.example.exam99.data.remote.ProductApi
import com.example.exam99.data.remote.ProductApiService
import com.example.exam99.data.repository.AuthRepositoryIml
import com.example.exam99.data.repository.ProductRepositoryIml
import com.example.exam99.domain.repository.AuthRepository
import com.example.exam99.domain.repository.ProductRepository
import com.example.exam99.domain.usecase.AuthUseCase
import com.example.exam99.domain.usecase.GwtUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModul {

    @Provides
    @Singleton
    fun provideApi():ProductApi
    {
        return  ProductApiService.create()
    }

    @Provides
    @Singleton
    fun provideRepository(productApi: ProductApi):ProductRepository
    {
        return ProductRepositoryIml(productApi)
    }

    @Provides
    @Singleton
    fun provideusecase(productRepository: ProductRepository):GwtUseCase
    {
        return  GwtUseCase(productRepository)
    }

    @Provides
    @Singleton
    fun provideauthapi():AuthApi
    {
        return AuthApiService.create()
    }

    @Provides
    @Singleton
    fun provideAuthRepository(authApi: AuthApi):AuthRepository
    {
        return AuthRepositoryIml(authApi)
    }


    @Provides
    @Singleton
    fun provideAthUseCase(authRepository: AuthRepository):AuthUseCase
    {
        return AuthUseCase(authRepository)
    }


}