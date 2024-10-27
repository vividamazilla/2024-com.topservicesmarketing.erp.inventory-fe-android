package com.topservicesmarketing.erp.inventory.ui;

import android.app.DatePickerDialog;
import android.app.Dialog;
import android.content.Context;
import android.icu.util.Calendar;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.topservicesmarketing.erp.inventory.MainActivity;
import com.topservicesmarketing.erp.inventory.R;
import com.topservicesmarketing.erp.inventory.adapter.MovementRecyclerAdapter;
import com.topservicesmarketing.erp.inventory.constants.KeyConstants;
import com.topservicesmarketing.erp.inventory.databinding.FragmentMovementBinding;
import com.topservicesmarketing.erp.inventory.lib.APIManager2Impl;
import com.topservicesmarketing.erp.inventory.lib.APIManager2Interface;
import com.topservicesmarketing.erp.inventory.model.WarehouseMovement;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class MovementFragment extends Fragment {

    private FragmentMovementBinding binding;
    private MovementRecyclerAdapter mAdapter;
    private RecyclerView recyclerView;
    private List<WarehouseMovement> mMovements;
    private String scannedTxt;
    private Button buttonScan, buttonFilter, actionFilter, actionClearFilter;
    private static EditText filterDocumentNumber, filterVendor, filterDateFrom, filterDateTo;
    private static TextView filterVendorTitle;
    private AlertDialog mDialog;
    private boolean supressEdit = false;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        ((MainActivity)getActivity()).toggleFragment(this);

        binding = FragmentMovementBinding.inflate(inflater, container, false);
        View root = binding.getRoot();
        LinearLayout filterLayout = binding.filterLayout;
        recyclerView = binding.recyclerView;
        buttonScan = binding.buttonScan;
        buttonScan.setOnClickListener(view -> {
            AlertDialog.Builder ad = new AlertDialog.Builder(getActivity());
            ad.setTitle("輸入 / 掃描條碼");
            View inflated = getLayoutInflater().inflate(R.layout.layout_scan_popup, null);
            inflated.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT));
            ad.setView(inflated);
            final EditText et = inflated.findViewById(R.id.fragmentDetailDocId);
            et.setOnKeyListener((view1, keyCode, event) -> {
                if(keyCode == KeyEvent.KEYCODE_DEL && event.getAction() == KeyEvent.ACTION_DOWN){
                    supressEdit = true;
                    et.setText("");
                    supressEdit = false;
                }
                if(keyCode == KeyEvent.KEYCODE_ENTER && event.getAction() == KeyEvent.ACTION_UP){
                    scannedTxt = et.getText().toString();
                    for (WarehouseMovement movement: mMovements) {
                        if (movement.getDocumentNumber().equalsIgnoreCase(scannedTxt)) {
                            FragmentTransaction transaction = getActivity().getSupportFragmentManager().beginTransaction();
                            transaction.add(R.id.nav_host_fragment, new MovementDetailFragment(movement), "MovementDetailFragment");
                            transaction.addToBackStack("MovementDetailFragment");
                            transaction.commit();
                            return true;
                        }
                    }
                    ((MainActivity)getActivity()).toggleDialog("找不到單號", false);
                    return true;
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
                    scannedTxt = et.getText().toString().replaceAll("\r", "").replaceAll("\n", "");
                    for (WarehouseMovement movement: mMovements) {
                        if (movement.getDocumentNumber().equalsIgnoreCase(scannedTxt)) {
                            FragmentTransaction transaction = getActivity().getSupportFragmentManager().beginTransaction();
                            // why StockTakeDetailFragment is created instead of MovementDetail? Is it a typo?
                            transaction.add(R.id.nav_host_fragment, new MovementDetailFragment(movement), "MovementDetailFragment");
                            transaction.addToBackStack("MovementDetailFragment");
                            transaction.commit();
                            mDialog.dismiss();
                            return;
                        }
                    }
                }
            });
            ad.setNegativeButton("確認", (dialog, whichButton) -> {
                scannedTxt = et.getText().toString();
                for (WarehouseMovement movement: mMovements) {
                    if (movement.getDocumentNumber().equalsIgnoreCase(scannedTxt)) {
                        FragmentTransaction transaction = getActivity().getSupportFragmentManager().beginTransaction();
                        transaction.add(R.id.nav_host_fragment, new MovementDetailFragment(movement), "MovementDetailFragment");
                        transaction.addToBackStack("MovementDetailFragment");
                        transaction.commit();
                        return;
                    }
                }
                ((MainActivity)getActivity()).toggleDialog("找不到單號", false);
                return;
            });
            ad.setPositiveButton("取消", (dialog, whichButton) -> dialog.cancel());
            mDialog = ad.show();
            mDialog.getButton(AlertDialog.BUTTON_POSITIVE).setTextColor(ContextCompat.getColor(getContext(), R.color.black));
            mDialog.getButton(AlertDialog.BUTTON_NEGATIVE).setTextColor(ContextCompat.getColor(getContext(), R.color.black));
            et.requestFocus();
        });
        buttonFilter = binding.buttonFilter;
        buttonFilter.setOnClickListener(view -> {
            filterLayout.setVisibility(filterLayout.getVisibility() == View.VISIBLE ? View.GONE : View.VISIBLE);
        });
        actionFilter = binding.actionFilter;
        actionFilter.setOnClickListener(view -> {
            InputMethodManager imm = (InputMethodManager)getActivity().getSystemService(Context.INPUT_METHOD_SERVICE);
            imm.hideSoftInputFromWindow(view.getWindowToken(), 0);
            getDataset(null);
        });
        filterDocumentNumber = binding.filterDocId;

        filterVendor = binding.filterVendor;
//        filterVendorTitle = binding.filterVendorTitle;
        filterVendor.setVisibility(View.INVISIBLE); // no need to filter out "供应商"
//        filterVendorTitle.setVisibility(View.INVISIBLE);

        filterDateFrom = binding.filterStartDate;
        filterDateFrom.setOnClickListener(view -> {
            DialogFragment newFragment = new MovementFragment.DatePickerFragment();
            newFragment.show(getActivity().getSupportFragmentManager(), "datePicker");
        });
        filterDateTo = binding.filterEndDate;
        filterDateTo.setOnClickListener(view -> {
            DialogFragment newFragment = new MovementFragment.DateToPickerFragment();
            newFragment.show(getActivity().getSupportFragmentManager(), "dateToPicker");
        });
        actionClearFilter = binding.actionClearFilter;
        actionClearFilter.setOnClickListener(view -> {
            filterDocumentNumber.getText().clear();
//            filterVendor.getText().clear();
            filterDateFrom.getText().clear();
            filterDateTo.getText().clear();
            getDataset(null);
        });
        recyclerView.addItemDecoration(new DividerItemDecoration(getContext(), DividerItemDecoration.VERTICAL));
        int scrollPosition = 0;
        if (recyclerView.getLayoutManager() != null) {
            scrollPosition = ((LinearLayoutManager) recyclerView.getLayoutManager()).findFirstCompletelyVisibleItemPosition();
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
        recyclerView.scrollToPosition(scrollPosition);
        initDataset();
        getDataset(null);
        mAdapter = new MovementRecyclerAdapter(getActivity(), mMovements);
        recyclerView.setAdapter(mAdapter);

        return root;
    }

    private void initDataset() {
        mMovements = new ArrayList<>();
    }

    public void getDataset(WarehouseMovement movement) {
        APIManager2Impl api = ((MainActivity)getActivity()).getAPIManager();
        String filterDocumentNumberStr = filterDocumentNumber.getText().toString().trim();
        String filterDateFromStr = filterDateFrom.getText().toString().trim();
        String filterDateToStr = filterDateFrom.getText().toString().trim();
        api.postMovements(filterDateFromStr, filterDateToStr, "1", "0", filterDocumentNumberStr, new APIManager2Interface.PostMovementsLsn() {
            @Override
            public void onStart() {
                ((MainActivity)getActivity()).toggleProgress(View.VISIBLE);
            }
            @Override
            public void onSuccess(List<WarehouseMovement> movements) {
                ((MainActivity)getActivity()).toggleProgress(View.GONE);
                mMovements.clear();
                mMovements.addAll(movements);
                mAdapter.notifyDataSetChanged();

                if (movement != null) {
                    for (WarehouseMovement m: movements) {
                        if (m.getDocumentNumber().equals(movement.getDocumentNumber())) {
                            FragmentTransaction transaction = getActivity().getSupportFragmentManager().beginTransaction();
                            transaction.add(R.id.nav_host_fragment, new MovementDetailFragment(m), "MovementDetailFragment");
                            transaction.addToBackStack("MovementDetailFragment");
                            transaction.commit();
                            break;
                        }
                    }
                }
            }
            @Override
            public void onFailure(int statusCode, String msg) {
                ((MainActivity)getActivity()).toggleProgress(View.GONE);
                ((MainActivity)getActivity()).toggleDialog(msg, false);
                Toast.makeText(getActivity(), msg, Toast.LENGTH_LONG).show();
            }
        });
    }

    public void createDataset() {
        APIManager2Impl api = ((MainActivity)getActivity()).getAPIManager();
        LocalDateTime myDateObj = LocalDateTime.now();
        DateTimeFormatter myFormatObj = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String formattedDate = myDateObj.format(myFormatObj);
        api.postMovement(formattedDate, new APIManager2Interface.PostMovementDateLsn() {
            @Override
            public void onStart() {
                ((MainActivity)getActivity()).toggleProgress(View.VISIBLE);
            }
            @Override
            public void onSuccess(WarehouseMovement movement) {
                ((MainActivity)getActivity()).toggleProgress(View.GONE);
                mMovements.clear();
                getDataset(movement);
            }
            @Override
            public void onFailure(int statusCode, String msg) {
                ((MainActivity)getActivity()).toggleProgress(View.GONE);
                ((MainActivity)getActivity()).toggleDialog(msg, false);
                Toast.makeText(getActivity(), msg, Toast.LENGTH_LONG).show();
            }
        });
    }

    public static class DatePickerFragment extends DialogFragment implements DatePickerDialog.OnDateSetListener {

        @Override
        public Dialog onCreateDialog(Bundle savedInstanceState) {
            final Calendar c = Calendar.getInstance();
            int year = c.get(Calendar.YEAR);
            int month = c.get(Calendar.MONTH);
            int day = c.get(Calendar.DAY_OF_MONTH);
            return new DatePickerDialog(requireContext(), this, year, month, day);
        }

        public void onDateSet(DatePicker view, int year, int month, int day) {
            filterDateFrom.setText(String.format("%02d", day) + "/" + String.format("%02d", month+1) + "/" + String.format("%04d", year));
        }
    }

    public static class DateToPickerFragment extends DialogFragment implements DatePickerDialog.OnDateSetListener {

        @Override
        public Dialog onCreateDialog(Bundle savedInstanceState) {
            final Calendar c = Calendar.getInstance();
            int year = c.get(Calendar.YEAR);
            int month = c.get(Calendar.MONTH);
            int day = c.get(Calendar.DAY_OF_MONTH);
            return new DatePickerDialog(requireContext(), this, year, month, day);
        }

        public void onDateSet(DatePicker view, int year, int month, int day) {
            filterDateTo.setText(String.format("%02d", day) + "/" + String.format("%02d", month+1) + "/" + String.format("%04d", year));
        }
    }

    public boolean handleKeyEvent(KeyEvent event) {
        switch (event.getKeyCode()) {
            case KeyConstants.KEY_SCAN:
                if (event.getAction() == KeyEvent.ACTION_UP) {
                    buttonScan.callOnClick();
                    return true;
                }
            case KeyConstants.KEY_P3:
            case KeyConstants.KEY_F3:
                if (event.getAction() == KeyEvent.ACTION_UP) {
                    buttonFilter.callOnClick();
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
                return mAdapter.tryHandleKeyEvent(recyclerView, event.getKeyCode(), event);
            case KeyConstants.KEY_ENT:
                actionFilter.callOnClick();
                return true;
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