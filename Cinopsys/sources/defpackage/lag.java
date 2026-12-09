package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public final class lag extends k3 {
    public static final Parcelable.Creator<lag> CREATOR = new wik((byte) 16);
    public final byte[] q;
    public final boolean t;
    public final String u;

    public lag(byte[] bArr, boolean z, String str) {
        this.q = bArr;
        this.t = z;
        this.u = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iR0 = bn1.r0(parcel, 20293);
        bn1.f0(parcel, 1, this.q);
        bn1.q0(parcel, 2, 4);
        parcel.writeInt(this.t ? 1 : 0);
        bn1.k0(parcel, 3, this.u);
        bn1.s0(parcel, iR0);
    }
}
