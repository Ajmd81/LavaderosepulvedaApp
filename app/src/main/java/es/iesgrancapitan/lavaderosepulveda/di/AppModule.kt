package es.iesgrancapitan.lavaderosepulveda.di

import android.content.Context
import androidx.room.Room
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import es.iesgrancapitan.lavaderosepulveda.BuildConfig
import es.iesgrancapitan.lavaderosepulveda.data.local.LavaderoDatabase
import es.iesgrancapitan.lavaderosepulveda.data.local.dao.CitaDao
import es.iesgrancapitan.lavaderosepulveda.data.remote.api.LavaderoApiService
import es.iesgrancapitan.lavaderosepulveda.data.repository.CitaRepositoryImpl
import es.iesgrancapitan.lavaderosepulveda.domain.repository.CitaRepository
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit
import javax.inject.Singleton

/**
 * Módulo de Hilt para proporcionar dependencias de la aplicación
 */
@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    /**
     * Proporciona la base de datos Room
     */
    @Provides
    @Singleton
    fun provideLavaderoDatabase(
        @ApplicationContext context: Context
    ): LavaderoDatabase {
        return Room.databaseBuilder(
            context,
            LavaderoDatabase::class.java,
            LavaderoDatabase.DATABASE_NAME
        )
            .fallbackToDestructiveMigration()
            .build()
    }

    /**
     * Proporciona el DAO de citas
     */
    @Provides
    @Singleton
    fun provideCitaDao(database: LavaderoDatabase): CitaDao {
        return database.citaDao()
    }

    /**
     * Proporciona OkHttpClient con interceptor de logging
     */
    @Provides
    @Singleton
    fun provideOkHttpClient(): OkHttpClient {
        val loggingInterceptor = HttpLoggingInterceptor().apply {
            level = if (BuildConfig.DEBUG) {
                HttpLoggingInterceptor.Level.BODY
            } else {
                HttpLoggingInterceptor.Level.NONE
            }
        }

        return OkHttpClient.Builder()
            .addInterceptor(loggingInterceptor)
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .writeTimeout(30, TimeUnit.SECONDS)
            .build()
    }

    /**
     * Proporciona Retrofit
     */
    @Provides
    @Singleton
    fun provideRetrofit(okHttpClient: OkHttpClient): Retrofit {
        return Retrofit.Builder()
            .baseUrl(BuildConfig.BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    /**
     * Proporciona el servicio API
     */
    @Provides
    @Singleton
    fun provideLavaderoApiService(retrofit: Retrofit): LavaderoApiService {
        return retrofit.create(LavaderoApiService::class.java)
    }

    /**
     * Proporciona el repositorio de citas
     */
    @Provides
    @Singleton
    fun provideCitaRepository(
        api: LavaderoApiService,
        citaDao: CitaDao
    ): CitaRepository {
        return CitaRepositoryImpl(api, citaDao)
    }
    
    /**
     * Proporciona el contexto de la aplicación
     */
    @Provides
    @Singleton
    fun provideContext(@ApplicationContext context: Context): Context {
        return context
    }
}
