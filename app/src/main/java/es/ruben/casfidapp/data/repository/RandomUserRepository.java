package es.ruben.casfidapp.data.repository;

import java.util.List;

import es.ruben.casfidapp.domain.model.RandomUserDomain;

public interface RandomUserRepository {
    void getUsers(int count, Callback<List<RandomUserDomain>> callback);

    interface Callback<T>{
        void onResult(T data);
        void onError(String errorMessage);
    }
}
