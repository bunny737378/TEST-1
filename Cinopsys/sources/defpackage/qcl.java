package defpackage;

import android.content.Context;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public final class qcl extends k3 {
    public static final Parcelable.Creator<qcl> CREATOR = new wik(29);
    public final String q;
    public final boolean t;
    public final boolean u;
    public final Context v;
    public final boolean w;
    public final boolean x;
    public final boolean y;

    public qcl(String str, boolean z, boolean z2, IBinder iBinder, boolean z3, boolean z4, boolean z5) {
        this.q = str;
        this.t = z;
        this.u = z2;
        this.v = (Context) uka.g(uka.f(iBinder));
        this.w = z3;
        this.x = z4;
        this.y = z5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iR0 = bn1.r0(parcel, 20293);
        bn1.k0(parcel, 1, this.q);
        bn1.q0(parcel, 2, 4);
        parcel.writeInt(this.t ? 1 : 0);
        bn1.q0(parcel, 3, 4);
        parcel.writeInt(this.u ? 1 : 0);
        bn1.h0(parcel, 4, new uka(this.v));
        bn1.q0(parcel, 5, 4);
        parcel.writeInt(this.w ? 1 : 0);
        bn1.q0(parcel, 6, 4);
        parcel.writeInt(this.x ? 1 : 0);
        bn1.q0(parcel, 8, 4);
        parcel.writeInt(this.y ? 1 : 0);
        bn1.s0(parcel, iR0);
    }
}
