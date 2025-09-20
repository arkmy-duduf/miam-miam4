package com.example.miammiam4.di

import android.content.Context
import com.example.miammiam4.data.AppDatabase
import com.example.miammiam4.repository.InventoryRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
  @Provides @Singleton
  fun provideDb(@ApplicationContext ctx: Context) = AppDatabase.get(ctx)

  @Provides @Singleton
  fun provideRepo(db: AppDatabase) = InventoryRepository(db.itemDao())
}
