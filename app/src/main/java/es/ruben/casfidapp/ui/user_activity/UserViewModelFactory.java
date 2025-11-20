package es.ruben.casfidapp.ui.user_activity;

import androidx.annotation.NonNull;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

import es.ruben.casfidapp.domain.usecase.GetRandomUserUseCase;

public class UserViewModelFactory implements ViewModelProvider.Factory {

    private final GetRandomUserUseCase useCase;

    public UserViewModelFactory(GetRandomUserUseCase useCase) {
        this.useCase = useCase;
    }

    @NonNull
    @Override
    public <T extends ViewModel> T create(@NonNull Class<T> modelClass) {
        if (modelClass.isAssignableFrom(UserViewModel.class)) {
            return (T) new UserViewModel(useCase);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}