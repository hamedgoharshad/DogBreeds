package com.hamed.breeds.data

import com.hamed.breeds.domain.BreedsRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import retrofit2.Retrofit
import retrofit2.create

@Module
@InstallIn(SingletonComponent::class)
internal abstract class BreedsDataModule {
    @Binds
    abstract fun bindRepository(implementation: BreedsRepositoryImpl): BreedsRepository

    companion object {
        @Provides
        @Singleton
        fun provideService(retrofit: Retrofit): BreedsService = retrofit.create()
    }
}
