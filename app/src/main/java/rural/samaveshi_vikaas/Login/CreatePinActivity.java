package rural.samaveshi_vikaas.Login;

//Created by Ajit Ranjan on    16/05/2023_time 04:23P
import static rural.samaveshi_vikaas.Util.CommonMethods.hideKeyboard;

import androidx.appcompat.app.AppCompatActivity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;

import com.alimuzaffar.lib.pin.PinEntryEditText;

import rural.samaveshi_vikaas.GramSwarajAbhiyan;
import rural.samaveshi_vikaas.R;
import rural.samaveshi_vikaas.Util.CommonMethods;

public class CreatePinActivity extends AppCompatActivity {
    Activity mActivity;
    public static int oldLanguage = 1;

    PinEntryEditText peCreate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        String locale = GramSwarajAbhiyan.getPreferenceManager().getLocale();
        if (TextUtils.equals(locale, "en")) {
            CommonMethods.setLocale("en", getResources());
        } else {
            CommonMethods.setLocale("hi", getResources());
        }

        setContentView(R.layout.activity_create_pin);

        mActivity = this;

        peCreate = findViewById(R.id.pinEntryCreate);
        PinEntryEditText peConfirm = findViewById(R.id.pinEntryConfirm);

        findViewById(R.id.buttonReset).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                peCreate.setText("");
                peConfirm.setText("");
                peCreate.requestFocus();
            }
        });

        findViewById(R.id.buttonLogin).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (peCreate.getText() != null && peConfirm.getText() != null) {
                    String pin1 = peCreate.getText().toString();
                    String pin2 = peConfirm.getText().toString();

                    if (TextUtils.isEmpty(pin1)) {
                        peCreate.requestFocus();
                        peCreate.setError(getResources().getString(R.string.enter_pin));
                    } else if (pin1.length() != 4) {
                        peCreate.requestFocus();
                        peCreate.setError(getResources().getString(R.string.four_digit_pin));
                    } else if (TextUtils.isEmpty(pin2)) {
                        peConfirm.requestFocus();
                        peConfirm.setError(getResources().getString(R.string.enter_pin));
                    } else if (pin2.length() != 4) {
                        peConfirm.requestFocus();
                        peConfirm.setError(getResources().getString(R.string.four_digit_pin));
                    } else if (!TextUtils.equals(pin1, pin2)) {
                        peConfirm.requestFocus();
                        peConfirm.setError(getResources().getString(R.string.pin_match_error));
                    } else {
                        String email = GramSwarajAbhiyan.getPreferenceManager().getEmail();
                        String mode = GramSwarajAbhiyan.getPreferenceManager().getMode();
                        String username = GramSwarajAbhiyan.getPreferenceManager().getUsername();
                        String name = GramSwarajAbhiyan.getPreferenceManager().getName();

                        hideKeyboard(mActivity);

                        GramSwarajAbhiyan.getPreferenceManager().setPIN(new PinModel(email, pin1, username, mode, name));
                        Intent intent = new Intent(mActivity, CheckPinActivity.class);
                        startActivity(intent);
                        finish();
                    }

                }


            }
        });


    }

    @Override
    protected void onResume() {
        super.onResume();

        peCreate.requestFocus();
        //   startService(new Intent(InspectorLogin.this, GlobalLocationService.class));

//            Intent refresh1 = new Intent(getApplicationContext(), getClass());
//            refresh1.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
//            refresh1.setAction(Intent.ACTION_MAIN);
//            refresh1.addCategory(Intent.CATEGORY_LAUNCHER);
//            refresh1.addFlags(FLAG_ACTIVITY_NEW_TASK);
//            startActivity(refresh1);
//            finish();
    }

}