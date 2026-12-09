package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class vwk extends k3 {
    public static final Parcelable.Creator<vwk> CREATOR = new in3((byte) 17);
    public final long q;
    public final long t;
    public final boolean u;
    public final Bundle v;
    public final String w;

    public vwk(long j, long j2, boolean z, Bundle bundle, String str) {
        this.q = j;
        this.t = j2;
        this.u = z;
        this.v = bundle;
        this.w = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iR0 = bn1.r0(parcel, 20293);
        bn1.q0(parcel, 1, 8);
        parcel.writeLong(this.q);
        bn1.q0(parcel, 2, 8);
        parcel.writeLong(this.t);
        bn1.q0(parcel, 3, 4);
        parcel.writeInt(this.u ? 1 : 0);
        bn1.e0(parcel, 7, this.v);
        bn1.k0(parcel, 8, this.w);
        bn1.s0(parcel, iR0);
    }
}
