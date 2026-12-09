package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class pl8 {
    public final cn2 a;
    public final vki b;
    public final jje c;
    public final it9 d;

    public pl8(cn2 cn2Var, vki vkiVar, jje jjeVar, it9 it9Var) {
        this.a = cn2Var;
        this.b = vkiVar;
        this.c = jjeVar;
        this.d = it9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || pl8.class != obj.getClass()) {
            return false;
        }
        pl8 pl8Var = (pl8) obj;
        return e77.i(this.a, pl8Var.a) && e77.i(this.b, pl8Var.b) && e77.i(this.c, pl8Var.c) && e77.i(this.d, pl8Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Values(colorScheme=" + this.a + ", typography=" + this.b + ", shapes=" + this.c + ", motionScheme=" + this.d + ")";
    }
}
