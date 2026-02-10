package es.iesgrancapitan.lavaderosepulveda.di;

import android.content.Context;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import es.iesgrancapitan.lavaderosepulveda.data.local.LavaderoDatabase;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata("dagger.hilt.android.qualifiers.ApplicationContext")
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
public final class AppModule_ProvideLavaderoDatabaseFactory implements Factory<LavaderoDatabase> {
  private final Provider<Context> contextProvider;

  public AppModule_ProvideLavaderoDatabaseFactory(Provider<Context> contextProvider) {
    this.contextProvider = contextProvider;
  }

  @Override
  public LavaderoDatabase get() {
    return provideLavaderoDatabase(contextProvider.get());
  }

  public static AppModule_ProvideLavaderoDatabaseFactory create(Provider<Context> contextProvider) {
    return new AppModule_ProvideLavaderoDatabaseFactory(contextProvider);
  }

  public static LavaderoDatabase provideLavaderoDatabase(Context context) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideLavaderoDatabase(context));
  }
}
