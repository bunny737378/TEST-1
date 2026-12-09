package defpackage;

import android.os.Bundle;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class lyk extends qtk implements ewk {
    public final h6l f;

    public lyk(h6l h6lVar) {
        super("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
        this.f = h6lVar;
    }

    @Override // defpackage.qtk
    public final boolean a(int i, Parcel parcel, Parcel parcel2) {
        if (i != 1) {
            if (i != 2) {
                return false;
            }
            int iIdentityHashCode = System.identityHashCode(this.f);
            parcel2.writeNoException();
            parcel2.writeInt(iIdentityHashCode);
            return true;
        }
        String string = parcel.readString();
        String string2 = parcel.readString();
        Bundle bundle = (Bundle) stk.a(parcel, Bundle.CREATOR);
        long j = parcel.readLong();
        stk.d(parcel);
        j(string, string2, bundle, j);
        parcel2.writeNoException();
        return true;
    }

    @Override // defpackage.ewk
    public final int d() {
        return System.identityHashCode(this.f);
    }

    @Override // defpackage.ewk
    public final void j(String str, String str2, Bundle bundle, long j) {
        this.f.a(str, str2, bundle, j);
    }
}
