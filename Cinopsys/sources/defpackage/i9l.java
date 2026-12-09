package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public final class i9l extends k3 {
    public static final Parcelable.Creator<i9l> CREATOR = new wik((byte) 23);
    public final String q;
    public final String t;
    public final g9l u;
    public final boolean v;

    public i9l(String str, String str2, g9l g9lVar, boolean z) {
        this.q = str;
        this.t = str2;
        this.u = g9lVar;
        this.v = z;
    }

    public final void d(StringBuilder sb) {
        sb.append("FlagOverride(");
        sb.append(this.q);
        sb.append(", ");
        sb.append(this.t);
        sb.append(", ");
        this.u.d(sb);
        sb.append(", ");
        sb.append(this.v);
        sb.append(')');
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i9l)) {
            return false;
        }
        i9l i9lVar = (i9l) obj;
        return sqh.S(this.q, i9lVar.q) && sqh.S(this.t, i9lVar.t) && sqh.S(this.u, i9lVar.u) && this.v == i9lVar.v;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        d(sb);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iR0 = bn1.r0(parcel, 20293);
        bn1.k0(parcel, 2, this.q);
        bn1.k0(parcel, 3, this.t);
        bn1.j0(parcel, 4, this.u, i);
        bn1.q0(parcel, 5, 4);
        parcel.writeInt(this.v ? 1 : 0);
        bn1.s0(parcel, iR0);
    }
}
