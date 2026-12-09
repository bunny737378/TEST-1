package com.google.android.gms.common.api;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import defpackage.bn1;
import defpackage.dtk;
import defpackage.ecd;
import defpackage.in3;
import defpackage.jz1;
import defpackage.k3;
import defpackage.pq6;
import defpackage.x43;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class Status extends k3 implements ecd, ReflectedParcelable {
    public final int q;
    public final String t;
    public final PendingIntent u;
    public final x43 v;
    public static final Status w = new Status(0, null, null, null);
    public static final Status x = new Status(14, null, null, null);
    public static final Status y = new Status(8, null, null, null);
    public static final Status z = new Status(15, null, null, null);
    public static final Status A = new Status(16, null, null, null);
    public static final Parcelable.Creator<Status> CREATOR = new in3(19);

    public Status(int i, String str, PendingIntent pendingIntent, x43 x43Var) {
        this.q = i;
        this.t = str;
        this.u = pendingIntent;
        this.v = x43Var;
    }

    public final boolean d() {
        return this.q <= 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.q == status.q && dtk.i(this.t, status.t) && dtk.i(this.u, status.u) && dtk.i(this.v, status.v);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.q), this.t, this.u, this.v});
    }

    public final String toString() {
        pq6 pq6Var = new pq6(this);
        String strF = this.t;
        if (strF == null) {
            strF = jz1.F(this.q);
        }
        pq6Var.d("statusCode", strF);
        pq6Var.d("resolution", this.u);
        return pq6Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iR0 = bn1.r0(parcel, 20293);
        bn1.q0(parcel, 1, 4);
        parcel.writeInt(this.q);
        bn1.k0(parcel, 2, this.t);
        bn1.j0(parcel, 3, this.u, i);
        bn1.j0(parcel, 4, this.v, i);
        bn1.s0(parcel, iR0);
    }

    @Override // defpackage.ecd
    public final Status b() {
        return this;
    }
}
