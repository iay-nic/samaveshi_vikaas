package rural.samaveshi_vikaas.Login;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.drawerlayout.widget.DrawerLayout;

import com.kaopiz.kprogresshud.KProgressHUD;
import com.weiwangcn.betterspinner.library.material.MaterialBetterSpinner;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;

import cn.pedant.SweetAlert.SweetAlertDialog;
import rural.samaveshi_vikaas.Adapter.BlockAdapter;
import rural.samaveshi_vikaas.Adapter.DistrictAdapter;
import rural.samaveshi_vikaas.Camera.EyeBlinkActivity;
import rural.samaveshi_vikaas.Database.Encryption;
import rural.samaveshi_vikaas.Database.SqlLiteDbHelper;
import rural.samaveshi_vikaas.GramSwarajAbhiyan;
import rural.samaveshi_vikaas.R;
import rural.samaveshi_vikaas.Upload.Upload;
import rural.samaveshi_vikaas.Upload.room.ImageVideoRepo;
import rural.samaveshi_vikaas.Util.CommonMethods;
import rural.samaveshi_vikaas.Util.Constants;
import rural.samaveshi_vikaas.Util.WebServiceCall;
import rural.samaveshi_vikaas.Util.WebServiceCall2;
import rural.samaveshi_vikaas.Util.WebServiceCall3;

//Created by Ajit Ranjan on    16/05/2023_time 04:23P
public class CitizenUploadActivity extends AppCompatActivity implements Constants {

    private MaterialBetterSpinner spinnerSubEvent,spinnerEventtype,stateSpinner, districtSpinner, compaigneventSpinner, blockSpinner, panchayatSpinner, schemeSpinner, workSpinner;
    public static int oldLanguage = 1;
    // private TextView orTextView;
    private AutoCompleteTextView autoCompleteTextView;
    private String EventCode="",EventName,stateName, stateCode, stateShortName = "", districtName, blockName,

            compaigneventName = "", compaigneventCode = "",subeventName = "", subeventCode = "", panchayatName, schemeName, eventName;
     private
    ArrayList<String> stateArrayList = new ArrayList<>(),stateIdList = new ArrayList<>(),
            districtArrayList = new ArrayList<>(), districtIdList = new ArrayList<>(),
            blockArrayList = new ArrayList<>(), blockIdList = new ArrayList<>(),
            compaigneventArrayList = new ArrayList<>(),
            panchayatArrayList = new ArrayList<>(), schemeArrayList = new ArrayList<>(),subeventArrayList=new ArrayList<>(),
            eventArrayList = new ArrayList<>(), workArrayList = new ArrayList<>();
   private ArrayList<String> eventtypeArrayList = new ArrayList<>(),eventtypeid=new ArrayList<>();
    private KProgressHUD kProgressHUD;
    TextView textViewState,textViewDistrict,textViewBlock;
    String textars[];
    private String eventType,stateLGDCode, districtLGDCode, blockLGDCode, panchayatLGDCode, schemeCode = "";
    private Button uploadButton;
    JSONArray schemeJsonArray, eventJsonArray;
    JSONObject schemeJsonObject, eventJsonObject;

    private DrawerLayout mDrawerLayout;
    private ListView mDrawerList;
    ProgressDialog pd;
    String json;
    private ImageView imageViewNavigation, download_district;
    private ActionBarDrawerToggle actionBarDrawerToggle;
    SqlLiteDbHelper dbHelper;
    Encryption encryption;
    JSONArray eventjsonArray,stateJsonArray, schemeJsonArrays,subeventJsonArrays;
    private String workName, workId;
    private ArrayList<HashMap<String, String>> workMainList;
    //private EditText eventEditText;


    //    areaofficer_Copy code
    private static boolean res = false;
    //    private MaterialBetterSpinner stateSpinner, districtSpinner, blockSpinner, panchayatSpinner;

    ArrayList<HashMap<String, String>> districtArrayList1 = new ArrayList<>();
    ArrayList<HashMap<String, String>> districtCodeArrayList = new ArrayList<>();
    ArrayList<HashMap<String, String>> blockArrayList1 = new ArrayList<>();
    ArrayList<HashMap<String, String>> blockCodeArrayList1 = new ArrayList<>();
    JSONArray districtJsonArray, blockJsonArray, compaigneventJsonArray;
    ArrayList<SpinnerData> array_wkSpinner = new ArrayList<SpinnerData>();
    ArrayList<SpinnerData> array_wkSpinner2 = new ArrayList<SpinnerData>();
    private String districtCode, blockCode, panchayatCode;
    private int mYear, mMonth, mDay;
    private int mYear2, mMonth2, mDay2;
    Long startDate, endDate;

    String logintype = "";
    String  UserLevel="",userName="",LGD_State_Code="",StateName="",LGD_District_Code="",accessToken="",
            DistrictName="",LGD_Block_Code="",BlockName="",LGD_Panchayat_Code="",PanchayatName="";

    ImageVideoRepo imageVideoRepo;

    Context mContext;


    public static final String LOG_TAG = CitizenUploadActivity.class.getSimpleName();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        String locale = GramSwarajAbhiyan.getPreferenceManager().getLocale();
        if (TextUtils.equals(locale, "en")) {
            CommonMethods.setLocale("en", getResources());
        } else {
            CommonMethods.setLocale("hi", getResources());
        }
        setContentView(R.layout.activity_citizen_upload);
//        spinnerEventtype,spinner1,spinner2,spinner3,spinner5,spinner7,spinner6
        spinnerSubEvent = findViewById(R.id.spinner6);
        spinnerEventtype = findViewById(R.id.spinnerEventtype);
        stateSpinner = findViewById(R.id.spinner1);
        districtSpinner = findViewById(R.id.spinner2);
        blockSpinner = findViewById(R.id.spinner3);
        compaigneventSpinner = findViewById(R.id.spinner7);
        panchayatSpinner = findViewById(R.id.spinner4);
        schemeSpinner = findViewById(R.id.spinner5);
//        workSpinner = findViewById(R.id.spinner6);
        uploadButton = findViewById(R.id.buttonUpload);
        autoCompleteTextView = findViewById(R.id.autoCompleteTextView);

        mDrawerList = findViewById(R.id.left_drawer);
        mDrawerLayout = findViewById(R.id.drawer_layout);
        imageViewNavigation = findViewById(R.id.imageViewNavigation);
        imageVideoRepo = new ImageVideoRepo(getApplication());
        mContext = this;
        logintype = GramSwarajAbhiyan.getPreferenceManager().getMode();
//        populateStateSpinner();
//        populateStateSpinner();

        UserLevel= GramSwarajAbhiyan.getPreferenceManager().getUSERLEVEL();
        LGD_State_Code= GramSwarajAbhiyan.getPreferenceManager().getLGDSTATECODE();
        StateName= GramSwarajAbhiyan.getPreferenceManager().getSTATENAME();
        LGD_District_Code= GramSwarajAbhiyan.getPreferenceManager().getLGDDISTRICTCODE();
        DistrictName= GramSwarajAbhiyan.getPreferenceManager().getDISTRICTNAME();
        LGD_Block_Code= GramSwarajAbhiyan.getPreferenceManager().getLGDBLOCKCODE();
        BlockName= GramSwarajAbhiyan.getPreferenceManager().getBLOCKNAME();
        LGD_Panchayat_Code= GramSwarajAbhiyan.getPreferenceManager().getLGDPANCHYATCODE();
        PanchayatName= GramSwarajAbhiyan.getPreferenceManager().getPANCHYATNAME();
        accessToken= GramSwarajAbhiyan.getPreferenceManager().getAccessToken();
        userName= GramSwarajAbhiyan.getPreferenceManager().getUsername();
       String  Name= GramSwarajAbhiyan.getPreferenceManager().getName();

        imageViewNavigation.setVisibility(View.VISIBLE);


        clear(0);

        imageViewNavigation.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                mDrawerLayout.openDrawer(Gravity.START);
            }
        });
//        populateStateSpinner();
        if (logintype.equals("c")){
            spinnerEventtype.setVisibility(View.GONE);
            spinnerSubEvent.setVisibility(View.GONE);
            GramSwarajAbhiyan.getPreferenceManager().setEventType("");
            populateStateSpinner();
            stateSpinner.setFocusableInTouchMode(true);
        }
        else {
            populateEventType();
            spinnerEventtype.setVisibility(View.VISIBLE);
            spinnerSubEvent.setVisibility(View.VISIBLE);
        }

        CommonMethods.populateNavigationDrawer(CitizenUploadActivity.this, mDrawerLayout, mDrawerList, actionBarDrawerToggle, getApplicationContext());
        spinnerEventtype.setFocusableInTouchMode(true);
        stateSpinner.setFocusableInTouchMode(true);
        stateSpinner.setFocusableInTouchMode(false);
        districtSpinner.setFocusableInTouchMode(false);
        blockSpinner.setFocusableInTouchMode(false);
        compaigneventSpinner.setFocusableInTouchMode(false);
        panchayatSpinner.setFocusableInTouchMode(false);
        schemeSpinner.setFocusableInTouchMode(false);
//        workSpinner.setFocusableInTouchMode(false);
//        populateStateSpinner();
        uploadButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (!CommonMethods.isGPSEnabled(CitizenUploadActivity.this)) {
                    CommonMethods.OnGPS(CitizenUploadActivity.this);
                } else {
                    upload();
                }
            }
        });
        InputMethodManager imm = (InputMethodManager) getSystemService(Activity.INPUT_METHOD_SERVICE);
//Hide:
        imm.toggleSoftInput(InputMethodManager.HIDE_IMPLICIT_ONLY, 0);


    }

    //    @Override
//    protected void onResume() {
//        super.onResume();
//    }
    @Override
    protected void onResume() {
        super.onResume();
    }

//    Working Function
    private void populateEventType() {
        eventtypeArrayList.clear();
        eventtypeid.clear();
        spinnerEventtype.setFocusableInTouchMode(true);
        try {
            eventJsonArray = new JSONArray(CommonMethods.loadJSONFromAsset(getApplicationContext(), "event_type.json"));
            for (int i = 0; i < eventJsonArray.length(); i++) {
                JSONObject jsonObject = eventJsonArray.getJSONObject(i);

                if (GramSwarajAbhiyan.getPreferenceManager().getLocale().equals("hi")) {
                    eventtypeArrayList.add(jsonObject.getString("Event_Type_Hindi"));
                } else {
                    eventtypeArrayList.add(jsonObject.getString("Event_Type"));
                }


            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        Collections.sort(eventtypeArrayList, new Comparator<String>() {
            @Override
            public int compare(String s1, String s2) {
                return s1.compareToIgnoreCase(s2);
            }
        });
        ArrayAdapter<String> eventType = new ArrayAdapter<String>(this, R.layout.spinner_textview, eventtypeArrayList);
        spinnerEventtype.setAdapter(eventType);
        spinnerEventtype.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
               clear(0);
//                currentLocationFlag = false;
                EventName = spinnerEventtype.getText().toString();
                stateSpinner.setFocusableInTouchMode(true);
                array_wkSpinner2.clear();
                spinnerSubEvent.setText("");
                subeventName="";
                subeventCode="";
//                clear(1);





                for (int i = 0; i < eventJsonArray.length(); i++) {
                    try {
                        JSONObject jsonObject = eventJsonArray.getJSONObject(i);



                        if (jsonObject.get("Event_Type").equals(EventName)
                                || jsonObject.get("Event_Type_Hindi").equals(EventName)) {
                            EventCode = jsonObject.getString("Event_Code");
//                            if (EventCode != null){
                            if (EventCode.equals("null")){
                                EventCode="";
                            }
                             GramSwarajAbhiyan.getPreferenceManager().setEventType(EventCode);

                            if (EventCode.equals("1")) {
                                clear(0);
                                stateSpinner.setText("");
                                stateSpinner.setVisibility(View.GONE);
                                districtSpinner.setVisibility(View.GONE);
                                blockSpinner.setVisibility(View.GONE);
                                array_wkSpinner.clear();
//                                stateArrayList.clear();
                                schemeArrayList.clear();
                                compaigneventArrayList.clear();
                                districtArrayList.clear();
                                blockArrayList.clear();
                                eventArrayList.clear();
//                                stateArrayList.clear();
                                compaigneventSpinner.setText("");
                                populateScheme();
//                                populateStateSpinner();
                            }
                            else if (EventCode.equals("2")){
                                clear(0);
                                populateStateSpinner();
                                stateSpinner.setText("");

                                stateSpinner.setVisibility(View.VISIBLE);
                                districtSpinner.setVisibility(View.VISIBLE);
                                blockSpinner.setVisibility(View.VISIBLE);
                                stateName = stateSpinner.getText().toString();
                                array_wkSpinner.clear();
//                                stateArrayList.clear();
                                schemeArrayList.clear();
                                compaigneventArrayList.clear();
                                districtArrayList.clear();
                                blockArrayList.clear();
                                eventArrayList.clear();
//                                stateArrayList.clear();
                                districtLGDCode = "";
                                stateLGDCode="";
                                districtName = "";
                                schemeCode = "";
                                schemeName = "";

                                compaigneventName = "";
                                compaigneventCode = "";
                                compaigneventSpinner.setText("");










                            }
                            else {

                            }
                        }
                    } catch (Exception e) {

                        e.printStackTrace();
                    }
                }


            }
        });
    }
//  Working State Function
    private void populateStateSpinner(){
        stateArrayList.clear();
        stateSpinner.setFocusableInTouchMode(true);
        ArrayAdapter<String> stateAdapter = new ArrayAdapter<String>(this, R.layout.spinner_textview, stateArrayList);
        try {
            stateJsonArray = new JSONArray(CommonMethods.loadJSONFromAsset(CitizenUploadActivity.this, "StatesUpdate.json"));
            stateSpinner.setAdapter(stateAdapter);
            for (int i = 0; i < stateJsonArray.length(); i++) {
                JSONObject jsonObject = stateJsonArray.getJSONObject(i);





//                if (appSharedPreference.getuserlevel().equals("ST")||
//                        appSharedPreference.getuserlevel().equals("block")||appSharedPreference.getuserlevel().equals("DPC")){

                    if (LGD_State_Code.equals(jsonObject.getString("LGD_State_Code"))){
                        stateArrayList.add(jsonObject.getString("State_Name"));
//                        stateSpinner.setFocusableInTouchMode(false);
                    }else if (LGD_State_Code.equals("")){
//                        stateSpinner.setFocusableInTouchMode(false);

                        stateArrayList.add(jsonObject.getString("State_Name"));
                    }
//                }else {
//                    stateArrayList.add(jsonObject.getString("State_Name"));
//                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        Collections.sort(stateArrayList, new Comparator<String>() {
            @Override
            public int compare(String s1, String s2) {
                return s1.compareToIgnoreCase(s2);
            }
        });


        stateSpinner.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                clear(1);

                schemeArrayList.clear();
                stateName = stateSpinner.getText().toString();
                schemeCode = "";
                schemeName = "";
                compaigneventArrayList.clear();
                compaigneventName = "";
                compaigneventCode = "";
                compaigneventSpinner.setText("");

                array_wkSpinner2.clear();
                spinnerSubEvent.setText("");
                subeventName="";
                subeventCode="";
                stateSpinner.setFocusableInTouchMode(true);







//                populateDistrict(stateLGDCode);

                for (int i = 0; i < stateJsonArray.length(); i++) {
                    try {
                        JSONObject jsonObject = stateJsonArray.getJSONObject(i);
                        if (stateName.equals(jsonObject.get("State_Name"))) {
                            stateLGDCode = jsonObject.getString("LGD_State_Code");
                            districtIdList.clear();
                            populateDistrict(stateLGDCode);
                            GramSwarajAbhiyan.getPreferenceManager().setSte(stateLGDCode);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        });
    }
//  Working Districts Function
    public void populateDistrict(String stateId)
    {

        districtSpinner.setFocusableInTouchMode(true);
        districtArrayList1.clear();
        try {
            try {
                if (LGD_District_Code!=null){
//                if (LGD_District_Code.equals("")){
                    districtJsonArray = new JSONArray(CommonMethods.loadJSONFromAsset(getApplicationContext(), "DistrictsUpdate6.json"));
                }else {

                    JSONArray jsonArray = new JSONArray(LGD_District_Code);
                    districtJsonArray = jsonArray;
                }

                for (int i = 0; i < districtJsonArray.length(); i++) {
                    JSONObject jsonObject = districtJsonArray.getJSONObject(i);
                    HashMap<String, String> hashMap = new HashMap<>();
                    HashMap<String, String> code_hashMap = new HashMap<>();
                    hashMap.put("District_Name", jsonObject.getString("District_Name"));
                    code_hashMap.put("LGD_District_Code", jsonObject.getString("LGD_District_Code"));


                    if(LGD_District_Code.equals("")||LGD_District_Code.equals("0")) {
                        if (jsonObject.getString("LGD_State_Code").equals(stateId)) {
                            districtArrayList1.add(hashMap);
                            districtCodeArrayList.add(code_hashMap);

                        }
                    }
                    if(LGD_District_Code!=null){
                        if(LGD_District_Code.equals(jsonObject.getString("LGD_District_Code")))  {
                            districtArrayList1.add(hashMap);
                            districtCodeArrayList.add(code_hashMap);
                        }
                    }else  if (jsonObject.getString("LGD_State_Code").equals(stateId)){
                        districtArrayList1.add(hashMap);
                        districtCodeArrayList.add(code_hashMap);

                    }
                }

            } catch (Exception e) {
                e.printStackTrace();
            }

            DistrictAdapter districtAdapter = new DistrictAdapter(getApplicationContext(), districtArrayList1);
            districtSpinner.setAdapter(districtAdapter);
            districtSpinner.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                @Override
                public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                    HashMap<String, String> nameHashMap = (HashMap<String, String>) adapterView.getItemAtPosition(i);
                    clear(2);
                    districtName= nameHashMap.get("District_Name");
                    HashMap<String, String> codeHashMap  =  districtCodeArrayList.get(i);
                    districtLGDCode = codeHashMap.get("LGD_District_Code");

                    districtSpinner.setText(districtName);
//                    populateBlock(districtLGDCode);

                    populateBlock(districtLGDCode,"",stateLGDCode);


//                    populateBlock(districtCode,"",stateCode);
                }
            });
            Collections.sort(districtArrayList, new Comparator<String>() {
                @Override
                public int compare(String s1, String s2) {
                    return s1.compareToIgnoreCase(s2);
                }
            });

            /*ArrayAdapter<String> districtAdapter = new ArrayAdapter<String>(this, R.layout.spinner_textview, districtArrayList);
            districtSpinner.setAdapter(districtAdapter);
            districtSpinner.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                @Override
                public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                     clear(2);
                    districtName = districtSpinner.getText().toString();

                    for (int i = 0; i < districtJsonArray.length(); i++) {
                        try {
                            JSONObject distJsonObject = districtJsonArray.getJSONObject(i);
                            if (districtName.equals(distJsonObject.getString("District_Name"))) {
                                districtCode = distJsonObject.getString("LGD_District_Code");
                                populateBlock(distJsonObject.getString("LGD_District_Code"),appSharedPreference.getAssignBlockCode(),distJsonObject.getString("LGD_State_Code"));
                                return;
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }
            });*/
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
//   Working Block Function
    private void populateBlock(String districtId, String block_id,String state_id) {
        blockSpinner.setFocusableInTouchMode(true);
        blockArrayList1.clear();
        try {

            //dfsadf
//            if (LGD_Block_Code.equals("")){
            if (LGD_Block_Code!=null){
                blockJsonArray = new JSONArray(CommonMethods.loadJSONFromAsset(getApplicationContext(), "Blocks.json"));
            }else {
                JSONArray jsonArray = new JSONArray(LGD_Block_Code);
                blockJsonArray = jsonArray;
            }

            for (int i = 0; i < blockJsonArray.length(); i++)
            {
                JSONObject jsonObject = blockJsonArray.getJSONObject(i);
                HashMap<String, String> hashMap = new HashMap<>();
                HashMap<String, String> code_hashMap = new HashMap<>();
                hashMap.put("LGD_State_Code", jsonObject.getString("LGD_State_Code"));
                hashMap.put("LGD_District_Code", jsonObject.getString("LGD_District_Code"));
                hashMap.put("Block_Name", jsonObject.getString("Block_Name"));
                code_hashMap.put("LGD_Block_Code", jsonObject.getString("LGD_Block_Code"));



                if(LGD_Block_Code.equals("")||LGD_Block_Code.equals("0")) {
                    if (districtId.equals(jsonObject.getString("LGD_District_Code"))&& state_id.equals(jsonObject.getString("LGD_State_Code"))) {
                        blockArrayList1.add(hashMap);
                        blockCodeArrayList1.add(code_hashMap);
                    }
                }
                if(LGD_Block_Code!=null){
                    if(LGD_Block_Code.equals(jsonObject.getString("LGD_Block_Code")))  {
                        blockArrayList1.add(hashMap);
                        blockCodeArrayList1.add(code_hashMap);
                    }
                }else if (districtId.equals(jsonObject.getString("LGD_District_Code"))&& state_id.equals(jsonObject.getString("LGD_State_Code"))) {
                    blockArrayList1.add(hashMap);
                }

            }
            Collections.sort(blockArrayList, new Comparator<String>() {
                @Override
                public int compare(String s1, String s2) {
                    return s1.compareToIgnoreCase(s2);
                }
            });

            BlockAdapter blockAdapter = new BlockAdapter(getApplicationContext(), blockArrayList1);
            blockSpinner.setAdapter(blockAdapter);
            blockSpinner.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                @Override
                public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                    HashMap<String, String> nameHashMap = (HashMap<String, String>) adapterView.getItemAtPosition(i);
                    clear(3);
                    blockName= nameHashMap.get("Block_Name");
                    HashMap<String, String> codeHashMap  =  blockCodeArrayList1.get(i);
                    blockLGDCode = codeHashMap.get("LGD_Block_Code");
                    blockSpinner.setText(blockName);
                    populateScheme();

                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
//  Working Scheme Function
    private void populateScheme() {

        schemeArrayList.clear();
//        stateSpinner.setFocusableInTouchMode(true);
        try {
            schemeJsonArrays = new JSONArray(CommonMethods.loadJSONFromAsset(getApplicationContext(), "campaigns.json"));
            for (int i = 0; i < schemeJsonArrays.length(); i++) {
                JSONObject jsonObject = schemeJsonArrays.getJSONObject(i);
                schemeArrayList.add(jsonObject.getString("CAMPAIGNS_Description"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        Collections.sort(schemeArrayList, new Comparator<String>() {
            @Override
            public int compare(String s1, String s2) {
                return s1.compareToIgnoreCase(s2);
            }
        });
        ArrayAdapter<String> campaigns = new ArrayAdapter<String>(this, R.layout.spinner_textview, schemeArrayList);
        schemeSpinner.setAdapter(campaigns);
        schemeSpinner.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
//                currentLocationFlag = false;
                clear(4);
                array_wkSpinner2.clear();
                spinnerSubEvent.setText("");
                subeventName="";
                subeventCode="";

                schemeName = schemeSpinner.getText().toString();
                for (int i = 0; i < schemeJsonArrays.length(); i++) {
                    try {
                        JSONObject jsonObject = schemeJsonArrays.getJSONObject(i);
                        if (jsonObject.get("CAMPAIGNS_Description").equals(schemeName)) {
                            schemeCode = jsonObject.getString("CAMPAIGNS_Code");
                              GramSwarajAbhiyan.getPreferenceManager().setCompaigningCode(schemeCode);
                        }
                    } catch (Exception e) {

                        e.printStackTrace();
                    }

                }
                populateCompaignevent2(schemeCode);
            }
        });

    }
// Working Compaign Function
    private void populateCompaignevent2(String CAMPAIGNS_Code)
    {
        array_wkSpinner.clear();
        String locale = GramSwarajAbhiyan.getPreferenceManager().getLocale();

        String title = TextUtils.equals(locale, "en") ? "Loading Data" : "डेटा लोड हो रहा है";

        kProgressHUD = KProgressHUD.create(CitizenUploadActivity.this);
        kProgressHUD.setStyle(KProgressHUD.Style.SPIN_INDETERMINATE)
                .setDetailsLabel(title)
                .setCancellable(false)
                .setAnimationSpeed(2)
                .setDimAmount(0.5f)
                .show();
        String campcode = CAMPAIGNS_Code;
        compaigneventSpinner.setFocusableInTouchMode(true);
        compaigneventArrayList.clear();
        JSONObject jsonObject = new JSONObject();

        WebServiceCall2.getWebServiceCallInstance(APP_URL + Get_Event).post(campcode, getApplicationContext()).executeAsync(new WebServiceCall2.WebServiceCallBackHandler() {
            @Override
            public void onServiceCallSucceed(String serviceName, String response) {
                kProgressHUD.dismiss();
                try {
                    JSONArray jsonArray = new JSONObject(response).getJSONArray("result");
                    for (int i = 0; i < jsonArray.length(); i++) {
                        JSONObject jsonObject = jsonArray.getJSONObject(i);
                        String[] values = new String[jsonArray.length()];
                        textars = new String[jsonArray.length()];

//                        String text = jso.getString("text");
                        String EventName = jsonObject.getString("EventName");
                        values[i] = EventName;
                        String Event_ID = jsonObject.getString("Event_ID");
                        values[i] = Event_ID;
                        SpinnerData spinnerData = new SpinnerData(Event_ID, Event_ID);
                        spinnerData.setText(EventName);
                        spinnerData.setValues(Event_ID);
                        array_wkSpinner.add(spinnerData);
                    }
                    ArrayAdapter<SpinnerData> event = new ArrayAdapter<SpinnerData>(getApplication(), android.R.layout.simple_spinner_item, array_wkSpinner);
                    event.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                    compaigneventSpinner.setAdapter(event);
                    compaigneventSpinner.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                        @Override
                        public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                            clear(5);
                            compaigneventName = array_wkSpinner.get(position).getText();
                            compaigneventCode = array_wkSpinner.get(position).getValues();
                            spinnerSubEvent.setText("");
                            array_wkSpinner2.clear();
                            subeventName="";
                            subeventCode="";
//                            populateSubevent(compaigneventCode);

                            if (logintype.equals("o")){

                            populateSubevent(EventCode,stateLGDCode,schemeCode,compaigneventCode);
                            }
//                            setcampcode
                            GramSwarajAbhiyan.getPreferenceManager().setcampcode(compaigneventCode);


//                            EventCode,stateLGDCode,,compaigneventCode
//                            EventCode,schemeCode,stateLGDCode,compaigneventCode





                        }
                    });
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
                if (message.equals("Please update your application from Store")) {
                    new SweetAlertDialog(CitizenUploadActivity.this, SweetAlertDialog.WARNING_TYPE)
                            .setTitleText(mContext.getResources().getString(R.string.error))
//                    .setContentText(getString(R.string.logout) + "\n" +getString(R.string.syn_data_erased))
                            .setContentText(message)

                            .setConfirmText(mContext.getResources().getString(R.string.ok))
                            .setConfirmClickListener(new SweetAlertDialog.OnSweetClickListener() {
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
                    new SweetAlertDialog(CitizenUploadActivity.this, SweetAlertDialog.WARNING_TYPE)
                            .setTitleText(mContext.getResources().getString(R.string.error))
//                    .setContentText(getString(R.string.logout) + "\n" +getString(R.string.syn_data_erased))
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

            }

            public void onServiceCallFailed(String serviceName, Exception e) {
                kProgressHUD.dismiss();
                new SweetAlertDialog(CitizenUploadActivity.this, SweetAlertDialog.WARNING_TYPE)
                        .setTitleText(mContext.getResources().getString(R.string.error))
                        .setConfirmText(mContext.getResources().getString(R.string.ok))
                        .setConfirmClickListener(new SweetAlertDialog.OnSweetClickListener() {
                            @Override
                            public void onClick(SweetAlertDialog sDialog) {
                                sDialog.dismissWithAnimation();
                            }
                        })
                        .show();
            }
        }, "panchayat");


    }
//    Working SubEvent Function
    private void populateSubevent(String EventCode,String stateLGDCode,String schemeCode,String compaigneventCode){
        array_wkSpinner2.clear();
        String locale = GramSwarajAbhiyan.getPreferenceManager().getLocale();

        String title = TextUtils.equals(locale, "en") ? "Loading Data" : "डेटा लोड हो रहा है";

        kProgressHUD = KProgressHUD.create(CitizenUploadActivity.this);
        kProgressHUD.setStyle(KProgressHUD.Style.SPIN_INDETERMINATE)
                .setDetailsLabel(title)
                .setCancellable(false)
                .setAnimationSpeed(2)
                .setDimAmount(0.5f)
                .show();
        String eventCode = compaigneventCode;
        spinnerSubEvent.setFocusableInTouchMode(true);
//        compaigneventArrayList.clear();


        try {
            JSONObject jsonObject = new JSONObject();
            jsonObject.put("EventCode",EventCode);
            jsonObject.put("stateLGDCode",stateLGDCode);
            jsonObject.put("schemeCode",schemeCode);
            jsonObject.put("compaigneventCode",compaigneventCode);



//        WebServiceCall3.getWebServiceCallInstance(APP_URL + Get_SubEvent).post(compaigneventCode,getApplicationContext()).executeAsync(new WebServiceCall3.WebServiceCallBackHandler() {
            WebServiceCall3.getWebServiceCallInstance(APP_URL + Get_SubEvent)
                    .post4(EventCode,stateLGDCode,schemeCode,compaigneventCode, getApplicationContext()).executeAsync(new WebServiceCall3.WebServiceCallBackHandler() {
            @Override
            public void onServiceCallSucceed(String serviceName, String response) {
                kProgressHUD.dismiss();
                try {
                    JSONArray jsonArray = new JSONObject(response).getJSONArray("result");
                    for (int i = 0; i < jsonArray.length(); i++) {
                        JSONObject jsonObject = jsonArray.getJSONObject(i);
                        String[] values = new String[jsonArray.length()];
                        textars = new String[jsonArray.length()];

//                        String text = jso.getString("text");
                        String EventName = jsonObject.getString("SubeventID");
                        values[i] = EventName;
                        String Event_ID = jsonObject.getString("Id");
                        values[i] = Event_ID;
                        SpinnerData spinnerData = new SpinnerData(Event_ID, Event_ID);
                        spinnerData.setText(EventName);
                        spinnerData.setValues(Event_ID);
                        array_wkSpinner2.add(spinnerData);
                    }
                    ArrayAdapter<SpinnerData> subevent = new ArrayAdapter<SpinnerData>(getApplication(), android.R.layout.simple_spinner_item, array_wkSpinner2);
                    subevent.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                    spinnerSubEvent.setAdapter(subevent);
                    spinnerSubEvent.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                        @Override
                        public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                            clear(6);
                            subeventName = array_wkSpinner2.get(position).getText();
                            subeventCode = array_wkSpinner2.get(position).getValues();

                        }
                    });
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
                String locale = GramSwarajAbhiyan.getPreferenceManager().getLocale();

                String ply = TextUtils.equals(locale, "en") ? "Please update your application from Store" : "कृपया प्ले स्टोर से अपना एप्लिकेशन अपडेट करें";
                String title = TextUtils.equals(locale, "en") ? "* If Sub-Event Dropdown List is Empty; Create Event Details for Selected Event Location !!" : "* यदि उप-इवेंट ड्रॉपडाउन सूची खाली है; चयनित इवेंट स्थान के लिए इवेंट विवरण बनाएं !!";


                if (message.equals("Please update your application from Store")) {
                    new SweetAlertDialog(CitizenUploadActivity.this, SweetAlertDialog.WARNING_TYPE)
                            .setTitleText(mContext.getResources().getString(R.string.error))
//                    .setContentText(getString(R.string.logout) + "\n" +getString(R.string.syn_data_erased))
                            .setContentText(ply)

                            .setConfirmText(mContext.getResources().getString(R.string.ok))
                            .setConfirmClickListener(new SweetAlertDialog.OnSweetClickListener() {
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


                    new SweetAlertDialog(CitizenUploadActivity.this, SweetAlertDialog.WARNING_TYPE)
                            .setTitleText(mContext.getResources().getString(R.string.error))
//                    .setContentText(getString(R.string.logout) + "\n" +getString(R.string.syn_data_erased))
                            .setContentText(title)

                            .setConfirmText(mContext.getResources().getString(R.string.ok))
                            .setConfirmClickListener(new SweetAlertDialog.OnSweetClickListener() {
                                @Override
                                public void onClick(SweetAlertDialog sDialog) {
                                    spinnerSubEvent.setFocusableInTouchMode(false);
//                                    spinnerSubEvent.setText("");
//                                    array_wkSpinner2.clear();
//                                    subeventName="";
//                                    subeventCode="";
//                                    populateSubevent(compaigneventCode);
                                    sDialog.dismissWithAnimation();
//                            finish();
                                }
                            })
                            .show();
                }

            }

            public void onServiceCallFailed(String serviceName, Exception e) {
                kProgressHUD.dismiss();
                new SweetAlertDialog(CitizenUploadActivity.this, SweetAlertDialog.WARNING_TYPE)
                        .setTitleText(mContext.getResources().getString(R.string.error))
                        .setConfirmText(mContext.getResources().getString(R.string.ok))
                        .setConfirmClickListener(new SweetAlertDialog.OnSweetClickListener() {
                            @Override
                            public void onClick(SweetAlertDialog sDialog) {
                                sDialog.dismissWithAnimation();
                            }
                        })
                        .show();
            }
//        }, "panchayat");

        }, "panchayat");


    } catch (Exception e) {
        e.printStackTrace();
    }
    }



    private void clear(int option) {
        ArrayAdapter<String> eventType = new ArrayAdapter<String>(this, R.layout.spinner_textview, eventtypeArrayList);
//        spinnerEventtype.setAdapter(eventType);
        ArrayAdapter<String> stateAdapter = new ArrayAdapter<String>(this, R.layout.spinner_textview, stateArrayList);

        DistrictAdapter districtAdapter = new DistrictAdapter(getApplicationContext(), districtArrayList1);
//        districtSpinner.setAdapter(districtAdapter);
        BlockAdapter blockAdapter = new BlockAdapter(getApplicationContext(), blockArrayList1);
//        blockSpinner.setAdapter(blockAdapter);
        ArrayAdapter<String> campaigns = new ArrayAdapter<String>(this, R.layout.spinner_textview, schemeArrayList);
//        schemeSpinner.setAdapter(campaigns);
        ArrayAdapter<SpinnerData> event = new ArrayAdapter<SpinnerData>(getApplication(), android.R.layout.simple_spinner_item, array_wkSpinner);
//        compaigneventSpinner.setAdapter(event);
        ArrayAdapter<SpinnerData> subevent = new ArrayAdapter<SpinnerData>(getApplication(), android.R.layout.simple_spinner_item, array_wkSpinner2);
//        spinnerSubEvent.setAdapter(subevent);



       switch (option) {

           case 0:
               array_wkSpinner2.clear();
               spinnerSubEvent.setText("");
               subeventName="";
               subeventCode="";
               stateSpinner.setAdapter(stateAdapter);
               districtSpinner.setAdapter(districtAdapter);
               blockSpinner.setAdapter(blockAdapter);
               schemeSpinner.setAdapter(campaigns);
               compaigneventSpinner.setAdapter(event);
               spinnerSubEvent.setAdapter(subevent);
               schemeArrayList.clear();
               compaigneventArrayList.clear();
               compaigneventName = "";
               compaigneventCode = "";
               compaigneventSpinner.setText("");
               schemeSpinner.setText("");
               districtName = "";
               districtCode = "";
               districtIdList.clear();

               districtSpinner.setFocusableInTouchMode(false);
               districtSpinner.setText("");
               districtSpinner.setAdapter(districtAdapter);
               blockName = "";
               blockCode = "";
               blockArrayList.clear();
               blockIdList.clear();
               blockSpinner.setFocusableInTouchMode(false);
               blockSpinner.setText("");
               blockSpinner.setAdapter(blockAdapter);
               panchayatName = "";
               panchayatCode = "";
               panchayatArrayList.clear();
               panchayatSpinner.setFocusableInTouchMode(false);
               panchayatSpinner.setText("");
               stateSpinner.setFocusableInTouchMode(true);

               stateName = stateSpinner.getText().toString();
               array_wkSpinner.clear();
               stateArrayList.clear();
               schemeArrayList.clear();
               compaigneventArrayList.clear();
               districtArrayList.clear();
               blockArrayList.clear();
               eventArrayList.clear();
               stateArrayList.clear();
               districtLGDCode = "";
               stateLGDCode="";
               districtName = "";
               schemeCode = "";
               schemeName = "";

               array_wkSpinner.clear();
               stateArrayList.clear();
               schemeArrayList.clear();
               compaigneventArrayList.clear();
               districtArrayList.clear();
               blockArrayList.clear();
               eventArrayList.clear();
               stateArrayList.clear();
               compaigneventSpinner.setText("");






               stateName = stateSpinner.getText().toString();
               schemeCode = "";
               schemeName = "";
               compaigneventArrayList.clear();
               compaigneventName = "";
               compaigneventCode = "";
               compaigneventSpinner.setText("");

               array_wkSpinner2.clear();
               spinnerSubEvent.setText("");
               subeventName="";
               subeventCode="";




            case 1:
                array_wkSpinner2.clear();
                spinnerSubEvent.setText("");
                subeventName="";
                subeventCode="";
                stateSpinner.setAdapter(stateAdapter);
                districtSpinner.setAdapter(districtAdapter);
                blockSpinner.setAdapter(blockAdapter);
                schemeSpinner.setAdapter(campaigns);
                compaigneventSpinner.setAdapter(event);
                spinnerSubEvent.setAdapter(subevent);
                schemeArrayList.clear();
                compaigneventArrayList.clear();
                compaigneventName = "";
                compaigneventCode = "";
                compaigneventSpinner.setText("");
                schemeSpinner.setText("");
                districtName = "";
                districtCode = "";
                districtIdList.clear();

                districtSpinner.setFocusableInTouchMode(false);
                districtSpinner.setText("");
                districtSpinner.setAdapter(districtAdapter);
                blockName = "";
                blockCode = "";
                blockArrayList.clear();
                blockIdList.clear();
                blockSpinner.setFocusableInTouchMode(false);
                blockSpinner.setText("");
                blockSpinner.setAdapter(blockAdapter);
                panchayatName = "";
                panchayatCode = "";
                panchayatArrayList.clear();
                panchayatSpinner.setFocusableInTouchMode(false);
                panchayatSpinner.setText("");
                stateSpinner.setFocusableInTouchMode(true);

                stateName = stateSpinner.getText().toString();
                array_wkSpinner.clear();
                stateArrayList.clear();
                schemeArrayList.clear();
                compaigneventArrayList.clear();
                districtArrayList.clear();
                blockArrayList.clear();
                eventArrayList.clear();
                stateArrayList.clear();
                districtLGDCode = "";
                stateLGDCode="";
                districtName = "";
                schemeCode = "";
                schemeName = "";

                array_wkSpinner.clear();
                stateArrayList.clear();
                schemeArrayList.clear();
                compaigneventArrayList.clear();
                districtArrayList.clear();
                blockArrayList.clear();
                eventArrayList.clear();
                stateArrayList.clear();
                compaigneventSpinner.setText("");







                schemeArrayList.clear();
                stateName = stateSpinner.getText().toString();
                schemeCode = "";
                schemeName = "";
                compaigneventArrayList.clear();
                compaigneventName = "";
                compaigneventCode = "";
                compaigneventSpinner.setText("");

                array_wkSpinner2.clear();
                spinnerSubEvent.setText("");
                subeventName="";
                subeventCode="";
            case 2:








                array_wkSpinner2.clear();
                spinnerSubEvent.setText("");
                subeventName="";
                subeventCode="";






                districtName = "";
                districtCode = "";
                districtLGDCode="";
                districtSpinner.setFocusableInTouchMode(false);
                districtSpinner.setText("");
                districtSpinner.setAdapter(districtAdapter);
                schemeArrayList.clear();
                schemeSpinner.setAdapter(campaigns);
                schemeSpinner.setText("");

                blockName = "";
                blockCode = "";
                blockArrayList.clear();
                blockIdList.clear();
                blockSpinner.setFocusableInTouchMode(false);
                blockSpinner.setText("");
                blockSpinner.setAdapter(blockAdapter);
                blockSpinner.setText("");
                blockSpinner.setAdapter(blockAdapter);
                blockLGDCode = "";
                blockName = "";
                panchayatName = "";
                panchayatCode = "";
                panchayatArrayList.clear();
                panchayatSpinner.setFocusableInTouchMode(false);
                panchayatSpinner.setText("");
//                panchayatSpinner.setAdapter(panchayatAdapter);

            case 3:
                blockName = "";
                blockCode = "";
                blockArrayList.clear();
                blockIdList.clear();
                blockSpinner.setFocusableInTouchMode(false);
                blockSpinner.setText("");
                blockSpinner.setAdapter(blockAdapter);
                schemeArrayList.clear();
                schemeSpinner.setAdapter(campaigns);
                compaigneventSpinner.setText("");
                schemeSpinner.setText("");
                blockLGDCode = "";
                schemeCode = "";
                panchayatName = "";
                panchayatCode = "";
                panchayatArrayList.clear();
                panchayatSpinner.setFocusableInTouchMode(false);
                panchayatSpinner.setText("");

            case 4:
                compaigneventArrayList.clear();
                compaigneventName = "";
                compaigneventCode = "";
                compaigneventSpinner.setText("");
                stateSpinner.setFocusableInTouchMode(false);
                districtSpinner.setFocusableInTouchMode(false);

                panchayatName = "";
                panchayatCode = "";
                panchayatArrayList.clear();
                panchayatSpinner.setFocusableInTouchMode(true);
                panchayatSpinner.setText("");

            case 5:
//                compaigneventSpinner.setAdapter(compaigneventAdapter);
                compaigneventArrayList.clear();
                compaigneventName = "";
                compaigneventCode = "";


        }


    }


    private void upload() {

        imageVideoRepo.deleteAllImages();
        workName = autoCompleteTextView.getText().toString();
        if (logintype.equals("c")|| EventCode != null && !EventCode.isEmpty() && !EventCode.equals("null")) {
              if (EventCode.equals("1")||stateLGDCode != null && !stateLGDCode.isEmpty() && !stateLGDCode.equals("null")) {
            if (EventCode.equals("1")||districtLGDCode != null && !districtLGDCode.isEmpty() && !districtLGDCode.equals("null")) {
                if (EventCode.equals("1")||blockLGDCode != null && !blockLGDCode.isEmpty() && !blockLGDCode.equals("null")) {
//                    if (logintype.equals("c") || schemeCode != null && !schemeCode.isEmpty() && !schemeCode.equals("null")) {
                    if (schemeCode != null && !schemeCode.isEmpty() && !schemeCode.equals("null")) {
//                        if (logintype.equals("c") || compaigneventCode != null && !compaigneventCode.isEmpty() && !compaigneventCode.equals("null")) {
                        if ( compaigneventCode != null && !compaigneventCode.isEmpty() && !compaigneventCode.equals("null")) {
                        if ( logintype.equals("c")||subeventCode != null && !subeventCode.isEmpty() && !subeventCode.equals("null")) {


                            Intent intent = new Intent(getApplicationContext(), Upload.class);
                            intent.putExtra("stateLGDCode", stateLGDCode);
                            intent.putExtra("districtLGDCode", districtLGDCode);
                            intent.putExtra("schemeCode", schemeCode);
                            intent.putExtra("stateName", stateName);
                            intent.putExtra("districtName", districtName);
                            intent.putExtra("schemeName", schemeName);
                            intent.putExtra("blockLGDCode", blockLGDCode);
                            intent.putExtra("blockName", blockName);
                            intent.putExtra("compaigneventCode", compaigneventCode);
                            intent.putExtra("subeventName", subeventName);
                            intent.putExtra("subeventCode", subeventCode);
                            intent.putExtra("subeventName", subeventName);
                            intent.putExtra("subeventCode", subeventCode);
                            startActivity(intent);
                        } else {
                            String locale = GramSwarajAbhiyan.getPreferenceManager().getLocale();
                            String error = TextUtils.equals(locale, "en") ? "Error" : "त्रुटि",
                                    select_event = TextUtils.equals(locale, "en") ? "Please Select Sub Event*" : "कृपया उप इवेंट चुनें*",
                                    ok = TextUtils.equals(locale, "en") ? "OK" : "ठीक";

                            new SweetAlertDialog(CitizenUploadActivity.this, SweetAlertDialog.WARNING_TYPE)
                                    .setTitleText(error)
//                    .setContentText(getString(R.string.logout) + "\n" +getString(R.string.syn_data_erased))
                                    .setContentText(select_event)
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


                        } else {
                            String locale = GramSwarajAbhiyan.getPreferenceManager().getLocale();
                            String error = TextUtils.equals(locale, "en") ? "Error" : "त्रुटि",
                                    select_event = TextUtils.equals(locale, "en") ? "Please Select Event*" : "कृपया ईवेंट चुने*",
                                    ok = TextUtils.equals(locale, "en") ? "OK" : "ठीक";

                            new SweetAlertDialog(CitizenUploadActivity.this, SweetAlertDialog.WARNING_TYPE)
                                    .setTitleText(error)
//                    .setContentText(getString(R.string.logout) + "\n" +getString(R.string.syn_data_erased))
                                    .setContentText(select_event)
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

                    } else {

                        String locale = GramSwarajAbhiyan.getPreferenceManager().getLocale();
                        String error = TextUtils.equals(locale, "en") ? "Error" : "त्रुटि",
                                select_comaingn = TextUtils.equals(locale, "en") ? "Please Select Campaign*" : "कृपया कैंपेन चुनें*",
                                ok = TextUtils.equals(locale, "en") ? "OK" : "ठीक";

                        new SweetAlertDialog(CitizenUploadActivity.this, SweetAlertDialog.WARNING_TYPE)
                                .setTitleText(error)
//                    .setContentText(mContext.getResources().getString(R.string.logout) + "\n" +mContext.getResources().getString(R.string.syn_data_erased))
                                .setContentText(select_comaingn)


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

                } else {
                    String locale = GramSwarajAbhiyan.getPreferenceManager().getLocale();
                    String error = TextUtils.equals(locale, "en") ? "Error" : "त्रुटि",
                            select_block = TextUtils.equals(locale, "en") ? "Please Select Block*" : "कृपया ब्लॉक चुनें*",
                            ok = TextUtils.equals(locale, "en") ? "OK" : "ठीक";
                    new SweetAlertDialog(CitizenUploadActivity.this, SweetAlertDialog.WARNING_TYPE)
                            .setTitleText(error)
//                    .setContentText(mContext.getResources().getString(R.string.logout) + "\n" +mContext.getResources().getString(R.string.syn_data_erased))
                            .setContentText(select_block)
                            .setConfirmText(ok)
                            .setConfirmClickListener(new SweetAlertDialog.OnSweetClickListener() {
                                @Override
                                public void onClick(SweetAlertDialog sDialog) {
                                    sDialog.dismissWithAnimation();
//                                finish();
                                }
                            })
                            .show();


                }

            }
            else {
                String locale = GramSwarajAbhiyan.getPreferenceManager().getLocale();
                String error = TextUtils.equals(locale, "en") ? "Error" : "त्रुटि",
                        select_district = TextUtils.equals(locale, "en") ? "Please Select District*" : "कृपया जिला चुनें*",
                        ok = TextUtils.equals(locale, "en") ? "OK" : "ठीक";

                new SweetAlertDialog(CitizenUploadActivity.this, SweetAlertDialog.WARNING_TYPE)
                        .setTitleText(error)
//                    .setContentText(mContext.getResources().getString(R.string.logout) + "\n" +mContext.getResources().getString(R.string.syn_data_erased))
                        .setContentText(select_district)
                        .setConfirmText(ok)
                        .setConfirmClickListener(new SweetAlertDialog.OnSweetClickListener() {
                            @Override
                            public void onClick(SweetAlertDialog sDialog) {
                                sDialog.dismissWithAnimation();
//                                finish();
                            }
                        })
                        .show();

            }
        }
              else {
            String locale = GramSwarajAbhiyan.getPreferenceManager().getLocale();
            String error = TextUtils.equals(locale, "en") ? "Error" : "त्रुटि",
                    select_state = TextUtils.equals(locale, "en") ? "Please Select State*" : "कृपया राज्य चुनें*",
                    ok = TextUtils.equals(locale, "en") ? "OK" : "ठीक";

            new SweetAlertDialog(CitizenUploadActivity.this, SweetAlertDialog.WARNING_TYPE)
                    .setTitleText(error)
//                    .setContentText(mContext.getResources().getString(R.string.logout) + "\n" +mContext.getResources().getString(R.string.syn_data_erased))
                    .setContentText(select_state)
                    .setConfirmText(ok)
                    .setConfirmClickListener(new SweetAlertDialog.OnSweetClickListener() {
                        @Override
                        public void onClick(SweetAlertDialog sDialog) {
                            sDialog.dismissWithAnimation();
//                            finish();
                        }
                    })
                    .show();

        }
        } else {

            String locale = GramSwarajAbhiyan.getPreferenceManager().getLocale();
            String error = TextUtils.equals(locale, "en") ? "Error" : "त्रुटि",
                    select_event_type = TextUtils.equals(locale, "en") ? "Please Select Event Type*" : "कृपया इवेंट का प्रकार चुनें*",
                    ok = TextUtils.equals(locale, "en") ? "OK" : "ठीक";

            new SweetAlertDialog(CitizenUploadActivity.this, SweetAlertDialog.WARNING_TYPE)
                    .setTitleText(error)
//                    .setContentText(mContext.getResources().getString(R.string.logout) + "\n" +mContext.getResources().getString(R.string.syn_data_erased))
                    .setContentText(select_event_type)
                    .setConfirmText(ok)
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



    @Override
    public void onBackPressed() {
//        super.onBackPressed();
//        if (GramSwarajAbhiyan.getPreferenceManager().getMode().equals("officer")) {


//        {
        String locale = GramSwarajAbhiyan.getPreferenceManager().getLocale();
        String exit = TextUtils.equals(locale, "en") ? "Exit App" : "निकास",
                exit_message = TextUtils.equals(locale, "en") ? "Are you sure you want to close the app?" : "क्या आप वाकई ऐप को बंद करना चाहते हैं?",
                ok = TextUtils.equals(locale, "en") ? "OK" : "ठीक",
                cancel = TextUtils.equals(locale, "en") ? "Cancel" : "रद्द करें";
        new SweetAlertDialog(CitizenUploadActivity.this, SweetAlertDialog.WARNING_TYPE)
                .setTitleText(exit)
//                    .setContentText(mContext.getResources().getString(R.string.logout) + "\n" +mContext.getResources().getString(R.string.syn_data_erased))
                .setContentText(exit_message)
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
                        finish();

                    }
                })
                .show();
    }
}























































