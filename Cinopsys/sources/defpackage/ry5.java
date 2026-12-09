package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ry5 {
    public final fz5 a;
    public final id5 b;
    public final boolean c;
    public final boolean d;

    public ry5(fz5 fz5Var, id5 id5Var, boolean z, boolean z2) {
        fz5Var.getClass();
        id5Var.getClass();
        this.a = fz5Var;
        this.b = id5Var;
        this.c = z;
        this.d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ry5)) {
            return false;
        }
        ry5 ry5Var = (ry5) obj;
        return e77.i(this.a, ry5Var.a) && e77.i(this.b, ry5Var.b) && this.c == ry5Var.c && this.d == ry5Var.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + tb2.d((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GlassInteractionControllerConfiguration(slots=");
        sb.append(this.a);
        sb.append(", positionAnimationSpec=");
        sb.append(this.b);
        sb.append(", reducedMotion=");
        return lra.s(sb, this.c, ", forceFullMotion=", this.d, ")");
    }
}
