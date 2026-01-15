package rural.samaveshi_vikaas.SharedPreference;

import android.content.Context;
import android.text.TextUtils;

import com.google.gson.Gson;

import rural.samaveshi_vikaas.Login.PinModel;
//Created by Ajit Ranjan on    16/05/2023_time 04:23P
public class GramSwarajPreference extends AbstractPreferenceManager {

    private static final int VERSION = 1;
    private static final String PREF_NAME = "THE GramSwaraj Pref";

    String ACCESS_TOKEN_SHARED_PREFERENCE = "accessTokenSP";
    String CompaigningCodes = "CompaigningCode";
    String EvType = "EvType";
    String ste = "ste";
    String USERNAME_SHARED_PREFERENCE = "usernameSP";
    String EMAIL_SHARED_PREFERENCE = "email";
    String NAME_SHARED_PREFERENCE = "name";
    String MODE_SHARED_PREFERENCE = "modeSP";
    String PIN_SHARED_PREFERENCE = "pinSP";
    String SCHEME_SHARED_PREFERENCE = "schemeSP";
    String EVENT_SHARED_PREFERENCE = "eventSP";


    String SCHEMECODE_SHARED_PREFERENCE = "SchemeCode";
    String Mobile_SHARED_PREFERENCE = "Mobile";
    String Email_SHARED_PREFERENCE = "Email";
    String EventType_SHARED_PREFERENCE = "eventtype";
    String USERLEVEL_SHARED_PREFERENCE = "UserLevel";
    String campcode_SHARED_PREFERENCE = "campcode";
    String LGDSTATECODE_SHARED_PREFERENCE = "LGD_State_Code";




    String STATENAME_SHARED_PREFERENCE = "StateName";
    String LGDDISTRICTCODE_SHARED_PREFERENCE = "LGD_District_Code";
    String DISTRICTNAME_SHARED_PREFERENCE = "DistrictName";
    String LGDBLOCKCODE_SHARED_PREFERENCE = "LGD_Block_Code";
    String BLOCKNAME_SHARED_PREFERENCE = "BlockName";
    String LGDPANCHYATCODE_SHARED_PREFERENCE = "LGD_Panchayat_Code";
    String PANCHYATNAME_SHARED_PREFERENCE = "PanchayatName";
//

    public void setcampcode(String camp) {
        saveString(campcode_SHARED_PREFERENCE, camp);
    }

    public String getcampcode() {
        return readString(campcode_SHARED_PREFERENCE, "");
    }
    public void setSte(String ste) {
        saveString(ste, ste);
    }

    public String getSte() {
        return readString(ste, "");
    }

    public void setCompaigningCode(String compaigningCode) {
        saveString(CompaigningCodes, compaigningCode);
    }

    public String getCompaigningCode() {
        return readString(CompaigningCodes, "");
    }
    public void setEventTypes(String eventType) {
        saveString(EvType, eventType);
    }

    public String getEventTypes() {
        return readString(EvType, "");
    }




    public void setSCHEMECODE(String schemecode) {
        saveString(SCHEMECODE_SHARED_PREFERENCE, schemecode);
    }

    public String getSCHEMECODE() {
        return readString(SCHEMECODE_SHARED_PREFERENCE, "");
    }


//    public void setEmail(String email) {
//        saveString(Email_SHARED_PREFERENCE, email);
//    }
//
//    public String getEmail() {
//        return readString(Email_SHARED_PREFERENCE, "");
//    }







    public void setEventType(String eventType) {
        saveString(EventType_SHARED_PREFERENCE, eventType);
    }

    public String getEventType() {
        return readString(EventType_SHARED_PREFERENCE, "");
    }

    public void setUSERLEVEL(String userLevel) {
        saveString(USERLEVEL_SHARED_PREFERENCE, userLevel);
    }

    public String getUSERLEVEL() {
        return readString(USERLEVEL_SHARED_PREFERENCE, "");
    }

    //    public void setSTATENAME(String statename) {
    public void setLGDSTATECODE(String lgdstatecode) {
        saveString(LGDSTATECODE_SHARED_PREFERENCE, lgdstatecode);
    }

    public String getLGDSTATECODE() {
        return readString(LGDSTATECODE_SHARED_PREFERENCE, "");
    }

    public void setSTATENAME(String statename) {
        saveString(STATENAME_SHARED_PREFERENCE, statename);
    }

    public String getSTATENAME() {
        return readString(STATENAME_SHARED_PREFERENCE, "");
    }

    public void setLGDDISTRICTCODE(String lgddistrictcode) {
        saveString(LGDDISTRICTCODE_SHARED_PREFERENCE, lgddistrictcode);
    }

    public String getLGDDISTRICTCODE() {
        return readString(LGDDISTRICTCODE_SHARED_PREFERENCE, "");
    }

    public void setDISTRICTNAME(String districtname) {
        saveString(DISTRICTNAME_SHARED_PREFERENCE, districtname);
    }

    public String getDISTRICTNAME() {
        return readString(DISTRICTNAME_SHARED_PREFERENCE, "");
    }
    public void setLGDBLOCKCODE(String lgdblockcode) {
        saveString(LGDBLOCKCODE_SHARED_PREFERENCE, lgdblockcode);
    }
    public String getLGDBLOCKCODE() {
        return readString(LGDBLOCKCODE_SHARED_PREFERENCE, "");
    }
    public void setBLOCKNAME(String blockname) {
        saveString(BLOCKNAME_SHARED_PREFERENCE, blockname);
    }
    public String getBLOCKNAME() {
        return readString(BLOCKNAME_SHARED_PREFERENCE, "");
    }

    public void setLGDPANCHYATCODE(String lgdpanchyatcode) {
        saveString(LGDPANCHYATCODE_SHARED_PREFERENCE, lgdpanchyatcode);
    }

    public String getLGDPANCHYATCODE() {
        return readString(LGDPANCHYATCODE_SHARED_PREFERENCE, "");
    }


    public void setPANCHYATNAME(String panchyatname) {
        saveString(PANCHYATNAME_SHARED_PREFERENCE, panchyatname);
    }

    public String getPANCHYATNAME() {
        return readString(PANCHYATNAME_SHARED_PREFERENCE, "");
    }



    String mobiles = "mobile";
    String USER_SHARED_PREFERENCE = "userSP";
    String LOCALE_SHARED_PREFERENCE = "localeSP";

    private Context mContext;

    public GramSwarajPreference(Context ctx) {
        super(ctx, PREF_NAME, VERSION);
        mContext = ctx;
    }

    public void setAccessToken(String accessToken) {
        saveString(ACCESS_TOKEN_SHARED_PREFERENCE, accessToken);
    }

    public String getAccessToken() {
        return readString(ACCESS_TOKEN_SHARED_PREFERENCE, "");
    }

    public void setUsername(String username) {
        saveString(USERNAME_SHARED_PREFERENCE, username);
    }

    public String getUsername() {
        return readString(USERNAME_SHARED_PREFERENCE, "");
    }




    public void setEmail(String email) {
        saveString(EMAIL_SHARED_PREFERENCE, email);
    }

    public String getEmail() {
        return readString(EMAIL_SHARED_PREFERENCE, "");
    }


    public void setName(String name) {
        saveString(NAME_SHARED_PREFERENCE, name);
    }

    public String getName() {
        return readString(NAME_SHARED_PREFERENCE, "");
    }


    public void setPIN(PinModel pinModel) {
        String pinJSON = new Gson().toJson(pinModel);
        saveString(PIN_SHARED_PREFERENCE, pinJSON);
    }

    public PinModel getPIN() {
        String pinJson = readString(PIN_SHARED_PREFERENCE, "");
        return TextUtils.isEmpty(pinJson) ? null : new Gson().fromJson(pinJson, PinModel.class);
    }


    public void setMode(String mode) {
        saveString(MODE_SHARED_PREFERENCE, mode);
    }

    public String getMode() {
        return readString(MODE_SHARED_PREFERENCE, "");
    }

    public void setSchemeJSON(String schemeJSON) {
        saveString(SCHEME_SHARED_PREFERENCE, schemeJSON);
    }

    public String getSchemeJSON() {
        return readString(SCHEME_SHARED_PREFERENCE, "");
    }


    public void setEventJSON(String schemeJSON) {
        saveString(EVENT_SHARED_PREFERENCE, schemeJSON);
    }

    public String getEventJSON() {
        return readString(EVENT_SHARED_PREFERENCE, "");
    }

    public String setMobile(String mobile) {
        saveString(mobiles, mobile);
        return mobile;
    }
    public String getmobile() {
        return readString(mobiles, "");
    }




    public void setUserJSON(String key) {
        saveString(USER_SHARED_PREFERENCE, key);
    }

    public String getUserJSON() {
        return readString(USER_SHARED_PREFERENCE, "");
    }

    public void setLocale(String locale) {
        saveString(LOCALE_SHARED_PREFERENCE, locale);
    }

    public String getLocale() {
        return readString(LOCALE_SHARED_PREFERENCE, "en");
    }

    @Override
    public boolean clearPreferences() {
        return super.clearPreferences();
    }

}


//public class GramSwarajPreference extends AbstractPreferenceManager {
//
//    private static final int VERSION = 1;
//    private static final String PREF_NAME = "THE GramSwaraj Pref";
//
//    String ACCESS_TOKEN_SHARED_PREFERENCE = "accessTokenSP";
//    String USERNAME_SHARED_PREFERENCE = "usernameSP";
//    String EMAIL_SHARED_PREFERENCE = "email";
//    String NAME_SHARED_PREFERENCE = "name";
//    String MODE_SHARED_PREFERENCE = "modeSP";
//    String PIN_SHARED_PREFERENCE = "pinSP";
//    String SCHEME_SHARED_PREFERENCE = "schemeSP";
//    String EVENT_SHARED_PREFERENCE = "eventSP";
//    String mobiles = "mobile";
//    String USER_SHARED_PREFERENCE = "userSP";
//    String LOCALE_SHARED_PREFERENCE = "localeSP";
//
//    private Context mContext;
//
//    public GramSwarajPreference(Context ctx) {
//        super(ctx, PREF_NAME, VERSION);
//        mContext = ctx;
//    }
//
//    public void setAccessToken(String accessToken) {
//        saveString(ACCESS_TOKEN_SHARED_PREFERENCE, accessToken);
//    }
//
//    public String getAccessToken() {
//        return readString(ACCESS_TOKEN_SHARED_PREFERENCE, "");
//    }
//
//    public void setUsername(String username) {
//        saveString(USERNAME_SHARED_PREFERENCE, username);
//    }
//
//    public String getUsername() {
//        return readString(USERNAME_SHARED_PREFERENCE, "");
//    }
//
//
//
//
//    public void setEmail(String email) {
//        saveString(EMAIL_SHARED_PREFERENCE, email);
//    }
//
//    public String getEmail() {
//        return readString(EMAIL_SHARED_PREFERENCE, "");
//    }
//
//
//    public void setName(String name) {
//        saveString(NAME_SHARED_PREFERENCE, name);
//    }
//
//    public String getName() {
//        return readString(NAME_SHARED_PREFERENCE, "");
//    }
//
//
//    public void setPIN(PinModel pinModel) {
//        String pinJSON = new Gson().toJson(pinModel);
//        saveString(PIN_SHARED_PREFERENCE, pinJSON);
//    }
//
//    public PinModel getPIN() {
//        String pinJson = readString(PIN_SHARED_PREFERENCE, "");
//        return TextUtils.isEmpty(pinJson) ? null : new Gson().fromJson(pinJson, PinModel.class);
//    }
//
//
//    public void setMode(String mode) {
//        saveString(MODE_SHARED_PREFERENCE, mode);
//    }
//
//    public String getMode() {
//        return readString(MODE_SHARED_PREFERENCE, "");
//    }
//
//    public void setSchemeJSON(String schemeJSON) {
//        saveString(SCHEME_SHARED_PREFERENCE, schemeJSON);
//    }
//
//    public String getSchemeJSON() {
//        return readString(SCHEME_SHARED_PREFERENCE, "");
//    }
//
//
//    public void setEventJSON(String schemeJSON) {
//        saveString(EVENT_SHARED_PREFERENCE, schemeJSON);
//    }
//
//    public String getEventJSON() {
//        return readString(EVENT_SHARED_PREFERENCE, "");
//    }
//
//    public String setMobile(String mobile) {
//        saveString(mobiles, mobile);
//        return mobile;
//    }
//    public String getmobile() {
//        return readString(mobiles, "");
//    }
//
//
//
//
//    public void setUserJSON(String key) {
//        saveString(USER_SHARED_PREFERENCE, key);
//    }
//
//    public String getUserJSON() {
//        return readString(USER_SHARED_PREFERENCE, "");
//    }
//
//    public void setLocale(String locale) {
//        saveString(LOCALE_SHARED_PREFERENCE, locale);
//    }
//
//    public String getLocale() {
//        return readString(LOCALE_SHARED_PREFERENCE, "en");
//    }
//
//    @Override
//    public boolean clearPreferences() {
//        return super.clearPreferences();
//    }
//
//}
























//public class GramSwarajPreference extends AbstractPreferenceManager {
//
//    private static final int VERSION = 1;
//    private static final String PREF_NAME = "THE GramSwaraj Pref";
//
//    String ACCESS_TOKEN_SHARED_PREFERENCE = "accessTokenSP";
//    String USERNAME_SHARED_PREFERENCE = "usernameSP";
//    String EMAIL_SHARED_PREFERENCE = "email";
//    String NAME_SHARED_PREFERENCE = "name";
//    String MODE_SHARED_PREFERENCE = "modeSP";
//    String PIN_SHARED_PREFERENCE = "pinSP";
//    String SCHEME_SHARED_PREFERENCE = "schemeSP";
//    String EVENT_SHARED_PREFERENCE = "eventSP";
//
//
//
//
//
//
////        UserLevel
////            username
////    LGD_State_Code
////            StateName
////    LGD_District_Code
////            DistrictName
////    LGD_Block_Code
////            BlockName
////    LGD_Panchayat_Code
////            PanchayatName
//
//
//
//
//    String SCHEMECODE_SHARED_PREFERENCE = "SchemeCode";
//    String Mobile_SHARED_PREFERENCE = "Mobile";
//    String Email_SHARED_PREFERENCE = "Email";
//    String EventType_SHARED_PREFERENCE = "eventtype";
//    String USERLEVEL_SHARED_PREFERENCE = "UserLevel";
//    String LGDSTATECODE_SHARED_PREFERENCE = "LGD_State_Code";
//
//
//
//
//    String STATENAME_SHARED_PREFERENCE = "StateName";
//    String LGDDISTRICTCODE_SHARED_PREFERENCE = "LGD_District_Code";
//    String DISTRICTNAME_SHARED_PREFERENCE = "DistrictName";
//    String LGDBLOCKCODE_SHARED_PREFERENCE = "LGD_Block_Code";
//    String BLOCKNAME_SHARED_PREFERENCE = "BlockName";
//    String LGDPANCHYATCODE_SHARED_PREFERENCE = "LGD_Panchayat_Code";
//    String PANCHYATNAME_SHARED_PREFERENCE = "PanchayatName";
////
//
//
//    public void setSCHEMECODE(String schemecode) {
//        saveString(SCHEMECODE_SHARED_PREFERENCE, schemecode);
//    }
//
//    public String getSCHEMECODE() {
//        return readString(SCHEMECODE_SHARED_PREFERENCE, "");
//    }
//
//
////    public void setEmail(String email) {
////        saveString(Email_SHARED_PREFERENCE, email);
////    }
////
////    public String getEmail() {
////        return readString(Email_SHARED_PREFERENCE, "");
////    }
//
//
//
//
//
//
//
//    public void setEventType(String eventType) {
//        saveString(EventType_SHARED_PREFERENCE, eventType);
//    }
//
//    public String getEventType() {
//        return readString(EventType_SHARED_PREFERENCE, "");
//    }
//
//    public void setUSERLEVEL(String userLevel) {
//        saveString(USERLEVEL_SHARED_PREFERENCE, userLevel);
//    }
//
//    public String getUSERLEVEL() {
//        return readString(USERLEVEL_SHARED_PREFERENCE, "");
//    }
//
////    public void setSTATENAME(String statename) {
//    public void setLGDSTATECODE(String lgdstatecode) {
//        saveString(LGDSTATECODE_SHARED_PREFERENCE, lgdstatecode);
//    }
//
//    public String getLGDSTATECODE() {
//        return readString(LGDSTATECODE_SHARED_PREFERENCE, "");
//    }
//
//    public void setSTATENAME(String statename) {
//        saveString(STATENAME_SHARED_PREFERENCE, statename);
//    }
//
//    public String getSTATENAME() {
//        return readString(STATENAME_SHARED_PREFERENCE, "");
//    }
//
//    public void setLGDDISTRICTCODE(String lgddistrictcode) {
//        saveString(LGDDISTRICTCODE_SHARED_PREFERENCE, lgddistrictcode);
//    }
//
//    public String getLGDDISTRICTCODE() {
//        return readString(LGDDISTRICTCODE_SHARED_PREFERENCE, "");
//    }
//
//    public void setDISTRICTNAME(String districtname) {
//        saveString(DISTRICTNAME_SHARED_PREFERENCE, districtname);
//    }
//
//    public String getDISTRICTNAME() {
//        return readString(DISTRICTNAME_SHARED_PREFERENCE, "");
//    }
//    public void setLGDBLOCKCODE(String lgdblockcode) {
//        saveString(LGDBLOCKCODE_SHARED_PREFERENCE, lgdblockcode);
//    }
//    public String getLGDBLOCKCODE() {
//        return readString(LGDBLOCKCODE_SHARED_PREFERENCE, "");
//    }
//    public void setBLOCKNAME(String blockname) {
//        saveString(BLOCKNAME_SHARED_PREFERENCE, blockname);
//    }
//    public String getBLOCKNAME() {
//        return readString(BLOCKNAME_SHARED_PREFERENCE, "");
//    }
//
//    public void setLGDPANCHYATCODE(String lgdpanchyatcode) {
//        saveString(LGDPANCHYATCODE_SHARED_PREFERENCE, lgdpanchyatcode);
//    }
//
//    public String getLGDPANCHYATCODE() {
//        return readString(LGDPANCHYATCODE_SHARED_PREFERENCE, "");
//    }
//
//
//    public void setPANCHYATNAME(String panchyatname) {
//        saveString(PANCHYATNAME_SHARED_PREFERENCE, panchyatname);
//    }
//
//    public String getPANCHYATNAME() {
//        return readString(PANCHYATNAME_SHARED_PREFERENCE, "");
//    }
//
//
//
//    String mobiles = "mobile";
//    String USER_SHARED_PREFERENCE = "userSP";
//    String LOCALE_SHARED_PREFERENCE = "localeSP";
//
//    private Context mContext;
//
//    public GramSwarajPreference(Context ctx) {
//        super(ctx, PREF_NAME, VERSION);
//        mContext = ctx;
//    }
//
//    public void setAccessToken(String accessToken) {
//        saveString(ACCESS_TOKEN_SHARED_PREFERENCE, accessToken);
//    }
//
//    public String getAccessToken() {
//        return readString(ACCESS_TOKEN_SHARED_PREFERENCE, "");
//    }
//
//    public void setUsername(String username) {
//        saveString(USERNAME_SHARED_PREFERENCE, username);
//    }
//
//    public String getUsername() {
//        return readString(USERNAME_SHARED_PREFERENCE, "");
//    }
//
//
//
//
//    public void setEmail(String email) {
//        saveString(EMAIL_SHARED_PREFERENCE, email);
//    }
//
//    public String getEmail() {
//        return readString(EMAIL_SHARED_PREFERENCE, "");
//    }
//
//
//    public void setName(String name) {
//        saveString(NAME_SHARED_PREFERENCE, name);
//    }
//
//    public String getName() {
//        return readString(NAME_SHARED_PREFERENCE, "");
//    }
//
//
//    public void setPIN(PinModel pinModel) {
//        String pinJSON = new Gson().toJson(pinModel);
//        saveString(PIN_SHARED_PREFERENCE, pinJSON);
//    }
//
//    public PinModel getPIN() {
//        String pinJson = readString(PIN_SHARED_PREFERENCE, "");
//        return TextUtils.isEmpty(pinJson) ? null : new Gson().fromJson(pinJson, PinModel.class);
//    }
//
//
//    public void setMode(String mode) {
//        saveString(MODE_SHARED_PREFERENCE, mode);
//    }
//
//    public String getMode() {
//        return readString(MODE_SHARED_PREFERENCE, "");
//    }
//
//    public void setSchemeJSON(String schemeJSON) {
//        saveString(SCHEME_SHARED_PREFERENCE, schemeJSON);
//    }
//
//    public String getSchemeJSON() {
//        return readString(SCHEME_SHARED_PREFERENCE, "");
//    }
//
//
//    public void setEventJSON(String schemeJSON) {
//        saveString(EVENT_SHARED_PREFERENCE, schemeJSON);
//    }
//
//    public String getEventJSON() {
//        return readString(EVENT_SHARED_PREFERENCE, "");
//    }
//
//    public String setMobile(String mobile) {
//        saveString(mobiles, mobile);
//        return mobile;
//    }
//    public String getmobile() {
//        return readString(mobiles, "");
//    }
//
//
//
//
//    public void setUserJSON(String key) {
//        saveString(USER_SHARED_PREFERENCE, key);
//    }
//
//    public String getUserJSON() {
//        return readString(USER_SHARED_PREFERENCE, "");
//    }
//
//    public void setLocale(String locale) {
//        saveString(LOCALE_SHARED_PREFERENCE, locale);
//    }
//
//    public String getLocale() {
//        return readString(LOCALE_SHARED_PREFERENCE, "en");
//    }
//
//    @Override
//    public boolean clearPreferences() {
//        return super.clearPreferences();
//    }
//
//}
//
