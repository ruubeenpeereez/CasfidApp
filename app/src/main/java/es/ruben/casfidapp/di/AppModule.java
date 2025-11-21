package es.ruben.casfidapp.di;

import javax.inject.Singleton;

import dagger.Module;
import dagger.Provides;
import dagger.hilt.InstallIn;
import dagger.hilt.components.SingletonComponent;
import es.ruben.casfidapp.data.remote.RandomUsersDataSource;
import es.ruben.casfidapp.data.remote.RandomUsersDataSourceImpl;
import es.ruben.casfidapp.data.remote.api.RandomUserApi;
import es.ruben.casfidapp.data.repository.RandomUserRepository;
import es.ruben.casfidapp.data.repository.RandomUserRepositoryImpl;
import es.ruben.casfidapp.domain.usecase.GetRandomUserUseCase;
import es.ruben.casfidapp.util.Constants;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

@Module
@InstallIn(SingletonComponent.class)
public class AppModule {

    @Provides
    @Singleton
    public static Retrofit provideRetrofit() {
        return new Retrofit.Builder()
                .baseUrl(Constants.BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build();
    }

    @Provides
    @Singleton
    public static RandomUserApi provideRandomUserApi(Retrofit retrofit) {
        return retrofit.create(RandomUserApi.class);
    }

    @Provides
    @Singleton
    public static RandomUsersDataSource provideRandomUsersDataSource(RandomUsersDataSourceImpl impl) {
        return impl;
    }

    @Provides
    @Singleton
    public static RandomUserRepository provideRandomUserRepository(RandomUserRepositoryImpl impl) {
        return impl;
    }

    @Provides
    public static GetRandomUserUseCase provideGetRandomUserUseCase(RandomUserRepository repository) {
        return new GetRandomUserUseCase(repository);
    }
}

