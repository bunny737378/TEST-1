package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public final class vik extends k3 {
    public static final Parcelable.Creator<vik> CREATOR = new wik((byte) 0);
    public final int q;
    public final x43 t;
    public final djk u;

    public vik(int i, x43 x43Var, djk djkVar) {
        this.q = i;
        this.t = x43Var;
        this.u = djkVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iR0 = bn1.r0(parcel, 20293);
        bn1.q0(parcel, 1, 4);
        parcel.writeInt(this.q);
        bn1.j0(parcel, 2, this.t, i);
        bn1.j0(parcel, 3, this.u, i);
        bn1.s0(parcel, iR0);
    }
}
