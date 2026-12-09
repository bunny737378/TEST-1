package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class mjg implements ja3, kc3 {
    public int q = Integer.MIN_VALUE;
    public final /* synthetic */ njg t;

    public mjg(njg njgVar) {
        this.t = njgVar;
    }

    @Override // defpackage.kc3
    public final kc3 e() {
        ja3 ja3Var = k4g.q;
        int i = this.q;
        njg njgVar = this.t;
        if (i == Integer.MIN_VALUE) {
            i = njgVar.x;
            this.q = i;
        }
        if (i < 0) {
            this.q = Integer.MIN_VALUE;
            ja3Var = null;
        } else {
            try {
                ja3 ja3Var2 = njgVar.w[i];
                if (ja3Var2 != null) {
                    this.q = i - 1;
                    ja3Var = ja3Var2;
                }
            } catch (Throwable unused) {
            }
        }
        if (ja3Var instanceof kc3) {
            return (kc3) ja3Var;
        }
        return null;
    }

    @Override // defpackage.ja3
    public final void f(Object obj) {
        Throwable thA = dcd.a(obj);
        njg njgVar = this.t;
        if (thA != null) {
            njgVar.f(new acd(thA));
        } else {
            njgVar.e(false);
        }
    }

    @Override // defpackage.ja3
    public final yb3 s() {
        njg njgVar = this.t;
        for (int i = njgVar.x; -1 < i; i--) {
            ja3 ja3Var = njgVar.w[i];
            if (ja3Var != this && ja3Var != null) {
                return ja3Var.s();
            }
        }
        ds.r("Not started");
        return null;
    }
}
