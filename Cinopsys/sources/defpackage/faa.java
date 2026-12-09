package defpackage;

import android.net.ConnectivityManager;

/* JADX INFO: loaded from: classes.dex */
public final class faa implements t53 {
    public final ConnectivityManager a;

    public faa(ConnectivityManager connectivityManager) {
        this.a = connectivityManager;
    }

    @Override // defpackage.t53
    public final boolean a(bdk bdkVar) {
        if (!c(bdkVar)) {
            return false;
        }
        ds.r("isCurrentlyConstrained() must never be called onNetworkRequestConstraintController. isCurrentlyConstrained() is called only on older platforms where NetworkRequest isn't supported");
        return false;
    }

    @Override // defpackage.t53
    public final kx1 b(f63 f63Var) {
        f63Var.getClass();
        return new kx1(new oy0((byte) 18, (ja3) null, (Object) f63Var, (Object) this), ip4.q, -2, hp1.q);
    }

    @Override // defpackage.t53
    public final boolean c(bdk bdkVar) {
        bdkVar.getClass();
        f63 f63Var = bdkVar.j;
        return (f63Var.b.a == null && f63Var.a == taa.q) ? false : true;
    }
}
