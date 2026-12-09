package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import defpackage.bn1;
import defpackage.in3;
import defpackage.k3;
import defpackage.ual;

/* JADX INFO: loaded from: classes.dex */
public final class Scope extends k3 implements ReflectedParcelable {
    public static final Parcelable.Creator<Scope> CREATOR = new in3((byte) 16);
    public final int q;
    public final String t;

    public Scope(int i, String str) {
        ual.n(str, "scopeUri must not be null or empty");
        this.q = i;
        this.t = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Scope)) {
            return false;
        }
        return this.t.equals(((Scope) obj).t);
    }

    public final int hashCode() {
        return this.t.hashCode();
    }

    public final String toString() {
        return this.t;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iR0 = bn1.r0(parcel, 20293);
        bn1.q0(parcel, 1, 4);
        parcel.writeInt(this.q);
        bn1.k0(parcel, 2, this.t);
        bn1.s0(parcel, iR0);
    }
}
