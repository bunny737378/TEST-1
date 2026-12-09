package defpackage;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes2.dex */
public abstract class hsk extends vhk implements jsk {
    public static jsk M(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.android.vending.billing.IInAppBillingService");
        return iInterfaceQueryLocalInterface instanceof jsk ? (jsk) iInterfaceQueryLocalInterface : new esk(iBinder, "com.android.vending.billing.IInAppBillingService", (byte) 2);
    }
}
