package defpackage;

import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public abstract class ad1 implements t53 {
    public final u53 a;

    public ad1(u53 u53Var) {
        this.a = u53Var;
    }

    @Override // defpackage.t53
    public final boolean a(bdk bdkVar) {
        return c(bdkVar) && e(this.a.a());
    }

    @Override // defpackage.t53
    public final kx1 b(f63 f63Var) {
        f63Var.getClass();
        return new kx1(new a0(this, null, (byte) 10), ip4.q, -2, hp1.q);
    }

    public int d() {
        return 7;
    }

    public boolean e(Object obj) {
        naa naaVar = (naa) obj;
        naaVar.getClass();
        boolean z = naaVar.e;
        boolean z2 = naaVar.a;
        if (Build.VERSION.SDK_INT >= 26) {
            return (z2 && naaVar.c && !z) ? false : true;
        }
        df8.e().a(w9a.b, "Metered network constraint is not supported before API 26, only checking for connected state.");
        return !z2 || z;
    }
}
