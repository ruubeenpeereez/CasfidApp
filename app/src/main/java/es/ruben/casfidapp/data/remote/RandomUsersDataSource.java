package es.ruben.casfidapp.data.remote;

import es.ruben.casfidapp.data.remote.api.RandomUserApi;
import es.ruben.casfidapp.data.remote.response.RandomUserResponse;
import es.ruben.casfidapp.data.repository.RandomUserRepository;
import retrofit2.Call;

public interface RandomUsersDataSource {
    void getUsers(int count, RandomUserRepository.Callback<RandomUserResponse> callback);
}
