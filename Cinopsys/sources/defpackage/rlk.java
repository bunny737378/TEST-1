package defpackage;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes2.dex */
public abstract class rlk extends etk implements nmk {
    public static nmk f(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGoogleCertificatesApi");
        return iInterfaceQueryLocalInterface instanceof nmk ? (nmk) iInterfaceQueryLocalInterface : new elk(iBinder, "com.google.android.gms.common.internal.IGoogleCertificatesApi", (byte) 0);
    }
}
