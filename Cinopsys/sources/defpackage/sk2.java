package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class sk2 {
    public static final rk2 Companion = new rk2();
    public final String a;
    public final String b;
    public final l1i c;
    public final dl2 d;

    public /* synthetic */ sk2(int i, String str, String str2, l1i l1iVar, dl2 dl2Var) {
        if (4 != (i & 4)) {
            n7b.c0(i, 4, qk2.a.e());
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
        this.c = l1iVar;
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = dl2Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sk2)) {
            return false;
        }
        sk2 sk2Var = (sk2) obj;
        return e77.i(this.a, sk2Var.a) && e77.i(this.b, sk2Var.b) && e77.i(this.c, sk2Var.c) && e77.i(this.d, sk2Var.d);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (this.c.hashCode() + ((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31;
        dl2 dl2Var = this.d;
        return iHashCode2 + (dl2Var != null ? dl2Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("CollectedMovieItem(collectedAt=", this.a, ", updatedAt=", this.b, ", movie=");
        sbT.append(this.c);
        sbT.append(", metadata=");
        sbT.append(this.d);
        sbT.append(")");
        return sbT.toString();
    }
}
