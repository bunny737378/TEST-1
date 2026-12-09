package defpackage;

import android.content.pm.PackageManager;
import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public class xfl implements jt9 {
    public static final xfl e;
    public final /* synthetic */ byte a;
    public boolean b;
    public Object c;
    public Object d;

    static {
        Object obj = null;
        e = new xfl(true, obj, obj, (byte) 0);
    }

    public xfl(xba xbaVar, wpc wpcVar) {
        this.a = (byte) 2;
        this.b = false;
        this.c = xbaVar;
        this.d = wpcVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static xfl q(String str) {
        return new xfl(false, str, null, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static xfl r(Exception exc, String str) {
        return new xfl(false, str, exc, 0 == true ? 1 : 0);
    }

    public static xfl t() {
        Object obj = null;
        return new xfl(true, obj, obj, (byte) 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static xfl u(String str, PackageManager.NameNotFoundException nameNotFoundException) {
        return new xfl(false, str, nameNotFoundException, 0 == true ? 1 : 0);
    }

    @Override // defpackage.jt9
    public final boolean a(long j) {
        eq7 eq7Var;
        z2h z2hVar = (z2h) this.d;
        if (!z2hVar.i() || z2hVar.l().a.t.length() == 0 || (eq7Var = z2hVar.d) == null || eq7Var.e() == null) {
            return false;
        }
        o(z2hVar.l(), j, false, bgd.w);
        return true;
    }

    @Override // defpackage.jt9
    public final boolean b(long j, vm4 vm4Var, int i) {
        eq7 eq7Var;
        z2h z2hVar = (z2h) this.d;
        if (!z2hVar.i() || z2hVar.l().a.t.length() == 0 || (eq7Var = z2hVar.d) == null || eq7Var.e() == null) {
            return false;
        }
        ck5 ck5Var = z2hVar.k;
        if (ck5Var != null) {
            ck5.b(ck5Var);
        }
        z2hVar.n = j;
        z2hVar.s = -1;
        z2hVar.e(true);
        long jO = o(z2hVar.l(), z2hVar.n, true, vm4Var);
        if (i >= 2) {
            this.b = true;
            this.c = new h5h(jO);
        }
        return true;
    }

    @Override // defpackage.jt9
    public final void c() {
        if (this.b) {
            ((z2h) this.d).n((h5h) this.c);
        }
    }

    @Override // defpackage.jt9
    public final boolean d(long j, vm4 vm4Var) {
        eq7 eq7Var;
        z2h z2hVar = (z2h) this.d;
        if (!z2hVar.i() || z2hVar.l().a.t.length() == 0 || (eq7Var = z2hVar.d) == null || eq7Var.e() == null) {
            return false;
        }
        o(z2hVar.l(), j, false, vm4Var);
        return true;
    }

    @Override // defpackage.jt9
    public final boolean e(long j) {
        z2h z2hVar = (z2h) this.d;
        eq7 eq7Var = z2hVar.d;
        if (eq7Var == null || eq7Var.e() == null || !z2hVar.i()) {
            return false;
        }
        z2hVar.s = -1;
        ck5 ck5Var = z2hVar.k;
        if (ck5Var != null) {
            ck5.b(ck5Var);
        }
        o(z2hVar.l(), j, false, bgd.w);
        return true;
    }

    public final lag f() {
        return new lag((byte[]) this.d, this.b, (String) this.c);
    }

    public final hh3 g() {
        lj1 lj1Var = (lj1) this.d;
        int i = lj1Var.b;
        int i2 = lj1Var.c;
        if (i < i2) {
            return hh3.t;
        }
        return i > i2 ? hh3.q : hh3.u;
    }

    public final x3a h() {
        return (vv) this.c;
    }

    public final boolean i() {
        return this.b;
    }

    public final x3a j() {
        return (vv) this.d;
    }

    public final void k(byte[] bArr) {
        this.d = bArr;
    }

    public final void l() {
        ual.n("com.revenuecat.purchases.app_user_id", "key cannot be null or empty");
        this.c = "com.revenuecat.purchases.app_user_id";
    }

    public final void m() {
        this.b = true;
    }

    public final boolean n(xfl xflVar) {
        if (((y6e) this.c) == null || xflVar == null || this.b != xflVar.b) {
            return true;
        }
        lj1 lj1Var = (lj1) this.d;
        lj1 lj1Var2 = (lj1) xflVar.d;
        return (lj1Var.b == lj1Var2.b && lj1Var.c == lj1Var2.c) ? false : true;
    }

    public final long o(c4h c4hVar, long j, boolean z, vm4 vm4Var) {
        z2h z2hVar = (z2h) this.d;
        long jV = z2hVar.v(c4hVar, j, z, false, vm4Var, false, null);
        if (!h5h.b(jV, (h5h) this.c)) {
            this.b = false;
        }
        z2hVar.r(h5h.d(jV) ? c76.u : c76.t);
        return jV;
    }

    public String p() {
        return (String) this.c;
    }

    public final void s() {
        if (this.b || !Log.isLoggable("GoogleCertificatesRslt", 3)) {
            return;
        }
        Exception exc = (Exception) this.d;
        if (exc != null) {
            Log.d("GoogleCertificatesRslt", p(), exc);
        } else {
            Log.d("GoogleCertificatesRslt", p());
        }
    }

    public final String toString() {
        switch (this.a) {
            case 3:
                return "SingleSelectionLayout(isStartHandle=" + this.b + ", crossed=" + g() + ", info=\n\t" + ((lj1) this.d) + ")";
            default:
                return super.toString();
        }
    }

    public /* synthetic */ xfl(boolean z, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = z;
        this.c = obj;
        this.d = obj2;
    }

    public xfl() {
        this.a = (byte) 4;
        this.c = "com.google.android.gms.auth.blockstore.DEFAULT_BYTES_DATA_KEY";
    }

    public xfl(z2h z2hVar) {
        this.a = (byte) 5;
        this.d = z2hVar;
        this.b = true;
    }
}
