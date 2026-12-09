package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class tz1 {
    public static final List a = bn1.O(Float.valueOf(1.35f), Float.valueOf(1.3f), Float.valueOf(1.25f), Float.valueOf(1.2f), Float.valueOf(1.15f), Float.valueOf(1.1f), Float.valueOf(1.05f));
    public static final List b = bn1.O(Float.valueOf(0.85f), Float.valueOf(0.75f), Float.valueOf(0.65f), Float.valueOf(0.6f));

    public static final void a(final ir5 ir5Var, final int i, final jq jqVar, final int i2, final boolean z, gt5 gt5Var, wt5 wt5Var, final cz2 cz2Var, uu5 uu5Var, int i3) {
        int i4;
        wt5 wt5Var2;
        jqVar.getClass();
        gt5Var.getClass();
        uu5Var.k0(-1365121426);
        if ((i3 & 6) == 0) {
            i4 = (uu5Var.g(ir5Var) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        byte b2 = 16;
        if ((i3 & 48) == 0) {
            i4 |= uu5Var.e(i) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= uu5Var.e(jqVar.ordinal()) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= uu5Var.e(i2) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= uu5Var.h(z) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            i4 |= uu5Var.i(gt5Var) ? 131072 : 65536;
        }
        if ((1572864 & i3) == 0) {
            wt5Var2 = wt5Var;
            i4 |= uu5Var.i(wt5Var2) ? 1048576 : 524288;
        } else {
            wt5Var2 = wt5Var;
        }
        if ((i3 & 12582912) == 0) {
            i4 |= uu5Var.i(cz2Var) ? 8388608 : 4194304;
        }
        if (uu5Var.Y(i4 & 1, (i4 & 4793491) != 4793490)) {
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = new c4b(0);
                uu5Var.t0(objT);
            }
            final c4b c4bVar = (c4b) objT;
            e4a e4aVarN = tl8.N(gt5Var, uu5Var);
            boolean zG = uu5Var.g(e4aVarN);
            Object objT2 = uu5Var.T();
            if (zG || objT2 == jy1Var) {
                objT2 = new a0(b2, (ja3) null, c4bVar, e4aVarN);
                uu5Var.t0(objT2);
            }
            jn4.h((ut5) objT2, uu5Var, woi.a);
            sr9 sr9VarD = ttf.d(pr9.q, 1.0f);
            boolean z2 = ((i4 & 14) == 4) | ((29360128 & i4) == 8388608) | ((i4 & 7168) == 2048) | ((i4 & 112) == 32) | ((57344 & i4) == 16384) | ((i4 & 896) == 256) | ((i4 & 3670016) == 1048576);
            Object objT3 = uu5Var.T();
            if (z2 || objT3 == jy1Var) {
                final wt5 wt5Var3 = wt5Var2;
                ut5 ut5Var = new ut5() { // from class: pz1
                    /* JADX WARN: Code duplicated, block: B:67:0x01d4  */
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        int i5;
                        m1d m1dVar;
                        int i6;
                        xdg xdgVar;
                        float f;
                        int i7;
                        long j;
                        int i8;
                        int iMax;
                        int i9;
                        int iU;
                        int i10;
                        float f2;
                        float fMin;
                        int i11;
                        xdg xdgVar2 = (xdg) obj;
                        xdgVar2.getClass();
                        ir5 ir5Var2 = ir5Var;
                        short s = ir5Var2.b;
                        int i12 = ir5Var2.a;
                        int i13 = s - i12;
                        long j2 = ((g63) obj2).a;
                        int iH = g63.h(j2) - 144;
                        m1d m1dVar2 = new m1d();
                        o1d o1dVar = new o1d();
                        cz2 cz2Var2 = cz2Var;
                        o1dVar.q = tz1.c(iH, xdgVar2, cz2Var2, 0, 0, 112);
                        while (true) {
                            int i14 = m1dVar2.q;
                            int i15 = i;
                            i5 = i2;
                            if (i14 >= i15 || (i11 = ((lib) o1dVar.q).t) <= i13 || (i14 >= i5 && i13 / i11 >= 0.88f)) {
                                break;
                            }
                            int i16 = i14 + 1;
                            m1dVar2.q = i16;
                            o1dVar.q = tz1.c(iH, xdgVar2, cz2Var2, i16, 0, 112);
                        }
                        c4b c4bVar2 = c4bVar;
                        int iH2 = c4bVar2.h();
                        int i17 = m1dVar2.q;
                        if (iH2 != i17) {
                            c4bVar2.i(i17);
                        }
                        l1d l1dVar = new l1d();
                        l1dVar.q = 1.0f;
                        m1d m1dVar3 = new m1d();
                        m1dVar3.q = 72;
                        if (m1dVar2.q < i5 || (i10 = ((lib) o1dVar.q).t) <= i13) {
                            m1dVar = m1dVar3;
                            i6 = 2;
                        } else {
                            if (i10 <= 0) {
                                f2 = 1.0f;
                                fMin = 1.0f;
                            } else {
                                float f3 = i13 / i10;
                                f2 = 1.0f;
                                fMin = Math.min(1.0f, f3);
                            }
                            l1dVar.q = fMin;
                            int iCeil = fMin >= f2 ? iH : (int) Math.ceil(iH / fMin);
                            m1dVar = m1dVar3;
                            i6 = 2;
                            o1dVar.q = tz1.c(iH, xdgVar2, cz2Var2, m1dVar2.q, iCeil, 64);
                            m1dVar.q = ((iH - iCeil) / 2) + 72;
                        }
                        int i18 = ((lib) o1dVar.q).t;
                        float f4 = i13;
                        boolean z3 = ((float) i18) < 0.6f * f4;
                        if (z && l1dVar.q == 1.0f && !z3) {
                            f = f4;
                            i7 = i12;
                            j = j2;
                            int i19 = i6;
                            lib libVarB = tz1.b(xdgVar2, cz2Var2, m1dVar2.q, iH, "roomy", new v3g(24, i19, 0));
                            xdg xdgVar3 = xdgVar2;
                            int i20 = iH;
                            cz2 cz2Var3 = cz2Var2;
                            v3g v3gVar = new v3g(0, 3, 0);
                            int i21 = libVarB.t;
                            if (i21 <= i13) {
                                o1dVar.q = libVarB;
                                v3gVar = new v3g(24, i19, 0);
                            } else {
                                float f5 = (i21 - i18) / 24.0f;
                                if (f5 > 0.5f) {
                                    i9 = 0;
                                    iU = zsk.u((int) ((i13 - i18) / f5), 0, 24);
                                } else {
                                    i9 = 0;
                                    iU = 0;
                                }
                                if (iU > 0) {
                                    i19 = 2;
                                    v3g v3gVar2 = new v3g(iU, 2, i9);
                                    lib libVarB2 = tz1.b(xdgVar3, cz2Var3, m1dVar2.q, i20, "extra", v3gVar2);
                                    xdgVar3 = xdgVar3;
                                    i20 = i20;
                                    cz2Var3 = cz2Var3;
                                    o1dVar.q = libVarB2;
                                    v3gVar = v3gVar2;
                                } else {
                                    i19 = 2;
                                }
                            }
                            int iMin = Math.min((i13 - ((lib) o1dVar.q).t) / i19, 120);
                            if (iMin > 0) {
                                int i22 = m1dVar2.q;
                                v3g v3gVar3 = new v3g(v3gVar.a, iMin);
                                cz2 cz2Var4 = cz2Var3;
                                int i23 = i20;
                                xdgVar = xdgVar3;
                                o1dVar.q = tz1.b(xdgVar, cz2Var4, i22, i23, "shifted", v3gVar3);
                            } else {
                                xdgVar = xdgVar3;
                            }
                        } else {
                            xdgVar = xdgVar2;
                            f = f4;
                            i7 = i12;
                            j = j2;
                        }
                        float f6 = ((lib) o1dVar.q).t * l1dVar.q;
                        int iOrdinal = jqVar.ordinal();
                        ArrayList arrayList = null;
                        if (iOrdinal == 0) {
                            i8 = i7;
                        } else {
                            if (iOrdinal == 1) {
                                iMax = Math.max(0, ul8.R((f - f6) / 2.0f));
                            } else if (iOrdinal == 2) {
                                i8 = s - ((lib) o1dVar.q).t;
                            } else {
                                if (iOrdinal != 3) {
                                    qp3.c();
                                    return null;
                                }
                                if (z3) {
                                    iMax = ul8.R((f - f6) / 2.0f);
                                } else {
                                    i8 = i7;
                                }
                            }
                            i8 = iMax + i7;
                        }
                        wt5 wt5Var4 = wt5Var3;
                        if (wt5Var4 != null) {
                            List listJ = xdgVar.J(new cz2(-1345931142, true, new d40((Object) wt5Var4, i8, (Object) m1dVar2, (byte) 2)), "behind");
                            arrayList = new ArrayList(rl2.t0(listJ, 10));
                            Iterator it = listJ.iterator();
                            while (it.hasNext()) {
                                arrayList.add(((sa9) it.next()).I(h63.b(0, g63.h(j), 0, g63.g(j), 5)));
                            }
                        }
                        return xdgVar.a0(g63.h(j), g63.g(j), np4.q, new rz1((List) arrayList, (Object) l1dVar, (Object) o1dVar, (Serializable) m1dVar, i8, (byte) 0));
                    }
                };
                uu5Var.t0(ut5Var);
                objT3 = ut5Var;
            }
            v7h.G(sr9VarD, (ut5) objT3, uu5Var, 6, 0);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new qz1(ir5Var, i, jqVar, i2, z, gt5Var, wt5Var, cz2Var, i3);
        }
    }

    public static final lib b(xdg xdgVar, cz2 cz2Var, int i, int i2, Object obj, v3g v3gVar) {
        return ((sa9) ql2.k1(xdgVar.J(new cz2(-26154952, true, new d40((Object) cz2Var, i, (Object) v3gVar, (byte) 3)), obj))).I(h63.a(i2, i2, 0, Integer.MAX_VALUE));
    }

    public static /* synthetic */ lib c(int i, xdg xdgVar, cz2 cz2Var, int i2, int i3, int i4) {
        if ((i4 & 16) == 0) {
            i = i3;
        }
        return b(xdgVar, cz2Var, i2, i, (i4 & 32) != 0 ? Integer.valueOf(i2) : "scaled", new v3g(0, 3, 0));
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0070  */
    /* JADX WARN: Code duplicated, block: B:41:0x0072  */
    /* JADX WARN: Code duplicated, block: B:44:0x007b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x007d  */
    /* JADX WARN: Code duplicated, block: B:48:0x0082  */
    /* JADX WARN: Code duplicated, block: B:49:0x0085  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:54:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:56:? A[RETURN, SYNTHETIC] */
    public static final void d(final ir5 ir5Var, final int i, jq jqVar, final gt5 gt5Var, cz2 cz2Var, cz2 cz2Var2, uu5 uu5Var, final int i2, final int i3) {
        cz2 cz2Var3;
        boolean z;
        cz2 cz2Var4;
        final jq jqVar2;
        final cz2 cz2Var5;
        f0d f0dVarW;
        cz2 cz2Var6;
        uu5Var.k0(-1887406050);
        byte b2 = 2;
        int i4 = (uu5Var.g(ir5Var) ? 4 : 2) | i2 | (uu5Var.e(i) ? 32 : 16);
        int i5 = i3 & 4;
        if (i5 != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            i4 |= uu5Var.e(jqVar == null ? -1 : jqVar.ordinal()) ? 256 : 128;
        }
        int i6 = i4 | (uu5Var.i(gt5Var) ? 2048 : 1024);
        int i7 = i3 & 16;
        if (i7 == 0) {
            if ((i2 & 24576) == 0) {
                cz2Var3 = cz2Var;
                i6 |= uu5Var.i(cz2Var3) ? 16384 : 8192;
            }
            if ((74899 & i6) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (uu5Var.Y(i6 & 1, z)) {
                if (i5 != 0) {
                    jqVar = jq.t;
                }
                jq jqVar3 = jqVar;
                if (i7 != 0) {
                    cz2Var6 = null;
                } else {
                    cz2Var6 = cz2Var3;
                }
                cz2Var4 = cz2Var2;
                int i8 = (i6 & 14) | 12610560 | (i6 & 112) | (i6 & 896);
                int i9 = i6 << 6;
                a(ir5Var, i, jqVar3, Integer.MAX_VALUE, false, gt5Var, cz2Var6, ul8.N(960765584, new me1(cz2Var4, b2), uu5Var), uu5Var, i8 | (458752 & i9) | (i9 & 3670016));
                jqVar2 = jqVar3;
                cz2Var5 = cz2Var6;
            } else {
                cz2Var4 = cz2Var2;
                uu5Var.b0();
                jqVar2 = jqVar;
                cz2Var5 = cz2Var3;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                final cz2 cz2Var7 = cz2Var4;
                f0dVarW.d = new ut5() { // from class: oz1
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        tz1.d(ir5Var, i, jqVar2, gt5Var, cz2Var5, cz2Var7, (uu5) obj, nal.K(i2 | 1), i3);
                        return woi.a;
                    }
                };
            }
        }
        i6 |= 24576;
        cz2Var3 = cz2Var;
        if ((74899 & i6) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if (uu5Var.Y(i6 & 1, z)) {
            if (i5 != 0) {
                jqVar = jq.t;
            }
            jq jqVar4 = jqVar;
            if (i7 != 0) {
                cz2Var6 = null;
            } else {
                cz2Var6 = cz2Var3;
            }
            cz2Var4 = cz2Var2;
            int i10 = (i6 & 14) | 12610560 | (i6 & 112) | (i6 & 896);
            int i11 = i6 << 6;
            a(ir5Var, i, jqVar4, Integer.MAX_VALUE, false, gt5Var, cz2Var6, ul8.N(960765584, new me1(cz2Var4, b2), uu5Var), uu5Var, i10 | (458752 & i11) | (i11 & 3670016));
            jqVar2 = jqVar4;
            cz2Var5 = cz2Var6;
        } else {
            cz2Var4 = cz2Var2;
            uu5Var.b0();
            jqVar2 = jqVar;
            cz2Var5 = cz2Var3;
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            final cz2 cz2Var8 = cz2Var4;
            f0dVarW.d = new ut5() { // from class: oz1
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    tz1.d(ir5Var, i, jqVar2, gt5Var, cz2Var5, cz2Var8, (uu5) obj, nal.K(i2 | 1), i3);
                    return woi.a;
                }
            };
        }
    }

    public static final ir5 e(bz1 bz1Var) {
        int iOrdinal = bz1Var.ordinal();
        if (iOrdinal == 0) {
            return new ir5(288, 1392, 1464);
        }
        if (iOrdinal == 1) {
            return new ir5(72, 1122, 1194);
        }
        if (iOrdinal == 2) {
            return new ir5(72, 852, 924);
        }
        qp3.c();
        return null;
    }
}
