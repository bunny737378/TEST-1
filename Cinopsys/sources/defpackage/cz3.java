package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class cz3 extends ac3 {
    public static final /* synthetic */ long w = gf0.a.objectFieldOffset(cz3.class.getDeclaredField("v"));
    public final ac3 u;
    public volatile /* synthetic */ int v = 1;

    public cz3(ac3 ac3Var) {
        this.u = ac3Var;
    }

    @Override // defpackage.ac3
    public final void N(yb3 yb3Var, Runnable runnable) {
        j0().N(yb3Var, runnable);
    }

    @Override // defpackage.ac3
    public final boolean h0(yb3 yb3Var) {
        return j0().h0(yb3Var);
    }

    @Override // defpackage.ac3
    public final ac3 i0(int i) {
        return j0().i0(i);
    }

    public final ac3 j0() {
        return gf0.a.getIntVolatile(this, w) == 1 ? xc4.b : this.u;
    }

    @Override // defpackage.ac3
    public final String toString() {
        return "DeferredDispatchCoroutineDispatcher(delegate=" + this.u + ")";
    }

    @Override // defpackage.ac3
    public final void y(yb3 yb3Var, Runnable runnable) {
        j0().y(yb3Var, runnable);
    }
}
