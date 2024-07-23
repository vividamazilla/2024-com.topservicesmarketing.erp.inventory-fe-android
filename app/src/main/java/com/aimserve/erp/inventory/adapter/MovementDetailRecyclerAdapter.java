package com.aimserve.erp.inventory.adapter;

import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.aimserve.erp.inventory.R;
import com.aimserve.erp.inventory.constants.KeyConstants;
import com.aimserve.erp.inventory.model.LocatorLine;
import com.aimserve.erp.inventory.model.MovementLine;
import com.aimserve.erp.inventory.model.ProductLine;
import com.aimserve.erp.inventory.model.WarehouseMovement;
import com.aimserve.erp.inventory.model.WarehouseMovementLine;
import com.aimserve.erp.inventory.model.WarehouseProduct;
import com.aimserve.erp.inventory.ui.MovementDetailFragment;

import java.util.HashMap;
import java.util.List;

// public class MovementDetailRecyclerAdapter extends RecyclerView.Adapter<MovementDetailRecyclerAdapter.ViewHolder> {
public class MovementDetailRecyclerAdapter extends InputTrackingRecyclerViewAdapter<MovementDetailRecyclerAdapter.ViewHolder> {
    private static final String TAG = "MovementDetailRecyclerAdapter";
    private MovementDetailFragment mContext;
    private List<WarehouseMovementLine> mMovementOutLines, mMovementInLines;
    private List<String> mMovementLinesScanned;
//    private HashMap<String, LocatorLine> mLocators;
    private HashMap<String, WarehouseProduct> mProducts;
    private static int row_index = -1;

    public class ViewHolder extends RecyclerView.ViewHolder {
        private final FrameLayout recyclerLineItemFrameLayout;
        private final TextView recyclerLineItemProductName,
//                recyclerLineItemProductvalue,
                recyclerLineItemQty, recyclerLineItemLocator, recyclerLineItemButtonTitle;
        private final Button recyclerLineItemButton;

        public ViewHolder(View v) {
            super(v);
            v.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    row_index = getAbsoluteAdapterPosition();
                    if ((row_index+1) <= mMovementInLines.size()) {
                        mContext.toggleEdit(mMovementInLines.get(row_index));
                    } else {
                        mContext.toggleEdit(mMovementOutLines.get(row_index-mMovementInLines.size()));
                    }
                }
            });
            v.setOnKeyListener(new View.OnKeyListener() {
                @Override
                public boolean onKey(View v, int keyCode, KeyEvent event) {
                    if (event.getAction() == KeyEvent.ACTION_UP)
                        if (keyCode == KeyConstants.KEY_ENT || keyCode == KeyConstants.KEY_RIGHT) {
                            row_index = getAbsoluteAdapterPosition();
                            mContext.toggleEdit(mMovementInLines.get(row_index));
                            return true;
                        }
                    return false;
                }
            });
            v.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                @Override
                public void onFocusChange(View v, boolean hasFocus) {
                    ColorDrawable selectedDrawable = new ColorDrawable(hasFocus ? 0xFFBDBDBD : 0X00000000);
                    if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN) {
                        v.setBackground(selectedDrawable);
                    } else {
                        v.setBackgroundDrawable(selectedDrawable);
                    }
                }
            });
            recyclerLineItemFrameLayout = v.findViewById(R.id.recyclerLineItemFrameLayout);
            recyclerLineItemProductName = v.findViewById(R.id.recyclerLineItemProductName);
//            recyclerLineItemProductvalue = v.findViewById(R.id.recyclerLineItemProductvalue);
            recyclerLineItemQty = v.findViewById(R.id.recyclerLineItemQty);
            recyclerLineItemLocator = v.findViewById(R.id.recyclerLineItemLocator);
            recyclerLineItemButtonTitle = v.findViewById(R.id.recyclerLineItemButtonTitle);
            recyclerLineItemButtonTitle.setVisibility(View.VISIBLE);
            recyclerLineItemButton = v.findViewById(R.id.recyclerLineItemButton);
            recyclerLineItemButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    int row_index = getAbsoluteAdapterPosition();
                    if ((row_index+1) <= mMovementInLines.size()) {
                        mContext.toggleEdit(mMovementInLines.get(row_index));
                    } else {
                        mContext.toggleEdit(mMovementOutLines.get(row_index-mMovementInLines.size()));
                    }
                }
            });
        }

        public TextView getRecyclerLineItemProductName() {
            return recyclerLineItemProductName;
        }

//        public TextView getRecyclerLineItemProductvalue() {
//            return recyclerLineItemProductvalue;
//        }

        public TextView getRecyclerLineItemQty() {
            return recyclerLineItemQty;
        }

        public TextView getRecyclerLineItemLocator() {
            return recyclerLineItemLocator;
        }

        public TextView getRecyclerLineItemButtonTitle() {
            return recyclerLineItemButtonTitle;
        }

        public FrameLayout getRecyclerLineItemFrameLayout() {
            return recyclerLineItemFrameLayout;
        }
    }

    public MovementDetailRecyclerAdapter(MovementDetailFragment context, List<WarehouseMovementLine> movementOutLInes, List<WarehouseMovementLine> movementInLInes, List<String> movementLinesScanned,
//                                         HashMap<String, LocatorLine> locators,
                                         HashMap<String, WarehouseProduct> products) {
        super(context.getContext());
        mContext = context;
        mMovementOutLines = movementOutLInes;
        mMovementInLines = movementInLInes;
        mMovementLinesScanned = movementLinesScanned;
//        mLocators = locators;
        mProducts = products;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int viewType) {
        View v = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.recycler_line_item, viewGroup, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(ViewHolder viewHolder, final int position) {
        boolean isSelected = position == getSelectedItem();
        ColorDrawable selectedDrawable = new ColorDrawable(isSelected ? 0xFFBDBDBD : 0X00000000);
        if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN) {
            viewHolder.itemView.setBackground(selectedDrawable);
        } else {
            viewHolder.itemView.setBackgroundDrawable(selectedDrawable);
        }
        viewHolder.itemView.setSelected(isSelected);
        if ((position+1) <= mMovementInLines.size()) {
            WarehouseMovementLine m = mMovementInLines.get(position);
            viewHolder.getRecyclerLineItemProductName().setText("名稱: " + m.getProduct_Name());
//            viewHolder.getRecyclerLineItemProductvalue().setText("產品: " + m.getProduct().getBarCode().toString());
            viewHolder.getRecyclerLineItemQty().setText("數量: " + m.getQuantity().toString());
            viewHolder.getRecyclerLineItemLocator().setText("新位置: " + m.getLocatorTo().getNumber().toString());
            viewHolder.getRecyclerLineItemButtonTitle().setText("移入");
        } else {
            WarehouseMovementLine m = mMovementOutLines.get(position-mMovementInLines.size());
            viewHolder.getRecyclerLineItemProductName().setText("名稱: " + m.getProduct_Name());
//            viewHolder.getRecyclerLineItemProductvalue().setText("編號: " + m.getProduct().getBarCode().toString());
            viewHolder.getRecyclerLineItemQty().setText("數量: " +  m.getQuantity().toString());
            viewHolder.getRecyclerLineItemLocator().setText("原位置: " + m.getLocator().getNumber().toString());
            viewHolder.getRecyclerLineItemButtonTitle().setText("移出");
        }
    }

    @Override
    public int getItemCount() {
        return mMovementInLines.size() + mMovementOutLines.size();
    }
}
