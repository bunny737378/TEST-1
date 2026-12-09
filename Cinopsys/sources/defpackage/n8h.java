package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class n8h extends rr9 implements qh7 {
    public c3a G;
    public boolean H;
    public id5 I;
    public boolean J;
    public yz K;
    public yz L;
    public float M;
    public float N;

    /* JADX WARN: Code duplicated, block: B:35:0x0099  */
    /* JADX WARN: Code duplicated, block: B:37:0x009d  */
    @Override // defpackage.qh7
    public final xa9 c(ab9 ab9Var, sa9 sa9Var, long j) {
        float f;
        byte b = 0;
        byte b2 = 1;
        boolean z = (sa9Var.d(g63.h(j)) == 0 || sa9Var.D(g63.g(j)) == 0) ? false : true;
        if (this.J) {
            f = 28.0f;
        } else {
            f = (z || this.H) ? 24.0f : 16.0f;
        }
        float fY0 = ab9Var.y0(f);
        yz yzVar = this.L;
        int iFloatValue = (int) (yzVar != null ? ((Number) yzVar.d()).floatValue() : fY0);
        boolean z2 = iFloatValue >= 0;
        if (!(z2 & z2)) {
            l17.a("width(" + iFloatValue + ") and height(" + iFloatValue + ") must be >= 0");
        }
        lib libVarI = sa9Var.I(h63.h(iFloatValue, iFloatValue, iFloatValue, iFloatValue));
        float fY1 = ab9Var.y0((32.0f - ab9Var.k0(fY0)) / 2.0f);
        float fY2 = ab9Var.y0(24.0f);
        if (this.J) {
            boolean z3 = this.H;
            if (z3) {
                fY1 = fY2 - ab9Var.y0(2.0f);
            } else if (!z3) {
                fY1 = ab9Var.y0(2.0f);
            } else if (this.H) {
                fY1 = fY2;
            }
        } else if (this.H) {
            fY1 = fY2;
        }
        yz yzVar2 = this.L;
        ja3 ja3Var = null;
        if (!e77.h(yzVar2 != null ? (Float) yzVar2.f.getValue() : null, fY0)) {
            i53.A(h1(), null, null, new m8h(this, fY0, ja3Var, b), 3);
        }
        yz yzVar3 = this.K;
        if (!e77.h(yzVar3 != null ? (Float) yzVar3.f.getValue() : null, fY1)) {
            i53.A(h1(), null, null, new m8h(this, fY1, ja3Var, b2), 3);
        }
        if (Float.isNaN(this.N) && Float.isNaN(this.M)) {
            this.N = fY0;
            this.M = fY1;
        }
        return ab9Var.a0(iFloatValue, iFloatValue, np4.q, new za((Object) libVarI, (Object) this, fY1, (byte) 8));
    }

    @Override // defpackage.rr9
    public final boolean i1() {
        return false;
    }

    @Override // defpackage.rr9
    public final void l1() {
        i53.A(h1(), null, null, new v2h(this, null, (byte) 3), 3);
    }

    @Override // defpackage.rr9
    public final void n1() {
        this.K = null;
        this.L = null;
        this.N = Float.NaN;
        this.M = Float.NaN;
    }
}
