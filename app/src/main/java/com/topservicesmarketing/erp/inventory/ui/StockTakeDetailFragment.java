package com.topservicesmarketing.erp.inventory.ui;

import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.topservicesmarketing.erp.inventory.MainActivity;
import com.topservicesmarketing.erp.inventory.R;
import com.topservicesmarketing.erp.inventory.adapter.StocktakeDetailRecyclerAdapter;
import com.topservicesmarketing.erp.inventory.constants.AppConstants;
import com.topservicesmarketing.erp.inventory.constants.KeyConstants;
import com.topservicesmarketing.erp.inventory.databinding.FragmentStocktakeDetailBinding;
import com.topservicesmarketing.erp.inventory.lib.APIManager2Impl;
import com.topservicesmarketing.erp.inventory.lib.APIManager2Interface;
import com.topservicesmarketing.erp.inventory.model.WarehouseLocator;
import com.topservicesmarketing.erp.inventory.model.WarehouseProduct;
import com.topservicesmarketing.erp.inventory.model.WarehouseStockTake;
import com.topservicesmarketing.erp.inventory.model.WarehouseStockTakeLine;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class StockTakeDetailFragment extends Fragment {

    private FragmentStocktakeDetailBinding binding;
    private StocktakeDetailRecyclerAdapter mAdapter;
    private RecyclerView recyclerView;
    private Integer mStockTakeId;
    private String mStockTakeReference;
    private WarehouseStockTake mStockTake;
    private List<WarehouseStockTakeLine> mStockTakeLines;
    private HashMap<String, WarehouseLocator> mLocators;
    private HashMap<String, WarehouseProduct> mProducts;
    private EditText stockTakeDetailDocumentNumber, stockTakeDetailCurrentLocatorValue, stockTakeDetailDate;
    private TextView stockTakeDetailCompleted;
    private Button buttonScan;
    private AlertDialog alertDialog;
    private Integer scannedCnt = 0, locatorId = 0;
    private Integer dialogEditLocatorId = 0, currentLocatorId = 0;
    private String locatorNumber;
    private String scannedTxt, qtyTxt;
    private boolean supressEdit = false;
    private boolean supressDialog = false;

    public StockTakeDetailFragment(WarehouseStockTake stockTake) {
        super();
        mStockTake = stockTake;
        mStockTakeId = stockTake.getId();
        mStockTakeReference = stockTake.getReference();
    }

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        ((MainActivity)getActivity()).toggleFragment(this);
        binding = FragmentStocktakeDetailBinding.inflate(inflater, container, false);
        View root = binding.getRoot();
        stockTakeDetailDocumentNumber = binding.stockTakeDetailDocId;
        stockTakeDetailCurrentLocatorValue = binding.stockTakeDetailCurrentLocatorValue;
        stockTakeDetailCurrentLocatorValue.setSelectAllOnFocus(true);
//        stockTakeDetailCurrentLocatorValue.setOnKeyListener((view1, keyCode, event) -> {
//            if(keyCode == KeyEvent.KEYCODE_DEL && event.getAction() == KeyEvent.ACTION_DOWN){
//                supressEdit = true;
//                currentLocatorId = 0;
//                stockTakeDetailCurrentLocatorValue.setText("");
//                supressEdit = false;
//            }
//            if (keyCode == KeyEvent.KEYCODE_ENTER){
//                toggleDialogScan();
//            }
//            return false;
//        });
//        stockTakeDetailCurrentLocatorValue.addTextChangedListener(new TextWatcher() {
//            @Override
//            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {}
//            @Override
//            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {}
//            @Override
//            public void afterTextChanged(Editable editable) {
//                if (supressEdit) return;
//                currentLocatorId = 0;
//                String locatorIdStr = editable.toString().replaceAll("\r", "").replaceAll("\n", "");
//                if (locatorIdStr.length() != 0) {
////                    try {
////                        Integer.parseInt(locatorIdStr);
////                    } catch (NumberFormatException e) {
////                        return;
////                    }
//                    if (mLocators.containsKey(locatorIdStr)) {
//                        currentLocatorId = mLocators.get(locatorIdStr).getId();
//                        supressEdit = true;
//                        stockTakeDetailCurrentLocatorValue.setText(mLocators.get(locatorIdStr).getNumber());
//                        supressEdit = false;
//                        stockTakeDetailCurrentLocatorValue.clearFocus();
//                        toggleDialogScan();
//                    }
//                } else {
//                    ((MainActivity)getActivity()).toggleDialog("位置輸入錯誤", false);
//                    currentLocatorId = 0;
//                    stockTakeDetailCurrentLocatorValue.setText("");
//                }
//            }
//        });
        stockTakeDetailCurrentLocatorValue.requestFocus();
        stockTakeDetailDate = binding.stockTakeDetailDate;
        stockTakeDetailCompleted = binding.stockTakeDetailCompleted;
        buttonScan = binding.buttonScan;
        buttonScan.setOnClickListener(view -> {
            toggleDialogScan();
        });
        recyclerView = binding.recyclerViewDetail;
        recyclerView.addItemDecoration(new DividerItemDecoration(getContext(), DividerItemDecoration.VERTICAL));
        int scrollPosition = 0;
        if (recyclerView.getLayoutManager() != null) {
            scrollPosition = ((LinearLayoutManager) recyclerView.getLayoutManager()).findFirstCompletelyVisibleItemPosition();
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
        recyclerView.scrollToPosition(scrollPosition);
        initDataset();
        getDataset(mStockTakeReference);
        mAdapter = new StocktakeDetailRecyclerAdapter(this, mStockTakeLines, mProducts);
        recyclerView.setAdapter(mAdapter);

        return root;
    }

    private void toggleDialogScan() {
        if (supressDialog) {
            return;
        }
        String locatorNumber = stockTakeDetailCurrentLocatorValue.getText().toString();
        System.out.println("locatorNumber input: " + locatorNumber);
        if (!locatorNumber.isEmpty()) {
            if (mLocators.containsKey(locatorNumber)) {
                currentLocatorId = mLocators.get(locatorNumber).getId();
                supressEdit = true;
                stockTakeDetailCurrentLocatorValue.setText(mLocators.get(locatorNumber).getNumber());
                supressEdit = false;
                stockTakeDetailCurrentLocatorValue.clearFocus();
            }else {
                ((MainActivity)getActivity()).toggleDialog("位置輸入錯誤", false);
                currentLocatorId = 0;
                stockTakeDetailCurrentLocatorValue.setText("");
            }
        }
        if (currentLocatorId == 0) {
            ((MainActivity)getActivity()).toggleDialog("請先輸入當前位置", false);
            return;
        }
        supressDialog = true;
        AlertDialog.Builder ad = new AlertDialog.Builder(getActivity());
        ad.setTitle("輸入 / 掃描條碼");
        View inflated = getLayoutInflater().inflate(R.layout.layout_scan_popup, null);
        inflated.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT));
        ad.setView(inflated);
        final EditText et = inflated.findViewById(R.id.fragmentDetailDocId);
//        et.setOnKeyListener((view1, keyCode, event) -> {
//            if(keyCode == KeyEvent.KEYCODE_DEL && event.getAction() == KeyEvent.ACTION_DOWN){
//                supressEdit = true;
//                et.setText("");
//                supressEdit = false;
//            }
//            return false;
//        });
        et.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {}
            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {}
            @Override
            public void afterTextChanged(Editable editable) {
                if (supressEdit) return;
                scannedTxt = editable.toString().replaceAll("\r", "").replaceAll("\n", "");
                if (scannedTxt.length() != 0) {
                    if (mProducts.containsKey(scannedTxt)) {
                        boolean has = false;
                        for (WarehouseStockTakeLine line: mStockTakeLines) {
                            if (line.getProduct().getBarCode().equalsIgnoreCase(scannedTxt)
                                    && line.getLocator().getNumber().equalsIgnoreCase(locatorNumber)) {
                                line.setQuantityScanned(line.getQuantityScanned()+1);
                                mAdapter.notifyDataSetChanged();
                                notifyStockTakeLinesItemChanged();
                                has = true;
                            } else if (line.getProduct().getId().intValue() == mProducts.get(scannedTxt).getId().intValue()
                                    && line.getLocator().getId().intValue() == currentLocatorId.intValue()) {
                                line.setQuantityScanned(line.getQuantityScanned()+1);
                                mAdapter.notifyDataSetChanged();
                                notifyStockTakeLinesItemChanged();
                                has = true;
                            }
                        }
                        if (!has) {
//                            StockTakeLine st = new StockTakeLine(currentLocatorId, mProducts.get(scannedTxt).getProductid(), mProducts.get(scannedTxt).getProductvalue(), 1);
//                            mStockTakeLines.add(st);
                            // to be added
                            WarehouseStockTakeLine st = new WarehouseStockTakeLine();
                            WarehouseProduct pd = mProducts.get(scannedTxt);
                            WarehouseLocator lct = mLocators.get(locatorNumber);
                            st.setStocktake(mStockTakeId);
                            st.setProduct(pd);
                            st.setProduct_Name(pd.getName());
                            st.setLocator(lct);
                            st.setQuantityScanned(1);
                            st.setActive(1);
                            st.setMade(new Timestamp(System.currentTimeMillis()).getTime());
                            mStockTakeLines.add(st);
                            mStockTake.setLineCount(mStockTake.getLineCount()+1);
                            mAdapter.notifyDataSetChanged();
                            notifyStockTakeLinesItemChanged();
                        }
                        et.setText("");
                        ((MainActivity)getActivity()).toggleToast("成功");
                    }
                }
            }
        });
        ad.setNegativeButton("取消", (dialog, whichButton) -> {
            dialog.dismiss();
            stockTakeDetailCurrentLocatorValue.requestFocus();
        });
        AlertDialog dialog= ad.show();
        dialog.setOnDismissListener(new DialogInterface.OnDismissListener() {
            @Override
            public void onDismiss(DialogInterface dialog) {
                supressDialog = false;
            }
        });
        et.requestFocus();
    }

    private void initDataset() {
        mStockTakeLines = new ArrayList<>();
        mLocators = new HashMap<>();
        SharedPreferences sharedPreferences = getActivity().getSharedPreferences(AppConstants.APP_SHAREDPREF, getActivity().MODE_PRIVATE);
        String j = sharedPreferences.getString(AppConstants.APP_SHAREDPREF_LOCATORS_JSON, "[]");
        try {
            List<WarehouseLocator> _locators = new ObjectMapper().readValue(j, new TypeReference<List<WarehouseLocator>>(){});
            for (WarehouseLocator locator: _locators) {
//                mLocators.put(locator.getLocatorvalue(), locator);
                mLocators.put(locator.getId().toString(), locator);
                mLocators.put(locator.getNumber(), locator);
            }
        } catch (IOException e) {
            ((MainActivity)getActivity()).toggleDialog(e.getLocalizedMessage(), false);
            e.printStackTrace();
        }
        mProducts = new HashMap<>();
        j = sharedPreferences.getString(AppConstants.APP_SHAREDPREF_PRODUCTS_JSON, "[]");
        try {
            List<WarehouseProduct> _products = new ObjectMapper().readValue(j, new TypeReference<List<WarehouseProduct>>(){});
            for (WarehouseProduct product: _products) {
//                mProducts.put(product.getProductvalue(), product);
                mProducts.put(product.getId().toString(), product);
            mProducts.put(product.getBarCode(), product);
            }
        } catch (IOException e) {
            ((MainActivity)getActivity()).toggleDialog(e.getLocalizedMessage(), false);
            e.printStackTrace();
        }
    }

    private void getDataset(String stockTakeReference) {
        APIManager2Impl api = ((MainActivity)getActivity()).getAPIManager();
        api.getStockTakeLines(stockTakeReference, new APIManager2Interface.GetStockTakeLinesLsn() {
            @Override
            public void onStart() {
                ((MainActivity)getActivity()).toggleProgress(View.VISIBLE);
            }
            @Override
            public void onSuccess(List<WarehouseStockTakeLine> lines) {
                ((MainActivity)getActivity()).toggleProgress(View.GONE);
                stockTakeDetailDocumentNumber.setText(mStockTake.getDocumentNumber());
                stockTakeDetailDate.setText(mStockTake.getStocktakeDate().toString());
                for (WarehouseStockTakeLine l : lines){
                    l.setQuantityScanned(0);
                }
                mStockTakeLines.addAll(lines);
                stockTakeDetailCompleted.setText("完成: " + scannedCnt); // + "/" + mStockTakeLines.size());
//                mStockTake = stockTake;

                mAdapter.notifyDataSetChanged();
            }
            @Override
            public void onFailure(int statusCode, String msg) {
                ((MainActivity)getActivity()).toggleProgress(View.GONE);
                ((MainActivity)getActivity()).toggleDialog(msg, false);
                Toast.makeText(getActivity(), msg, Toast.LENGTH_LONG).show();
            }
        });
    }

    private Integer getStockTakeLinesItemCount() {
        int x = 0;
        for (WarehouseStockTakeLine st: mStockTakeLines) {
            x += st.getQuantityScanned();
        }
        return x;
    }

    private void notifyStockTakeLinesItemChanged() {
        stockTakeDetailCompleted.setText("完成: " + getStockTakeLinesItemCount());
    }

    public void completeDataset() {
        APIManager2Impl api = ((MainActivity)getActivity()).getAPIManager();
        api.completeStockTake(mStockTakeReference, new APIManager2Interface.CompleteStockTakeLsn() {
            @Override
            public void onStart() {
                ((MainActivity)getActivity()).toggleProgress(View.VISIBLE);
            }
            @Override
            public void onSuccess() {
                StockTakeFragment sf = (StockTakeFragment) getActivity().getSupportFragmentManager().findFragmentByTag("StockTakeFragment");
                sf.getDataset(null);
                ((MainActivity)getActivity()).toggleProgress(View.GONE);
                ((MainActivity)getActivity()).toggleDialog("完成", true);
                getActivity().getSupportFragmentManager().popBackStackImmediate();
            }
            @Override
            public void onFailure(int statusCode, String msg) {
                ((MainActivity)getActivity()).toggleProgress(View.GONE);
                ((MainActivity)getActivity()).toggleDialog(msg, false);
            }
        });
    }

    public void submitDataset() {
        APIManager2Impl api = ((MainActivity)getActivity()).getAPIManager();

        mStockTake.setLines(mStockTakeLines);
        api.updateStockTake(mStockTake, new APIManager2Interface.UpdateStockTakeLsn() {
            @Override
            public void onStart() {
                ((MainActivity)getActivity()).toggleProgress(View.VISIBLE);
            }
            @Override
            public void onSuccess() {
                StockTakeFragment stf = (StockTakeFragment) getActivity().getSupportFragmentManager().findFragmentByTag("StockTakeFragment");
                stf.getDataset(null);
                ((MainActivity)getActivity()).toggleProgress(View.GONE);
                completeDataset();
//                    ((MainActivity)getActivity()).toggleDialog("完成", true);
//                getActivity().getSupportFragmentManager().popBackStackImmediate();
            }
            @Override
            public void onFailure(int statusCode, String msg) {
                ((MainActivity)getActivity()).toggleProgress(View.GONE);
                ((MainActivity)getActivity()).toggleDialog(msg, false);
            }
        });

    }

    public void toggleEdit(WarehouseStockTakeLine line) {
        locatorId = line.getLocator().getId();
        locatorNumber = mLocators.get(locatorId.toString()).getNumber();
        AlertDialog.Builder ud = new AlertDialog.Builder(getActivity());
        ud.setTitle("修改明細");
        View inflated = getLayoutInflater().inflate(R.layout.layout_update_popup_smuggled, null);
        inflated.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT));
        ud.setView(inflated);
        final TextView prodId = inflated.findViewById(R.id.updateDialogProductId);
        prodId.setText(line.getProduct().getBarCode().toString()); // 产品编号 = id or barcode?
        final EditText qty = inflated.findViewById(R.id.updateDialogQty);
        qty.setText(line.getQuantityScanned().toString());
        final EditText locatorValue = inflated.findViewById(R.id.updateDialogLocatortValue);
        locatorValue.setText(line.getLocator().getNumber().toString());
        locatorValue.setOnKeyListener((view1, keyCode, event) -> {
            if(keyCode == KeyEvent.KEYCODE_DEL && event.getAction() == KeyEvent.ACTION_DOWN){
                supressEdit = true;
                locatorId = 0;
                locatorValue.setText("");
                supressEdit = false;
            }
            if(keyCode == KeyEvent.KEYCODE_ENTER && event.getAction() == KeyEvent.ACTION_UP){

                locatorId = 0;
                locatorNumber = locatorValue.getText().toString();
                if (locatorNumber.length() != 0) {
                    if (mLocators.containsKey(locatorNumber)) {
                        locatorId =  mLocators.get(locatorNumber).getId();
                        supressEdit = true;
                        locatorValue.setText(mLocators.get(locatorNumber).getNumber());
                        supressEdit = false;
                        alertDialog.getButton(AlertDialog.BUTTON_POSITIVE).requestFocus();
                    }
                } else {
                    ((MainActivity)getActivity()).toggleDialog("位置輸入錯誤", false);
                    dialogEditLocatorId = 0;
                    locatorNumber = "";
                    return true;
                }

                if (locatorId != 0) {
                    line.setLocator(mLocators.get(locatorId.toString()));
                } else {
                    ((MainActivity)getActivity()).toggleDialog("找不到該位置數據", false);
                    return true;
                }
                qtyTxt = qty.getText().toString();
                line.setQuantityScanned(Integer.parseInt(qtyTxt));
                mAdapter.notifyDataSetChanged();
            }
            return false;
        });
//        locatorValue.addTextChangedListener(new TextWatcher() {
//            @Override
//            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {}
//            @Override
//            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {}
//            @Override
//            public void afterTextChanged(Editable editable) {
//                if (supressEdit) return;
//                locatorId = 0;
//                String locatorIdStr = editable.toString().replaceAll("\r", "").replaceAll("\n", "");
//                if (locatorIdStr.length() != 0) {
//                    if (mLocators.containsKey(locatorIdStr)) {
//                        locatorId = mLocators.get(locatorIdStr).getLocatorid();
//                        supressEdit = true;
//                        locatorValue.setText(mLocators.get(locatorIdStr).getLocatorvalue());
//                        supressEdit = false;
//                        alertDialog.getButton(AlertDialog.BUTTON_POSITIVE).requestFocus();
//                    }
//                } else {
//                    ((MainActivity)getActivity()).toggleDialog("位置輸入錯誤", false);
//                    locatorId = 0;
//                    locatorValue.setText(mLocators.get(line.getLocatorid().toString()).getLocatorvalue());
//                }
//            }
//        });
        ud.setNegativeButton("確認", new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialog, int whichButton) {

                if (supressEdit) return;
                locatorId = 0;
                locatorNumber = locatorValue.getText().toString();
                if (locatorNumber.length() != 0) {
                    if (mLocators.containsKey(locatorNumber)) {
                        locatorId = mLocators.get(locatorNumber).getId();
                        supressEdit = true;
                        locatorValue.setText(mLocators.get(locatorNumber).getNumber());
                        supressEdit = false;
                        alertDialog.getButton(AlertDialog.BUTTON_POSITIVE).requestFocus();
                    }
                } else {
                    ((MainActivity)getActivity()).toggleDialog("位置輸入錯誤", false);
                    locatorId = 0;
                    locatorNumber = "";
                    return;
                }

                if (locatorId != 0) {
                    line.setLocator(mLocators.get(locatorNumber));
                } else {
                    ((MainActivity)getActivity()).toggleDialog("找不到該位置數據", false);
                    return;
                }
                qtyTxt = qty.getText().toString();
                line.setQuantityScanned(Integer.parseInt(qtyTxt));
                mAdapter.notifyDataSetChanged();
            }
        });
        ud.setPositiveButton("取消", (dialog1, whichButton1) -> dialog1.cancel());
        alertDialog = ud.show();
    }

    public boolean handleKeyEvent(KeyEvent event) {
        switch (event.getKeyCode()) {
            case KeyConstants.KEY_SCAN:
//                if (currentLocatorId != 0) {
                    if (event.getAction() == KeyEvent.ACTION_UP) {
                        buttonScan.callOnClick();
                        return true;
                    }
//                }
            case KeyConstants.KEY_LEFT:
                if (event.getAction() == KeyEvent.ACTION_UP) {
                    getActivity().getSupportFragmentManager().popBackStack();
                }
                return true;
            case KeyConstants.KEY_RIGHT:
            case KeyConstants.KEY_UP:
            case KeyConstants.KEY_DOWN:
            case KeyConstants.KEY_ENT:
                return mAdapter.tryHandleKeyEvent(recyclerView, event.getKeyCode(), event);
            case KeyConstants.KEY_P3:
            case KeyConstants.KEY_F3:
            case KeyConstants.KEY_DOT:
        }
        return false;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}