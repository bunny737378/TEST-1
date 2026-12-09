package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class j8d extends qf7 implements ut5 {
    public final /* synthetic */ l8d t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j8d(l8d l8dVar) {
        super(2);
        this.t = l8dVar;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:20:0x00c6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:24:0x00db  */
    /* JADX WARN: Code duplicated, block: B:26:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:29:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:31:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:33:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:35:0x0101  */
    /* JADX WARN: Code duplicated, block: B:38:0x0125  */
    /* JADX WARN: Code duplicated, block: B:41:0x0133  */
    /* JADX WARN: Code duplicated, block: B:44:0x0141  */
    /* JADX WARN: Code duplicated, block: B:45:0x0160  */
    /* JADX WARN: Code duplicated, block: B:47:0x0165  */
    /* JADX WARN: Code duplicated, block: B:48:0x0183  */
    /* JADX WARN: Code duplicated, block: B:51:0x0196  */
    /* JADX WARN: Code duplicated, block: B:63:0x01d2  */
    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        rpd rpdVarE;
        long j;
        boolean z;
        long jI;
        vmb vmbVarK;
        int i;
        int i2;
        int iOrdinal;
        long jC;
        float f;
        float f2;
        float f3;
        byte b;
        boolean zB;
        p4g p4gVar;
        bk7 bk7VarA;
        Object obj3;
        jmb jmbVar = (jmb) obj;
        long j2 = ((rma) obj2).a;
        jmbVar.getClass();
        jmbVar.a();
        z8d z8dVar = this.t.a;
        v4a v4aVar = z8dVar.j;
        grd grdVar = z8dVar.f;
        z8a z8aVar = z8dVar.a;
        f4b f4bVar = z8dVar.m;
        f4bVar.setValue(new rma(rma.i(((rma) f4bVar.getValue()).a, j2)));
        bk7 bk7VarB = z8dVar.b();
        if (bk7VarB != null) {
            long jH = z8dVar.h(z8dVar.c());
            z8dVar.i(jH);
            long jC2 = bk7VarB.c();
            long jI2 = rma.i(xg7.I((int) (jC2 >> 32), (int) (jC2 & 4294967295L)), jH);
            long jP = d26.P(bk7VarB.a());
            long jI3 = xg7.I(Float.intBitsToFloat((int) (jP >> 32)) + rma.f(jI2), Float.intBitsToFloat((int) (jP & 4294967295L)) + rma.g(jI2));
            vmb vmbVarK2 = z8aVar.k();
            s sVar = z8dVar.e;
            switch (vmbVarK2.q) {
                case 4:
                    rpdVarE = ck7.E(vmbVarK2, sVar);
                    break;
                default:
                    rpdVarE = ck7.E(vmbVarK2, sVar);
                    break;
            }
            float f4 = rpdVarE.a;
            float f5 = rpdVarE.b;
            if (z8aVar.k().j()) {
                j = 4294967295L;
            } else {
                j = 4294967295L;
                if (z8dVar.h != eh7.t || z8dVar.d() != dsa.t) {
                    z = false;
                }
                if (z) {
                    jI = rma.h(jI3, z8dVar.q);
                } else {
                    if (!z) {
                        qp3.c();
                        return null;
                    }
                    jI = rma.i(jI2, z8dVar.q);
                }
                dsa dsaVarD = z8dVar.d();
                vmbVarK = z8aVar.k();
                switch (vmbVarK.q) {
                    case 4:
                        i = ((xk7) vmbVarK.t).q;
                        break;
                    default:
                        i = ((wn7) vmbVarK.t).o;
                        break;
                }
                i2 = -i;
                dsaVarD.getClass();
                iOrdinal = dsaVarD.ordinal();
                if (iOrdinal != 0) {
                    jC = bv3.c(0, i2);
                } else {
                    if (iOrdinal == 1) {
                        qp3.c();
                        return null;
                    }
                    jC = bv3.c(i2, 0);
                }
                long jI4 = rma.i(jI, xg7.I((int) (jC >> 32), (int) (jC & j)));
                f = nsh.f(jI4, z8dVar.d()) - f4;
                if (f < 0.0f) {
                    f = 0.0f;
                }
                f2 = f5 - nsh.f(jI4, z8dVar.d());
                if (f2 < 0.0f) {
                    f2 = 0.0f;
                }
                f3 = z8dVar.d;
                if (f < f3) {
                    zB = grdVar.b(zqd.q, (1.0f - zsk.t((f + f3) / (f3 * 2.0f), 0.0f, 1.0f)) * 10.0f, new s8d(z8dVar, (byte) 2), new w8d(z8dVar, null, (byte) 0));
                    b = 1;
                } else if (f2 < f3) {
                    b = 1;
                    zB = grdVar.b(zqd.t, (1.0f - zsk.t((f2 + f3) / (f3 * 2.0f), 0.0f, 1.0f)) * 10.0f, new s8d(z8dVar, (byte) 3), new w8d(z8dVar, null, (byte) 1));
                } else {
                    b = 1;
                    i53.A(grdVar.b, null, null, new erd(grdVar, null, (byte) 1), 3);
                    zB = false;
                }
                if (v4aVar.f()) {
                    p4gVar = grdVar.d;
                    if ((p4gVar == null && p4gVar.c() == b) || zB || (bk7VarA = z8d.a(z8dVar, qgl.e(jI2, jI3), z8aVar.k().n(), null, new m8d(bk7VarB, b), 4)) == null) {
                        obj3 = null;
                    } else {
                        obj3 = null;
                        i53.A(z8dVar.b, null, null, new u8d(z8dVar, bk7VarB, bk7VarA, null, (byte) 1), 3);
                    }
                    v4aVar.g(obj3);
                }
            }
            z = true;
            if (z) {
                jI = rma.h(jI3, z8dVar.q);
            } else {
                if (!z) {
                    qp3.c();
                    return null;
                }
                jI = rma.i(jI2, z8dVar.q);
            }
            dsa dsaVarD2 = z8dVar.d();
            vmbVarK = z8aVar.k();
            switch (vmbVarK.q) {
                case 4:
                    i = ((xk7) vmbVarK.t).q;
                    break;
                default:
                    i = ((wn7) vmbVarK.t).o;
                    break;
            }
            i2 = -i;
            dsaVarD2.getClass();
            iOrdinal = dsaVarD2.ordinal();
            if (iOrdinal != 0) {
                jC = bv3.c(0, i2);
            } else {
                if (iOrdinal == 1) {
                    qp3.c();
                    return null;
                }
                jC = bv3.c(i2, 0);
            }
            long jI5 = rma.i(jI, xg7.I((int) (jC >> 32), (int) (jC & j)));
            f = nsh.f(jI5, z8dVar.d()) - f4;
            if (f < 0.0f) {
                f = 0.0f;
            }
            f2 = f5 - nsh.f(jI5, z8dVar.d());
            if (f2 < 0.0f) {
                f2 = 0.0f;
            }
            f3 = z8dVar.d;
            if (f < f3) {
                zB = grdVar.b(zqd.q, (1.0f - zsk.t((f + f3) / (f3 * 2.0f), 0.0f, 1.0f)) * 10.0f, new s8d(z8dVar, (byte) 2), new w8d(z8dVar, null, (byte) 0));
                b = 1;
            } else if (f2 < f3) {
                b = 1;
                zB = grdVar.b(zqd.t, (1.0f - zsk.t((f2 + f3) / (f3 * 2.0f), 0.0f, 1.0f)) * 10.0f, new s8d(z8dVar, (byte) 3), new w8d(z8dVar, null, (byte) 1));
            } else {
                b = 1;
                i53.A(grdVar.b, null, null, new erd(grdVar, null, (byte) 1), 3);
                zB = false;
            }
            if (v4aVar.f()) {
                p4gVar = grdVar.d;
                if (p4gVar == null) {
                    obj3 = null;
                    i53.A(z8dVar.b, null, null, new u8d(z8dVar, bk7VarB, bk7VarA, null, (byte) 1), 3);
                } else {
                    obj3 = null;
                    i53.A(z8dVar.b, null, null, new u8d(z8dVar, bk7VarB, bk7VarA, null, (byte) 1), 3);
                }
                v4aVar.g(obj3);
            }
        }
        return woi.a;
    }
}
