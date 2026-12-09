package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public final class cwk extends gkk implements ewk {
    public cwk(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IEventHandlerProxy", (byte) 1);
    }

    @Override // defpackage.ewk
    public final int d() {
        Parcel parcelF = f(g(), 2);
        int i = parcelF.readInt();
        parcelF.recycle();
        return i;
    }

    @Override // defpackage.ewk
    public final void j(String str, String str2, Bundle bundle, long j) {
        Parcel parcelG = g();
        parcelG.writeString(str);
        parcelG.writeString(str2);
        stk.b(parcelG, bundle);
        parcelG.writeLong(j);
        H(parcelG, 1);
    }
}
