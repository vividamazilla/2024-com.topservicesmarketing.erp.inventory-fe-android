package com.topservicesmarketing.erp.inventory.lib;

import com.topservicesmarketing.erp.inventory.model.UserTokenDto;
import com.topservicesmarketing.erp.inventory.model.WarehouseLocator;
import com.topservicesmarketing.erp.inventory.model.WarehouseMovement;
import com.topservicesmarketing.erp.inventory.model.WarehouseProduct;
import com.topservicesmarketing.erp.inventory.model.WarehouseReceipt;
import com.topservicesmarketing.erp.inventory.model.WarehouseReceiptLine;
import com.topservicesmarketing.erp.inventory.model.WarehouseShipment;
import com.topservicesmarketing.erp.inventory.model.WarehouseShipmentLine;
import com.topservicesmarketing.erp.inventory.model.WarehouseStockTake;
import com.topservicesmarketing.erp.inventory.model.WarehouseStockTakeLine;

import java.util.List;

public interface APIManager2Interface {
    void postLogin(String username, String password, APIManager2Interface.PostLoginLsn lsn);
    interface PostLoginLsn {
        void onStart();
        void onSuccess(UserTokenDto token);
        void onFailure(int statusCode, String msg);
    }

    void getProducts(String keyword, String active, String clientName, String complete, String documnetNumber, APIManager2Interface.GetProductLsn lsn);
    interface GetProductLsn {
        void onStart();
        void onSuccess(List<WarehouseProduct> products);
        void onFailure(int statusCode, String msg);
    }

    void getLocators(APIManager2Interface.GetLocatorLsn lsn);
    interface GetLocatorLsn {
        void onStart();
        void onSuccess(List<WarehouseLocator> Locators);
        void onFailure(int statusCode, String msg);
    }

    void postReceipts(String date_from, String date_to, String active, String clientName, String complete, String documentNumber, APIManager2Interface.PostReceiptsLsn lsn);
    interface PostReceiptsLsn {
        void onStart();
        void onSuccess(List<WarehouseReceipt> receipts);
        void onFailure(int statusCode, String msg);
    }

    void getReceiptLines(String reference, APIManager2Interface.GetReceiptLinesLsn lsn);
    interface GetReceiptLinesLsn {
        void onStart();
        void onSuccess(List<WarehouseReceiptLine> lines);
        void onFailure(int statusCode, String msg);
    }

    void updateReceipt(WarehouseReceipt receipt, APIManager2Interface.UpdateReceiptLsn lsn);
    interface UpdateReceiptLsn {
        void onStart();
        void onSuccess();
        void onFailure(int statusCode, String msg);
    }

    void completeReceipt(String reference, APIManager2Interface.CompleteReceiptLsn lsn);
    interface CompleteReceiptLsn{
        void onStart();
        void onSuccess();
        void onFailure(int statusCode, String msg);
    }

    void postShipments(String date_from, String date_to, String active, String complete, String documentNumber, String storeName, APIManager2Interface.PostShipmentsLsn lsn);
    interface PostShipmentsLsn {
        void onStart();
        void onSuccess(List<WarehouseShipment> shipments);
        void onFailure(int statusCode, String msg);
    }

    void getShipmentLines(String reference, APIManager2Interface.GetShipmentLinesLsn lsn);
    interface GetShipmentLinesLsn {
        void onStart();
        void onSuccess(List<WarehouseShipmentLine> lines);
        void onFailure(int statusCode, String msg);
    }

    void updateShipment(WarehouseShipment shipment, APIManager2Interface.UpdateShipmentLsn lsn);
    interface UpdateShipmentLsn {
        void onStart();
        void onSuccess();
        void onFailure(int statusCode, String msg);
    }

    void completeShipment(String reference, APIManager2Interface.CompleteShipmentLsn lsn);
    interface CompleteShipmentLsn{
        void onStart();
        void onSuccess();
        void onFailure(int statusCode, String msg);
    }

    void postMovements(String date_from, String date_to, String active, String complete, String documentNumber, APIManager2Interface.PostMovementsLsn lsn);
    interface PostMovementsLsn {
        void onStart();
        void onSuccess(List<WarehouseMovement> movements);
        void onFailure(int statusCode, String msg);
    }

    void postMovement(String movementDate, APIManager2Interface.PostMovementDateLsn lsn);
    interface PostMovementDateLsn {
        void onStart();
        void onSuccess(WarehouseMovement movement);
        void onFailure(int statusCode, String msg);
    }

    void getMovementLines(String reference, APIManager2Interface.GetMovementLinesLsn lsn);
    interface GetMovementLinesLsn {
        void onStart();
        void onSuccess(WarehouseMovement movement);
        void onFailure(int statusCode, String msg);
    }

    void updateMovement(WarehouseMovement movement, APIManager2Interface.UpdateMovementLsn lsn);
    interface UpdateMovementLsn {
        void onStart();
        void onSuccess();
        void onFailure(int statusCode, String msg);
    }

    void completeMovement(String reference, APIManager2Interface.CompleteMovementLsn lsn);
    interface CompleteMovementLsn{
        void onStart();
        void onSuccess();
        void onFailure(int statusCode, String msg);
    }

    void postStockTakes(String date_from, String date_to, String active, String complete, String documentNumber, String warehouseName, APIManager2Interface.PostStockTakesLsn lsn);
    interface PostStockTakesLsn {
        void onStart();
        void onSuccess(List<WarehouseStockTake> stockTake);
        void onFailure(int statusCode, String msg);
    }

    void postStockTake(String stockTakeDate, APIManager2Interface.PostStockTakeDateLsn lsn);
    interface PostStockTakeDateLsn {
        void onStart();
        void onSuccess(WarehouseStockTake stockTake);
        void onFailure(int statusCode, String msg);
    }

    void getStockTakeLines(String reference, APIManager2Interface.GetStockTakeLinesLsn lsn);
    interface GetStockTakeLinesLsn {
        void onStart();
        void onSuccess(List<WarehouseStockTakeLine> lines);
        void onFailure(int statusCode, String msg);
    }

    void updateStockTake(WarehouseStockTake shipment, APIManager2Interface.UpdateStockTakeLsn lsn);
    interface UpdateStockTakeLsn {
        void onStart();
        void onSuccess();
        void onFailure(int statusCode, String msg);
    }

    void completeStockTake(String reference, APIManager2Interface.CompleteStockTakeLsn lsn);
    interface CompleteStockTakeLsn {
        void onStart();
        void onSuccess();
        void onFailure(int statusCode, String msg);
    }


}
