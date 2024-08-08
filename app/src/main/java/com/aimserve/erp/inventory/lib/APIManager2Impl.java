package com.aimserve.erp.inventory.lib;

import static android.content.Context.MODE_PRIVATE;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;

import com.aimserve.erp.inventory.constants.AppConstants;
import com.aimserve.erp.inventory.model.TsmXExceptionTinyDto;
import com.aimserve.erp.inventory.model.UserTokenDto;
import com.aimserve.erp.inventory.model.WarehouseLocator;
import com.aimserve.erp.inventory.model.WarehouseMovement;
import com.aimserve.erp.inventory.model.WarehouseProduct;
import com.aimserve.erp.inventory.model.WarehouseReceipt;
import com.aimserve.erp.inventory.model.WarehouseReceiptLine;
import com.aimserve.erp.inventory.model.WarehouseShipment;
import com.aimserve.erp.inventory.model.WarehouseShipmentLine;
import com.aimserve.erp.inventory.model.WarehouseStockTake;
import com.aimserve.erp.inventory.model.WarehouseStockTakeLine;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.loopj.android.http.AsyncHttpClient;
import com.loopj.android.http.RequestParams;
import com.loopj.android.http.TextHttpResponseHandler;

import org.json.JSONObject;

import java.io.IOException;
import java.util.List;

import cz.msebera.android.httpclient.Header;
import cz.msebera.android.httpclient.entity.StringEntity;

public class APIManager2Impl extends APIManagerBaseImpl implements APIManager2Interface{

    private SharedPreferences sharedPreferences;

    public APIManager2Impl(Context context, String baseURL) {
        super(context, baseURL);
        sharedPreferences = context.getSharedPreferences(AppConstants.APP_SHAREDPREF, MODE_PRIVATE);
    }

    public APIManager2Impl(Context context, String baseURL, boolean debug) {
        super(context, baseURL, debug);
        sharedPreferences = context.getSharedPreferences(AppConstants.APP_SHAREDPREF, MODE_PRIVATE);
    }

    public APIManager2Impl(Context context, String baseURL, AsyncHttpClient client) {
        super(context, baseURL, client);
        sharedPreferences = context.getSharedPreferences(AppConstants.APP_SHAREDPREF, MODE_PRIVATE);
    }

    public APIManager2Impl(Context context, String baseURL, AsyncHttpClient client, boolean debug) {
        super(context, baseURL, client, debug);
        sharedPreferences = context.getSharedPreferences(AppConstants.APP_SHAREDPREF, MODE_PRIVATE);
    }

    // POST /oauth/token (Password)
    public void postLogin(String username, String password, APIManager2Interface.PostLoginLsn lsn) {
        String URL = "/oauth/token";
//        getClient().setBasicAuth(username, password);
        getClient().addHeader("Authorization", "Basic MjYxMTJhZGItZGU2Yy00OTQ5LTk5YTItYWJhMGIzY2RhMDQwOjRlZGZlMGRkLWY4NmQtNGUzMi1hMmM3LTViMWU2ZDQ3NTQ3Zg==");
//        String base64EncodedCredentials = "Basic " + Base64.encodeToString(
//                (username + ":" + password).getBytes(),
//                Base64.NO_WRAP);
//        getClient().addHeader("Authorization", base64EncodedCredentials);
        RequestParams requestParams = new RequestParams();
        requestParams.add("grant_type", "password");
        requestParams.add("username", username);
        requestParams.add("password", password);
        getClient().post(this.getBaseURL()+URL, requestParams, new TextHttpResponseHandler() {
            @Override
            public void onStart() {
                lsn.onStart();
            }
            @Override
            public void onSuccess(int statusCode, Header[] headers, String responseString) {
                debug(statusCode, headers, responseString);
                ObjectMapper mapper = new ObjectMapper();
                Log.d("Tree", "postLogin" + responseString);
                try {
                    if (statusCode != 200){
                        TsmXExceptionTinyDto xEx = mapper.readValue(responseString, TsmXExceptionTinyDto.class);
                        lsn.onFailure(statusCode, xEx.getMessage());
                    }
                    // To be added: use a dto to hold the JSON string returned
                    UserTokenDto token = mapper.readValue(responseString, UserTokenDto.class);
                    setUserAccessToken(token.getAccess_token());
                    Log.d("Tree", "postLogin success");
                    lsn.onSuccess(token);
                } catch (IOException e) {
                    lsn.onFailure(0, e.getLocalizedMessage());
                    e.printStackTrace();
                }
            }
            @Override
            public void onFailure(int statusCode, Header[] headers, String responseString, Throwable e) {
                debug(statusCode, headers, responseString, e);
            }
        });
    }

    @Override
    // GET /stock/product?keyword
    public void getProducts(String keyword, String active, String clientName, String complete, String documentNumber, APIManager2Interface.GetProductLsn lsn) {
        String URL = "/stock/products?keyword=";
        URL += (keyword != null? keyword : "");
        getClient().addHeader("Authorization", "Bearer " + sharedPreferences.getString(AppConstants.APP_SHAREDPREF_ACCESS_TOKEN, ""));
        RequestParams requestParams = new RequestParams();
        requestParams.put("active", active);
        requestParams.put("clientName", clientName);
        requestParams.put("complete", complete);
        requestParams.put("documentNumber", documentNumber);
        getClient().get(this.getBaseURL()+URL, requestParams, new TextHttpResponseHandler() {
            @Override
            public void onStart() {
                lsn.onStart();
            }
            @Override
            public void onSuccess(int statusCode, Header[] headers, String responseString) {
                debug(statusCode, headers, responseString);
                ObjectMapper mapper = new ObjectMapper();
                Log.d("Tree", "getProducts" + responseString);
                try {
                    if(statusCode != 200){
                        TsmXExceptionTinyDto xEx = mapper.readValue(responseString, TsmXExceptionTinyDto.class);
                        lsn.onFailure(statusCode, xEx.getMessage());
                        return;
                    }

                    List<WarehouseProduct> products = mapper.readValue(responseString, new TypeReference<List<WarehouseProduct>>(){});
                    Log.d("Tree", "getProducts success");
                    lsn.onSuccess(products);

                } catch (IOException e) {
                    lsn.onFailure(0, e.getLocalizedMessage());
                    e.printStackTrace();
                }
            }
            @Override
            public void onFailure(int statusCode, Header[] headers, String responseString, Throwable e) {
                debug(statusCode, headers, responseString, e);
            }
        });
    }

    @Override
    // GET /stock/locators
    public void getLocators(APIManager2Interface.GetLocatorLsn lsn){
        String URL = "/stock/locators";
//        URL += (keyword != null? keyword : "");
        getClient().addHeader("Authorization", "Bearer " + sharedPreferences.getString(AppConstants.APP_SHAREDPREF_ACCESS_TOKEN, ""));
        getClient().get(this.getBaseURL()+URL, new TextHttpResponseHandler() {
            @Override
            public void onStart() {
                lsn.onStart();
            }
            @Override
            public void onSuccess(int statusCode, Header[] headers, String responseString) {
                debug(statusCode, headers, responseString);
                ObjectMapper mapper = new ObjectMapper();
                Log.d("Tree", "getLocators" + responseString);
                try {
                    if(statusCode != 200){
                        TsmXExceptionTinyDto xEx = mapper.readValue(responseString, TsmXExceptionTinyDto.class);
                        lsn.onFailure(statusCode, xEx.getMessage());
                        return;
                    }

                    List<WarehouseLocator> locators = mapper.readValue(responseString, new TypeReference<List<WarehouseLocator>>(){});
                    Log.d("Tree", "getLocators success");
                    lsn.onSuccess(locators);

                } catch (IOException e) {
                    lsn.onFailure(0, e.getLocalizedMessage());
                    e.printStackTrace();
                }
            }
            @Override
            public void onFailure(int statusCode, Header[] headers, String responseString, Throwable e) {
                debug(statusCode, headers, responseString, e);
            }
        });
    }

    @Override
    // POST /stock/receipts
    public void postReceipts(String date_from,
                             String date_to,
                             String active,
                             String clientName,
                             String complete,
                             String documentNumber,
                             APIManager2Interface.PostReceiptsLsn lsn) {
        String URL = "/stock/receipts?";
        URL += "date_from=" + (date_from != null ? date_from : "");
        URL += "&date_to=" + (date_to != null ? date_to : "");
        try {
            JSONObject jsonParams = new JSONObject();
            jsonParams.put("active", active);
            jsonParams.put("clientName", clientName);
            jsonParams.put("complete", complete);
            jsonParams.put("documentNumber", documentNumber);

            StringEntity entity = new StringEntity(jsonParams.toString());
            getClient().addHeader("Authorization", "Bearer " + sharedPreferences.getString(AppConstants.APP_SHAREDPREF_ACCESS_TOKEN, ""));
            getClient().post(this.getContext(), this.getBaseURL()+URL, entity,"application/json", new TextHttpResponseHandler() {
                public void onStart() {
                    lsn.onStart();
                }
                @Override
                public void onSuccess(int statusCode, Header[] headers, String responseString) {
                    debug(statusCode, headers, responseString);
                    ObjectMapper mapper = new ObjectMapper();
                    Log.d("Tree", "postReceipts" + responseString);
                    try {
                        if (statusCode != 200){
                            TsmXExceptionTinyDto xEx = mapper.readValue(responseString, TsmXExceptionTinyDto.class);
                            lsn.onFailure(statusCode, xEx.getMessage());
                        }
                        List<WarehouseReceipt> receipts = mapper.readValue(responseString, new TypeReference<List<WarehouseReceipt>>(){});
                        Log.d("Tree", "postReceipts success");
                        lsn.onSuccess(receipts);
                    } catch (IOException e) {
                        lsn.onFailure(0, e.getLocalizedMessage());
                        e.printStackTrace();
                    }
                }
                @Override
                public void onFailure(int statusCode, Header[] headers, String responseString, Throwable e) {
                    debug(statusCode, headers, responseString, e);
                }
            });

        } catch (Exception e){
            // handle exceptione
        }
    }

    @Override
    // GET /stock/receipt/{reference}/lines
    public void getReceiptLines(String reference, APIManager2Interface.GetReceiptLinesLsn lsn) {
        getClient().addHeader("Authorization", "Bearer " + sharedPreferences.getString(AppConstants.APP_SHAREDPREF_ACCESS_TOKEN, ""));
        getClient().get(this.getBaseURL()+"/stock/receipt/"+reference+"/lines", new TextHttpResponseHandler() {
            @Override
            public void onStart() {
                lsn.onStart();
            }
            @Override
            public void onSuccess(int statusCode, Header[] headers, String responseString) {
                debug(statusCode, headers, responseString);
                ObjectMapper mapper = new ObjectMapper();
                Log.d("Tree", "getReceiptLines" + responseString);
                try {
                    if(statusCode != 200){
                        TsmXExceptionTinyDto xEx = mapper.readValue(responseString, TsmXExceptionTinyDto.class);
                        lsn.onFailure(statusCode, xEx.getMessage());
                        return;
                    }

                    List<WarehouseReceiptLine> lines = mapper.readValue(responseString, new TypeReference<List<WarehouseReceiptLine>>(){});
                    Log.d("Tree", "getReceiptLines success");
                    lsn.onSuccess(lines);

                } catch (IOException e) {
                    lsn.onFailure(0, e.getLocalizedMessage());
                    e.printStackTrace();
                }
            }
            @Override
            public void onFailure(int statusCode, Header[] headers, String responseString, Throwable e) {
                debug(statusCode, headers, responseString, e);
            }
        });
    }

    @Override
    // POST /stock/receipt
    public void updateReceipt(WarehouseReceipt receipt, APIManager2Interface.UpdateReceiptLsn lsn){
        String URL = "/stock/receipt";
        try {
            // Convert the WarehouseReceipt object to JSON
            ObjectMapper mapper = new ObjectMapper();
            String jsonReceipt = mapper.writeValueAsString(receipt);
//            System.out.println("The receipt to be updated: " + jsonReceipt);

            StringEntity entity = new StringEntity(jsonReceipt);
            getClient().addHeader("Authorization", "Bearer " + sharedPreferences.getString(AppConstants.APP_SHAREDPREF_ACCESS_TOKEN, ""));
            getClient().post(this.getContext(), this.getBaseURL() + URL, entity, "application/json", new TextHttpResponseHandler() {
                @Override
                public void onStart() {
                    lsn.onStart();
                }

                @Override
                public void onSuccess(int statusCode, Header[] headers, String responseString) {
                    debug(statusCode, headers, responseString);
                    Log.d("Tree", "updateReceipt" + responseString);
                    try {
                        if (statusCode != 200) {
                            TsmXExceptionTinyDto xEx = mapper.readValue(responseString, TsmXExceptionTinyDto.class);
                            lsn.onFailure(statusCode, xEx.getMessage());
                            return;
                        }
                        Log.d("Tree", "updateReceipt success");
                        lsn.onSuccess();
                    } catch (IOException e) {
                        lsn.onFailure(0, e.getLocalizedMessage());
                        e.printStackTrace();
                    }
                }

                @Override
                public void onFailure(int statusCode, Header[] headers, String responseString, Throwable e) {
                    debug(statusCode, headers, responseString, e);
                    lsn.onFailure(statusCode, e.getLocalizedMessage());
                    System.out.println(responseString);
                }
            });

        } catch (Exception e) {
            lsn.onFailure(0, e.getLocalizedMessage());
            e.printStackTrace();
        }

    }

    @Override
    // PUT /stock/receipt/{reference}/complete
    public void completeReceipt(String reference, APIManager2Interface.CompleteReceiptLsn lsn) {
        getClient().addHeader("Authorization", "Bearer " + sharedPreferences.getString(AppConstants.APP_SHAREDPREF_ACCESS_TOKEN, ""));
        getClient().put(this.getBaseURL()+"/stock/receipt/" + reference + "/complete", new TextHttpResponseHandler(){
            @Override
            public void onStart() {
                lsn.onStart();
            }
            @Override
            public void onSuccess(int statusCode, Header[] headers, String responseString) {
                debug(statusCode, headers, responseString);
                ObjectMapper mapper = new ObjectMapper();
                Log.d("Tree", "completeReceipt" + responseString);
                try {
                    if(statusCode != 200){
                        TsmXExceptionTinyDto xEx = mapper.readValue(responseString, TsmXExceptionTinyDto.class);
                        lsn.onFailure(statusCode, xEx.getMessage());
                        return;
                    }
                    // To be added
                    Log.d("Tree", "completeReceipt success");
                    lsn.onSuccess();

                } catch (IOException e) {
                    lsn.onFailure(0, e.getLocalizedMessage());
                    e.printStackTrace();
                }
            }
            @Override
            public void onFailure(int statusCode, Header[] headers, String responseString, Throwable e) {
                debug(statusCode, headers, responseString, e);
            }
        });
    }

    @Override
    // POST /stock/shipments
    // RequestParams used to match x-www-form-urlencoded body, which is not supported; raw should be used
    public void postShipments(String date_from,
                              String date_to,
                              String active,
                              String complete,
                              String documentNumber,
                              String storeName,
                              APIManager2Interface.PostShipmentsLsn lsn) {
        String URL = "/stock/shipments?";
        URL += "date_from=" + (date_from != null ? date_from : "");
        URL += "&date_to=" + (date_to != null ? date_to : "");
        try {
            JSONObject jsonParams = new JSONObject();
            jsonParams.put("active", active);
            jsonParams.put("complete", complete);
            jsonParams.put("documentNumber", documentNumber);
            jsonParams.put("store_Name", storeName);

            StringEntity entity = new StringEntity(jsonParams.toString());
            getClient().addHeader("Authorization", "Bearer " + sharedPreferences.getString(AppConstants.APP_SHAREDPREF_ACCESS_TOKEN, ""));
            getClient().post(this.getContext(), this.getBaseURL()+URL, entity, "application/json", new TextHttpResponseHandler() {
                @Override
                public void onStart() {
                    lsn.onStart();
                }
                @Override
                public void onSuccess(int statusCode, Header[] headers, String responseString) {
                    debug(statusCode, headers, responseString);
                    ObjectMapper mapper = new ObjectMapper();
                    Log.d("Tree", "postShipments" + responseString);
                    try {
                        if (statusCode != 200){
                            TsmXExceptionTinyDto xEx = mapper.readValue(responseString, TsmXExceptionTinyDto.class);
                            lsn.onFailure(statusCode, xEx.getMessage());
                        }
                        List<WarehouseShipment> shipments = mapper.readValue(responseString, new TypeReference<List<WarehouseShipment>>(){});
                        Log.d("Tree", "postShipments success");
                        lsn.onSuccess(shipments);
                    } catch (IOException e) {
                        lsn.onFailure(0, e.getLocalizedMessage());
                        e.printStackTrace();
                    }
                }
                @Override
                public void onFailure(int statusCode, Header[] headers, String responseString, Throwable e) {
                    debug(statusCode, headers, responseString, e);
                }
            });

        } catch (Exception e) {
            // handle exception
        }

    }

    @Override
    // GET /stock/shipment/{reference}/lines
    public void getShipmentLines(String reference, APIManager2Interface.GetShipmentLinesLsn lsn) {
        getClient().addHeader("Authorization", "Bearer " + sharedPreferences.getString(AppConstants.APP_SHAREDPREF_ACCESS_TOKEN, ""));
        getClient().get(this.getBaseURL()+"/stock/shipment/"+reference+"/lines", new TextHttpResponseHandler() {
            @Override
            public void onStart() {
                lsn.onStart();
            }
            @Override
            public void onSuccess(int statusCode, Header[] headers, String responseString) {
                debug(statusCode, headers, responseString);
                ObjectMapper mapper = new ObjectMapper();
                Log.d("Tree", "getShipmentLines" + responseString);
                try {
                    if(statusCode != 200){
                        TsmXExceptionTinyDto xEx = mapper.readValue(responseString, TsmXExceptionTinyDto.class);
                        lsn.onFailure(statusCode, xEx.getMessage());
                        return;
                    }

                    List<WarehouseShipmentLine> shipmentLines = mapper.readValue(responseString, new TypeReference<List<WarehouseShipmentLine>>(){});
                    Log.d("Tree", "getShipmentLines success");
                    lsn.onSuccess(shipmentLines);

                } catch (IOException e) {
                    lsn.onFailure(0, e.getLocalizedMessage());
                    e.printStackTrace();
                }
            }
            @Override
            public void onFailure(int statusCode, Header[] headers, String responseString, Throwable e) {
                debug(statusCode, headers, responseString, e);
            }
        });
    }

    @Override
    // POST /stock/shipment
    public void updateShipment(WarehouseShipment shipment, APIManager2Interface.UpdateShipmentLsn lsn){
        String URL = "/stock/shipment";
        System.out.println("shipment to be updated: " +shipment.toString());
        try {
            // Convert the WarehouseShipment object to JSON
            ObjectMapper mapper = new ObjectMapper();
            String jsonShipment = mapper.writeValueAsString(shipment);

            StringEntity entity = new StringEntity(jsonShipment);
            getClient().addHeader("Authorization", "Bearer " + sharedPreferences.getString(AppConstants.APP_SHAREDPREF_ACCESS_TOKEN, ""));
            getClient().post(this.getContext(), this.getBaseURL() + URL, entity, "application/json", new TextHttpResponseHandler() {
                @Override
                public void onStart() {
                    lsn.onStart();
                }

                @Override
                public void onSuccess(int statusCode, Header[] headers, String responseString) {
                    debug(statusCode, headers, responseString);
                    Log.d("Tree", "updateShipment" + responseString);
                    try {
                        if (statusCode != 200) {
                            TsmXExceptionTinyDto xEx = mapper.readValue(responseString, TsmXExceptionTinyDto.class);
                            lsn.onFailure(statusCode, xEx.getMessage());
                            return;
                        }
                        Log.d("Tree", "updateShipment success");
                        lsn.onSuccess();
                    } catch (IOException e) {
                        lsn.onFailure(0, e.getLocalizedMessage());
                        e.printStackTrace();
                    }
                }

                @Override
                public void onFailure(int statusCode, Header[] headers, String responseString, Throwable e) {
                    debug(statusCode, headers, responseString, e);
                    lsn.onFailure(statusCode, e.getLocalizedMessage());
                    System.out.println(responseString);
                }
            });

        } catch (Exception e) {
            lsn.onFailure(0, e.getLocalizedMessage());
            e.printStackTrace();
        }

    }

    @Override
    // PUT /stock/shipment/{reference}/complete
    public void completeShipment(String reference, APIManager2Interface.CompleteShipmentLsn lsn) {
        getClient().addHeader("Authorization", "Bearer " + sharedPreferences.getString(AppConstants.APP_SHAREDPREF_ACCESS_TOKEN, ""));
        getClient().put(this.getBaseURL() + "/stock/shipment/" + reference + "/complete", new TextHttpResponseHandler() {
            @Override
            public void onStart() {
                lsn.onStart();
            }

            @Override
            public void onSuccess(int statusCode, Header[] headers, String responseString) {
                debug(statusCode, headers, responseString);
                ObjectMapper mapper = new ObjectMapper();
                Log.d("Tree", "completeShipment" + responseString);
                try {
                    if (statusCode != 200) {
                        TsmXExceptionTinyDto xEx = mapper.readValue(responseString, TsmXExceptionTinyDto.class);
                        lsn.onFailure(statusCode, xEx.getMessage());
                        return;
                    }
                    // To be added
                    Log.d("Tree", "completeShipment success");
                    lsn.onSuccess();

                } catch (IOException e) {
                    lsn.onFailure(0, e.getLocalizedMessage());
                    e.printStackTrace();
                }
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, String responseString, Throwable e) {
                debug(statusCode, headers, responseString, e);
            }

        });

    }

    @Override
    // POST /stock/movements
    public void postMovements(String date_from,
                              String date_to,
                              String active,
                              String complete,
                              String documentNumber,
                              APIManager2Interface.PostMovementsLsn lsn) {
        String URL = "/stock/movements?";
        URL += "date_from=" + (date_from != null ? date_from : "");
        URL += "&date_to=" + (date_to != null ? date_to : "");
        try {
            JSONObject jsonParams = new JSONObject();
            jsonParams.put("active", active);
            jsonParams.put("complete", complete);
            jsonParams.put("documentNumber", documentNumber);

            StringEntity entity = new StringEntity(jsonParams.toString());
            getClient().addHeader("Authorization", "Bearer " + sharedPreferences.getString(AppConstants.APP_SHAREDPREF_ACCESS_TOKEN, ""));
            getClient().post(this.getContext(), this.getBaseURL()+URL, entity,"application/json", new TextHttpResponseHandler() {
                @Override
                public void onStart() {
                    lsn.onStart();
                }
                @Override
                public void onSuccess(int statusCode, Header[] headers, String responseString) {
                    debug(statusCode, headers, responseString);
                    ObjectMapper mapper = new ObjectMapper();
                    Log.d("Tree", "postMovements" + responseString);
                    try {
                        if (statusCode != 200){
                            TsmXExceptionTinyDto xEx = mapper.readValue(responseString, TsmXExceptionTinyDto.class);
                            lsn.onFailure(statusCode, xEx.getMessage());
                        }
                        List<WarehouseMovement> movements = mapper.readValue(responseString, new TypeReference<List<WarehouseMovement>>(){});
                        Log.d("Tree", "postMovements success");
                        lsn.onSuccess(movements);
                    } catch (IOException e) {
                        lsn.onFailure(0, e.getLocalizedMessage());
                        e.printStackTrace();
                    }
                }
                @Override
                public void onFailure(int statusCode, Header[] headers, String responseString, Throwable e) {
                    debug(statusCode, headers, responseString, e);
                }
            });

        } catch (Exception e){
            // handle exception
        }
    }

    @Override
    // POST /stock/movement/date/{movement_date}
    public void postMovement(String movementDate, APIManager2Interface.PostMovementDateLsn lsn) {
        String URL = "/stock/movement/date/" + movementDate;
        getClient().addHeader("Authorization", "Bearer " + sharedPreferences.getString(AppConstants.APP_SHAREDPREF_ACCESS_TOKEN, ""));
        getClient().post(this.getBaseURL()+URL, new TextHttpResponseHandler() {
            @Override
            public void onStart() {
                lsn.onStart();
            }
            @Override
            public void onSuccess(int statusCode, Header[] headers, String responseString) {
                debug(statusCode, headers, responseString);
                ObjectMapper mapper = new ObjectMapper();
                Log.d("Tree", "postMovement" + responseString);
                try {
                    if (statusCode != 200){
                        TsmXExceptionTinyDto xEx = mapper.readValue(responseString, TsmXExceptionTinyDto.class);
                        lsn.onFailure(statusCode, xEx.getMessage());
                    }
                    WarehouseMovement movement = mapper.readValue(responseString, WarehouseMovement.class);
                    Log.d("Tree", "postMovement success");
                    lsn.onSuccess(movement);
                } catch (IOException e) {
                    lsn.onFailure(0, e.getLocalizedMessage());
                    e.printStackTrace();
                }
            }
            @Override
            public void onFailure(int statusCode, Header[] headers, String responseString, Throwable e) {
                debug(statusCode, headers, responseString, e);
            }
        });
    }

    @Override
    // GET /stock/movement/{reference}/lines
    public void getMovementLines(String reference, APIManager2Interface.GetMovementLinesLsn lsn) {
        getClient().addHeader("Authorization", "Bearer " + sharedPreferences.getString(AppConstants.APP_SHAREDPREF_ACCESS_TOKEN, ""));
        getClient().get(this.getBaseURL()+"/stock/movement/"+reference+"/lines", new TextHttpResponseHandler() {
            @Override
            public void onStart() {
                lsn.onStart();
            }
            @Override
            public void onSuccess(int statusCode, Header[] headers, String responseString) {
                debug(statusCode, headers, responseString);
                ObjectMapper mapper = new ObjectMapper();
                Log.d("Tree", "getMovementLines" + responseString);
                try {
                    if(statusCode != 200){
                        TsmXExceptionTinyDto xEx = mapper.readValue(responseString, TsmXExceptionTinyDto.class);
                        lsn.onFailure(statusCode, xEx.getMessage());
                        return;
                    }
                    WarehouseMovement movement = mapper.readValue(responseString, WarehouseMovement.class);
                    Log.d("Tree", "getMovementLines success");
                    lsn.onSuccess(movement);

                } catch (IOException e) {
                    lsn.onFailure(0, e.getLocalizedMessage());
                    e.printStackTrace();
                }
            }
            @Override
            public void onFailure(int statusCode, Header[] headers, String responseString, Throwable e) {
                debug(statusCode, headers, responseString, e);
            }
        });
    }

    @Override
    // POST /stock/movement
    public void updateMovement(WarehouseMovement movement, APIManager2Interface.UpdateMovementLsn lsn){
        String URL = "/stock/movement";
        try {
            // Convert the WarehouseShipment object to JSON
            ObjectMapper mapper = new ObjectMapper();
            String jsonMovement = mapper.writeValueAsString(movement);

            StringEntity entity = new StringEntity(jsonMovement);
            getClient().addHeader("Authorization", "Bearer " + sharedPreferences.getString(AppConstants.APP_SHAREDPREF_ACCESS_TOKEN, ""));
            getClient().post(this.getContext(), this.getBaseURL() + URL, entity, "application/json", new TextHttpResponseHandler() {
                @Override
                public void onStart() {
                    lsn.onStart();
                }

                @Override
                public void onSuccess(int statusCode, Header[] headers, String responseString) {
                    debug(statusCode, headers, responseString);
                    Log.d("Tree", "updateMovement" + responseString);
                    try {
                        if (statusCode != 200) {
                            TsmXExceptionTinyDto xEx = mapper.readValue(responseString, TsmXExceptionTinyDto.class);
                            lsn.onFailure(statusCode, xEx.getMessage());
                            return;
                        }
                        Log.d("Tree", "updateMovement success");
                        lsn.onSuccess();
                    } catch (IOException e) {
                        lsn.onFailure(0, e.getLocalizedMessage());
                        e.printStackTrace();
                    }
                }

                @Override
                public void onFailure(int statusCode, Header[] headers, String responseString, Throwable e) {
                    debug(statusCode, headers, responseString, e);
                    lsn.onFailure(statusCode, e.getLocalizedMessage());
                    System.out.println(responseString);
                }
            });

        } catch (Exception e) {
            lsn.onFailure(0, e.getLocalizedMessage());
            e.printStackTrace();
        }

    }

    @Override
    // PUT /stock/movement/{reference}/complete
    public void completeMovement(String reference, APIManager2Interface.CompleteMovementLsn lsn) {
        getClient().addHeader("Authorization", "Bearer " + sharedPreferences.getString(AppConstants.APP_SHAREDPREF_ACCESS_TOKEN, ""));
        getClient().put(this.getBaseURL() + "/stock/movement/" + reference + "/complete", new TextHttpResponseHandler() {
            @Override
            public void onStart() {
                lsn.onStart();
            }

            @Override
            public void onSuccess(int statusCode, Header[] headers, String responseString) {
                debug(statusCode, headers, responseString);
                ObjectMapper mapper = new ObjectMapper();
                Log.d("Tree", "completeMovement" + responseString);
                try {
                    if (statusCode != 200) {
                        TsmXExceptionTinyDto xEx = mapper.readValue(responseString, TsmXExceptionTinyDto.class);
                        lsn.onFailure(statusCode, xEx.getMessage());
                        return;
                    }
                    // To be added
                    Log.d("Tree", "completeMovement success");
                    lsn.onSuccess();

                } catch (IOException e) {
                    lsn.onFailure(0, e.getLocalizedMessage());
                    e.printStackTrace();
                }
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, String responseString, Throwable e) {
                debug(statusCode, headers, responseString, e);
            }

        });

    }

    @Override
    // POST /stock/stocktakes
    public void postStockTakes(String date_from,
                               String date_to,
                               String active,
                               String complete,
                               String documentNumber,
                               String warehouseName,
                               APIManager2Interface.PostStockTakesLsn lsn) {
        String URL = "/stock/stocktakes?";
        URL += "date_from=" + (date_from != null ? date_from : "");
        URL += "&date_to=" + (date_to != null ? date_to : "");

        try {
            JSONObject jsonParams = new JSONObject();
            jsonParams.put("active", active);
            jsonParams.put("complete", complete);
            jsonParams.put("documentNumber", documentNumber);
            jsonParams.put("warehouse_name", warehouseName);

            StringEntity entity = new StringEntity(jsonParams.toString());
            getClient().addHeader("Authorization", "Bearer " + sharedPreferences.getString(AppConstants.APP_SHAREDPREF_ACCESS_TOKEN, ""));
            getClient().post(this.getContext(), this.getBaseURL()+URL, entity, "application/json", new TextHttpResponseHandler() {
                @Override
                public void onStart() {
                    lsn.onStart();
                }
                @Override
                public void onSuccess(int statusCode, Header[] headers, String responseString) {
                    debug(statusCode, headers, responseString);
                    ObjectMapper mapper = new ObjectMapper();
                    Log.d("Tree", "postStockTakes" + responseString);
                    try {
                        if (statusCode != 200){
                            TsmXExceptionTinyDto xEx = mapper.readValue(responseString, TsmXExceptionTinyDto.class);
                            lsn.onFailure(statusCode, xEx.getMessage());
                        }
                        List<WarehouseStockTake> stockTakes = mapper.readValue(responseString, new TypeReference<List<WarehouseStockTake>>(){});
                        Log.d("Tree", "postStockTakes success");
                        lsn.onSuccess(stockTakes);
                    } catch (IOException e) {
                        lsn.onFailure(0, e.getLocalizedMessage());
                        e.printStackTrace();
                    }
                }
                @Override
                public void onFailure(int statusCode, Header[] headers, String responseString, Throwable e) {
                    debug(statusCode, headers, responseString, e);
                }
            });

        } catch (Exception e){
            // handle exception
        }
    }

    @Override
    // POST /stock/stocktake/date/{stocktake_date}
    public void postStockTake(String stockTakeDate, APIManager2Interface.PostStockTakeDateLsn lsn) {
        String URL = "/stock/stocktake/date/" + stockTakeDate;
        getClient().addHeader("Authorization", "Bearer " + sharedPreferences.getString(AppConstants.APP_SHAREDPREF_ACCESS_TOKEN, ""));
        getClient().get(this.getBaseURL()+URL, new TextHttpResponseHandler() {
            @Override
            public void onStart() {
                lsn.onStart();
            }
            @Override
            public void onSuccess(int statusCode, Header[] headers, String responseString) {
                debug(statusCode, headers, responseString);
                ObjectMapper mapper = new ObjectMapper();
                Log.d("Tree", "postStokeTake" + responseString);
                try {
                    if (statusCode != 200){
                        TsmXExceptionTinyDto xEx = mapper.readValue(responseString, TsmXExceptionTinyDto.class);
                        lsn.onFailure(statusCode, xEx.getMessage());
                    }
                    WarehouseStockTake stockTake = mapper.readValue(responseString, WarehouseStockTake.class);
                    Log.d("Tree", "postStockTake success");
                    lsn.onSuccess(stockTake);
                } catch (IOException e) {
                    lsn.onFailure(0, e.getLocalizedMessage());
                    e.printStackTrace();
                }
            }
            @Override
            public void onFailure(int statusCode, Header[] headers, String responseString, Throwable e) {
                debug(statusCode, headers, responseString, e);
            }
        });
    }

    @Override
    // GET /stock/stocktake/{reference}/lines
    public void getStockTakeLines(String reference, APIManager2Interface.GetStockTakeLinesLsn lsn) {
        getClient().addHeader("Authorization", "Bearer " + sharedPreferences.getString(AppConstants.APP_SHAREDPREF_ACCESS_TOKEN, ""));
        getClient().get(this.getBaseURL()+"/stock/stocktake/"+reference+"/lines", new TextHttpResponseHandler() {
            @Override
            public void onStart() {
                lsn.onStart();
            }
            @Override
            public void onSuccess(int statusCode, Header[] headers, String responseString) {
                debug(statusCode, headers, responseString);
                ObjectMapper mapper = new ObjectMapper();
                Log.d("Tree", "getStockTakeLines" + responseString);
                try {
                    if(statusCode != 200){
                        TsmXExceptionTinyDto xEx = mapper.readValue(responseString, TsmXExceptionTinyDto.class);
                        lsn.onFailure(statusCode, xEx.getMessage());
                        return;
                    }
                    List<WarehouseStockTakeLine> lines = mapper.readValue(responseString, new TypeReference<List<WarehouseStockTakeLine>>(){});
                    Log.d("Tree", "getStocktakeLines success");
                    lsn.onSuccess(lines);

                } catch (IOException e) {
                    lsn.onFailure(0, e.getLocalizedMessage());
                    e.printStackTrace();
                }
            }
            @Override
            public void onFailure(int statusCode, Header[] headers, String responseString, Throwable e) {
                debug(statusCode, headers, responseString, e);
            }
        });
    }

    @Override
    // POST /stock/stocktake
    public void updateStockTake(WarehouseStockTake stockTake, APIManager2Interface.UpdateStockTakeLsn lsn){
        String URL = "/stock/stocktake";
        try {
            // Convert the WarehouseShipment object to JSON
            ObjectMapper mapper = new ObjectMapper();
            String jsonStocktake = mapper.writeValueAsString(stockTake);

            StringEntity entity = new StringEntity(jsonStocktake);
            getClient().addHeader("Authorization", "Bearer " + sharedPreferences.getString(AppConstants.APP_SHAREDPREF_ACCESS_TOKEN, ""));
            getClient().post(this.getContext(), this.getBaseURL() + URL, entity, "application/json", new TextHttpResponseHandler() {
                @Override
                public void onStart() {
                    lsn.onStart();
                }

                @Override
                public void onSuccess(int statusCode, Header[] headers, String responseString) {
                    debug(statusCode, headers, responseString);
                    Log.d("Tree", "updateStockTake" + responseString);
                    try {
                        if (statusCode != 200) {
                            TsmXExceptionTinyDto xEx = mapper.readValue(responseString, TsmXExceptionTinyDto.class);
                            lsn.onFailure(statusCode, xEx.getMessage());
                            return;
                        }
                        Log.d("Tree", "updateStockTake success");
                        lsn.onSuccess();
                    } catch (IOException e) {
                        lsn.onFailure(0, e.getLocalizedMessage());
                        e.printStackTrace();
                    }
                }

                @Override
                public void onFailure(int statusCode, Header[] headers, String responseString, Throwable e) {
                    debug(statusCode, headers, responseString, e);
                    lsn.onFailure(statusCode, e.getLocalizedMessage());
                }
            });

        } catch (Exception e) {
            lsn.onFailure(0, e.getLocalizedMessage());
            e.printStackTrace();
        }
    }

    @Override
    // PUT /stock/stocktake/{reference}/complete
    public void completeStockTake(String reference, APIManager2Interface.CompleteStockTakeLsn lsn) {
        getClient().addHeader("Authorization", "Bearer " + sharedPreferences.getString(AppConstants.APP_SHAREDPREF_ACCESS_TOKEN, ""));
        getClient().put(this.getBaseURL() + "/stock/stocktake/" + reference + "/complete", new TextHttpResponseHandler() {
            @Override
            public void onStart() {
                lsn.onStart();
            }

            @Override
            public void onSuccess(int statusCode, Header[] headers, String responseString) {
                debug(statusCode, headers, responseString);
                ObjectMapper mapper = new ObjectMapper();
                Log.d("Tree", "completeStockTake" + responseString);
                try {
                    if (statusCode != 200) {
                        TsmXExceptionTinyDto xEx = mapper.readValue(responseString, TsmXExceptionTinyDto.class);
                        lsn.onFailure(statusCode, xEx.getMessage());
                        return;
                    }
                    // To be added
                    Log.d("Tree", "completeStockTake success");
                    lsn.onSuccess();

                } catch (IOException e) {
                    lsn.onFailure(0, e.getLocalizedMessage());
                    e.printStackTrace();
                }
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, String responseString, Throwable e) {
                debug(statusCode, headers, responseString, e);
            }

        });

    }
}
