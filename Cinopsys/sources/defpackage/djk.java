package defpackage;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public final class djk extends k3 {
    public static final Parcelable.Creator<djk> CREATOR = new wik((byte) 2);
    public final int q;
    public final IBinder t;
    public final x43 u;
    public final boolean v;
    public final boolean w;

    public djk(int i, IBinder iBinder, x43 x43Var, boolean z, boolean z2) {
        this.q = i;
        this.t = iBinder;
        this.u = x43Var;
        this.v = z;
        this.w = z2;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof djk)) {
            return false;
        }
        djk djkVar = (djk) obj;
        if (!this.u.equals(djkVar.u)) {
            return false;
        }
        IBinder iBinder = this.t;
        gr6 gr6VarF = iBinder == null ? null : u5.f(iBinder);
        IBinder iBinder2 = djkVar.t;
        return dtk.i(gr6VarF, iBinder2 != null ? u5.f(iBinder2) : null);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iR0 = bn1.r0(parcel, 20293);
        bn1.q0(parcel, 1, 4);
        parcel.writeInt(this.q);
        bn1.h0(parcel, 2, this.t);
        bn1.j0(parcel, 3, this.u, i);
        bn1.q0(parcel, 4, 4);
        parcel.writeInt(this.v ? 1 : 0);
        bn1.q0(parcel, 5, 4);
        parcel.writeInt(this.w ? 1 : 0);
        bn1.s0(parcel, iR0);
    }
}
