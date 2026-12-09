package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public final class xal extends k3 {
    public static final Parcelable.Creator<xal> CREATOR = new wik((byte) 26);
    public final long q;
    public byte[] t;
    public final String u;
    public final Bundle v;
    public final int w;
    public final long x;
    public String y;

    public xal(long j, byte[] bArr, String str, Bundle bundle, int i, long j2, String str2) {
        this.q = j;
        this.t = bArr;
        this.u = str;
        this.v = bundle;
        this.w = i;
        this.x = j2;
        this.y = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iR0 = bn1.r0(parcel, 20293);
        bn1.q0(parcel, 1, 8);
        parcel.writeLong(this.q);
        bn1.f0(parcel, 2, this.t);
        bn1.k0(parcel, 3, this.u);
        bn1.e0(parcel, 4, this.v);
        bn1.q0(parcel, 5, 4);
        parcel.writeInt(this.w);
        bn1.q0(parcel, 6, 8);
        parcel.writeLong(this.x);
        bn1.k0(parcel, 7, this.y);
        bn1.s0(parcel, iR0);
    }
}
