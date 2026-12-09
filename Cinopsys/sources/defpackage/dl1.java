package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class dl1 {
    public static final cl1 Companion = new cl1();
    public final bn2 a;
    public final double b;

    public /* synthetic */ dl1(int i, bn2 bn2Var, double d) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, bl1.a.e());
            throw null;
        }
        this.a = bn2Var;
        this.b = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dl1)) {
            return false;
        }
        dl1 dl1Var = (dl1) obj;
        return e77.i(this.a, dl1Var.a) && Double.compare(this.b, dl1Var.b) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Border(color=" + this.a + ", width=" + this.b + ')';
    }
}
