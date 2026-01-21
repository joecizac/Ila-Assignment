package com.ila.assignment.di

import com.ila.assignment.data.db.MockDB
import com.ila.assignment.data.repository.AppRepositoryImpl
import com.ila.assignment.domain.repository.AppRepository
import com.ila.assignment.domain.usecase.GetCategoriesUseCase
import com.ila.assignment.domain.usecase.GetListForCategoryItemUseCase
import com.ila.assignment.domain.usecase.GetStatisticsUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideMockDB(): MockDB {
        return MockDB()
    }

    @Provides
    @Singleton
    fun provideAppRepository(mockDB: MockDB): AppRepository {
        return AppRepositoryImpl(mockDB)
    }

    @Provides
    @Singleton
    fun provideGetCarouselDataUseCase(repository: AppRepository): GetCategoriesUseCase {
        return GetCategoriesUseCase(repository)
    }

    @Provides
    @Singleton
    fun provideGetListForCarouselItemUseCase(repository: AppRepository): GetListForCategoryItemUseCase {
        return GetListForCategoryItemUseCase(repository)
    }

    @Provides
    @Singleton
    fun provideGetStatisticsUseCase(): GetStatisticsUseCase {
        return GetStatisticsUseCase()
    }
}