package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class yl9 extends k3 {
    public static final Parcelable.Creator<yl9> CREATOR = new in3(10);
    public final int A;
    public final int q;
    public final int t;
    public final int u;
    public final long v;
    public final long w;
    public final String x;
    public final String y;
    public final int z;

    public yl9(int i, int i2, int i3, long j, long j2, String str, String str2, int i4, int i5) {
        this.q = i;
        this.t = i2;
        this.u = i3;
        this.v = j;
        this.w = j2;
        this.x = str;
        this.y = str2;
        this.z = i4;
        this.A = i5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iR0 = bn1.r0(parcel, 20293);
        bn1.q0(parcel, 1, 4);
        parcel.writeInt(this.q);
        bn1.q0(parcel, 2, 4);
        parcel.writeInt(this.t);
        bn1.q0(parcel, 3, 4);
        parcel.writeInt(this.u);
        bn1.q0(parcel, 4, 8);
        parcel.writeLong(this.v);
        bn1.q0(parcel, 5, 8);
        parcel.writeLong(this.w);
        bn1.k0(parcel, 6, this.x);
        bn1.k0(parcel, 7, this.y);
        bn1.q0(parcel, 8, 4);
        parcel.writeInt(this.z);
        bn1.q0(parcel, 9, 4);
        parcel.writeInt(this.A);
        bn1.s0(parcel, iR0);
    }
}
