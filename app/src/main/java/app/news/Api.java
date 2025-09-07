package app.news;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Url;

public interface Api {

    @GET
    Call<ModelClass> getAllNews(@Url String url);

    @GET
    Call<ModelClass> getByCate(@Url String url);
}
