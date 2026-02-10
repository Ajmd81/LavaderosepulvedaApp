package es.iesgrancapitan.lavaderosepulveda.di;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import es.iesgrancapitan.lavaderosepulveda.data.local.LavaderoDatabase;
import es.iesgrancapitan.lavaderosepulveda.data.local.dao.CitaDao;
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
public final class AppModule_ProvideCitaDaoFactory implements Factory<CitaDao> {
  private final Provider<LavaderoDatabase> databaseProvider;

  public AppModule_ProvideCitaDaoFactory(Provider<LavaderoDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public CitaDao get() {
    return provideCitaDao(databaseProvider.get());
  }

  public static AppModule_ProvideCitaDaoFactory create(
      Provider<LavaderoDatabase> databaseProvider) {
    return new AppModule_ProvideCitaDaoFactory(databaseProvider);
  }

  public static CitaDao provideCitaDao(LavaderoDatabase database) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideCitaDao(database));
  }
}
