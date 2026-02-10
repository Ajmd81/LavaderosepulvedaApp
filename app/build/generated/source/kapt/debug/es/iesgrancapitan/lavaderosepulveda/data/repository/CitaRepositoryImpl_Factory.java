package es.iesgrancapitan.lavaderosepulveda.data.repository;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import es.iesgrancapitan.lavaderosepulveda.data.local.dao.CitaDao;
import es.iesgrancapitan.lavaderosepulveda.data.remote.api.LavaderoApiService;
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
public final class CitaRepositoryImpl_Factory implements Factory<CitaRepositoryImpl> {
  private final Provider<LavaderoApiService> apiProvider;

  private final Provider<CitaDao> citaDaoProvider;

  public CitaRepositoryImpl_Factory(Provider<LavaderoApiService> apiProvider,
      Provider<CitaDao> citaDaoProvider) {
    this.apiProvider = apiProvider;
    this.citaDaoProvider = citaDaoProvider;
  }

  @Override
  public CitaRepositoryImpl get() {
    return newInstance(apiProvider.get(), citaDaoProvider.get());
  }

  public static CitaRepositoryImpl_Factory create(Provider<LavaderoApiService> apiProvider,
      Provider<CitaDao> citaDaoProvider) {
    return new CitaRepositoryImpl_Factory(apiProvider, citaDaoProvider);
  }

  public static CitaRepositoryImpl newInstance(LavaderoApiService api, CitaDao citaDao) {
    return new CitaRepositoryImpl(api, citaDao);
  }
}
