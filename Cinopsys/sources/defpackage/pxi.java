package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class pxi extends rr9 implements nh4 {
    public jgi G;
    public wr4 H;
    public h15 I;
    public ipe J;

    @Override // defpackage.nh4
    public final void M0(ei7 ei7Var) {
        long jFloatToRawIntBits;
        ei7Var.a();
        jgi jgiVar = this.G;
        pdi pdiVar = new pdi(this, (byte) 8);
        ipe ipeVar = this.J;
        igi igiVarB = jgiVar.b(pdiVar, ipeVar.b() ? new wl2(ipeVar.f) : null, null, new uw(this, (byte) 15));
        ipe ipeVar2 = this.J;
        long j = ((wl2) igiVarB.getValue()).a;
        z23 z23Var = ipeVar2.c;
        zj7 zj7Var = ipeVar2.x;
        ipeVar2.o = j;
        boolean z = ipeVar2.c() && z23Var.j();
        n4a n4aVar = n4a.u;
        if (z && ipeVar2.a() == n4aVar && ((yz) zj7Var.getValue()).e()) {
            j = ((wl2) ((yz) zj7Var.getValue()).d()).a;
        } else if (z && (ipeVar2.a() == n4aVar || ipeVar2.a() == n4a.v)) {
            j = ((wl2) ((f4b) z23Var.h).getValue()).a;
        }
        long j2 = j;
        if (ipeVar2.c()) {
            ipeVar2.f = j2;
        }
        if (wl2.d(j2) == 0.0f) {
            return;
        }
        nxi nxiVar = this.H.a.e;
        if (nxiVar == null) {
            nxiVar = this.I.a.e;
        }
        if (nxiVar == null || !nxiVar.d) {
            ph4.H0(ei7Var, j2, 0L, 0L, 0.0f, null, 0, 126);
            return;
        }
        gca gcaVarR = rn3.R(this);
        dh7 dh7VarP = gcaVarR.P();
        if (dh7VarP != null) {
            long j3 = ((gca) dh7VarP).u;
            jFloatToRawIntBits = (((long) Float.floatToRawIntBits((int) (j3 >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (j3 & 4294967295L))) & 4294967295L);
        } else {
            jFloatToRawIntBits = 0;
        }
        ph4.H0(ei7Var, j2, i53.H(gcaVarR) ^ (-9223372034707292160L), jFloatToRawIntBits, 0.0f, null, 0, 120);
    }
}
