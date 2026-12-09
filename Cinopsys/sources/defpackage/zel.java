package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public final class zel extends k3 {
    public static final Parcelable.Creator<zel> CREATOR = new eel(1);
    public final String q;
    public final a7l t;
    public final boolean u;
    public final boolean v;

    public zel(String str, IBinder iBinder, boolean z, boolean z2) {
        this.q = str;
        a7l a7lVar = null;
        if (iBinder != null) {
            try {
                int i = i5l.g;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.ICertData");
                vr6 vr6VarE = (iInterfaceQueryLocalInterface instanceof qfl ? (qfl) iInterfaceQueryLocalInterface : new ifl(iBinder, "com.google.android.gms.common.internal.ICertData", (byte) 0)).e();
                byte[] bArr = vr6VarE == null ? null : (byte[]) uka.g(vr6VarE);
                if (bArr != null) {
                    a7lVar = new a7l(bArr);
                } else {
                    Log.e("GoogleCertificatesQuery", "Could not unwrap certificate");
                }
            } catch (RemoteException e) {
                Log.e("GoogleCertificatesQuery", "Could not unwrap certificate", e);
            }
        }
        this.t = a7lVar;
        this.u = z;
        this.v = z2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iR0 = bn1.r0(parcel, 20293);
        bn1.k0(parcel, 1, this.q);
        a7l a7lVar = this.t;
        if (a7lVar == null) {
            Log.w("GoogleCertificatesQuery", "certificate binder is null");
            a7lVar = null;
        }
        bn1.h0(parcel, 2, a7lVar);
        bn1.q0(parcel, 3, 4);
        parcel.writeInt(this.u ? 1 : 0);
        bn1.q0(parcel, 4, 4);
        parcel.writeInt(this.v ? 1 : 0);
        bn1.s0(parcel, iR0);
    }

    public zel(String str, a7l a7lVar, boolean z, boolean z2) {
        this.q = str;
        this.t = a7lVar;
        this.u = z;
        this.v = z2;
    }
}
