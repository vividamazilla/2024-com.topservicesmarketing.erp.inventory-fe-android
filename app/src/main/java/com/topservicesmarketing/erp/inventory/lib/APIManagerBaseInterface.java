package com.topservicesmarketing.erp.inventory.lib;

import android.content.Context;

import com.loopj.android.http.AsyncHttpClient;

public interface APIManagerBaseInterface {

    public String getBaseURL();

    public void setBaseURL(String baseURL);

    public AsyncHttpClient getClient();

    public void setClient(AsyncHttpClient client);

    public boolean getDebug();

    public void setDebug(boolean debug);

    public Context getContext();
}
