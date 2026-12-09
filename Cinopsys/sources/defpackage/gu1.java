package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class gu1 extends bq5 {
    public final /* synthetic */ hu1 t;
    public final /* synthetic */ vx u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gu1(hu1 hu1Var, vx vxVar, ssf ssfVar) {
        super(ssfVar);
        this.t = hu1Var;
        this.u = vxVar;
    }

    @Override // defpackage.bq5, defpackage.ssf, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        hu1 hu1Var = this.t;
        vx vxVar = this.u;
        synchronized (hu1Var) {
            if (vxVar.a) {
                return;
            }
            vxVar.a = true;
            super.close();
            ((bc4) this.u.b).c();
        }
    }
}
