package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes2.dex */
public final class t8l extends k3 implements Comparable {
    public static final Parcelable.Creator<t8l> CREATOR = new wik((byte) 18);
    public final int q;
    public final g9l[] t;
    public final String[] u;
    public final TreeMap v = new TreeMap();

    public t8l(int i, g9l[] g9lVarArr, String[] strArr) {
        this.q = i;
        this.t = g9lVarArr;
        for (g9l g9lVar : g9lVarArr) {
            this.v.put(g9lVar.q, g9lVar);
        }
        this.u = strArr;
        if (strArr != null) {
            Arrays.sort(strArr);
        }
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return this.q - ((t8l) obj).q;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof t8l)) {
            return false;
        }
        t8l t8lVar = (t8l) obj;
        return this.q == t8lVar.q && sqh.S(this.v, t8lVar.v) && Arrays.equals(this.u, t8lVar.u);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Configuration(");
        sb.append(this.q);
        sb.append(", (");
        Iterator it = this.v.values().iterator();
        while (it.hasNext()) {
            sb.append((g9l) it.next());
            sb.append(", ");
        }
        sb.append("), (");
        String[] strArr = this.u;
        if (strArr != null) {
            for (String str : strArr) {
                sb.append(str);
                sb.append(", ");
            }
        } else {
            sb.append("null");
        }
        sb.append("))");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iR0 = bn1.r0(parcel, 20293);
        bn1.q0(parcel, 2, 4);
        parcel.writeInt(this.q);
        bn1.m0(parcel, 3, this.t, i);
        String[] strArr = this.u;
        if (strArr != null) {
            int iR1 = bn1.r0(parcel, 4);
            parcel.writeStringArray(strArr);
            bn1.s0(parcel, iR1);
        }
        bn1.s0(parcel, iR0);
    }
}
