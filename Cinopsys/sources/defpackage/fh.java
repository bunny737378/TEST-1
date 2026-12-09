package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class fh {
    public final int a;
    public final int b;
    public final int c;
    public final uu3 d;
    public final wu3 e;

    public fh(int i, int i2, int i3, uu3 uu3Var, wu3 wu3Var) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = uu3Var;
        this.e = wu3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fh)) {
            return false;
        }
        fh fhVar = (fh) obj;
        return this.a == fhVar.a && this.b == fhVar.b && this.c == fhVar.c && e77.i(this.d, fhVar.d) && e77.i(this.e, fhVar.e);
    }

    public final int hashCode() {
        int iB = bjb.b(this.c, bjb.b(this.b, Integer.hashCode(this.a) * 31, 31), 31);
        uu3 uu3Var = this.d;
        int iHashCode = (iB + (uu3Var == null ? 0 : uu3Var.hashCode())) * 31;
        wu3 wu3Var = this.e;
        return iHashCode + (wu3Var != null ? wu3Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbS = cg5.s(this.a, this.b, "ActivitySummary(activeDays=", ", elapsedDays=", ", totalMinutes=");
        sbS.append(this.c);
        sbS.append(", longestStreak=");
        sbS.append(this.d);
        sbS.append(", biggestDay=");
        sbS.append(this.e);
        sbS.append(")");
        return sbS.toString();
    }
}
