package com.az.lavinia.di

import com.az.lavinia.data.remote.FirebaseAuth
import com.az.lavinia.data.remote.MyFirebaseFirestore
import com.az.lavinia.domain.repository.OrderRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object UserOrderModule {

    @Provides
    fun providesMyFirebaseFirestore(): MyFirebaseFirestore {
        return MyFirebaseFirestore()
    }
    @Provides
    fun provideOrderRepository(myFirebaseFirestore: MyFirebaseFirestore, firebaseAuth: FirebaseAuth): OrderRepository {
        return OrderRepository(firebaseAuth, myFirebaseFirestore)
    }
}