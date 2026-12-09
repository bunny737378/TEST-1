package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class u25 {
    public final vx5 a;
    public final vx5 b;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ u25(vx5 vx5Var, int i) {
        int i2 = i & 2;
        tx5 tx5Var = tx5.a;
        this(tx5Var, i2 != 0 ? tx5Var : vx5Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u25)) {
            return false;
        }
        u25 u25Var = (u25) obj;
        return e77.i(this.a, u25Var.a) && e77.i(this.b, u25Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ExtractedSizeAndCornerModifiers(sizeAndCornerModifiers=" + this.a + ", nonSizeOrCornerModifiers=" + this.b + ')';
    }

    public u25(vx5 vx5Var, vx5 vx5Var2) {
        this.a = vx5Var;
        this.b = vx5Var2;
    }
}
