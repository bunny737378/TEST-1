package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class bkd implements w2d {
    public fnd q;
    public hkd t;
    public String u;
    public Object v;
    public Object[] w;
    public gkd x;
    public final qs7 y = new qs7(this, 18);

    public bkd(fnd fndVar, hkd hkdVar, String str, Object obj, Object[] objArr) {
        this.q = fndVar;
        this.t = hkdVar;
        this.u = str;
        this.v = obj;
        this.w = objArr;
    }

    @Override // defpackage.w2d
    public final void a() {
        gkd gkdVar = this.x;
        if (gkdVar != null) {
            ((fsc) gkdVar).t();
        }
    }

    public final void b() throws IOException {
        String strA;
        hkd hkdVar = this.t;
        gkd gkdVar = this.x;
        if (gkdVar != null) {
            vbd.r(gkdVar, ") is not null", "entry(");
            return;
        }
        if (hkdVar != null) {
            qs7 qs7Var = this.y;
            Object objB = qs7Var.b();
            if (objB == null || hkdVar.c(objB)) {
                this.x = hkdVar.a(qs7Var, this.u);
                return;
            }
            if (objB instanceof dzf) {
                dzf dzfVar = (dzf) objB;
                strA = (dzfVar.c() == pp6.H || dzfVar.c() == ya6.L || dzfVar.c() == xe8.W) ? bjb.m(dzfVar.getValue(), "MutableState containing ", " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it as a stateSaver parameter to rememberSaveable().") : "If you use a custom SnapshotMutationPolicy for your MutableState you have to write a custom Saver";
            } else {
                strA = bf3.A(objB);
            }
            throw new IllegalArgumentException(strA);
        }
    }

    @Override // defpackage.w2d
    public final void d() {
        gkd gkdVar = this.x;
        if (gkdVar != null) {
            ((fsc) gkdVar).t();
        }
    }

    @Override // defpackage.w2d
    public final void e() throws IOException {
        b();
    }
}
