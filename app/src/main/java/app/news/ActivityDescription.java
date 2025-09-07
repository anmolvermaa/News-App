package app.news;

import android.os.Bundle;
import android.util.Log;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.squareup.picasso.Picasso;

public class ActivityDescription extends AppCompatActivity {

    TextView titlee, contentt;
    ImageView imgg;
    String title, content, desc, img, imgUrl;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_description);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        ids();

        title = getIntent().getStringExtra("title");
        content = getIntent().getStringExtra("content");
        desc = getIntent().getStringExtra("desc");
        img = getIntent().getStringExtra("url");
        imgUrl = getIntent().getStringExtra("imgUrl");

        Log.d("imageeeUrllll", "onCreate: "+imgUrl);
        titlee.setText(title);
        contentt.setText(content);
        Picasso.get().load(imgUrl).into(imgg);


    }

    private void ids() {

        titlee = findViewById(R.id.title);
        contentt = findViewById(R.id.content);
        imgg = findViewById(R.id.image);
    }
}