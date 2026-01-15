package rural.samaveshi_vikaas.Upload;

import static android.media.ExifInterface.ORIENTATION_NORMAL;
import static android.media.ExifInterface.TAG_ORIENTATION;

import android.annotation.SuppressLint;
import android.app.DatePickerDialog;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.media.ExifInterface;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.StrictMode;
import android.provider.MediaStore;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.Html;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.MediaController;
import android.widget.RatingBar;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.VideoView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;

import com.android.volley.AuthFailureError;
import com.android.volley.NetworkResponse;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.droidbyme.dialoglib.AnimUtils;
import com.droidbyme.dialoglib.DroidDialog;
import com.google.android.material.textfield.TextInputLayout;
import com.iceteck.silicompressorr.SiliCompressor;
import com.kaopiz.kprogresshud.KProgressHUD;
import com.weiwangcn.betterspinner.library.material.MaterialBetterSpinner;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.net.URISyntaxException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;

import cn.pedant.SweetAlert.SweetAlertDialog;
import rural.samaveshi_vikaas.BuildConfig;
import rural.samaveshi_vikaas.Camera.EyeBlinkActivity;
import rural.samaveshi_vikaas.Camera.VolleyMultipartRequest;
import rural.samaveshi_vikaas.Camera.VolleySingleton;
import rural.samaveshi_vikaas.GramSwarajAbhiyan;
import rural.samaveshi_vikaas.Login.LoginActivity;
import rural.samaveshi_vikaas.R;
import rural.samaveshi_vikaas.Upload.room.ImageVideoEntity;
import rural.samaveshi_vikaas.Upload.room.ImageVideoRepo;
import rural.samaveshi_vikaas.Upload.room.ViewModel;
import rural.samaveshi_vikaas.Util.CommonMethods;
import rural.samaveshi_vikaas.Util.Constants;
import rural.samaveshi_vikaas.Util.GlobalLocationService;
import rural.samaveshi_vikaas.Util.ImageUtils;
import rural.samaveshi_vikaas.Util.WebServiceCall;

//Created by Ajit Ranjan on    16/05/2023_time 04:23P
public class Upload extends AppCompatActivity implements Constants {

    ImageView imageView1, imageView2, imageView3, imageback, imageViewEyeBlink, imageView_video;

    int REQUEST_CODE_VIDEO_CAPTURE = 2607;
    private int GALLERY = 1, CAMERA = 2, CAMERA2 = 3, CAMERA3 = 4, EYE_BLINK = 5;
    VideoView videoView;
    TextView textView, headTextView, descTextView, textViewrate;
    Button uploadButton, cancelButton, submitButton;
    EditText testimonialEditText, remarkEditText;
    private EditText startDateEditText, endDateEditText, editTextEvent, editTextJanbhagedari;
    private MaterialBetterSpinner LoginSpinner;
    private String logincode;
    JSONArray LoginJsonArray;
    private ArrayList<String> LoginArrayList = new ArrayList<>();
    private String LoginName;

    private int mYear, mMonth, mDay;
    String startDate, endDate;

    CheckBox checkBox;
    Uri imageUri, m_imgUri;
    String image1 = "", image2 = "", image3 = "", EyeBlink = "", testimonial, remark, event_text, Jan;
    float count;
    public String video_url = "";

    private static final int CAMERA_REQUEST1 = 1888, CAMERA_REQUEST2 = 1889, CAMERA_REQUEST3 = 1890, PICK_IMAGE_REQUEST1 = 1, PICK_IMAGE_REQUEST2 = 2, PICK_IMAGE_REQUEST3 = 3;
    KProgressHUD kProgressHUD;
    private static final String IMAGE_DIRECTORY = "/demonuts";
    String name, mobileNumber, email;
    public static int oldLanguage = 1;
    EditText otpEditText;
    Button uploadButtonO;
    TextInputLayout otpTextInputLayout;
    private Timer mTimer1;
    private TimerTask mTt1;
    private Handler mTimerHandler = new Handler();

    double current_latitude = 0, current_longitude = 0, current_accuracy = 0;

    String stateLGD = "", logintype = "", stateName = "", districtLGD = "", districtName = "", blockLGD = "",
            compaigneventCode = "", blockName = "", panchayatLGD = "", panchayatName = "", schemeCode = "", subeventCode="",subeventName="",
            event = "", workName = "", workId = "";
    RatingBar ratingbar;
    String videoPath = null;
    String rating, imei;
    Dialog dialog;

    private String blockCharacterSet = "!#$%&'()*+,-./:;<=>?@[]^_`{|}~1234567890\"";
    private String blockCharacterSet1 = "!#$%&'()*+,-./:;<=>?@[]^_`{|}~\"";
    private InputFilter filter = new InputFilter() {

        @Override
        public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend) {

            if (source != null && blockCharacterSet.contains(("" + source))) {
                return "";
            }
            return null;
        }
    };
    private InputFilter filter1 = new InputFilter() {

        @Override
        public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend) {

            if (source != null && blockCharacterSet1.contains(("" + source))) {
                return "";
            }
            return null;
        }
    };
    private RequestQueue mRequestQueue;
    private StringRequest mStringRequest;


    private static final String ROOT_URL = "http://seoforworld.com/api/v1/file-upload.php";
    private static final int REQUEST_PERMISSIONS = 100;
    private static final int PICK_IMAGE_REQUEST = 1;
    private Bitmap bitmap;
    private String filePath;
    ImageView imageView;

    Uri videoUri, image1Uri, image2Uri, image3Uri;


    private ViewModel viewModel;
    ImageVideoRepo imageVideoRepo;

    Context mContext;
    String Url = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        String locale = GramSwarajAbhiyan.getPreferenceManager().getLocale();

        if (TextUtils.equals(locale, "en")) {
            CommonMethods.setLocale("en", getResources());
        } else {
            CommonMethods.setLocale("hi", getResources());
        }
        setContentView(R.layout.activity_upload);
        startDateEditText = (EditText) findViewById(R.id.etStartDate);
        endDateEditText = (EditText) findViewById(R.id.etEndDate);

        editTextEvent = (EditText) findViewById(R.id.editTextEvent);
        editTextJanbhagedari = (EditText) findViewById(R.id.editTextJanbhagedari);
        LoginSpinner = findViewById(R.id.spinner1);
        fillDate();
        populateModeSpinner();
        viewModel = ViewModelProviders.of(this).get(ViewModel.class);
        imageVideoRepo = new ImageVideoRepo(getApplication());

//        mContext = this;

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {

            imei = Settings.Secure.getString(
                    getApplicationContext().getContentResolver(),
                    Settings.Secure.ANDROID_ID);
        } else {
            final TelephonyManager mTelephony = (TelephonyManager) getApplicationContext().getSystemService(Context.TELEPHONY_SERVICE);
            try {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                    if (mTelephony.getImei() != null) {
                        //                if (mTelephony.getDeviceId() != null) {
                        //                    telephonyManager.getImei();
                        imei = mTelephony.getImei();
                    } else {
                        //                    imei = Settings.Secure.getString(
                        //                            getApplicationContext().getContentResolver(),
                        //                            Settings.Secure.ANDROID_ID);
                        imei = mTelephony.getImei();
                    }
                }
            } catch (Exception e) {

                imei = Settings.Secure.getString(
                        getApplicationContext().getContentResolver(),
                        Settings.Secure.ANDROID_ID);
//                imei = mTelephony.getImei();
            }

        }

        Bundle bundle = getIntent().getExtras();
        subeventName = bundle.getString("subeventName");
        subeventCode = bundle.getString("subeventCode");
        schemeCode = bundle.getString("schemeCode");
        stateLGD = bundle.getString("stateLGDCode");
        districtLGD = bundle.getString("districtLGDCode");
        stateName = bundle.getString("stateName");
        districtName = bundle.getString("districtName");
        workName = bundle.getString("schemeName");
        blockLGD = bundle.getString("blockLGDCode");
        blockName = bundle.getString("blockName");
        compaigneventCode = bundle.getString("compaigneventCode");
//        Toast.makeText(getApplicationContext(), subeventName+" : "+subeventCode, Toast.LENGTH_LONG).show();
        headTextView = (TextView) findViewById(R.id.text);
        ratingbar = (RatingBar) findViewById(R.id.ratingBar);
        imageView_video = (ImageView) findViewById(R.id.imageView_video);
        textViewrate = (TextView) findViewById(R.id.rate);
        logintype = GramSwarajAbhiyan.getPreferenceManager().getMode();

        if (logintype.equals("o")) {
            ratingbar.setVisibility(View.GONE);
            textViewrate.setVisibility(View.GONE);

        } else {
            ratingbar.setVisibility(View.VISIBLE);
            textViewrate.setVisibility(View.VISIBLE);
        }
        Bundle bundle1 = getIntent().getExtras();
        workName = bundle1.getString("schemeName");


        //        if (logintype.equals("o")){
        headTextView.setText(workName);
//        }
//        else {
//
//            headTextView.setText(R.string.citizen);
//        }
        name = GramSwarajAbhiyan.getPreferenceManager().getName();
        email = GramSwarajAbhiyan.getPreferenceManager().getEmail();

        StrictMode.VmPolicy.Builder builder = new StrictMode.VmPolicy.Builder();

        StrictMode.setVmPolicy(builder.build());

        imageView1 = (ImageView) findViewById(R.id.imageView1);
        imageView2 = (ImageView) findViewById(R.id.imageView2);
        imageView3 = (ImageView) findViewById(R.id.imageView3);
        imageViewEyeBlink = (ImageView) findViewById(R.id.imageViewEyeBlink);
        videoView = (VideoView) findViewById(R.id.imageViewVideo);
        imageback = (ImageView) findViewById(R.id.imageback);
        videoView = (VideoView) findViewById(R.id.imageViewVideo);
        MediaController mediaController = new MediaController(this);
        mediaController.setAnchorView(videoView);
        videoView.setMediaController(mediaController);
        textView = (TextView) findViewById(R.id.textView2);
        textViewrate = (TextView) findViewById(R.id.rate);
        descTextView = (TextView) findViewById(R.id.textViewDesc);
        uploadButton = (Button) findViewById(R.id.buttonUpload);
        cancelButton = (Button) findViewById(R.id.buttonCancel);
        ratingbar = (RatingBar) findViewById(R.id.ratingBar);
        testimonialEditText = (EditText) findViewById(R.id.editTextTestimonial);
        remarkEditText = (EditText) findViewById(R.id.editTextRemark);
        checkBox = findViewById(R.id.checkBox);
        checkBox.setChecked(true);
//        imageback.setVisibility(View.VISIBLE);
//        imageback.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                onBackPressed();
//                onBackPressed();
////                Toast.makeText(getApplicationContext(), getString(R.string.invalid_number), Toast.LENGTH_LONG).show();
//            }
//        });
        imageView1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                dispatchTakePictureIntent(CAMERA_REQUEST1);


//                Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
//                startActivityForResult(intent, CAMERA_REQUEST1);
            }
        });

        imageView1.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View view) {
                if (image1 == "") {

                } else {
                    new DroidDialog.Builder(Upload.this)
                            .icon(R.drawable.info_icon)
                            .title(mContext.getResources().getString(R.string.delete))
                            .content(mContext.getResources().getString(R.string.delete_image))
                            .cancelable(false, false)
                            .positiveButton(mContext.getResources().getString(R.string.ok), new DroidDialog.onPositiveListener() {
                                @Override
                                public void onPositive(Dialog droidDialog) {
                                    droidDialog.dismiss();
                                    image1 = "";
                                    imageView1.setImageDrawable(ContextCompat.getDrawable(getApplicationContext(), R.drawable.icon_add_photo));
                                    imageView2.setVisibility(View.GONE);
                                }
                            })

                            .color(ContextCompat.getColor(Upload.this, R.color.app_color), ContextCompat.getColor(Upload.this, R.color.white),
                                    ContextCompat.getColor(Upload.this, R.color.colorPrimary))
                            .animation(AnimUtils.AnimFadeInOut)
                            .show();
                }

                return true;
            }
        });

        imageView2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                dispatchTakePictureIntent(CAMERA_REQUEST2);

//                Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
//                startActivityForResult(intent, CAMERA_REQUEST2);

            }
        });


        imageView2.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View view) {
                if (image2 == "") {

                } else {
                    new DroidDialog.Builder(Upload.this)
                            .icon(R.drawable.info_icon)
                            .title(mContext.getResources().getString(R.string.delete))
                            .content(mContext.getResources().getString(R.string.delete_image))
                            .cancelable(false, false)
                            .positiveButton(mContext.getResources().getString(R.string.ok), new DroidDialog.onPositiveListener() {
                                @Override
                                public void onPositive(Dialog droidDialog) {
                                    droidDialog.dismiss();
                                    image2 = "";
                                    imageView2.setImageDrawable(ContextCompat.getDrawable(getApplicationContext(), R.drawable.icon_add_photo));
                                    imageView3.setVisibility(View.GONE);
                                }
                            })

                            .color(ContextCompat.getColor(Upload.this, R.color.app_color), ContextCompat.getColor(Upload.this, R.color.white),
                                    ContextCompat.getColor(Upload.this, R.color.colorPrimary))
                            .animation(AnimUtils.AnimFadeInOut)
                            .show();
                }

                return true;
            }
        });

        imageView3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                dispatchTakePictureIntent(CAMERA_REQUEST3);
//                Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
//                startActivityForResult(intent, CAMERA_REQUEST3);


            }
        });


        imageViewEyeBlink.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

//                if (deviation > 100) {
//                    deviations();
//                }
//                else {

                Intent intent = new Intent(Upload.this, EyeBlinkActivity.class);
                startActivityForResult(intent, EYE_BLINK);
//                }
            }
        });
        imageView_video.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MediaStore.ACTION_VIDEO_CAPTURE);
                intent.putExtra(MediaStore.EXTRA_DURATION_LIMIT, 30);
                intent.putExtra(MediaStore.EXTRA_SCREEN_ORIENTATION, ActivityInfo.SCREEN_ORIENTATION_SENSOR_PORTRAIT);
                intent.putExtra(MediaStore.EXTRA_VIDEO_QUALITY, 1);
                startActivityForResult(intent, REQUEST_CODE_VIDEO_CAPTURE);

//                Intent intent = new Intent(UploadActivity.this, Video.class);
//                startActivityForResult(intent, REQUEST_CODE_VIDEO_CAPTURE);
            }
        });
        imageView3.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View view) {
                if (image3 == "") {

                } else {
                    new DroidDialog.Builder(Upload.this)
                            .icon(R.drawable.info_icon)
                            .title(mContext.getResources().getString(R.string.delete))
                            .content(mContext.getResources().getString(R.string.delete_image))
                            .cancelable(false, false)
                            .positiveButton(mContext.getResources().getString(R.string.ok), new DroidDialog.onPositiveListener() {
                                @Override
                                public void onPositive(Dialog droidDialog) {
                                    droidDialog.dismiss();
                                    image3 = "";
                                    imageView3.setImageDrawable(ContextCompat.getDrawable(getApplicationContext(), R.drawable.icon_add_photo));
                                }
                            })

                            .color(ContextCompat.getColor(Upload.this, R.color.app_color), ContextCompat.getColor(Upload.this, R.color.white),
                                    ContextCompat.getColor(Upload.this, R.color.colorPrimary))
                            .animation(AnimUtils.AnimFadeInOut)
                            .show();

                }
                return true;
            }
        });
        textView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent captureVideoIntent = new Intent(MediaStore.ACTION_VIDEO_CAPTURE);
                startActivity(captureVideoIntent);
            }
        });


        try {
            JSONObject jsonObject = new JSONObject(bundle.getString("schemeDetails"));
            headTextView.setText(jsonObject.getString("SchemeName"));
            descTextView.setText(Html.fromHtml(jsonObject.getString("Description")));
        } catch (Exception e) {
            e.printStackTrace();
        }
        uploadButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (!CommonMethods.isGPSEnabled(Upload.this)) {
                    CommonMethods.OnGPS(Upload.this);
                } else {
//                    latlong();
                    upload();
                }
            }
        });
        cancelButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                finish();
            }
        });
        startTimer();

        if (savedInstanceState != null) {

            viewModel.getAllImages().observe(this, new Observer<List<ImageVideoEntity>>() {
                @Override
                public void onChanged(List<ImageVideoEntity> imageList) {

                    if (imageList != null && imageList.size() > 0) {
                        ImageVideoEntity imageVideoEntity = imageList.get(imageList.size() - 1);

                        if (TextUtils.isEmpty(image1))
                            image1 = imageVideoEntity.getImage1();

                        if (TextUtils.isEmpty(image2))
                            image2 = imageVideoEntity.getImage2();

                        if (TextUtils.isEmpty(image3))
                            image3 = imageVideoEntity.getImage3();

//                        if (TextUtils.isEmpty(EyeBlink))
//                            EyeBlink = imageVideoEntity.getEyeBlink();
//                        if (TextUtils.isEmpty(startDate))
//                            startDate = imageVideoEntity.getEventStartDate();
//                        if (TextUtils.isEmpty(endDate))
//                            endDate = imageVideoEntity.getEventEndDate();
//                        if (TextUtils.isEmpty(logincode))
//                            logincode = imageVideoEntity.getEventMode();
//                        if (TextUtils.isEmpty(event_text))
//                            event_text = imageVideoEntity.getEventDetails();
//                        if (TextUtils.isEmpty(Jan))
//                            Jan = imageVideoEntity.getJanbh();
//
                    }

//                    jsonObject.put("logintype", logintype);
//                    jsonObject.put("startdate", startDate);
//                    jsonObject.put("enddate", endDate);
//                    jsonObject.put("eventmode", logincode);
//                    jsonObject.put("eventtext", event_text);
//                    jsonObject.put("Janbhagedari", Jan);


//                    if (imageList != null && imageList.size() > 0) {
//                        ImageVideoEntity imageVideoEntity = imageList.get(imageList.size() - 1);
//
//                        if (TextUtils.isEmpty(image1))
//                            image1 = imageVideoEntity.getImage1();
//
//                        if (TextUtils.isEmpty(image2))
//                            image2 = imageVideoEntity.getImage2();
//
//                        if (TextUtils.isEmpty(image3))
//                            image3 = imageVideoEntity.getImage3();
//
//                        EyeBlink = imageVideoEntity.getEyeBlink();
//
//                    }
                }
            });


            testimonial = savedInstanceState.getString("testimonial", testimonial);
            remark = savedInstanceState.getString("remark", remark);
            videoPath = savedInstanceState.getString("videoPath", videoPath);

            videoUri = savedInstanceState.getParcelable("videoUri");
            image1Uri = savedInstanceState.getParcelable("image1Uri");
            image2Uri = savedInstanceState.getParcelable("image2Uri");
            image3Uri = savedInstanceState.getParcelable("image3Uri");

            currentPhotoPath = savedInstanceState.getString("currentPhotoPath");

            if (videoUri != null) {
                videoView.setVisibility(View.VISIBLE);
                imageView_video.setVisibility(View.GONE);
                videoView.setVideoURI(videoUri);
            }

            if (image1Uri != null) {
                imageView1.setImageURI(image1Uri);
                imageView1.setVisibility(View.VISIBLE);
                imageView1.setClickable(false);
                imageView2.setVisibility(View.VISIBLE);
            }

            if (image2Uri != null) {
                imageView2.setImageURI(image2Uri);
                imageView2.setVisibility(View.VISIBLE);
                imageView2.setClickable(false);
                imageView3.setVisibility(View.VISIBLE);
            }

            if (image3Uri != null) {
                imageView3.setImageURI(image3Uri);
                imageView3.setVisibility(View.VISIBLE);
            }

            if (!TextUtils.isEmpty(testimonial)) {
                testimonialEditText.setText(testimonial);
            }
            if (!TextUtils.isEmpty(remark)) {
                remarkEditText.setText(remark);
            }

            if (EyeBlinkActivity.bitmap != null) {

                Bitmap thumbnail = EyeBlinkActivity.bitmap;
                ByteArrayOutputStream stream = new ByteArrayOutputStream();
                thumbnail.compress(Bitmap.CompressFormat.JPEG, 100, stream);
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                thumbnail.compress(Bitmap.CompressFormat.JPEG, 70, byteArrayOutputStream);
                EyeBlink = Base64.encodeToString(byteArrayOutputStream.toByteArray(), Base64.DEFAULT);
                imageViewEyeBlink.setImageBitmap(thumbnail);
                imageViewEyeBlink.setRotation(270f);

            }

            if (videoUri != null && TextUtils.isEmpty(videoPath)) {
                //video uri not null video not compressed
                //compressVideo();
                new CompressVideo().execute();
            }

        }

    }

    @Override
    protected void onResume() {
        super.onResume();
        String locale = GramSwarajAbhiyan.getPreferenceManager().getLocale();
        if (TextUtils.equals(locale, "en")) {
            CommonMethods.setLocale("en", getResources());
        } else {
            CommonMethods.setLocale("hi", getResources());
        }
    }

    private void latlong() {
        Bundle bundle = getIntent().getExtras();
        districtLGD = bundle.getString("districtLGDCode");
        BigDecimal bigDecimallatitude = new BigDecimal(current_latitude).setScale(6, RoundingMode.HALF_EVEN);
        BigDecimal bigDecimallongitude = new BigDecimal(current_longitude).setScale(6, RoundingMode.HALF_EVEN);
        String url = "http://reversegeocoding.nic.in/GetVillageDetails/api/GeoData/getVillageDetails?lon=" + bigDecimallongitude.doubleValue() + "&lat=" + bigDecimallatitude.doubleValue();
        mRequestQueue = Volley.newRequestQueue(this);
        mStringRequest = new StringRequest(Request.Method.GET, url, new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                try {

                    JSONArray jr = new JSONArray(response);
                    JSONObject jb = (JSONObject) jr.getJSONObject(0);
                    String district_lgd = jb.getString("district_lgd");
                    if (TextUtils.equals(district_lgd, districtLGD)) {
                        upload();
                    } else {

                        new SweetAlertDialog(Upload.this, SweetAlertDialog.WARNING_TYPE)
                                .setTitleText(mContext.getResources().getString(R.string.lat_long))
                                .setContentText(mContext.getResources().getString(R.string.location_matched))
                                .setConfirmText(mContext.getResources().getString(R.string.ok))
                                .setConfirmClickListener(new SweetAlertDialog.OnSweetClickListener() {
                                    @Override
                                    public void onClick(SweetAlertDialog sDialog) {
                                        sDialog.dismissWithAnimation();
                                        upload();
                                    }
                                })


                                .show();

                    }


                } catch (Exception e) {
                    e.printStackTrace();
                    /// Toast.makeText(getApplicationContext(), e.getMessage(), Toast.LENGTH_LONG).show();
                    upload();
                }


            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                upload();
//                Log.i(TAG, "Error :" + error.toString());
            }
        });

        mRequestQueue.add(mStringRequest);
    }

    private void populateModeSpinner() {
        LoginSpinner = findViewById(R.id.spinner1);
        try {
            LoginJsonArray = new JSONArray(CommonMethods.loadJSONFromAsset(getApplicationContext(), "login_mode.json"));
            for (int i = 0; i < LoginJsonArray.length(); i++) {
                JSONObject jsonObject = LoginJsonArray.getJSONObject(i);

                if (GramSwarajAbhiyan.getPreferenceManager().getLocale().equals("hi")) {
                    LoginArrayList.add(jsonObject.getString("Login_Type_Hindi"));
                } else {
                    LoginArrayList.add(jsonObject.getString("Login_Type"));
                }


            }
        } catch (Exception e) {
            e.printStackTrace();
        }
      /*  Collections.sort(LoginArrayList, new Comparator<String>() {
            @Override
            public int compare(String s1, String s2) {
                return s1.compareToIgnoreCase(s2);
            }
        });*/
        ArrayAdapter<String> stateAdapter = new ArrayAdapter<String>(this, R.layout.spinner_textview, LoginArrayList);
        LoginSpinner.setAdapter(stateAdapter);

        LoginSpinner.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
//                schemeArrayList.clear();
                LoginName = LoginSpinner.getText().toString();

//                     if ((LoginName.equals("ऑफलाइन") || (LoginName.equals("Offline")){
//                               logincode="2";
//
//                }
//                else if ((LoginName.equals("ऑफलाइन") || (LoginName.equals("Offline")){
//                    logincode="2";
//
//                }


                if (LoginName.equals("ऑफलाइन") || LoginName.equals("Offline")) {
                    logincode = "1";
                } else if (LoginName.equals("ऑनलाइन") || LoginName.equals("Online")) {
                    logincode = "2";
                } else {

                    logincode = "3";
                }


//                String error = TextUtils.equals(locale, "en") ? "Error" : "त्रुटि",
//                    String str=  TextUtils.equals(LoginName,"ऑफलाइन") ? "ऑफलाइन":"";


//                for (int i = 0; i < LoginJsonArray.length(); i++) {
//                    try {
//                        JSONObject jsonObject = LoginJsonArray.getJSONObject(i);
//
//                        logincode = jsonObject.getString("Type");
//
//                     String str=logincode;
////                        userName = editTextMobile.getText().toString();
////                        password = editTextPassword.getText().toString();
////                        name = editTextname.getText().toString();
////                        email = editTextemail.getText().toString();
////                        userName = "";
////                        password = "";
////                        name = "";
////                        email = "";
////                        editTextMobile.setText("");
////                        editTextPassword.setText("");
////                        editTextname.setText("");
////                        editTextemail.setText("");
////                        userName = editTextMobile.getText().toString().toUpperCase();
////                        editTextMobile.setEnabled(true);
////                        editTextPassword.setEnabled(true);
////                        editTextemail.setEnabled(true);
////                        editTextname.setEnabled(true);
//
//
////                        if (jsonObject.get("Login_Type").equals(LoginName)
////                                || jsonObject.get("Login_Type_Hindi").equals(LoginName)) {
////                            logincode = jsonObject.getString("Login_Code");
////                            editTextMobile.setError(null);
////                            editTextPassword.setError(null);
////                            editTextemail.setError(null);
////                            editTextname.setError(null);
////                            if (logincode.equals("o")) {
////
////                                userName = "";
////                                editTextMobile.setText("");
////                                userName = editTextMobile.getText().toString().toUpperCase();
////                                editTextMobile.setEnabled(true);
////                                editTextPassword.setEnabled(true);
////                                editTextemail.setEnabled(true);
////                                editTextname.setEnabled(true);
////
////                                textInputLayout2.setVisibility(View.VISIBLE);
////                                textInputLayout3.setVisibility(View.GONE);
//////                                sendotp.setVisibility(View.GONE);
////                                buttonLogin.setVisibility(View.VISIBLE);
////                                textInputLayout4.setVisibility(View.GONE);
////                                editTextname.setVisibility(View.GONE);
////                                buttonLogin.setText(mContext.getResources().getString(R.string.login));
////                            } else {
////                                userName = "";
////                                editTextMobile.setText("");
////                                userName = editTextMobile.getText().toString().toUpperCase();
////                                editTextMobile.setEnabled(true);
////                                editTextPassword.setEnabled(true);
////                                editTextemail.setEnabled(true);
////                                editTextname.setEnabled(true);
////                                buttonLogin.setText(mContext.getResources().getString(R.string.send_otp));
////                                textInputLayout3.setVisibility(View.VISIBLE);
////                                textInputLayout4.setVisibility(View.VISIBLE);
////                                editTextname.setVisibility(View.VISIBLE);
//////                                sendotp.setVisibility(View.VISIBLE);
////                                buttonLogin.setVisibility(View.VISIBLE);
////
////                                textInputLayout2.setVisibility(View.GONE);
////                            }
////                        }
//                    } catch (Exception e) {
//
//                        e.printStackTrace();
//                    }
//                }
            }
        });
    }

    private void fillDate() {
/*
        try {
            String dateString = appSharedPreference.getstart_date();
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            Date date = sdf.parse(dateString);




            String datetime=null;
            DateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd");
            SimpleDateFormat d= new SimpleDateFormat("dd-MMM-yyyy");
            try {
                Date convertedDate = inputFormat.parse(dateString);
                datetime = d.format(convertedDate);
                startDateEditText.setText(datetime);


            }catch (ParseException e)
            {

            }



            startDate = date.getTime();

        } catch (ParseException e) {
            e.printStackTrace();
        }*/


/*
        try {
            String dateString = appSharedPreference.getend_date();
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            Date date = sdf.parse(dateString);

            endDate = date.getTime();

            String datetime=null;
            DateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd");
            SimpleDateFormat d= new SimpleDateFormat("dd-MMM-yyyy");
            try {
                Date convertedDate = inputFormat.parse(dateString);
                datetime = d.format(convertedDate);
                endDateEditText.setText(datetime);


            }catch (ParseException e)
            {

            }

        } catch (ParseException e) {
            e.printStackTrace();
        }
*/


        startDateEditText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                final Calendar c = Calendar.getInstance();
                mYear = c.get(Calendar.YEAR);
                mMonth = c.get(Calendar.MONTH);
                mDay = c.get(Calendar.DAY_OF_MONTH);
                DatePickerDialog datePickerDialog = new DatePickerDialog(Upload.this,
                        new DatePickerDialog.OnDateSetListener() {
                            @Override
                            public void onDateSet(DatePicker view, int year, int monthOfYear, int dayOfMonth) {


                                startDateEditText.setText(CommonMethods.formatDate("dd-MM-yyyy", "dd-MMM-yyyy", dayOfMonth + "-" + CommonMethods.checkZero((monthOfYear + 1)) + "-" + year));
                                startDate = CommonMethods.formatDate("dd-MMM-yyyy", "yyyy-MM-dd", startDateEditText.getText().toString());
                                startDateEditText.setTextColor(Color.parseColor("#212121"));
                                endDateEditText.setClickable(true);
                            }
                        }, mYear, mMonth, mDay);
                //datePickerDialog.getDatePicker().setMaxDate(CommonMethods.currentDate());
                datePickerDialog.show();
            }
        });

        endDateEditText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (startDate == null) {
                    Toast.makeText(getApplicationContext(), getString(R.string.start_date_first), Toast.LENGTH_LONG).show();
                } else {

                    final Calendar c = Calendar.getInstance();
                    mYear = c.get(Calendar.YEAR);
                    mMonth = c.get(Calendar.MONTH);
                    mDay = c.get(Calendar.DAY_OF_MONTH);
                    SimpleDateFormat targetFormat = new SimpleDateFormat("dd-MMM-yyyy");
                    Date date;
                    try {
                        date = targetFormat.parse(startDateEditText.getText().toString());
                    } catch (ParseException e) {
                        throw new RuntimeException(e);
                    }


                    DatePickerDialog datePickerDialog = new DatePickerDialog(Upload.this,
                            new DatePickerDialog.OnDateSetListener() {
                                @Override
                                public void onDateSet(DatePicker view, int year, int monthOfYear, int dayOfMonth) {
                                    SimpleDateFormat originalFormat = new SimpleDateFormat("dd-MM-yyyy");
                                    SimpleDateFormat targetFormat = new SimpleDateFormat("dd-MMM-yyyy");
                                    Date date;
                                    try {
                                        date = originalFormat.parse(dayOfMonth + "-" + (monthOfYear + 1) + "-" + year);

                                        endDateEditText.setText(CommonMethods.formatDate("dd-MM-yyyy", "dd-MMM-yyyy", dayOfMonth + "-" + CommonMethods.checkZero((monthOfYear + 1)) + "-" + year));
                                        endDate = CommonMethods.formatDate("dd-MMM-yyyy", "yyyy-MM-dd", startDateEditText.getText().toString());
                                        endDateEditText.setTextColor(Color.parseColor("#212121"));
                                    } catch (ParseException ex) {
                                        ex.printStackTrace();
                                    }
                                }
                            }, mYear, mMonth, mDay);
                    datePickerDialog.getDatePicker().setMinDate(date.getTime());
                    datePickerDialog.show();
                }
            }
        });
    }

    public String getCountOfDays(String createdDateString, String expireDateString) {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());

        Date createdConvertedDate = null, expireCovertedDate = null, todayWithZeroTime = null;
        try {
            createdConvertedDate = dateFormat.parse(createdDateString);
            expireCovertedDate = dateFormat.parse(expireDateString);

            Date today = new Date();

            todayWithZeroTime = dateFormat.parse(dateFormat.format(today));
        } catch (ParseException e) {
            e.printStackTrace();
        }

        int cYear = 0, cMonth = 0, cDay = 0;

        if (createdConvertedDate.after(todayWithZeroTime)) {
            Calendar cCal = Calendar.getInstance();
            cCal.setTime(createdConvertedDate);
            cYear = cCal.get(Calendar.YEAR);
            cMonth = cCal.get(Calendar.MONTH);
            cDay = cCal.get(Calendar.DAY_OF_MONTH);

        } else {
            Calendar cCal = Calendar.getInstance();
            cCal.setTime(todayWithZeroTime);
            cYear = cCal.get(Calendar.YEAR);
            cMonth = cCal.get(Calendar.MONTH);
            cDay = cCal.get(Calendar.DAY_OF_MONTH);
        }


    /*Calendar todayCal = Calendar.getInstance();
    int todayYear = todayCal.get(Calendar.YEAR);
    int today = todayCal.get(Calendar.MONTH);
    int todayDay = todayCal.get(Calendar.DAY_OF_MONTH);
    */

        Calendar eCal = Calendar.getInstance();
        eCal.setTime(expireCovertedDate);

        int eYear = eCal.get(Calendar.YEAR);
        int eMonth = eCal.get(Calendar.MONTH);
        int eDay = eCal.get(Calendar.DAY_OF_MONTH);

        Calendar date1 = Calendar.getInstance();
        Calendar date2 = Calendar.getInstance();

        date1.clear();
        date1.set(cYear, cMonth, cDay);
        date2.clear();
        date2.set(eYear, eMonth, eDay);

        long diff = date2.getTimeInMillis() - date1.getTimeInMillis();

        float dayCount = (float) diff / (24 * 60 * 60 * 1000);
        count = dayCount;
        return ("" + (int) dayCount + " Days");

    }

    private void upload() {
        testimonial = testimonialEditText.getText().toString();
        Jan = editTextJanbhagedari.getText().toString();
        event_text = editTextEvent.getText().toString();
//        if (TextUtils.isEmpty(startDate)) {
//            uploadButton.setClickable(true);
//
//            String locale = GramSwarajAbhiyan.getPreferenceManager().getLocale();
//            String error = TextUtils.equals(locale, "en") ? "Error" : "त्रुटि",
//                    start_date = TextUtils.equals(locale, "en") ? "Please Select Event Start Date !" : "कृपया कार्यक्रम आरंभ करने की तिथि चुनें !",
//                    ok = TextUtils.equals(locale, "en") ? "OK" : "ठीक";
//            new SweetAlertDialog(Upload.this, SweetAlertDialog.WARNING_TYPE)
//                    .setTitleText(error)
//                    .setContentText(start_date)
//                    .setConfirmText(ok)
//                    .setConfirmClickListener(new SweetAlertDialog.OnSweetClickListener() {
//                        @Override
//                        public void onClick(SweetAlertDialog sDialog) {
//                            sDialog.dismissWithAnimation();
////                                    finish();
//                        }
//                    })
//                    .show();
//        } else if (TextUtils.isEmpty(endDate)) {
//
//            uploadButton.setClickable(true);
//            String locale = GramSwarajAbhiyan.getPreferenceManager().getLocale();
//            String error = TextUtils.equals(locale, "en") ? "Error" : "त्रुटि",
//                    end_date = TextUtils.equals(locale, "en") ? "Please Select Event End Date !" : "कृपया कार्यक्रम अंतिम करने की तिथि चुनें !",
//                    ok = TextUtils.equals(locale, "en") ? "OK" : "ठीक";
//            new SweetAlertDialog(Upload.this, SweetAlertDialog.WARNING_TYPE)
//                    .setTitleText(error)
////                    .setContentText(mContext.getResources().getString(R.string.logout) + "\n" +mContext.getResources().getString(R.string.syn_data_erased))
//                    .setContentText(end_date)
//                    .setConfirmText(ok)
//                    .setConfirmClickListener(new SweetAlertDialog.OnSweetClickListener() {
//                        @Override
//                        public void onClick(SweetAlertDialog sDialog) {
//                            sDialog.dismissWithAnimation();
////                                    finish();
//                        }
//                    })
//                    .show();
//        } else if
//        (TextUtils.isEmpty(logincode)) {
//            uploadButton.setClickable(true);
//            String locale = GramSwarajAbhiyan.getPreferenceManager().getLocale();
//            String error = TextUtils.equals(locale, "en") ? "Error" : "त्रुटि",
//                    event_mode = TextUtils.equals(locale, "en") ? "Please Select Event Mode !" : "कृपया इवेंट मोड चुनें !",
//                    ok = TextUtils.equals(locale, "en") ? "OK" : "ठीक";
//            new SweetAlertDialog(Upload.this, SweetAlertDialog.WARNING_TYPE)
//                    .setTitleText(error)
////                    .setContentText(mContext.getResources().getString(R.string.logout) + "\n" +mContext.getResources().getString(R.string.syn_data_erased))
//                    .setContentText(event_mode)
//                    .setConfirmText(ok)
//                    .setConfirmClickListener(new SweetAlertDialog.OnSweetClickListener() {
//                        @Override
//                        public void onClick(SweetAlertDialog sDialog) {
//                            sDialog.dismissWithAnimation();
////                                    finish();
//                        }
//                    })
//                    .show();
//        } else if (TextUtils.isEmpty(event_text)) {
//            uploadButton.setClickable(true);
//            String locale = GramSwarajAbhiyan.getPreferenceManager().getLocale();
//            String error = TextUtils.equals(locale, "en") ? "Error" : "त्रुटि",
//                    event_details = TextUtils.equals(locale, "en") ? "Please Enter  Event Details !" : "कृपया कार्यक्रम का विवरण दर्ज करें !",
//                    ok = TextUtils.equals(locale, "en") ? "OK" : "ठीक";
//            new SweetAlertDialog(Upload.this, SweetAlertDialog.WARNING_TYPE)
//                    .setTitleText(error).setContentText(event_details)
//                    .setConfirmText(ok)
//                    .setConfirmClickListener(new SweetAlertDialog.OnSweetClickListener() {
//                        @Override
//                        public void onClick(SweetAlertDialog sDialog) {
//                            sDialog.dismissWithAnimation();
////                                    finish();
//                        }
//                    })
//                    .show();
//        } else if (TextUtils.isEmpty(Jan)) {
//            uploadButton.setClickable(true);
//            String locale = GramSwarajAbhiyan.getPreferenceManager().getLocale();
//            String error = TextUtils.equals(locale, "en") ? "Error" : "त्रुटि",
//                    janbhagedari = TextUtils.equals(locale, "en") ? "Please Enter Jan Bhagidari in Number !" : "कृपया संख्या में जनभागीदारी दर्ज करें !",
//                    ok = TextUtils.equals(locale, "en") ? "OK" : "ठीक";
//
//            new SweetAlertDialog(Upload.this, SweetAlertDialog.WARNING_TYPE)
//                    .setTitleText(error)
//                    .setContentText(janbhagedari)
//                    .setConfirmText(ok)
//                    .setConfirmClickListener(new SweetAlertDialog.OnSweetClickListener() {
//                        @Override
//                        public void onClick(SweetAlertDialog sDialog) {
//                            sDialog.dismissWithAnimation();
////                                    finish();
//                        }
//                    })
//                    .show();
//        } else {


            if ((image1 != null && !image1.isEmpty() && !image1.equals("null")) || (image2 != null && !image2.isEmpty() && !image2.equals("null"))
                    || (image3 != null && !image3.isEmpty() && !image3.equals("null"))) {
                startDateEditText.setError(null);
                endDateEditText.setError(null);
                LoginSpinner.setError(null);
                editTextEvent.setError(null);
                editTextJanbhagedari.setError(null);


                if (!TextUtils.isEmpty(videoPath)) {
                    uploadVideoToServer();
                } else {
                    if (logintype.equals("o")) {
                        officerUpload();

                        Url = APP_URL + OFFICER_UPLOAD;

                    } else {
//                    finalUploads();
                        officerUpload();
                        Url = APP_URL + CITIZEN_UPLOAD;
                        remark = remarkEditText.getText().toString();
                    }
                }
            } else {

                String locale = GramSwarajAbhiyan.getPreferenceManager().getLocale();
                String error = TextUtils.equals(locale, "en") ? "Error" : "त्रुटि",
                        capture_image = TextUtils.equals(locale, "en") ? "Please capture image !" : "कृपया छवि कैप्चर करें !",
                        ok = TextUtils.equals(locale, "en") ? "OK" : "ठीक";

                new SweetAlertDialog(Upload.this, SweetAlertDialog.WARNING_TYPE)
                        .setTitleText(error)
//                    .setContentText(mContext.getResources().getString(R.string.logout) + "\n" +mContext.getResources().getString(R.string.syn_data_erased))
                        .setContentText(capture_image)
                        .setConfirmText(ok)
                        .setConfirmClickListener(new SweetAlertDialog.OnSweetClickListener() {
                            @Override
                            public void onClick(SweetAlertDialog sDialog) {
                                sDialog.dismissWithAnimation();
//                                    finish();
                            }
                        })
                        .show();


            }


//        }

    }

    String TAG = "taf";

    public void uploadVideoToServer() {
        String locale = GramSwarajAbhiyan.getPreferenceManager().getLocale();
        String loading = TextUtils.equals(locale, "en") ? "Uploading video" : "वीडियो अपलोड हो रहा है";
        kProgressHUD = KProgressHUD.create(Upload.this);
        kProgressHUD.setStyle(KProgressHUD.Style.SPIN_INDETERMINATE)
                .setDetailsLabel(loading)
                .setCancellable(false)
                .setAnimationSpeed(2)
                .setDimAmount(0.5f)
                .show();
        String accessToken = GramSwarajAbhiyan.getPreferenceManager().getAccessToken();
        String ip = null;
        String ipaddress = CommonMethods.getdeviceIpAddress(ip);
        String checkFlag;

//        String strFinalUrl = "http://164.100.192.54/akamwebapi/AKAM/FileUpload";
//        String strFinalUrl = "FileUpload";
        String strFinalUrl = APP_URL + File_Upload;
        //String strFinalUrl = baseVideoUrl+"uploadSurveyVideo";

        VolleyMultipartRequest multipartRequest = new VolleyMultipartRequest(getApplicationContext(),
                Request.Method.POST, strFinalUrl, new Response.Listener<NetworkResponse>() {
            @Override
            public void onResponse(NetworkResponse response) {
                kProgressHUD.dismiss();
                String url = new String(response.data);
                url = url.substring(1, url.length() - 1);
                Log.d(TAG, "onResponse: " + url);
                video_url = url;

                if (logintype.equals("o")) {
                    officerUpload();
                    Url = APP_URL + OFFICER_UPLOAD;
                } else {
//                    finalUploads();
                    officerUpload();
                    Url = APP_URL + CITIZEN_UPLOAD;
                    remark = remarkEditText.getText().toString();
                }


            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                kProgressHUD.dismiss();
                if (logintype.equals("o")) {
                    officerUpload();
                    Url = APP_URL + OFFICER_UPLOAD;
                } else {
//                    finalUploads();
                    officerUpload();

                    Url = APP_URL + CITIZEN_UPLOAD;
                    remark = remarkEditText.getText().toString();
                }

            }
        }) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();

                return params;
            }

            @Override
            public Map<String, String> getHeaders() throws AuthFailureError {
                Map<String, String> mHeaders = new HashMap<String, String>();
                mHeaders.put("Application-Version", CommonMethods.getApplicationVersionName(Upload.this));
                mHeaders.put("Authorization-Key", "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiI5NzE3MjY5NDE1IiwiZXhwIjoxMDAwMH0.oRBbZDX2KoSEf4LpYTBc505x7ULK9yNE2DKhh2I8mW8");
                mHeaders.put("Device-Type", "android");
                mHeaders.put("imei", imei);
                mHeaders.put("Authorization", "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiI5NzE3MjY5NDE1IiwiZXhwIjoxMDAwMH0.oRBbZDX2KoSEf4LpYTBc505x7ULK9yNE2DKhh2I8mW8");
                mHeaders.put("mobile", GramSwarajAbhiyan.getPreferenceManager().getUsername());
                mHeaders.put("camcode", schemeCode);
                mHeaders.put("stcode", stateLGD);

                /*try {
                    String strFinalToken = MySharedPref.getAuthorizationToken(context).getToken_type() + " " + MySharedPref.getAuthorizationToken(context).getAccess_token();
                    mHeaders.put("Authorization", strFinalToken);
                    mHeaders.put("app_id", Installation.id(context));
                    mHeaders.put("Host", "missionantyodaya.nic.in");
                    mHeaders.put("language_code", strLanguageToLoad);
                    PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
                    mHeaders.put("app_version", packageInfo.versionName);
                    if (MySharedPref.getImei(context) != null) {
                        mHeaders.put("client_imei_no", MySharedPref.getImei(context));
                    } else if (GetAddress.getIMEI(context) != null) {
                        MySharedPref.saveImei(context, GetAddress.getIMEI(context));
                        mHeaders.put("client_imei_no", GetAddress.getIMEI(context));
                    } else
                        mHeaders.put("client_imei_no", "XXXXXXXXXXXXXXX");

                    if (GetAddress.getIPAddress(true) != null)
                        mHeaders.put("client_ip_address", GetAddress.getIPAddress(true));
                    else
                        mHeaders.put("client_ip_address", "XXX.XXX.XXX.XXX");

                    mHeaders.put("client_mac_address", String.valueOf(MySharedPref.getMacAddress(context)));
                    mHeaders.put("device_id", MySharedPref.getDeviceId(context));
                    mHeaders.put("latitude", String.valueOf(dLatitude));
                    mHeaders.put("longitude", String.valueOf(dLongitude));

                    Log.d(TAG, "uploadimage " + mHeaders.toString());

                } catch (Exception e) {
                    MyAlert.showAlert(context, R.mipmap.icon_error, context.getString(R.string.app_error), e.getMessage(), "019-031");
                }
*/
                return (mHeaders != null) ? mHeaders : super.getHeaders();
            }

            @Override
            protected Map<String, DataPart> getByteData() {
                //   Log.d(TAG, "getByteData:savedVideoPath "+savedVideoPath);
                Map<String, DataPart> params = new HashMap<>();

                String strVideoFileName = videoPath.substring(videoPath.lastIndexOf("/") + 1);

                params.put("File", new DataPart(strVideoFileName, convertFileToByteArray(videoPath), "video/mp4"));

                return params;
            }
        };
        VolleySingleton.getInstance(getBaseContext()).addToRequestQueue(multipartRequest);
    }

    public void officerUpload() {
        if (logintype.equals("o")) {
//            officerUpload();
            Url = APP_URL + OFFICER_UPLOAD;
        } else {
//                    finalUploads();
//            officerUpload();

            Url = APP_URL + CITIZEN_UPLOAD;
            remark = remarkEditText.getText().toString();
        }
        Bundle bundle = getIntent().getExtras();
        schemeCode = bundle.getString("schemeCode");
        stateLGD = bundle.getString("stateLGDCode");
        districtLGD = bundle.getString("districtLGDCode");
        stateName = bundle.getString("stateName");
        districtName = bundle.getString("districtName");
        workName = bundle.getString("schemeName");
        blockLGD = bundle.getString("blockLGDCode");
        blockName = bundle.getString("blockName");
        compaigneventCode = bundle.getString("compaigneventCode");
        subeventName = bundle.getString("subeventName");
        subeventCode = bundle.getString("subeventCode");


        remark = remarkEditText.getText().toString();
        Jan = editTextJanbhagedari.getText().toString();
        event_text = editTextEvent.getText().toString();
        String locale = GramSwarajAbhiyan.getPreferenceManager().getLocale();
        String loading = TextUtils.equals(locale, "en") ? "Loading Data" : "डेटा लोड हो रहा है";
        kProgressHUD = KProgressHUD.create(Upload.this);
        kProgressHUD.setStyle(KProgressHUD.Style.SPIN_INDETERMINATE)
                .setDetailsLabel(loading)
                .setCancellable(false)
                .setAnimationSpeed(2)
                .setDimAmount(0.5f)
                .show();
        JSONObject jsonObject = new JSONObject();
        String ip = null;
        String ipaddress = CommonMethods.getdeviceIpAddress(ip);
        rating = String.valueOf(ratingbar.getRating());
//        Toast.makeText(getApplicationContext(), rating, Toast.LENGTH_LONG).show();
        TelephonyManager tel = (TelephonyManager) getSystemService(Context.TELEPHONY_SERVICE);
       String types= GramSwarajAbhiyan.getPreferenceManager().getEventType();

        try {


            String checkFlag;
            if (checkBox.isChecked()) {
                checkFlag = "Y";
            } else {
                checkFlag = "N";
            }
            jsonObject.put("testimonialflag", checkFlag);
            jsonObject.put("logintype", logintype);
//            jsonObject.put("startdate", startDate);
//            jsonObject.put("enddate", endDate);
//            jsonObject.put("eventmode", logincode);
//            jsonObject.put("eventtext", event_text);
//            jsonObject.put("Janbhagedari", Jan);

            jsonObject.put("name", GramSwarajAbhiyan.getPreferenceManager().getName());
            jsonObject.put("mobile", GramSwarajAbhiyan.getPreferenceManager().getUsername());
            jsonObject.put("email", email);
            jsonObject.put("latitude", current_latitude);
            jsonObject.put("longitude", current_longitude);
            jsonObject.put("image1", image1);
            jsonObject.put("image2", image2);
            jsonObject.put("image3", image3);
            jsonObject.put("eyeblinkimage", EyeBlink);
            jsonObject.put("video", "");
            jsonObject.put("videopath", video_url);
            jsonObject.put("rating", rating);
            jsonObject.put("testimonial", testimonial);
            jsonObject.put("comment", remark);
            if (types.equals("1")){
                jsonObject.put("sname", "");
                jsonObject.put("dname", "");
                jsonObject.put("bname","");
                jsonObject.put("pname", "");
                jsonObject.put("lgdscode", "");
                jsonObject.put("lgddcode", "");
                jsonObject.put("lgdbcode","");
                jsonObject.put("lgdpcode", "");
            }
            else {
                jsonObject.put("sname", stateName);
                jsonObject.put("dname", districtName);
                jsonObject.put("bname", blockName);
                jsonObject.put("pname", panchayatName);
                jsonObject.put("lgdscode", stateLGD);
                jsonObject.put("lgddcode", districtLGD);
                jsonObject.put("lgdbcode", blockLGD);
                jsonObject.put("lgdpcode", panchayatLGD);
            }
            jsonObject.put("campaignname", workName);
            jsonObject.put("campaigncode", schemeCode);


            jsonObject.put("eventid", compaigneventCode);
            jsonObject.put("eventtype", GramSwarajAbhiyan.getPreferenceManager().getEventType());
            jsonObject.put("subeventid", subeventCode);


            jsonObject.put("ipaddress", ipaddress);
            jsonObject.put("workId", workId);
            jsonObject.put("imei", imei);
            WebServiceCall.getWebServiceCallInstance(Url)
                    .post(jsonObject, getApplicationContext())
                    .executeAsync(new WebServiceCall.WebServiceCallBackHandler() {
                @Override
                public void onServiceCallSucceed(String serviceName, String response) {
                    kProgressHUD.dismiss();

                    String locale = GramSwarajAbhiyan.getPreferenceManager().getLocale();
                    String error = TextUtils.equals(locale, "en") ? "Success" : "सफलता",
                            select_district = TextUtils.equals(locale, "en") ? "Data Successfully Uploaded" : "डेटा सफलतापूर्वक अपलोड किया गया।",
                            ok = TextUtils.equals(locale, "en") ? "OK" : "ठीक";

//                    String locale = GramSwarajAbhiyan.getPreferenceManager().getLocale();
//
//                    if (TextUtils.equals(locale, "en")) {
//                        CommonMethods.setLocale("en", getResources());

                    SweetAlertDialog pDialog = new SweetAlertDialog(Upload.this, SweetAlertDialog.SUCCESS_TYPE);
//                new SweetAlertDialog(UploadActivity.this, SweetAlertDialog.SUCCESS_TYPE)
                    pDialog.setTitleText(error);
                    pDialog.setCancelable(false);
                    pDialog.setContentText(select_district);
                    pDialog.setConfirmText(ok);
                    pDialog.setConfirmClickListener(new SweetAlertDialog.OnSweetClickListener() {
                                @Override
                                public void onClick(SweetAlertDialog sDialog) {

                                    sDialog.dismissWithAnimation();
                                    onBackPressed();
                                }
                            })
                            .show();

//                    } else {
//                        CommonMethods.setLocale("hi", getResources());
//                        SweetAlertDialog pDialog = new SweetAlertDialog(Upload.this, SweetAlertDialog.SUCCESS_TYPE);
////                new SweetAlertDialog(UploadActivity.this, SweetAlertDialog.SUCCESS_TYPE)
//                        pDialog.setTitleText("सफलता");
//                        pDialog.setCancelable(false);
//                        pDialog.setContentText("डेटा सफलतापूर्वक अपलोड किया गया।");
//                        pDialog.setConfirmText("ठीक ");
//                        pDialog.setConfirmClickListener(new SweetAlertDialog.OnSweetClickListener() {
//                                    @Override
//                                    public void onClick(SweetAlertDialog sDialog) {
//
//                                        sDialog.dismissWithAnimation();
//                                        onBackPressed();
//                                    }
//                                })
//                                .show();
//                    }
                }

                @Override
                public void onServiceStatusFailed(String serviceName, String response) {
                    kProgressHUD.dismiss();
                    String message = "";
                    String locale = GramSwarajAbhiyan.getPreferenceManager().getLocale();
                    String error = TextUtils.equals(locale, "en") ? "Failure" : "असफलता",
                            ok = TextUtils.equals(locale, "en") ? "OK" : "ठीक";
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        message = jsonObject.getString("message");
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    if (message.equals("Please update your application from Store")) {

                        SweetAlertDialog pDialog = new SweetAlertDialog(Upload.this, SweetAlertDialog.WARNING_TYPE);
                        pDialog.setTitleText(error);
                        pDialog.setCancelable(false);
                        pDialog.setContentText(message);
                        pDialog.setConfirmText(ok);
                        pDialog.setConfirmClickListener(new SweetAlertDialog.OnSweetClickListener() {
                                    @Override
                                    public void onClick(SweetAlertDialog sDialog) {
                                        String r = "https://play.google.com/store/apps/details?id=rural.samaveshi_vikaas";
                                        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(r));
                                        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                                        intent.setPackage("com.android.chrome");
                                        startActivity(intent);
                                        sDialog.dismissWithAnimation();
//                            finish();
                                    }
                                })
                                .show();
                    } else {
                        SweetAlertDialog pDialog = new SweetAlertDialog(Upload.this, SweetAlertDialog.WARNING_TYPE);
                        pDialog.setTitleText(error);
                        pDialog.setCancelable(false);
                        pDialog.setContentText(message);
                        pDialog.setConfirmText(ok);
                        pDialog.setConfirmClickListener(new SweetAlertDialog.OnSweetClickListener() {
                                    @Override
                                    public void onClick(SweetAlertDialog sDialog) {
                                        sDialog.dismissWithAnimation();
//                            finish();
                                    }
                                })
                                .show();
                    }


//                    String message = "";
//                    try {
//                        JSONObject jsonObject = new JSONObject(response);
//                        message = jsonObject.getString("message");
//                    } catch (Exception e) {
//                        e.printStackTrace();
//                    }
//                    String locale = GramSwarajAbhiyan.getPreferenceManager().getLocale();
//                    String error = TextUtils.equals(locale, "en") ? "Failure" : "असफलता",
//                            ok = TextUtils.equals(locale, "en") ? "OK" : "ठीक";
//
//
//                    SweetAlertDialog pDialog = new SweetAlertDialog(Upload.this, SweetAlertDialog.WARNING_TYPE);
////                new SweetAlertDialog(UploadActivity.this, SweetAlertDialog.SUCCESS_TYPE)
//                    pDialog.setTitleText(error);
//                    pDialog.setCancelable(false);
//                    pDialog.setContentText(message);
//                    pDialog.setConfirmText(ok);
//                    pDialog.setConfirmClickListener(new SweetAlertDialog.OnSweetClickListener() {
//                                @Override
//                                public void onClick(SweetAlertDialog sDialog) {
//
//                                    sDialog.dismissWithAnimation();
//                                }
//                            })
//                            .show();
                }

                @Override
                public void onServiceCallFailed(String serviceName, Exception e) {
                    kProgressHUD.dismiss();

                    String locale = GramSwarajAbhiyan.getPreferenceManager().getLocale();
                    String unable_process = TextUtils.equals(locale, "en") ? "Unable to process" : "प्रोसेस करने में अक्षम",
                            ok = TextUtils.equals(locale, "en") ? "OK" : "ठीक",
                            error = TextUtils.equals(locale, "en") ? "Error" : "त्रुटि";


                    SweetAlertDialog pDialog = new SweetAlertDialog(Upload.this, SweetAlertDialog.WARNING_TYPE);
//                new SweetAlertDialog(UploadActivity.this, SweetAlertDialog.SUCCESS_TYPE)
                    pDialog.setTitleText(error);
                    pDialog.setCancelable(false);
                    pDialog.setContentText(unable_process);
                    pDialog.setConfirmText(ok);
                    pDialog.setConfirmClickListener(new SweetAlertDialog.OnSweetClickListener() {
                                @Override
                                public void onClick(SweetAlertDialog sDialog) {

                                    sDialog.dismissWithAnimation();
                                }
                            })
                            .show();
                }
            }, "Inspector Login");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @SuppressLint("MissingSuperCall")
    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {


        if (requestCode == REQUEST_CODE_VIDEO_CAPTURE && resultCode == RESULT_OK) {
            videoUri = data.getData();
            videoView.setVisibility(View.VISIBLE);
            imageView_video.setVisibility(View.GONE);
            videoView.setVideoURI(videoUri);
            //compressVideo();
            new CompressVideo().execute();
        }
        if (requestCode == EYE_BLINK && resultCode == AppCompatActivity.RESULT_OK) {
            Bitmap thumbnail = EyeBlinkActivity.bitmap;
            ByteArrayOutputStream stream = new ByteArrayOutputStream();
            thumbnail.compress(Bitmap.CompressFormat.JPEG, 100, stream);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            thumbnail.compress(Bitmap.CompressFormat.JPEG, 70, byteArrayOutputStream);
            EyeBlink = Base64.encodeToString(byteArrayOutputStream.toByteArray(), Base64.DEFAULT);
            imageViewEyeBlink.setImageBitmap(thumbnail);
            imageViewEyeBlink.setRotation(270f);
            //saveImage(thumbnail);
        }
        if (requestCode == CAMERA_REQUEST1 && resultCode == AppCompatActivity.RESULT_OK) {


            File mFile = new File(currentPhotoPath);
            image1Uri = Uri.fromFile(mFile);

            image1 = new ImageUtils().compressImage(currentPhotoPath, Upload.this);
            imageView1.setImageURI(image1Uri);
            imageView1.setClickable(false);
            imageView2.setVisibility(View.VISIBLE);
        }
        if (requestCode == CAMERA_REQUEST2 && resultCode == AppCompatActivity.RESULT_OK) {

            File mFile = new File(currentPhotoPath);
            image2Uri = Uri.fromFile(mFile);
            image2 = new ImageUtils().compressImage(currentPhotoPath, Upload.this);
            imageView2.setImageURI(image2Uri);
            imageView2.setClickable(false);
            imageView3.setVisibility(View.VISIBLE);
        }
        if (requestCode == CAMERA_REQUEST3 && resultCode == AppCompatActivity.RESULT_OK) {

            File mFile = new File(currentPhotoPath);
            image3Uri = Uri.fromFile(mFile);
            image3 = new ImageUtils().compressImage(currentPhotoPath, Upload.this);
            imageView3.setImageURI(image3Uri);
            imageView3.setClickable(false);
            imageView3.setVisibility(View.VISIBLE);
//            saveImage(thumbnail);
        }


        imageVideoRepo.insert(new ImageVideoEntity(1, image1, image2, image3, EyeBlink));

    }

    protected int getExifOrientation(Uri uri) throws IOException {
        ContentResolver contentResolver = getContentResolver();
        InputStream inputStream = null;
        try {
            inputStream = contentResolver.openInputStream(uri);
            if (inputStream == null) {
                throw new FileNotFoundException("can't open input stream, uri: " + uri);
            }
            ExifInterface exifInterface = null;
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
                exifInterface = new ExifInterface(inputStream);
            }
            return exifInterface.getAttributeInt(TAG_ORIENTATION, ORIENTATION_NORMAL);
        } finally {
            try {
                if (inputStream != null) {
                    inputStream.close();
                }
            } catch (IOException ignored) {
            }
        }
    }


    private void compressVideo() {
    /*    String strVideoFileName = "VID_" + Calendar.getInstance().getTimeInMillis();

        File folder = new File(Constants.FOLDER_ACTUAL_VIDEO);
        if (folder.exists()) {
            File actVideoFile = new File(folder.getAbsolutePath() + File.separator + strVideoFileName);
            if (actVideoFile.exists())
                actVideoFile.delete();

        } else {
            boolean ddd = folder.mkdirs();
            Log.e("SSS", "dsd");
        }

        String actualVideoPath = folder.getAbsolutePath() + File.separator + strVideoFileName;
        File outVideoFile = new File(actualVideoPath);

        AssetFileDescriptor videoAsset = null;
        try {
            videoAsset = getContentResolver().openAssetFileDescriptor(videoUri, "r");

            FileInputStream fis = videoAsset.createInputStream();
            FileOutputStream fos = new FileOutputStream(outVideoFile);
            byte[] buf = new byte[1024];
            int len;
            while ((len = fis.read(buf)) > 0) {
                fos.write(buf, 0, len);
            }
            fis.close();
            fos.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }


        folder = new File(Constants.FOLDER_VIDEO);
        if (!folder.exists())
            folder.mkdirs();*/

        new CompressVideo().execute();


    }

    String currentPhotoPath;

    private class CompressVideo
            extends AsyncTask<String, String, String> {

        // Initialize dialog
        Dialog dialog;

        @Override
        protected void onPreExecute() {
            String locale = GramSwarajAbhiyan.getPreferenceManager().getLocale();
            String loading = TextUtils.equals(locale, "en") ? "Compressing...":"कम्प्रेसिंग हो रही है।";
            super.onPreExecute();
            // Display dialog
            dialog = ProgressDialog.show(
                    Upload.this, "", loading);

        }

        @Override
        protected String doInBackground(String... strings) {
            // Initialize video path
            String strVideoFileName = "VID_" + Calendar.getInstance().getTimeInMillis();

            File folder = new File(Constants.FOLDER_ACTUAL_VIDEO);
            if (folder.exists()) {
                File actVideoFile = new File(folder.getAbsolutePath() + File.separator + strVideoFileName);
                if (actVideoFile.exists())
                    actVideoFile.delete();

            } else {
                boolean ddd = folder.mkdirs();
                Log.e("SSS", "dsd");
            }

            String actualVideoPath = folder.getAbsolutePath() + File.separator + strVideoFileName;
            File outVideoFile = new File(actualVideoPath);

            AssetFileDescriptor videoAsset = null;
            try {
                videoAsset = getContentResolver().openAssetFileDescriptor(videoUri, "r");

                FileInputStream fis = videoAsset.createInputStream();
                FileOutputStream fos = new FileOutputStream(outVideoFile);
                byte[] buf = new byte[1024];
                int len;
                while ((len = fis.read(buf)) > 0) {
                    fos.write(buf, 0, len);
                }
                fis.close();
                fos.close();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }


            folder = new File(Constants.FOLDER_VIDEO);
            if (!folder.exists())
                folder.mkdirs();


            try {
                // Initialize uri
                Uri uri = Uri.parse(actualVideoPath);
                // Compress video
//                videoView.setVideoURI(uri);
                videoPath
                        = SiliCompressor.with(Upload.this)
                        .compressVideo(actualVideoPath, folder.getAbsolutePath());

            } catch (URISyntaxException e) {
                e.printStackTrace();
            }
            // Return Video path
            return videoPath;
        }

        @Override
        protected void onPostExecute(String s) {
            super.onPostExecute(s);
            // Dismiss dialog
            if (dialog != null && dialog.isShowing()) {
                try {
                    dialog.dismiss();
                } catch (Exception ex) {
                }

            }


            File file = new File(s);
            // Initialize uri
            Uri uri = Uri.fromFile(file);
            // set video uri
            videoView.setVideoURI(videoUri);

            videoView.start();


        }
    }

    private File createImageFile() throws IOException {
        // Create an image file name
        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String imageFileName = "JPEG_" + timeStamp + "_";
        File storageDir = getExternalFilesDir(Environment.DIRECTORY_PICTURES);
        File image = File.createTempFile(
                imageFileName,  /* prefix */
                ".jpg",         /* suffix */
                storageDir      /* directory */
        );

        // Save a file: path for use with ACTION_VIEW intents
        currentPhotoPath = image.getAbsolutePath();
        return image;
    }

    private void dispatchTakePictureIntent(int REQ_CODE) {
        Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        takePictureIntent.putExtra(MediaStore.EXTRA_SCREEN_ORIENTATION, ActivityInfo.SCREEN_ORIENTATION_SENSOR_PORTRAIT);
        // Ensure that there's a camera activity to handle the intent
        if (takePictureIntent.resolveActivity(getPackageManager()) != null) {
            // Create the File where the photo should go
            File photoFile = null;
            try {
                photoFile = createImageFile();
            } catch (IOException ex) {
                ex.printStackTrace();
            }
            // Continue only if the File was successfully created
            if (photoFile != null) {
                Uri photoURI = FileProvider.getUriForFile(this,
                        BuildConfig.APPLICATION_ID + ".provider",
                        photoFile);
                takePictureIntent.putExtra(MediaStore.EXTRA_OUTPUT, photoURI);
                startActivityForResult(takePictureIntent, REQ_CODE);
            }
        }
    }

    private void stopTimer() {
        if (mTimer1 != null) {
            mTimer1.cancel();
            mTimer1.purge();
        }
    }

    private void startTimer() {
        mTimer1 = new Timer();
        mTt1 = new TimerTask() {
            public void run() {
                mTimerHandler.post(new Runnable() {
                    public void run() {
                        if (!CommonMethods.isGPSEnabled(Upload.this)) {
                            CommonMethods.OnGPS(Upload.this);
                        } else {
                            updateLocation();
                        }
                    }
                });
            }
        };
        mTimer1.schedule(mTt1, 1, 5000);

    }

    public void updateLocation() {
        Intent serviceIntent = new Intent(Upload.this, GlobalLocationService.class);
        startService(serviceIntent);
        if (CommonMethods.latitude != null) {
            current_latitude = CommonMethods.latitude;
            current_longitude = CommonMethods.longitude;
            current_accuracy = CommonMethods.accuracy;
        }
    }

    private Uri getImageUri() {
        m_imgUri = null;
        File m_file;
        try {
            SimpleDateFormat m_sdf = new SimpleDateFormat("yyyyMMdd_HHmmss");
            String m_curentDateandTime = m_sdf.format(new Date());
            String m_imagePath = Environment.getExternalStorageDirectory().getAbsolutePath() + File.separator + m_curentDateandTime + ".jpg";
            m_file = new File(m_imagePath);
            m_imgUri = Uri.fromFile(m_file);
        } catch (Exception p_e) {
        }
        return m_imgUri;
    }


    private static byte[] convertFileToByteArray(String filePath) {

        InputStream inputStream = null;
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        try {

            inputStream = new FileInputStream(filePath);

            byte[] buffer = new byte[16384];
            baos = new ByteArrayOutputStream();

            int bytesRead;
            while ((bytesRead = inputStream.read(buffer)) != -1) {
                baos.write(buffer, 0, bytesRead);
            }

        } catch (FileNotFoundException e) {

        } catch (IOException e) {

        } finally {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e) {

                }
            }
        }
        return baos.toByteArray();
    }

    protected void onSaveInstanceState(Bundle savedInstanceStat) {
        super.onSaveInstanceState(savedInstanceStat);
        imageVideoRepo.insert(new ImageVideoEntity(1, image1, image2, image3, EyeBlink));

        savedInstanceStat.putString("testimonial", testimonial);
        savedInstanceStat.putString("remark", remark);
        savedInstanceStat.putString("videoPath", videoPath);


//        savedInstanceStat.putString("startdate", startDate);
//        savedInstanceStat.putString("enddate", endDate);
//        savedInstanceStat.putString("eventmode", logincode);
//        savedInstanceStat.putString("eventtext", event_text);
//        savedInstanceStat.putString("Janbhagedari", Jan);


        savedInstanceStat.putString("currentPhotoPath", currentPhotoPath);
        savedInstanceStat.putParcelable("videoUri", videoUri);
        savedInstanceStat.putParcelable("image1Uri", image1Uri);
        savedInstanceStat.putParcelable("image2Uri", image2Uri);
        savedInstanceStat.putParcelable("image3Uri", image3Uri);
    }



   /* @Override
    protected void onDestroy() {
        super.onDestroy();
        EyeBlinkActivity.bitmap = null;
        imageVideoRepo.deleteAllImages();
    }*/
}