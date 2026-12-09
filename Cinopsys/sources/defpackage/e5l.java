package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class e5l extends k3 {
    public static final Parcelable.Creator<e5l> CREATOR = new in3((byte) 20);
    public Bundle q;
    public a85[] t;
    public int u;
    public c53 v;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iR0 = bn1.r0(parcel, 20293);
        bn1.e0(parcel, 1, this.q);
        bn1.m0(parcel, 2, this.t, i);
        int i2 = this.u;
        bn1.q0(parcel, 3, 4);
        parcel.writeInt(i2);
        bn1.j0(parcel, 4, this.v, i);
        bn1.s0(parcel, iR0);
    }
}
