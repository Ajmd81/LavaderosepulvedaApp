package es.iesgrancapitan.lavaderosepulveda.data.worker;

import androidx.hilt.work.WorkerAssistedFactory;
import androidx.work.ListenableWorker;
import dagger.Binds;
import dagger.Module;
import dagger.hilt.InstallIn;
import dagger.hilt.codegen.OriginatingElement;
import dagger.hilt.components.SingletonComponent;
import dagger.multibindings.IntoMap;
import dagger.multibindings.StringKey;
import javax.annotation.processing.Generated;

@Generated("androidx.hilt.AndroidXHiltProcessor")
@Module
@InstallIn(SingletonComponent.class)
@OriginatingElement(
    topLevelClass = CitaReminderWorker.class
)
public interface CitaReminderWorker_HiltModule {
  @Binds
  @IntoMap
  @StringKey("es.iesgrancapitan.lavaderosepulveda.data.worker.CitaReminderWorker")
  WorkerAssistedFactory<? extends ListenableWorker> bind(
      CitaReminderWorker_AssistedFactory factory);
}
