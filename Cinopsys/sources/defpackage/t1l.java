package defpackage;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes.dex */
public final class t1l extends nd1 {
    @Override // defpackage.nd1, defpackage.f50
    public final int i() {
        return 12451000;
    }

    @Override // defpackage.nd1
    public final /* synthetic */ IInterface o(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");
        return iInterfaceQueryLocalInterface instanceof f1l ? (f1l) iInterfaceQueryLocalInterface : new b1l(iBinder);
    }

    @Override // defpackage.nd1
    public final String v() {
        return "com.google.android.gms.measurement.internal.IMeasurementService";
    }

    @Override // defpackage.nd1
    public final String w() {
        return "com.google.android.gms.measurement.START";
    }
}
