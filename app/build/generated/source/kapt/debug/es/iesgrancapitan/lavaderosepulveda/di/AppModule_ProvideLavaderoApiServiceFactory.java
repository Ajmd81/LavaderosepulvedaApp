package es.iesgrancapitan.lavaderosepulveda.di;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import es.iesgrancapitan.lavaderosepulveda.data.remote.api.LavaderoApiService;
import javax.annotation.processing.Generated;
import javax.inject.Provider;
import retrofit2.Retrofit;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava"
})
public final class AppModule_ProvideLavaderoApiServiceFactory implements Factory<LavaderoApiService> {
  private final Provider<Retrofit> retrofitProvider;

  public AppModule_ProvideLavaderoApiServiceFactory(Provider<Retrofit> retrofitProvider) {
    this.retrofitProvider = retrofitProvider;
  }

  @Override
  public LavaderoApiService get() {
    return provideLavaderoApiService(retrofitProvider.get());
  }

  public static AppModule_ProvideLavaderoApiServiceFactory create(
      Provider<Retrofit> retrofitProvider) {
    return new AppModule_ProvideLavaderoApiServiceFactory(retrofitProvider);
  }

  public static LavaderoApiService provideLavaderoApiService(Retrofit retrofit) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideLavaderoApiService(retrofit));
  }
}
