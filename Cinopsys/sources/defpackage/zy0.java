package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class zy0 {
    public final long a;
    public final wv0 b;
    public final ea0 c;
    public final da3 d;

    public zy0(long j, wv0 wv0Var, ea0 ea0Var, da3 da3Var) {
        wv0Var.getClass();
        this.a = j;
        this.b = wv0Var;
        this.c = ea0Var;
        this.d = da3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zy0) {
            zy0 zy0Var = (zy0) obj;
            return this.a == zy0Var.a && this.b == zy0Var.b && this.c == zy0Var.c && this.d == zy0Var.d;
        }
        return false;
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "BackendSession(id=" + this.a + ", backend=" + this.b + ", graph=" + this.c + ", scope=" + this.d + ")";
    }
}
