package es.ruben.casfidapp.ui.user_activity;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.util.List;

import javax.inject.Inject;

import dagger.hilt.android.lifecycle.HiltViewModel;
import es.ruben.casfidapp.data.repository.RandomUserRepository;
import es.ruben.casfidapp.domain.model.RandomUserDomain;
import es.ruben.casfidapp.domain.usecase.GetRandomUserUseCase;

@HiltViewModel
public class UserViewModel extends ViewModel {
    private final GetRandomUserUseCase useCase;
    private final MutableLiveData<List<RandomUserDomain>> usersLiveData = new MutableLiveData<>();
    private final MutableLiveData<Boolean> loadingLiveData = new MutableLiveData<>();
    private final MutableLiveData<String> errorLiveData = new MutableLiveData<>();

    @Inject
    public UserViewModel(GetRandomUserUseCase useCase) {
        this.useCase = useCase;
    }

    public LiveData<List<RandomUserDomain>> getUsersLiveData() { return usersLiveData; }
    public LiveData<Boolean> getLoadingLiveData() { return loadingLiveData; }
    public LiveData<String> getErrorLiveData() { return errorLiveData; }

    public void getUsers(int count) {
        loadingLiveData.setValue(true);
        useCase.execute(count, new RandomUserRepository.Callback<List<RandomUserDomain>>() {
            @Override
            public void onResult(List<RandomUserDomain> data) {
                loadingLiveData.setValue(false);
                usersLiveData.setValue(data);
            }

            @Override
            public void onError(String errorMessage) {
                loadingLiveData.setValue(false);
                errorLiveData.setValue(errorMessage);
            }
        });
    }
}