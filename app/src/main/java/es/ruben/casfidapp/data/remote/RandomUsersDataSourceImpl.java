package es.ruben.casfidapp.data.remote;

import javax.inject.Inject;

import es.ruben.casfidapp.data.remote.api.RandomUserApi;
import es.ruben.casfidapp.data.remote.response.RandomUserResponse;
import es.ruben.casfidapp.data.remote.retrofit.RetrofitClient;
import es.ruben.casfidapp.data.repository.RandomUserRepository;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class RandomUsersDataSourceImpl implements RandomUsersDataSource {

    private final RandomUserApi api; // tu Retrofit API

    @Inject
    public RandomUsersDataSourceImpl() {
        api = RetrofitClient.getInstance().create(RandomUserApi.class);
    }

    @Override
    public void getUsers(int count, RandomUserRepository.Callback<RandomUserResponse> callback) {
        api.getUsers(count).enqueue(new Callback<>() {
            @Override
            public void onResponse(Call<RandomUserResponse> call, Response<RandomUserResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    callback.onResult(response.body());
                } else {
                    callback.onError("Respuesta no válida");
                }
            }

            @Override
            public void onFailure(Call<RandomUserResponse> call, Throwable t) {
                callback.onError(t.getMessage());
            }
        });
    }
}