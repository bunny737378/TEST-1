package defpackage;

import android.os.Bundle;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class kkd implements hkd, cnd {
    public final /* synthetic */ ikd q;
    public ss7 t;
    public pq6 u;

    public kkd(ikd ikdVar) {
        this.q = ikdVar;
        Object objE = ikdVar.e("androidx.savedstate.SavedStateRegistry");
        Bundle bundle = objE instanceof Bundle ? (Bundle) objE : null;
        if (bundle != null && this.u == null) {
            pq6 pq6Var = new pq6(new bnd(this, new qs7(this, (byte) 21)), (byte) 28);
            this.u = pq6Var;
            pq6Var.C(bundle);
        }
        ikdVar.a(new qs7(this, (byte) 19), "androidx.savedstate.SavedStateRegistry");
    }

    @Override // defpackage.hkd
    public final gkd a(et5 et5Var, String str) {
        return this.q.a(et5Var, str);
    }

    @Override // defpackage.hkd
    public final boolean c(Object obj) {
        return this.q.c(obj);
    }

    @Override // defpackage.hkd
    public final Map d() {
        return this.q.d();
    }

    @Override // defpackage.hkd
    public final Object e(String str) {
        return this.q.e(str);
    }

    @Override // defpackage.cnd
    public final pq6 f() {
        pq6 pq6Var = this.u;
        if (pq6Var == null) {
            pq6 pq6Var2 = new pq6(new bnd(this, new qs7(this, (byte) 21)), (byte) 28);
            this.u = pq6Var2;
            pq6Var2.C(null);
            pq6Var = pq6Var2;
        }
        return (pq6) pq6Var.u;
    }

    @Override // defpackage.ns7
    public final ss7 h() {
        ss7 ss7Var = this.t;
        if (ss7Var != null) {
            return ss7Var;
        }
        ss7 ss7Var2 = new ss7(this, false);
        this.t = ss7Var2;
        return ss7Var2;
    }
}
