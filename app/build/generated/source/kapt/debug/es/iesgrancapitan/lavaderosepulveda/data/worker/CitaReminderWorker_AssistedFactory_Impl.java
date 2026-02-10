package es.iesgrancapitan.lavaderosepulveda.data.worker;

import android.content.Context;
import androidx.work.WorkerParameters;
import dagger.internal.DaggerGenerated;
import dagger.internal.InstanceFactory;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
public final class CitaReminderWorker_AssistedFactory_Impl implements CitaReminderWorker_AssistedFactory {
  private final CitaReminderWorker_Factory delegateFactory;

  CitaReminderWorker_AssistedFactory_Impl(CitaReminderWorker_Factory delegateFactory) {
    this.delegateFactory = delegateFactory;
  }

  @Override
  public CitaReminderWorker create(Context arg0, WorkerParameters arg1) {
    return delegateFactory.get(arg0, arg1);
  }

  public static Provider<CitaReminderWorker_AssistedFactory> create(
      CitaReminderWorker_Factory delegateFactory) {
    return InstanceFactory.create(new CitaReminderWorker_AssistedFactory_Impl(delegateFactory));
  }

  public static dagger.internal.Provider<CitaReminderWorker_AssistedFactory> createFactoryProvider(
      CitaReminderWorker_Factory delegateFactory) {
    return InstanceFactory.create(new CitaReminderWorker_AssistedFactory_Impl(delegateFactory));
  }
}
