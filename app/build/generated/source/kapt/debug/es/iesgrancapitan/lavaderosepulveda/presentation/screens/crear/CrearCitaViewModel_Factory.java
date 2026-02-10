package es.iesgrancapitan.lavaderosepulveda.presentation.screens.crear;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import es.iesgrancapitan.lavaderosepulveda.domain.repository.CitaRepository;
import es.iesgrancapitan.lavaderosepulveda.util.ReminderScheduler;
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
public final class CrearCitaViewModel_Factory implements Factory<CrearCitaViewModel> {
  private final Provider<CitaRepository> repositoryProvider;

  private final Provider<ReminderScheduler> reminderSchedulerProvider;

  public CrearCitaViewModel_Factory(Provider<CitaRepository> repositoryProvider,
      Provider<ReminderScheduler> reminderSchedulerProvider) {
    this.repositoryProvider = repositoryProvider;
    this.reminderSchedulerProvider = reminderSchedulerProvider;
  }

  @Override
  public CrearCitaViewModel get() {
    return newInstance(repositoryProvider.get(), reminderSchedulerProvider.get());
  }

  public static CrearCitaViewModel_Factory create(Provider<CitaRepository> repositoryProvider,
      Provider<ReminderScheduler> reminderSchedulerProvider) {
    return new CrearCitaViewModel_Factory(repositoryProvider, reminderSchedulerProvider);
  }

  public static CrearCitaViewModel newInstance(CitaRepository repository,
      ReminderScheduler reminderScheduler) {
    return new CrearCitaViewModel(repository, reminderScheduler);
  }
}
