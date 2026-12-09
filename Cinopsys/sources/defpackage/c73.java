package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class c73 {
    public final lo1 a;
    public final fy1 b;

    public c73(lo1 lo1Var, fy1 fy1Var) {
        this.a = lo1Var;
        this.b = fy1Var;
    }

    public final String toString() {
        fy1 fy1Var = this.b;
        dc3 dc3Var = (dc3) fy1Var.w.R(dc3.u);
        String str = dc3Var != null ? dc3Var.t : null;
        int iHashCode = hashCode();
        jn4.y(16);
        String string = Integer.toString(iHashCode, 16);
        string.getClass();
        return "Request@" + string + (str != null ? lra.p("[", str, "](") : "(") + "currentBounds()=" + this.a.b() + ", continuation=" + fy1Var + ")";
    }
}
