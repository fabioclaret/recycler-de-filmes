package android.etim.fabioclaret.recyclervideo;

import android.os.Bundle;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.appbar.MaterialToolbar;

public class PlayerActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_player);

        // Usar a Toolbar de forma independente sem setSupportActionBar para garantir a exibição do ícone
        MaterialToolbar toolbar = findViewById(R.id.toolbarPlayer);
        toolbar.setNavigationOnClickListener(v -> {
            finish(); // Fecha a activity e volta para a lista
        });

        TextView txtPlayerTitle = findViewById(R.id.txtPlayerTitle);
        WebView webView = findViewById(R.id.webViewPlayer);

        WebSettings webSettings = webView.getSettings();
        webSettings.setJavaScriptEnabled(true);
        webSettings.setDomStorageEnabled(true);
        webSettings.setMediaPlaybackRequiresUserGesture(false);

        webView.setWebViewClient(new WebViewClient());
        webView.setWebChromeClient(new WebChromeClient());

        String videoId = getIntent().getStringExtra("VIDEO_ID");
        String videoTitle = getIntent().getStringExtra("VIDEO_TITLE");

        if (videoTitle != null) {
            txtPlayerTitle.setText(videoTitle);
        }

        if (videoId != null && !videoId.isEmpty()) {
            String html = "<html><body style='margin:0;padding:0;background-color:#000;'>" +
                    "<iframe width=\"100%\" height=\"100%\" src=\"https://www.youtube.com/embed/" +
                    videoId + "?autoplay=1\" frameborder=\"0\" allow=\"accelerometer; autoplay; clipboard-write; encrypted-media; gyroscope; picture-in-picture\" allowfullscreen></iframe>" +
                    "</body></html>";

            webView.loadDataWithBaseURL("https://www.youtube.com", html, "text/html",
                    "utf-8", null);
        }
    }
}
