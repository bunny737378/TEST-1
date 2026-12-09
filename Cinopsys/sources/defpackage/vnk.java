package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public final class vnk extends k3 {
    public static final Parcelable.Creator<vnk> CREATOR = new wik((byte) 8);
    public final long q;
    public final int t;
    public final long u;

    public vnk(int i, long j, long j2) {
        this.q = j;
        this.t = i;
        this.u = j2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iR0 = bn1.r0(parcel, 20293);
        bn1.q0(parcel, 1, 8);
        parcel.writeLong(this.q);
        bn1.q0(parcel, 2, 4);
        parcel.writeInt(this.t);
        bn1.q0(parcel, 3, 8);
        parcel.writeLong(this.u);
        bn1.s0(parcel, iR0);
    }
}
