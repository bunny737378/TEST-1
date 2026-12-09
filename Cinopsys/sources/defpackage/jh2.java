package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class jh2 {
    public final int a;
    public final int b;

    public jh2(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jh2)) {
            return false;
        }
        jh2 jh2Var = (jh2) obj;
        return this.a == jh2Var.a && this.b == jh2Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return cg5.j(this.a, this.b, "CleanupResult(moviesDeleted=", ", showsDeleted=", ")");
    }
}
