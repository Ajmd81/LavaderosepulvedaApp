package es.iesgrancapitan.lavaderosepulveda.di;

import android.content.Context;
import androidx.room.Room;
import dagger.Module;
import dagger.Provides;
import dagger.hilt.InstallIn;
import dagger.hilt.android.qualifiers.ApplicationContext;
import dagger.hilt.components.SingletonComponent;
import es.iesgrancapitan.lavaderosepulveda.BuildConfig;
import es.iesgrancapitan.lavaderosepulveda.data.local.LavaderoDatabase;
import es.iesgrancapitan.lavaderosepulveda.data.local.dao.CitaDao;
import es.iesgrancapitan.lavaderosepulveda.data.remote.api.LavaderoApiService;
import es.iesgrancapitan.lavaderosepulveda.data.repository.CitaRepositoryImpl;
import es.iesgrancapitan.lavaderosepulveda.domain.repository.CitaRepository;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import java.util.concurrent.TimeUnit;
import javax.inject.Singleton;

/**
 * Módulo de Hilt para proporcionar dependencias de la aplicación
 */
@dagger.Module()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0004H\u0007J\u0012\u0010\f\u001a\u00020\r2\b\b\u0001\u0010\u000e\u001a\u00020\rH\u0007J\u0010\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0011H\u0007J\u0012\u0010\u0012\u001a\u00020\u00062\b\b\u0001\u0010\u000e\u001a\u00020\rH\u0007J\b\u0010\u0013\u001a\u00020\u0014H\u0007J\u0010\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0014H\u0007\u00a8\u0006\u0017"}, d2 = {"Les/iesgrancapitan/lavaderosepulveda/di/AppModule;", "", "()V", "provideCitaDao", "Les/iesgrancapitan/lavaderosepulveda/data/local/dao/CitaDao;", "database", "Les/iesgrancapitan/lavaderosepulveda/data/local/LavaderoDatabase;", "provideCitaRepository", "Les/iesgrancapitan/lavaderosepulveda/domain/repository/CitaRepository;", "api", "Les/iesgrancapitan/lavaderosepulveda/data/remote/api/LavaderoApiService;", "citaDao", "provideContext", "Landroid/content/Context;", "context", "provideLavaderoApiService", "retrofit", "Lretrofit2/Retrofit;", "provideLavaderoDatabase", "provideOkHttpClient", "Lokhttp3/OkHttpClient;", "provideRetrofit", "okHttpClient", "app_debug"})
@dagger.hilt.InstallIn(value = {dagger.hilt.components.SingletonComponent.class})
public final class AppModule {
    @org.jetbrains.annotations.NotNull()
    public static final es.iesgrancapitan.lavaderosepulveda.di.AppModule INSTANCE = null;
    
    private AppModule() {
        super();
    }
    
    /**
     * Proporciona la base de datos Room
     */
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final es.iesgrancapitan.lavaderosepulveda.data.local.LavaderoDatabase provideLavaderoDatabase(@dagger.hilt.android.qualifiers.ApplicationContext()
    @org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return null;
    }
    
    /**
     * Proporciona el DAO de citas
     */
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final es.iesgrancapitan.lavaderosepulveda.data.local.dao.CitaDao provideCitaDao(@org.jetbrains.annotations.NotNull()
    es.iesgrancapitan.lavaderosepulveda.data.local.LavaderoDatabase database) {
        return null;
    }
    
    /**
     * Proporciona OkHttpClient con interceptor de logging
     */
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final okhttp3.OkHttpClient provideOkHttpClient() {
        return null;
    }
    
    /**
     * Proporciona Retrofit
     */
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final retrofit2.Retrofit provideRetrofit(@org.jetbrains.annotations.NotNull()
    okhttp3.OkHttpClient okHttpClient) {
        return null;
    }
    
    /**
     * Proporciona el servicio API
     */
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final es.iesgrancapitan.lavaderosepulveda.data.remote.api.LavaderoApiService provideLavaderoApiService(@org.jetbrains.annotations.NotNull()
    retrofit2.Retrofit retrofit) {
        return null;
    }
    
    /**
     * Proporciona el repositorio de citas
     */
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final es.iesgrancapitan.lavaderosepulveda.domain.repository.CitaRepository provideCitaRepository(@org.jetbrains.annotations.NotNull()
    es.iesgrancapitan.lavaderosepulveda.data.remote.api.LavaderoApiService api, @org.jetbrains.annotations.NotNull()
    es.iesgrancapitan.lavaderosepulveda.data.local.dao.CitaDao citaDao) {
        return null;
    }
    
    /**
     * Proporciona el contexto de la aplicación
     */
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final android.content.Context provideContext(@dagger.hilt.android.qualifiers.ApplicationContext()
    @org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return null;
    }
}