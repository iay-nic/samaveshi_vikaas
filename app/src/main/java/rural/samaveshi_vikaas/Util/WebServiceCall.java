package rural.samaveshi_vikaas.Util;

import android.content.Context;
import android.os.AsyncTask;

import org.json.JSONObject;

import java.security.NoSuchAlgorithmException;
import java.util.concurrent.TimeUnit;

import javax.crypto.NoSuchPaddingException;

import okhttp3.FormBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import rural.samaveshi_vikaas.Database.Encryption;
import rural.samaveshi_vikaas.GramSwarajAbhiyan;
//Created by Ajit Ranjan on    16/05/2023_time 04:23P

public class WebServiceCall implements Constants {

    private static WebServiceCall apiHelperInstance = null;
    private static String mainUrlString;
    private Request requestBuilder;
    private static CryptLib cryptLib;
    Context context;


    public static WebServiceCall getWebServiceCallInstance(String url) {
        apiHelperInstance = new WebServiceCall();
        try {
            cryptLib = new CryptLib();
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
        } catch (NoSuchPaddingException e) {
            e.printStackTrace();
        }
        mainUrlString = url;
        return apiHelperInstance;
    }

    //Method to get data from the server
    public WebServiceCall get() {
        requestBuilder = new Request.Builder()
                .url(mainUrlString)
                .build();

        return apiHelperInstance;
    }

    public WebServiceCall post(JSONObject jsonObject, Context context) {
        this.context = context;

        try {
            String output = cryptLib.encrypt(jsonObject.toString(), Encryption.key, Encryption.key); //encrypt
            FormBody.Builder formBuilder = new FormBody.Builder().add("request", output);
            RequestBody formBody = formBuilder.build();
            String accessToken = GramSwarajAbhiyan.getPreferenceManager().getAccessToken();
            if (accessToken.equals("")) {
                requestBuilder = new Request.Builder()
                        .url(mainUrlString)
                        .post(formBody)
                        .addHeader("Content-Type", "application/x-www-form-urlencoded")
                        .addHeader("Device-Type", "android")
                        .addHeader("Application-Version", CommonMethods.getApplicationVersionName(context))
                        .addHeader("Authorization-Key", "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890")
                        .build();
            } else {
                requestBuilder = new Request.Builder()
                        .url(mainUrlString)
                        .post(formBody)
                        .addHeader("Content-Type", "application/x-www-form-urlencoded")
                        .addHeader("Device-Type", "android")
                        .addHeader("Application-Version", CommonMethods.getApplicationVersionName(context))
                        .addHeader("Authorization-Key", "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890")
                        .addHeader("Authorization", accessToken)
                        .build();
            }
        } catch (Exception e) {
//             TODO Auto-generated catch block
            e.printStackTrace();
        }
        return apiHelperInstance;
    }
//    public WebServiceCall3 post4(String  EventCode,String stateLGDCode,String schemeCode,String compaigneventCode, Context context) {
//        this.context = context;
//
//        try {
////            String output = cryptLib.encrypt(jsonObject.toString(), Encryption.key, Encryption.key); //encrypt
//            FormBody.Builder formBuilder = new FormBody.Builder().add("EventCode", EventCode).add("stateLGDCode",stateLGDCode)
//                    .add("schemeCode",schemeCode).add("compaigneventCode",compaigneventCode);
////            FormBody.Builder formBuilder = new FormBody.Builder().add("request", output);
////            FormBody.Builder formBuilder = new FormBody.Builder();
//            RequestBody formBody = formBuilder.build();
//            String accessToken = GramSwarajAbhiyan.getPreferenceManager().getAccessToken();
//            if (accessToken.equals("")) {
//                requestBuilder = new Request.Builder()
//                        .url(mainUrlString)
//                        .post(formBody)
//                        .addHeader("Application-Version", CommonMethods.getApplicationVersionName(context))
//                        .addHeader("Authorization-Key", "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiI5NzE3MjY5NDE1IiwiZXhwIjoxMDAwMH0.oRBbZDX2KoSEf4LpYTBc505x7ULK9yNE2DKhh2I8mW8")
//                        .addHeader("Device-Type", "android")
//                        .addHeader("imei", "25844778855")
//                        .addHeader("Authorization", "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiI5OTk5OTk5OTk5IiwiZXhwIjoxMDAwMH0.zR3nhEPAB8J0dIyTNMnKlxlmZrwySEn4WptLfA-5pqY")
//                        .addHeader("blockcode", "")
//                        .addHeader("dtcode", "")
//                        .addHeader("stcode", stateLGDCode)
//                        .addHeader("campcode", schemeCode)
//                        .addHeader("eventcode", compaigneventCode)
//                        .addHeader("eventtype", EventCode)
//                        .build();
//            } else {
//                requestBuilder = new Request.Builder()
//                        .url(mainUrlString)
//                        .post(formBody)
//                        .addHeader("Application-Version", CommonMethods.getApplicationVersionName(context))
//                        .addHeader("Authorization-Key", "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiI5NzE3MjY5NDE1IiwiZXhwIjoxMDAwMH0.oRBbZDX2KoSEf4LpYTBc505x7ULK9yNE2DKhh2I8mW8")
//                        .addHeader("Device-Type", "android")
//                        .addHeader("imei", "25844778855")
//                        .addHeader("Authorization", "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiI5OTk5OTk5OTk5IiwiZXhwIjoxMDAwMH0.zR3nhEPAB8J0dIyTNMnKlxlmZrwySEn4WptLfA-5pqY")
//                        .addHeader("blockcode", "")
//                        .addHeader("dtcode", "")
//                        .addHeader("stcode", stateLGDCode)
//                        .addHeader("campcode", schemeCode)
//                        .addHeader("eventcode", compaigneventCode)
//                        .addHeader("eventtype", EventCode)
//                        .build();
//            }
//        } catch (Exception e) {
////             TODO Auto-generated catch block
//            e.printStackTrace();
//        }
//        return apiHelperInstance;
//    }


//    public WebServiceCall post4(String  EventCode,String stateLGDCode,String schemeCode,String compaigneventCode, Context context) {
//        this.context = context;
//        try {
////            String output = cryptLib.encrypt(jsonObject.toString(), Encryption.key, Encryption.key); //encrypt
//            FormBody.Builder formBuilder = new FormBody.Builder().add("EventCode", EventCode).add("stateLGDCode",stateLGDCode)
//                    .add("schemeCode",schemeCode).add("compaigneventCode",compaigneventCode);
////            FormBody.Builder formBuilder = new FormBody.Builder().add("request", output);
////            FormBody.Builder formBuilder = new FormBody.Builder();
//            RequestBody formBody = formBuilder.build();
//            String accessToken = GramSwarajAbhiyan.getPreferenceManager().getAccessToken();
//            if (accessToken.equals("")) {
//                requestBuilder = new Request.Builder()
//                        .url(mainUrlString)
//                        .post(formBody)
//                        .addHeader("Application-Version", CommonMethods.getApplicationVersionName(context))
//                        .addHeader("Authorization-Key", "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiI5NzE3MjY5NDE1IiwiZXhwIjoxMDAwMH0.oRBbZDX2KoSEf4LpYTBc505x7ULK9yNE2DKhh2I8mW8")
//                        .addHeader("Device-Type", "android")
//                        .addHeader("imei", "25844778855")
//                        .addHeader("Authorization", "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiI5OTk5OTk5OTk5IiwiZXhwIjoxMDAwMH0.zR3nhEPAB8J0dIyTNMnKlxlmZrwySEn4WptLfA-5pqY")
//                        .addHeader("blockcode", "")
//                        .addHeader("dtcode", "")
//                        .addHeader("stcode", stateLGDCode)
//                        .addHeader("campcode", schemeCode)
//                        .addHeader("eventcode", compaigneventCode)
//                        .addHeader("eventtype", EventCode)
//                        .build();
//            } else {
//                requestBuilder = new Request.Builder()
//                        .url(mainUrlString)
//                        .post(formBody)
//                        .addHeader("Application-Version", CommonMethods.getApplicationVersionName(context))
//                        .addHeader("Authorization-Key", "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiI5NzE3MjY5NDE1IiwiZXhwIjoxMDAwMH0.oRBbZDX2KoSEf4LpYTBc505x7ULK9yNE2DKhh2I8mW8")
//                        .addHeader("Device-Type", "android")
//                        .addHeader("imei", "25844778855")
//                        .addHeader("Authorization", "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiI5OTk5OTk5OTk5IiwiZXhwIjoxMDAwMH0.zR3nhEPAB8J0dIyTNMnKlxlmZrwySEn4WptLfA-5pqY")
//                        .addHeader("blockcode", "")
//                        .addHeader("dtcode", "")
//                        .addHeader("stcode", stateLGDCode)
//                        .addHeader("campcode", schemeCode)
//                        .addHeader("eventcode", compaigneventCode)
//                        .addHeader("eventtype", EventCode)
//                        .build();
//            }
//        } catch (Exception e) {
////             TODO Auto-generated catch block
//            e.printStackTrace();
//        }
//        return apiHelperInstance;
//    }


    // Method to check response from the get request
    public void execute(WebServiceCallBackHandler callback, String serviceName) {
        try {
            OkHttpClient okHttpClient = new OkHttpClient();
            Response okss = okHttpClient.newCall(requestBuilder).execute();
            String response = okss.body().string();
            if (callback != null) {
                callback.onServiceCallSucceed(serviceName, cryptLib.decrypt(response, Encryption.key, Encryption.key));
            }
        } catch (Exception e) {
            if (callback != null) {
                callback.onServiceCallFailed(serviceName, e);
            }
            e.printStackTrace();
        }
    }

    //Method to handle the response from the server for the post resquest
    public void executeAsync(final WebServiceCallBackHandler callback, final String serviceName) {
        new AsyncTask<Void, Void, Void>() {

            String response = null;
            Exception exception = null;
            String responseStatus = null;

            @Override
            protected Void doInBackground(Void... params) {
                try {
                    OkHttpClient.Builder client = new OkHttpClient.Builder();
                    client.readTimeout(120, TimeUnit.SECONDS);
                    client.writeTimeout(120, TimeUnit.SECONDS);
                    client.connectTimeout(600, TimeUnit.SECONDS).build();
                    Response okss = client.build().newCall(requestBuilder).execute();
                    response = okss.body().string();
                    response = cryptLib.decrypt(response, Encryption.key, Encryption.key);
                    JSONObject objResponse = new JSONObject(response);
                    responseStatus = objResponse.getString("status");
                } catch (Exception e) {
                    this.exception = e;
                    response = null;
                    e.printStackTrace();
                }
                return null;
            }

            @Override
            protected void onPostExecute(Void aVoid) {
                super.onPostExecute(aVoid);
                if (response != null && responseStatus.equals("true")) {
                    callback.onServiceCallSucceed(serviceName, response);
                } else if (response != null && responseStatus.equals("false")) {
                    callback.onServiceStatusFailed(serviceName, response);
                }
                else
                {
                    callback.onServiceCallFailed(serviceName, exception);
                }

            }
        }.execute();
    }

    public interface WebServiceCallBackHandler {

        void onServiceCallSucceed(String serviceName, String response);

        void onServiceCallFailed(String serviceName, Exception e);

        void onServiceStatusFailed(String serviceName, String response);

    }
}