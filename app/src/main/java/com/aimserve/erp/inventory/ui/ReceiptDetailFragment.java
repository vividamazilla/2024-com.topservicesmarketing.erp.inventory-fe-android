package com.aimserve.erp.inventory.ui;

import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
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
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.aimserve.erp.inventory.MainActivity;
import com.aimserve.erp.inventory.R;
import com.aimserve.erp.inventory.adapter.ReceiptDetailRecyclerAdapter;
import com.aimserve.erp.inventory.constants.AppConstants;
import com.aimserve.erp.inventory.constants.KeyConstants;
import com.aimserve.erp.inventory.databinding.FragmentReceiptDetailBinding;
import com.aimserve.erp.inventory.lib.APIManager2Impl;
import com.aimserve.erp.inventory.lib.APIManager2Interface;
import com.aimserve.erp.inventory.lib.APIManagerImpl;
import com.aimserve.erp.inventory.lib.APIManagerInterface;
import com.aimserve.erp.inventory.model.LocatorLine;
import com.aimserve.erp.inventory.model.ProductLine;
import com.aimserve.erp.inventory.model.Receipt;
import com.aimserve.erp.inventory.model.ReceiptLine;
import com.aimserve.erp.inventory.model.StockTake;
import com.aimserve.erp.inventory.model.WarehouseLocator;
import com.aimserve.erp.inventory.model.WarehouseProduct;
import com.aimserve.erp.inventory.model.WarehouseReceipt;
import com.aimserve.erp.inventory.model.WarehouseReceiptLine;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;

public class ReceiptDetailFragment extends Fragment {

    private FragmentReceiptDetailBinding binding;
    private ReceiptDetailRecyclerAdapter mAdapter;
    private RecyclerView recyclerView;
    private String mReceiptReference;
//    private Receipt mReceipt;
    private WarehouseReceipt mReceipt;
    private List<WarehouseReceiptLine> mReceiptLines;
    private List<String> mReceiptLinesScanned;
    private HashMap<String, WarehouseProduct> mProducts;
    private EditText receiptDetailReceiptId, receiptDetailClientName, receiptDetailDate;
    private TextView receiptDetailCompleted;
    private Button buttonScan;
    private AlertDialog alertDialog;
    private Integer scannedCnt = 0, locatorId = 0;
    private String locatorNumber;
    private String scannedTxt, qtyTxt;
    private boolean supressEdit = false;

    public ReceiptDetailFragment(WarehouseReceipt receipt) {
        super();
        mReceipt = receipt;
        mReceiptReference = receipt.getReference();
    }

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
//        ReceiptViewModel receiptViewModel = new ViewModelProvider(this).get(ReceiptViewModel.class);
        ((MainActivity)getActivity()).toggleFragment(this);
        binding = FragmentReceiptDetailBinding.inflate(inflater, container, false);
        View root = binding.getRoot();
        receiptDetailReceiptId = binding.receiptDetailDocId;
        receiptDetailClientName = binding.receiptDetailVendor;
        receiptDetailDate = binding.receiptDetailDate;
        receiptDetailCompleted = binding.receiptDetailCompleted;
        buttonScan = binding.buttonScan;
        buttonScan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AlertDialog.Builder ad = new AlertDialog.Builder(getActivity());
                ad.setTitle("輸入 / 掃描條碼");
                View inflated = getLayoutInflater().inflate(R.layout.layout_scan_popup, null);
                inflated.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT));
                ad.setView(inflated);
                final EditText et = inflated.findViewById(R.id.fragmentDetailDocId);
                et.setOnKeyListener(new View.OnKeyListener() {
                    @Override
                    public boolean onKey(View v, int keyCode, KeyEvent event) {
                        if (keyCode == KeyEvent.KEYCODE_DEL && event.getAction() == KeyEvent.ACTION_DOWN) {
                            supressEdit = true;
                            et.setText("");
                            supressEdit = false;
                        }
                        if(keyCode == KeyEvent.KEYCODE_ENTER && event.getAction() == KeyEvent.ACTION_UP){
                            scannedTxt = et.getText().toString().replaceAll("\r", "").replaceAll("\n", "");

                            for (WarehouseReceiptLine line: mReceiptLines) {
                                if (line.getProduct().getBarCode().equalsIgnoreCase(scannedTxt)) {
                                    if (!mReceiptLinesScanned.contains(scannedTxt.toLowerCase(Locale.ROOT))) {
                                        scannedCnt++;
                                        receiptDetailCompleted.setText("完成: " + scannedCnt + "/" + mReceiptLines.size());
                                        mReceiptLinesScanned.add(scannedTxt);
                                        mAdapter.notifyDataSetChanged();
                                    }
                                    toggleEdit(line, false);
                                    return true;
                                }
                            }
                            ((MainActivity)getActivity()).toggleDialog("找不到產品", false);
                        }
                        return false;
                    }
                });
                ad.setNegativeButton("確認", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int whichButton) {
                        scannedTxt = et.getText().toString().replaceAll("\r", "").replaceAll("\n", "");

                        for (WarehouseReceiptLine line: mReceiptLines) {
                            if (line.getProduct().getBarCode().equalsIgnoreCase(scannedTxt)) {
                                if (!mReceiptLinesScanned.contains(scannedTxt.toLowerCase(Locale.ROOT))) {
                                    scannedCnt++;
                                    receiptDetailCompleted.setText("完成: " + scannedCnt + "/" + mReceiptLines.size());
                                    mReceiptLinesScanned.add(scannedTxt);
                                    mAdapter.notifyDataSetChanged();
                                }
                                toggleEdit(line, false);
                                return;
                            }
                        }
                        ((MainActivity)getActivity()).toggleDialog("找不到產品", false);
                    }
                });
                ad.setPositiveButton("取消", (dialog, whichButton) -> dialog.cancel());
                ad.show();
                et.requestFocus();
            }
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
        getDataset(mReceiptReference);
        mAdapter = new ReceiptDetailRecyclerAdapter(this, mReceiptLines, mReceiptLinesScanned, mProducts);
        recyclerView.setAdapter(mAdapter);
        return root;
    }

    private void initDataset() {
        mReceiptLines = new ArrayList<>();
        mReceiptLinesScanned = new ArrayList<>();
//        mLocators = new ArrayList<>();
//        mLocators = new HashMap<>();
        SharedPreferences sharedPreferences = getActivity().getSharedPreferences(AppConstants.APP_SHAREDPREF, getActivity().MODE_PRIVATE);
//        String j = sharedPreferences.getString(AppConstants.APP_SHAREDPREF_LOCATORS_JSON, "[]");
//        try {
//            List<LocatorLine> _locators = new ObjectMapper().readValue(j, new TypeReference<List<LocatorLine>>(){});
//            for (LocatorLine locator: _locators) {
//                mLocators.put(locator.getLocatorvalue(), locator);
//                mLocators.put(locator.getLocatorid().toString(), locator);
//            }
//        } catch (IOException e) {
//            ((MainActivity)getActivity()).toggleDialog(e.getLocalizedMessage(), false);
//            e.printStackTrace();
//        }
        mProducts = new HashMap<>();
        String j = sharedPreferences.getString(AppConstants.APP_SHAREDPREF_PRODUCTS_JSON, "[]");
        try {
            List<WarehouseProduct> _products = new ObjectMapper().readValue(j, new TypeReference<List<WarehouseProduct>>(){});
            for (WarehouseProduct product: _products) {
//                mProducts.put(product.getProductvalue(), product);
//                mProducts.put(product.getId().toString(), product);
                mProducts.put(product.getBarCode(), product);
            }
        } catch (IOException e) {
            ((MainActivity)getActivity()).toggleDialog(e.getLocalizedMessage(), false);
            e.printStackTrace();
        }
    }

    private void getDataset(String mReceiptReference) {
        APIManager2Impl api = ((MainActivity)getActivity()).getAPIManager();
        api.getReceiptLines(mReceiptReference, new APIManager2Interface.GetReceiptLinesLsn() {
            @Override
            public void onStart() {
                ((MainActivity)getActivity()).toggleProgress(View.VISIBLE);
            }
            @Override
            public void onSuccess(List<WarehouseReceiptLine> receiptLines) {
                ((MainActivity)getActivity()).toggleProgress(View.GONE);
                receiptDetailReceiptId.setText(mReceipt.getDocumentNumber().toString());
                receiptDetailClientName.setText(mReceipt.getClient_Name());
                receiptDetailDate.setText(mReceipt.getReceiptDate().toString());
//                mReceipt = receipt;
                // QuantityScanned returned is null
                for (WarehouseReceiptLine l : receiptLines){
                    l.setQuantityScanned(0);
                }
                mReceiptLines.clear();
                mReceiptLines.addAll(receiptLines);
                receiptDetailCompleted.setText("完成: " + scannedCnt + "/" + mReceiptLines.size());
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

    public void completeDataset() {
        APIManager2Impl api = ((MainActivity)getActivity()).getAPIManager();
        api.completeReceipt(mReceiptReference, new APIManager2Interface.CompleteReceiptLsn() {
            @Override
            public void onStart() {
                ((MainActivity)getActivity()).toggleProgress(View.VISIBLE);
            }
            @Override
            public void onSuccess() {
                ReceiptFragment rf = (ReceiptFragment) getActivity().getSupportFragmentManager().findFragmentByTag("ReceiptFragment");
                rf.getDataset();
                ((MainActivity)getActivity()).toggleProgress(View.GONE);
                ((MainActivity)getActivity()).toggleDialog("完成", true);
                getActivity().getSupportFragmentManager().popBackStackImmediate();
            }
            @Override
            public void onFailure(int statusCode, String msg) {
                getDataset(mReceiptReference);
                ((MainActivity)getActivity()).toggleProgress(View.GONE);
                ((MainActivity)getActivity()).toggleDialog(msg, false);
            }
        });
    }

//    public void submitDataset() {
//        APIManager2Impl api = ((MainActivity)getActivity()).getAPIManager();
//        try {
//            mReceipt.setLines(mReceiptLines);
//            api.postReceipt(mReceipt, new APIManagerInterface.PostReceiptLsn() {
//                @Override
//                public void onStart() {
//                    ((MainActivity)getActivity()).toggleProgress(View.VISIBLE);
//                }
//                @Override
//                public void onSuccess() {
//                    ((MainActivity)getActivity()).toggleProgress(View.GONE);
//                    completeDateset();
//                }
//                @Override
//                public void onFailure(int statusCode, String msg) {
//                    ((MainActivity)getActivity()).toggleProgress(View.GONE);
//                    ((MainActivity)getActivity()).toggleDialog(msg, false);
//                }
//            });
//        } catch (JsonProcessingException e) {
//            e.printStackTrace();
//            ((MainActivity)getActivity()).toggleDialog("Exception", false);
//            Toast.makeText(getActivity(), "Exception", Toast.LENGTH_LONG).show();
//        }
//    }

    public void toggleEdit(WarehouseReceiptLine line, boolean isAdd) {
        locatorId = line.getLocator().getId();
        AlertDialog.Builder ud = new AlertDialog.Builder(getActivity());
        ud.setTitle(isAdd ? "新建明細" : "修改明細");
        View inflated = getLayoutInflater().inflate(R.layout.layout_update_popup, null);
        inflated.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT));
        ud.setView(inflated);
        final TextView prodId = inflated.findViewById(R.id.updateDialogProductId);
        prodId.setText(line.getProduct().getBarCode().toString()); // 产品编号 = id or barcode?
        final TextView expectQty = inflated.findViewById(R.id.updateDialogExpectQty);
        expectQty.setText(line.getQuantityExpected().toString());
        final EditText qty = inflated.findViewById(R.id.updateDialogQty);
//        System.out.println(line);
        qty.setText(line.getQuantityScanned().toString()); // QuantityScanned is null
        final EditText locatorValue = inflated.findViewById(R.id.updateDialogLocatortValue);
        if (line.getLocator().getId().intValue() != 0) locatorValue.setText(line.getLocator().getNumber());
//            locatorValue.setText(mLocators.get(line.getLocatorid().toString()).getLocatorvalue());
//        locatorValue.setOnKeyListener((view1, keyCode, event) -> {
//            if(keyCode == KeyEvent.KEYCODE_DEL && event.getAction() == KeyEvent.ACTION_DOWN){
//                supressEdit = true;
//                locatorId = 0;
//                locatorValue.setText("");
//                supressEdit = false;
//            }
//            if(keyCode == KeyEvent.KEYCODE_ENTER && event.getAction() == KeyEvent.ACTION_UP){
//                if (isAdd) {
//                    for (WarehouseReceiptLine l: mReceiptLines) {
//                        if (l.getLocator().getId().intValue() == line.getLocator().getId().intValue()
//                                && l.getProduct().getId().intValue() == line.getProduct().getId().intValue()) {
//                            if (l != line) ((MainActivity)getActivity()).toggleDialog("目標位置已有該產品，無法新建", false);
//                            return true;
//                        }
//                    }
//                }
//                if (locatorId != 0) {
//                    // To be altered: how to set up the locator of a receiptLine? Provide an object or an int?
//                    WarehouseLocator newLocator = new WarehouseLocator();
//                    newLocator.setId(locatorId);
//                    line.setLocator(newLocator);
//                    locatorValue.setText(""); // To be added, don't have information of locators at local
//                } else {
//                    ((MainActivity)getActivity()).toggleDialog("找不到該位置數據", false);
//                    return true;
//                }
//                qtyTxt = qty.getText().toString();
//                line.setQuantityScanned(Integer.parseInt(qtyTxt));
//                if (isAdd) {
//                    mReceiptLines.add(line);
//                }
//                mAdapter.notifyDataSetChanged();
//            }
//            return false;
//        });
//        locatorValue.addTextChangedListener(new TextWatcher() {
//            @Override
//            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {}
//            @Override
//            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {}
//            @Override
//            public void afterTextChanged(Editable editable) {
//                // don't have information of locators at local, cannot check
//                if (supressEdit) return;
//                locatorId = 0;
//                String locatorIdStr = editable.toString().replaceAll("\r", "").replaceAll("\n", "");
//                if (locatorIdStr.length() != 0) {
//                    if (mLocators.containsKey(locatorIdStr)) {
//                        locatorId =  mLocators.get(locatorIdStr).getLocatorid();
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
                if (isAdd) {
                    for (WarehouseReceiptLine l: mReceiptLines) {
                        if (l.getLocator().getId().intValue() == line.getLocator().getId().intValue()
                            && l.getProduct().getId().intValue() == line.getProduct().getId().intValue()) {
                            if (l != line) ((MainActivity)getActivity()).toggleDialog("目標位置已有該產品，無法新建", false);
                            return;
                        }
                    }
                }
                if (locatorId != 0) {
                    // To be altered: how to set up the locator of a receiptLine? Provide an object or an int?
                    WarehouseLocator newLocator = new WarehouseLocator();
                    newLocator.setId(locatorId);
                    newLocator.setNumber(locatorValue.getText().toString());
                    line.setLocator(newLocator);
                } else {
                    ((MainActivity)getActivity()).toggleDialog("找不到該位置數據", false);
                    return;
                }
                qtyTxt = qty.getText().toString();
                line.setQuantityScanned(Integer.parseInt(qtyTxt));
                if (isAdd) {
                    mReceiptLines.add(line);
                }
                mAdapter.notifyDataSetChanged();
            }
        });
        ud.setPositiveButton("取消", (dialog1, whichButton1) -> dialog1.cancel());
        if (!isAdd) ud.setNeutralButton("新建", (dialog1, whichButton) -> {
            if (locatorId != 0) {
                // To be altered: how to set up the locator of a receiptLine? Provide an object or an int?
                WarehouseLocator newLocator = new WarehouseLocator();
                newLocator.setId(locatorId);
                line.setLocator(newLocator);
//                line.setLocatorid(locatorId);
            } else {
                ((MainActivity)getActivity()).toggleDialog("找不到該位置數據", false);
                return;
            }
            qtyTxt = qty.getText().toString();
            line.setQuantityScanned(Integer.parseInt(qtyTxt));
            mAdapter.notifyDataSetChanged();
            dialog1.cancel();
//            ReceiptLine newLine = new ReceiptLine();
//            newLine.setExpectedqty(0);
//            newLine.setProductvalue(line.getProductvalue());
//            newLine.setProductname(line.getProductname());
//            newLine.setLocatorid(0);
//            newLine.setProductid(line.getProductid());
//            newLine.setLineno(line.getLineno());
//            newLine.setPolineid(0);
//            newLine.setReceiptlineid(0);
//            newLine.setScanqty(0);
            WarehouseReceiptLine newLine = new WarehouseReceiptLine();
            newLine.setQuantityExpected(0);
            newLine.setProduct(line.getProduct());
            newLine.setProduct_Name(line.getProduct_Name());
            newLine.setLocator(line.getLocator());
            newLine.setReceipt(line.getReceipt());
            newLine.setQuantityScanned(0);
            newLine.setLineNumber(line.getLineNumber());
            toggleEdit(newLine, true);
        });
        alertDialog = ud.show();
    }

    public boolean handleKeyEvent(KeyEvent event) {
        switch (event.getKeyCode()) {
            case KeyConstants.KEY_SCAN:
//                if (locatorId != 0) {
                    if (event.getAction() == KeyEvent.ACTION_UP) {
                        buttonScan.callOnClick();
//                    }
                    return true;
                    }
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