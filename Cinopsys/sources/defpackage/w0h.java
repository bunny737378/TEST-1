package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class w0h extends sz3 implements qh7, nh4, s13, r26, b8e {
    public boolean I;
    public boolean J;
    public w4h K;
    public egi L;
    public s3h M;
    public xo1 N;
    public boolean O;
    public lqd P;
    public dsa Q;
    public wph R;
    public tjb S;
    public bi3 T;
    public p4g U;
    public h5h V;
    public b1d W = new b1d(-1.0f, -1.0f, -1.0f, -1.0f);
    public int X;
    public int Y;
    public final h2h Z;
    public final i0h a0;

    public w0h(boolean z, boolean z2, boolean z3, w4h w4hVar, egi egiVar, s3h s3hVar, xo1 xo1Var, boolean z4, lqd lqdVar, dsa dsaVar, wph wphVar, tjb tjbVar) {
        this.I = z;
        this.J = z2;
        this.K = w4hVar;
        this.L = egiVar;
        this.M = s3hVar;
        this.N = xo1Var;
        this.O = z4;
        this.P = lqdVar;
        this.Q = dsaVar;
        this.R = wphVar;
        this.S = tjbVar;
        h2h j2hVar = hh8.a() ? new j2h(egiVar, s3hVar, w4hVar, z || z2 || z3) : new hy();
        t1(j2hVar);
        this.Z = j2hVar;
        i0h i0hVar = new i0h(this.R, new ha5(this, null, (byte) 1), new xz(this, null, (byte) 2), new tof((Object) this, (byte) 16));
        t1(i0hVar);
        this.a0 = i0hVar;
    }

    @Override // defpackage.nh4
    public final void M0(ei7 ei7Var) throws Throwable {
        int iG;
        int iF;
        oy1 oy1Var = ei7Var.q;
        ei7Var.a();
        r0h r0hVarF = this.L.f();
        u4h u4hVarD = this.K.d();
        if (u4hVarD == null) {
            return;
        }
        k3b k3bVar = r0hVarF.x;
        k3b k3bVar2 = r0hVarF.x;
        long j = r0hVarF.v;
        if (k3bVar != null) {
            boolean z = ((g4h) k3bVar.q).a;
            long j2 = ((h5h) k3bVar.t).a;
            if (!h5h.d(j2)) {
                ew ewVarL = u4hVarD.l(h5h.g(j2), h5h.f(j2));
                t5h t5hVar = u4hVarD.a.b;
                if (z) {
                    xo1 xo1VarB = t5hVar.b();
                    if (xo1VarB != null) {
                        ph4.z0(ei7Var, ewVarL, xo1VarB, 0.2f, null, 0, 56);
                    } else {
                        long jC = t5hVar.c();
                        if (jC == 16) {
                            jC = -72057594037927936L;
                        }
                        ph4.d1(ei7Var, ewVarL, wl2.c(wl2.d(jC) * 0.2f, jC), 0.0f, null, 60);
                    }
                } else {
                    ph4.d1(ei7Var, ewVarL, ((j5h) bki.p(this, k5h.a)).b, 0.0f, null, 60);
                }
            }
        }
        if (h5h.d(j)) {
            s6e.Q(oy1Var.t.H(), u4hVarD);
            if (k3bVar2 == null) {
                xo1 xo1Var = this.N;
                boolean zW1 = w1();
                bi3 bi3Var = this.T;
                s3h s3hVar = this.M;
                float fH = bi3Var != null ? bi3Var.c.h() : 0.0f;
                if (fH != 0.0f && zW1) {
                    b1d b1dVarL = s3hVar.l();
                    float f = b1dVarL.c;
                    float f2 = b1dVarL.a;
                    float f3 = f - f2;
                    ei7Var.d(xo1Var, (((long) Float.floatToRawIntBits(b1dVarL.b)) & 4294967295L) | (((long) Float.floatToRawIntBits((f3 / 2.0f) + f2)) << 32), b1dVarL.c(), f3, fH);
                }
            }
        } else {
            if (k3bVar2 == null && (iG = h5h.g(j)) != (iF = h5h.f(j))) {
                ph4.d1(ei7Var, u4hVarD.l(iG, iF), ((j5h) bki.p(this, k5h.a)).b, 0.0f, null, 60);
            }
            s6e.Q(oy1Var.t.H(), u4hVarD);
        }
        this.Z.M0(ei7Var);
    }

    @Override // defpackage.b8e
    public final void Y0(l8e l8eVar) {
        this.Z.Y0(l8eVar);
    }

    @Override // defpackage.qh7
    public final xa9 c(final ab9 ab9Var, sa9 sa9Var, long j) {
        dsa dsaVar = this.Q;
        dsa dsaVar2 = dsa.q;
        np4 np4Var = np4.q;
        if (dsaVar == dsaVar2) {
            final lib libVarI = sa9Var.I(g63.a(j, 0, 0, 0, Integer.MAX_VALUE, 7));
            final int iMin = Math.min(libVarI.t, g63.g(j));
            final byte b = 1;
            return ab9Var.a0(libVarI.q, iMin, np4Var, new gt5(this) { // from class: u0h
                public final /* synthetic */ w0h t;

                {
                    this.t = this;
                }

                @Override // defpackage.gt5
                public final Object j(Object obj) {
                    byte b2 = b;
                    woi woiVar = woi.a;
                    ab9 ab9Var2 = ab9Var;
                    lib libVar = libVarI;
                    switch (b2) {
                        case 0:
                            kib kibVar = (kib) obj;
                            int i = libVar.q;
                            w0h w0hVar = this.t;
                            w0hVar.y1(kibVar, iMin, i, w0hVar.L.f().v, ab9Var2.getLayoutDirection());
                            kib.m(kibVar, libVar, -w0hVar.P.a.h(), 0);
                            break;
                        default:
                            kib kibVar2 = (kib) obj;
                            int i2 = libVar.t;
                            w0h w0hVar2 = this.t;
                            w0hVar2.y1(kibVar2, iMin, i2, w0hVar2.L.f().v, ab9Var2.getLayoutDirection());
                            kib.m(kibVar2, libVar, 0, -w0hVar2.P.a.h());
                            break;
                    }
                    return woiVar;
                }
            });
        }
        final lib libVarI2 = sa9Var.I(g63.a(j, 0, Integer.MAX_VALUE, 0, 0, 13));
        final int iMin2 = Math.min(libVarI2.q, g63.h(j));
        final byte b2 = 0;
        return ab9Var.a0(iMin2, libVarI2.t, np4Var, new gt5(this) { // from class: u0h
            public final /* synthetic */ w0h t;

            {
                this.t = this;
            }

            @Override // defpackage.gt5
            public final Object j(Object obj) {
                byte b3 = b2;
                woi woiVar = woi.a;
                ab9 ab9Var2 = ab9Var;
                lib libVar = libVarI2;
                switch (b3) {
                    case 0:
                        kib kibVar = (kib) obj;
                        int i = libVar.q;
                        w0h w0hVar = this.t;
                        w0hVar.y1(kibVar, iMin2, i, w0hVar.L.f().v, ab9Var2.getLayoutDirection());
                        kib.m(kibVar, libVar, -w0hVar.P.a.h(), 0);
                        break;
                    default:
                        kib kibVar2 = (kib) obj;
                        int i2 = libVar.t;
                        w0h w0hVar2 = this.t;
                        w0hVar2.y1(kibVar2, iMin2, i2, w0hVar2.L.f().v, ab9Var2.getLayoutDirection());
                        kib.m(kibVar2, libVar, 0, -w0hVar2.P.a.h());
                        break;
                }
                return woiVar;
            }
        });
    }

    @Override // defpackage.r26
    public final void h(gca gcaVar) {
        this.K.d.setValue(gcaVar);
        this.Z.h(gcaVar);
    }

    @Override // defpackage.rr9
    public final void l1() {
        s3h s3hVar = this.M;
        boolean z = this.I;
        s3hVar.h = z;
        if (z && w1()) {
            x1();
        }
    }

    public final boolean w1() {
        if (!this.O) {
            return false;
        }
        if (!this.I && !this.J) {
            return false;
        }
        xo1 xo1Var = this.N;
        return ((xo1Var instanceof h1g) && ((h1g) xo1Var).a == 16) ? false : true;
    }

    public final void x1() {
        if (this.T == null) {
            this.T = new bi3(((Boolean) bki.p(this, x13.v)).booleanValue());
            leg.u0(this);
        }
        this.U = i53.A(h1(), null, null, new l26(this, null, (byte) 27), 3);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x004a  */
    /* JADX WARN: Code duplicated, block: B:59:0x0109  */
    /* JADX WARN: Code duplicated, block: B:63:0x0112  */
    public final void y1(kib kibVar, int i, int i2, long j, eh7 eh7Var) {
        int iIntValue;
        u4h u4hVarD;
        float f;
        float f2;
        Integer num = 0;
        this.P.b.i(i);
        this.P.c.i(i2);
        this.P.h(i2 - i);
        h5h h5hVar = this.V;
        if (h5hVar != null) {
            int i3 = h5h.c;
            int i4 = (int) (j & 4294967295L);
            long j2 = h5hVar.a;
            if (i4 == ((int) (j2 & 4294967295L))) {
                iIntValue = (int) (j >> 32);
                if (iIntValue == ((int) (j2 >> 32)) && i2 == this.X && i == this.Y) {
                    iIntValue = -1;
                }
            } else {
                int i5 = h5h.c;
                iIntValue = (int) (j & 4294967295L);
            }
        } else {
            int i6 = h5h.c;
            iIntValue = (int) (j & 4294967295L);
        }
        if (iIntValue < 0 || !w1() || (u4hVarD = this.K.d()) == null) {
            return;
        }
        u47 u47Var = new u47(0, u4hVarD.a.a.t.length(), 1);
        if (u47Var.isEmpty()) {
            w46.t("Cannot coerce value to an empty range: ", u47Var);
            return;
        }
        if (iIntValue < num.intValue()) {
            iIntValue = num.intValue();
        } else {
            int i7 = u47Var.t;
            if (iIntValue > Integer.valueOf(i7).intValue()) {
                iIntValue = Integer.valueOf(i7).intValue();
            }
        }
        b1d b1dVarC = u4hVarD.c(iIntValue);
        boolean z = eh7Var == eh7.t;
        int iN0 = kibVar.N0(2.0f);
        float f3 = z ? i2 - b1dVarC.c : b1dVarC.a;
        float f4 = iN0 + f3;
        float f5 = i2;
        if (f4 > f5) {
            f4 = f5;
        }
        b1d b1dVarB = b1d.b(b1dVarC, f3, f4, 10);
        float f6 = b1dVarB.b;
        float f7 = b1dVarB.a;
        b1d b1dVar = this.W;
        boolean z2 = (f7 == b1dVar.a && f6 == b1dVar.b && i2 == this.X) ? false : true;
        if (z2 || i != this.Y) {
            if (this.Q == dsa.q) {
                f = b1dVarB.d;
            } else {
                f = b1dVarB.c;
                f6 = f7;
            }
            int iH = this.P.a.h();
            float f8 = iH + i;
            if (f <= f8) {
                float f9 = iH;
                if (f6 < f9) {
                    float f10 = f - f6;
                    float f11 = i;
                    if (f10 > f11) {
                        f2 = f - f8;
                    } else if (f10 <= f11) {
                        f2 = f6 - f9;
                    } else {
                        f2 = 0.0f;
                    }
                } else {
                    f2 = 0.0f;
                }
            } else {
                f2 = f - f8;
            }
            this.V = new h5h(j);
            this.W = b1dVarB;
            this.Y = i;
            this.X = i2;
            i53.A(h1(), null, lc3.v, new v0h(f2, this, z2, j, b1dVarC, null), 1);
        }
    }
}
