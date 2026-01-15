package rural.samaveshi_vikaas;

import static android.Manifest.permission.ACCESS_COARSE_LOCATION;
import static android.Manifest.permission.ACCESS_FINE_LOCATION;
import static android.Manifest.permission.GET_ACCOUNTS;
import static android.Manifest.permission.READ_EXTERNAL_STORAGE;
import static android.Manifest.permission.READ_PHONE_STATE;
import static android.Manifest.permission.READ_SMS;
import static android.content.Intent.FLAG_ACTIVITY_NEW_TASK;

import android.Manifest;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.Toast;

import com.google.android.material.snackbar.Snackbar;
import com.google.android.play.core.appupdate.AppUpdateInfo;
import com.google.android.play.core.appupdate.AppUpdateManager;
import com.google.android.play.core.appupdate.AppUpdateManagerFactory;
import com.google.android.play.core.install.InstallStateUpdatedListener;
import com.google.android.play.core.install.model.AppUpdateType;
import com.google.android.play.core.install.model.InstallStatus;
import com.google.android.play.core.install.model.UpdateAvailability;
import com.google.android.play.core.tasks.Task;
import com.scottyab.rootbeer.RootBeer;

import net.sqlcipher.database.SQLiteDatabase;

import java.io.IOException;
import java.util.Timer;
import java.util.TimerTask;

import rural.samaveshi_vikaas.Database.Encryption;
import rural.samaveshi_vikaas.Database.SqlLiteDbHelper;
import rural.samaveshi_vikaas.Login.CitizenUploadActivity;
import rural.samaveshi_vikaas.Login.LoginActivity;
import rural.samaveshi_vikaas.Util.CommonMethods;
import rural.samaveshi_vikaas.Util.GlobalLocationService;
//Created by Ajit Ranjan on    16/05/2023_time 04:23P
public class SplashActivity extends AppCompatActivity {
    public static int oldLanguage = 1;
    LinearLayout citizenLinear, dataEntryLinear, languageLinear;
    private static final int PERMISSION_REQUEST_CODE = 200;
    SqlLiteDbHelper dbHelper = new SqlLiteDbHelper(this);
    Encryption encryption;

//    private AppUpdateManager appUpdateManager;
//    private static final int IMMEDIATE_APP_UPDATE_REQ_CODE = 124;
    private AppUpdateManager appUpdateManager;
    private InstallStateUpdatedListener installStateUpdatedListener;
    private static final int FLEXIBLE_APP_UPDATE_REQ_CODE = 123;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        String locale = GramSwarajAbhiyan.getPreferenceManager().getLocale();
        if (TextUtils.equals(locale, "en")) {
            CommonMethods.setLocale("en", getResources());
        } else {
            CommonMethods.setLocale("hi", getResources());
        }
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);
        setContentView(R.layout.activity_splash);

        RootBeer rootBeer = new RootBeer(SplashActivity.this);
        if (rootBeer.isRooted()) {
            finish();
            //we found indication of root
        } else {
            //we didn't find indication of root
        }


        TimerTask task = new TimerTask() {
            @Override
            public void run() {
                String userName = GramSwarajAbhiyan.getPreferenceManager().getUsername();
                if (userName != null && !userName.isEmpty() && !userName.equals("null")) {
                    Intent intent;

                    if (!TextUtils.isEmpty(GramSwarajAbhiyan.getPreferenceManager().getMode())
                            && TextUtils.equals(GramSwarajAbhiyan.getPreferenceManager().getMode(), "c")
                            && GramSwarajAbhiyan.getPreferenceManager().getPIN() == null
                    ) {//if PIN not set
                        intent = new Intent(getApplicationContext(), LoginActivity.class);
                    } else {

//                        GramSwarajAbhiyan.getPreferenceManager().setUSERLEVEL(UserLevel);
//                        GramSwarajAbhiyan.getPreferenceManager().setLGDSTATECODE(LGD_State_Code);
//                        GramSwarajAbhiyan.getPreferenceManager().setSTATENAME(StateName);
//                        GramSwarajAbhiyan.getPreferenceManager().setLGDDISTRICTCODE(LGD_District_Code);
//                        GramSwarajAbhiyan.getPreferenceManager().setDISTRICTNAME(DistrictName);
//                        GramSwarajAbhiyan.getPreferenceManager().setLGDBLOCKCODE(LGD_Block_Code);
//                        GramSwarajAbhiyan.getPreferenceManager().setBLOCKNAME(BlockName);
//                        GramSwarajAbhiyan.getPreferenceManager().setLGDPANCHYATCODE(LGD_Panchayat_Code);
//                        GramSwarajAbhiyan.getPreferenceManager().setPANCHYATNAME(PanchayatName);
//                        GramSwarajAbhiyan.getPreferenceManager().setMode(logincode);
//                        GramSwarajAbhiyan.getPreferenceManager().setAccessToken(accessToken);
//                        GramSwarajAbhiyan.getPreferenceManager().setUsername(userMobile);


//                        GramSwarajAbhiyan.getPreferenceManager().setUSERLEVEL("");
//                        GramSwarajAbhiyan.getPreferenceManager().setLGDSTATECODE("");
//                        GramSwarajAbhiyan.getPreferenceManager().setLGDSTATECODE("9");
//                        GramSwarajAbhiyan.getPreferenceManager().setSTATENAME("");
//                        GramSwarajAbhiyan.getPreferenceManager().setLGDDISTRICTCODE("120");
//                        GramSwarajAbhiyan.getPreferenceManager().setLGDDISTRICTCODE("");
//                        GramSwarajAbhiyan.getPreferenceManager().setDISTRICTNAME("");
//                        GramSwarajAbhiyan.getPreferenceManager().setLGDBLOCKCODE("");
//                        GramSwarajAbhiyan.getPreferenceManager().setLGDBLOCKCODE("831");
//                        GramSwarajAbhiyan.getPreferenceManager().setBLOCKNAME("");
//                        GramSwarajAbhiyan.getPreferenceManager().setLGDPANCHYATCODE("");
//                        GramSwarajAbhiyan.getPreferenceManager().setPANCHYATNAME("");
//                        GramSwarajAbhiyan.getPreferenceManager().setMode("c");
//                        GramSwarajAbhiyan.getPreferenceManager().setAccessToken("");
//                        GramSwarajAbhiyan.getPreferenceManager().setUsername("7007721075");

                        intent = new Intent(getApplicationContext(), CitizenUploadActivity.class);
                    }
                    startActivity(intent);
                    finish();
                } else {
//                    GramSwarajAbhiyan.getPreferenceManager().setUSERLEVEL("");
//                    GramSwarajAbhiyan.getPreferenceManager().setLGDSTATECODE("9");
//                    GramSwarajAbhiyan.getPreferenceManager().setSTATENAME("");
//                    GramSwarajAbhiyan.getPreferenceManager().setLGDDISTRICTCODE("120");
//                    GramSwarajAbhiyan.getPreferenceManager().setDISTRICTNAME("");
//                    GramSwarajAbhiyan.getPreferenceManager().setLGDBLOCKCODE("831");
//                    GramSwarajAbhiyan.getPreferenceManager().setBLOCKNAME("");
//                    GramSwarajAbhiyan.getPreferenceManager().setLGDPANCHYATCODE("");
//                    GramSwarajAbhiyan.getPreferenceManager().setPANCHYATNAME("");
//                    GramSwarajAbhiyan.getPreferenceManager().setMode("c");
//                    GramSwarajAbhiyan.getPreferenceManager().setAccessToken("");
//                    GramSwarajAbhiyan.getPreferenceManager().setUsername("7007721075");


                    Intent intent = new Intent(getApplicationContext(), LoginActivity.class);
                    startActivity(intent);
                    finish();
                }
            }
        };
        Timer timer = new Timer();
        timer.schedule(task, 3000);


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
                if (!CommonMethods.isGPSEnabled(SplashActivity.this)) {
                    CommonMethods.OnGPS(SplashActivity.this);
                } else {
                    Intent intent = new Intent(getApplicationContext(), CitizenUploadActivity.class);
                    GramSwarajAbhiyan.getPreferenceManager().setMode("citizen");
                    startActivity(intent);
                }
            }
        });
        dataEntryLinear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (!CommonMethods.isGPSEnabled(SplashActivity.this)) {
                    CommonMethods.OnGPS(SplashActivity.this);
                } else {
                    Intent intent = new Intent(getApplicationContext(), LoginActivity.class);
                    GramSwarajAbhiyan.getPreferenceManager().setMode("officer");
                    startActivity(intent);
                }
            }
        });
//        languageLinear.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                chooseLanguage();
//            }
//        });
        if (!checkPermission()) {
//            requestPermission();
        }
        startService(new Intent(SplashActivity.this, GlobalLocationService.class));
    }

    private boolean checkPermission() {
        int result = ContextCompat.checkSelfPermission(getApplicationContext(), ACCESS_FINE_LOCATION);
        int result1 = ContextCompat.checkSelfPermission(getApplicationContext(), ACCESS_COARSE_LOCATION);
        int result2 = ContextCompat.checkSelfPermission(getApplicationContext(), READ_SMS);
        int result3 = ContextCompat.checkSelfPermission(getApplicationContext(), GET_ACCOUNTS);
        //int result4 = ContextCompat.checkSelfPermission(getApplicationContext(), READ_EXTERNAL_STORAGE);
        int result5 = ContextCompat.checkSelfPermission(getApplicationContext(), READ_PHONE_STATE);

        return result == PackageManager.PERMISSION_GRANTED && result1 == PackageManager.PERMISSION_GRANTED && result2 == PackageManager.PERMISSION_GRANTED && result3 == PackageManager.PERMISSION_GRANTED && result5 == PackageManager.PERMISSION_GRANTED;
    }

    private void requestPermission() {
        ActivityCompat.requestPermissions(this, new String[]{ACCESS_FINE_LOCATION, ACCESS_COARSE_LOCATION, READ_SMS, Manifest.permission.CAMERA, GET_ACCOUNTS, READ_EXTERNAL_STORAGE, READ_PHONE_STATE}, PERMISSION_REQUEST_CODE);
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String permissions[], int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        switch (requestCode) {
            case PERMISSION_REQUEST_CODE:
                boolean locationAccepted = grantResults[0] == PackageManager.PERMISSION_GRANTED;
                boolean cameraAccepted = grantResults[3] == PackageManager.PERMISSION_GRANTED;
                boolean readSMS = grantResults[2] == PackageManager.PERMISSION_GRANTED;
                boolean getAccounts = grantResults[4] == PackageManager.PERMISSION_GRANTED;
                boolean externalStorage = grantResults[5] == PackageManager.PERMISSION_GRANTED;
                boolean phoneState = grantResults[6] == PackageManager.PERMISSION_GRANTED;
                if (locationAccepted && cameraAccepted && readSMS && getAccounts && externalStorage && phoneState) {

                } else {
                    if (ActivityCompat.shouldShowRequestPermissionRationale(SplashActivity.this, ACCESS_FINE_LOCATION)) {
                        AlertDialog.Builder builder = new AlertDialog.Builder(this);
                        builder.setMessage("This permission is important for application.")
                                .setTitle("Important permission required");
                        builder.setPositiveButton(getString(R.string.ok), new DialogInterface.OnClickListener() {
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

        appUpdateManager = AppUpdateManagerFactory.create(getApplicationContext());
        installStateUpdatedListener = state -> {
            if (state.installStatus() == InstallStatus.DOWNLOADED) {
                popupSnackBarForCompleteUpdate();
            } else if (state.installStatus() == InstallStatus.INSTALLED) {
                removeInstallStateUpdateListener();
            } else {
                Toast.makeText(getApplicationContext(), "InstallStateUpdatedListener: state: " + state.installStatus(), Toast.LENGTH_LONG).show();
            }
        };
        appUpdateManager.registerListener(installStateUpdatedListener);
        checkUpdate();
    }

    private void checkUpdate() {

        Task<AppUpdateInfo> appUpdateInfoTask = appUpdateManager.getAppUpdateInfo();

        appUpdateInfoTask.addOnSuccessListener(appUpdateInfo -> {
            if (appUpdateInfo.updateAvailability() == UpdateAvailability.UPDATE_AVAILABLE
                    && appUpdateInfo.isUpdateTypeAllowed(AppUpdateType.FLEXIBLE)) {
                startUpdateFlow(appUpdateInfo);
            } else if (appUpdateInfo.installStatus() == InstallStatus.DOWNLOADED) {
                popupSnackBarForCompleteUpdate();
            }
        });
    }

    private void startUpdateFlow(AppUpdateInfo appUpdateInfo) {
        try {
            appUpdateManager.startUpdateFlowForResult(appUpdateInfo, AppUpdateType.FLEXIBLE, this, SplashActivity.FLEXIBLE_APP_UPDATE_REQ_CODE);
        } catch (IntentSender.SendIntentException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == FLEXIBLE_APP_UPDATE_REQ_CODE) {
            if (resultCode == RESULT_CANCELED) {
                Toast.makeText(getApplicationContext(), "Update canceled by user! Result Code: " + resultCode, Toast.LENGTH_LONG).show();
            } else if (resultCode == RESULT_OK) {
                Toast.makeText(getApplicationContext(),"Update success! Result Code: " + resultCode, Toast.LENGTH_LONG).show();
            } else {
                Toast.makeText(getApplicationContext(), "Update Failed! Result Code: " + resultCode, Toast.LENGTH_LONG).show();
                checkUpdate();
            }
        }
    }

    private void popupSnackBarForCompleteUpdate() {
        Snackbar.make(findViewById(android.R.id.content).getRootView(), "New app is ready!", Snackbar.LENGTH_INDEFINITE)

                .setAction("Install", view -> {
                    if (appUpdateManager != null) {
                        appUpdateManager.completeUpdate();
                    }
                })
                .setActionTextColor(getResources().getColor(R.color.purple_500))
                .show();
    }

    private void removeInstallStateUpdateListener() {
        if (appUpdateManager != null) {
            appUpdateManager.unregisterListener(installStateUpdatedListener);
        }
    }

    @Override
    protected void onStop() {
        super.onStop();
        removeInstallStateUpdateListener();
    }




    @Override
    protected void onResume() {
        super.onResume();
//        if (CommonMethods.selectedLaguageRadioIndex == oldLanguage) {
//        } else {
//            oldLanguage = CommonMethods.selectedLaguageRadioIndex;
//            if (CommonMethods.selectedLaguageRadioIndex == 1) {
//                CommonMethods.setLocale("en", getResources());
//            } else {
//                CommonMethods.setLocale("hi", getResources());
//            }
//            Intent refresh1 = new Intent(getApplicationContext(), getClass());
//            refresh1.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
//            refresh1.setAction(Intent.ACTION_MAIN);
//            refresh1.addCategory(Intent.CATEGORY_LAUNCHER);
//            refresh1.addFlags(FLAG_ACTIVITY_NEW_TASK);
//            startActivity(refresh1);
//            finish();
//        }
        //   startService(new Intent(InspectorLogin.this, GlobalLocationService.class));
//        if (CommonMethods.selectedLaguageRadioIndex == oldLanguage) {
//        } else {
//            oldLanguage = CommonMethods.selectedLaguageRadioIndex;
//            if (CommonMethods.selectedLaguageRadioIndex == 1) {
//                CommonMethods.setLocale("en", getResources());
//            } else {
//                CommonMethods.setLocale("hi", getResources());
//            }
//            Intent refresh1 = new Intent(getApplicationContext(), getClass());
//            refresh1.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
//            refresh1.setAction(Intent.ACTION_MAIN);
//            refresh1.addCategory(Intent.CATEGORY_LAUNCHER);
//            refresh1.addFlags(FLAG_ACTIVITY_NEW_TASK);
//            startActivity(refresh1);
//
//
//
//
////            finish();
//        }
//        if (GramSwarajAbhiyan.getPreferenceManager().getLocale().equals("hi")) {
//            //LocaleHelper.setLocale(UploadActivity.this, "hi");
//            CommonMethods.setLocale("hi", getResources());
//        } else {
//            // LocaleHelper.setLocale(UploadActivity.this, "en");
//            CommonMethods.setLocale("en", getResources());
//        }
//        Intent refresh1 = new Intent(getApplicationContext(), getClass());
//        refresh1.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
//        refresh1.setAction(Intent.ACTION_MAIN);
//        refresh1.addCategory(Intent.CATEGORY_LAUNCHER);
//        refresh1.addFlags(FLAG_ACTIVITY_NEW_TASK);
//        startActivity(refresh1);
    }
}


//5.No change password module-
//
//        Username and password are generated by admin only, hence can not be created or changed from App by user.
//
//
//        6.No Forgot Password Page
//        Username and password are generated by admin only, hence can not be created or changed from App by user.












