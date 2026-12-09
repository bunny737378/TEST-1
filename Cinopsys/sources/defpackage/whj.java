package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class whj {
    public static final vhj Companion = new vhj();
    public static final zj7[] f;
    public final fij a;
    public final String b;
    public final List c;
    public final List d;
    public final cij e;

    static {
        avi aviVar = new avi((byte) 20);
        ip7 ip7Var = ip7.t;
        f = new zj7[]{null, null, e77.H(ip7Var, aviVar), e77.H(ip7Var, new avi((byte) 21)), null};
    }

    public /* synthetic */ whj(int i, fij fijVar, String str, List list, List list2, cij cijVar) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = fijVar;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = list;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = list2;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = cijVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof whj)) {
            return false;
        }
        whj whjVar = (whj) obj;
        return e77.i(this.a, whjVar.a) && e77.i(this.b, whjVar.b) && e77.i(this.c, whjVar.c) && e77.i(this.d, whjVar.d) && e77.i(this.e, whjVar.e);
    }

    public final int hashCode() {
        fij fijVar = this.a;
        int iHashCode = (fijVar == null ? 0 : fijVar.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List list = this.c;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List list2 = this.d;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        cij cijVar = this.e;
        return iHashCode4 + (cijVar != null ? cijVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WetrakrDynamic(source=");
        sb.append(this.a);
        sb.append(", mode=");
        sb.append(this.b);
        sb.append(", targets=");
        b3.y(sb, this.c, ", summary=", this.d, ", refresh=");
        sb.append(this.e);
        sb.append(")");
        return sb.toString();
    }
}
