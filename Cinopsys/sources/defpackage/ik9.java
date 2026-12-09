package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ik9 {
    public static final /* synthetic */ int a = 0;

    static {
        leg.L(2, 4.0f);
        ((Boolean) cpb.a.getValue()).getClass();
    }

    public static final void a(sr9 sr9Var, f4a f4aVar, et5 et5Var, lqd lqdVar, fje fjeVar, long j, float f, float f2, cz2 cz2Var, uu5 uu5Var, int i) {
        Object objQ;
        Object objA;
        boolean z;
        Object objQ2;
        uu5Var.k0(-1278879194);
        int i2 = i | (uu5Var.g(sr9Var) ? 4 : 2) | (uu5Var.g(f4aVar) ? 32 : 16) | (uu5Var.i(et5Var) ? 256 : 128) | (uu5Var.g(lqdVar) ? 2048 : 1024) | (uu5Var.g(fjeVar) ? 16384 : 8192) | (uu5Var.f(j) ? 131072 : 65536) | (uu5Var.d(f) ? 1048576 : 524288) | (uu5Var.d(f2) ? 8388608 : 4194304) | (uu5Var.g(null) ? 67108864 : 33554432) | (uu5Var.i(cz2Var) ? 536870912 : 268435456);
        if (uu5Var.Y(i2 & 1, (i2 & 306783379) != 306783378)) {
            qgi qgiVarV = bki.V(f4aVar, "DropDownMenu", uu5Var, 48, 0);
            id5 id5VarI0 = jn4.i0(1, uu5Var);
            id5 id5VarI1 = jn4.i0(4, uu5Var);
            zji zjiVar = ick.i;
            boolean zH = qgiVarV.h();
            znk znkVar = qgiVarV.a;
            Object obj = a13.a;
            if (zH) {
                znkVar = znkVar;
                id5VarI1 = id5VarI1;
                uu5Var.i0(1666827533);
                uu5Var.r(false);
                objQ = znkVar.q();
            } else {
                uu5Var.i0(1666573488);
                boolean zG = uu5Var.g(qgiVarV);
                objQ = uu5Var.T();
                if (zG || objQ == obj) {
                    syf syfVarR = xw2.r();
                    gt5 gt5VarE = syfVarR != null ? syfVarR.e() : null;
                    syf syfVarU = xw2.u(syfVarR);
                    try {
                        Object objQ3 = znkVar.q();
                        xw2.x(syfVarR, syfVarU, gt5VarE);
                        uu5Var.t0(objQ3);
                        objQ = objQ3;
                    } catch (Throwable th) {
                        xw2.x(syfVarR, syfVarU, gt5VarE);
                        throw th;
                    }
                } else {
                    znkVar = znkVar;
                }
                uu5Var.r(false);
            }
            boolean zBooleanValue = ((Boolean) objQ).booleanValue();
            uu5Var.i0(-904349302);
            float f3 = zBooleanValue ? 1.0f : 0.8f;
            uu5Var.r(false);
            Float fValueOf = Float.valueOf(f3);
            boolean zG2 = uu5Var.g(qgiVarV);
            Object objT = uu5Var.T();
            if (zG2 || objT == obj) {
                objT = gzf.a(new hk9(qgiVarV, (byte) 0));
                uu5Var.t0(objT);
            }
            boolean zBooleanValue2 = ((Boolean) ((d5g) objT).getValue()).booleanValue();
            uu5Var.i0(-904349302);
            float f4 = zBooleanValue2 ? 1.0f : 0.8f;
            uu5Var.r(false);
            Float fValueOf2 = Float.valueOf(f4);
            boolean zG3 = uu5Var.g(qgiVarV);
            Object objT2 = uu5Var.T();
            if (zG3 || objT2 == obj) {
                objA = gzf.a(new hk9(qgiVarV, (byte) 1));
                uu5Var.t0(objA);
            } else {
                objA = objT2;
            }
            uu5Var.i0(-257488561);
            uu5Var.r(false);
            ngi ngiVarO = bki.o(qgiVarV, fValueOf, fValueOf2, id5VarI0, zjiVar, uu5Var, 0);
            if (qgiVarV.h()) {
                z = false;
                uu5Var.i0(1666827533);
                uu5Var.r(false);
                objQ2 = znkVar.q();
            } else {
                uu5Var.i0(1666573488);
                boolean zG4 = uu5Var.g(qgiVarV);
                objQ2 = uu5Var.T();
                if (zG4 || objQ2 == obj) {
                    syf syfVarR2 = xw2.r();
                    gt5 gt5VarE2 = syfVarR2 != null ? syfVarR2.e() : null;
                    syf syfVarU2 = xw2.u(syfVarR2);
                    try {
                        Object objQ4 = znkVar.q();
                        xw2.x(syfVarR2, syfVarU2, gt5VarE2);
                        uu5Var.t0(objQ4);
                        objQ2 = objQ4;
                    } catch (Throwable th2) {
                        xw2.x(syfVarR2, syfVarU2, gt5VarE2);
                        throw th2;
                    }
                }
                z = false;
                uu5Var.r(false);
            }
            boolean zBooleanValue3 = ((Boolean) objQ2).booleanValue();
            uu5Var.i0(2062693622);
            float f5 = zBooleanValue3 ? 1.0f : 0.0f;
            uu5Var.r(z);
            Float fValueOf3 = Float.valueOf(f5);
            boolean zG5 = uu5Var.g(qgiVarV);
            Object objT3 = uu5Var.T();
            if (zG5 || objT3 == obj) {
                objT3 = gzf.a(new hk9(qgiVarV, (byte) 2));
                uu5Var.t0(objT3);
            }
            boolean zBooleanValue4 = ((Boolean) ((d5g) objT3).getValue()).booleanValue();
            uu5Var.i0(2062693622);
            float f6 = zBooleanValue4 ? 1.0f : 0.0f;
            uu5Var.r(false);
            Float fValueOf4 = Float.valueOf(f6);
            boolean zG6 = uu5Var.g(qgiVarV);
            Object objT4 = uu5Var.T();
            if (zG6 || objT4 == obj) {
                objT4 = gzf.a(new hk9(qgiVarV, (byte) 3));
                uu5Var.t0(objT4);
            }
            uu5Var.i0(-1585412933);
            uu5Var.r(false);
            ngi ngiVarO2 = bki.o(qgiVarV, fValueOf3, fValueOf4, id5VarI1, zjiVar, uu5Var, 0);
            boolean zBooleanValue5 = ((Boolean) uu5Var.k(e37.a)).booleanValue();
            boolean zH2 = uu5Var.h(zBooleanValue5) | uu5Var.g(ngiVarO) | ((i2 & 112) == 32) | uu5Var.g(ngiVarO2) | ((i2 & 896) == 256);
            Object objT5 = uu5Var.T();
            if (zH2 || objT5 == obj) {
                objT5 = new fk9(zBooleanValue5, f4aVar, et5Var, ngiVarO, ngiVarO2);
                uu5Var.t0(objT5);
            }
            int i3 = i2 >> 9;
            int i4 = (i3 & 112) | 12582912 | (i3 & 896);
            int i5 = i2 >> 6;
            gjg.a(ick.Z(pr9.q, (gt5) objT5), fjeVar, j, 0L, f, f2, null, ul8.N(-816027071, new nd9(sr9Var, lqdVar, cz2Var), uu5Var), uu5Var, i4 | (57344 & i5) | (458752 & i5) | (i5 & 3670016), 8);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new sv(sr9Var, f4aVar, et5Var, lqdVar, fjeVar, j, f, f2, cz2Var, i);
        }
    }

    public static final void b(ut5 ut5Var, et5 et5Var, sr9 sr9Var, ut5 ut5Var2, cz2 cz2Var, boolean z, xj9 xj9Var, s1b s1bVar, uu5 uu5Var, int i) {
        int i2;
        et5 et5Var2;
        sr9 sr9Var2;
        uu5Var.k0(-1325192924);
        if ((i & 6) == 0) {
            i2 = (uu5Var.i(ut5Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            et5Var2 = et5Var;
            i2 |= uu5Var.i(et5Var2) ? 32 : 16;
        } else {
            et5Var2 = et5Var;
        }
        if ((i & 384) == 0) {
            sr9Var2 = sr9Var;
            i2 |= uu5Var.g(sr9Var2) ? 256 : 128;
        } else {
            sr9Var2 = sr9Var;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var.i(ut5Var2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= uu5Var.i(cz2Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= uu5Var.h(z) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= uu5Var.g(xj9Var) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= uu5Var.g(s1bVar) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i2 |= uu5Var.g(null) ? 67108864 : 33554432;
        }
        if (uu5Var.Y(i2 & 1, (38347923 & i2) != 38347922)) {
            sr9 sr9VarE0 = leg.E0(ttf.s(ttf.f(ayc.p(sr9Var2, null, sfd.a(true, 0.0f, 0L, null, 254), z, null, null, et5Var2, 24), 1.0f), 112.0f, 48.0f, 280.0f, 0.0f, 8), s1bVar);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var, 48);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarE0);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, xhdVarA);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            r4h.a(((pl8) uu5Var.k(sl8.a)).b.m, ul8.N(865999929, new ob((Object) ut5Var2, (Object) xj9Var, z, (Object) cz2Var, (Object) ut5Var, (byte) 16), uu5Var), uu5Var, 48);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ek9(ut5Var, et5Var, sr9Var, ut5Var2, cz2Var, z, xj9Var, s1bVar, i);
        }
    }
}
