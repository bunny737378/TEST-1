package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public final class c53 extends k3 {
    public static final Parcelable.Creator<c53> CREATOR = new wik(17);
    public final fhd q;
    public final boolean t;
    public final boolean u;
    public final int[] v;
    public final int w;
    public final int[] x;

    public c53(fhd fhdVar, boolean z, boolean z2, int[] iArr, int i, int[] iArr2) {
        this.q = fhdVar;
        this.t = z;
        this.u = z2;
        this.v = iArr;
        this.w = i;
        this.x = iArr2;
    }

    public final fhd d() {
        return this.q;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iR0 = bn1.r0(parcel, 20293);
        bn1.j0(parcel, 1, this.q, i);
        bn1.q0(parcel, 2, 4);
        parcel.writeInt(this.t ? 1 : 0);
        bn1.q0(parcel, 3, 4);
        parcel.writeInt(this.u ? 1 : 0);
        bn1.i0(parcel, 4, this.v);
        bn1.q0(parcel, 5, 4);
        parcel.writeInt(this.w);
        bn1.i0(parcel, 6, this.x);
        bn1.s0(parcel, iR0);
    }
}
