package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class fz5 {
    public final ez5 a;
    public final ez5 b;
    public final ez5 c;

    public fz5(ez5 ez5Var, ez5 ez5Var2, ez5 ez5Var3) {
        this.a = ez5Var;
        this.b = ez5Var2;
        this.c = ez5Var3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fz5)) {
            return false;
        }
        fz5 fz5Var = (fz5) obj;
        return e77.i(this.a, fz5Var.a) && e77.i(this.b, fz5Var.b) && e77.i(this.c, fz5Var.c);
    }

    public final int hashCode() {
        ez5 ez5Var = this.a;
        int iHashCode = (ez5Var == null ? 0 : ez5Var.hashCode()) * 31;
        ez5 ez5Var2 = this.b;
        int iHashCode2 = (iHashCode + (ez5Var2 == null ? 0 : ez5Var2.hashCode())) * 31;
        ez5 ez5Var3 = this.c;
        return iHashCode2 + (ez5Var3 != null ? ez5Var3.hashCode() : 0);
    }

    public final String toString() {
        return "GlassInteractionSlots(focused=" + this.a + ", hovered=" + this.b + ", pressed=" + this.c + ")";
    }
}
