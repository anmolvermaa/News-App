package app.news;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class ActivityHome extends AppCompatActivity implements AdapterCategory.itemClick {

    RecyclerView category, mainn;
    ArrayList<Articles> articlesArrayList;
    ArrayList<ModelCategory> modelCategories;
    AdapterCategory adapterCategory;
    AdapterMainn adapterMainn;

//    Api_key
//    1469ad5bc71445cd87d9832140e0e79a

//    https://newsapi.org/v2/top-headlines?country=us&excludeDomains=stackoverflow.com&sortBy=publishedAt&language=en&apikey=1469ad5bc71445cd87d9832140e0e79a
//    https://newsapi.org/v2/top-headlines?country=us&category=science&apikey=1469ad5bc71445cd87d9832140e0e79a
//    https://newsapi.org/v2/top-headlines/sources?category=business&apiKey=1469ad5bc71445cd87d9832140e0e79a

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_home);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        category = findViewById(R.id.category);
        mainn = findViewById(R.id.mainn);



        articlesArrayList = new ArrayList<>();
        modelCategories = new ArrayList<>();


        adapterCategory = new AdapterCategory(modelCategories, this, this::onCick);
        adapterMainn = new AdapterMainn(articlesArrayList, this);

        mainn.setLayoutManager(new LinearLayoutManager(this));
        mainn.setAdapter(adapterMainn);

        category.setAdapter(adapterCategory);

        getAllData();
        getMainNews("all");
        adapterMainn.notifyDataSetChanged();

    }


    private void getAllData(){

        modelCategories.add(new ModelCategory("All","https://imgs.search.brave.com/Vpkvou5klY73HeAhyPJ0Tq5z3GjzIdRWVpR3_Mhh0Ts/rs:fit:500:0:0:0/g:ce/aHR0cHM6Ly9pbWFn/ZXMuZnJlZWltYWdl/cy5jb20vaW1hZ2Vz/L2dyaWRzLzAzYS9u/ZXdzLTE1NjcyNzku/anBn"));
        modelCategories.add(new ModelCategory("Technology","https://imgs.search.brave.com/n0rL0VOHhQ-lZOdrPGplNjIwtGuATVTSsWEoGwwxLGM/rs:fit:500:0:0:0/g:ce/aHR0cHM6Ly90NC5m/dGNkbi5uZXQvanBn/LzAzLzE0LzkyLzc1/LzM2MF9GXzMxNDky/NzU3NV95cUZNQXVY/RlROQzZnQmZsUjJu/alJaNGJRYjhkQWI3/eS5qcGc"));
        modelCategories.add(new ModelCategory("Science","https://imgs.search.brave.com/9ZxohinuaLKOx8fCCKsbCHgB_-zRdJj3zzm8WBIGE70/rs:fit:500:0:0:0/g:ce/aHR0cHM6Ly9tZWRp/YS5pc3RvY2twaG90/by5jb20vaWQvNTMw/ODE3OTk4L3Bob3Rv/L3NjaWVudGlzdC1p/bi1hLWNsZWFuLXJv/b20uanBnP3M9NjEy/eDYxMiZ3PTAmaz0y/MCZjPXZ6M0pwQ1M0/Qml1V1NhS1ZIQTZ0/VEdfWE9GX05Uc2xo/M19jSjFqZTluSlE9"));
        modelCategories.add(new ModelCategory("Sports","https://imgs.search.brave.com/VNmbOU-Lul00LfLFzgzqp6QeqkxuA96jr7xiTcRkG34/rs:fit:500:0:0:0/g:ce/aHR0cHM6Ly9yZW5k/ZXIuZmluZWFydGFt/ZXJpY2EuY29tL2lt/YWdlcy9yZW5kZXJl/ZC9zZWFyY2gvcHJp/bnQvOC81LjUvYnJl/YWsvaW1hZ2VzL2Fy/dHdvcmtpbWFnZXMv/bWVkaXVtLzIvbXVo/YW1tYWQtYWxpLXRh/dW50aW5nLXNvbm55/LWxpc3Rvbi1iZXR0/bWFubi5qcGc"));
        modelCategories.add(new ModelCategory("General","https://images.unsplash.com/photo-1532938911079-1b06ac7ceec7?q=80&w=1632&auto=format&fit=crop&ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D"));
        modelCategories.add(new ModelCategory("Business","https://imgs.search.brave.com/mMKUwf9rqzghfgBDbZkG01tlOOt387lWN8NNOYdQ5K8/rs:fit:500:0:0:0/g:ce/aHR0cHM6Ly9tZWRp/YS5nZXR0eWltYWdl/cy5jb20vaWQvMTQ1/Mzg0Mzg2Mi9waG90/by9idXNpbmVzcy1t/ZWV0aW5nLmpwZz9z/PTYxMng2MTImdz0w/Jms9MjAmYz00azlI/N2FnbXBuOTJCN2Jr/VXl3dmtLNUNrd205/WThmOFFyR3M0RFJE/V3BFPQ"));
        modelCategories.add(new ModelCategory("Entertainment","https://imgs.search.brave.com/7f67GbwG_xK3lPisB-UuAtFjojDxiIozJHYYLe0QIV4/rs:fit:500:0:0:0/g:ce/aHR0cHM6Ly9tZWRp/YS5nZXR0eWltYWdl/cy5jb20vaWQvMTA4/MzUyNDUyL3Bob3Rv/L29sZC10di1zaG93/LmpwZz9zPTYxMng2/MTImdz0wJms9MjAm/Yz1TRnhYTkl4V01Q/a2YtaWUybTg0NDI0/TnZzLUlLWlI1OEE1/TlNfZzdiVlZvPQ"));
        modelCategories.add(new ModelCategory("Health","https://imgs.search.brave.com/R7nLugmfaLom7vRvft-CLmAfEI48MxWfMsh05ddc78Y/rs:fit:500:0:0:0/g:ce/aHR0cHM6Ly9idXJz/dC5zaG9waWZ5Y2Ru/LmNvbS9waG90b3Mv/bnVyc2UtaGVscGlu/Zy1wYXRpZW50Lmpw/Zz93aWR0aD0xMDAw/JmZvcm1hdD1wanBn/JmV4aWY9MCZpcHRj/PTA"));

        adapterCategory.notifyDataSetChanged();



    }


    private void getMainNews(String category) {
        articlesArrayList.clear();
        final String apiKey = "243301bdc11d484e90fca0dbd0571e95";
        String url;

        if (category.equalsIgnoreCase("all")) {

            url = "https://newsapi.org/v2/top-headlines?country=us&language=en";
        } else {

            url = "https://newsapi.org/v2/top-headlines?country=us&category=" + category + "&language=en";
        }

        String BASE_URL = "https://newsapi.org/";

        OkHttpClient client = new OkHttpClient.Builder()
                .addInterceptor(chain -> {
                    Request original = chain.request();
                    Request request = original.newBuilder()
                            .header("User-Agent", "Mozilla/5.0 (Android)")
                            .header("X-Api-Key", apiKey)
                            .build();
                    return chain.proceed(request);
                })
                .build();

        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(BASE_URL)
                .client(client)
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        Api api = retrofit.create(Api.class);
        Call<ModelClass> call = api.getAllNews(url);

        Log.d("API_CALL", "Fetching news for category: " + category);

        call.enqueue(new Callback<ModelClass>() {
            @Override
            public void onResponse(Call<ModelClass> call, Response<ModelClass> response) {
                if (response.isSuccessful() && response.body() != null) {
                    Log.d("API_RESPONSE", response.toString());

                    ModelClass modelClass = response.body();
                    ArrayList<Articles> articles = modelClass.getArticles();

                    for (int i = 0; i < articles.size(); i++) {
                        articlesArrayList.add(new Articles(
                                articles.get(i).getTitle(),
                                articles.get(i).getDescription(),
                                articles.get(i).getUrl(),
                                articles.get(i).getUrlToImage(),
                                articles.get(i).getContent()));
                    }
                    adapterMainn.notifyDataSetChanged();

                } else {
                    Log.e("Error", "onResponse: " + response);
                    Toast.makeText(ActivityHome.this, "Something went wrong", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<ModelClass> call, Throwable throwable) {
                Toast.makeText(ActivityHome.this, "System error", Toast.LENGTH_SHORT).show();
                Log.e("ThrowError", "onFailure: " + throwable);
            }
        });
    }
    @Override
    public void onCick(int position) {

        String category = modelCategories.get(position).getCategory();
        getMainNews(category);
    }
}