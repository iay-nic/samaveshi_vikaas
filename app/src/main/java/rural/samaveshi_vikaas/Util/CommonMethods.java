package rural.samaveshi_vikaas.Util;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.AssetFileDescriptor;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.location.LocationManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.RadioButton;
import android.widget.RadioGroup;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Enumeration;
import java.util.List;
import java.util.Locale;
import java.util.Random;

import cn.pedant.SweetAlert.SweetAlertDialog;
import rural.samaveshi_vikaas.GramSwarajAbhiyan;
import rural.samaveshi_vikaas.Login.LoginActivity;
import rural.samaveshi_vikaas.R;
import rural.samaveshi_vikaas.Upload.Upload;
import rural.samaveshi_vikaas.WebViewActivity;

import static android.content.Context.LOCATION_SERVICE;
import static android.content.Intent.FLAG_ACTIVITY_NEW_TASK;

import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.drawerlayout.widget.DrawerLayout;
//Created by Ajit Ranjan on    16/05/2023_time 04:23P

public class CommonMethods {

    public static Double latitude = 0.0;
    public static Double longitude = 0.0;
    public static Double accuracy = 0.0;
    public static int selectedLanguageRadioIndex = 1;
    //
//    public static int selectedLaguageRadioIndex = 1;
    public static String language;
    static Locale myLocale;
    public static int selectedLaguageRadioIndex = 1;



//    public static String language;
//    public static int selectedLaguageRadioIndex = 1;
//    static Locale myLocale;




    public static String getStateCode(Context context, String userName) {
        String stateCode = "";
        try {
            JSONArray stateJsonArray = new JSONArray(CommonMethods.loadJSONFromAsset(context, "States.json"));
            for (int i = 0; i < stateJsonArray.length(); i++) {
                JSONObject jsonObject = stateJsonArray.getJSONObject(i);
                if (jsonObject.getString("abbreviation").equals(userName.substring(0, 2))) {
                    stateCode = jsonObject.getString("id");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return stateCode;
    }

    public static String loadJSONFromAsset(Context context, String fileName) {
        String json = null;
        try {
            InputStream is = context.getAssets().open(fileName);
            int size = is.available();
            byte[] buffer = new byte[size];
            is.read(buffer);
            is.close();
            json = new String(buffer, "UTF-8");
        } catch (IOException ex) {
            ex.printStackTrace();
            return null;
        }
        return json;
    }

    public static boolean isNetworkAvailable(Context context) {
        ConnectivityManager connectivityManager
                = (ConnectivityManager) context.getSystemService(Context.CONNECTIVITY_SERVICE);
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

//    public static String md5Conversion(String data) {
//
//        String md5String = null;
//        try {
//            MessageDigest md = MessageDigest.getInstance("MD5");
//            md.update(data.getBytes());
//            byte[] bytes = md.digest();
//            StringBuilder sb = new StringBuilder();
//            for (int i = 0; i < bytes.length; i++) {
//                sb.append(Integer.toString((bytes[i] & 0xff) + 0x100, 16).substring(1));
//            }
//            md5String = sb.toString();
//        } catch (NoSuchAlgorithmException e) {
//            e.printStackTrace();
//        }
//        return md5String;
//    }

    public static String getApplicationVersionName(Context context) {
        String versionNumber = "";

        if (versionNumber.length() == 0) {
            PackageManager packageManager = context.getPackageManager();
            PackageInfo packageInfo = null;
            try {
                packageInfo = packageManager.getPackageInfo(context.getPackageName(), 0);
                versionNumber = packageInfo.versionName;
            } catch (PackageManager.NameNotFoundException ex) {

            } catch (Exception e) {

            }
        }
        return versionNumber;
    }

    public static boolean isValidMobile(String phoneNo) {
        boolean flag = false;
        if (phoneNo.length() != 10) {
            flag = false;
        } else if (phoneNo.startsWith("00")) {
            flag = false;
        } else if (phoneNo.startsWith("9")) {
            flag = true;
        } else if (phoneNo.startsWith("8")) {
            flag = true;
        } else if (phoneNo.startsWith("7")) {
            flag = true;
        }
        return flag;
    }

    public static void populateNavigationDrawer(final Activity activity, final DrawerLayout mDrawerLayout, final ListView mDrawerList, ActionBarDrawerToggle mDrawerToggle, final Context context) {
        LayoutInflater inflater = activity.getLayoutInflater();
        View listHeaderView = inflater.inflate(R.layout.navigation_header, null, false);
        mDrawerList.addHeaderView(listHeaderView);
        String[] mDisplayTitles = CommonMethods.getNavigationDrawerItems(activity);
        mDrawerList.setAdapter(new NavigationAdapter(activity, mDisplayTitles));
        mDrawerToggle = new ActionBarDrawerToggle(activity, mDrawerLayout, R.string.drawer_open, R.string.drawer_close) {

            @Override
            public void onDrawerOpened(View drawerView) {
                super.onDrawerOpened(drawerView);
                mDrawerList.bringToFront();
                mDrawerLayout.requestLayout();
            }

            @Override
            public void onDrawerClosed(View drawerView) {
                super.onDrawerClosed(drawerView);
            }
        };
        mDrawerLayout.setDrawerListener(mDrawerToggle);
        mDrawerToggle.syncState();

        mDrawerList.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                mDrawerLayout.closeDrawer(mDrawerList);
                CommonMethods.getItemClickedActivity(position, context, activity, String.valueOf(parent.getItemAtPosition(position)));
            }
        });
    }

    public static void hideKeyboard(Activity activity) {
        InputMethodManager imm = (InputMethodManager) activity.getSystemService(Activity.INPUT_METHOD_SERVICE);
        //Find the currently focused view, so we can grab the correct window token from it.
        View view = activity.getCurrentFocus();
        //If no view currently has focus, create a new one, just so we can grab a window token from it
        if (view == null) {
            view = new View(activity);
        }
        imm.hideSoftInputFromWindow(view.getWindowToken(), 0);
    }

    public static boolean isValidMail(String email) {

        return !TextUtils.isEmpty(email) && android.util.Patterns.EMAIL_ADDRESS.matcher(email)
                .matches();
    }

    public static String[] getNavigationDrawerItems(Activity context) {
        context.getLocalClassName();
        String mDisplayTitles[] = new String[10];
        String userName = GramSwarajAbhiyan.getPreferenceManager().getMode();
//        if (userName.equals("")&&userName==null){
        if (TextUtils.isEmpty(userName)) {
            mDisplayTitles = new String[]{context.getString(R.string.contact_us), context.getString(R.string.web_portal), context.getString(R.string.guidelines), context.getString(R.string.choose_language)};
        } else {
            mDisplayTitles = new String[]{context.getString(R.string.contact_us), context.getString(R.string.web_portal), context.getString(R.string.guidelines), context.getString(R.string.logout), context.getString(R.string.choose_language)};
        }
        return mDisplayTitles;
    }

    public static void getItemClickedActivity(int position, final Context context, final Activity activity, String item) {
        switch (position) {
            case 1:
                Intent emailIntent = new Intent(Intent.ACTION_SEND);
//                emailIntent.putExtra(Intent.EXTRA_EMAIL, new String[]{"gkra-mord@gov.in"});
                emailIntent.putExtra(Intent.EXTRA_EMAIL, new String[]{"iay-nic@nic.in"});
                emailIntent.setType("text/plain");
                final PackageManager pm = activity.getPackageManager();
                final List<ResolveInfo> matches = pm.queryIntentActivities(emailIntent, 0);
                ResolveInfo best = null;
                for (final ResolveInfo info : matches)
                    if (info.activityInfo.packageName.endsWith(".gm") || info.activityInfo.name.toLowerCase().contains("gmail"))
                        best = info;
                if (best != null)
                    emailIntent.setClassName(best.activityInfo.packageName, best.activityInfo.name);
                activity.startActivity(emailIntent);
                break;
            case 2:
//                Uri uri = Uri.parse("http://gkra.nic.in/");
//                http://akam-saajhekadam.nic.in/akam2.0/AKAMHome.aspx
                Uri uri = Uri.parse("http://akam-samaveshivikaas.nic.in");
                Intent userManualIntent = new Intent(Intent.ACTION_VIEW, uri);
                userManualIntent.addFlags(FLAG_ACTIVITY_NEW_TASK);
                context.startActivity(userManualIntent);
                break;
            case 3:
                Intent intent = new Intent(context, WebViewActivity.class);
                intent.addFlags(FLAG_ACTIVITY_NEW_TASK);
                context.startActivity(intent);

                //  Toast.makeText(context, "Comming Soon", Toast.LENGTH_SHORT).show();
//                Uri uri1 = Uri.parse("https://pmayg.nic.in/netiay/document/v6_GKRA_Guidelines_v23062020.pdf");
//                Intent userManualIntent1 = new Intent(Intent.ACTION_VIEW, uri1);
//                userManualIntent1.addFlags(FLAG_ACTIVITY_NEW_TASK);
//                context.startActivity(userManualIntent1);
                break;

            case 4:
                String userName = GramSwarajAbhiyan.getPreferenceManager().getMode();
                if (TextUtils.isEmpty(userName)) {
                    Dialog dialog = new Dialog(activity);
                    dialog.setContentView(R.layout.language_layout);
                    RadioGroup radioGroup = dialog.findViewById(R.id.radio);
                    RadioButton hindiRadioButton = dialog.findViewById(R.id.radioButtonHindi);
                    RadioButton englishRadioButton = dialog.findViewById(R.id.radioButtonEnglish);
                    if (GramSwarajAbhiyan.getPreferenceManager().getLocale().equals("hi")) {
//                        if (GramSwarajAbhiyan.getPreferenceManager().getLocale().equals("hi")) {
                        hindiRadioButton.setChecked(true);
                        CommonMethods.setLocale("hi", activity.getResources());
                        GramSwarajAbhiyan.getPreferenceManager().setLocale("hi");
                    } else {
                        englishRadioButton.setChecked(true);
                        CommonMethods.setLocale("en", activity.getResources());
                        GramSwarajAbhiyan.getPreferenceManager().setLocale("en");
                    }
                    radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
                        @Override
                        public void onCheckedChanged(RadioGroup group, int checkedId) {
                            switch (checkedId) {
                                case R.id.radioButtonHindi:

                                    CommonMethods.setLocale("hi", activity.getResources());
                                    selectedLaguageRadioIndex = 0;
                                    GramSwarajAbhiyan.getPreferenceManager().setLocale("hi");
                                    Intent refresh = new Intent(activity, activity.getClass());
                                    refresh.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                                    refresh.setAction(Intent.ACTION_MAIN);
                                    refresh.addCategory(Intent.CATEGORY_LAUNCHER);
                                    refresh.addFlags(FLAG_ACTIVITY_NEW_TASK);
                                    activity.startActivity(refresh);
                                    ((Activity) activity).finish();

//                                    LocaleUtils.setSelectedLanguageId("hi");
//                                    Intent intent1 = activity.getPackageManager().getLaunchIntentForPackage(activity.getPackageName());
//                                    activity.startActivity(intent1);
                                    break;
                                case R.id.radioButtonEnglish:
//                                    LocaleUtils.setSelectedLanguageId("en");
//                                    Intent intent2 = activity.getPackageManager().getLaunchIntentForPackage(activity.getPackageName());
//                                    activity.startActivity(intent2);

                                    CommonMethods.language = "en";
                                    GramSwarajAbhiyan.getPreferenceManager().setLocale("en");
                                    CommonMethods.setLocale("en", activity.getResources());
                                    selectedLaguageRadioIndex = 1;
                                    Intent refresh2 = new Intent(activity, activity.getClass());
                                    refresh2.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                                    refresh2.setAction(Intent.ACTION_MAIN);
                                    refresh2.addCategory(Intent.CATEGORY_LAUNCHER);
                                    refresh2.addFlags(FLAG_ACTIVITY_NEW_TASK);
                                    activity.startActivity(refresh2);
                                    ((Activity) activity).finish();
                            break;
                            }
                        }
                    });
                    dialog.show();
                } else {
                    String locale = GramSwarajAbhiyan.getPreferenceManager().getLocale();
                    String logout = TextUtils.equals(locale, "en") ? "Logout" : "लॉग आउट",
                            logout_txt = TextUtils.equals(locale, "en") ? "Are you sure, you want to logout?" : "क्या आप लॉग आउट करना चाहते हैं?",
                            ok = TextUtils.equals(locale, "en") ? "OK" : "ठीक",
                            cancel = TextUtils.equals(locale, "en") ? "Cancel" : "रद्द करें";
                    new SweetAlertDialog(activity, SweetAlertDialog.WARNING_TYPE)
                            .setTitleText(logout)
//                    .setContentText(getString(R.string.logout) + "\n" +getString(R.string.syn_data_erased))
                            .setContentText(logout_txt)
                            .setConfirmText(ok)
                            .setCancelText(cancel)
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
                                    Intent intent = new Intent(activity, LoginActivity.class);
                                   String  logintype = GramSwarajAbhiyan.getPreferenceManager().getMode();

//                                    GramSwarajAbhiyan.getPreferenceManager().setUsername("");
//                                    GramSwarajAbhiyan.getPreferenceManager().setMode("");
//                                    GramSwarajAbhiyan.getPreferenceManager().setAccessToken("");
//                                    GramSwarajAbhiyan.getPreferenceManager().setUsername("");
//                                    GramSwarajAbhiyan.getPreferenceManager().setEmail("");
//                                    GramSwarajAbhiyan.getPreferenceManager().setName("");
//                                    GramSwarajAbhiyan.getPreferenceManager().setMode("");




//                                    if (logintype.equals("c")){
                                        GramSwarajAbhiyan.getPreferenceManager().setUSERLEVEL("");
                                        GramSwarajAbhiyan.getPreferenceManager().setLGDSTATECODE("");
                                        GramSwarajAbhiyan.getPreferenceManager().setSTATENAME("");
                                        GramSwarajAbhiyan.getPreferenceManager().setLGDDISTRICTCODE("");
                                        GramSwarajAbhiyan.getPreferenceManager().setDISTRICTNAME("");
                                        GramSwarajAbhiyan.getPreferenceManager().setLGDBLOCKCODE("");
                                        GramSwarajAbhiyan.getPreferenceManager().setBLOCKNAME("");
                                        GramSwarajAbhiyan.getPreferenceManager().setLGDPANCHYATCODE("");
                                        GramSwarajAbhiyan.getPreferenceManager().setPANCHYATNAME("");
//                                    }

                                        GramSwarajAbhiyan.getPreferenceManager().setUsername("");
                                        GramSwarajAbhiyan.getPreferenceManager().setMode("");
//                            GramSwarajAbhiyan.getPreferenceManager().setAccessToken(accessToken);
                                        GramSwarajAbhiyan.getPreferenceManager().setUsername("");
                                        GramSwarajAbhiyan.getPreferenceManager().setEmail("");
                                        GramSwarajAbhiyan.getPreferenceManager().setName("");










//                                    GramSwarajAbhiyan.getPreferenceManager().setUSERLEVEL("");
//                                    GramSwarajAbhiyan.getPreferenceManager().setLGDSTATECODE("");
//                                    GramSwarajAbhiyan.getPreferenceManager().setSTATENAME("");
//                                    GramSwarajAbhiyan.getPreferenceManager().setLGDDISTRICTCODE("");
//                                    GramSwarajAbhiyan.getPreferenceManager().setDISTRICTNAME("");
//                                    GramSwarajAbhiyan.getPreferenceManager().setLGDBLOCKCODE("");
//                                    GramSwarajAbhiyan.getPreferenceManager().setBLOCKNAME("");
//                                    GramSwarajAbhiyan.getPreferenceManager().setLGDPANCHYATCODE("");
//                                    GramSwarajAbhiyan.getPreferenceManager().setPANCHYATNAME("");
//                                GramSwarajAbhiyan.getPreferenceManager().clearPreferences();
                                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                                    activity.startActivity(intent);

                                }
                            })
                            .show();
                }
                break;
            case 5:

                Dialog dialog = new Dialog(activity);
                dialog.setContentView(R.layout.language_layout);
                RadioGroup radioGroup = dialog.findViewById(R.id.radio);
                RadioButton hindiRadioButton = dialog.findViewById(R.id.radioButtonHindi);
                RadioButton englishRadioButton = dialog.findViewById(R.id.radioButtonEnglish);
                if (GramSwarajAbhiyan.getPreferenceManager().getLocale().equals("hi")) {
                    hindiRadioButton.setChecked(true);
                    CommonMethods.setLocale("hi", activity.getResources());
                    GramSwarajAbhiyan.getPreferenceManager().setLocale("hi");
                } else {
                    englishRadioButton.setChecked(true);
                    CommonMethods.setLocale("en", activity.getResources());
                    GramSwarajAbhiyan.getPreferenceManager().setLocale("en");
                }
                radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
                    @Override
                    public void onCheckedChanged(RadioGroup group, int checkedId) {
                        switch (checkedId) {
                            case R.id.radioButtonHindi:

//                                LocaleUtils.setSelectedLanguageId("hi");
//                                Intent intent1 = activity.getPackageManager().getLaunchIntentForPackage(activity.getPackageName());
//                                activity.startActivity(intent1);
                                CommonMethods.setLocale("hi", activity.getResources());
                                selectedLaguageRadioIndex = 0;
                                GramSwarajAbhiyan.getPreferenceManager().setLocale("hi");
                                Intent refresh = new Intent(activity, activity.getClass());
                                refresh.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                                refresh.setAction(Intent.ACTION_MAIN);
                                refresh.addCategory(Intent.CATEGORY_LAUNCHER);
                                refresh.addFlags(FLAG_ACTIVITY_NEW_TASK);
                                activity.startActivity(refresh);
                                ((Activity) activity).finish();

//                                CommonMethods.setLocale("hi", activity.getResources());
//                                selectedLaguageRadioIndex = 0;
//                                GramSwarajAbhiyan.getPreferenceManager().setLocale("hi");
//                                Intent refresh = new Intent(activity, activity.getClass());
//                                refresh.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
//                                refresh.setAction(Intent.ACTION_MAIN);
//                                refresh.addCategory(Intent.CATEGORY_LAUNCHER);
//                                refresh.addFlags(FLAG_ACTIVITY_NEW_TASK);
//                                activity.startActivity(refresh);



//                                ((Activity) activity).finish();
//                                LocaleHelper.setLocale(activity, "hi");
//                                CommonMethods.language = "hi";
//                                CommonMethods.setLocale("hi", activity.getResources());
//                                CommonMethods.selectedLanguageRadioIndex = 0;
//                                GramSwarajAbhiyan.getPreferenceManager().setLocale("hi");
//                                Intent refresh = new Intent(GramSwarajAbhiyan.getInstance(), activity.getClass());
//                                refresh.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
//                                refresh.setAction(Intent.ACTION_MAIN);
//                                refresh.addCategory(Intent.CATEGORY_LAUNCHER);
//                                refresh.addFlags(FLAG_ACTIVITY_NEW_TASK);
//                                activity.startActivity(refresh);
                                //finish();
                                break;
                            case R.id.radioButtonEnglish:
//                                LocaleUtils.setSelectedLanguageId("en");
//                                Intent intent2 = activity.getPackageManager().getLaunchIntentForPackage(activity.getPackageName());
//                                activity.startActivity(intent2);
                                CommonMethods.language = "en";
                                GramSwarajAbhiyan.getPreferenceManager().setLocale("en");
                                CommonMethods.setLocale("en", activity.getResources());
                                selectedLaguageRadioIndex = 1;
                                Intent refresh2 = new Intent(activity, activity.getClass());
                                refresh2.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                                refresh2.setAction(Intent.ACTION_MAIN);
                                refresh2.addCategory(Intent.CATEGORY_LAUNCHER);
                                refresh2.addFlags(FLAG_ACTIVITY_NEW_TASK);
                                activity.startActivity(refresh2);
                                ((Activity) activity).finish();



//                                CommonMethods.language = "en";
//                                GramSwarajAbhiyan.getPreferenceManager().setLocale("en");
//                                CommonMethods.setLocale("en", activity.getResources());
//                                selectedLaguageRadioIndex = 1;
//                                Intent refresh2 = new Intent(activity, activity.getClass());
//                                refresh2.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
//                                refresh2.setAction(Intent.ACTION_MAIN);
//                                refresh2.addCategory(Intent.CATEGORY_LAUNCHER);
//                                refresh2.addFlags(FLAG_ACTIVITY_NEW_TASK);
//                                activity.startActivity(refresh2);



//                                ((Activity) activity).finish();
//                                LocaleHelper.setLocale(activity, "en");
//                                CommonMethods.language = "en";
//                                GramSwarajAbhiyan.getPreferenceManager().setLocale("en");
//                                CommonMethods.setLocale("en", activity.getResources());
//                                CommonMethods.selectedLanguageRadioIndex = 1;
//                                Intent refresh1 = new Intent(GramSwarajAbhiyan.getInstance(), activity.getClass());
//                                refresh1.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
//                                refresh1.setAction(Intent.ACTION_MAIN);
//                                refresh1.addCategory(Intent.CATEGORY_LAUNCHER);
//                                refresh1.addFlags(FLAG_ACTIVITY_NEW_TASK);
//                                activity.startActivity(refresh1);
                                // finish();
                                break;
                        }
                    }
                });
                dialog.show();
                break;

        }
    }


//    public static void getItemClickedActivity(int position, final Context context, final Activity activity, String item) {
//        switch (position) {
//            case 1:
//                Intent emailIntent = new Intent(Intent.ACTION_SEND);
////                emailIntent.putExtra(Intent.EXTRA_EMAIL, new String[]{"gkra-mord@gov.in"});
//                emailIntent.putExtra(Intent.EXTRA_EMAIL, new String[]{"iay-nic@nic.in"});
//                emailIntent.setType("text/plain");
//                final PackageManager pm = activity.getPackageManager();
//                final List<ResolveInfo> matches = pm.queryIntentActivities(emailIntent, 0);
//                ResolveInfo best = null;
//                for (final ResolveInfo info : matches)
//                    if (info.activityInfo.packageName.endsWith(".gm") || info.activityInfo.name.toLowerCase().contains("gmail"))
//                        best = info;
//                if (best != null)
//                    emailIntent.setClassName(best.activityInfo.packageName, best.activityInfo.name);
//                activity.startActivity(emailIntent);
//                break;
//            case 2:
////                Uri uri = Uri.parse("http://gkra.nic.in/");
//                Uri uri = Uri.parse("https://amritmahotsav.nic.in/");
//                Intent userManualIntent = new Intent(Intent.ACTION_VIEW, uri);
//                userManualIntent.addFlags(FLAG_ACTIVITY_NEW_TASK);
//                context.startActivity(userManualIntent);
//                break;
//            case 3:
//                Uri uri1 = Uri.parse("https://pmayg.nic.in/netiay/document/v6_GKRA_Guidelines_v23062020.pdf");
//                Intent userManualIntent1 = new Intent(Intent.ACTION_VIEW, uri1);
//                userManualIntent1.addFlags(FLAG_ACTIVITY_NEW_TASK);
//                context.startActivity(userManualIntent1);
//                break;
//
//            case 4:
//                String userName =GramSwarajAbhiyan.getPreferenceManager().getMode();
//                if (TextUtils.isEmpty(userName)) {
//                    Dialog dialog = new Dialog(activity);
//                    dialog.setContentView(R.layout.language_layout);
//                    RadioGroup radioGroup =  dialog.findViewById(R.id.radio);
//                    RadioButton hindiRadioButton =  dialog.findViewById(R.id.radioButtonHindi);
//                    RadioButton englishRadioButton =  dialog.findViewById(R.id.radioButtonEnglish);
//                    if (GramSwarajAbhiyan.getPreferenceManager().getLocale().equals("hi")) {
//                        hindiRadioButton.setChecked(true);
//                        CommonMethods.setLocale("hi", activity.getResources());
//                    } else {
//                        englishRadioButton.setChecked(true);
//                        CommonMethods.setLocale("en", activity.getResources());
//                    }
//                    radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
//                        @Override
//                        public void onCheckedChanged(RadioGroup group, int checkedId) {
//                            switch (checkedId) {
//                                case R.id.radioButtonHindi:
//                                    CommonMethods.language = "hi";
//                                    CommonMethods.setLocale("hi",activity.getResources());
//                                    CommonMethods.selectedLanguageRadioIndex = 0;
//                                    GramSwarajAbhiyan.getPreferenceManager().setLocale("hi");
//                                    Intent refresh = new Intent(GramSwarajAbhiyan.getInstance(), activity.getClass());
//                                    refresh.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
//                                    refresh.setAction(Intent.ACTION_MAIN);
//                                    refresh.addCategory(Intent.CATEGORY_LAUNCHER);
//                                    refresh.addFlags(FLAG_ACTIVITY_NEW_TASK);
//                                    activity.startActivity(refresh);
//                                    //finish();
//                                    break;
//                                case R.id.radioButtonEnglish:
//                                    CommonMethods.language = "en";
//                                    GramSwarajAbhiyan.getPreferenceManager().setLocale("en");
//                                    CommonMethods.setLocale("en", activity.getResources());
//                                    CommonMethods.selectedLanguageRadioIndex = 1;
//                                    Intent refresh1 = new Intent(GramSwarajAbhiyan.getInstance(),activity.getClass());
//                                    refresh1.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
//                                    refresh1.setAction(Intent.ACTION_MAIN);
//                                    refresh1.addCategory(Intent.CATEGORY_LAUNCHER);
//                                    refresh1.addFlags(FLAG_ACTIVITY_NEW_TASK);
//                                    activity.startActivity(refresh1);
//                                    // finish();
//                                    break;
//                            }
//                        }
//                    });
//                    dialog.show();
//                }else {
//                    new SweetAlertDialog(activity, SweetAlertDialog.WARNING_TYPE)
//                            .setTitleText(activity.getString(R.string.logout))
////                    .setContentText(getString(R.string.logout) + "\n" +getString(R.string.syn_data_erased))
//                            .setContentText(activity.getString(R.string.logout_txt))
//                            .setConfirmText(activity.getString(R.string.ok))
//                            .setCancelText(activity.getString(R.string.cancel))
//                            .setCancelClickListener(new SweetAlertDialog.OnSweetClickListener() {
//                                @Override
//                                public void onClick(SweetAlertDialog sDialog) {
//                                    sDialog.dismissWithAnimation();
//                                }
//                            })
//                            .setConfirmClickListener(new SweetAlertDialog.OnSweetClickListener() {
//                                @Override
//                                public void onClick(SweetAlertDialog sDialog) {
//                                    sDialog.dismissWithAnimation();
//                                    Intent intent = new Intent(activity, LoginActivity.class);
//                                    GramSwarajAbhiyan.getPreferenceManager().setUsername("");
//                                    GramSwarajAbhiyan.getPreferenceManager().setMode("");
//                                    GramSwarajAbhiyan.getPreferenceManager().setEmail("");
//                                    GramSwarajAbhiyan.getPreferenceManager().setName("");
//
////                                GramSwarajAbhiyan.getPreferenceManager().clearPreferences();
//                                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
//                                    activity.startActivity(intent);
//
//                                }
//                            })
//                            .show();
//                }
//                break;
//            case 5:
//
//                Dialog dialog = new Dialog(activity);
//                dialog.setContentView(R.layout.language_layout);
//                RadioGroup radioGroup =  dialog.findViewById(R.id.radio);
//                RadioButton hindiRadioButton =  dialog.findViewById(R.id.radioButtonHindi);
//                RadioButton englishRadioButton =  dialog.findViewById(R.id.radioButtonEnglish);
//                if (GramSwarajAbhiyan.getPreferenceManager().getLocale().equals("hi")) {
//                    hindiRadioButton.setChecked(true);
//                    CommonMethods.setLocale("hi", activity.getResources());
//                } else {
//                    englishRadioButton.setChecked(true);
//                    CommonMethods.setLocale("en", activity.getResources());
//                }
//                radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
//                    @Override
//                    public void onCheckedChanged(RadioGroup group, int checkedId) {
//                        switch (checkedId) {
//                            case R.id.radioButtonHindi:
//                                CommonMethods.language = "hi";
//                                CommonMethods.setLocale("hi",activity.getResources());
//                                CommonMethods.selectedLanguageRadioIndex = 0;
//                                GramSwarajAbhiyan.getPreferenceManager().setLocale("hi");
//                                Intent refresh = new Intent(GramSwarajAbhiyan.getInstance(), LoginActivity.class);
//                                refresh.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
//                                refresh.setAction(Intent.ACTION_MAIN);
//                                refresh.addCategory(Intent.CATEGORY_LAUNCHER);
//                                refresh.addFlags(FLAG_ACTIVITY_NEW_TASK);
//                                activity.startActivity(refresh);
//                                //finish();
//                                break;
//                            case R.id.radioButtonEnglish:
//                                CommonMethods.language = "en";
//                                GramSwarajAbhiyan.getPreferenceManager().setLocale("en");
//                                CommonMethods.setLocale("en", activity.getResources());
//                                CommonMethods.selectedLanguageRadioIndex = 1;
//                                Intent refresh1 = new Intent(GramSwarajAbhiyan.getInstance(), LoginActivity.class);
//                                refresh1.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
//                                refresh1.setAction(Intent.ACTION_MAIN);
//                                refresh1.addCategory(Intent.CATEGORY_LAUNCHER);
//                                refresh1.addFlags(FLAG_ACTIVITY_NEW_TASK);
//                                activity.startActivity(refresh1);
//                                // finish();
//                                break;
//                        }
//                    }
//                });
//                dialog.show();
//                break;
//
//        }
//    }

    //    WifiInfo info = manager.getConnectionInfo();
//    String address = info.getMacAddress();
    public static String getdeviceIpAddress(String ip) {

        try {
            for (Enumeration<NetworkInterface> en = NetworkInterface.getNetworkInterfaces(); en.hasMoreElements(); ) {
                NetworkInterface intf = en.nextElement();
                for (Enumeration<InetAddress> enumIpAddr = intf.getInetAddresses(); enumIpAddr.hasMoreElements(); ) {
                    InetAddress inetAddress = enumIpAddr.nextElement();
                    if (!inetAddress.isLoopbackAddress() && inetAddress instanceof Inet4Address) {
                        ip = inetAddress.getHostAddress();
                        return inetAddress.getHostAddress();

                    }
                }
            }
        } catch (SocketException ex) {
            ex.printStackTrace();
        }
        return null;
    }

    public static boolean isGPSEnabled(Context context) {
        boolean flag = false;
        LocationManager locationManager = (LocationManager) context.getSystemService(LOCATION_SERVICE);
        boolean isGPSEnabled = locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER);
        return isGPSEnabled;

    }

    public static void OnGPS(final Context context) {
        AlertDialog.Builder alertDialog = new AlertDialog.Builder(context);
        alertDialog.setTitle(context.getString(R.string.gps_settings));
        alertDialog.setMessage(context.getString(R.string.gps_message));
        alertDialog.setCancelable(true);
        alertDialog.setPositiveButton(context.getString(R.string.settings), new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
                dialog.cancel();
                Intent intent = new Intent(Settings.ACTION_LOCATION_SOURCE_SETTINGS);
                context.startActivity(intent);
            }
        });
        alertDialog.setNegativeButton(context.getString(R.string.cancel), new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialog, int which) {
                dialog.cancel();
            }
        });
        alertDialog.show();
    }

    public static String random() {
        String DATA = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
        Random RANDOM = new Random();
        StringBuilder sb = new StringBuilder(10);
        for (int i = 0; i < 10; i++) {
            sb.append(DATA.charAt(RANDOM.nextInt(DATA.length())));
        }
        return sb.toString();
    }

    public static String getEncryptedPassword(String password) {
        String encryptedPwd = "";
        try {
//            MessageDigest md = MessageDigest.getInstance("SHA-256");
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            md.update(password.getBytes(StandardCharsets.UTF_8));
            byte byteData[] = md.digest();
            StringBuffer sb = new StringBuffer();
            for (int i = 0; i < byteData.length; i++) {
                sb.append(Integer.toString((byteData[i] & 0xff) + 0x100, 16).substring(1));
            }
            StringBuffer hexString = new StringBuffer();
            for (int i = 0; i < byteData.length; i++) {
                String hex = Integer.toHexString(0xff & byteData[i]);
                if (hex.length() == 1) hexString.append("0");
                hexString.append(hex);
            }
            encryptedPwd = hexString.toString();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return encryptedPwd;
    }


//    public static String SHAValid(String password) {
////        String Digest = String.Empty;
//        String input = password;
//        byte[] hashedDataBytes = null;
//
//        System.Text.UTF8Encoding encoder = new System.Text.UTF8Encoding();
//
//        System.Security.Cryptography.SHA256CryptoServiceProvider SHA256Hasher = new System.Security.Cryptography.SHA256CryptoServiceProvider();
//
//        hashedDataBytes = SHA256Hasher.ComputeHash(encoder.GetBytes(input));
//        System.Text.StringBuilder sb = new System.Text.StringBuilder();
//        byte outputByte = 0;
//
//        foreach (byte outputByte_loopVariable in hashedDataBytes)
//        {
//            outputByte = outputByte_loopVariable;
//            sb.Append(outputByte.ToString("x2").ToUpper());
//
//        }
//        return sb.ToString().ToLower();
//    }


//    public static String decrypt(String value) throws Exception
//    {
//        Key key = generateKey();
//        Cipher cipher = Cipher.getInstance(AESCrypt.ALGORITHM);
//        cipher.init(Cipher.DECRYPT_MODE, key);
//        byte[] decryptedValue64 = Base64.decode(value, Base64.DEFAULT);
//        byte [] decryptedByteValue = cipher.doFinal(decryptedValue64);
//        String decryptedValue = new String(decryptedByteValue,"utf-8");
//        return decryptedValue;
//
//    }

    public static String checkZero(int number){
      return   number>9? String.valueOf(number):"0"+number;
    }

    public static String formatDate(String inFormat, String outFormat, String dateToFormat) {
        SimpleDateFormat fmtIn = new SimpleDateFormat(inFormat);
        SimpleDateFormat fmtOut = new SimpleDateFormat(outFormat);
        Date date = null;
        try {
            date = fmtIn.parse(dateToFormat);
            String convertedDate = fmtOut.format(date);
            return convertedDate;
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return "";
    }

    public static String md5Conversion(String data) {
        String md5String = null;
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            md.update(data.getBytes());
            byte[] bytes = md.digest();
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < bytes.length; i++) {
                sb.append(Integer.toString((bytes[i] & 0xff) + 0x100, 16).substring(1));
            }
            md5String = sb.toString();
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
        }
        return md5String;

//        String md5String = null;
//        try {
//            MessageDigest md = MessageDigest.getInstance("MD5");
//            md.update(data.getBytes());
//            byte[] bytes = md.digest();
//            StringBuilder sb = new StringBuilder();
//            for (int i = 0; i < bytes.length; i++) {
//                sb.append(Integer.toString((bytes[i] & 0xff) + 0x100, 16).substring(1));
//            }
//            md5String = sb.toString();
//        } catch (NoSuchAlgorithmException e) {
//            e.printStackTrace();
//        }
//        return md5String;

    }



//    private void compressVideo() {
//        String strVideoFileName = "VID_" + Calendar.getInstance().getTimeInMillis();
//
//        //String dirr1= getApplicationContext().getExternalFilesDir(null)
//
//        File folder = new File(Constants.FOLDER_ACTUAL_VIDEO);
//        if (folder.exists()) {
//            File actVideoFile = new File(folder.getAbsolutePath() + File.separator + strVideoFileName);
//            if (actVideoFile.exists())
//                actVideoFile.delete();
//
//        } else {
//            boolean ddd = folder.mkdirs();
//            Log.e("SSS", "dsd");
//        }
//
//        String actualVideoPath = folder.getAbsolutePath() + File.separator + strVideoFileName;
//        File outVideoFile = new File(actualVideoPath);
//
//        AssetFileDescriptor videoAsset = null;
//        try {
//            videoAsset = getContentResolver().openAssetFileDescriptor(videoUri, "r");
//
//            FileInputStream fis = videoAsset.createInputStream();
//            FileOutputStream fos = new FileOutputStream(outVideoFile);
//            byte[] buf = new byte[1024];
//            int len;
//            while ((len = fis.read(buf)) > 0) {
//                fos.write(buf, 0, len);
//            }
//            fis.close();
//            fos.close();
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//
//
//        folder = new File(Constants.FOLDER_VIDEO);
//        if (!folder.exists())
//            folder.mkdirs();
//
//        new Upload.CompressVideo().execute("false", actualVideoPath, folder.getAbsolutePath());
//
//
//    }







    public static void setLocale(String lang, Resources res) {
        GramSwarajAbhiyan.getPreferenceManager().setLocale(lang);
        myLocale = new Locale(lang);
        DisplayMetrics dm = res.getDisplayMetrics();
        Configuration conf = res.getConfiguration();
        conf.locale = myLocale;
        res.updateConfiguration(conf, dm);
    }




//    public static void setLocale(String lang, Resources res) {
//        myLocale = new Locale(lang);
//        DisplayMetrics dm = res.getDisplayMetrics();
//        Configuration conf = res.getConfiguration();
//        conf.locale = myLocale;
//        res.updateConfiguration(conf, dm);
//    }

}
