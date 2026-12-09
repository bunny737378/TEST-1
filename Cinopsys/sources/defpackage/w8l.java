package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import java.util.Arrays;
import java.util.Iterator;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes2.dex */
public final class w8l extends k3 {
    public static final Parcelable.Creator<w8l> CREATOR = new wik((byte) 19);
    public final String q;
    public final byte[] t;
    public final String u;
    public final t8l[] v;
    public final TreeMap w = new TreeMap();
    public final boolean x;
    public final long y;

    public w8l(String str, String str2, t8l[] t8lVarArr, boolean z, byte[] bArr, long j) {
        this.q = str;
        this.u = str2;
        this.v = t8lVarArr;
        this.x = z;
        this.t = bArr;
        this.y = j;
        for (t8l t8lVar : t8lVarArr) {
            this.w.put(Integer.valueOf(t8lVar.q), t8lVar);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof w8l)) {
            return false;
        }
        w8l w8lVar = (w8l) obj;
        return sqh.S(this.q, w8lVar.q) && sqh.S(this.u, w8lVar.u) && this.w.equals(w8lVar.w) && this.x == w8lVar.x && Arrays.equals(this.t, w8lVar.t) && this.y == w8lVar.y;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.q, this.u, this.w, Boolean.valueOf(this.x), this.t, Long.valueOf(this.y)});
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Configurations('");
        sb.append(this.q);
        sb.append("', '");
        sb.append(this.u);
        sb.append("', (");
        Iterator it = this.w.values().iterator();
        while (it.hasNext()) {
            sb.append((t8l) it.next());
            sb.append(", ");
        }
        sb.append("), ");
        sb.append(this.x);
        sb.append(", ");
        byte[] bArr = this.t;
        sb.append(bArr == null ? "null" : Base64.encodeToString(bArr, 3));
        sb.append(", ");
        sb.append(this.y);
        sb.append(')');
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iR0 = bn1.r0(parcel, 20293);
        bn1.k0(parcel, 2, this.q);
        bn1.k0(parcel, 3, this.u);
        bn1.m0(parcel, 4, this.v, i);
        bn1.q0(parcel, 5, 4);
        parcel.writeInt(this.x ? 1 : 0);
        bn1.f0(parcel, 6, this.t);
        bn1.q0(parcel, 7, 8);
        parcel.writeLong(this.y);
        bn1.s0(parcel, iR0);
    }
}
