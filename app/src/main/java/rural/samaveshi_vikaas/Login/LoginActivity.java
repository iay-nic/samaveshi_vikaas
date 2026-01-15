package rural.samaveshi_vikaas.Login;

import static android.Manifest.permission.ACCESS_COARSE_LOCATION;
import static android.Manifest.permission.ACCESS_FINE_LOCATION;
import static android.Manifest.permission.GET_ACCOUNTS;
import static android.Manifest.permission.READ_EXTERNAL_STORAGE;
import static android.Manifest.permission.READ_PHONE_STATE;
import static android.Manifest.permission.READ_SMS;
import static android.Manifest.permission.WRITE_EXTERNAL_STORAGE;
import static android.content.Intent.FLAG_ACTIVITY_NEW_TASK;

import static rural.samaveshi_vikaas.Util.CommonMethods.hideKeyboard;

import android.Manifest;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.provider.Settings;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import android.telephony.TelephonyManager;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.goodiebag.pinview.Pinview;
import com.google.android.material.textfield.TextInputLayout;
import com.kaopiz.kprogresshud.KProgressHUD;
import com.weiwangcn.betterspinner.library.material.MaterialBetterSpinner;

import net.sqlcipher.database.SQLiteDatabase;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

import cn.pedant.SweetAlert.SweetAlertDialog;
import rural.samaveshi_vikaas.Database.Encryption;
import rural.samaveshi_vikaas.Database.SqlLiteDbHelper;
import rural.samaveshi_vikaas.GramSwarajAbhiyan;
import rural.samaveshi_vikaas.Util.CommonMethods;
import rural.samaveshi_vikaas.Util.GlobalLocationService;
import rural.samaveshi_vikaas.Util.WebServiceCall;
import rural.samaveshi_vikaas.R;
import rural.samaveshi_vikaas.Util.Constants;
import rural.samaveshi_vikaas.Util.CryptLib;
//Created by Ajit Ranjan on    16/05/2023_time 04:23P
public class LoginActivity extends AppCompatActivity implements Constants {
    JSONArray LoginJsonArray, schemeJsonArrays;
    //    TextInputEditText textInputLayout3,textInputLayout2;
    TextInputLayout textInputLayout3, textInputLayout2, textInputLayout4;
    private MaterialBetterSpinner LoginSpinner, districtSpinner, blockSpinner, panchayatSpinner, schemeSpinner, workSpinner;
    // private TextView orTextView;
    private AutoCompleteTextView autoCompleteTextView;
    private String LoginName, stateCode, stateShortName = "", districtName, blockName, panchayatName, schemeName, eventName;
    private ArrayList<String> LoginArrayList = new ArrayList<>(), districtArrayList = new ArrayList<>(),
            blockArrayList = new ArrayList<>(), panchayatArrayList = new ArrayList<>(), schemeArrayList = new ArrayList<>(),
            eventArrayList = new ArrayList<>(), workArrayList = new ArrayList<>();

    private KProgressHUD kProgressHUD;
    private String logincode;
    Button buttonLogin, buttonReset, sendotp;
    public static int oldLanguage = 1;
    EditText editTextMobile, editTextPassword, editTextemail, editTextname;
    Pinview pinview;
    TextView forgetPwdTextView;
    //    KProgressHUD kProgressHUD;
    private String userName, imei,UserLevel,userMobile,LGD_State_Code,StateName,LGD_District_Code,DistrictName,
            LGD_Block_Code,BlockName,LGD_Panchayat_Code,PanchayatName,NME;
    private String password;
    private String email,OTP,DynamicName;
    private String name;
    private static String ip;
    Context context;
    CryptLib cryptLib;


    LinearLayout citizenLinear, dataEntryLinear, languageLinear;
    private static final int PERMISSION_REQUEST_CODE = 200;
    SqlLiteDbHelper dbHelper = new SqlLiteDbHelper(this);
    Encryption encryption;
    CountDownTimer countDownTimer;
    private DrawerLayout mDrawerLayout;
    private ListView mDrawerList;
    private ImageView imageViewNavigation;
    private ActionBarDrawerToggle actionBarDrawerToggle;

    private String blockCharacterSet = "!#$%&'()*+,-./:;<=>?@[]^_`{|}~\"";
    private InputFilter filter = new InputFilter() {

        @Override
        public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend) {

            if (source != null && blockCharacterSet.contains(("" + source))) {
                return "";
            }
            return null;
        }
    };

    Context mContext;

    //    private static final int PERMISSION_REQUEST_CODE = 200;
//    SqlLiteDbHelper dbHelper = new SqlLiteDbHelper(this);
//    Encryption encryption;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        String locale = GramSwarajAbhiyan.getPreferenceManager().getLocale();
        if (TextUtils.equals(locale, "en")) {
            CommonMethods.setLocale("en", getResources());
        } else {
            CommonMethods.setLocale("hi", getResources());
        }

//        GramSwarajAbhiyan.getInstance().initAppLanguage(this);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);
        setContentView(R.layout.activity_login);

        mContext = this;

        InputMethodManager imm = (InputMethodManager) getSystemService(Activity.INPUT_METHOD_SERVICE);
//Hide:
        imm.toggleSoftInput(InputMethodManager.HIDE_IMPLICIT_ONLY, 0);
        WifiManager wifiManager = (WifiManager) getApplicationContext().getSystemService(WIFI_SERVICE);
        citizenLinear = findViewById(R.id.linearCitizenLogin);
        dataEntryLinear = findViewById(R.id.linearDataEntryLogin);
        languageLinear = findViewById(R.id.linearLanguage);

        SQLiteDatabase.loadLibs(getApplicationContext());
        dbHelper = new SqlLiteDbHelper(this);
        try {
            dbHelper.CopyDataBaseFromAsset();
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        dbHelper.openDataBase();
        encryption = new Encryption();
        encryption = dbHelper.Get_ContactDetails();
        citizenLinear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (!CommonMethods.isGPSEnabled(LoginActivity.this)) {
                    CommonMethods.OnGPS(LoginActivity.this);
                } else {
                    Intent intent = new Intent(getApplicationContext(), CitizenUploadActivity.class);

                    startActivity(intent);
                }
            }
        });
        dataEntryLinear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (!CommonMethods.isGPSEnabled(LoginActivity.this)) {
                    CommonMethods.OnGPS(LoginActivity.this);
                } else {
                }
            }
        });
        languageLinear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
//                chooseLanguage();
            }
        });
        if (!checkPermission()) {
            requestPermission();
        }
        startService(new Intent(LoginActivity.this, GlobalLocationService.class));


        SQLiteDatabase.loadLibs(getApplicationContext());
        dbHelper = new SqlLiteDbHelper(this);
        try {
            dbHelper.CopyDataBaseFromAsset();
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        dbHelper.openDataBase();
        encryption = new Encryption();
        encryption = dbHelper.Get_ContactDetails();
        buttonLogin = (Button) findViewById(R.id.buttonLogin);
//        sendotp = (Button) findViewById(R.id.sendotp);
        editTextMobile = (EditText) findViewById(R.id.editTextUserName);
        editTextPassword = (EditText) findViewById(R.id.editTextPassword);
        editTextemail = (EditText) findViewById(R.id.editTextemail);
        editTextname = (EditText) findViewById(R.id.editTextname);
        editTextMobile.setEnabled(false);
        editTextPassword.setEnabled(false);
        editTextemail.setEnabled(false);
        editTextname.setEnabled(false);


        buttonReset = (Button) findViewById(R.id.buttonReset);
        textInputLayout3 = (TextInputLayout) findViewById(R.id.textInputLayout3);
        textInputLayout2 = (TextInputLayout) findViewById(R.id.textInputLayout2);
        textInputLayout4 = (TextInputLayout) findViewById(R.id.textInputLayout4);
        forgetPwdTextView = (TextView) findViewById(R.id.textView4);
        LoginSpinner = findViewById(R.id.spinner1);
        mDrawerList = findViewById(R.id.left_drawer);
        mDrawerLayout = findViewById(R.id.drawer_layout);
        imageViewNavigation = findViewById(R.id.imageViewNavigation);
        imageViewNavigation.setVisibility(View.VISIBLE);
        //blockSpinner.setVisibility(View.GONE);
        // panchayatSpinner.setVisibility(View.GONE);

        imageViewNavigation.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                mDrawerLayout.openDrawer(Gravity.START);
            }
        });
        CommonMethods.populateNavigationDrawer(LoginActivity.this, mDrawerLayout,
                mDrawerList, actionBarDrawerToggle, getApplicationContext());


        buttonLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                login();
            }
        });

        buttonReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                editTextMobile.setText("");
                editTextPassword.setText("");
                editTextemail.setText("");
                editTextname.setText("");
                LoginSpinner.setText("");
                logincode = "";
                editTextMobile.setEnabled(false);
                editTextPassword.setEnabled(false);
                editTextemail.setEnabled(false);
                editTextname.setEnabled(false);

            }
        });
        populateStateSpinner();


    }
    @Override
    protected void onResume() {
        super.onResume();

    }
    private void populateStateSpinner() {
        LoginSpinner = findViewById(R.id.spinner1);
        try {
            LoginJsonArray = new JSONArray(CommonMethods.loadJSONFromAsset(getApplicationContext(), "login_type.json"));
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
                schemeArrayList.clear();
                LoginName = LoginSpinner.getText().toString();
                for (int i = 0; i < LoginJsonArray.length(); i++) {
                    try {
                        JSONObject jsonObject = LoginJsonArray.getJSONObject(i);
                        userName = editTextMobile.getText().toString();
                        password = editTextPassword.getText().toString();
                        name = editTextname.getText().toString();
                        email = editTextemail.getText().toString();
                        userName = "";
                        password = "";
                        name = "";
                        email = "";
                        editTextMobile.setText("");
                        editTextPassword.setText("");
                        editTextname.setText("");
                        editTextemail.setText("");
                        userName = editTextMobile.getText().toString().toUpperCase();
                        editTextMobile.setEnabled(true);
                        editTextPassword.setEnabled(true);
                        editTextemail.setEnabled(true);
                        editTextname.setEnabled(true);


                        if (jsonObject.get("Login_Type").equals(LoginName)
                                || jsonObject.get("Login_Type_Hindi").equals(LoginName)) {
                            logincode = jsonObject.getString("Login_Code");
                            editTextMobile.setError(null);
                            editTextPassword.setError(null);
                            editTextemail.setError(null);
                            editTextname.setError(null);
                            if (logincode.equals("o")) {

                                userName = "";
                                editTextMobile.setText("");
                                userName = editTextMobile.getText().toString().toUpperCase();
                                editTextMobile.setEnabled(true);
                                editTextPassword.setEnabled(true);
                                editTextemail.setEnabled(true);
                                editTextname.setEnabled(true);

                                textInputLayout2.setVisibility(View.VISIBLE);
                                textInputLayout3.setVisibility(View.GONE);
//                                sendotp.setVisibility(View.GONE);
                                buttonLogin.setVisibility(View.VISIBLE);
                                textInputLayout4.setVisibility(View.GONE);
                                editTextname.setVisibility(View.GONE);
                                buttonLogin.setText(mContext.getResources().getString(R.string.login));
                            } else {
                                userName = "";
                                editTextMobile.setText("");
                                userName = editTextMobile.getText().toString().toUpperCase();
                                editTextMobile.setEnabled(true);
                                editTextPassword.setEnabled(true);
                                editTextemail.setEnabled(true);
                                editTextname.setEnabled(true);
                                buttonLogin.setText(mContext.getResources().getString(R.string.send_otp));
                                textInputLayout3.setVisibility(View.VISIBLE);
                                textInputLayout4.setVisibility(View.VISIBLE);
                                editTextname.setVisibility(View.VISIBLE);
//                                sendotp.setVisibility(View.VISIBLE);
                                buttonLogin.setVisibility(View.VISIBLE);

                                textInputLayout2.setVisibility(View.GONE);
                            }
                        }
                    } catch (Exception e) {

                        e.printStackTrace();
                    }
                }
            }
        });
    }

    private void login() {
        if (ifValid()) {
            if (logincode.equals("c")) {
                PinModel pinModel = GramSwarajAbhiyan.getPreferenceManager().getPIN();
                if (pinModel != null && TextUtils.equals(pinModel.getEmail(), email)) {
                    GramSwarajAbhiyan.getPreferenceManager().setMode(logincode);
//                            GramSwarajAbhiyan.getPreferenceManager().setAccessToken(accessToken);
                    GramSwarajAbhiyan.getPreferenceManager().setUsername(userName);
                    GramSwarajAbhiyan.getPreferenceManager().setEmail(email);
                    GramSwarajAbhiyan.getPreferenceManager().setName(name);

                    hideKeyboard(LoginActivity.this);
                    Intent intent = new Intent(LoginActivity.this, CheckPinActivity.class);
                    startActivity(intent);
                    finish();

                } else {
                    sendOTP();
                }
            } else {
                officerslogin();
            }

        }
    }

    private boolean ifValid() {
        userName = editTextMobile.getText().toString().toUpperCase();
        password = editTextPassword.getText().toString().toUpperCase();
        name = editTextname.getText().toString().toUpperCase();
        email = editTextemail.getText().toString().toUpperCase().trim();


        if (TextUtils.isEmpty(logincode)) {
            LoginSpinner.requestFocus();
            LoginSpinner.setError(mContext.getResources().getString(R.string.select_login_type));
            return false;
        }
        if (TextUtils.equals(logincode, "c")) {
            if (TextUtils.isEmpty(userName)) {
                buttonLogin.setClickable(true);
                editTextMobile.requestFocus();
                editTextMobile.setError(mContext.getResources().getString(R.string.number_validation));

                return false;

            } else if (editTextMobile.length() != 10) {
                buttonLogin.setClickable(true);
                editTextMobile.requestFocus();
                editTextMobile.setError(mContext.getResources().getString(R.string.number_validation));
                return false;
            } else {
                editTextMobile.setError(null);
                editTextemail.setEnabled(true);

            }
            if (TextUtils.isEmpty(email)) {
                buttonLogin.setClickable(true);
                editTextemail.requestFocus();
                editTextemail.setError(mContext.getResources().getString(R.string.enter_email));
                return false;

            } else if (!CommonMethods.isValidMail(email)) {

                buttonLogin.setClickable(true);
                editTextemail.requestFocus();
                editTextemail.setError(mContext.getResources().getString(R.string.invalid_email));
                return false;
            }
            if (TextUtils.isEmpty(name)) {
                buttonLogin.setClickable(true);
                editTextname.requestFocus();
                editTextname.setError(mContext.getResources().getString(R.string.name));

                return false;
            } else {
                editTextname.setError(null);
            }
            return true;
        } else if (logincode.equals("o")) {
            if (TextUtils.isEmpty(userName)) {
                buttonLogin.setClickable(true);
                editTextMobile.requestFocus();
                editTextMobile.setError(mContext.getResources().getString(R.string.number_validation));

                return false;

            } else if (editTextMobile.length() != 10) {
                buttonLogin.setClickable(true);
                editTextMobile.requestFocus();
                editTextMobile.setError(mContext.getResources().getString(R.string.number_validation));
                return false;
//            if (userName.equals("")) {
//                buttonLogin.setClickable(true);
//                editTextMobile.requestFocus();
//                editTextMobile.setError(mContext.getResources().getString(R.string.number_validation));
//                return false;
            } else if (password.equals("")) {
                buttonLogin.setClickable(true);
                editTextPassword.requestFocus();
                editTextPassword.setError(mContext.getResources().getString(R.string.enter_password));
                return false;
            }
            return true;
        }
        return true;
    }

    private void officerslogin() {

        userName = editTextMobile.getText().toString();
        password = editTextPassword.getText().toString();
        name = editTextname.getText().toString();
        email = editTextemail.getText().toString();
        kProgressHUD = KProgressHUD.create(LoginActivity.this);
        kProgressHUD.setStyle(KProgressHUD.Style.SPIN_INDETERMINATE)
                .setDetailsLabel(mContext.getResources().getString(R.string.loading_data))
                .setCancellable(false)
                .setAnimationSpeed(2)
                .setDimAmount(0.5f)
                .show();

        JSONObject jsonObject = null;
        jsonObject = new JSONObject();

        if (CommonMethods.isNetworkAvailable(getApplicationContext())) {
            String random = CommonMethods.random();
            String ipaddress = CommonMethods.getdeviceIpAddress(ip);
            String SHAPassword = CommonMethods.getEncryptedPassword(password);
            try {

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
                if (imei != null && !imei.isEmpty() && !imei.equals("null")) {

                } else {
//                    imei = GramSwarajAbhiyan.getPreferenceManager().
                }


                jsonObject.put("mobile", userName);
                jsonObject.put("pass", password);
                jsonObject.put("random", random);
                jsonObject.put("imei", imei);
                jsonObject.put("ipaddress", ipaddress);

            } catch (Exception e) {
                e.printStackTrace();
            }
            WebServiceCall.getWebServiceCallInstance(APP_URL + INSPECTOR_LOGIN_URL).post(jsonObject, getApplicationContext()).executeAsync(new WebServiceCall.WebServiceCallBackHandler() {
                @Override
                public void onServiceCallSucceed(String serviceName, String response) {
                    buttonLogin.setClickable(true);
                    kProgressHUD.dismiss();
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        String accessToken = jsonObject.getString("accessToken");
                        String status = jsonObject.getString("status");
                        String message = jsonObject.getString("message");


                        jsonObject = new JSONObject(jsonObject.getJSONObject("result").toString());
                        JSONArray jsonArray = jsonObject.getJSONArray("UserDetails");

                        for (int i = 0; i < jsonArray.length(); i++) {
                            JSONObject jsonInner = jsonArray.getJSONObject(i);
                            UserLevel = jsonInner.getString("UserLevel");
                            userMobile = jsonInner.getString("username");
                            LGD_State_Code = jsonInner.getString("LGD_State_Code");
                            StateName = jsonInner.getString("StateName");
                            LGD_District_Code = jsonInner.getString("LGD_District_Code");
                            DistrictName = jsonInner.getString("DistrictName");
                            LGD_Block_Code = jsonInner.getString("LGD_Block_Code");
                            BlockName = jsonInner.getString("BlockName");
                            LGD_Panchayat_Code = jsonInner.getString("LGD_Panchayat_Code");
                            PanchayatName = jsonInner.getString("PanchayatName");
                             NME= jsonInner.getString("Name");
                            if (LGD_State_Code.equals("null")||LGD_District_Code.equals("null")||LGD_Block_Code.equals("null")){
                                LGD_State_Code="";
                                LGD_District_Code="";
                                LGD_Block_Code="";
                            }
                        }
                        if (status.equals("true")) {
                            Intent intent = new Intent(getApplicationContext(), CitizenUploadActivity.class);
                                GramSwarajAbhiyan.getPreferenceManager().setMode(logincode);
                                GramSwarajAbhiyan.getPreferenceManager().setAccessToken(accessToken);
                                GramSwarajAbhiyan.getPreferenceManager().setUsername(userName);
                                GramSwarajAbhiyan.getPreferenceManager().setName(NME);
                                GramSwarajAbhiyan.getPreferenceManager().setUSERLEVEL(UserLevel);
                                GramSwarajAbhiyan.getPreferenceManager().setLGDSTATECODE(LGD_State_Code);
                                GramSwarajAbhiyan.getPreferenceManager().setSTATENAME(StateName);
                                GramSwarajAbhiyan.getPreferenceManager().setLGDDISTRICTCODE(LGD_District_Code);
                                GramSwarajAbhiyan.getPreferenceManager().setDISTRICTNAME(DistrictName);
                                GramSwarajAbhiyan.getPreferenceManager().setLGDBLOCKCODE(LGD_Block_Code);
                                GramSwarajAbhiyan.getPreferenceManager().setBLOCKNAME(BlockName);
                                GramSwarajAbhiyan.getPreferenceManager().setLGDPANCHYATCODE(LGD_Panchayat_Code);
                                GramSwarajAbhiyan.getPreferenceManager().setPANCHYATNAME(PanchayatName);
                                 startActivity(intent);
                            finish();
                        } else {

                        }

                    } catch (Exception e) {
                        e.printStackTrace();
                    }

                }

                @Override
                public void onServiceStatusFailed(String serviceName, String response) {
                    buttonLogin.setClickable(true);
                    kProgressHUD.dismiss();
                    String message = "";
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        message = jsonObject.getString("message");
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    new SweetAlertDialog(LoginActivity.this, SweetAlertDialog.WARNING_TYPE)
                            .setTitleText(mContext.getResources().getString(R.string.error))
//                    .setContentText(getString(R.string.logout) + "\n" +getString(R.string.syn_data_erased))
                            .setContentText(message)

                            .setConfirmText(mContext.getResources().getString(R.string.ok))
                            .setConfirmClickListener(new SweetAlertDialog.OnSweetClickListener() {
                                @Override
                                public void onClick(SweetAlertDialog sDialog) {
//                                    GramSwarajAbhiyan.getPreferenceManager().setUSERLEVEL("");
//                                    GramSwarajAbhiyan.getPreferenceManager().setLGDSTATECODE("");
//                                    GramSwarajAbhiyan.getPreferenceManager().setSTATENAME("");
//                                    GramSwarajAbhiyan.getPreferenceManager().setLGDDISTRICTCODE("");
//                                    GramSwarajAbhiyan.getPreferenceManager().setDISTRICTNAME("");
//                                    GramSwarajAbhiyan.getPreferenceManager().setLGDBLOCKCODE("");
//                                    GramSwarajAbhiyan.getPreferenceManager().setBLOCKNAME("");
//                                    GramSwarajAbhiyan.getPreferenceManager().setLGDPANCHYATCODE("");
//                                    GramSwarajAbhiyan.getPreferenceManager().setPANCHYATNAME("");
//                                    GramSwarajAbhiyan.getPreferenceManager().setMode("");
//                                    GramSwarajAbhiyan.getPreferenceManager().setAccessToken("");
//                                    GramSwarajAbhiyan.getPreferenceManager().setUsername("");
                                    sDialog.dismissWithAnimation();
//                            finish();
                                }
                            })
                            .show();


                }

                @Override
                public void onServiceCallFailed(String serviceName, Exception e) {
                    kProgressHUD.dismiss();
                    buttonLogin.setClickable(true);
                    new SweetAlertDialog(LoginActivity.this, SweetAlertDialog.WARNING_TYPE)
                            .setTitleText(mContext.getResources().getString(R.string.error))
//                    .setContentText(getString(R.string.logout) + "\n" +getString(R.string.syn_data_erased))
                            .setContentText(mContext.getResources().getString(R.string.unable_process))
                            .setConfirmText(mContext.getResources().getString(R.string.ok))
                            .setConfirmClickListener(new SweetAlertDialog.OnSweetClickListener() {
                                @Override
                                public void onClick(SweetAlertDialog sDialog) {
                                    sDialog.dismissWithAnimation();
//                            finish();
                                }
                            })
                            .show();


                }
            }, "Inspector Login");
        } else {
            kProgressHUD.dismiss();

        }
    }

    private void sendOTP() {


        kProgressHUD = KProgressHUD.create(LoginActivity.this);
        kProgressHUD.setStyle(KProgressHUD.Style.SPIN_INDETERMINATE)
                .setDetailsLabel(mContext.getResources().getString(R.string.loading_data))
                .setCancellable(false)
                .setAnimationSpeed(2)
                .setDimAmount(0.5f)
                .show();
        JSONObject jsonObject = new JSONObject();
        String ipaddress = CommonMethods.getdeviceIpAddress(ip);
        try {
            TelephonyManager tel = (TelephonyManager) getSystemService(Context.TELEPHONY_SERVICE);
            jsonObject.put("name", name);
            jsonObject.put("mobile", userName);
            jsonObject.put("email", email);
            jsonObject.put("ipaddress", ipaddress);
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
            if (imei != null && !imei.isEmpty() && !imei.equals("null")) {

            } else {
//                    imei = GramSwarajAbhiyan.getPreferenceManager().
            }


            jsonObject.put("imei", imei);


        } catch (Exception e) {
            e.printStackTrace();
        }

        WebServiceCall.getWebServiceCallInstance(APP_URL + SEND_OTP_URL).post(jsonObject, getApplicationContext()).executeAsync(new WebServiceCall.WebServiceCallBackHandler() {
            @Override
            public void onServiceCallSucceed(String serviceName, String response) {
                kProgressHUD.dismiss();
                try {
                    JSONObject jsonObject = new JSONObject(response);
                    String accessToken = jsonObject.getString("accessToken");
                    String status = jsonObject.getString("status");

//                    String OTP = jsonObject.getJSONArray("result").getJSONObject(0).getString("OTP");

                    JSONArray jsonArray = jsonObject.getJSONArray("result");
                    for (int i = 0; i < jsonArray.length(); i++) {
                        JSONObject jsonInner = jsonArray.getJSONObject(i);
                       String  SchemeCode=jsonInner.getString("SchemeCode");
                         DynamicName=jsonInner.getString("Name");
                        String  Mobile=jsonInner.getString("Mobile");
                        OTP=jsonInner.getString("OTP");
                        email=jsonInner.getString("Email");
                        LGD_State_Code=jsonInner.getString("LGD_State_Code");
                        LGD_District_Code=jsonInner.getString("LGD_District_Code");
                        LGD_Block_Code=jsonInner.getString("LGD_Block_Code");
                        LGD_Panchayat_Code=jsonInner.getString("LGD_Panchayat_Code");
                        StateName=jsonInner.getString("StateName");
                        DistrictName=jsonInner.getString("DistrictName");
                        BlockName=jsonInner.getString("BlockName");
                        PanchayatName=jsonInner.getString("PanchayatName");
                        if (LGD_State_Code.equals("null")||LGD_District_Code.equals("null")||LGD_Block_Code.equals("null")){
                            LGD_State_Code="";
                            LGD_District_Code="";
                            LGD_Block_Code="";
                        }




                    }




                    Log.e("OTP", OTP);
                    if (status.equals("true")) {

                        sendMobileOTP(userName, OTP);
                        kProgressHUD.dismiss();
                        GramSwarajAbhiyan.getPreferenceManager().setAccessToken(accessToken);
                        popup();

                    }

                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            @Override
            public void onServiceStatusFailed(String serviceName, String response) {
                kProgressHUD.dismiss();
                String message = "";
                try {
                    JSONObject jsonObject = new JSONObject(response);
                    message = jsonObject.getString("message");
                } catch (Exception e) {
                    e.printStackTrace();
                }
                new SweetAlertDialog(LoginActivity.this, SweetAlertDialog.WARNING_TYPE)
                        .setTitleText(mContext.getResources().getString(R.string.error))
//                    .setContentText(mContext.getResources().getString(R.string.logout) + "\n" +mContext.getResources().getString(R.string.syn_data_erased))
                        .setContentText(message)
                        .setConfirmText(mContext.getResources().getString(R.string.ok))
                        .setConfirmClickListener(new SweetAlertDialog.OnSweetClickListener() {
                            @Override
                            public void onClick(SweetAlertDialog sDialog) {
                                sDialog.dismissWithAnimation();
//                            finish();
                            }
                        })
                        .show();

            }

            @Override
            public void onServiceCallFailed(String serviceName, Exception e) {
                kProgressHUD.dismiss();

                new SweetAlertDialog(LoginActivity.this, SweetAlertDialog.WARNING_TYPE)
                        .setTitleText(mContext.getResources().getString(R.string.error))
//                    .setContentText(mContext.getResources().getString(R.string.logout) + "\n" +mContext.getResources().getString(R.string.syn_data_erased))
                        .setContentText(mContext.getResources().getString(R.string.unable_process))
                        .setConfirmText(mContext.getResources().getString(R.string.ok))
                        .setConfirmClickListener(new SweetAlertDialog.OnSweetClickListener() {
                            @Override
                            public void onClick(SweetAlertDialog sDialog) {
                                sDialog.dismissWithAnimation();
//                            finish();
                            }
                        })
                        .show();


            }
        }, "Inspector Login");
    }

    private void sendMobileOTP(String mobile, String otp) {

        JSONObject jsonObject = new JSONObject();

        try {
            jsonObject.put("mobileno", mobile);
            jsonObject.put("otp", otp);
        } catch (Exception e) {
            e.printStackTrace();
        }

        JsonObjectRequest request = new JsonObjectRequest(
                Request.Method.POST,
                // Using a variable for the domain is great for testing
                "https://nrlm.gov.in/nrlmwebservice/services/pmayg/sendsms",
                jsonObject,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        Log.e("MOBILE_OTP", response.toString());
                        // Handle the response

                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Log.e("MOBILE_OTP", error.toString());
                        // Handle the error

                    }
                });

        Volley.newRequestQueue(getApplicationContext()).
                add(request);
    }


    private void popup() {
        final Dialog dialog = new Dialog(LoginActivity.this);
        dialog.setCancelable(false);
        dialog.setCanceledOnTouchOutside(false);
        dialog.setContentView(R.layout.otp_dialog);
        final TextView textView = (TextView) dialog.findViewById(R.id.textView);
        pinview = dialog.findViewById(R.id.pinview);
        Button submitButton = (Button) dialog.findViewById(R.id.buttonSubmit);
        Button buttonCancel = (Button) dialog.findViewById(R.id.buttonCancel);
        final EditText et1 = (EditText) dialog.findViewById(R.id.et1);
        final TextView mobileTextView = (TextView) dialog.findViewById(R.id.textViewMobile);
        String smspermission = Manifest.permission.RECEIVE_SMS;
        int grant = ContextCompat.checkSelfPermission(this, smspermission);
        if (grant != PackageManager.PERMISSION_GRANTED) {
            String[] permission_list = new String[1];
            permission_list[0] = smspermission;
            ActivityCompat.requestPermissions(this, permission_list, 1);
        }

        buttonCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();
            }
        });


        submitButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                userName = editTextMobile.getText().toString();
                String otp = pinview.getValue().toString();

                if (otp.length() == 4) {

                    otpVeryfiy(otp, userName);
                    pinview.requestFocus();
                } else {


                    new SweetAlertDialog(LoginActivity.this, SweetAlertDialog.WARNING_TYPE)
                            .setTitleText(mContext.getResources().getString(R.string.error))
//                    .setContentText(mContext.getResources().getString(R.string.logout) + "\n" +mContext.getResources().getString(R.string.syn_data_erased))
                            .setContentText(mContext.getResources().getString(R.string.otp_validation))
                            .setConfirmText(mContext.getResources().getString(R.string.ok))
                            .setConfirmClickListener(new SweetAlertDialog.OnSweetClickListener() {
                                @Override
                                public void onClick(SweetAlertDialog sDialog) {
                                    sDialog.dismissWithAnimation();
//                            finish();
                                }
                            })

                            .show();
                }


            }
        });
        pinview.requestPinEntryFocus();
        dialog.show();
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (countDownTimer != null) countDownTimer.cancel();
    }

    private void otpVeryfiy(final String otp, final String mobile) {
        userName = editTextMobile.getText().toString();
        kProgressHUD = KProgressHUD.create(LoginActivity.this);
        kProgressHUD.setStyle(KProgressHUD.Style.SPIN_INDETERMINATE)
                .setDetailsLabel(mContext.getResources().getString(R.string.loading_data))
                .setCancellable(false)
                .setAnimationSpeed(2)
                .setDimAmount(0.5f)
                .show();
        JSONObject jsonObject = null;
        jsonObject = new JSONObject();
        String ipaddress = CommonMethods.getdeviceIpAddress(ip);

        if (CommonMethods.isNetworkAvailable(getApplicationContext())) {
            String random = CommonMethods.random();
            String SHAPassword = CommonMethods.getEncryptedPassword(password);
            try {
                TelephonyManager tel = (TelephonyManager) getSystemService(Context.TELEPHONY_SERVICE);
                jsonObject.put("ipaddress", ipaddress);
                jsonObject.put("mobile", userName);
                jsonObject.put("otp", otp);


            } catch (Exception e) {
                e.printStackTrace();
            }
            WebServiceCall.getWebServiceCallInstance(APP_URL + VERIFY_OTP).post(jsonObject, getApplicationContext()).executeAsync(new WebServiceCall.WebServiceCallBackHandler() {
                @Override
                public void onServiceCallSucceed(String serviceName, String response) {
                    buttonLogin.setClickable(true);
                    kProgressHUD.dismiss();
                    try {
                        JSONObject jsonObject = new JSONObject(response);
//                        String accessToken = jsonObject.mContext.getResources().getString("accessToken");
                        String status = jsonObject.getString("status");
                        String message = jsonObject.getString("message");

                        if (status.equals("true")) {
                            // Intent intent = new Intent(getApplicationContext(), CitizenUploadActivity.class);
                            Intent intent = new Intent(LoginActivity.this, CreatePinActivity.class);

                            GramSwarajAbhiyan.getPreferenceManager().setUSERLEVEL(UserLevel);
                            GramSwarajAbhiyan.getPreferenceManager().setLGDSTATECODE(LGD_State_Code);
                            GramSwarajAbhiyan.getPreferenceManager().setSTATENAME(StateName);
                            GramSwarajAbhiyan.getPreferenceManager().setLGDDISTRICTCODE(LGD_District_Code);
                            GramSwarajAbhiyan.getPreferenceManager().setDISTRICTNAME(DistrictName);
                            GramSwarajAbhiyan.getPreferenceManager().setLGDBLOCKCODE(LGD_Block_Code);
                            GramSwarajAbhiyan.getPreferenceManager().setBLOCKNAME(BlockName);
                            GramSwarajAbhiyan.getPreferenceManager().setLGDPANCHYATCODE(LGD_Panchayat_Code);
                            GramSwarajAbhiyan.getPreferenceManager().setPANCHYATNAME(PanchayatName);
                            GramSwarajAbhiyan.getPreferenceManager().setUsername(userName);
                            GramSwarajAbhiyan.getPreferenceManager().setMode(logincode);
                            GramSwarajAbhiyan.getPreferenceManager().setEmail(email);
                            GramSwarajAbhiyan.getPreferenceManager().setName(DynamicName);

                            startActivity(intent);
                            finish();
                        } else {

                        }

                    } catch (Exception e) {
                        e.printStackTrace();
                    }

                }

                @Override
                public void onServiceStatusFailed(String serviceName, String response) {
                    buttonLogin.setClickable(true);
                    kProgressHUD.dismiss();
                    String message = "";
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        message = jsonObject.getString("message");
                    } catch (Exception e) {
                        e.printStackTrace();
                    }

                    new SweetAlertDialog(LoginActivity.this, SweetAlertDialog.WARNING_TYPE)
                            .setTitleText(mContext.getResources().getString(R.string.error))
//                    .setContentText(getString(R.string.logout) + "\n" +getString(R.string.syn_data_erased))
                            .setContentText(mContext.getResources().getString(R.string.wrong_otp))
                            .setConfirmText(mContext.getResources().getString(R.string.ok))
                            .setConfirmClickListener(new SweetAlertDialog.OnSweetClickListener() {
                                @Override
                                public void onClick(SweetAlertDialog sDialog) {
                                    pinview.setValue("");
                                    sDialog.dismissWithAnimation();
//                            finish();
                                }
                            })
                            .show();

                }

                @Override
                public void onServiceCallFailed(String serviceName, Exception e) {
                    kProgressHUD.dismiss();
                    buttonLogin.setClickable(true);


                    new SweetAlertDialog(LoginActivity.this, SweetAlertDialog.WARNING_TYPE)
                            .setTitleText(mContext.getResources().getString(R.string.error))
//                    .setContentText(getString(R.string.logout) + "\n" +getString(R.string.syn_data_erased))
                            .setContentText(mContext.getResources().getString(R.string.unable_process))
                            .setConfirmText(mContext.getResources().getString(R.string.ok))
                            .setConfirmClickListener(new SweetAlertDialog.OnSweetClickListener() {
                                @Override
                                public void onClick(SweetAlertDialog sDialog) {
                                    sDialog.dismissWithAnimation();
//                            finish();
                                }
                            })
                            .show();

                }
            }, "Inspector Login");
        } else {
            kProgressHUD.dismiss();

        }


    }
    @Override
    public void onBackPressed() {
        new SweetAlertDialog(LoginActivity.this, SweetAlertDialog.WARNING_TYPE)
                .setTitleText(mContext.getResources().getString(R.string.exit))
//                    .setContentText(mContext.getResources().getString(R.string.logout) + "\n" +mContext.getResources().getString(R.string.syn_data_erased))
                .setContentText(mContext.getResources().getString(R.string.exit_message))
                .setConfirmText(mContext.getResources().getString(R.string.ok))
                .setCancelText(mContext.getResources().getString(R.string.cancel))
                .setCancelClickListener(new SweetAlertDialog.OnSweetClickListener() {
                    @Override
                    public void onClick(SweetAlertDialog sDialog) {
                        sDialog.dismissWithAnimation();
                    }
                })
                .setConfirmClickListener(new SweetAlertDialog.OnSweetClickListener() {
                    @Override
                    public void onClick(SweetAlertDialog sDialog) {
                        sDialog.dismissWithAnimation();
//                        System.exit(0);
                        finish();

//                            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);


                    }
                })
                .show();

    }
    private boolean checkPermission() {
        int result = ContextCompat.checkSelfPermission(getApplicationContext(), ACCESS_FINE_LOCATION);
        int result1 = ContextCompat.checkSelfPermission(getApplicationContext(), ACCESS_COARSE_LOCATION);
        int result2 = ContextCompat.checkSelfPermission(getApplicationContext(), READ_SMS);
        int result3 = ContextCompat.checkSelfPermission(getApplicationContext(), GET_ACCOUNTS);
        int result4 = ContextCompat.checkSelfPermission(getApplicationContext(), WRITE_EXTERNAL_STORAGE);
        int result5 = ContextCompat.checkSelfPermission(getApplicationContext(), READ_PHONE_STATE);
        int result6 = ContextCompat.checkSelfPermission(getApplicationContext(), READ_EXTERNAL_STORAGE);

        return result == PackageManager.PERMISSION_GRANTED
                && result1 == PackageManager.PERMISSION_GRANTED
                && result2 == PackageManager.PERMISSION_GRANTED
                && result3 == PackageManager.PERMISSION_GRANTED
                && result4 == PackageManager.PERMISSION_GRANTED
                && result6 == PackageManager.PERMISSION_GRANTED
                && result5 == PackageManager.PERMISSION_GRANTED;

    }
    private void requestPermission() {
        ActivityCompat.requestPermissions(this, new String[]{ACCESS_FINE_LOCATION,
                        ACCESS_COARSE_LOCATION, READ_SMS, Manifest.permission.CAMERA,
                        GET_ACCOUNTS, READ_EXTERNAL_STORAGE, WRITE_EXTERNAL_STORAGE, READ_PHONE_STATE},
                PERMISSION_REQUEST_CODE);
    }
    @Override
    public void onRequestPermissionsResult(int requestCode, String permissions[], int[] grantResults) {
        switch (requestCode) {
            case PERMISSION_REQUEST_CODE:
                boolean locationAccepted = grantResults[0] == PackageManager.PERMISSION_GRANTED;
                boolean cameraAccepted = grantResults[3] == PackageManager.PERMISSION_GRANTED;
                boolean readSMS = grantResults[2] == PackageManager.PERMISSION_GRANTED;
                boolean getAccounts = grantResults[4] == PackageManager.PERMISSION_GRANTED;
                boolean externalStorage = grantResults[5] == PackageManager.PERMISSION_GRANTED;
                boolean phoneState = grantResults[6] == PackageManager.PERMISSION_GRANTED;

                if (locationAccepted && cameraAccepted && readSMS && getAccounts
                        && externalStorage && phoneState) {

                } else {
                    if (ActivityCompat.shouldShowRequestPermissionRationale(LoginActivity.this, Manifest.permission.ACCESS_FINE_LOCATION)) {
                        AlertDialog.Builder builder = new AlertDialog.Builder(this);
                        builder.setMessage("This permission is important for application.")
                                .setTitle("Important permission required");
                        builder.setPositiveButton(mContext.getResources().getString(R.string.ok), new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int id) {
                                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                                    requestPermissions(new String[]{ACCESS_FINE_LOCATION, ACCESS_COARSE_LOCATION, READ_SMS, Manifest.permission.CAMERA, GET_ACCOUNTS, READ_PHONE_STATE},
                                            PERMISSION_REQUEST_CODE);
                                }
                            }
                        });
                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                            requestPermissions(new String[]{ACCESS_FINE_LOCATION, ACCESS_COARSE_LOCATION, READ_SMS, Manifest.permission.CAMERA, GET_ACCOUNTS, READ_PHONE_STATE},
                                    PERMISSION_REQUEST_CODE);
                        }
                    } else {
                    }
                }
                break;
        }
    }



}

