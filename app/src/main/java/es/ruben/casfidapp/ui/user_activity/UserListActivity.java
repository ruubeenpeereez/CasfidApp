package es.ruben.casfidapp.ui.user_activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import es.ruben.casfidapp.R;
import es.ruben.casfidapp.data.remote.RandomUsersDataSource;
import es.ruben.casfidapp.data.remote.RandomUsersDataSourceImpl;
import es.ruben.casfidapp.data.repository.Impl.RandomUserRepositoryImpl;
import es.ruben.casfidapp.data.repository.RandomUserRepository;
import es.ruben.casfidapp.domain.model.RandomUserDomain;
import es.ruben.casfidapp.domain.usecase.GetRandomUserUseCase;
import es.ruben.casfidapp.ui.user_activity.adapter.UserAdapter;
import es.ruben.casfidapp.util.Constants;

public class UserListActivity extends AppCompatActivity {

    private RecyclerView rvUsers;
    private UserAdapter adapter;
    private ProgressBar progressBar;
    private UserViewModel viewModel;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_users_list);

        RandomUsersDataSource dataSource = new RandomUsersDataSourceImpl();
        RandomUserRepository repository = new RandomUserRepositoryImpl(dataSource);
        GetRandomUserUseCase useCase = new GetRandomUserUseCase(repository);
        UserViewModelFactory factory = new UserViewModelFactory(useCase);
        viewModel = new ViewModelProvider(this, factory).get(UserViewModel.class);

        viewModel.getLoadingLiveData().observe(this, isLoading -> {
            progressBar.setVisibility(isLoading ? View.VISIBLE : View.GONE);
            rvUsers.setVisibility(isLoading ? View.GONE : View.VISIBLE);
        });

        viewModel.getUsersLiveData().observe(this, users -> adapter.setUsers(users));

        viewModel.getErrorLiveData().observe(this, error ->
                Toast.makeText(this, error, Toast.LENGTH_SHORT).show());

        rvUsers = findViewById(R.id.rv_users);
        progressBar = findViewById(R.id.progress_bar);

        rvUsers.setLayoutManager(new GridLayoutManager(this, 2));
        adapter = new UserAdapter(user -> {
            Intent intent = new Intent(UserListActivity.this, UserDetailActivity.class);
            intent.putExtra(Constants.USER, user);
            startActivity(intent);
        });
        rvUsers.setAdapter(adapter);

        getUsers();
    }


    private void getUsers(){
        progressBar.setVisibility(View.VISIBLE);
        rvUsers.setVisibility(View.GONE);

        viewModel.getUsers(100);
    }
}
