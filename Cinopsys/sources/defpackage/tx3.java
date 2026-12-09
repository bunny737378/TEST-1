package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.device.iap.PurchasingService;
import com.amazon.device.iap.model.FulfillmentResult;
import com.amazon.device.iap.model.RequestId;
import com.amazon.device.iap.model.UserDataRequest;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class tx3 implements clc {
    public static final Parcelable.Creator<tx3> CREATOR = new ekk((byte) 7);

    public final RequestId a(Set set) {
        RequestId productData = PurchasingService.getProductData(set);
        productData.getClass();
        return productData;
    }

    public final RequestId b() {
        RequestId purchaseUpdates = PurchasingService.getPurchaseUpdates(true);
        purchaseUpdates.getClass();
        return purchaseUpdates;
    }

    public final RequestId c() {
        RequestId userData = PurchasingService.getUserData(UserDataRequest.newBuilder().setFetchLWAConsentStatus(true).build());
        userData.getClass();
        return userData;
    }

    public final void d(String str, FulfillmentResult fulfillmentResult) {
        str.getClass();
        fulfillmentResult.getClass();
        PurchasingService.notifyFulfillment(str, fulfillmentResult);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final RequestId e(String str) {
        RequestId requestIdPurchase = PurchasingService.purchase(str);
        requestIdPurchase.getClass();
        return requestIdPurchase;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeInt(1);
    }
}
