package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class kpc {
    public static final ded a;
    public static final ded b;

    static {
        Float fValueOf = Float.valueOf(69.0f);
        List listO = bn1.O(fValueOf, Float.valueOf(57.0f), Float.valueOf(48.0f));
        po5 po5Var = po5.z;
        a = new ded(listO, 1.3478261f, po5Var, -0.02d, 1);
        b = new ded(bn1.O(Float.valueOf(108.0f), Float.valueOf(93.0f), fValueOf), 1.3f, po5Var, -0.02d, 0);
    }

    public static final void a(final rke rkeVar, final fz1 fz1Var, gt5 gt5Var, uu5 uu5Var, int i) {
        double d;
        Long l;
        long j;
        int i2;
        uu5 uu5Var2 = uu5Var;
        bz1 bz1Var = rkeVar.a;
        nz1 nz1Var = rkeVar.b;
        rt6 rt6Var = fz1Var.a;
        gt5Var.getClass();
        uu5Var2.k0(-758849026);
        int i3 = (uu5Var2.i(gt5Var) ? 256 : 128) | i | (uu5Var2.g(rkeVar) ? 4 : 2) | (uu5Var2.g(fz1Var) ? 32 : 16);
        if (uu5Var2.Y(i3 & 1, (i3 & 147) != 146)) {
            d17 d17VarW = dq4.w(nz1Var);
            final long jV = ch2.v(nz1Var, fz1Var, uu5Var2);
            ir5 ir5VarE = tz1.e(bz1Var);
            boolean z = bz1Var == bz1.v;
            boolean zG = uu5Var2.g(rt6Var) | uu5Var2.f(jV);
            Object objT = uu5Var2.T();
            jy1 jy1Var = a13.a;
            if (zG || objT == jy1Var) {
                if (rt6Var != null) {
                    long jLongValue = 4294967295L;
                    long jY = ((long) rn3.Y(jV)) & 4294967295L;
                    long jM = ez1.m(rt6Var);
                    boolean z2 = nz1Var == nz1.q;
                    iji ijiVarE = d77.e(jM);
                    double dDoubleValue = ((Number) ijiVarE.q).doubleValue();
                    double dDoubleValue2 = ((Number) ijiVarE.t).doubleValue();
                    double dDoubleValue3 = ((Number) ijiVarE.u).doubleValue();
                    if (z2) {
                        d = -0.05d;
                    } else {
                        dDoubleValue3 = Math.max(dDoubleValue3, 0.65d);
                        d = 0.05d;
                    }
                    Iterator it = new td4(d9e.T(new wy1(d, (byte) 1), Double.valueOf(dDoubleValue3)), new ta1((byte) 17), (byte) 1).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            l = null;
                            break;
                        }
                        long jF = d77.f(dDoubleValue, dDoubleValue2, ((Double) it.next()).doubleValue());
                        Long lValueOf = Long.valueOf(jF);
                        Iterator it2 = it;
                        long j2 = jY;
                        if (ick.D(jF, j2) >= 3.0d) {
                            l = lValueOf;
                            break;
                        } else {
                            jY = j2;
                            it = it2;
                        }
                    }
                    if (l != null) {
                        jLongValue = l.longValue();
                    } else if (z2) {
                        jLongValue = 4278190080L;
                    }
                    objT = new wl2(jLongValue << 32);
                } else {
                    objT = null;
                }
                uu5Var2 = uu5Var;
                uu5Var2.t0(objT);
            }
            wl2 wl2Var = (wl2) objT;
            if (rkeVar.A) {
                j = rkeVar.z << 32;
            } else {
                j = wl2Var != null ? wl2Var.a : d17VarW.b;
            }
            long j3 = j;
            String str = rkeVar.m;
            ded dedVar = (str != null ? str.length() : 0) <= 12 ? b : a;
            int iOrdinal = bz1Var.ordinal();
            if (iOrdinal == 0) {
                i2 = 5;
            } else if (iOrdinal != 1) {
                i2 = 2;
                if (iOrdinal != 2) {
                    qp3.c();
                    return;
                }
            } else {
                i2 = 4;
            }
            int i4 = i3 & 14;
            ded dedVar2 = dedVar;
            j27 j27VarS = ch2.s(rkeVar, dedVar2, 936, i2, false, uu5Var2, i4 | 25024, 32);
            uu5 uu5Var3 = uu5Var2;
            sr9 sr9VarW = v76.w(ttf.d(pr9.q, 1.0f), jV, qt.e);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode = Long.hashCode(uu5Var3.U);
            scb scbVarM = uu5Var3.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var3, sr9VarW);
            u03.d.getClass();
            uu5Var3.m0();
            if (uu5Var3.T) {
                uu5Var3.l(ci7.l0);
            } else {
                uu5Var3.w0();
            }
            tl8.P(akd.y, uu5Var3, wa9VarC);
            tl8.P(akd.x, uu5Var3, scbVarM);
            tl8.P(akd.z, uu5Var3, Integer.valueOf(iHashCode));
            tl8.K(uu5Var3);
            tl8.P(akd.w, uu5Var3, sr9VarF0);
            int size = ((List) j27VarS.t).size() - 1;
            boolean zI = ((i3 & 896) == 256) | uu5Var3.i(j27VarS);
            Object objT2 = uu5Var3.T();
            if (zI || objT2 == jy1Var) {
                objT2 = new xa2(gt5Var, j27VarS, (byte) 3);
                uu5Var3.t0(objT2);
            }
            tz1.d(ir5VarE, size, null, (gt5) objT2, ul8.N(-1546837039, new wt5() { // from class: jpc
                /* JADX WARN: Code duplicated, block: B:20:0x0059  */
                @Override // defpackage.wt5
                public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
                    int iIntValue = ((Integer) obj).intValue();
                    ((Integer) obj2).getClass();
                    uu5 uu5Var4 = (uu5) obj3;
                    int iIntValue2 = ((Integer) obj4).intValue();
                    if ((iIntValue2 & 6) == 0) {
                        iIntValue2 |= uu5Var4.e(iIntValue) ? 4 : 2;
                    }
                    if (uu5Var4.Y(iIntValue2 & 1, (iIntValue2 & 131) != 130)) {
                        rke rkeVar2 = rkeVar;
                        if (rkeVar2.s != null) {
                            fz1 fz1Var2 = fz1Var;
                            if (fz1Var2.b != null) {
                                uu5Var4.i0(-1118021372);
                                ch2.c(fz1Var2.b, jV, iIntValue, rkeVar2.a.q, uu5Var4, (iIntValue2 << 6) & 896);
                                uu5Var4.r(false);
                            } else {
                                uu5Var4.i0(-1117916623);
                                uu5Var4.r(false);
                            }
                        } else {
                            uu5Var4.i0(-1117916623);
                            uu5Var4.r(false);
                        }
                    } else {
                        uu5Var4.b0();
                    }
                    return woi.a;
                }
            }, uu5Var3), ul8.N(-1071454131, new soc(j27VarS, fz1Var, rkeVar, d17VarW, dedVar2, j3, z), uu5Var3), uu5Var3, 221184, 4);
            uu5Var2 = uu5Var;
            fke.d(rkeVar, ir5VarE.c, d17VarW.b, fz1Var, uu5Var2, i4 | ((i3 << 6) & 7168), 0);
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ab2(rkeVar, fz1Var, gt5Var, i, (byte) 2);
        }
    }
}
