package es.iesgrancapitan.lavaderosepulveda.di;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import es.iesgrancapitan.lavaderosepulveda.data.local.dao.CitaDao;
import es.iesgrancapitan.lavaderosepulveda.data.remote.api.LavaderoApiService;
import es.iesgrancapitan.lavaderosepulveda.domain.repository.CitaRepository;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
public final class AppModule_ProvideCitaRepositoryFactory implements Factory<CitaRepository> {
  private final Provider<LavaderoApiService> apiProvider;

  private final Provider<CitaDao> citaDaoProvider;

  public AppModule_ProvideCitaRepositoryFactory(Provider<LavaderoApiService> apiProvider,
      Provider<CitaDao> citaDaoProvider) {
    this.apiProvider = apiProvider;
    this.citaDaoProvider = citaDaoProvider;
  }

  @Override
  public CitaRepository get() {
    return provideCitaRepository(apiProvider.get(), citaDaoProvider.get());
  }

  public static AppModule_ProvideCitaRepositoryFactory create(
      Provider<LavaderoApiService> apiProvider, Provider<CitaDao> citaDaoProvider) {
    return new AppModule_ProvideCitaRepositoryFactory(apiProvider, citaDaoProvider);
  }

  public static CitaRepository provideCitaRepository(LavaderoApiService api, CitaDao citaDao) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideCitaRepository(api, citaDao));
  }
}
