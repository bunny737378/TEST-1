package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class r89 {
    public static final q89 Companion = new q89();
    public final String a;
    public final q49 b;
    public final v49 c;

    public /* synthetic */ r89(int i, q49 q49Var, v49 v49Var, String str) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = q49Var;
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
        if (!(obj instanceof r89)) {
            return false;
        }
        r89 r89Var = (r89) obj;
        return e77.i(this.a, r89Var.a) && e77.i(this.b, r89Var.b) && e77.i(this.c, r89Var.c);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        q49 q49Var = this.b;
        int iHashCode2 = (iHashCode + (q49Var == null ? 0 : q49Var.hashCode())) * 31;
        v49 v49Var = this.c;
        return iHashCode2 + (v49Var != null ? v49Var.hashCode() : 0);
    }

    public final String toString() {
        return "MdblistWatchedSeason(lastWatchedAt=" + this.a + ", season=" + this.b + ", show=" + this.c + ")";
    }
}
