package com.aimserve.erp.inventory;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.Toast;

import com.aimserve.erp.inventory.constants.AppConstants;
import com.aimserve.erp.inventory.lib.APIManager2Impl;
import com.aimserve.erp.inventory.lib.APIManager2Interface;
import com.aimserve.erp.inventory.lib.APIManagerImpl;
import com.aimserve.erp.inventory.lib.APIManagerInterface;
import com.aimserve.erp.inventory.model.User2Token;
import com.aimserve.erp.inventory.model.UserTokenDto;

public class LoginActivity extends AppCompatActivity {
    FrameLayout progressLayout;
    EditText username, password, server;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        SharedPreferences sharedPreferences = getSharedPreferences(AppConstants.APP_SHAREDPREF, MODE_PRIVATE);
        progressLayout = findViewById(R.id.progressLayoutLogin);
        username = findViewById(R.id.editTextTextPersonName);
        password = findViewById(R.id.editTextTextPassword);
        server = findViewById(R.id.editTextTextServer);
        server.setHint(AppConstants.APP_SERVER_URL);
        // Pre-fills the server URL input field if a URL is already stored in SharedPreferences
        if (!sharedPreferences.getString(AppConstants.APP_SHAREDPREF_SERVER_URL, "").equals("")) {
            server.setText(sharedPreferences.getString(AppConstants.APP_SHAREDPREF_SERVER_URL, ""));
        }
        // Sets up a TextWatcher to update the stored server URL whenever the input field changes.
        server.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {}
            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
            }
            @Override
            public void afterTextChanged(Editable editable) {
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putString(AppConstants.APP_SHAREDPREF_SERVER_URL, editable.toString().replaceAll("\r", "").replaceAll("\n", ""));
                edit.commit();
            }
        });
        Button reset = this.findViewById(R.id.buttonReset);
        reset.setOnClickListener(view -> {
            username.setText("");
            password.setText("");
        });
        Button login = this.findViewById(R.id.buttonLogin);
        login.setOnClickListener(view -> {
            if (username.getText().length() != 0 && password.getText().length() != 0) {
                APIManager2Impl api = new APIManager2Impl(this.getApplicationContext(),
                        !sharedPreferences.getString(AppConstants.APP_SHAREDPREF_SERVER_URL, "").equals("") ?
                            sharedPreferences.getString(AppConstants.APP_SHAREDPREF_SERVER_URL, "") :
                            AppConstants.APP_SERVER_URL);
                api.postLogin(username.getText().toString(), password.getText().toString(), new APIManager2Interface.PostLoginLsn() {
                    @Override
                    public void onStart() {
                        progressLayout.setVisibility(View.VISIBLE);
                    }
                    @Override
                    public void onSuccess(UserTokenDto token) {
                        progressLayout.setVisibility(View.GONE);
                        SharedPreferences sharedPreferences = getSharedPreferences(AppConstants.APP_SHAREDPREF, MODE_PRIVATE);
                        SharedPreferences.Editor edit = sharedPreferences.edit();

                        edit.putString(AppConstants.APP_SHAREDPREF_ACCESS_TOKEN, token.getAccess_token());
                        edit.putString(AppConstants.APP_SHAREDPREF_TOKEN_TYPE, token.getToken_type());
                        edit.putString(AppConstants.APP_SHAREDPREF_REFRESH_TOKEN, token.getRefresh_token());
                        edit.putInt(AppConstants.APP_SHAREDPREF_EXPIRES_IN, token.getExpires_in());
                        edit.putString(AppConstants.APP_SHAREDPREF_SCOPE, token.getScope());
                        edit.commit();

                        Intent intent = new Intent(LoginActivity.this, MainActivity.class);
                        startActivity(intent);
                        finish();

                    }
                    @Override
                    public void onFailure(int statusCode, String msg) {
                        progressLayout.setVisibility(View.GONE);
                        Toast.makeText(LoginActivity.this, msg, Toast.LENGTH_LONG);
                    }
                });
            }
        });
        server.setOnKeyListener((view1, keyCode, event) -> {
            if(keyCode == KeyEvent.KEYCODE_ENTER && event.getAction() == KeyEvent.ACTION_UP){
                server.setText(server.getText().toString().replaceAll("\r", "").replaceAll("\n", ""));
                login.requestFocus();
                return true;
            }
            return false;
        });

        // Add skip login button functionality
//        Button skipLogin = findViewById(R.id.buttonSkipLogin);
//        skipLogin.setOnClickListener(view -> {
//            SharedPreferences.Editor edit = sharedPreferences.edit();
//            edit.putString(AppConstants.APP_SHAREDPREF_SERVER_URL, "https://tsm-dev.vividamazilla.com/995f08d1-b91c-4eb2-8d34-517c828ae9b1");
//            edit.putString(AppConstants.APP_SHAREDPREF_ACCESS_TOKEN, "b852ff8e-1def-4923-b811-3def0545ec4d");
//            edit.putString(AppConstants.APP_SHAREDPREF_TOKEN_TYPE, "bearer");
//            edit.putString(AppConstants.APP_SHAREDPREF_REFRESH_TOKEN, "9cca0df1-e2e5-425a-ad1d-e2d87c711576");
//            edit.putInt(AppConstants.APP_SHAREDPREF_EXPIRES_IN, 5183999);
//            edit.putString(AppConstants.APP_SHAREDPREF_SCOPE, "LOCKIS");
//            edit.apply();
//            System.out.println("Access token has been updated: " + sharedPreferences.getString(AppConstants.APP_SHAREDPREF_ACCESS_TOKEN, ""));
//
//
//            Intent intent = new Intent(LoginActivity.this, MainActivity.class);
//            startActivity(intent);
//            finish();
//        });
    }
}