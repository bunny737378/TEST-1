package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class we1 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ s3h t;

    public /* synthetic */ we1(s3h s3hVar, byte b) {
        this.q = b;
        this.t = s3hVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        dh7 dh7VarR;
        b1d b1dVar;
        byte b = this.q;
        woi woiVar = woi.a;
        s3h s3hVar = this.t;
        switch (b) {
            case 0:
                return s3hVar.q(true, false);
            case 1:
                return s3hVar.q(false, false);
            case 2:
                return Boolean.valueOf(s3hVar.k(false).a);
            case 3:
                egi egiVar = s3hVar.a;
                boolean zD = h5h.d(egiVar.f().v);
                f4b f4bVar = s3hVar.s;
                if (zD) {
                    if (((c6h) f4bVar.getValue()) != c6h.t) {
                        return null;
                    }
                } else if (((c6h) f4bVar.getValue()) != c6h.u) {
                    return null;
                }
                if (s3hVar.m() != null || !((Boolean) s3hVar.k.getValue()).booleanValue() || (dh7VarR = s3hVar.r()) == null) {
                    return null;
                }
                b1d b1dVarW = q6e.W(dh7VarR);
                b1d b1dVarG = qgl.g(dh7VarR.Y(b1dVarW.g()), b1dVarW.f());
                dh7 dh7VarR2 = s3hVar.r();
                if (dh7VarR2 == null) {
                    m17.d("textLayoutCoordinates should not be null.");
                    qp3.j();
                    return null;
                }
                long j = egiVar.f().v;
                if (h5h.d(j)) {
                    b1d b1dVarL = s3hVar.l();
                    b1dVar = qgl.g(dh7VarR2.Y(b1dVarL.g()), b1dVarL.f());
                } else {
                    long jY = dh7VarR2.Y(s3hVar.p(true));
                    long jY2 = dh7VarR2.Y(s3hVar.p(false));
                    u4h u4hVarD = s3hVar.b.d();
                    if (u4hVarD == null) {
                        b1dVar = b1d.e;
                    } else {
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (dh7VarR2.Y(((long) Float.floatToRawIntBits(u4hVarD.c((int) (j >> 32)).b)) & 4294967295L) & 4294967295L));
                        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (dh7VarR2.Y(((long) Float.floatToRawIntBits(u4hVarD.c((int) (j & 4294967295L)).b)) & 4294967295L) & 4294967295L));
                        int i = (int) (jY >> 32);
                        int i2 = (int) (jY2 >> 32);
                        float fMin = Math.min(Float.intBitsToFloat(i), Float.intBitsToFloat(i2));
                        float fMax = Math.max(Float.intBitsToFloat(i), Float.intBitsToFloat(i2));
                        if (fMin == fMax) {
                            fMax += 1.0f;
                        }
                        b1dVar = new b1d(fMin, Math.min(fIntBitsToFloat, fIntBitsToFloat2), fMax, Math.max(Float.intBitsToFloat((int) (jY & 4294967295L)), Float.intBitsToFloat((int) (jY2 & 4294967295L))));
                    }
                }
                if (b1dVar.k(b1dVarG)) {
                    return b1dVar.i(b1dVarG);
                }
                return null;
            case 4:
                return (b1d) s3hVar.x.getValue();
            case 5:
                return s3hVar.a.f();
            case 6:
                s3hVar.b();
                return woiVar;
            case 7:
                return Boolean.valueOf(!((Boolean) s3hVar.t.getValue()).booleanValue());
            case 8:
                egi egiVar2 = s3hVar.a;
                y3h y3hVar = egiVar2.a;
                uq3 uq3Var = egiVar2.b;
                y3hVar.b.a().r();
                q0h q0hVar = y3hVar.b;
                q6e.S(q0hVar, 0, q0hVar.u.length());
                y3hVar.b(uq3Var, true, l1h.q);
                y3hVar.f(true);
                y3hVar.e(y3hVar.b.w);
                return woiVar;
            default:
                et5 et5Var = s3hVar.l;
                if (et5Var != null) {
                    et5Var.b();
                }
                return woiVar;
        }
    }
}
