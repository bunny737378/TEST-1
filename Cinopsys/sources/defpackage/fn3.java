package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class fn3 {
    public final int a;
    public final int b;
    public final long c;
    public final dn3 d;
    public final en3 e;

    public fn3(int i, int i2, long j, dn3 dn3Var, en3 en3Var) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = dn3Var;
        this.e = en3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fn3)) {
            return false;
        }
        fn3 fn3Var = (fn3) obj;
        return this.a == fn3Var.a && this.b == fn3Var.b && this.c == fn3Var.c && this.d == fn3Var.d && this.e == fn3Var.e;
    }

    public final int hashCode() {
        int iHashCode = (this.d.hashCode() + bjb.d(bjb.b(this.b, Integer.hashCode(this.a) * 31, 31), 31, this.c)) * 31;
        en3 en3Var = this.e;
        return iHashCode + (en3Var == null ? 0 : en3Var.hashCode());
    }

    public final String toString() {
        StringBuilder sbS = cg5.s(this.a, this.b, "DailyQuotaState(used=", ", limit=", ", resetEpochSeconds=");
        sbS.append(this.c);
        sbS.append(", severity=");
        sbS.append(this.d);
        sbS.append(", tiers=");
        sbS.append(this.e);
        sbS.append(")");
        return sbS.toString();
    }
}
