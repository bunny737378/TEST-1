package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public final class v46 extends k3 {
    public static final Parcelable.Creator<v46> CREATOR = new ekk((byte) 25);
    public final int q;
    public final int t;
    public final Bundle u;

    public v46(int i, int i2, Bundle bundle) {
        this.q = i;
        this.t = i2;
        this.u = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iR0 = bn1.r0(parcel, 20293);
        bn1.q0(parcel, 1, 4);
        parcel.writeInt(this.q);
        bn1.q0(parcel, 2, 4);
        parcel.writeInt(this.t);
        bn1.e0(parcel, 3, this.u);
        bn1.s0(parcel, iR0);
    }
}
