package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class goi extends ac3 {
    public static final goi u = new goi();

    @Override // defpackage.ac3
    public final ac3 i0(int i) {
        throw new UnsupportedOperationException("limitedParallelism is not supported for Dispatchers.Unconfined");
    }

    @Override // defpackage.ac3
    public final String toString() {
        return "Dispatchers.Unconfined";
    }

    @Override // defpackage.ac3
    public final void y(yb3 yb3Var, Runnable runnable) {
        pgk pgkVar = (pgk) yb3Var.R(pgk.u);
        if (pgkVar == null) {
            throw new UnsupportedOperationException("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
        }
        pgkVar.t = true;
    }
}
