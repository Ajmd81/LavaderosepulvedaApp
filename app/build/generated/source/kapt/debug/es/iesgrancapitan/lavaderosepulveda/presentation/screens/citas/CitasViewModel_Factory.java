package es.iesgrancapitan.lavaderosepulveda.presentation.screens.citas;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import es.iesgrancapitan.lavaderosepulveda.domain.repository.CitaRepository;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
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
public final class CitasViewModel_Factory implements Factory<CitasViewModel> {
  private final Provider<CitaRepository> repositoryProvider;

  public CitasViewModel_Factory(Provider<CitaRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public CitasViewModel get() {
    return newInstance(repositoryProvider.get());
  }

  public static CitasViewModel_Factory create(Provider<CitaRepository> repositoryProvider) {
    return new CitasViewModel_Factory(repositoryProvider);
  }

  public static CitasViewModel newInstance(CitaRepository repository) {
    return new CitasViewModel(repository);
  }
}
