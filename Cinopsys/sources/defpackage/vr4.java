package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class vr4 {
    public final ipe a = new ipe();
    public boolean b;
    public kr4 c;
    public boolean d;
    public wr4 e;
    public h15 f;

    public final boolean a() {
        return this.d;
    }

    /* JADX WARN: Code duplicated, block: B:121:0x01dd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:122:0x01df  */
    /* JADX WARN: Code duplicated, block: B:124:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:126:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:29:0x0070  */
    public final w1 b(er4 er4Var, wr4 wr4Var, h15 h15Var, kr4 kr4Var, kr4 kr4Var2, kr4 kr4Var3, boolean z) {
        float fFloatValue;
        Throwable th;
        nxi nxiVar;
        wr4 wr4Var2;
        ipe ipeVar = this.a;
        f4b f4bVar = ipeVar.a;
        ipeVar.b = er4Var;
        z23 z23Var = ipeVar.c;
        boolean z2 = (kr4Var == null || er4Var == null) ? false : true;
        boolean z3 = kr4Var2 == kr4Var3;
        n4a n4aVarA = ipeVar.a();
        n4a n4aVar = n4a.t;
        n4a n4aVar2 = n4a.v;
        n4a n4aVar3 = n4a.w;
        n4a n4aVar4 = n4a.q;
        boolean z4 = z3;
        if (z2) {
            if (n4aVarA == n4aVar4 || n4aVarA == n4aVar3) {
                z23Var.m();
                if (z4) {
                    n4aVar = n4aVar2;
                }
                f4bVar.setValue(n4aVar);
                ipeVar.A = null;
                ipeVar.B = null;
            }
        } else if (n4aVarA == n4aVar || n4aVarA == n4a.u || n4aVarA == n4aVar2) {
            f4bVar.setValue(n4aVar3);
            txi txiVar = ipeVar.z;
            if (txiVar != null) {
                float fD = qxi.d(txiVar.b());
                Float fValueOf = Float.valueOf(fD);
                if (Float.isNaN(fD)) {
                    fValueOf = null;
                }
                if (fValueOf != null) {
                    fFloatValue = fValueOf.floatValue();
                } else {
                    fFloatValue = 0.0f;
                }
            } else {
                fFloatValue = 0.0f;
            }
            ipeVar.A = new f30(fFloatValue);
            float fD2 = qxi.d(0L);
            Float fValueOf2 = Float.valueOf(fD2);
            if (Float.isNaN(fD2)) {
                fValueOf2 = null;
            }
            float fFloatValue2 = fValueOf2 != null ? fValueOf2.floatValue() : 0.0f;
            float fE = qxi.e(0L);
            Float fValueOf3 = Float.valueOf(fE);
            if (Float.isNaN(fE)) {
                fValueOf3 = null;
            }
            ipeVar.B = new g30(fFloatValue2, fValueOf3 != null ? fValueOf3.floatValue() : 0.0f);
        }
        kr4 kr4Var4 = this.c;
        if (kr4Var4 != null && ((z4 && !z2) || (kr4Var4 != kr4Var3 && !z2 && !this.b))) {
            f4bVar.setValue(n4aVar4);
            z23Var.m();
            ipeVar.f = 0L;
            ipeVar.g = 1.0f;
            ipeVar.h = 1.0f;
            txi txiVar2 = ipeVar.z;
            if (txiVar2 != null) {
                txiVar2.d();
            }
            ipeVar.i = v7h.I(0.5f, 0.5f);
            ipeVar.j = 0L;
            ipeVar.k = 1.0f;
            ipeVar.A = null;
            ipeVar.B = null;
            ipeVar.b = null;
        }
        this.c = kr4Var3;
        this.b = z2;
        this.d = z2 && !z4;
        wr4 wr4Var3 = this.e;
        if (wr4Var3 == null) {
            this.e = wr4Var;
            wr4Var3 = wr4Var;
        }
        kr4 kr4Var5 = kr4.t;
        if (kr4Var2 == kr4Var3 && kr4Var2 == kr4Var5) {
            this.e = z ? wr4Var : wr4.b;
        } else if (kr4Var3 != kr4.u) {
            wr4 wr4Var4 = wr4.b;
            if (wr4Var3 == null) {
                e77.X("activeEnter");
                throw null;
            }
            this.e = wr4Var3.a(wr4Var4.a(wr4Var));
        }
        h15 h15VarA = this.f;
        if (h15VarA == null) {
            this.f = h15Var;
            h15VarA = h15Var;
        }
        if (kr4Var2 != kr4Var3 || kr4Var2 != kr4Var5) {
            if (kr4Var3 != kr4Var5) {
                boolean zC = ipeVar.c();
                h15 h15Var2 = this.f;
                if (zC) {
                    if (h15Var2 == null) {
                        e77.X("activeExit");
                        throw null;
                    }
                    th = null;
                } else {
                    if (h15Var2 == null) {
                        e77.X("activeExit");
                        throw null;
                    }
                    lr4 lr4Var = h15Var2.a;
                    d35 d35Var = lr4Var.a;
                    d35 d35Var2 = d35Var != null ? new d35(1.0f, d35Var.b) : null;
                    wnd wndVar = lr4Var.d;
                    th = null;
                    wnd wndVar2 = wndVar != null ? new wnd(1.0f, wndVar.b, wndVar.c) : null;
                    fuf fufVar = lr4Var.b;
                    fuf fufVar2 = fufVar != null ? new fuf(fufVar.b, qr4.a) : null;
                    p32 p32Var = lr4Var.c;
                    p32 p32Var2 = p32Var != null ? new p32(p32Var.a, p32Var.c, qr4.b) : null;
                    nxi nxiVar2 = lr4Var.e;
                    if (nxiVar2 != null) {
                        long j = nxiVar2.a;
                        nxiVar = new nxi(j, j, nxiVar2.c, nxiVar2.d);
                    } else {
                        nxiVar = null;
                    }
                    h15Var2 = new h15(new lr4(d35Var2, fufVar2, p32Var2, wndVar2, nxiVar, lr4Var.f, lr4Var.g));
                }
                h15VarA = h15Var2.a(h15.b).a(h15Var);
                this.f = h15VarA;
            }
            wr4Var2 = this.e;
            if (wr4Var2 != null) {
                e77.X("activeEnter");
                throw th;
            }
            if (h15VarA != null) {
                return new w1(ipeVar, wr4Var2, h15VarA, (byte) 6);
            }
            e77.X("activeExit");
            throw th;
        }
        h15VarA = z ? h15Var : h15.b;
        this.f = h15VarA;
        th = null;
        wr4Var2 = this.e;
        if (wr4Var2 != null) {
            e77.X("activeEnter");
            throw th;
        }
        if (h15VarA != null) {
            return new w1(ipeVar, wr4Var2, h15VarA, (byte) 6);
        }
        e77.X("activeExit");
        throw th;
    }
}
