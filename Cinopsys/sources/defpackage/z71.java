package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class z71 {
    public final qb1 a;
    public final a35 b;
    public final nba c;
    public final v2 d;
    public final uj0 e;

    public z71(qb1 qb1Var, a35 a35Var, nba nbaVar, v2 v2Var, uj0 uj0Var) {
        qb1Var.getClass();
        v2Var.getClass();
        this.a = qb1Var;
        this.b = a35Var;
        this.c = nbaVar;
        this.d = v2Var;
        this.e = uj0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z71)) {
            return false;
        }
        z71 z71Var = (z71) obj;
        return e77.i(this.a, z71Var.a) && this.b == z71Var.b && e77.i(this.c, z71Var.c) && e77.i(this.d, z71Var.d) && e77.i(this.e, z71Var.e);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        nba nbaVar = this.c;
        int iE = ee6.e(this.d, (iHashCode + (nbaVar == null ? 0 : nbaVar.hashCode())) * 31, 31);
        uj0 uj0Var = this.e;
        return iE + (uj0Var != null ? uj0Var.hashCode() : 0);
    }

    public final String toString() {
        return "BadgeDetail(tile=" + this.a + ", eyebrow=" + this.b + ", next=" + this.c + ", rows=" + this.d + ", atlas=" + this.e + ")";
    }
}
