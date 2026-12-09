package defpackage;

import android.content.res.Configuration;
import android.content.res.Resources;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.cinopsys.movieshows.R;
import java.text.Collator;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ok0 {
    public static final Map a = jk8.S(new k3b("SU", Integer.valueOf(R.string.atlas_former_su)), new k3b("YU", Integer.valueOf(R.string.atlas_former_yu)), new k3b("XC", Integer.valueOf(R.string.atlas_former_xc)), new k3b("XG", Integer.valueOf(R.string.atlas_former_xg)), new k3b("CS", Integer.valueOf(R.string.atlas_former_cs)));
    public static final float[] b = xj0.a;
    public static final cvg c = new cvg(new q10((byte) 11));
    public static final float d = 2.0f;
    public static final float e = 18.0f;
    public static final jhd f = khd.b(9.0f);
    public static final jhd g = khd.b(8.0f);
    public static final z3g h = new z3g(16.0f, 16.0f, 16.0f, 16.0f);

    public static final void a(final List list, final uj0 uj0Var, final Map map, w81 w81Var, final sbk sbkVar, final s1b s1bVar, et5 et5Var, uu5 uu5Var, int i) {
        int i2;
        uu5Var.k0(629759719);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? uu5Var.g(list) : uu5Var.i(list) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.g(uj0Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? uu5Var.g(map) : uu5Var.i(map) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var.e(w81Var.ordinal()) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= (32768 & i) == 0 ? uu5Var.g(sbkVar) : uu5Var.i(sbkVar) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= uu5Var.g(s1bVar) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= uu5Var.i(et5Var) ? 1048576 : 524288;
        }
        if (uu5Var.Y(i2 & 1, (599187 & i2) != 599186)) {
            Object objT = uu5Var.T();
            Object obj = a13.a;
            Object obj2 = objT;
            if (objT == obj) {
                f4a f4aVar = new f4a(Boolean.FALSE);
                f4aVar.b0(Boolean.TRUE);
                uu5Var.t0(f4aVar);
                obj2 = f4aVar;
            }
            final f4a f4aVar2 = (f4a) obj2;
            boolean z = (((Boolean) f4aVar2.u.getValue()).booleanValue() || ((Boolean) f4aVar2.t.getValue()).booleanValue() || !f4aVar2.a0()) ? false : true;
            Boolean boolValueOf = Boolean.valueOf(z);
            boolean zH = uu5Var.h(z) | ((i2 & 3670016) == 1048576);
            Object objT2 = uu5Var.T();
            if (zH || objT2 == obj) {
                objT2 = new k6(z, et5Var, (ja3) null);
                uu5Var.t0(objT2);
            }
            jn4.h((ut5) objT2, uu5Var, boolValueOf);
            boolean zI = uu5Var.i(f4aVar2);
            Object objT3 = uu5Var.T();
            if (zI || objT3 == obj) {
                objT3 = new bk0(f4aVar2, (byte) 0);
                uu5Var.t0(objT3);
            }
            final et5 et5Var2 = (et5) objT3;
            final Locale locale = ((Configuration) uu5Var.k(st.a)).getLocales().get(0);
            Object objT4 = uu5Var.T();
            if (objT4 == obj) {
                objT4 = tl8.B(null);
                uu5Var.t0(objT4);
            }
            final e4a e4aVar = (e4a) objT4;
            Object objT5 = uu5Var.T();
            if (objT5 == obj) {
                objT5 = tl8.B(tk0.e);
                uu5Var.t0(objT5);
            }
            final e4a e4aVar2 = (e4a) objT5;
            Object objT6 = uu5Var.T();
            if (objT6 == obj) {
                objT6 = tl8.B(new ysf(4575657222473777152L));
                uu5Var.t0(objT6);
            }
            final e4a e4aVar3 = (e4a) objT6;
            egc egcVar = p6h.g;
            final long j = (((hc2) uu5Var.k(egcVar)).l ? 4279242769L : 4294440691L) << 32;
            final vj0 vj0VarI = i(w81Var, j, uu5Var, (i2 >> 9) & 14);
            final long j2 = ((hc2) uu5Var.k(egcVar)).f;
            ww.a(pyk.n0, et5Var2, new rnb(22, true), ul8.N(-2033799803, new ut5() { // from class: ck0
                @Override // defpackage.ut5
                public final Object p(Object obj3, Object obj4) {
                    uu5 uu5Var2 = (uu5) obj3;
                    int iIntValue = ((Integer) obj4).intValue();
                    if (uu5Var2.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                        sh3 sh3Var = nl4.a;
                        wr4 wr4VarA = qr4.f(ayc.o0(220, 0, sh3Var, 2), 0.0f, 2).a(qr4.h(ayc.o0(220, 0, sh3Var, 2), 0.97f, 4));
                        sh3 sh3Var2 = nl4.b;
                        h15 h15VarA = qr4.g(ayc.o0(180, 0, sh3Var2, 2), 0.0f, 2).a(qr4.i(ayc.o0(180, 0, sh3Var2, 2), 0.97f, 4));
                        final long j3 = j;
                        final s1b s1bVar2 = s1bVar;
                        final sbk sbkVar2 = sbkVar;
                        final long j4 = j2;
                        final et5 et5Var3 = et5Var2;
                        final uj0 uj0Var2 = uj0Var;
                        final List list2 = list;
                        final vj0 vj0Var = vj0VarI;
                        final e4a e4aVar4 = e4aVar3;
                        final e4a e4aVar5 = e4aVar;
                        final e4a e4aVar6 = e4aVar2;
                        final Map map2 = map;
                        final Locale locale2 = locale;
                        ul8.c(f4aVar2, null, wr4VarA, h15VarA, null, ul8.N(-212758611, new vt5() { // from class: fk0
                            @Override // defpackage.vt5
                            public final Object g(Object obj5, Object obj6, Object obj7) {
                                za7 za7Var;
                                uj0 uj0Var3;
                                final e4a e4aVar7;
                                Object obj8;
                                boolean z2;
                                Object obj9;
                                uu5 uu5Var3 = (uu5) obj6;
                                int iIntValue2 = ((Integer) obj7).intValue();
                                ((u20) obj5).getClass();
                                boolean zY = uu5Var3.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16);
                                woi woiVar = woi.a;
                                if (!zY) {
                                    uu5Var3.b0();
                                    return woiVar;
                                }
                                pr9 pr9Var = pr9.q;
                                sr9 sr9VarE0 = leg.E0(v76.w(ttf.d(pr9Var, 1.0f), j3, qt.e), s1bVar2);
                                be0 be0Var = jn4.c;
                                pg1 pg1Var = xe8.G;
                                bo2 bo2VarA = zn2.a(be0Var, pg1Var, uu5Var3, 0);
                                int iHashCode = Long.hashCode(uu5Var3.U);
                                scb scbVarM = uu5Var3.m();
                                sr9 sr9VarF0 = v7h.f0(uu5Var3, sr9VarE0);
                                u03.d.getClass();
                                uu5Var3.m0();
                                boolean z3 = uu5Var3.T;
                                za7 za7Var2 = ci7.l0;
                                if (z3) {
                                    uu5Var3.l(za7Var2);
                                } else {
                                    uu5Var3.w0();
                                }
                                e00 e00Var = akd.y;
                                tl8.P(e00Var, uu5Var3, bo2VarA);
                                e00 e00Var2 = akd.x;
                                tl8.P(e00Var2, uu5Var3, scbVarM);
                                Integer numValueOf = Integer.valueOf(iHashCode);
                                e00 e00Var3 = akd.z;
                                tl8.P(e00Var3, uu5Var3, numValueOf);
                                tl8.K(uu5Var3);
                                e00 e00Var4 = akd.w;
                                tl8.P(e00Var4, uu5Var3, sr9VarF0);
                                sr9 sr9VarJ0 = leg.J0(ttf.f(pr9Var, 1.0f), 18.0f, 4.0f, 4.0f, 0.0f, 8);
                                xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var3, 48);
                                int iHashCode2 = Long.hashCode(uu5Var3.U);
                                scb scbVarM2 = uu5Var3.m();
                                sr9 sr9VarF1 = v7h.f0(uu5Var3, sr9VarJ0);
                                uu5Var3.m0();
                                if (uu5Var3.T) {
                                    uu5Var3.l(za7Var2);
                                } else {
                                    uu5Var3.w0();
                                }
                                tl8.P(e00Var, uu5Var3, xhdVarA);
                                tl8.P(e00Var2, uu5Var3, scbVarM2);
                                tb2.x(iHashCode2, uu5Var3, e00Var3, uu5Var3);
                                tl8.P(e00Var4, uu5Var3, sr9VarF1);
                                sbk sbkVar3 = sbkVar2;
                                f6 f6Var = sbkVar3.a;
                                String str = (String) f6Var.p(Integer.valueOf(R.string.achievement_map_title), new Object[0]);
                                t5h t5hVar = ((pl8) uu5Var3.k(sl8.a)).b.g;
                                po5 po5Var = po5.A;
                                xj7 xj7Var = new xj7(1.0f, true);
                                Object objT7 = uu5Var3.T();
                                jy1 jy1Var = a13.a;
                                Object obj10 = objT7;
                                if (objT7 == jy1Var) {
                                    p60 p60Var = new p60((byte) 6);
                                    uu5Var3.t0(p60Var);
                                    obj10 = p60Var;
                                }
                                sr9 sr9VarB = a8e.b(xj7Var, false, (gt5) obj10);
                                long j5 = j4;
                                r4h.b(str, sr9VarB, j5, null, 0L, null, po5Var, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var3, 1572864, 0, 131000);
                                ick.g(et5Var3, null, false, null, null, null, ul8.N(-1673542091, new eu(sbkVar3, j5), uu5Var3), uu5Var3, 1572864, 62);
                                uu5Var3.r(true);
                                sr9 sr9VarH = dtk.h(ttf.f(new xj7(1.0f, true), 1.0f));
                                wa9 wa9VarC = tn1.c(xe8.u, false);
                                int iHashCode3 = Long.hashCode(uu5Var3.U);
                                scb scbVarM3 = uu5Var3.m();
                                sr9 sr9VarF2 = v7h.f0(uu5Var3, sr9VarH);
                                uu5Var3.m0();
                                if (uu5Var3.T) {
                                    za7Var = za7Var2;
                                    uu5Var3.l(za7Var);
                                } else {
                                    za7Var = za7Var2;
                                    uu5Var3.w0();
                                }
                                tl8.P(e00Var, uu5Var3, wa9VarC);
                                tl8.P(e00Var2, uu5Var3, scbVarM3);
                                tb2.x(iHashCode3, uu5Var3, e00Var3, uu5Var3);
                                tl8.P(e00Var4, uu5Var3, sr9VarF2);
                                sr9 sr9VarD = ttf.d(pr9Var, 1.0f);
                                Object objT8 = uu5Var3.T();
                                Object obj11 = objT8;
                                if (objT8 == jy1Var) {
                                    p60 p60Var2 = new p60((byte) 7);
                                    uu5Var3.t0(p60Var2);
                                    obj11 = p60Var2;
                                }
                                sr9 sr9VarA = a8e.a(sr9VarD, (gt5) obj11);
                                Object objT9 = uu5Var3.T();
                                final e4a e4aVar8 = e4aVar4;
                                Object obj12 = objT9;
                                if (objT9 == jy1Var) {
                                    d6 d6Var = new d6(e4aVar8, (byte) 6);
                                    uu5Var3.t0(d6Var);
                                    obj12 = d6Var;
                                }
                                sr9 sr9VarK = d77.k(sr9VarA, (gt5) obj12);
                                Object objT10 = uu5Var3.T();
                                final e4a e4aVar9 = e4aVar5;
                                e4a e4aVar10 = e4aVar6;
                                Object obj13 = objT10;
                                if (objT10 == jy1Var) {
                                    kk0 kk0Var = new kk0(e4aVar8, e4aVar9, e4aVar10);
                                    uu5Var3.t0(kk0Var);
                                    obj13 = kk0Var;
                                }
                                sr9 sr9VarB2 = rjg.b(sr9VarK, woiVar, (PointerInputEventHandler) obj13);
                                uj0 uj0Var4 = uj0Var2;
                                boolean zG = uu5Var3.g(uj0Var4);
                                Object objT11 = uu5Var3.T();
                                Object obj14 = objT11;
                                if (zG || objT11 == jy1Var) {
                                    mk0 mk0Var = new mk0(e4aVar8, e4aVar9, e4aVar10, uj0Var4);
                                    uu5Var3.t0(mk0Var);
                                    obj14 = mk0Var;
                                }
                                sr9 sr9VarB3 = rjg.b(sr9VarB2, uj0Var4, (PointerInputEventHandler) obj14);
                                List list3 = list2;
                                boolean zI2 = uu5Var3.i(list3) | uu5Var3.g(uj0Var4);
                                vj0 vj0Var2 = vj0Var;
                                boolean zG2 = zI2 | uu5Var3.g(vj0Var2);
                                Object objT12 = uu5Var3.T();
                                if (zG2 || objT12 == jy1Var) {
                                    objT12 = new mf((Object) list3, (Object) uj0Var4, (Object) vj0Var2, (Object) e4aVar10, (byte) 2);
                                    uj0Var3 = uj0Var4;
                                    uu5Var3.t0(objT12);
                                } else {
                                    uj0Var3 = uj0Var4;
                                }
                                bn1.a(sr9VarB3, (gt5) objT12, uu5Var3, 0);
                                vhb vhbVar = (vhb) e4aVar9.getValue();
                                if (vhbVar == null) {
                                    uu5Var3.i0(1487449034);
                                    uu5Var3.r(false);
                                } else {
                                    String str2 = vhbVar.a;
                                    uu5Var3.i0(1487449035);
                                    String strG = (String) map2.get(str2);
                                    if (strG == null) {
                                        Locale locale3 = locale2;
                                        locale3.getClass();
                                        strG = ok0.g(str2, sbkVar3, locale3);
                                    }
                                    Integer num = (Integer) uj0Var3.c.get(str2);
                                    if (num != null) {
                                        strG = (String) sbkVar3.a.p(Integer.valueOf(R.string.achievement_map_country), new String[]{strG, ok0.j(num.intValue(), sbkVar3)});
                                    }
                                    ok0.d(strG, vhbVar.b, uu5Var3, 0);
                                    uu5Var3.r(false);
                                }
                                sr9 sr9VarF3 = leg.F0(yn1.a.a(pr9Var, xe8.C), 10.0f);
                                bo2 bo2VarA2 = zn2.a(new ee0(8.0f, true, new ds()), pg1Var, uu5Var3, 6);
                                int iHashCode4 = Long.hashCode(uu5Var3.U);
                                scb scbVarM4 = uu5Var3.m();
                                sr9 sr9VarF4 = v7h.f0(uu5Var3, sr9VarF3);
                                uu5Var3.m0();
                                if (uu5Var3.T) {
                                    uu5Var3.l(za7Var);
                                } else {
                                    uu5Var3.w0();
                                }
                                tl8.P(e00Var, uu5Var3, bo2VarA2);
                                tl8.P(e00Var2, uu5Var3, scbVarM4);
                                tb2.x(iHashCode4, uu5Var3, e00Var3, uu5Var3);
                                tl8.P(e00Var4, uu5Var3, sr9VarF4);
                                jw6 jw6VarC = h8e.C();
                                final byte b2 = 0;
                                String str3 = (String) f6Var.p(Integer.valueOf(R.string.achievement_map_zoom_in), new Object[0]);
                                Object objT13 = uu5Var3.T();
                                if (objT13 == jy1Var) {
                                    e4aVar7 = e4aVar10;
                                    et5 et5Var4 = new et5() { // from class: gk0
                                        @Override // defpackage.et5
                                        public final Object b() {
                                            byte b3 = b2;
                                            woi woiVar2 = woi.a;
                                            switch (b3) {
                                                case 0:
                                                    e4a e4aVar11 = e4aVar8;
                                                    ok0.b(e4aVar11, e4aVar9, e4aVar7, 1.6f, qt.w(((ysf) e4aVar11.getValue()).a));
                                                    break;
                                                default:
                                                    e4a e4aVar12 = e4aVar8;
                                                    ok0.b(e4aVar12, e4aVar9, e4aVar7, 0.625f, qt.w(((ysf) e4aVar12.getValue()).a));
                                                    break;
                                            }
                                            return woiVar2;
                                        }
                                    };
                                    uu5Var3.t0(et5Var4);
                                    obj8 = et5Var4;
                                } else {
                                    e4aVar7 = e4aVar10;
                                    obj8 = objT13;
                                }
                                ok0.f(384, (et5) obj8, uu5Var3, jw6VarC, str3);
                                jw6 jw6VarG = fcb.G();
                                String str4 = (String) f6Var.p(Integer.valueOf(R.string.achievement_map_zoom_out), new Object[0]);
                                Object objT14 = uu5Var3.T();
                                if (objT14 == jy1Var) {
                                    z2 = true;
                                    final boolean z4 = true ? 1 : 0;
                                    et5 et5Var5 = new et5() { // from class: gk0
                                        @Override // defpackage.et5
                                        public final Object b() {
                                            byte b3 = z4;
                                            woi woiVar2 = woi.a;
                                            switch (b3) {
                                                case 0:
                                                    e4a e4aVar11 = e4aVar8;
                                                    ok0.b(e4aVar11, e4aVar9, e4aVar7, 1.6f, qt.w(((ysf) e4aVar11.getValue()).a));
                                                    break;
                                                default:
                                                    e4a e4aVar12 = e4aVar8;
                                                    ok0.b(e4aVar12, e4aVar9, e4aVar7, 0.625f, qt.w(((ysf) e4aVar12.getValue()).a));
                                                    break;
                                            }
                                            return woiVar2;
                                        }
                                    };
                                    uu5Var3.t0(et5Var5);
                                    obj9 = et5Var5;
                                } else {
                                    z2 = true;
                                    obj9 = objT14;
                                }
                                ok0.f(384, (et5) obj9, uu5Var3, jw6VarG, str4);
                                lra.x(uu5Var3, z2, z2, z2);
                                return woiVar;
                            }
                        }, uu5Var2), uu5Var2, 196608, 18);
                    } else {
                        uu5Var2.b0();
                    }
                    return woi.a;
                }
            }, uu5Var), uu5Var, 3456, 0);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new o20((Object) list, (Object) uj0Var, (Object) map, (Object) w81Var, (Object) sbkVar, (Object) s1bVar, (qt5) et5Var, i, (byte) 1);
        }
    }

    public static final void b(e4a e4aVar, e4a e4aVar2, e4a e4aVar3, float f2, long j) {
        tk0 tk0Var;
        e4aVar2.setValue(null);
        tk0 tk0Var2 = (tk0) e4aVar3.getValue();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (((ysf) e4aVar.getValue()).a >> 32));
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (((ysf) e4aVar.getValue()).a & 4294967295L));
        float f3 = tk0Var2.a;
        float f4 = tk0Var2.c;
        float f5 = tk0Var2.b;
        float fT = zsk.t(f3 * f2, 1.0f, 16.0f);
        if (f2 < 1.0f && fT < 1.001f) {
            fT = 1.0f;
        }
        if (fT == 1.0f) {
            tk0Var = tk0.e;
        } else {
            float fA = ((fIntBitsToFloat - (fIntBitsToFloat3 / 2.0f)) / tk0Var2.a(fIntBitsToFloat3, fIntBitsToFloat4)) + f5;
            float fA2 = ((fIntBitsToFloat2 - (fIntBitsToFloat4 / 2.0f)) / tk0Var2.a(fIntBitsToFloat3, fIntBitsToFloat4)) + f4;
            float f6 = f3 / fT;
            tk0Var = new tk0(fT, zsk.t(((f5 - fA) * f6) + fA, 0.0f, 1000.0f), zsk.t(lra.c(f4, fA2, f6, fA2), 0.0f, 438.8f));
        }
        e4aVar3.setValue(tk0Var);
    }

    /* JADX WARN: Code duplicated, block: B:106:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:183:0x0776  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void c(z71 z71Var, uj0 uj0Var, sbk sbkVar, long j, s1b s1bVar, uu5 uu5Var, int i) {
        uu5 uu5Var2;
        int i2;
        Object obj;
        ja3 ja3Var;
        Object obj2;
        Object nk0Var;
        Map map;
        int i3;
        int i4;
        uj0 uj0Var2;
        e4a e4aVar;
        e4a e4aVar2;
        f6 f6Var;
        boolean z;
        boolean z2;
        uu5 uu5Var3;
        boolean z3;
        uu5 uu5Var4;
        uu5 uu5Var5 = uu5Var;
        dl6 dl6Var = qt.e;
        z71Var.getClass();
        tdb tdbVar = uj0Var.c;
        v2 v2Var = uj0Var.b;
        sbkVar.getClass();
        f6 f6Var2 = sbkVar.a;
        uu5Var5.k0(68632965);
        int i5 = (i & 6) == 0 ? (uu5Var5.g(z71Var) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i5 |= uu5Var5.g(uj0Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i5 |= (i & 512) == 0 ? uu5Var5.g(sbkVar) : uu5Var5.i(sbkVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i5 |= uu5Var5.f(j) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i5 |= uu5Var5.g(s1bVar) ? 16384 : 8192;
        }
        if (uu5Var5.Y(i5 & 1, (i5 & 9363) != 9362)) {
            Locale locale = ((Configuration) uu5Var5.k(st.a)).getLocales().get(0);
            int i6 = i5 & 112;
            boolean zG = (i6 == 32) | ((i5 & 896) == 256 || ((i5 & 512) != 0 && uu5Var5.g(sbkVar))) | uu5Var5.g(locale);
            Object objT = uu5Var5.T();
            jy1 jy1Var = a13.a;
            if (zG || objT == jy1Var) {
                int iQ = kk8.Q(rl2.t0(v2Var, 10));
                LinkedHashMap linkedHashMap = new LinkedHashMap(iQ >= 16 ? iQ : 16);
                Iterator<E> it = v2Var.iterator();
                while (it.hasNext()) {
                    int i7 = i5;
                    String str = ((pk0) it.next()).a;
                    locale.getClass();
                    linkedHashMap.put(str, g(str, sbkVar, locale));
                    i5 = i7;
                }
                i2 = i5;
                uu5Var5.t0(linkedHashMap);
                obj = linkedHashMap;
            } else {
                i2 = i5;
                obj = objT;
            }
            Map map2 = (Map) obj;
            boolean zG2 = uu5Var5.g(locale);
            Object objT2 = uu5Var5.T();
            if (zG2 || objT2 == jy1Var) {
                objT2 = Collator.getInstance(locale);
                uu5Var5.t0(objT2);
            }
            Collator collator = (Collator) objT2;
            boolean zG3 = (i6 == 32) | uu5Var5.g(map2) | uu5Var5.g(collator);
            Object objT3 = uu5Var5.T();
            if (zG3 || objT3 == jy1Var) {
                collator.getClass();
                yj0 yj0Var = new yj0(map2, (byte) 0);
                Set set = sk0.a;
                objT3 = ayc.k0(ql2.n1(v2Var, new rk0(new pk5((byte) 10), collator, yj0Var)));
                uu5Var5.t0(objT3);
            }
            v2 v2Var2 = (v2) objT3;
            Object objT4 = uu5Var5.T();
            if (objT4 == jy1Var) {
                objT4 = tl8.B(null);
                uu5Var5.t0(objT4);
            }
            e4a e4aVar3 = (e4a) objT4;
            Object[] objArr = new Object[0];
            Object objT5 = uu5Var5.T();
            if (objT5 == jy1Var) {
                objT5 = new q10((byte) 10);
                uu5Var5.t0(objT5);
            }
            e4a e4aVar4 = (e4a) bf3.W(objArr, (et5) objT5, uu5Var5, 48);
            Object objT6 = uu5Var5.T();
            if (objT6 == jy1Var) {
                objT6 = tl8.B(Boolean.FALSE);
                uu5Var5.t0(objT6);
            }
            e4a e4aVar5 = (e4a) objT6;
            w81 w81VarB = sk0.b(z71Var);
            zk4 zk4Var = sl8.a;
            vj0 vj0VarI = i(w81VarB, rn3.u(j, ((pl8) uu5Var5.k(zk4Var)).a.I), uu5Var5, 0);
            cvg cvgVar = c;
            if (!cvgVar.a()) {
                cvgVar = null;
            }
            List list = cvgVar != null ? (List) cvgVar.getValue() : null;
            Object objT7 = uu5Var5.T();
            if (objT7 == jy1Var) {
                ja3Var = null;
                objT7 = new a0(2, ja3Var);
                uu5Var5.t0(objT7);
            } else {
                ja3Var = null;
            }
            e4a e4aVarR = v76.R(list, (ut5) objT7, uu5Var5, 0);
            vhb vhbVar = (vhb) e4aVar3.getValue();
            if (vhbVar != null) {
                boolean zContainsKey = tdbVar.containsKey(vhbVar.a);
                obj2 = vhbVar;
                if (!zContainsKey) {
                    obj2 = ja3Var;
                }
            } else {
                obj2 = ja3Var;
            }
            long jG = d81.g(uu5Var5);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarH0 = leg.H0(v76.w(dtk.g(ttf.f(leg.J0(pr9Var, 0.0f, 12.0f, 0.0f, 0.0f, 13), 1.0f), h), j, dl6Var), 0.0f, 12.0f, 1);
            be0 be0Var = jn4.c;
            pg1 pg1Var = xe8.G;
            bo2 bo2VarA = zn2.a(be0Var, pg1Var, uu5Var5, 0);
            int iHashCode = Long.hashCode(uu5Var5.U);
            scb scbVarM = uu5Var5.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var5, sr9VarH0);
            u03.d.getClass();
            uu5Var5.m0();
            boolean z4 = uu5Var5.T;
            za7 za7Var = ci7.l0;
            if (z4) {
                uu5Var5.l(za7Var);
            } else {
                uu5Var5.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var5, bo2VarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var5, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var5, numValueOf);
            tl8.K(uu5Var5);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var5, sr9VarF0);
            Object obj3 = obj2;
            String str2 = (String) f6Var2.p(Integer.valueOf(R.string.achievement_map_title), new Object[0]);
            t5h t5hVar = ((pl8) uu5Var5.k(zk4Var)).b.h;
            po5 po5Var = po5.A;
            long j2 = ((hc2) uu5Var5.k(p6h.g)).f;
            sr9 sr9VarH1 = leg.H0(pr9Var, 16.0f, 0.0f, 2);
            Object objT8 = uu5Var5.T();
            if (objT8 == jy1Var) {
                objT8 = new p60((byte) 8);
                uu5Var5.t0(objT8);
            }
            int i8 = i2;
            r4h.b(str2, a8e.b(sr9VarH1, false, (gt5) objT8), j2, null, 0L, null, po5Var, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var, 1572864, 0, 131000);
            int i9 = uj0Var.a;
            String quantityString = ((Resources) sbkVar.b.t).getQuantityString(R.plurals.achievement_map_countries, i9, Arrays.copyOf(new String[]{x7g.d(i9)}, 1));
            quantityString.getClass();
            r4h.b(quantityString, leg.J0(pr9Var, 16.0f, 2.0f, 16.0f, 0.0f, 8), jG, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.k, uu5Var, 0, 0, 131064);
            sr9 sr9VarF = ttf.f(leg.J0(pr9Var, 0.0f, 12.0f, 0.0f, 0.0f, 13), 1.0f);
            float[] fArr = b;
            sr9 sr9VarF2 = d26.f(fArr[2] / fArr[3], sr9VarF, false);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarF2);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, wa9VarC);
            tl8.P(e00Var2, uu5Var, scbVarM2);
            tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF1);
            sr9 sr9VarH = dtk.h(yn1.a.b(pr9Var));
            Object objT9 = uu5Var.T();
            if (objT9 == jy1Var) {
                objT9 = new p60((byte) 9);
                uu5Var.t0(objT9);
            }
            sr9 sr9VarA = a8e.a(sr9VarH, (gt5) objT9);
            boolean zG4 = (i6 == 32) | uu5Var.g(v2Var2) | uu5Var.g(e4aVar4);
            Object objT10 = uu5Var.T();
            if (zG4 || objT10 == jy1Var) {
                map = map2;
                i3 = 32;
                i4 = i6;
                uj0Var2 = uj0Var;
                nk0Var = new nk0(uj0Var2, v2Var2, e4aVar3, e4aVar5, e4aVar4);
                e4aVar = e4aVar5;
                e4aVar2 = e4aVar4;
                uu5Var.t0(nk0Var);
            } else {
                map = map2;
                e4aVar2 = e4aVar4;
                e4aVar = e4aVar5;
                i3 = 32;
                uj0Var2 = uj0Var;
                i4 = i6;
                nk0Var = objT10;
            }
            sr9 sr9VarC = rjg.c(sr9VarA, uj0Var2, v2Var2, (PointerInputEventHandler) nk0Var);
            boolean zG5 = uu5Var.g(r45) | (i4 == i3) | uu5Var.g(vj0VarI);
            Object objT11 = uu5Var.T();
            if (zG5 || objT11 == jy1Var) {
                objT11 = new f5(r45, (Object) uj0Var2, (Object) vj0VarI, (byte) 12);
                uu5Var.t0(objT11);
            }
            bn1.a(sr9VarC, (gt5) objT11, uu5Var, 0);
            vhb vhbVar2 = obj3;
            if (vhbVar2 == 0) {
                uu5Var.i0(-1350201597);
                uu5Var.r(false);
                f6Var = f6Var2;
            } else {
                String str3 = vhbVar2.a;
                uu5Var.i0(-1350201596);
                String str4 = (String) jk8.R(str3, map);
                int iIntValue = ((Number) jk8.R(str3, tdbVar)).intValue();
                str4.getClass();
                Integer numValueOf2 = Integer.valueOf(R.string.achievement_map_country);
                String[] strArr = {str4, j(iIntValue, sbkVar)};
                f6Var = f6Var2;
                d((String) f6Var.p(numValueOf2, strArr), vhbVar2.b, uu5Var, 0);
                uu5Var.r(false);
            }
            uu5Var.r(true);
            String str5 = (String) f6Var.p(Integer.valueOf(R.string.achievement_map_open), new Object[0]);
            t5h t5hVar2 = ((pl8) uu5Var.k(zk4Var)).b.l;
            int i10 = i4;
            sr9 sr9VarJ = ttf.j(ttf.f(pr9Var, 1.0f), 48.0f, 0.0f, 2);
            hgd hgdVar = new hgd(0);
            Object objT12 = uu5Var.T();
            if (objT12 == jy1Var) {
                objT12 = new rd(e4aVar, (byte) 5);
                uu5Var.t0(objT12);
            }
            sr9 sr9VarQ = ayc.q(sr9VarJ, false, null, hgdVar, (et5) objT12, 11);
            char c2 = 3;
            r4h.b(str5, leg.G0(ttf.x(sr9VarQ, 3), 16.0f, 8.0f), jG, null, 0L, null, null, 0L, null, new xyg(3), 0L, 0, false, 0, 0, null, t5hVar2, uu5Var, 0, 0, 130040);
            uu5 uu5Var6 = uu5Var;
            sr9 sr9VarH2 = leg.H0(pr9Var, 10.0f, 0.0f, 2);
            bo2 bo2VarA2 = zn2.a(be0Var, pg1Var, uu5Var6, 0);
            int iHashCode3 = Long.hashCode(uu5Var6.U);
            scb scbVarM3 = uu5Var6.m();
            sr9 sr9VarF3 = v7h.f0(uu5Var6, sr9VarH2);
            uu5Var6.m0();
            if (uu5Var6.T) {
                uu5Var6.l(za7Var);
            } else {
                uu5Var6.w0();
            }
            tl8.P(e00Var, uu5Var6, bo2VarA2);
            tl8.P(e00Var2, uu5Var6, scbVarM3);
            tb2.x(iHashCode3, uu5Var6, e00Var3, uu5Var6);
            tl8.P(e00Var4, uu5Var6, sr9VarF3);
            uu5Var6.i0(1224367346);
            int i11 = 0;
            vhb vhbVar3 = vhbVar2;
            for (Object obj4 : v2Var2) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    bn1.b0();
                    throw null;
                }
                pk0 pk0Var = (pk0) obj4;
                if (i11 < 8 || ((Boolean) e4aVar2.getValue()).booleanValue()) {
                    if (i11 > 0) {
                        uu5Var6.i0(621801872);
                        jz1.l(leg.H0(pr9Var, 6.0f, 0.0f, 2), 0.0f, wl2.c(0.08f, ((pl8) uu5Var6.k(sl8.a)).a.q), uu5Var6, 6, 2);
                        z3 = false;
                    } else {
                        z3 = false;
                        uu5Var6.i0(2096103209);
                    }
                    uu5Var6.r(z3);
                    String str6 = (String) jk8.R(pk0Var.a, map);
                    int i13 = pk0Var.b;
                    String str7 = pk0Var.a;
                    uu5Var4 = uu5Var6;
                    e(str6, i13, e77.i(str7, vhbVar3 != null ? vhbVar3.a : null), sbkVar, uu5Var4, (i8 << 3) & 7168);
                } else {
                    c2 = c2;
                    uu5Var4 = uu5Var6;
                }
                uu5Var6 = uu5Var4;
                f6Var = f6Var;
                v2Var2 = v2Var2;
                e4aVar2 = e4aVar2;
                e4aVar = e4aVar;
                i11 = i12;
                c2 = c2;
                vhbVar3 = vhbVar3;
            }
            v2 v2Var3 = v2Var2;
            e4a e4aVar6 = e4aVar;
            f6 f6Var3 = f6Var;
            uu5 uu5Var7 = uu5Var6;
            e4a e4aVar7 = e4aVar2;
            uu5Var7.r(false);
            uu5Var7.r(true);
            if (((Boolean) e4aVar7.getValue()).booleanValue()) {
                z = true;
                z2 = false;
                uu5 uu5Var8 = uu5Var7;
                uu5Var8.i0(487557223);
                uu5Var8.r(false);
                uu5Var3 = uu5Var8;
            } else {
                v2 v2Var4 = v2Var3;
                if (v2Var4.b() > 8) {
                    uu5Var7.i0(486884213);
                    String str8 = (String) f6Var3.p(Integer.valueOf(R.string.achievement_map_show_all), new String[]{x7g.d(v2Var4.b())});
                    zk4 zk4Var2 = sl8.a;
                    t5h t5hVar3 = ((pl8) uu5Var7.k(zk4Var2)).b.k;
                    po5 po5Var2 = po5.z;
                    long j3 = ((hc2) uu5Var7.k(p6h.g)).f;
                    sr9 sr9VarJ0 = leg.J0(pr9Var, 12.0f, 4.0f, 0.0f, 0.0f, 12);
                    yk6 yk6Var = x57.a;
                    sr9 sr9VarW = v76.w(dtk.g(sr9VarJ0.K(lm9.q), khd.a), wl2.c(0.1f, ((pl8) uu5Var7.k(zk4Var2)).a.q), dl6Var);
                    hgd hgdVar2 = new hgd(0);
                    boolean zG6 = uu5Var7.g(e4aVar7);
                    Object objT13 = uu5Var7.T();
                    if (zG6 || objT13 == jy1Var) {
                        objT13 = new rd(e4aVar7, (byte) 6);
                        uu5Var7.t0(objT13);
                    }
                    sr9 sr9VarG0 = leg.G0(ayc.q(sr9VarW, false, null, hgdVar2, (et5) objT13, 11), 14.0f, 9.0f);
                    z = true;
                    r4h.b(str8, sr9VarG0, j3, null, 0L, null, po5Var2, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar3, uu5Var7, 1572864, 0, 131000);
                    uu5 uu5Var9 = uu5Var7;
                    z2 = false;
                    uu5Var9.r(false);
                    uu5Var3 = uu5Var9;
                } else {
                    z = true;
                    z2 = false;
                    uu5 uu5Var10 = uu5Var7;
                    uu5Var10.i0(487557223);
                    uu5Var10.r(false);
                    uu5Var3 = uu5Var10;
                }
            }
            uu5Var3.r(z);
            if (((Boolean) e4aVar6.getValue()).booleanValue()) {
                uu5Var3.i0(1531925300);
                List list2 = (List) e4aVarR.getValue();
                w81 w81VarB2 = sk0.b(z71Var);
                Object objT14 = uu5Var3.T();
                if (objT14 == jy1Var) {
                    objT14 = new rd(e4aVar6, (byte) 7);
                    uu5Var3.t0(objT14);
                }
                a(list2, uj0Var, map, w81VarB2, sbkVar, s1bVar, (et5) objT14, uu5Var3, i10 | 1572864 | ((i8 << 6) & 57344) | ((i8 << 3) & 458752));
            } else {
                uu5Var3.i0(245119965);
            }
            uu5Var3.r(z2);
            uu5Var2 = uu5Var3;
        } else {
            uu5Var5.b0();
            uu5Var2 = uu5Var5;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new jk0((Object) z71Var, (Object) uj0Var, (Object) sbkVar, j, (Object) s1bVar, i, (byte) 0);
        }
    }

    public static final void d(String str, long j, uu5 uu5Var, int i) {
        uu5Var.k0(-285226188);
        int i2 = i | (uu5Var.g(str) ? 4 : 2) | (uu5Var.f(j) ? 32 : 16);
        byte b2 = 0;
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            zk4 zk4Var = sl8.a;
            t5h t5hVar = ((pl8) uu5Var.k(zk4Var)).b.n;
            po5 po5Var = po5.z;
            long j2 = ((pl8) uu5Var.k(zk4Var)).a.v;
            boolean z = (i2 & 112) == 32;
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (z || objT == jy1Var) {
                objT = new zj0(j, b2);
                uu5Var.t0(objT);
            }
            sr9 sr9VarG0 = leg.G0(v76.w(dtk.g(qt.J(pr9.q, (vt5) objT), f), ((pl8) uu5Var.k(zk4Var)).a.u, qt.e), 9.0f, 6.0f);
            Object objT2 = uu5Var.T();
            if (objT2 == jy1Var) {
                objT2 = new p60((byte) 5);
                uu5Var.t0(objT2);
            }
            r4h.b(str, a8e.a(sr9VarG0, (gt5) objT2), j2, null, 0L, null, po5Var, 0L, null, null, 0L, 0, false, 1, 0, null, t5hVar, uu5Var, (i2 & 14) | 1572864, 24576, 114616);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ak0(str, j, i, (byte) 0);
        }
    }

    public static final void e(String str, int i, boolean z, sbk sbkVar, uu5 uu5Var, int i2) {
        int i3;
        long jC;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-1932964207);
        if ((i2 & 6) == 0) {
            i3 = (uu5Var2.g(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= uu5Var2.e(i) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= uu5Var2.h(z) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= (i2 & 4096) == 0 ? uu5Var2.g(sbkVar) : uu5Var2.i(sbkVar) ? 2048 : 1024;
        }
        if (uu5Var2.Y(i3 & 1, (i3 & 1171) != 1170)) {
            str.getClass();
            sbkVar.getClass();
            String strP = lra.p(str, z6.o(sbkVar), j(i, sbkVar));
            sr9 sr9VarG = dtk.g(ttf.f(pr9.q, 1.0f), g);
            if (z) {
                uu5Var2.i0(2142244867);
                jC = wl2.c(0.1f, ((pl8) uu5Var2.k(sl8.a)).a.q);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(2142245820);
                uu5Var2.r(false);
                jC = 0;
            }
            sr9 sr9VarG0 = leg.G0(v76.w(sr9VarG, jC, qt.e), 6.0f, 8.0f);
            boolean zG = uu5Var2.g(strP);
            Object objT = uu5Var2.T();
            if (zG || objT == a13.a) {
                objT = new u6(strP, (byte) 8);
                uu5Var2.t0(objT);
            }
            sr9 sr9VarA = a8e.a(sr9VarG0, (gt5) objT);
            xhd xhdVarA = uhd.a(new ee0(10.0f, true, new ds()), xe8.E, uu5Var2, 54);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarA);
            u03.d.getClass();
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(ci7.l0);
            } else {
                uu5Var2.w0();
            }
            tl8.P(akd.y, uu5Var2, xhdVarA);
            tl8.P(akd.x, uu5Var2, scbVarM);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF0);
            zk4 zk4Var = sl8.a;
            t5h t5hVar = ((pl8) uu5Var2.k(zk4Var)).b.k;
            r4h.b(str, new xj7(1.0f, true), ((hc2) uu5Var2.k(p6h.g)).f, null, 0L, null, po5.y, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var, (i3 & 14) | 1572864, 0, 131000);
            r4h.b(j(i, sbkVar), null, d81.g(uu5Var), null, 0L, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, t5h.a(((pl8) uu5Var.k(zk4Var)).b.k, 0L, 0L, null, null, 0L, null, 0L, null, null, 0, 16777151), uu5Var, 0, 24576, 114682);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new dk0(str, i, z, sbkVar, i2, (byte) 0);
        }
    }

    public static final void f(int i, et5 et5Var, uu5 uu5Var, jw6 jw6Var, String str) {
        uu5Var.k0(1465885140);
        int i2 = (uu5Var.g(jw6Var) ? 4 : 2) | i | (uu5Var.g(str) ? 32 : 16);
        byte b2 = 0;
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            zk4 zk4Var = sl8.a;
            ick.e(et5Var, null, false, null, bki.y(((pl8) uu5Var.k(zk4Var)).a.u, ((pl8) uu5Var.k(zk4Var)).a.v, uu5Var, 24576), ul8.N(1453092532, new hk0(jw6Var, str, b2), uu5Var), uu5Var, 1572870, 46);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ik0(jw6Var, str, et5Var, i);
        }
    }

    public static final String g(String str, sbk sbkVar, Locale locale) {
        str.getClass();
        sbkVar.getClass();
        locale.getClass();
        Integer num = (Integer) a.get(str);
        if (num != null) {
            return (String) sbkVar.a.p(Integer.valueOf(num.intValue()), new Object[0]);
        }
        String displayCountry = new Locale("", str).getDisplayCountry(locale);
        return displayCountry.length() == 0 ? str : displayCountry;
    }

    public static final void h(ph4 ph4Var, List list, Map map, float f2, float f3, float f4, vj0 vj0Var) {
        gdg gdgVar = new gdg(1.0f / f2, 0.0f, 0, 0, null, 30);
        ai2 ai2VarE0 = ph4Var.E0();
        long jO = ai2VarE0.O();
        ai2VarE0.H().j();
        try {
            p26 p26Var = (p26) ai2VarE0.t;
            p26Var.E(f3, f4);
            p26Var.A(f2, f2, 0L);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                k3b k3bVar = (k3b) it.next();
                String str = (String) k3bVar.q;
                ew ewVar = (ew) k3bVar.t;
                ph4.d1(ph4Var, ewVar, map.containsKey(str) ? vj0Var.a : vj0Var.b, 0.0f, null, 60);
                gdg gdgVar2 = gdgVar;
                ph4.d1(ph4Var, ewVar, vj0Var.c, 0.0f, gdgVar2, 52);
                gdgVar = gdgVar2;
            }
            lra.v(ai2VarE0, jO);
            float fY0 = ph4Var.y0(d);
            boolean[] zArr = {false, true};
            int i = 0;
            for (int i2 = 2; i < i2; i2 = 2) {
                boolean z = zArr[i];
                for (Map.Entry entry : xj0.d.entrySet()) {
                    String str2 = (String) entry.getKey();
                    float[] fArr = (float[]) entry.getValue();
                    if (map.containsKey(str2) == z) {
                        ph4.X0(ph4Var, z ? vj0Var.a : vj0Var.d, fY0, (((long) Float.floatToRawIntBits((fArr[0] * f2) + f3)) << 32) | (((long) Float.floatToRawIntBits((fArr[1] * f2) + f4)) & 4294967295L), 0.0f, null, 0, 120);
                    }
                }
                i++;
            }
        } catch (Throwable th) {
            lra.v(ai2VarE0, jO);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003d A[PHI: r4
      0x003d: PHI (r4v7 long) = (r4v4 long), (r4v8 long) binds: [B:17:0x003b, B:13:0x0034] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:23:0x004e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0075  */
    /* JADX WARN: Code duplicated, block: B:26:0x0077  */
    /* JADX WARN: Code duplicated, block: B:29:0x007c  */
    /* JADX WARN: Code duplicated, block: B:32:0x0087  */
    /* JADX WARN: Code duplicated, block: B:33:0x0089  */
    /* JADX WARN: Instruction removed from duplicated block: B:23:0x004e, please report this as an issue */
    public static final vj0 i(w81 w81Var, long j, uu5 uu5Var, int i) {
        long j2;
        boolean zH;
        Object objT;
        long j3;
        long j4;
        boolean z = ((hc2) uu5Var.k(p6h.g)).l;
        boolean z2 = (((i & 14) ^ 6) > 4 && uu5Var.e(w81Var.ordinal())) || (i & 6) == 4;
        if (((i & 112) ^ 48) > 32) {
            j2 = j;
            if (!uu5Var.f(j2)) {
            }
            zH = z2 | z | uu5Var.h(z);
            objT = uu5Var.T();
            if (zH || objT == a13.a) {
                long jY = ((long) rn3.Y(j2)) & 4294967295L;
                w81Var.getClass();
                long jK = ick.K(f81.i(w81Var), jY, 3.0d, z) << 32;
                if (z) {
                    j3 = 1090519039;
                } else {
                    j3 = 855638016;
                }
                long j5 = j3 << 32;
                long j6 = (z ? 3087007744L : 4294967295L) << 32;
                Set set = sk0.a;
                if (z) {
                    j4 = 1090519039;
                } else {
                    j4 = 855638016;
                }
                float f2 = ((j4 >>> 24) & 255) / 255.0f;
                objT = new vj0(jK, j5, j6, (((sk0.d(f2, 16, j4, jY) | 4278190080L) | sk0.d(f2, 8, j4, jY)) | sk0.d(f2, 0, j4, jY)) << 32);
                uu5Var.t0(objT);
            }
            return (vj0) objT;
        }
        j2 = j;
        boolean z3 = (i & 48) == 32;
        zH = z2 | z3 | uu5Var.h(z);
        objT = uu5Var.T();
        if (zH) {
            long jY2 = ((long) rn3.Y(j2)) & 4294967295L;
            w81Var.getClass();
            long jK2 = ick.K(f81.i(w81Var), jY2, 3.0d, z) << 32;
            if (z) {
                j3 = 1090519039;
            } else {
                j3 = 855638016;
            }
            long j7 = j3 << 32;
            long j8 = (z ? 3087007744L : 4294967295L) << 32;
            Set set2 = sk0.a;
            if (z) {
                j4 = 1090519039;
            } else {
                j4 = 855638016;
            }
            float f3 = ((j4 >>> 24) & 255) / 255.0f;
            objT = new vj0(jK2, j7, j8, (((sk0.d(f3, 16, j4, jY2) | 4278190080L) | sk0.d(f3, 8, j4, jY2)) | sk0.d(f3, 0, j4, jY2)) << 32);
            uu5Var.t0(objT);
        } else {
            long jY3 = ((long) rn3.Y(j2)) & 4294967295L;
            w81Var.getClass();
            long jK3 = ick.K(f81.i(w81Var), jY3, 3.0d, z) << 32;
            if (z) {
                j3 = 1090519039;
            } else {
                j3 = 855638016;
            }
            long j9 = j3 << 32;
            long j10 = (z ? 3087007744L : 4294967295L) << 32;
            Set set3 = sk0.a;
            if (z) {
                j4 = 1090519039;
            } else {
                j4 = 855638016;
            }
            float f4 = ((j4 >>> 24) & 255) / 255.0f;
            objT = new vj0(jK3, j9, j10, (((sk0.d(f4, 16, j4, jY3) | 4278190080L) | sk0.d(f4, 8, j4, jY3)) | sk0.d(f4, 0, j4, jY3)) << 32);
            uu5Var.t0(objT);
        }
        return (vj0) objT;
    }

    public static final String j(int i, sbk sbkVar) {
        sbkVar.getClass();
        String quantityString = ((Resources) sbkVar.b.t).getQuantityString(R.plurals.achievement_map_titles, i, Arrays.copyOf(new String[]{x7g.d(i)}, 1));
        quantityString.getClass();
        return quantityString;
    }
}
