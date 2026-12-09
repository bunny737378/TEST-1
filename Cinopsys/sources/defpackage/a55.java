package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class a55 {
    public static final z45 Companion = new z45();
    public static final zj7[] d = {null, e77.H(ip7.t, new ee4(15)), null};
    public final Integer a;
    public final List b;
    public final q45 c;

    public /* synthetic */ a55(int i, Integer num, List list, q45 q45Var) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = num;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = list;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = q45Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a55)) {
            return false;
        }
        a55 a55Var = (a55) obj;
        return e77.i(this.a, a55Var.a) && e77.i(this.b, a55Var.b) && e77.i(this.c, a55Var.c);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        List list = this.b;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        q45 q45Var = this.c;
        return iHashCode2 + (q45Var != null ? q45Var.hashCode() : 0);
    }

    public final String toString() {
        return "FavouriteReorderResponse(updated=" + this.a + ", skippedIds=" + this.b + ", list=" + this.c + ")";
    }
}
