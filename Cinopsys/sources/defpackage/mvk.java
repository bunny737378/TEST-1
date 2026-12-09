package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public final class mvk extends gkk implements pvk {
    public mvk(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IBundleReceiver", (byte) 1);
    }

    @Override // defpackage.pvk
    public final void y(Bundle bundle) {
        Parcel parcelG = g();
        stk.b(parcelG, bundle);
        H(parcelG, 1);
    }
}
