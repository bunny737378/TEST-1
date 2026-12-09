package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class u26 extends d4a {
    @Override // defpackage.d4a
    public final d4a C(gt5 gt5Var, gt5 gt5Var2) {
        return (d4a) ((syf) xyf.b(new le2(new wy((Object) gt5Var, (Object) gt5Var2, (byte) 1), (byte) 7)));
    }

    @Override // defpackage.d4a, defpackage.syf
    public final void c() {
        synchronized (xyf.d) {
            o();
        }
    }

    @Override // defpackage.d4a, defpackage.syf
    public final void k() {
        ul8.e0();
        throw null;
    }

    @Override // defpackage.d4a, defpackage.syf
    public final void l() {
        ul8.e0();
        throw null;
    }

    @Override // defpackage.d4a, defpackage.syf
    public final void m() {
        xyf.c();
    }

    @Override // defpackage.d4a, defpackage.syf
    public final syf u(gt5 gt5Var) {
        return (nyc) ((syf) xyf.b(new le2(new uo1(gt5Var, (byte) 2), (byte) 7)));
    }

    @Override // defpackage.d4a
    public final jn4 w() {
        throw new IllegalStateException("Cannot apply the global snapshot directly. Call Snapshot.advanceGlobalSnapshot");
    }
}
