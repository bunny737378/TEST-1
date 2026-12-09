package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class dpi extends ac3 {
    public static final dpi u = new dpi();

    @Override // defpackage.ac3
    public final void N(yb3 yb3Var, Runnable runnable) {
        ay3.v.u.g(runnable, true, true);
    }

    @Override // defpackage.ac3
    public final ac3 i0(int i) {
        s06.s(i);
        return i >= qyg.d ? this : super.i0(i);
    }

    @Override // defpackage.ac3
    public final String toString() {
        return "Dispatchers.IO";
    }

    @Override // defpackage.ac3
    public final void y(yb3 yb3Var, Runnable runnable) {
        ay3.v.u.g(runnable, true, false);
    }
}
