package defpackage;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;

/* JADX INFO: loaded from: classes.dex */
public final class pw5 extends k3 {
    public static final Parcelable.Creator<pw5> CREATOR = new in3((byte) 21);
    public static final Scope[] G = new Scope[0];
    public static final a85[] H = new a85[0];
    public a85[] A;
    public a85[] B;
    public final boolean C;
    public final int D;
    public boolean E;
    public final String F;
    public final int q;
    public final int t;
    public final int u;
    public String v;
    public IBinder w;
    public Scope[] x;
    public Bundle y;
    public Account z;

    public pw5(int i, int i2, int i3, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, a85[] a85VarArr, a85[] a85VarArr2, boolean z, int i4, boolean z2, String str2) {
        scopeArr = scopeArr == null ? G : scopeArr;
        bundle = bundle == null ? new Bundle() : bundle;
        a85[] a85VarArr3 = H;
        a85VarArr = a85VarArr == null ? a85VarArr3 : a85VarArr;
        a85VarArr2 = a85VarArr2 == null ? a85VarArr3 : a85VarArr2;
        this.q = i;
        this.t = i2;
        this.u = i3;
        if ("com.google.android.gms".equals(str)) {
            this.v = "com.google.android.gms";
        } else {
            this.v = str;
        }
        if (i < 2) {
            this.z = iBinder != null ? u5.g(u5.f(iBinder)) : null;
        } else {
            this.w = iBinder;
            this.z = account;
        }
        this.x = scopeArr;
        this.y = bundle;
        this.A = a85VarArr;
        this.B = a85VarArr2;
        this.C = z;
        this.D = i4;
        this.E = z2;
        this.F = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        in3.a(this, parcel, i);
    }
}
