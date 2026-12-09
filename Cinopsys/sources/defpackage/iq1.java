package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class iq1 {
    public final gq1 a;
    public final int b;
    public final int c;

    static {
        gq1 gq1Var = gq1.f;
    }

    public iq1(gq1 gq1Var, int i, int i2) {
        this.a = gq1Var;
        this.b = i;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iq1)) {
            return false;
        }
        iq1 iq1Var = (iq1) obj;
        return e77.i(this.a, iq1Var.a) && this.b == iq1Var.b && this.c == iq1Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + bjb.b(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BulletSpanWithLevel(bullet=");
        sb.append(this.a);
        sb.append(", indentationLevel=");
        sb.append(this.b);
        sb.append(", start=");
        return bjb.r(sb, this.c, ")");
    }
}
