package defpackage;

import android.content.Context;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class qx implements jgc {
    public final /* synthetic */ byte q = 0;
    public final ne4 t;
    public final jgc u;

    public qx(da0 da0Var, ne4 ne4Var) {
        this.u = da0Var;
        this.t = ne4Var;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        jgc jgcVar = this.u;
        ne4 ne4Var = this.t;
        switch (b) {
            case 0:
                Context context = (Context) ((da0) jgcVar).b();
                ey6 ey6Var = (ey6) ne4Var.getValue();
                context.getClass();
                ey6Var.getClass();
                return new sx(context, ey6Var);
            default:
                pae paeVar = (pae) ne4Var.getValue();
                Map map = (Map) ((hj8) jgcVar).b();
                paeVar.getClass();
                return new oae(paeVar, map);
        }
    }

    public qx(ne4 ne4Var, hj8 hj8Var) {
        this.t = ne4Var;
        this.u = hj8Var;
    }
}
