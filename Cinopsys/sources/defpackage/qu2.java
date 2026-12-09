package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qu2 {
    public final br2 a;
    public final w1 b;

    public qu2(br2 br2Var, w1 w1Var) {
        this.a = br2Var;
        this.b = w1Var;
    }

    public final boolean a() {
        return this.a == br2.q && ((xq2) this.b.t).k();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof qu2) {
            qu2 qu2Var = (qu2) obj;
            return this.a == qu2Var.a && this.b == qu2Var.b;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ActiveSource(kind=" + this.a + ", source=" + this.b + ")";
    }
}
