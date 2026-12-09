package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class yk2 {
    public static final xk2 Companion = new xk2();
    public static final zj7[] e = {null, null, null, e77.H(ip7.t, new fd2(6))};
    public final String a;
    public final String b;
    public final hai c;
    public final List d;

    public /* synthetic */ yk2(int i, String str, String str2, hai haiVar, List list) {
        if (4 != (i & 4)) {
            n7b.c0(i, 4, wk2.a.e());
            throw null;
        }
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        this.c = haiVar;
        if ((i & 8) == 0) {
            this.d = mp4.q;
        } else {
            this.d = list;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yk2)) {
            return false;
        }
        yk2 yk2Var = (yk2) obj;
        return e77.i(this.a, yk2Var.a) && e77.i(this.b, yk2Var.b) && e77.i(this.c, yk2Var.c) && e77.i(this.d, yk2Var.d);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return this.d.hashCode() + ((this.c.hashCode() + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("CollectedShowItem(lastCollectedAt=", this.a, ", lastUpdatedAt=", this.b, ", show=");
        sbT.append(this.c);
        sbT.append(", seasons=");
        sbT.append(this.d);
        sbT.append(")");
        return sbT.toString();
    }
}
