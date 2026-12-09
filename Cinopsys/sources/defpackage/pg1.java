package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class pg1 implements rm {
    public final float a;

    public pg1(float f) {
        this.a = f;
    }

    public final int a(int i, int i2, eh7 eh7Var) {
        float f = (i2 - i) / 2.0f;
        eh7 eh7Var2 = eh7.q;
        float f2 = this.a;
        if (eh7Var != eh7Var2) {
            f2 *= -1.0f;
        }
        return lra.d(1.0f, f2, f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof pg1) && Float.compare(this.a, ((pg1) obj).a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }

    public final String toString() {
        return "Horizontal(bias=" + this.a + ")";
    }
}
