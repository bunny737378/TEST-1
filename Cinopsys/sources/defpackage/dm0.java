package defpackage;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class dm0 extends k3 {
    public static final Parcelable.Creator<dm0> CREATOR = new wik((byte) 4);
    public final String q;
    public final String t;
    public final String u;
    public final ArrayList v;
    public final GoogleSignInAccount w;
    public final PendingIntent x;
    public final Bundle y;

    public dm0(String str, String str2, String str3, ArrayList arrayList, GoogleSignInAccount googleSignInAccount, PendingIntent pendingIntent, Bundle bundle) {
        this.q = str;
        this.t = str2;
        this.u = str3;
        ual.p(arrayList);
        this.v = arrayList;
        this.w = googleSignInAccount;
        this.x = pendingIntent;
        this.y = bundle;
    }

    public final String d() {
        return this.t;
    }

    public final List e() {
        return this.v;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof dm0)) {
            return false;
        }
        dm0 dm0Var = (dm0) obj;
        return Objects.equals(this.q, dm0Var.q) && Objects.equals(this.t, dm0Var.t) && Objects.equals(this.u, dm0Var.u) && this.v.equals(dm0Var.v) && Objects.equals(this.x, dm0Var.x) && Objects.equals(this.w, dm0Var.w) && Objects.equals(this.y, dm0Var.y);
    }

    public final PendingIntent f() {
        return this.x;
    }

    public final int hashCode() {
        return Objects.hash(this.q, this.t, this.u, this.v, this.x, this.w, this.y);
    }

    public final boolean i() {
        return this.x != null;
    }

    public final GoogleSignInAccount k() {
        return this.w;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iR0 = bn1.r0(parcel, 20293);
        bn1.k0(parcel, 1, this.q);
        bn1.k0(parcel, 2, this.t);
        bn1.k0(parcel, 3, this.u);
        bn1.l0(parcel, 4, this.v);
        bn1.j0(parcel, 5, this.w, i);
        bn1.j0(parcel, 6, this.x, i);
        bn1.e0(parcel, 7, this.y);
        bn1.s0(parcel, iR0);
    }
}
