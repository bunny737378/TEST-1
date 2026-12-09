package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class cre {
    public static final cre f;
    public final int a;
    public final int b;
    public final v2 c;
    public final v2 d;
    public final boolean e;

    static {
        dvf dvfVar = dvf.t;
        f = new cre(0, 0, dvfVar, dvfVar, false);
    }

    public cre(int i, int i2, v2 v2Var, v2 v2Var2, boolean z) {
        v2Var.getClass();
        v2Var2.getClass();
        this.a = i;
        this.b = i2;
        this.c = v2Var;
        this.d = v2Var2;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cre)) {
            return false;
        }
        cre creVar = (cre) obj;
        return this.a == creVar.a && this.b == creVar.b && e77.i(this.c, creVar.c) && e77.i(this.d, creVar.d) && this.e == creVar.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + ee6.e(this.d, ee6.e(this.c, bjb.b(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbS = cg5.s(this.a, this.b, "ShelfState(earnedCount=", ", levelCount=", ", earned=");
        sbS.append(this.c);
        sbS.append(", notYet=");
        sbS.append(this.d);
        sbS.append(", counted=");
        return lra.r(sbS, this.e, ")");
    }
}
