package es.ruben.casfidapp.data.repository;

import java.util.List;

import javax.inject.Inject;

import es.ruben.casfidapp.data.remote.RandomUsersDataSource;
import es.ruben.casfidapp.data.remote.response.RandomUserResponse;
import es.ruben.casfidapp.domain.mapper.RandomUserMapper;
import es.ruben.casfidapp.domain.model.RandomUserDomain;


public class RandomUserRepositoryImpl implements RandomUserRepository {

    private final RandomUsersDataSource dataSource;

    @Inject
    public RandomUserRepositoryImpl(RandomUsersDataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public void getUsers(int count, Callback<List<RandomUserDomain>> callback) {
        dataSource.getUsers(count, new Callback<>() {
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
