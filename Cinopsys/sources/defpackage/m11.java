package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class m11 implements t11 {
    public static final l11 Companion = new l11();
    public final n6h a;
    public final jf5 b;
    public final bn2 c;

    public /* synthetic */ m11(int i, n6h n6hVar, jf5 jf5Var, bn2 bn2Var) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, k11.a.e());
            throw null;
        }
        this.a = n6hVar;
        if ((i & 2) == 0) {
            this.b = jf5.FILL;
        } else {
            this.b = jf5Var;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = bn2Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m11)) {
            return false;
        }
        m11 m11Var = (m11) obj;
        return e77.i(this.a, m11Var.a) && this.b == m11Var.b && e77.i(this.c, m11Var.c);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        bn2 bn2Var = this.c;
        return iHashCode + (bn2Var == null ? 0 : bn2Var.hashCode());
    }

    public final String toString() {
        return "Image(value=" + this.a + ", fitMode=" + this.b + ", colorOverlay=" + this.c + ')';
    }
}
