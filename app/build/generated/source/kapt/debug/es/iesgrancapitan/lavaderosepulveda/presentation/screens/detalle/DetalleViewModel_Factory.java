package es.iesgrancapitan.lavaderosepulveda.presentation.screens.detalle;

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
public final class DetalleViewModel_Factory implements Factory<DetalleViewModel> {
  private final Provider<CitaRepository> repositoryProvider;

  private final Provider<ReminderScheduler> reminderSchedulerProvider;

  public DetalleViewModel_Factory(Provider<CitaRepository> repositoryProvider,
      Provider<ReminderScheduler> reminderSchedulerProvider) {
    this.repositoryProvider = repositoryProvider;
    this.reminderSchedulerProvider = reminderSchedulerProvider;
  }

  @Override
  public DetalleViewModel get() {
    return newInstance(repositoryProvider.get(), reminderSchedulerProvider.get());
  }

  public static DetalleViewModel_Factory create(Provider<CitaRepository> repositoryProvider,
      Provider<ReminderScheduler> reminderSchedulerProvider) {
    return new DetalleViewModel_Factory(repositoryProvider, reminderSchedulerProvider);
  }

  public static DetalleViewModel newInstance(CitaRepository repository,
      ReminderScheduler reminderScheduler) {
    return new DetalleViewModel(repository, reminderScheduler);
  }
}
