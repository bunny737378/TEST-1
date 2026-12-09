package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class jd9 {
    public final v2 a;
    public final v2 b;
    public final v2 c;

    public jd9(v2 v2Var, v2 v2Var2, v2 v2Var3) {
        v2Var.getClass();
        v2Var2.getClass();
        v2Var3.getClass();
        this.a = v2Var;
        this.b = v2Var2;
        this.c = v2Var3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jd9)) {
            return false;
        }
        jd9 jd9Var = (jd9) obj;
        return e77.i(this.a, jd9Var.a) && e77.i(this.b, jd9Var.b) && e77.i(this.c, jd9Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ee6.e(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "MediaCredits(cast=" + this.a + ", directors=" + this.b + ", writers=" + this.c + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public jd9() {
        dvf dvfVar = dvf.t;
        this(dvfVar, dvfVar, dvfVar);
    }
}
