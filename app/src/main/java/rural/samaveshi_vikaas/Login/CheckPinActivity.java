package rural.samaveshi_vikaas.Login;


//Created by Ajit Ranjan on    16/05/2023_time 04:23P

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.biometric.BiometricManager;
import androidx.biometric.BiometricPrompt;
import androidx.core.content.ContextCompat;

import android.app.Activity;
import android.app.KeyguardManager;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Toast;

import com.alimuzaffar.lib.pin.PinEntryEditText;

import java.util.concurrent.Executor;

import rural.samaveshi_vikaas.GramSwarajAbhiyan;
import rural.samaveshi_vikaas.R;
import rural.samaveshi_vikaas.Util.CommonMethods;

public class CheckPinActivity extends AppCompatActivity {

    Activity mActivity;
    public static int oldLanguage = 1;
    public static final int PIN_PERMISSION_AUTH = 0x08;

    PinEntryEditText pinEntryEnter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        String locale = GramSwarajAbhiyan.getPreferenceManager().getLocale();
        if (TextUtils.equals(locale, "en")) {
            CommonMethods.setLocale("en", getResources());
        } else {
            CommonMethods.setLocale("hi", getResources());
        }

        setContentView(R.layout.activity_check_pin);

        mActivity = this;


        Executor executor = ContextCompat.getMainExecutor(getApplicationContext());

        BiometricPrompt biometricPrompt = new BiometricPrompt(
                CheckPinActivity.this,
                executor,
                new BiometricPrompt.AuthenticationCallback() {
                    @Override
                    public void onAuthenticationError(int errorCode, @NonNull CharSequence errString) {
                        super.onAuthenticationError(errorCode, errString);

                        Toast.makeText(getApplicationContext(), errString, Toast.LENGTH_SHORT).show();

                    }

                    @Override
                    public void onAuthenticationSucceeded(@NonNull BiometricPrompt.AuthenticationResult result) {
                        super.onAuthenticationSucceeded(result);
                        PinModel pinModel = GramSwarajAbhiyan.getPreferenceManager().getPIN();
                        Intent intent = new Intent(mActivity, CitizenUploadActivity.class);
                        GramSwarajAbhiyan.getPreferenceManager().setMode(pinModel.getMode());
                        GramSwarajAbhiyan.getPreferenceManager().setUsername(pinModel.getUserName());
                        GramSwarajAbhiyan.getPreferenceManager().setEmail(pinModel.getEmail());
                        GramSwarajAbhiyan.getPreferenceManager().setName(pinModel.getName());
                        startActivity(intent);
                        finish();

                    }

                    @Override
                    public void onAuthenticationFailed() {
                        super.onAuthenticationFailed();

                        Toast.makeText(getApplicationContext(), "Finger Print authentication failed", Toast.LENGTH_SHORT).show();
                    }
                });


        //fingerprint manager
        BiometricManager biometricManager = BiometricManager.from(getApplicationContext());

        //pin and pattern authentication
        KeyguardManager keyguardManager = (KeyguardManager) getSystemService(KEYGUARD_SERVICE);

        if (biometricManager.canAuthenticate() == BiometricManager.BIOMETRIC_SUCCESS) {

            biometricPrompt.authenticate(new BiometricPrompt.PromptInfo.Builder()
                    .setTitle(getString(R.string.app_name))
                    .setDescription(getString(R.string.fingerprint_auth_msg))
                    .setNegativeButtonText(getString(R.string.cancel))
                    .build());
        }
            /*else {

                if (keyguardManager.isKeyguardSecure()) {

                    Intent authIntent = keyguardManager.createConfirmDeviceCredentialIntent(
                            "", "");

                    startActivityForResult(authIntent, PIN_PERMISSION_AUTH);
                }
                else {


                }
            }*/


        pinEntryEnter = findViewById(R.id.pinEntryEnter);

        findViewById(R.id.buttonReset).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                pinEntryEnter.setText("");
            }
        });

        findViewById(R.id.buttonLogin).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (pinEntryEnter.getText() != null) {
                    String pin1 = pinEntryEnter.getText().toString();
                    PinModel pinModel = GramSwarajAbhiyan.getPreferenceManager().getPIN();
                    String email = GramSwarajAbhiyan.getPreferenceManager().getEmail();
                    if (TextUtils.isEmpty(pin1)) {
                        pinEntryEnter.requestFocus();
                        pinEntryEnter.setError(getResources().getString(R.string.enter_pin));
                    } else if (pin1.length() != 4) {
                        pinEntryEnter.requestFocus();
                        pinEntryEnter.setError(getResources().getString(R.string.four_digit_pin));
                    } else if (!TextUtils.equals(email, pinModel.getEmail()) || !TextUtils.equals(pin1, pinModel.getPin())) {
                        pinEntryEnter.requestFocus();
                        pinEntryEnter.setError(getResources().getString(R.string.invalid_pin));
                    } else {
                        Intent intent = new Intent(mActivity, CitizenUploadActivity.class);
                        GramSwarajAbhiyan.getPreferenceManager().setMode(pinModel.getMode());
                        GramSwarajAbhiyan.getPreferenceManager().setUsername(pinModel.getUserName());
                        GramSwarajAbhiyan.getPreferenceManager().setEmail(pinModel.getEmail());
                        GramSwarajAbhiyan.getPreferenceManager().setName(pinModel.getName());
                        startActivity(intent);
                        finish();
                    }

                }


            }
        });

    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        pinEntryEnter.requestFocus();

        if (requestCode == PIN_PERMISSION_AUTH) {

            if (resultCode == RESULT_OK) {
                PinModel pinModel = GramSwarajAbhiyan.getPreferenceManager().getPIN();
                Intent intent = new Intent(mActivity, CitizenUploadActivity.class);
                GramSwarajAbhiyan.getPreferenceManager().setMode(pinModel.getMode());
                GramSwarajAbhiyan.getPreferenceManager().setUsername(pinModel.getUserName());
                GramSwarajAbhiyan.getPreferenceManager().setEmail(pinModel.getEmail());
                GramSwarajAbhiyan.getPreferenceManager().setName(pinModel.getName());
                startActivity(intent);
                finish();
            } else {

                Toast.makeText(getApplicationContext(), "AUTHENTICATION FAILED", Toast.LENGTH_SHORT).show();

            }

        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        pinEntryEnter.requestFocus();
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
