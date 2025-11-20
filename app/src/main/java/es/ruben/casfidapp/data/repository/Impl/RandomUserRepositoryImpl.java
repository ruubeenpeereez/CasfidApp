package es.ruben.casfidapp.data.repository.Impl;

import java.util.List;

import es.ruben.casfidapp.data.remote.RandomUsersDataSource;
import es.ruben.casfidapp.data.remote.response.RandomUserResponse;
import es.ruben.casfidapp.data.repository.RandomUserRepository;
import es.ruben.casfidapp.domain.mapper.RandomUserMapper;
import es.ruben.casfidapp.domain.model.RandomUserDomain;

public class RandomUserRepositoryImpl implements RandomUserRepository {

    private final RandomUsersDataSource dataSource;

    public RandomUserRepositoryImpl(RandomUsersDataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public void getUsers(int count, Callback<List<RandomUserDomain>> callback) {
        dataSource.getUsers(count, new Callback<RandomUserResponse>() {
            @Override
            public void onResult(RandomUserResponse data) {
                List<RandomUserDomain> users = RandomUserMapper.map(data);
                callback.onResult(users);
            }

            @Override
            public void onError(String errorMessage) {
                callback.onError(errorMessage);
            }
        });
    }
}
