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
import com.topservicesmarketing.erp.inventory.adapter.MovementDetailRecyclerAdapter;
import com.topservicesmarketing.erp.inventory.constants.AppConstants;
import com.topservicesmarketing.erp.inventory.constants.KeyConstants;
import com.topservicesmarketing.erp.inventory.databinding.FragmentMovementDetailBinding;
import com.topservicesmarketing.erp.inventory.lib.APIManager2Impl;
import com.topservicesmarketing.erp.inventory.lib.APIManager2Interface;
import com.topservicesmarketing.erp.inventory.model.WarehouseLocator;
import com.topservicesmarketing.erp.inventory.model.WarehouseMovement;
import com.topservicesmarketing.erp.inventory.model.WarehouseMovementLine;
import com.topservicesmarketing.erp.inventory.model.WarehouseProduct;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

public class MovementDetailFragment extends Fragment {

    private FragmentMovementDetailBinding binding;
    private MovementDetailRecyclerAdapter mAdapter;
    private RecyclerView recyclerView;
//    private Integer mMovementId;
    private String mMovementReference;
    private WarehouseMovement mMovementHeader, mMovement;
    private List<WarehouseMovementLine> mMovementOutLines, mMovementInLines, mMovementLines;
    private List<String> mMovementLinesScanned;
    private HashMap<String, WarehouseLocator> mLocators;
    private HashMap<String, WarehouseProduct> mProducts;
    private EditText movementDetailMovementId, movementDetailCurrentLocatorValue, movementDetailDate;
    private TextView movementDetailCompleted;
    private Button buttonScan;
    private AlertDialog alertDialog;
    private Integer dialogEditLocatorId = 0, currentLocatorId = 0;
    private String locatorNumber;
    private String scannedTxt, qtyTxt;
    private boolean supressEdit = false;
    private boolean supressDialog = false;
    private boolean stateMoveIn = false;

    public MovementDetailFragment(WarehouseMovement movementHeader) {
        super();
        mMovementHeader = movementHeader;
        mMovementReference = movementHeader.getReference();
//        mMovementId = movementHeader.getId();
    }

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        ((MainActivity)getActivity()).toggleFragment(this);
        binding = FragmentMovementDetailBinding.inflate(inflater, container, false);
        View root = binding.getRoot();
        movementDetailMovementId = binding.movementDetailDocId;
        movementDetailMovementId.setText(mMovementHeader.getDocumentNumber());
        movementDetailCurrentLocatorValue = binding.movementDetailCurrentLocatorValue;
        movementDetailCurrentLocatorValue.setSelectAllOnFocus(true);
        movementDetailCurrentLocatorValue.setOnKeyListener((view, keyCode, event) -> {
            if(keyCode == KeyEvent.KEYCODE_DEL && event.getAction() == KeyEvent.ACTION_DOWN){
                supressEdit = true;
                currentLocatorId = 0;
                movementDetailCurrentLocatorValue.setText("");
                supressEdit = false;
            }
            return false;
        });
        movementDetailCurrentLocatorValue.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {
            }
            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {}
            @Override
            public void afterTextChanged(Editable editable) {
                if (supressEdit) return;
                supressEdit = true;
                currentLocatorId = 0;
                String locatorIdStr = editable. toString().replaceAll("\r", "").replaceAll("\n", "");
                if (locatorIdStr.length() != 0) {
                    if (mLocators.containsKey(locatorIdStr)) {
                        currentLocatorId = mLocators.get(locatorIdStr).getId();
                        supressEdit = true;
                        movementDetailCurrentLocatorValue.setText(mLocators.get(locatorIdStr).getNumber());
                        supressEdit = false;
                        movementDetailCurrentLocatorValue.clearFocus();
                        toggleDialogScan();
                    }
                } else {
                    ((MainActivity)getActivity()).toggleDialog("位置輸入錯誤", false);
                    currentLocatorId = 0;
                    movementDetailCurrentLocatorValue.setText("");
                }
                supressEdit = false;
            }
        });

        movementDetailCurrentLocatorValue.requestFocus();
        movementDetailDate = binding.movementDetailDate;
        movementDetailDate.setText(mMovementHeader.getMovementDate().toString());
        movementDetailCompleted = binding.movementDetailCompleted;
        buttonScan = binding.buttonScan;
        buttonScan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                toggleDialogScan();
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
        getDataset(mMovementReference);
        mAdapter = new MovementDetailRecyclerAdapter(this, mMovementOutLines, mMovementInLines, mMovementLinesScanned, mProducts);
        recyclerView.setAdapter(mAdapter);

        return root;
    }

    private void toggleDialogScan() {
        if (supressDialog) {
            return;
        }
        locatorNumber = movementDetailCurrentLocatorValue.getText().toString();
        if (locatorNumber.length() != 0) {
            if (mLocators.containsKey(locatorNumber)) {
                currentLocatorId =  mLocators.get(locatorNumber).getId();
                supressEdit = true;
                movementDetailCurrentLocatorValue.setText(mLocators.get(locatorNumber).getNumber());
                supressEdit = false;
            }
        } else {
            ((MainActivity)getActivity()).toggleDialog("位置輸入錯誤", false);
            currentLocatorId = 0;
            locatorNumber = "";
//                    locatorValue.setText(mLocators.get(line.getLocatorid().toString()).getLocatorvalue());
            movementDetailCurrentLocatorValue.setText("");
        }

        if (currentLocatorId == 0) {
            ((MainActivity)getActivity()).toggleDialog("請先輸入當前位置", false);
            return;
        }
        supressDialog = true;
        AlertDialog.Builder ad = new AlertDialog.Builder(getActivity());
        ad.setTitle("輸入 / 掃描條碼 " + (stateMoveIn ? "(移入)" : "(移出)"));
        View inflated = getLayoutInflater().inflate(R.layout.layout_scan_popup, null);
        inflated.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT));
        ad.setView(inflated);
        final EditText et = inflated.findViewById(R.id.fragmentDetailDocId);
        et.setOnKeyListener((view1, keyCode, event) -> {
            if(keyCode == KeyEvent.KEYCODE_DEL && event.getAction() == KeyEvent.ACTION_DOWN){
                supressEdit = true;
                currentLocatorId = 0;
                et.setText("");
                supressEdit = false;
            }
            if(keyCode == KeyEvent.KEYCODE_ENTER && event.getAction() == KeyEvent.ACTION_UP){
                processScannedText(et);
            }
            return false;
        });
        et.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {}
            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {}
            @Override
            public void afterTextChanged(Editable editable) {
                if (supressEdit) return;
                processScannedText(et);
            }
        });
        ad.setNegativeButton("取消", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int whichButton) {
                dialog.cancel();
                movementDetailCurrentLocatorValue.requestFocus();
            }
        });
        ad.setNeutralButton(stateMoveIn ? "移出" : "移入", new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialog, int whichButton) {
                stateMoveIn = !stateMoveIn;
                dialog.dismiss();
                toggleDialogScan();
            }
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

    private void processScannedText(EditText et) {

        scannedTxt = et.getText().toString().replaceAll("\r", "").replaceAll("\n", "");
        if (scannedTxt.length() != 0) {
            if (mProducts.containsKey(scannedTxt)) {
                if (stateMoveIn) {
                    boolean has = false;
                    for (WarehouseMovementLine line: mMovementInLines) {
                        if (line.getProduct().getBarCode().equalsIgnoreCase(mProducts.get(scannedTxt).getBarCode())
                                && line.getLocatorTo().getNumber().equalsIgnoreCase(locatorNumber)) {
                            line.setQuantityIn(line.getQuantityIn()+1);
                            line.setQuantity(line.getQuantityIn());
                            mAdapter.notifyDataSetChanged();
                            notifyMovementLinesItemChanged();
                            has = true;
                        }
                    }
                    if (!has) {
                        WarehouseMovementLine m = new WarehouseMovementLine(mProducts.get(scannedTxt));
                        m.setProduct_Name(mProducts.get(scannedTxt).getName());
                        m.setMovement(mMovement.getId());
                        m.setQuantityIn(1);
                        m.setQuantity(m.getQuantityIn());
                        if (mLocators.containsKey(locatorNumber)) {
                            m.setLocatorTo(mLocators.get(locatorNumber));
                        }
                        m.setActive(1);
                        m.setMade(new Timestamp(System.currentTimeMillis()).getTime());
                        mMovementInLines.add(m);
                        mMovementLines.add(m);
                        mAdapter.notifyDataSetChanged();
                        notifyMovementLinesItemChanged();
                    }
                } else {
                    boolean has = false;
                    for (WarehouseMovementLine line: mMovementOutLines) {
                        if (line.getProduct().getBarCode().equalsIgnoreCase(mProducts.get(scannedTxt).getBarCode())
                                && line.getLocator().getNumber().equalsIgnoreCase(locatorNumber)) {
                            line.setQuantityOut(line.getQuantityOut()+1);
                            line.setQuantity(line.getQuantityOut());
                            mAdapter.notifyDataSetChanged();
                            notifyMovementLinesItemChanged();
                            has = true;
                        }
                    }
                    if (!has) {
                        WarehouseMovementLine m = new WarehouseMovementLine(mProducts.get(scannedTxt));
                        m.setProduct_Name(mProducts.get(scannedTxt).getName());
                        m.setMovement(mMovement.getId());
                        m.setQuantityOut(1);
                        m.setQuantity(m.getQuantityOut());
                        if (mLocators.containsKey(locatorNumber)){
                            m.setLocator(mLocators.get(locatorNumber));
                        }
                        m.setActive(1);
                        m.setMade(new Timestamp(System.currentTimeMillis()).getTime());
                        mMovementOutLines.add(m);
                        mMovementLines.add(m);
                        mAdapter.notifyDataSetChanged();
                        notifyMovementLinesItemChanged();
                    }
                }
                et.setText("");
                ((MainActivity)getActivity()).toggleToast("成功");
            }
        }
    }

    private void initDataset() {
        mMovementOutLines = new ArrayList<>();
        mMovementInLines = new ArrayList<>();
        mMovementLines = new ArrayList<>();
        mMovementLinesScanned = new ArrayList<>();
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

    private void getDataset(String movementReference) {
        APIManager2Impl api = ((MainActivity)getActivity()).getAPIManager();
        api.getMovementLines(movementReference, new APIManager2Interface.GetMovementLinesLsn() {
            @Override
            public void onStart() {
                ((MainActivity)getActivity()).toggleProgress(View.VISIBLE);
            }
            @Override
            public void onSuccess(WarehouseMovement movement) {
                ((MainActivity)getActivity()).toggleProgress(View.GONE);
                mMovement = movement;
                mMovementOutLines.addAll(movement.getOutLines());
                mMovementInLines.addAll(movement.getInLines());
                mMovementLines.addAll(movement.getLines());
                mAdapter.notifyDataSetChanged();
                movementDetailCompleted.setText("完成: " + getMovementInLinesItemCount() + "/" + getMovementOutLinesItemCount());
            }
            @Override
            public void onFailure(int statusCode, String msg) {
                ((MainActivity)getActivity()).toggleProgress(View.GONE);
                ((MainActivity)getActivity()).toggleDialog(msg, false);
                Toast.makeText(getActivity(), msg, Toast.LENGTH_LONG).show();
            }
        });
    }

    private Integer getMovementOutLinesItemCount() {
        int x = 0;
        for (WarehouseMovementLine m: mMovementOutLines) {
            x += m.getQuantityOut();
        }
        return x;
    }

    private Integer getMovementInLinesItemCount() {
        int x = 0;
        for (WarehouseMovementLine m: mMovementInLines) {
            x += m.getQuantityIn();
        }
        return x;
    }

    private boolean checkDataset() {
        if (getMovementInLinesItemCount().intValue() != getMovementOutLinesItemCount().intValue()) {
            ((MainActivity)getActivity()).toggleDialog("移倉出入物品數量不一致", false);
            return false;
        }
        HashMap<String, Integer> out = new HashMap<>();
        for (WarehouseMovementLine line: mMovementOutLines) {
              String pid = line.getProduct().getId().toString();
            out.put(pid, out.containsKey(pid) ? out.get(pid) + line.getQuantity() : line.getQuantity());
        }
        HashMap<String, Integer> in = new HashMap<>();
        for (WarehouseMovementLine line: mMovementInLines) {
            String pid = line.getProduct().getId().toString();
            in.put(pid, in.containsKey(pid) ? in.get(pid) + line.getQuantity() : line.getQuantity());
        }
        Iterator<String> it = out.keySet().iterator();
        while (it.hasNext()) {
            String pid = it.next();
            if (!in.containsKey(pid) || in.get(pid).intValue() != out.get(pid).intValue()) {
                return false;
            }
        }
        mMovement.setOutLines(mMovementOutLines);
        mMovement.setInLines(mMovementInLines);
        mMovement.setLines(mMovementLines);
        return true;
    }

    private void notifyMovementLinesItemChanged() {
        movementDetailCompleted.setText("完成: " + getMovementInLinesItemCount() + "/" + getMovementOutLinesItemCount());
    }

    public void completeDataset() {
        APIManager2Impl api = ((MainActivity)getActivity()).getAPIManager();
        api.completeMovement(mMovementReference, new APIManager2Interface.CompleteMovementLsn() {
            @Override
            public void onStart() {
                ((MainActivity)getActivity()).toggleProgress(View.VISIBLE);
            }
            @Override
            public void onSuccess() {
                MovementFragment mf = (MovementFragment) getActivity().getSupportFragmentManager().findFragmentByTag("MovementFragment");
                mf.getDataset(null);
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
        if (!checkDataset()) {
            return;
        }

        APIManager2Impl api = ((MainActivity)getActivity()).getAPIManager();
        api.updateMovement(mMovement, new APIManager2Interface.UpdateMovementLsn() {
            @Override
            public void onStart() {
                ((MainActivity)getActivity()).toggleProgress(View.VISIBLE);
            }
            @Override
            public void onSuccess() {
                ((MainActivity)getActivity()).toggleProgress(View.GONE);
                completeDataset();
            }
            @Override
            public void onFailure(int statusCode, String msg) {
                ((MainActivity)getActivity()).toggleProgress(View.GONE);
                ((MainActivity)getActivity()).toggleDialog(msg, false);
            }
        });

    }

    public void toggleEdit(WarehouseMovementLine line) {
//        dialogEditLocatorId = line.getLocator().getId(); // error, have to consider 移出 and 移入, store in two objects: locator and locatorTo, one can be null
        dialogEditLocatorId = (line.getLocator() != null ? line.getLocator().getId() : line.getLocatorTo().getId());
        locatorNumber = mLocators.get(dialogEditLocatorId.toString()).getNumber();
        AlertDialog.Builder ud = new AlertDialog.Builder(getActivity());
        ud.setTitle("修改明細");
        View inflated = getLayoutInflater().inflate(R.layout.layout_update_popup_smuggled, null);
        inflated.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT));
        ud.setView(inflated);
        final TextView prodId = inflated.findViewById(R.id.updateDialogProductId); // prodId -> 产品编号？
        prodId.setText(line.getProduct_Name()); // every instances except name are null
        final EditText qty = inflated.findViewById(R.id.updateDialogQty);
        qty.setText(line.getQuantity().toString());
        final EditText locatorValue = inflated.findViewById(R.id.updateDialogLocatortValue);
        locatorValue.setText(line.getLocator() != null ? line.getLocator().getNumber().toString() : line.getLocatorTo().getNumber().toString());
        locatorValue.setOnKeyListener((view1, keyCode, event) -> {
            if(keyCode == KeyEvent.KEYCODE_DEL && event.getAction() == KeyEvent.ACTION_DOWN){
                supressEdit = true;
                dialogEditLocatorId = 0;
                locatorValue.setText("");
                supressEdit = false;
            }
            if(keyCode == KeyEvent.KEYCODE_ENTER && event.getAction() == KeyEvent.ACTION_UP){

                dialogEditLocatorId = 0;
                locatorNumber = locatorValue.getText().toString();
                if (locatorNumber.length() != 0) {
                    if (mLocators.containsKey(locatorNumber)) {
                        dialogEditLocatorId =  mLocators.get(locatorNumber).getId();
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

                if (dialogEditLocatorId != 0) {
                    if (line.getLocator() != null){
                        line.setLocator(mLocators.get(dialogEditLocatorId.toString()));
                    }else{
                        line.setLocatorTo(mLocators.get(dialogEditLocatorId.toString()));
                    }
                    locatorValue.setText(locatorNumber);
                } else {
                    ((MainActivity)getActivity()).toggleDialog("找不到該位置數據", false);
                    return true;
                }
                qtyTxt = qty.getText().toString();
//                line.setMovementqty(Integer.parseInt(qtyTxt));
                line.setQuantity(Integer.parseInt(qtyTxt));
                mAdapter.notifyDataSetChanged();
                notifyMovementLinesItemChanged();
            }
            return false;
        });
//        locatorValue.addTextChangedListener(new TextWatcher() {
//            @Override
//            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {}
//            @Override
//            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
//            }
//            @Override
//            public void afterTextChanged(Editable editable) {
//                if (supressEdit) return;
//                dialogEditLocatorId = 0;
//                String locatorIdStr = editable.toString().replaceAll("\r", "").replaceAll("\n", "");
//                if (locatorIdStr.length() != 0) {
//                    try {
//                        Integer.parseInt(locatorIdStr);
//                    } catch (NumberFormatException e) {
//                        return;
//                    }
//                     To be fixed: have no infromation about locators at local
//                    if (mLocators.containsKey(locatorIdStr)) {
//                        dialogEditLocatorId = mLocators.get(locatorIdStr).getLocatorid();
//                        supressEdit = true;
//                        locatorValue.setText(mLocators.get(locatorIdStr).getLocatorvalue());
//                        supressEdit = false;
//                        alertDialog.getButton(AlertDialog.BUTTON_POSITIVE).requestFocus();
//                    }
//                } else {
//                    ((MainActivity)getActivity()).toggleDialog("位置輸入錯誤", false);
//                    dialogEditLocatorId = 0;
//                    locatorValue.setText(mLocators.get(line.getLocatorid().toString()).getLocatorvalue());
//                }
//            }
//        });
        ud.setNegativeButton("確認", new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialog, int whichButton) {

                if (supressEdit) return;
                dialogEditLocatorId = 0;
//                locatorNumber = editable.toString().replaceAll("\r", "").replaceAll("\n", "");
                locatorNumber = locatorValue.getText().toString();
                if (locatorNumber.length() != 0) {
                    if (mLocators.containsKey(locatorNumber)) {
                        dialogEditLocatorId =  mLocators.get(locatorNumber).getId();
                        supressEdit = true;
                        locatorValue.setText(mLocators.get(locatorNumber).getNumber());
                        supressEdit = false;
                        alertDialog.getButton(AlertDialog.BUTTON_POSITIVE).requestFocus();
                    }
                } else {
                    ((MainActivity)getActivity()).toggleDialog("位置輸入錯誤", false);
                    dialogEditLocatorId = 0;
                    locatorNumber = "";
                    return;
                }

                if (dialogEditLocatorId != 0) {
                    if (line.getLocator() != null){
                        line.setLocator(mLocators.get(locatorNumber));
                    }else{
                        line.setLocatorTo(mLocators.get(locatorNumber));
                    }
                    locatorValue.setText(locatorNumber);
                } else {
                    ((MainActivity)getActivity()).toggleDialog("找不到該位置數據", false);
                    return;
                }
                qtyTxt = qty.getText().toString();
                line.setQuantity(Integer.parseInt(qtyTxt));
                mAdapter.notifyDataSetChanged();
                notifyMovementLinesItemChanged();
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