package es.ruben.casfidapp.data.remote.api;

import es.ruben.casfidapp.data.remote.response.RandomUserResponse;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface RandomUserApi {
    @GET("/api")
    Call<RandomUserResponse> getUsers(@Query("results") int results);
}
