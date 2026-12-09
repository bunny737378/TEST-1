package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class db3 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ z2h t;

    public /* synthetic */ db3(z2h z2hVar, byte b) {
        this.q = b;
        this.t = z2hVar;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0100  */
    @Override // defpackage.gt5
    public final Object j(Object obj) {
        b1d b1dVar;
        dh7 dh7VarD;
        float fIntBitsToFloat;
        dh7 dh7VarD2;
        dh7 dh7VarD3;
        dh7 dh7VarD4;
        dh7 dh7VarD5;
        byte b = this.q;
        z2h z2hVar = this.t;
        switch (b) {
            case 0:
                return new mu(z2hVar, (byte) 8);
            case 1:
                z2hVar.s();
                return woi.a;
            default:
                dh7 dh7Var = (dh7) obj;
                eq7 eq7Var = z2hVar.d;
                if (eq7Var == null) {
                    b1dVar = b1d.e;
                } else {
                    if (eq7Var.p) {
                        eq7Var = null;
                    }
                    if (eq7Var != null) {
                        ana anaVar = z2hVar.b;
                        long j = z2hVar.l().b;
                        int i = h5h.c;
                        int iG = anaVar.g((int) (j >> 32));
                        int iG2 = z2hVar.b.g((int) (z2hVar.l().b & 4294967295L));
                        eq7 eq7Var2 = z2hVar.d;
                        long jY = 0;
                        long jY2 = (eq7Var2 == null || (dh7VarD5 = eq7Var2.d()) == null) ? 0L : dh7VarD5.Y(z2hVar.j(true));
                        eq7 eq7Var3 = z2hVar.d;
                        if (eq7Var3 != null && (dh7VarD4 = eq7Var3.d()) != null) {
                            jY = dh7VarD4.Y(z2hVar.j(false));
                        }
                        eq7 eq7Var4 = z2hVar.d;
                        float fIntBitsToFloat2 = 0.0f;
                        if (eq7Var4 == null || (dh7VarD3 = eq7Var4.d()) == null) {
                            fIntBitsToFloat = 0.0f;
                        } else {
                            v4h v4hVarE = eq7Var.e();
                            fIntBitsToFloat = Float.intBitsToFloat((int) (dh7VarD3.Y(((long) Float.floatToRawIntBits(v4hVarE != null ? v4hVarE.a.c(iG).b : 0.0f)) & 4294967295L) & 4294967295L));
                        }
                        eq7 eq7Var5 = z2hVar.d;
                        if (eq7Var5 != null && (dh7VarD2 = eq7Var5.d()) != null) {
                            v4h v4hVarE2 = eq7Var.e();
                            fIntBitsToFloat2 = Float.intBitsToFloat((int) (dh7VarD2.Y(((long) Float.floatToRawIntBits(v4hVarE2 != null ? v4hVarE2.a.c(iG2).b : 0.0f)) & 4294967295L) & 4294967295L));
                        }
                        int i2 = (int) (jY2 >> 32);
                        int i3 = (int) (jY >> 32);
                        b1dVar = new b1d(Math.min(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3)), Math.min(fIntBitsToFloat, fIntBitsToFloat2), Math.max(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3)), (eq7Var.a.g.b() * 25.0f) + Math.max(Float.intBitsToFloat((int) (jY2 & 4294967295L)), Float.intBitsToFloat((int) (jY & 4294967295L))));
                    } else {
                        b1dVar = b1d.e;
                    }
                }
                eq7 eq7Var6 = z2hVar.d;
                if (eq7Var6 == null || (dh7VarD = eq7Var6.d()) == null) {
                    return null;
                }
                return u6e.q0(b1dVar, dh7VarD, dh7Var);
        }
    }
}
