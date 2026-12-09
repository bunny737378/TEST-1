package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public final class b9l extends k3 {
    public static final Parcelable.Creator<b9l> CREATOR = new wik((byte) 20);
    public final byte[] q;

    public b9l(byte[] bArr) {
        this.q = bArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iR0 = bn1.r0(parcel, 20293);
        bn1.f0(parcel, 2, this.q);
        bn1.s0(parcel, iR0);
    }
}
