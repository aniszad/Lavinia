package com.az.lavinia.di

import android.content.Context
import com.az.lavinia.data.local.MySharedPreferences
import com.az.lavinia.data.remote.FirebaseAuth
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object AdminAuthModule {
    @Provides
    fun provideFirebaseAuth(): FirebaseAuth {
        return FirebaseAuth()
    }

    @Provides
    fun provideMySharedPreferences(context: Context): MySharedPreferences {
        return MySharedPreferences(context)
    }

}