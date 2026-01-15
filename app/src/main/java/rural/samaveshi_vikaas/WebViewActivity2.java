package rural.samaveshi_vikaas;

import android.os.AsyncTask;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.ListView;

import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.drawerlayout.widget.DrawerLayout;

import com.github.barteksc.pdfviewer.PDFView;
import com.kaopiz.kprogresshud.KProgressHUD;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

import javax.net.ssl.HttpsURLConnection;

import rural.samaveshi_vikaas.Util.CommonMethods;

//Created by Ajit Ranjan on    16/05/2023_time 04:23P
public class WebViewActivity2 extends AppCompatActivity {

    private DrawerLayout mDrawerLayout;
    private ListView mDrawerList;
    private ImageView imageViewNavigation;
    private ActionBarDrawerToggle actionBarDrawerToggle;

    private KProgressHUD kProgressHUD;

    PDFView pdfView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        if (GramSwarajAbhiyan.getPreferenceManager().getLocale().equals("hi")) {
            CommonMethods.setLocale("hi", getResources());
        } else {
            CommonMethods.setLocale("en", getResources());
        }
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);


        setContentView(R.layout.activity_web_view);

        mDrawerList = findViewById(R.id.left_drawer);
        mDrawerLayout = findViewById(R.id.drawer_layout);
        imageViewNavigation = findViewById(R.id.imageViewNavigation);
        imageViewNavigation.setVisibility(View.VISIBLE);
        imageViewNavigation.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                mDrawerLayout.openDrawer(Gravity.START);
            }
        });

        CommonMethods.populateNavigationDrawer(WebViewActivity2.this, mDrawerLayout, mDrawerList, actionBarDrawerToggle, getApplicationContext());


        String myPdfUrl = "https://akam-samaveshivikaas.nic.in/samaveshivikaas/apk/SamaveshiVikaas_mobile.pdf";

        pdfView = findViewById(R.id.pdf_view);
        new RetrivePDFfromUrl().execute(myPdfUrl);

        kProgressHUD = KProgressHUD.create(WebViewActivity2.this);
        kProgressHUD.setStyle(KProgressHUD.Style.SPIN_INDETERMINATE)
                .setDetailsLabel(getString(R.string.loading_data))
                .setCancellable(false)
                .setAnimationSpeed(2)
                .setDimAmount(0.5f)
                .show();
    }

    // create an async task class for loading pdf file from URL.
    class RetrivePDFfromUrl extends AsyncTask<String, Void, InputStream> {
        @Override
        protected InputStream doInBackground(String... strings) {
            // we are using inputstream
            // for getting out PDF.
            InputStream inputStream = null;
            try {
                URL url = new URL(strings[0]);
                // below is the step where we are
                // creating our connection.
                HttpURLConnection urlConnection = (HttpsURLConnection) url.openConnection();
                if (urlConnection.getResponseCode() == 200) {
                    // response is success.
                    // we are getting input stream from url
                    // and storing it in our variable.
                    inputStream = new BufferedInputStream(urlConnection.getInputStream());
                }

            } catch (IOException e) {
                // this is the method
                // to handle errors.
                e.printStackTrace();
                return null;
            }
            return inputStream;
        }

        @Override
        protected void onPostExecute(InputStream inputStream) {
            // after the execution of our async
            // task we are loading our pdf in our pdf view.
            pdfView.fromStream(inputStream).load();

            kProgressHUD.dismiss();
        }
    }
}