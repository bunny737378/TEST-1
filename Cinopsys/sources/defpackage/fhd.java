package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class fhd extends k3 {
    public static final Parcelable.Creator<fhd> CREATOR = new in3((byte) 12);
    public final int q;
    public final boolean t;
    public final boolean u;
    public final int v;
    public final int w;

    public fhd(int i, boolean z, boolean z2, int i2, int i3) {
        this.q = i;
        this.t = z;
        this.u = z2;
        this.v = i2;
        this.w = i3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iR0 = bn1.r0(parcel, 20293);
        bn1.q0(parcel, 1, 4);
        parcel.writeInt(this.q);
        bn1.q0(parcel, 2, 4);
        parcel.writeInt(this.t ? 1 : 0);
        bn1.q0(parcel, 3, 4);
        parcel.writeInt(this.u ? 1 : 0);
        bn1.q0(parcel, 4, 4);
        parcel.writeInt(this.v);
        bn1.q0(parcel, 5, 4);
        parcel.writeInt(this.w);
        bn1.s0(parcel, iR0);
    }
}
