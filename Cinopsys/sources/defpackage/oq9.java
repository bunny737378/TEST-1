package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class oq9 {
    public final pq9 a;
    public final String b;
    public final cr9 c;
    public final ir9 d;

    public oq9(pq9 pq9Var, String str, cr9 cr9Var, ir9 ir9Var) {
        this.a = pq9Var;
        this.b = str;
        this.c = cr9Var;
        this.d = ir9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oq9)) {
            return false;
        }
        oq9 oq9Var = (oq9) obj;
        return this.a == oq9Var.a && this.b.equals(oq9Var.b) && this.c.equals(oq9Var.c) && e77.i(this.d, oq9Var.d);
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + bjb.e(this.a.hashCode() * 31, 31, this.b)) * 31;
        ir9 ir9Var = this.d;
        return iHashCode + (ir9Var == null ? 0 : ir9Var.hashCode());
    }

    public final String toString() {
        return "ModerationEvent(kind=" + this.a + ", service=" + this.b + ", commentBy=" + this.c + ", comment=" + this.d + ")";
    }
}
