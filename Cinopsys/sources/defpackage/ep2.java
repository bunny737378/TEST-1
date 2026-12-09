package defpackage;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ep2 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ et5 u;

    public /* synthetic */ ep2(byte b, et5 et5Var, boolean z) {
        this.q = b;
        this.t = z;
        this.u = et5Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        fm3 fm3Var;
        int iE;
        byte b = this.q;
        woi woiVar = woi.a;
        et5 et5Var = this.u;
        boolean z = this.t;
        switch (b) {
            case 0:
                ((ud7) obj).getClass();
                if (z) {
                    et5Var.b();
                }
                return woiVar;
            case 1:
                ((xcd) obj).f(!z && ((Boolean) et5Var.b()).booleanValue());
                return woiVar;
            case 2:
                l8e l8eVar = (l8e) obj;
                l8eVar.getClass();
                if (z) {
                    ga gaVar = new ga(et5Var, (byte) 17);
                    hd7[] hd7VarArr = j8e.a;
                    l8eVar.b(u7e.u, new k4(null, gaVar));
                } else {
                    ga gaVar2 = new ga(et5Var, (byte) 18);
                    hd7[] hd7VarArr2 = j8e.a;
                    l8eVar.b(u7e.t, new k4(null, gaVar2));
                }
                return woiVar;
            case 3:
                ((xcd) obj).c(z ? 1.0f : ((Number) et5Var.b()).floatValue());
                return woiVar;
            default:
                ku1 ku1Var = (ku1) obj;
                ku1Var.getClass();
                final float fB = ysf.b(ku1Var.q.i());
                float fB2 = (fB - ku1Var.b()) / 2.0f;
                float f = (fB2 * 2.0f) / shg.b;
                final int iCeil = (int) Math.ceil(fB);
                float f2 = 0.62486935f / fB2;
                float f3 = iCeil / 2.0f;
                fm3 fm3Var2 = new fm3(new qhg(0.5f, 0.3f, 0.05f));
                float f4 = (fB2 * 0.74f) / 0.62f;
                int i = iCeil * iCeil;
                int[] iArr = new int[i];
                int i2 = 0;
                while (true) {
                    final boolean z2 = this.t;
                    if (i2 >= i) {
                        final float f5 = fB2;
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iArr, iCeil, iCeil, Bitmap.Config.ARGB_8888);
                        bitmapCreateBitmap.getClass();
                        final hv hvVar = new hv(bitmapCreateBitmap);
                        vua vuaVar = vua.e;
                        final ew ewVarL = whg.l(vuaVar, f);
                        final ew ewVarL2 = whg.l(vuaVar, (1.0f - ((ku1Var.b() * 0.9f) / f5)) * f);
                        final ew ewVarL3 = z2 ? whg.l(vuaVar, f * 0.74f) : null;
                        final ew ewVarD = whg.d(f);
                        float[] fArr = shg.h;
                        final float f6 = fArr[0];
                        final float f7 = fArr[1];
                        final float fB3 = ku1Var.b() * Math.max(0.35f, (fB / ku1Var.b()) / 60.0f);
                        float f8 = 0.18f * f * 1.1f;
                        final gdg gdgVar = new gdg(f8, 0.0f, 1, 1, null, 18);
                        final gdg gdgVar2 = new gdg(f8 * 0.92f, 0.0f, 1, 1, null, 18);
                        final gdg gdgVar3 = new gdg(ku1Var.b() * 0.5f, 0.0f, 0, 0, null, 30);
                        final et5 et5Var2 = this.u;
                        return ku1Var.a(new gt5() { // from class: vhg
                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r1v0, types: [float] */
                            /* JADX WARN: Type inference failed for: r1v1 */
                            /* JADX WARN: Type inference failed for: r1v15, types: [ph4, w04] */
                            /* JADX WARN: Type inference failed for: r1v16 */
                            /* JADX WARN: Type inference failed for: r1v17 */
                            /* JADX WARN: Type inference failed for: r1v18, types: [ph4] */
                            /* JADX WARN: Type inference failed for: r1v19 */
                            /* JADX WARN: Type inference failed for: r1v2, types: [ph4] */
                            /* JADX WARN: Type inference failed for: r1v20, types: [ph4] */
                            /* JADX WARN: Type inference failed for: r1v21 */
                            /* JADX WARN: Type inference failed for: r1v22 */
                            @Override // defpackage.gt5
                            public final Object j(Object obj2) throws Throwable {
                                float f9;
                                ew ewVar = ewVarL;
                                ew ewVar2 = ewVarL2;
                                float f10 = f6;
                                float f11 = f7;
                                ?? r1 = f5;
                                float f12 = fB;
                                gdg gdgVar4 = gdgVar3;
                                float f13 = fB3;
                                ew ewVar3 = ewVarD;
                                gdg gdgVar5 = gdgVar2;
                                hv hvVar2 = hvVar;
                                int i3 = iCeil;
                                et5 et5Var3 = et5Var2;
                                gdg gdgVar6 = gdgVar;
                                ph4 ph4Var = (ph4) obj2;
                                ph4Var.getClass();
                                float fIntBitsToFloat = Float.intBitsToFloat((int) (ph4Var.i() >> 32)) / 2.0f;
                                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (ph4Var.i() & 4294967295L)) / 2.0f;
                                ((p26) ph4Var.E0().t).E(fIntBitsToFloat, fIntBitsToFloat2);
                                try {
                                    ai2 ai2VarE0 = ph4Var.E0();
                                    long jO = ai2VarE0.O();
                                    ai2VarE0.H().j();
                                    try {
                                        try {
                                            ((p26) ai2VarE0.t).g(ewVar, 1);
                                            float f14 = (-i3) / 2.0f;
                                            ph4.C(ph4Var, hvVar2, (((long) Float.floatToRawIntBits(f14)) << 32) | (((long) Float.floatToRawIntBits(f14)) & 4294967295L), null, 60);
                                            r1 = ph4Var;
                                            try {
                                                whg.h(r1, f12, ((Number) et5Var3.b()).floatValue());
                                                ai2VarE0.H().q();
                                                ai2VarE0.j0(jO);
                                                float f15 = r1 * 2.0f;
                                                try {
                                                    whg.c(r1, ewVar2, f10, f11, f15, r1.b() * 1.1f, 1.0f, true);
                                                    ew ewVar4 = ewVarL3;
                                                    if (ewVar4 != null) {
                                                        try {
                                                            try {
                                                                whg.c(r1, ewVar4, f10, f11, f15, Math.max(r1.b() * 0.7f, f12 / 34.0f), 0.8f, false);
                                                                f9 = f10;
                                                                fIntBitsToFloat2 = fIntBitsToFloat2;
                                                            } catch (Throwable th) {
                                                                th = th;
                                                                r1 = r1;
                                                                fIntBitsToFloat = fIntBitsToFloat;
                                                                fIntBitsToFloat2 = fIntBitsToFloat2;
                                                                ((p26) r1.E0().t).E(-fIntBitsToFloat, -fIntBitsToFloat2);
                                                                throw th;
                                                            }
                                                        } catch (Throwable th2) {
                                                            th = th2;
                                                            fIntBitsToFloat = fIntBitsToFloat;
                                                        }
                                                    } else {
                                                        f9 = f10;
                                                    }
                                                    fIntBitsToFloat = fIntBitsToFloat;
                                                    ph4.d1(r1, ewVar, whg.m, 0.0f, gdgVar4, 52);
                                                    float f16 = (-f9) * f13;
                                                    float f17 = (-r8) * f13;
                                                    ((p26) r1.E0().t).E(f16, f17);
                                                    try {
                                                        try {
                                                            ph4.d1(r1, ewVar3, wl2.c(0.55f, whg.c), 0.0f, gdgVar6, 52);
                                                            ((p26) r1.E0().t).E(-f16, -f17);
                                                            float f18 = f9 * f13 * 0.8f;
                                                            float f19 = f11 * f13 * 0.8f;
                                                            ((p26) r1.E0().t).E(f18, f19);
                                                            try {
                                                                try {
                                                                    ph4.d1(r1, ewVar3, wl2.c(0.55f, rn3.f(30, 16, 0, 255)), 0.0f, gdgVar6, 52);
                                                                    ((p26) r1.E0().t).E(-f18, -f19);
                                                                    try {
                                                                        ph4.d1(r1, ewVar3, z2 ? -63857230159544320L : -55404322204155904L, 0.0f, gdgVar5, 52);
                                                                        ((p26) r1.E0().t).E(-fIntBitsToFloat, -fIntBitsToFloat2);
                                                                        return woi.a;
                                                                    } catch (Throwable th3) {
                                                                        th = th3;
                                                                        r1 = r1;
                                                                        ((p26) r1.E0().t).E(-fIntBitsToFloat, -fIntBitsToFloat2);
                                                                        throw th;
                                                                    }
                                                                } catch (Throwable th4) {
                                                                    th = th4;
                                                                    r1 = r1;
                                                                    ((p26) r1.E0().t).E(-f18, -f19);
                                                                    throw th;
                                                                }
                                                            } catch (Throwable th5) {
                                                                th = th5;
                                                            }
                                                        } catch (Throwable th6) {
                                                            th = th6;
                                                            r1 = r1;
                                                            ((p26) r1.E0().t).E(-f16, -f17);
                                                            throw th;
                                                        }
                                                    } catch (Throwable th7) {
                                                        th = th7;
                                                    }
                                                } catch (Throwable th8) {
                                                    th = th8;
                                                    fIntBitsToFloat = fIntBitsToFloat;
                                                    r1 = r1;
                                                }
                                            } catch (Throwable th9) {
                                                th = th9;
                                                ai2VarE0.H().q();
                                                ai2VarE0.j0(jO);
                                                throw th;
                                            }
                                        } catch (Throwable th10) {
                                            th = th10;
                                        }
                                    } catch (Throwable th11) {
                                        th = th11;
                                    }
                                } catch (Throwable th12) {
                                    th = th12;
                                    r1 = ph4Var;
                                }
                            }
                        });
                    }
                    float f9 = ((i2 % iCeil) + 0.5f) - f3;
                    float f10 = f9 * f2;
                    float f11 = ((i2 / iCeil) + 0.5f) - f3;
                    float f12 = f11 * f2;
                    int i3 = i2;
                    float f13 = (f12 * f12) + (f10 * f10);
                    fm3 fm3Var3 = fm3Var2;
                    float f14 = f2;
                    float f15 = f3;
                    float fSqrt = (float) Math.sqrt(f13 + 1.0f);
                    float fSqrt2 = ((float) Math.sqrt(f13)) / (f14 * fB2);
                    float fD = 1.0f - (shg.d(0.45f, 1.05f, fSqrt2) * 0.25f);
                    if (z2) {
                        if (fSqrt2 > 0.74f) {
                            float fAtan2 = (((float) Math.atan2(f12, f10)) / 6.2831855f) + 1.25f;
                            float fFloor = fAtan2 - ((float) Math.floor(fAtan2));
                            iE = shg.c(f10 / fSqrt, f12 / fSqrt, 1.0f / fSqrt, shg.b(0, fFloor), shg.b(8, fFloor), shg.b(4, fFloor), 0.5f, 0.05f, 0.3f, fD * 1.15f);
                        } else {
                            fB2 = fB2;
                            fm3Var3.a(f9 / f4, f11 / f4, f4);
                            fm3Var = fm3Var3;
                            iE = shg.e(fm3Var.d, fD * 1.8f);
                        }
                        iArr[i3] = iE;
                        i2 = i3 + 1;
                        fm3Var2 = fm3Var;
                        f2 = f14;
                        f3 = f15;
                        fB2 = fB2;
                    } else {
                        float[] fArr2 = shg.t;
                        iE = shg.c(f10 / fSqrt, f12 / fSqrt, 1.0f / fSqrt, fArr2[0], fArr2[1], fArr2[2], 0.5f, 0.06f, 0.45f, fD * 1.3f);
                    }
                    fm3Var = fm3Var3;
                    iArr[i3] = iE;
                    i2 = i3 + 1;
                    fm3Var2 = fm3Var;
                    f2 = f14;
                    f3 = f15;
                    fB2 = fB2;
                }
                break;
        }
    }
}
