package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class dv6 extends h3b {
    public final qt6 x;

    public dv6(qt6 qt6Var) {
        this.x = qt6Var;
    }

    @Override // defpackage.h3b
    public final long h() {
        qt6 qt6Var = this.x;
        int iB = qt6Var.b();
        float f = iB > 0 ? iB : Float.NaN;
        int iA = qt6Var.a();
        return (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(iA > 0 ? iA : Float.NaN)) & 4294967295L);
    }

    @Override // defpackage.h3b
    public final void i(ei7 ei7Var) {
        oy1 oy1Var = ei7Var.q;
        qt6 qt6Var = this.x;
        int iB = qt6Var.b();
        float fIntBitsToFloat = iB > 0 ? Float.intBitsToFloat((int) (oy1Var.i() >> 32)) / iB : 1.0f;
        int iA = qt6Var.a();
        float fIntBitsToFloat2 = iA > 0 ? Float.intBitsToFloat((int) (oy1Var.i() & 4294967295L)) / iA : 1.0f;
        ai2 ai2Var = oy1Var.t;
        long jO = ai2Var.O();
        ai2Var.H().j();
        try {
            ((p26) ai2Var.t).A(fIntBitsToFloat, fIntBitsToFloat2, 0L);
            qt6Var.d(gs.c(oy1Var.t.H()));
        } finally {
            lra.v(ai2Var, jO);
        }
    }
}
