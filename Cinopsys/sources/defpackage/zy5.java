package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class zy5 {
    public final w47 a;
    public final w47 b;
    public final jy5 c;
    public final jz5 d;

    public zy5(w47 w47Var, w47 w47Var2, jy5 jy5Var, jz5 jz5Var) {
        this.a = w47Var;
        this.b = w47Var2;
        this.c = jy5Var;
        this.d = jz5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zy5)) {
            return false;
        }
        zy5 zy5Var = (zy5) obj;
        return this.a.equals(zy5Var.a) && this.b.equals(zy5Var.b) && this.c.equals(zy5Var.c) && this.d.equals(zy5Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "GlassInteractionPatch(bounds=" + this.a + ", compositeBounds=" + this.b + ", coordinates=" + this.c + ", uniforms=" + this.d + ")";
    }
}
