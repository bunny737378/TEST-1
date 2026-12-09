package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class tcd extends k3 {
    public static final Parcelable.Creator<tcd> CREATOR = new wik((byte) 7);
    public final byte[] q;
    public final String t;

    public tcd(String str, byte[] bArr) {
        this.q = bArr;
        this.t = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof tcd)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return Arrays.equals(this.q, ((tcd) obj).q);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(this.q))});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iR0 = bn1.r0(parcel, 20293);
        bn1.f0(parcel, 1, this.q);
        bn1.k0(parcel, 2, this.t);
        bn1.s0(parcel, iR0);
    }
}
