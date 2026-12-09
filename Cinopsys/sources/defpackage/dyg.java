package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class dyg {
    public final int a;
    public final int b;
    public final String c;
    public final ea8 d;

    public dyg(int i, int i2, String str, ea8 ea8Var) {
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = ea8Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dyg)) {
            return false;
        }
        dyg dygVar = (dyg) obj;
        return this.a == dygVar.a && this.b == dygVar.b && e77.i(this.c, dygVar.c) && e77.i(this.d, dygVar.d);
    }

    public final int hashCode() {
        int iB = bjb.b(this.b, Integer.hashCode(this.a) * 31, 31);
        String str = this.c;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        ea8 ea8Var = this.d;
        return iHashCode + (ea8Var != null ? ea8Var.q.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbS = cg5.s(this.a, this.b, "TargetEpisode(season=", ", number=", ", title=");
        sbS.append(this.c);
        sbS.append(", airdate=");
        sbS.append(this.d);
        sbS.append(")");
        return sbS.toString();
    }
}
