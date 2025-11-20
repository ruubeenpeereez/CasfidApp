package es.ruben.casfidapp.domain.usecase;

import java.util.List;

import es.ruben.casfidapp.data.repository.RandomUserRepository;
import es.ruben.casfidapp.domain.model.RandomUserDomain;

public class GetRandomUserUseCase {

    private final RandomUserRepository randomUserRepository;

    public GetRandomUserUseCase(RandomUserRepository randomUserRepository){
        this.randomUserRepository = randomUserRepository;
    }

    public void execute(int count, RandomUserRepository.Callback<List<RandomUserDomain>> callback){
        randomUserRepository.getUsers(count, callback);
    }
}
