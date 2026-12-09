package defpackage;

import com.amazon.device.iap.model.ProductType;
import com.amazon.device.iap.model.Receipt;
import com.amazon.device.iap.model.UserData;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class yag {
    public static final wag a(Receipt receipt, String str, hqb hqbVar, hjc hjcVar, UserData userData) {
        str.getClass();
        hjcVar.getClass();
        userData.getClass();
        ProductType productType = receipt.getProductType();
        productType.getClass();
        ntb ntbVarA = qtb.a(productType);
        List listN = bn1.N(str);
        long time = receipt.getPurchaseDate().getTime();
        String receiptId = receipt.getReceiptId();
        receiptId.getClass();
        boolean z = false;
        if (ntbVarA == ntb.SUBS && !receipt.isCanceled()) {
            z = true;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        JSONObject json = receipt.toJSON();
        json.getClass();
        return new wag(null, listN, ntbVarA, time, receiptId, hjcVar, boolValueOf, null, json, hqbVar, userData.getUserId(), ijc.AMAZON_PURCHASE, userData.getMarketplace(), null, null, null);
    }
}
