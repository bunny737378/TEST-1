package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public final class udl extends k3 {
    public static final Parcelable.Creator<udl> CREATOR = new eel(0);
    public final boolean q;
    public final String t;
    public final int u;
    public final int v;
    public final long w;

    public udl(boolean z, String str, int i, int i2, long j) {
        this.q = z;
        this.t = str;
        this.u = qqh.y(i) - 1;
        int i3 = 1;
        int[] iArr = {1, 2, 3};
        for (int i4 = 0; i4 < 3; i4++) {
            int i5 = iArr[i4];
            int i6 = i5 - 1;
            if (i5 == 0) {
                throw null;
            }
            if (i6 == i2) {
                i3 = i5;
                break;
            }
        }
        this.v = i3 - 1;
        this.w = j;
    }

    public final boolean d() {
        return this.q;
    }

    public final String e() {
        return this.t;
    }

    public final int f() {
        return qqh.y(this.u);
    }

    public final int i() {
        int[] iArr = {1, 2, 3};
        for (int i = 0; i < 3; i++) {
            int i2 = iArr[i];
            int i3 = i2 - 1;
            if (i2 == 0) {
                throw null;
            }
            if (i3 == this.v) {
                return i2;
            }
        }
        return 1;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iR0 = bn1.r0(parcel, 20293);
        bn1.q0(parcel, 1, 4);
        parcel.writeInt(this.q ? 1 : 0);
        bn1.k0(parcel, 2, this.t);
        bn1.q0(parcel, 3, 4);
        parcel.writeInt(this.u);
        bn1.q0(parcel, 4, 4);
        parcel.writeInt(this.v);
        bn1.q0(parcel, 5, 8);
        parcel.writeLong(this.w);
        bn1.s0(parcel, iR0);
    }
}
