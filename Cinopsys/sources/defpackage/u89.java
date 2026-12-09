package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class u89 {
    public static final t89 Companion = new t89();
    public final String a;
    public final String b;
    public final v49 c;

    public /* synthetic */ u89(int i, String str, String str2, v49 v49Var) {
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
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = v49Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u89)) {
            return false;
        }
        u89 u89Var = (u89) obj;
        return e77.i(this.a, u89Var.a) && e77.i(this.b, u89Var.b) && e77.i(this.c, u89Var.c);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        v49 v49Var = this.c;
        return iHashCode2 + (v49Var != null ? v49Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("MdblistWatchedShow(lastWatchedAt=", this.a, ", collectedAt=", this.b, ", show=");
        sbT.append(this.c);
        sbT.append(")");
        return sbT.toString();
    }
}
