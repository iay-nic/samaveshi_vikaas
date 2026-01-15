package rural.samaveshi_vikaas.Util;

import android.os.Environment;
//Created by Ajit Ranjan on    16/05/2023_time 04:23P

public interface Constants {


    //    http://164.100.192.54/akamwebapi/AKAM/CitizenPhotoUpload
//    String APP_URL = "http://164.100.192.54/akamwebapi/AKAM/";
//    http://164.100.192.54/shajhekadam/AKAMHome.aspx
//    String APP_URL = "https://akam-saajhekadam.nic.in/akamwebapi/AKAM/";
//    String APP_URL = "https://164.100.192.54/shajhekadam/akamwebapi/AKAM/";
    String APP_URL = "https://akam-samaveshivikaas.nic.in/akamwebapi/AKAM/";
//    String APP_URL = "http://akam-saajhekadam.nic.in/akam2.0/akamwebapi/AKAM/";
//    String APP_URL = "http://akamantyodaya.nic.in/akamapi/api/";
    // String APP_URL = "http://gkra.nic.in/atmanirbharabhiyan/api/";
    //String APP_URL = "http://gsa.nic.in/gkraapi/api/";

    //String APP_URL = "https://awaassoft.nic.in/atmanirbharabhiyan/api/";
    String INSPECTOR_LOGIN_URL = "LoginFinal";
    String File_Upload = "FileUpload";
    String STATES_URL = "GetStates";
    String BLOCKS_URL = "GetBlocks";
    String DISTRICTS_URL = "GetDistricts";
    String PANCHAYATS_URL = "GetPanchayats";
    String SCHEME_URL = "GetSchemes";
    String FORGET_URL = "ForgetPassword";
    String SEND_OTP_URL = "CitizenRegistration";
    String Get_Event = "GetEvent";
    String Get_SubEvent = "GetSubEvent";
    String VERIFY_OTP = "VerifyOTP";
    String CITIZEN_UPLOAD = "CitizenPhotoUpload";
    String OFFICER_UPLOAD = "OfficerPhotoUpload";
    String WORKS = "GetWorks";

    public static String FOLDER_VIDEO = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS).toString() ;//+ "/" + "MA_VIDEO";
    public static String FOLDER_ACTUAL_VIDEO = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS).toString(); //+ "/" + "MA_VIDEO";

}
