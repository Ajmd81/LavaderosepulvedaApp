package es.iesgrancapitan.lavaderosepulveda;

import androidx.hilt.work.HiltWorkerFactory;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
public final class LavaderoApplication_MembersInjector implements MembersInjector<LavaderoApplication> {
  private final Provider<HiltWorkerFactory> workerFactoryProvider;

  public LavaderoApplication_MembersInjector(Provider<HiltWorkerFactory> workerFactoryProvider) {
    this.workerFactoryProvider = workerFactoryProvider;
  }

  public static MembersInjector<LavaderoApplication> create(
      Provider<HiltWorkerFactory> workerFactoryProvider) {
    return new LavaderoApplication_MembersInjector(workerFactoryProvider);
  }

  @Override
  public void injectMembers(LavaderoApplication instance) {
    injectWorkerFactory(instance, workerFactoryProvider.get());
  }

  @InjectedFieldSignature("es.iesgrancapitan.lavaderosepulveda.LavaderoApplication.workerFactory")
  public static void injectWorkerFactory(LavaderoApplication instance,
      HiltWorkerFactory workerFactory) {
    instance.workerFactory = workerFactory;
  }
}
