package es.iesgrancapitan.lavaderosepulveda.data.worker;

import android.content.Context;
import androidx.work.WorkerParameters;
import dagger.internal.DaggerGenerated;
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
public final class CitaReminderWorker_Factory {
  private final Provider<CitaRepository> repositoryProvider;

  public CitaReminderWorker_Factory(Provider<CitaRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  public CitaReminderWorker get(Context context, WorkerParameters params) {
    return newInstance(context, params, repositoryProvider.get());
  }

  public static CitaReminderWorker_Factory create(Provider<CitaRepository> repositoryProvider) {
    return new CitaReminderWorker_Factory(repositoryProvider);
  }

  public static CitaReminderWorker newInstance(Context context, WorkerParameters params,
      CitaRepository repository) {
    return new CitaReminderWorker(context, params, repository);
  }
}
