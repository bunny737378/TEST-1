package defpackage;

import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class sj6 {
    public static final float a = (((((((8.0f + 40.0f) + 0.0f) + 12.0f) + 0.0f) + 40.0f) + 0.0f) + 8.0f) + 0.0f;

    public static final void a(int i, int i2, et5 et5Var, uu5 uu5Var, boolean z) {
        long jC;
        boolean z2;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-1250155061);
        int i3 = i2 | (uu5Var2.e(i) ? 4 : 2) | (uu5Var.h(z) ? 32 : 16) | (uu5Var2.i(et5Var) ? 256 : 128);
        if (uu5Var2.Y(i3 & 1, (i3 & 147) != 146)) {
            zk4 zk4Var = sl8.a;
            long j = ((pl8) uu5Var2.k(zk4Var)).a.a;
            long j2 = ((pl8) uu5Var2.k(zk4Var)).a.s;
            boolean z3 = i > 0;
            if (!z) {
                uu5Var2.i0(1191839390);
                uu5Var2.r(false);
                jC = wl2.c(0.38f, j2);
            } else if (z3) {
                uu5Var2.i0(1191841371);
                jC = ((hc2) uu5Var2.k(p6h.g)).k;
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(1191843252);
                jC = ((pl8) uu5Var2.k(zk4Var)).a.q;
                uu5Var2.r(false);
            }
            long j3 = jC;
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            boolean z4 = z3;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF0 = v7h.f0(uu5Var2, pr9Var);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z5 = uu5Var2.T;
            za7 za7Var = ci7.l0;
            if (z5) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var2, wa9VarC);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var2, sr9VarF0);
            sr9 sr9VarG0 = leg.G0(m26.m(pr9Var, et5Var, z4, z, uu5Var2, 0), 12.0f, 8.0f);
            rg1 rg1Var = xe8.y;
            wa9 wa9VarC2 = tn1.c(rg1Var, false);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarG0);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, wa9VarC2);
            tl8.P(e00Var2, uu5Var2, scbVarM2);
            tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF1);
            rs6.a(ual.K(), ual.d0(R.string.advanced_filters, uu5Var2), ttf.p(pr9Var, 20.0f), j3, uu5Var2, 384, 0);
            uu5Var2 = uu5Var2;
            uu5Var2.r(true);
            if (z4) {
                uu5Var2.i0(-224654292);
                sr9 sr9VarH0 = leg.H0(v76.w(ttf.a(tl8.F(yn1.a.a(pr9Var, xe8.w), 4.0f, -4.0f), 18.0f, 18.0f), j, khd.a), 4.0f, 0.0f, 2);
                wa9 wa9VarC3 = tn1.c(rg1Var, false);
                int iHashCode3 = Long.hashCode(uu5Var2.U);
                scb scbVarM3 = uu5Var2.m();
                sr9 sr9VarF2 = v7h.f0(uu5Var2, sr9VarH0);
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(za7Var);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(e00Var, uu5Var2, wa9VarC3);
                tl8.P(e00Var2, uu5Var2, scbVarM3);
                tb2.x(iHashCode3, uu5Var2, e00Var3, uu5Var2);
                tl8.P(e00Var4, uu5Var2, sr9VarF2);
                z2 = true;
                r4h.b(String.valueOf(i), null, ((pl8) uu5Var2.k(zk4Var)).a.b, null, 0L, null, null, 0L, null, new xyg(3), 0L, 0, false, 0, 0, null, t5h.a(((pl8) uu5Var2.k(zk4Var)).b.o, 0L, qt.D(10), null, null, 0L, null, 0L, null, null, 0, 16777213), uu5Var, 0, 0, 130042);
                uu5Var2 = uu5Var;
                uu5Var2.r(true);
                uu5Var2.r(false);
            } else {
                z2 = true;
                uu5Var2.i0(-223942191);
                uu5Var2.r(false);
            }
            uu5Var2.r(z2);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new k86(i, i2, et5Var, z);
        }
    }

    public static final void b(final yj2 yj2Var, final List list, qx3 qx3Var, final ArrayList arrayList, final hc3 hc3Var, final et5 et5Var, final ea6 ea6Var, final zz zzVar, final boolean z, final cz2 cz2Var, final sr9 sr9Var, uu5 uu5Var, final int i) {
        qx3 qx3Var2;
        float f;
        e00 e00Var;
        pr9 pr9Var;
        jy1 jy1Var;
        float f2;
        int i2;
        za7 za7Var;
        jy1 jy1Var2;
        uu5 uu5Var2 = uu5Var;
        b4b b4bVar = yj2Var.b;
        m2b m2bVar = qx3Var.e;
        uu5Var2.k0(1387247081);
        int i3 = i | (uu5Var2.g(yj2Var) ? 4 : 2) | (uu5Var2.g(list) ? 32 : 16) | (uu5Var2.g(qx3Var) ? 256 : 128) | (uu5Var2.g(arrayList) ? 2048 : 1024) | (uu5Var2.g(hc3Var) ? 16384 : 8192) | (uu5Var2.i(et5Var) ? 131072 : 65536) | (uu5Var2.g(zzVar) ? 8388608 : 4194304) | (uu5Var2.h(z) ? 67108864 : 33554432);
        byte b = 1;
        if (uu5Var2.Y(i3 & 1, (i3 & 306783379) != 306783378)) {
            w04 w04Var = (w04) uu5Var2.k(x13.e);
            WeakHashMap weakHashMap = mak.w;
            float fD = nal.c(e9e.j(uu5Var2).f, uu5Var2).d();
            ml7 ml7Var = (ml7) ql2.N0(((c4b) m2bVar.u).h(), arrayList);
            boolean zG = uu5Var2.g(ml7Var);
            Object objT = uu5Var2.T();
            jy1 jy1Var3 = a13.a;
            if (zG || objT == jy1Var3) {
                objT = gzf.a(new wi6(ml7Var, b));
                uu5Var2.t0(objT);
            }
            zz zzVarB = b00.b(((Boolean) ((d5g) objT).getValue()).booleanValue() ? 1.0f : 0.0f, ayc.o0(300, 0, null, 6), "hazeProgress", null, uu5Var2, 3120, 20);
            long j = ((pl8) uu5Var2.k(sl8.a)).a.p;
            wl2 wl2Var = ((Boolean) uu5Var2.k(eze.a)).booleanValue() ? (wl2) zzVar.getValue() : null;
            Object objT2 = uu5Var2.T();
            if (objT2 == jy1Var3) {
                objT2 = tb2.h(uu5Var2);
            }
            c3a c3aVar = (c3a) objT2;
            float f3 = fD + a + 0.0f;
            sr9 sr9VarH = dtk.h(ttf.h(sr9Var, ((cf4) zsk.r(new cf4(w04Var.k0(b4bVar.h()) + f3 + 0.0f), new cf4(0.0f))).q));
            boolean z2 = yj2Var.c() < 1.0f;
            Object objT3 = uu5Var2.T();
            if (objT3 == jy1Var3) {
                objT3 = new my5((byte) 15);
                uu5Var2.t0(objT3);
            }
            sr9 sr9VarP = ayc.p(sr9VarH, c3aVar, null, z2, null, null, (et5) objT3, 24);
            rg1 rg1Var = xe8.u;
            wa9 wa9VarC = tn1.c(rg1Var, false);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarP);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z3 = uu5Var2.T;
            za7 za7Var2 = ci7.l0;
            if (z3) {
                uu5Var2.l(za7Var2);
            } else {
                uu5Var2.w0();
            }
            e00 e00Var2 = akd.y;
            tl8.P(e00Var2, uu5Var2, wa9VarC);
            e00 e00Var3 = akd.x;
            tl8.P(e00Var3, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var4 = akd.z;
            tl8.P(e00Var4, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var5 = akd.w;
            tl8.P(e00Var5, uu5Var2, sr9VarF0);
            float fFloatValue = ((Number) zzVarB.getValue()).floatValue();
            pr9 pr9Var2 = pr9.q;
            if (fFloatValue > 0.0f) {
                uu5Var2.i0(2140501378);
                boolean zBooleanValue = ((Boolean) uu5Var2.k(n86.a)).booleanValue();
                sr9 sr9VarD = ttf.d(pr9Var2, 1.0f);
                long jG = wl2Var != null ? rn3.G(j, wl2Var.a, 0.3f) : j;
                boolean z4 = g86.a;
                mp7 mp7VarA = a86.a(new d86(0.35f, ((Number) zzVarB.getValue()).floatValue(), j, wl2Var != null ? wl2Var.a : j, ((hc2) uu5Var2.k(p6h.g)).m));
                boolean zG2 = ((i3 & 14) == 4) | uu5Var2.g(zzVarB) | uu5Var2.h(zBooleanValue);
                Object objT4 = uu5Var2.T();
                if (zG2) {
                    jy1Var2 = jy1Var3;
                } else {
                    jy1Var2 = jy1Var3;
                    if (objT4 == jy1Var2) {
                    }
                    f = f3;
                    jy1Var = jy1Var2;
                    e00Var = e00Var2;
                    pr9Var = pr9Var2;
                    i2 = 0;
                    f2 = 1.0f;
                    uu5Var2 = uu5Var;
                    tn1.a(0, uu5Var2, n86.g(sr9VarD, ea6Var, mp7VarA, (et5) objT4, jG, uu5Var, 1769526, 0));
                    uu5Var2.r(false);
                }
                objT4 = new od4(yj2Var, zBooleanValue, zzVarB);
                uu5Var2.t0(objT4);
                f = f3;
                jy1Var = jy1Var2;
                e00Var = e00Var2;
                pr9Var = pr9Var2;
                i2 = 0;
                f2 = 1.0f;
                uu5Var2 = uu5Var;
                tn1.a(0, uu5Var2, n86.g(sr9VarD, ea6Var, mp7VarA, (et5) objT4, jG, uu5Var, 1769526, 0));
                uu5Var2.r(false);
            } else {
                f = f3;
                e00Var = e00Var2;
                pr9Var = pr9Var2;
                e00Var4 = e00Var4;
                jy1Var = jy1Var3;
                f2 = 1.0f;
                i2 = 0;
                uu5Var2.i0(2141501779);
                uu5Var2.r(false);
            }
            sr9 sr9VarH2 = ttf.h(ttf.w(ttf.f(pr9Var, f2), xe8.D, true), f);
            int i4 = r0 & 14;
            int i5 = i4 == 4 ? 1 : i2;
            Object objT5 = uu5Var2.T();
            jy1 jy1Var4 = jy1Var;
            if (i5 != 0 || objT5 == jy1Var4) {
                objT5 = new aj6(yj2Var, (byte) 1);
                uu5Var2.t0(objT5);
            }
            et5 et5Var2 = (et5) objT5;
            int i6 = i4 == 4 ? 1 : i2;
            Object objT6 = uu5Var2.T();
            if (i6 != 0 || objT6 == jy1Var4) {
                objT6 = new aj6(yj2Var, (byte) 2);
                uu5Var2.t0(objT6);
            }
            dr4.f(i2, et5Var2, (et5) objT6, uu5Var2, sr9VarH2);
            sr9 sr9VarF = ttf.f(pr9Var, f2);
            be0 be0Var = jn4.c;
            pg1 pg1Var = xe8.G;
            bo2 bo2VarA = zn2.a(be0Var, pg1Var, uu5Var2, i2);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarF);
            uu5Var2.m0();
            if (uu5Var2.T) {
                za7Var = za7Var2;
                uu5Var2.l(za7Var);
            } else {
                za7Var = r38;
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, bo2VarA);
            tl8.P(e00Var3, uu5Var2, scbVarM2);
            e00 e00Var6 = e00Var4;
            tb2.x(iHashCode2, uu5Var2, e00Var6, uu5Var2);
            tl8.P(e00Var5, uu5Var2, sr9VarF1);
            sr9 sr9VarH3 = dtk.h(ttf.h(cg5.d(pr9Var, fD, uu5Var2, pr9Var, f2), ((cf4) zsk.r(new cf4(w04Var.k0(b4bVar.h()) + 108.0f + 0.0f), new cf4(0.0f))).q));
            wa9 wa9VarC2 = tn1.c(rg1Var, false);
            int iHashCode3 = Long.hashCode(uu5Var2.U);
            scb scbVarM3 = uu5Var2.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var2, sr9VarH3);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, wa9VarC2);
            tl8.P(e00Var3, uu5Var2, scbVarM3);
            tb2.x(iHashCode3, uu5Var2, e00Var6, uu5Var2);
            tl8.P(e00Var5, uu5Var2, sr9VarF2);
            boolean z5 = i4 == 4;
            Object objT7 = uu5Var2.T();
            if (z5 || objT7 == jy1Var4) {
                objT7 = new d2(yj2Var, (byte) 27);
                uu5Var2.t0(objT7);
            }
            sr9 sr9VarZ = ick.Z(pr9Var, (gt5) objT7);
            bo2 bo2VarA2 = zn2.a(be0Var, pg1Var, uu5Var2, 0);
            int iHashCode4 = Long.hashCode(uu5Var2.U);
            scb scbVarM4 = uu5Var2.m();
            sr9 sr9VarF3 = v7h.f0(uu5Var2, sr9VarZ);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, bo2VarA2);
            tl8.P(e00Var3, uu5Var2, scbVarM4);
            tb2.x(iHashCode4, uu5Var2, e00Var6, uu5Var2);
            tl8.P(e00Var5, uu5Var2, sr9VarF3);
            sr9 sr9VarH4 = ttf.h(leg.J0(ttf.f(pr9Var, 1.0f), 0.0f, 8.0f, 0.0f, 0.0f, 13), 40.0f);
            wa9 wa9VarC3 = tn1.c(rg1Var, false);
            int iHashCode5 = Long.hashCode(uu5Var2.U);
            scb scbVarM5 = uu5Var2.m();
            sr9 sr9VarF4 = v7h.f0(uu5Var2, sr9VarH4);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, wa9VarC3);
            tl8.P(e00Var3, uu5Var2, scbVarM5);
            tb2.x(iHashCode5, uu5Var2, e00Var6, uu5Var2);
            tl8.P(e00Var5, uu5Var2, sr9VarF4);
            int iH = ((c4b) m2bVar.u).h();
            boolean z6 = ((i3 & 896) == 256) | ((i3 & 57344) == 16384) | ((i3 & 7168) == 2048);
            Object objT8 = uu5Var2.T();
            if (z6 || objT8 == jy1Var4) {
                qx3Var2 = qx3Var;
                objT8 = new yh1((Object) qx3Var2, (Object) hc3Var, (Object) arrayList, (byte) 6);
                uu5Var2.t0(objT8);
            } else {
                qx3Var2 = qx3Var;
            }
            int i7 = r0 >> 3;
            za7 za7Var3 = za7Var;
            uu5 uu5Var3 = uu5Var2;
            s(list, iH, (gt5) objT8, z, et5Var, uu5Var3, (i7 & 14) | ((i3 >> 15) & 7168) | (i7 & 57344));
            uu5Var2 = uu5Var3;
            uu5Var2.r(true);
            sr9 sr9VarH5 = ttf.h(leg.J0(ttf.f(pr9Var, 1.0f), 0.0f, 12.0f, 0.0f, 0.0f, 13), 48.0f);
            wa9 wa9VarC4 = tn1.c(rg1Var, false);
            int iHashCode6 = Long.hashCode(uu5Var2.U);
            scb scbVarM6 = uu5Var2.m();
            sr9 sr9VarF5 = v7h.f0(uu5Var2, sr9VarH5);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var3);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, wa9VarC4);
            tl8.P(e00Var3, uu5Var2, scbVarM6);
            tb2.x(iHashCode6, uu5Var2, e00Var6, uu5Var2);
            tl8.P(e00Var5, uu5Var2, sr9VarF5);
            bjb.v(6, cz2Var, uu5Var2, true, true);
            lra.x(uu5Var2, true, true, true);
        } else {
            qx3Var2 = qx3Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            final qx3 qx3Var3 = qx3Var2;
            f0dVarW.d = new ut5(list, qx3Var3, arrayList, hc3Var, et5Var, ea6Var, zzVar, z, cz2Var, sr9Var, i) { // from class: jj6
                public final /* synthetic */ boolean A;
                public final /* synthetic */ cz2 B;
                public final /* synthetic */ sr9 C;
                public final /* synthetic */ List t;
                public final /* synthetic */ qx3 u;
                public final /* synthetic */ ArrayList v;
                public final /* synthetic */ hc3 w;
                public final /* synthetic */ et5 x;
                public final /* synthetic */ ea6 y;
                public final /* synthetic */ zz z;

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(806879233);
                    sj6.b(this.q, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, (uu5) obj, iK);
                    return woi.a;
                }
            };
        }
    }

    public static final void c(float f, int i, uu5 uu5Var, sr9 sr9Var) {
        byte b;
        sr9 sr9Var2;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-390160606);
        int i2 = (uu5Var2.d(f) ? 4 : 2) | i | 48;
        if (uu5Var2.Y(i2 & 1, (i2 & 19) != 18)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarJ0 = leg.J0(ttf.d(pr9Var, 1.0f), 0.0f, f, 0.0f, 0.0f, 13);
            wa9 wa9VarC = tn1.c(xe8.y, false);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarJ0);
            u03.d.getClass();
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(ci7.l0);
            } else {
                uu5Var2.w0();
            }
            tl8.P(akd.y, uu5Var2, wa9VarC);
            tl8.P(akd.x, uu5Var2, scbVarM);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF0);
            String strD0 = ual.d0(R.string.no_results_found, uu5Var2);
            zk4 zk4Var = sl8.a;
            t5h t5hVar = ((pl8) uu5Var2.k(zk4Var)).b.j;
            long j = ((pl8) uu5Var2.k(zk4Var)).a.s;
            sr9Var2 = pr9Var;
            b = 1;
            r4h.b(strD0, leg.F0(pr9Var, 32.0f), j, null, 0L, null, null, 0L, null, new xyg(3), 0L, 0, false, 0, 0, null, t5hVar, uu5Var2, 48, 0, 130040);
            uu5Var2 = uu5Var2;
            uu5Var2.r(true);
        } else {
            b = 1;
            uu5Var2.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ub(f, sr9Var2, i, b);
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:51:0x00af  */
    /* JADX WARN: Code duplicated, block: B:56:0x00c0 A[PHI: r10
      0x00c0: PHI (r10v9 et5) = (r10v4 et5), (r10v1 et5) binds: [B:61:0x00c8, B:55:0x00bd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:58:0x00c3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:65:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:68:0x00da  */
    /* JADX WARN: Code duplicated, block: B:70:0x00de  */
    /* JADX WARN: Code duplicated, block: B:74:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:76:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:78:0x0131  */
    /* JADX WARN: Code duplicated, block: B:81:0x013c  */
    /* JADX WARN: Code duplicated, block: B:83:? A[RETURN, SYNTHETIC] */
    public static final void d(final a3b a3bVar, final List list, final ml7 ml7Var, final int i, final float f, final gt5 gt5Var, final et5 et5Var, final et5 et5Var2, et5 et5Var3, gt5 gt5Var2, final cz2 cz2Var, uu5 uu5Var, final int i2, final int i3) {
        et5 et5Var4;
        int i4;
        gt5 gt5Var3;
        int i5;
        boolean z;
        final et5 et5Var5;
        final gt5 gt5Var4;
        f0d f0dVarW;
        boolean z2;
        Object objT;
        final gt5 gt5Var5;
        uu5Var.k0(-784889879);
        int i6 = i2 | (uu5Var.g(a3bVar) ? 4 : 2) | (uu5Var.g(list) ? 32 : 16) | (uu5Var.g(ml7Var) ? 256 : 128) | (uu5Var.e(i) ? 2048 : 1024) | (uu5Var.d(f) ? 16384 : 8192) | (uu5Var.i(et5Var) ? 1048576 : 524288) | (uu5Var.i(et5Var2) ? 8388608 : 4194304);
        int i7 = i3 & 256;
        if (i7 != 0) {
            i4 = i6 | 100663296;
            et5Var4 = et5Var3;
        } else {
            et5Var4 = et5Var3;
            i4 = i6 | (uu5Var.i(et5Var4) ? 67108864 : 33554432);
        }
        if ((i3 & 512) == 0) {
            gt5Var3 = gt5Var2;
            int i8 = uu5Var.i(gt5Var3) ? 536870912 : 268435456;
            i5 = i4 | i8;
            if ((306783379 & i5) == 306783378) {
                z = false;
            } else {
                z = true;
            }
            if (uu5Var.Y(i5 & 1, z)) {
                uu5Var.d0();
                if ((i2 & 1) != 0 || uu5Var.D()) {
                    if (i7 != 0) {
                        et5Var4 = null;
                    }
                    if ((i3 & 512) != 0) {
                        if ((i5 & 7168) == 2048) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objT = uu5Var.T();
                        if (z2 || objT == a13.a) {
                            objT = new ss(i, (byte) 20);
                            uu5Var.t0(objT);
                        }
                        gt5Var5 = (gt5) objT;
                    }
                    final et5 et5Var6 = et5Var4;
                    uu5Var.s();
                    v76.d(Boolean.valueOf(!a3bVar.b && a3bVar.a.isEmpty()), null, ayc.o0(300, 0, null, 6), "discoverLoading", ul8.N(-1945269110, new vt5() { // from class: ri6
                        @Override // defpackage.vt5
                        public final Object g(Object obj, Object obj2, Object obj3) {
                            Object ti6Var;
                            e00 e00Var;
                            boolean z3;
                            float f2;
                            boolean zBooleanValue = ((Boolean) obj).booleanValue();
                            uu5 uu5Var2 = (uu5) obj2;
                            int iIntValue = ((Integer) obj3).intValue();
                            if ((iIntValue & 6) == 0) {
                                iIntValue |= uu5Var2.h(zBooleanValue) ? 4 : 2;
                            }
                            if (!uu5Var2.Y(iIntValue & 1, (iIntValue & 19) != 18)) {
                                uu5Var2.b0();
                            } else if (zBooleanValue) {
                                uu5Var2.i0(481720008);
                                e77.c(0.0f, 0, uu5Var2, null);
                                uu5Var2.r(false);
                            } else {
                                uu5Var2.i0(481880371);
                                a3b a3bVar2 = a3bVar;
                                v2 v2Var = a3bVar2.a;
                                boolean z4 = a3bVar2.b;
                                yd9 yd9Var = a3bVar2.e;
                                if (!v2Var.isEmpty() || yd9Var == null || z4) {
                                    uu5Var2.i0(482102052);
                                    whc whcVarO0 = leg.O0(uu5Var2);
                                    pr9 pr9Var = pr9.q;
                                    sr9 sr9VarN0 = leg.N0(ttf.d(pr9Var, 1.0f), a3bVar2.d, whcVarO0, false, et5Var, 12);
                                    rg1 rg1Var = xe8.u;
                                    wa9 wa9VarC = tn1.c(rg1Var, false);
                                    int iHashCode = Long.hashCode(uu5Var2.U);
                                    scb scbVarM = uu5Var2.m();
                                    sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarN0);
                                    u03.d.getClass();
                                    uu5Var2.m0();
                                    boolean z5 = uu5Var2.T;
                                    za7 za7Var = ci7.l0;
                                    if (z5) {
                                        uu5Var2.l(za7Var);
                                    } else {
                                        uu5Var2.w0();
                                    }
                                    e00 e00Var2 = akd.y;
                                    tl8.P(e00Var2, uu5Var2, wa9VarC);
                                    e00 e00Var3 = akd.x;
                                    tl8.P(e00Var3, uu5Var2, scbVarM);
                                    Integer numValueOf = Integer.valueOf(iHashCode);
                                    e00 e00Var4 = akd.z;
                                    tl8.P(e00Var4, uu5Var2, numValueOf);
                                    tl8.K(uu5Var2);
                                    e00 e00Var5 = akd.w;
                                    tl8.P(e00Var5, uu5Var2, sr9VarF0);
                                    int i9 = i;
                                    v56 v56Var = new v56(i9);
                                    sr9 sr9VarD = ttf.d(pr9Var, 1.0f);
                                    float f3 = f;
                                    WeakHashMap weakHashMap = mak.w;
                                    s1b s1bVar = new s1b(8.0f, f3 + 8.0f + 0.0f, 8.0f, nal.c(e9e.j(uu5Var2).e, uu5Var2).a() + 80.0f + 0.0f);
                                    ee0 ee0Var = new ee0(8.0f, true, new ds());
                                    ee0 ee0Var2 = new ee0(8.0f, true, new ds());
                                    List list2 = list;
                                    boolean zI = uu5Var2.i(list2);
                                    gt5 gt5Var6 = gt5Var;
                                    boolean zG = zI | uu5Var2.g(gt5Var6);
                                    gt5 gt5Var7 = gt5Var5;
                                    boolean zG2 = zG | uu5Var2.g(gt5Var7) | uu5Var2.e(i9);
                                    cz2 cz2Var2 = cz2Var;
                                    boolean zG3 = zG2 | uu5Var2.g(cz2Var2) | uu5Var2.g(a3bVar2);
                                    Object objT2 = uu5Var2.T();
                                    if (zG3 || objT2 == a13.a) {
                                        e00Var = e00Var5;
                                        ti6Var = new ti6(list2, a3bVar2, gt5Var6, gt5Var7, i9, cz2Var2);
                                        uu5Var2.t0(ti6Var);
                                    } else {
                                        e00Var = e00Var5;
                                        ti6Var = objT2;
                                    }
                                    e00 e00Var6 = e00Var;
                                    z3 = false;
                                    jn4.n(v56Var, sr9VarD, ml7Var, s1bVar, ee0Var2, ee0Var, null, false, null, null, (gt5) ti6Var, uu5Var2, 1769520, 1936);
                                    if (list2.isEmpty() && !z4 && yd9Var == null) {
                                        uu5Var2.i0(-1041612650);
                                        et5 et5Var7 = et5Var6;
                                        if (et5Var7 != null) {
                                            uu5Var2.i0(-1041565127);
                                            f2 = f3;
                                            up4.a(ual.d0(R.string.smart_list_no_results, uu5Var2), f2, null, ul8.N(-69067278, new a6(et5Var7, (byte) 14), uu5Var2), uu5Var2, 3072, 4);
                                            uu5Var2.r(false);
                                        } else {
                                            f2 = f3;
                                            uu5Var2.i0(-1041112651);
                                            sj6.c(f2, 0, uu5Var2, null);
                                            uu5Var2.r(false);
                                        }
                                        uu5Var2.r(false);
                                    } else {
                                        f2 = f3;
                                        uu5Var2.i0(-1040982234);
                                        uu5Var2.r(false);
                                    }
                                    sr9 sr9VarJ0 = leg.J0(yn1.a.a(pr9Var, xe8.v), 0.0f, f2, 0.0f, 0.0f, 13);
                                    wa9 wa9VarC2 = tn1.c(rg1Var, false);
                                    int iHashCode2 = Long.hashCode(uu5Var2.U);
                                    scb scbVarM2 = uu5Var2.m();
                                    sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarJ0);
                                    uu5Var2.m0();
                                    if (uu5Var2.T) {
                                        uu5Var2.l(za7Var);
                                    } else {
                                        uu5Var2.w0();
                                    }
                                    tl8.P(e00Var2, uu5Var2, wa9VarC2);
                                    tl8.P(e00Var3, uu5Var2, scbVarM2);
                                    tb2.x(iHashCode2, uu5Var2, e00Var4, uu5Var2);
                                    tl8.P(e00Var6, uu5Var2, sr9VarF1);
                                    mhc.a.a(whcVarO0, a3bVar2.d, null, 0L, 0L, 0.0f, uu5Var2, 1572864, 60);
                                    uu5Var2 = uu5Var2;
                                    lra.x(uu5Var2, true, true, false);
                                } else {
                                    uu5Var2.i0(481812698);
                                    dr4.c(a3bVar2.e, et5Var2, null, null, false, null, null, uu5Var2, 196608, 220);
                                    uu5Var2.r(false);
                                    z3 = false;
                                }
                                uu5Var2.r(z3);
                            }
                            return woi.a;
                        }
                    }, uu5Var), uu5Var, 27648, 2);
                    gt5Var4 = gt5Var5;
                    et5Var5 = et5Var6;
                } else {
                    uu5Var.b0();
                }
                gt5Var5 = gt5Var3;
                final et5 et5Var7 = et5Var4;
                uu5Var.s();
                v76.d(Boolean.valueOf(!a3bVar.b && a3bVar.a.isEmpty()), null, ayc.o0(300, 0, null, 6), "discoverLoading", ul8.N(-1945269110, new vt5() { // from class: ri6
                    @Override // defpackage.vt5
                    public final Object g(Object obj, Object obj2, Object obj3) {
                        Object ti6Var;
                        e00 e00Var;
                        boolean z3;
                        float f2;
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        uu5 uu5Var2 = (uu5) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        if ((iIntValue & 6) == 0) {
                            iIntValue |= uu5Var2.h(zBooleanValue) ? 4 : 2;
                        }
                        if (!uu5Var2.Y(iIntValue & 1, (iIntValue & 19) != 18)) {
                            uu5Var2.b0();
                        } else if (zBooleanValue) {
                            uu5Var2.i0(481720008);
                            e77.c(0.0f, 0, uu5Var2, null);
                            uu5Var2.r(false);
                        } else {
                            uu5Var2.i0(481880371);
                            a3b a3bVar2 = a3bVar;
                            v2 v2Var = a3bVar2.a;
                            boolean z4 = a3bVar2.b;
                            yd9 yd9Var = a3bVar2.e;
                            if (!v2Var.isEmpty() || yd9Var == null || z4) {
                                uu5Var2.i0(482102052);
                                whc whcVarO0 = leg.O0(uu5Var2);
                                pr9 pr9Var = pr9.q;
                                sr9 sr9VarN0 = leg.N0(ttf.d(pr9Var, 1.0f), a3bVar2.d, whcVarO0, false, et5Var, 12);
                                rg1 rg1Var = xe8.u;
                                wa9 wa9VarC = tn1.c(rg1Var, false);
                                int iHashCode = Long.hashCode(uu5Var2.U);
                                scb scbVarM = uu5Var2.m();
                                sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarN0);
                                u03.d.getClass();
                                uu5Var2.m0();
                                boolean z5 = uu5Var2.T;
                                za7 za7Var = ci7.l0;
                                if (z5) {
                                    uu5Var2.l(za7Var);
                                } else {
                                    uu5Var2.w0();
                                }
                                e00 e00Var2 = akd.y;
                                tl8.P(e00Var2, uu5Var2, wa9VarC);
                                e00 e00Var3 = akd.x;
                                tl8.P(e00Var3, uu5Var2, scbVarM);
                                Integer numValueOf = Integer.valueOf(iHashCode);
                                e00 e00Var4 = akd.z;
                                tl8.P(e00Var4, uu5Var2, numValueOf);
                                tl8.K(uu5Var2);
                                e00 e00Var5 = akd.w;
                                tl8.P(e00Var5, uu5Var2, sr9VarF0);
                                int i9 = i;
                                v56 v56Var = new v56(i9);
                                sr9 sr9VarD = ttf.d(pr9Var, 1.0f);
                                float f3 = f;
                                WeakHashMap weakHashMap = mak.w;
                                s1b s1bVar = new s1b(8.0f, f3 + 8.0f + 0.0f, 8.0f, nal.c(e9e.j(uu5Var2).e, uu5Var2).a() + 80.0f + 0.0f);
                                ee0 ee0Var = new ee0(8.0f, true, new ds());
                                ee0 ee0Var2 = new ee0(8.0f, true, new ds());
                                List list2 = list;
                                boolean zI = uu5Var2.i(list2);
                                gt5 gt5Var6 = gt5Var;
                                boolean zG = zI | uu5Var2.g(gt5Var6);
                                gt5 gt5Var7 = gt5Var5;
                                boolean zG2 = zG | uu5Var2.g(gt5Var7) | uu5Var2.e(i9);
                                cz2 cz2Var2 = cz2Var;
                                boolean zG3 = zG2 | uu5Var2.g(cz2Var2) | uu5Var2.g(a3bVar2);
                                Object objT2 = uu5Var2.T();
                                if (zG3 || objT2 == a13.a) {
                                    e00Var = e00Var5;
                                    ti6Var = new ti6(list2, a3bVar2, gt5Var6, gt5Var7, i9, cz2Var2);
                                    uu5Var2.t0(ti6Var);
                                } else {
                                    e00Var = e00Var5;
                                    ti6Var = objT2;
                                }
                                e00 e00Var6 = e00Var;
                                z3 = false;
                                jn4.n(v56Var, sr9VarD, ml7Var, s1bVar, ee0Var2, ee0Var, null, false, null, null, (gt5) ti6Var, uu5Var2, 1769520, 1936);
                                if (list2.isEmpty() && !z4 && yd9Var == null) {
                                    uu5Var2.i0(-1041612650);
                                    et5 et5Var8 = et5Var7;
                                    if (et5Var8 != null) {
                                        uu5Var2.i0(-1041565127);
                                        f2 = f3;
                                        up4.a(ual.d0(R.string.smart_list_no_results, uu5Var2), f2, null, ul8.N(-69067278, new a6(et5Var8, (byte) 14), uu5Var2), uu5Var2, 3072, 4);
                                        uu5Var2.r(false);
                                    } else {
                                        f2 = f3;
                                        uu5Var2.i0(-1041112651);
                                        sj6.c(f2, 0, uu5Var2, null);
                                        uu5Var2.r(false);
                                    }
                                    uu5Var2.r(false);
                                } else {
                                    f2 = f3;
                                    uu5Var2.i0(-1040982234);
                                    uu5Var2.r(false);
                                }
                                sr9 sr9VarJ0 = leg.J0(yn1.a.a(pr9Var, xe8.v), 0.0f, f2, 0.0f, 0.0f, 13);
                                wa9 wa9VarC2 = tn1.c(rg1Var, false);
                                int iHashCode2 = Long.hashCode(uu5Var2.U);
                                scb scbVarM2 = uu5Var2.m();
                                sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarJ0);
                                uu5Var2.m0();
                                if (uu5Var2.T) {
                                    uu5Var2.l(za7Var);
                                } else {
                                    uu5Var2.w0();
                                }
                                tl8.P(e00Var2, uu5Var2, wa9VarC2);
                                tl8.P(e00Var3, uu5Var2, scbVarM2);
                                tb2.x(iHashCode2, uu5Var2, e00Var4, uu5Var2);
                                tl8.P(e00Var6, uu5Var2, sr9VarF1);
                                mhc.a.a(whcVarO0, a3bVar2.d, null, 0L, 0L, 0.0f, uu5Var2, 1572864, 60);
                                uu5Var2 = uu5Var2;
                                lra.x(uu5Var2, true, true, false);
                            } else {
                                uu5Var2.i0(481812698);
                                dr4.c(a3bVar2.e, et5Var2, null, null, false, null, null, uu5Var2, 196608, 220);
                                uu5Var2.r(false);
                                z3 = false;
                            }
                            uu5Var2.r(z3);
                        }
                        return woi.a;
                    }
                }, uu5Var), uu5Var, 27648, 2);
                gt5Var4 = gt5Var5;
                et5Var5 = et5Var7;
            } else {
                uu5Var.b0();
                et5Var5 = et5Var4;
                gt5Var4 = gt5Var3;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5(list, ml7Var, i, f, gt5Var, et5Var, et5Var2, et5Var5, gt5Var4, cz2Var, i2, i3) { // from class: si6
                    public final /* synthetic */ et5 A;
                    public final /* synthetic */ gt5 B;
                    public final /* synthetic */ cz2 C;
                    public final /* synthetic */ short D;
                    public final /* synthetic */ List t;
                    public final /* synthetic */ ml7 u;
                    public final /* synthetic */ int v;
                    public final /* synthetic */ float w;
                    public final /* synthetic */ gt5 x;
                    public final /* synthetic */ et5 y;
                    public final /* synthetic */ et5 z;

                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        this.D = i3;
                    }

                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iK = nal.K(196609);
                        sj6.d(this.q, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, (uu5) obj, iK, this.D);
                        return woi.a;
                    }
                };
            }
        }
        gt5Var3 = gt5Var2;
        i5 = i4 | i8;
        if ((306783379 & i5) == 306783378) {
            z = false;
        } else {
            z = true;
        }
        if (uu5Var.Y(i5 & 1, z)) {
            uu5Var.d0();
            if ((i2 & 1) != 0) {
                if (i7 != 0) {
                    et5Var4 = null;
                }
                if ((i3 & 512) != 0) {
                    if ((i5 & 7168) == 2048) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objT = uu5Var.T();
                    if (z2) {
                        objT = new ss(i, (byte) 20);
                        uu5Var.t0(objT);
                    } else {
                        objT = new ss(i, (byte) 20);
                        uu5Var.t0(objT);
                    }
                    gt5Var5 = (gt5) objT;
                } else {
                    gt5Var5 = gt5Var3;
                }
            } else {
                if (i7 != 0) {
                    et5Var4 = null;
                }
                if ((i3 & 512) != 0) {
                    if ((i5 & 7168) == 2048) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objT = uu5Var.T();
                    if (z2) {
                        objT = new ss(i, (byte) 20);
                        uu5Var.t0(objT);
                    } else {
                        objT = new ss(i, (byte) 20);
                        uu5Var.t0(objT);
                    }
                    gt5Var5 = (gt5) objT;
                } else {
                    gt5Var5 = gt5Var3;
                }
            }
            final et5 et5Var8 = et5Var4;
            uu5Var.s();
            v76.d(Boolean.valueOf(!a3bVar.b && a3bVar.a.isEmpty()), null, ayc.o0(300, 0, null, 6), "discoverLoading", ul8.N(-1945269110, new vt5() { // from class: ri6
                @Override // defpackage.vt5
                public final Object g(Object obj, Object obj2, Object obj3) {
                    Object ti6Var;
                    e00 e00Var;
                    boolean z3;
                    float f2;
                    boolean zBooleanValue = ((Boolean) obj).booleanValue();
                    uu5 uu5Var2 = (uu5) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= uu5Var2.h(zBooleanValue) ? 4 : 2;
                    }
                    if (!uu5Var2.Y(iIntValue & 1, (iIntValue & 19) != 18)) {
                        uu5Var2.b0();
                    } else if (zBooleanValue) {
                        uu5Var2.i0(481720008);
                        e77.c(0.0f, 0, uu5Var2, null);
                        uu5Var2.r(false);
                    } else {
                        uu5Var2.i0(481880371);
                        a3b a3bVar2 = a3bVar;
                        v2 v2Var = a3bVar2.a;
                        boolean z4 = a3bVar2.b;
                        yd9 yd9Var = a3bVar2.e;
                        if (!v2Var.isEmpty() || yd9Var == null || z4) {
                            uu5Var2.i0(482102052);
                            whc whcVarO0 = leg.O0(uu5Var2);
                            pr9 pr9Var = pr9.q;
                            sr9 sr9VarN0 = leg.N0(ttf.d(pr9Var, 1.0f), a3bVar2.d, whcVarO0, false, et5Var, 12);
                            rg1 rg1Var = xe8.u;
                            wa9 wa9VarC = tn1.c(rg1Var, false);
                            int iHashCode = Long.hashCode(uu5Var2.U);
                            scb scbVarM = uu5Var2.m();
                            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarN0);
                            u03.d.getClass();
                            uu5Var2.m0();
                            boolean z5 = uu5Var2.T;
                            za7 za7Var = ci7.l0;
                            if (z5) {
                                uu5Var2.l(za7Var);
                            } else {
                                uu5Var2.w0();
                            }
                            e00 e00Var2 = akd.y;
                            tl8.P(e00Var2, uu5Var2, wa9VarC);
                            e00 e00Var3 = akd.x;
                            tl8.P(e00Var3, uu5Var2, scbVarM);
                            Integer numValueOf = Integer.valueOf(iHashCode);
                            e00 e00Var4 = akd.z;
                            tl8.P(e00Var4, uu5Var2, numValueOf);
                            tl8.K(uu5Var2);
                            e00 e00Var5 = akd.w;
                            tl8.P(e00Var5, uu5Var2, sr9VarF0);
                            int i9 = i;
                            v56 v56Var = new v56(i9);
                            sr9 sr9VarD = ttf.d(pr9Var, 1.0f);
                            float f3 = f;
                            WeakHashMap weakHashMap = mak.w;
                            s1b s1bVar = new s1b(8.0f, f3 + 8.0f + 0.0f, 8.0f, nal.c(e9e.j(uu5Var2).e, uu5Var2).a() + 80.0f + 0.0f);
                            ee0 ee0Var = new ee0(8.0f, true, new ds());
                            ee0 ee0Var2 = new ee0(8.0f, true, new ds());
                            List list2 = list;
                            boolean zI = uu5Var2.i(list2);
                            gt5 gt5Var6 = gt5Var;
                            boolean zG = zI | uu5Var2.g(gt5Var6);
                            gt5 gt5Var7 = gt5Var5;
                            boolean zG2 = zG | uu5Var2.g(gt5Var7) | uu5Var2.e(i9);
                            cz2 cz2Var2 = cz2Var;
                            boolean zG3 = zG2 | uu5Var2.g(cz2Var2) | uu5Var2.g(a3bVar2);
                            Object objT2 = uu5Var2.T();
                            if (zG3 || objT2 == a13.a) {
                                e00Var = e00Var5;
                                ti6Var = new ti6(list2, a3bVar2, gt5Var6, gt5Var7, i9, cz2Var2);
                                uu5Var2.t0(ti6Var);
                            } else {
                                e00Var = e00Var5;
                                ti6Var = objT2;
                            }
                            e00 e00Var6 = e00Var;
                            z3 = false;
                            jn4.n(v56Var, sr9VarD, ml7Var, s1bVar, ee0Var2, ee0Var, null, false, null, null, (gt5) ti6Var, uu5Var2, 1769520, 1936);
                            if (list2.isEmpty() && !z4 && yd9Var == null) {
                                uu5Var2.i0(-1041612650);
                                et5 et5Var9 = et5Var8;
                                if (et5Var9 != null) {
                                    uu5Var2.i0(-1041565127);
                                    f2 = f3;
                                    up4.a(ual.d0(R.string.smart_list_no_results, uu5Var2), f2, null, ul8.N(-69067278, new a6(et5Var9, (byte) 14), uu5Var2), uu5Var2, 3072, 4);
                                    uu5Var2.r(false);
                                } else {
                                    f2 = f3;
                                    uu5Var2.i0(-1041112651);
                                    sj6.c(f2, 0, uu5Var2, null);
                                    uu5Var2.r(false);
                                }
                                uu5Var2.r(false);
                            } else {
                                f2 = f3;
                                uu5Var2.i0(-1040982234);
                                uu5Var2.r(false);
                            }
                            sr9 sr9VarJ0 = leg.J0(yn1.a.a(pr9Var, xe8.v), 0.0f, f2, 0.0f, 0.0f, 13);
                            wa9 wa9VarC2 = tn1.c(rg1Var, false);
                            int iHashCode2 = Long.hashCode(uu5Var2.U);
                            scb scbVarM2 = uu5Var2.m();
                            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarJ0);
                            uu5Var2.m0();
                            if (uu5Var2.T) {
                                uu5Var2.l(za7Var);
                            } else {
                                uu5Var2.w0();
                            }
                            tl8.P(e00Var2, uu5Var2, wa9VarC2);
                            tl8.P(e00Var3, uu5Var2, scbVarM2);
                            tb2.x(iHashCode2, uu5Var2, e00Var4, uu5Var2);
                            tl8.P(e00Var6, uu5Var2, sr9VarF1);
                            mhc.a.a(whcVarO0, a3bVar2.d, null, 0L, 0L, 0.0f, uu5Var2, 1572864, 60);
                            uu5Var2 = uu5Var2;
                            lra.x(uu5Var2, true, true, false);
                        } else {
                            uu5Var2.i0(481812698);
                            dr4.c(a3bVar2.e, et5Var2, null, null, false, null, null, uu5Var2, 196608, 220);
                            uu5Var2.r(false);
                            z3 = false;
                        }
                        uu5Var2.r(z3);
                    }
                    return woi.a;
                }
            }, uu5Var), uu5Var, 27648, 2);
            gt5Var4 = gt5Var5;
            et5Var5 = et5Var8;
        } else {
            uu5Var.b0();
            et5Var5 = et5Var4;
            gt5Var4 = gt5Var3;
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5(list, ml7Var, i, f, gt5Var, et5Var, et5Var2, et5Var5, gt5Var4, cz2Var, i2, i3) { // from class: si6
                public final /* synthetic */ et5 A;
                public final /* synthetic */ gt5 B;
                public final /* synthetic */ cz2 C;
                public final /* synthetic */ short D;
                public final /* synthetic */ List t;
                public final /* synthetic */ ml7 u;
                public final /* synthetic */ int v;
                public final /* synthetic */ float w;
                public final /* synthetic */ gt5 x;
                public final /* synthetic */ et5 y;
                public final /* synthetic */ et5 z;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.D = i3;
                }

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(196609);
                    sj6.d(this.q, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, (uu5) obj, iK, this.D);
                    return woi.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003b  */
    /* JADX WARN: Code duplicated, block: B:25:0x0040  */
    /* JADX WARN: Code duplicated, block: B:27:0x0044  */
    /* JADX WARN: Code duplicated, block: B:29:0x004c  */
    /* JADX WARN: Code duplicated, block: B:30:0x004f  */
    /* JADX WARN: Code duplicated, block: B:34:0x0056  */
    /* JADX WARN: Code duplicated, block: B:36:0x005b  */
    /* JADX WARN: Code duplicated, block: B:38:0x005f  */
    /* JADX WARN: Code duplicated, block: B:40:0x0067  */
    /* JADX WARN: Code duplicated, block: B:41:0x006a  */
    /* JADX WARN: Code duplicated, block: B:45:0x0071  */
    /* JADX WARN: Code duplicated, block: B:47:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x007c  */
    /* JADX WARN: Code duplicated, block: B:51:0x0081  */
    /* JADX WARN: Code duplicated, block: B:54:0x008c  */
    /* JADX WARN: Code duplicated, block: B:55:0x008e  */
    /* JADX WARN: Code duplicated, block: B:58:0x0097 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x0099  */
    /* JADX WARN: Code duplicated, block: B:61:0x009c  */
    /* JADX WARN: Code duplicated, block: B:62:0x009e  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:65:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:72:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:75:0x012b  */
    /* JADX WARN: Code duplicated, block: B:76:0x0131  */
    /* JADX WARN: Code duplicated, block: B:79:0x0151  */
    /* JADX WARN: Code duplicated, block: B:80:0x0178  */
    /* JADX WARN: Code duplicated, block: B:82:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:85:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:87:? A[RETURN, SYNTHETIC] */
    public static final void e(final String str, boolean z, boolean z2, boolean z3, final et5 et5Var, uu5 uu5Var, final int i, final int i2) {
        int i3;
        final boolean z4;
        int i4;
        boolean z5;
        int i5;
        int i6;
        boolean z6;
        int i7;
        et5 et5Var2;
        int i8;
        boolean z7;
        final boolean z8;
        final boolean z9;
        f0d f0dVarW;
        boolean z10;
        boolean z11;
        zk4 zk4Var;
        long j;
        long jC;
        long j2;
        pr9 pr9Var;
        uu5 uu5Var2;
        long j3;
        int i9;
        uu5 uu5Var3 = uu5Var;
        uu5Var3.k0(815422770);
        if ((i & 6) == 0) {
            i3 = (uu5Var3.g(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i10 = i2 & 2;
        if (i10 == 0) {
            if ((i & 48) == 0) {
                z4 = z;
                i3 |= uu5Var3.h(z4) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    z5 = z2;
                    if (uu5Var3.h(z5)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 8;
                if (i6 != 0) {
                    if ((i & 3072) == 0) {
                        z6 = z3;
                        if (uu5Var3.h(z6)) {
                            i7 = 2048;
                        } else {
                            i7 = 1024;
                        }
                        i3 |= i7;
                    }
                    if ((i & 24576) == 0) {
                        et5Var2 = et5Var;
                        if (uu5Var3.i(et5Var2)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                        i3 |= i9;
                    } else {
                        et5Var2 = et5Var;
                    }
                    i8 = i3;
                    if ((i8 & 9363) != 9362) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (uu5Var3.Y(i8 & 1, z7)) {
                        if (i10 != 0) {
                            z4 = false;
                        }
                        if (i4 != 0) {
                            z10 = true;
                        } else {
                            z10 = z5;
                        }
                        if (i6 != 0) {
                            z11 = false;
                        } else {
                            z11 = z6;
                        }
                        zk4Var = sl8.a;
                        j = ((pl8) uu5Var3.k(zk4Var)).a.s;
                        if (!z10) {
                            uu5Var3.i0(1937243813);
                            uu5Var3.r(false);
                            jC = wl2.c(0.38f, j);
                        } else if (z4) {
                            uu5Var3.i0(1937245826);
                            jC = ((hc2) uu5Var3.k(p6h.g)).k;
                            uu5Var3.r(false);
                        } else {
                            uu5Var3.i0(1937247707);
                            jC = ((pl8) uu5Var3.k(zk4Var)).a.q;
                            uu5Var3.r(false);
                        }
                        j2 = jC;
                        pr9Var = pr9.q;
                        boolean z12 = z4;
                        boolean z13 = z10;
                        sr9 sr9VarG0 = leg.G0(m26.m(pr9Var, et5Var2, z4, z10, uu5Var, 0), 12.0f, 8.0f);
                        xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var, 48);
                        int iHashCode = Long.hashCode(uu5Var.U);
                        scb scbVarM = uu5Var.m();
                        sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarG0);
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
                        if (z11) {
                            uu5Var.i0(-2053900006);
                            j3 = j2;
                            uu5Var2 = uu5Var;
                            rs6.a(ual.K(), null, ttf.p(pr9Var, 16.0f), j3, uu5Var2, 432, 0);
                            ayc.k(uu5Var2, ttf.t(pr9Var, 6.0f));
                            uu5Var2.r(false);
                        } else {
                            uu5Var2 = uu5Var;
                            j3 = j2;
                            uu5Var2.i0(-2053636692);
                            uu5Var2.r(false);
                        }
                        long j4 = j3;
                        r4h.b(str, ttf.v(pr9Var, 0.0f, 200.0f, 1), j4, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.m, uu5Var, (i8 & 14) | 48, 24960, 110584);
                        uu5Var3 = uu5Var;
                        ayc.k(uu5Var3, ttf.t(pr9Var, 4.0f));
                        rs6.a(qt.A(), null, ttf.p(pr9Var, 18.0f), j4, uu5Var3, 48, 0);
                        uu5Var3.r(true);
                        z9 = z11;
                        z4 = z12;
                        z8 = z13;
                    } else {
                        uu5Var3.b0();
                        z8 = z5;
                        z9 = z6;
                    }
                    f0dVarW = uu5Var3.w();
                    if (f0dVarW != null) {
                        f0dVarW.d = new ut5() { // from class: ui6
                            @Override // defpackage.ut5
                            public final Object p(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                sj6.e(str, z4, z8, z9, et5Var, (uu5) obj, nal.K(i | 1), i2);
                                return woi.a;
                            }
                        };
                    }
                }
                i3 |= 3072;
                z6 = z3;
                if ((i & 24576) == 0) {
                    et5Var2 = et5Var;
                    if (uu5Var3.i(et5Var2)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i3 |= i9;
                } else {
                    et5Var2 = et5Var;
                }
                i8 = i3;
                if ((i8 & 9363) != 9362) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (uu5Var3.Y(i8 & 1, z7)) {
                    if (i10 != 0) {
                        z4 = false;
                    }
                    if (i4 != 0) {
                        z10 = true;
                    } else {
                        z10 = z5;
                    }
                    if (i6 != 0) {
                        z11 = false;
                    } else {
                        z11 = z6;
                    }
                    zk4Var = sl8.a;
                    j = ((pl8) uu5Var3.k(zk4Var)).a.s;
                    if (!z10) {
                        uu5Var3.i0(1937243813);
                        uu5Var3.r(false);
                        jC = wl2.c(0.38f, j);
                    } else if (z4) {
                        uu5Var3.i0(1937245826);
                        jC = ((hc2) uu5Var3.k(p6h.g)).k;
                        uu5Var3.r(false);
                    } else {
                        uu5Var3.i0(1937247707);
                        jC = ((pl8) uu5Var3.k(zk4Var)).a.q;
                        uu5Var3.r(false);
                    }
                    j2 = jC;
                    pr9Var = pr9.q;
                    boolean z14 = z4;
                    boolean z15 = z10;
                    sr9 sr9VarG1 = leg.G0(m26.m(pr9Var, et5Var2, z4, z10, uu5Var, 0), 12.0f, 8.0f);
                    xhd xhdVarA2 = uhd.a(jn4.a, xe8.E, uu5Var, 48);
                    int iHashCode2 = Long.hashCode(uu5Var.U);
                    scb scbVarM2 = uu5Var.m();
                    sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarG1);
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(ci7.l0);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, xhdVarA2);
                    tl8.P(akd.x, uu5Var, scbVarM2);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode2));
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF1);
                    if (z11) {
                        uu5Var.i0(-2053900006);
                        j3 = j2;
                        uu5Var2 = uu5Var;
                        rs6.a(ual.K(), null, ttf.p(pr9Var, 16.0f), j3, uu5Var2, 432, 0);
                        ayc.k(uu5Var2, ttf.t(pr9Var, 6.0f));
                        uu5Var2.r(false);
                    } else {
                        uu5Var2 = uu5Var;
                        j3 = j2;
                        uu5Var2.i0(-2053636692);
                        uu5Var2.r(false);
                    }
                    long j5 = j3;
                    r4h.b(str, ttf.v(pr9Var, 0.0f, 200.0f, 1), j5, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.m, uu5Var, (i8 & 14) | 48, 24960, 110584);
                    uu5Var3 = uu5Var;
                    ayc.k(uu5Var3, ttf.t(pr9Var, 4.0f));
                    rs6.a(qt.A(), null, ttf.p(pr9Var, 18.0f), j5, uu5Var3, 48, 0);
                    uu5Var3.r(true);
                    z9 = z11;
                    z4 = z14;
                    z8 = z15;
                } else {
                    uu5Var3.b0();
                    z8 = z5;
                    z9 = z6;
                }
                f0dVarW = uu5Var3.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: ui6
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            sj6.e(str, z4, z8, z9, et5Var, (uu5) obj, nal.K(i | 1), i2);
                            return woi.a;
                        }
                    };
                }
            }
            i3 |= 384;
            z5 = z2;
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    z6 = z3;
                    if (uu5Var3.h(z6)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                if ((i & 24576) == 0) {
                    et5Var2 = et5Var;
                    if (uu5Var3.i(et5Var2)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i3 |= i9;
                } else {
                    et5Var2 = et5Var;
                }
                i8 = i3;
                if ((i8 & 9363) != 9362) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (uu5Var3.Y(i8 & 1, z7)) {
                    if (i10 != 0) {
                        z4 = false;
                    }
                    if (i4 != 0) {
                        z10 = true;
                    } else {
                        z10 = z5;
                    }
                    if (i6 != 0) {
                        z11 = false;
                    } else {
                        z11 = z6;
                    }
                    zk4Var = sl8.a;
                    j = ((pl8) uu5Var3.k(zk4Var)).a.s;
                    if (!z10) {
                        uu5Var3.i0(1937243813);
                        uu5Var3.r(false);
                        jC = wl2.c(0.38f, j);
                    } else if (z4) {
                        uu5Var3.i0(1937245826);
                        jC = ((hc2) uu5Var3.k(p6h.g)).k;
                        uu5Var3.r(false);
                    } else {
                        uu5Var3.i0(1937247707);
                        jC = ((pl8) uu5Var3.k(zk4Var)).a.q;
                        uu5Var3.r(false);
                    }
                    j2 = jC;
                    pr9Var = pr9.q;
                    boolean z16 = z4;
                    boolean z17 = z10;
                    sr9 sr9VarG2 = leg.G0(m26.m(pr9Var, et5Var2, z4, z10, uu5Var, 0), 12.0f, 8.0f);
                    xhd xhdVarA3 = uhd.a(jn4.a, xe8.E, uu5Var, 48);
                    int iHashCode3 = Long.hashCode(uu5Var.U);
                    scb scbVarM3 = uu5Var.m();
                    sr9 sr9VarF2 = v7h.f0(uu5Var, sr9VarG2);
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(ci7.l0);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, xhdVarA3);
                    tl8.P(akd.x, uu5Var, scbVarM3);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode3));
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF2);
                    if (z11) {
                        uu5Var.i0(-2053900006);
                        j3 = j2;
                        uu5Var2 = uu5Var;
                        rs6.a(ual.K(), null, ttf.p(pr9Var, 16.0f), j3, uu5Var2, 432, 0);
                        ayc.k(uu5Var2, ttf.t(pr9Var, 6.0f));
                        uu5Var2.r(false);
                    } else {
                        uu5Var2 = uu5Var;
                        j3 = j2;
                        uu5Var2.i0(-2053636692);
                        uu5Var2.r(false);
                    }
                    long j6 = j3;
                    r4h.b(str, ttf.v(pr9Var, 0.0f, 200.0f, 1), j6, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.m, uu5Var, (i8 & 14) | 48, 24960, 110584);
                    uu5Var3 = uu5Var;
                    ayc.k(uu5Var3, ttf.t(pr9Var, 4.0f));
                    rs6.a(qt.A(), null, ttf.p(pr9Var, 18.0f), j6, uu5Var3, 48, 0);
                    uu5Var3.r(true);
                    z9 = z11;
                    z4 = z16;
                    z8 = z17;
                } else {
                    uu5Var3.b0();
                    z8 = z5;
                    z9 = z6;
                }
                f0dVarW = uu5Var3.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: ui6
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            sj6.e(str, z4, z8, z9, et5Var, (uu5) obj, nal.K(i | 1), i2);
                            return woi.a;
                        }
                    };
                }
            }
            i3 |= 3072;
            z6 = z3;
            if ((i & 24576) == 0) {
                et5Var2 = et5Var;
                if (uu5Var3.i(et5Var2)) {
                    i9 = 16384;
                } else {
                    i9 = 8192;
                }
                i3 |= i9;
            } else {
                et5Var2 = et5Var;
            }
            i8 = i3;
            if ((i8 & 9363) != 9362) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (uu5Var3.Y(i8 & 1, z7)) {
                if (i10 != 0) {
                    z4 = false;
                }
                if (i4 != 0) {
                    z10 = true;
                } else {
                    z10 = z5;
                }
                if (i6 != 0) {
                    z11 = false;
                } else {
                    z11 = z6;
                }
                zk4Var = sl8.a;
                j = ((pl8) uu5Var3.k(zk4Var)).a.s;
                if (!z10) {
                    uu5Var3.i0(1937243813);
                    uu5Var3.r(false);
                    jC = wl2.c(0.38f, j);
                } else if (z4) {
                    uu5Var3.i0(1937245826);
                    jC = ((hc2) uu5Var3.k(p6h.g)).k;
                    uu5Var3.r(false);
                } else {
                    uu5Var3.i0(1937247707);
                    jC = ((pl8) uu5Var3.k(zk4Var)).a.q;
                    uu5Var3.r(false);
                }
                j2 = jC;
                pr9Var = pr9.q;
                boolean z18 = z4;
                boolean z19 = z10;
                sr9 sr9VarG3 = leg.G0(m26.m(pr9Var, et5Var2, z4, z10, uu5Var, 0), 12.0f, 8.0f);
                xhd xhdVarA4 = uhd.a(jn4.a, xe8.E, uu5Var, 48);
                int iHashCode4 = Long.hashCode(uu5Var.U);
                scb scbVarM4 = uu5Var.m();
                sr9 sr9VarF3 = v7h.f0(uu5Var, sr9VarG3);
                u03.d.getClass();
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(ci7.l0);
                } else {
                    uu5Var.w0();
                }
                tl8.P(akd.y, uu5Var, xhdVarA4);
                tl8.P(akd.x, uu5Var, scbVarM4);
                tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode4));
                tl8.K(uu5Var);
                tl8.P(akd.w, uu5Var, sr9VarF3);
                if (z11) {
                    uu5Var.i0(-2053900006);
                    j3 = j2;
                    uu5Var2 = uu5Var;
                    rs6.a(ual.K(), null, ttf.p(pr9Var, 16.0f), j3, uu5Var2, 432, 0);
                    ayc.k(uu5Var2, ttf.t(pr9Var, 6.0f));
                    uu5Var2.r(false);
                } else {
                    uu5Var2 = uu5Var;
                    j3 = j2;
                    uu5Var2.i0(-2053636692);
                    uu5Var2.r(false);
                }
                long j7 = j3;
                r4h.b(str, ttf.v(pr9Var, 0.0f, 200.0f, 1), j7, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.m, uu5Var, (i8 & 14) | 48, 24960, 110584);
                uu5Var3 = uu5Var;
                ayc.k(uu5Var3, ttf.t(pr9Var, 4.0f));
                rs6.a(qt.A(), null, ttf.p(pr9Var, 18.0f), j7, uu5Var3, 48, 0);
                uu5Var3.r(true);
                z9 = z11;
                z4 = z18;
                z8 = z19;
            } else {
                uu5Var3.b0();
                z8 = z5;
                z9 = z6;
            }
            f0dVarW = uu5Var3.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: ui6
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        sj6.e(str, z4, z8, z9, et5Var, (uu5) obj, nal.K(i | 1), i2);
                        return woi.a;
                    }
                };
            }
        }
        i3 |= 48;
        z4 = z;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                z5 = z2;
                if (uu5Var3.h(z5)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    z6 = z3;
                    if (uu5Var3.h(z6)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                if ((i & 24576) == 0) {
                    et5Var2 = et5Var;
                    if (uu5Var3.i(et5Var2)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i3 |= i9;
                } else {
                    et5Var2 = et5Var;
                }
                i8 = i3;
                if ((i8 & 9363) != 9362) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (uu5Var3.Y(i8 & 1, z7)) {
                    if (i10 != 0) {
                        z4 = false;
                    }
                    if (i4 != 0) {
                        z10 = true;
                    } else {
                        z10 = z5;
                    }
                    if (i6 != 0) {
                        z11 = false;
                    } else {
                        z11 = z6;
                    }
                    zk4Var = sl8.a;
                    j = ((pl8) uu5Var3.k(zk4Var)).a.s;
                    if (!z10) {
                        uu5Var3.i0(1937243813);
                        uu5Var3.r(false);
                        jC = wl2.c(0.38f, j);
                    } else if (z4) {
                        uu5Var3.i0(1937245826);
                        jC = ((hc2) uu5Var3.k(p6h.g)).k;
                        uu5Var3.r(false);
                    } else {
                        uu5Var3.i0(1937247707);
                        jC = ((pl8) uu5Var3.k(zk4Var)).a.q;
                        uu5Var3.r(false);
                    }
                    j2 = jC;
                    pr9Var = pr9.q;
                    boolean z110 = z4;
                    boolean z111 = z10;
                    sr9 sr9VarG4 = leg.G0(m26.m(pr9Var, et5Var2, z4, z10, uu5Var, 0), 12.0f, 8.0f);
                    xhd xhdVarA5 = uhd.a(jn4.a, xe8.E, uu5Var, 48);
                    int iHashCode5 = Long.hashCode(uu5Var.U);
                    scb scbVarM5 = uu5Var.m();
                    sr9 sr9VarF4 = v7h.f0(uu5Var, sr9VarG4);
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(ci7.l0);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, xhdVarA5);
                    tl8.P(akd.x, uu5Var, scbVarM5);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode5));
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF4);
                    if (z11) {
                        uu5Var.i0(-2053900006);
                        j3 = j2;
                        uu5Var2 = uu5Var;
                        rs6.a(ual.K(), null, ttf.p(pr9Var, 16.0f), j3, uu5Var2, 432, 0);
                        ayc.k(uu5Var2, ttf.t(pr9Var, 6.0f));
                        uu5Var2.r(false);
                    } else {
                        uu5Var2 = uu5Var;
                        j3 = j2;
                        uu5Var2.i0(-2053636692);
                        uu5Var2.r(false);
                    }
                    long j8 = j3;
                    r4h.b(str, ttf.v(pr9Var, 0.0f, 200.0f, 1), j8, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.m, uu5Var, (i8 & 14) | 48, 24960, 110584);
                    uu5Var3 = uu5Var;
                    ayc.k(uu5Var3, ttf.t(pr9Var, 4.0f));
                    rs6.a(qt.A(), null, ttf.p(pr9Var, 18.0f), j8, uu5Var3, 48, 0);
                    uu5Var3.r(true);
                    z9 = z11;
                    z4 = z110;
                    z8 = z111;
                } else {
                    uu5Var3.b0();
                    z8 = z5;
                    z9 = z6;
                }
                f0dVarW = uu5Var3.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: ui6
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            sj6.e(str, z4, z8, z9, et5Var, (uu5) obj, nal.K(i | 1), i2);
                            return woi.a;
                        }
                    };
                }
            }
            i3 |= 3072;
            z6 = z3;
            if ((i & 24576) == 0) {
                et5Var2 = et5Var;
                if (uu5Var3.i(et5Var2)) {
                    i9 = 16384;
                } else {
                    i9 = 8192;
                }
                i3 |= i9;
            } else {
                et5Var2 = et5Var;
            }
            i8 = i3;
            if ((i8 & 9363) != 9362) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (uu5Var3.Y(i8 & 1, z7)) {
                if (i10 != 0) {
                    z4 = false;
                }
                if (i4 != 0) {
                    z10 = true;
                } else {
                    z10 = z5;
                }
                if (i6 != 0) {
                    z11 = false;
                } else {
                    z11 = z6;
                }
                zk4Var = sl8.a;
                j = ((pl8) uu5Var3.k(zk4Var)).a.s;
                if (!z10) {
                    uu5Var3.i0(1937243813);
                    uu5Var3.r(false);
                    jC = wl2.c(0.38f, j);
                } else if (z4) {
                    uu5Var3.i0(1937245826);
                    jC = ((hc2) uu5Var3.k(p6h.g)).k;
                    uu5Var3.r(false);
                } else {
                    uu5Var3.i0(1937247707);
                    jC = ((pl8) uu5Var3.k(zk4Var)).a.q;
                    uu5Var3.r(false);
                }
                j2 = jC;
                pr9Var = pr9.q;
                boolean z112 = z4;
                boolean z113 = z10;
                sr9 sr9VarG5 = leg.G0(m26.m(pr9Var, et5Var2, z4, z10, uu5Var, 0), 12.0f, 8.0f);
                xhd xhdVarA6 = uhd.a(jn4.a, xe8.E, uu5Var, 48);
                int iHashCode6 = Long.hashCode(uu5Var.U);
                scb scbVarM6 = uu5Var.m();
                sr9 sr9VarF5 = v7h.f0(uu5Var, sr9VarG5);
                u03.d.getClass();
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(ci7.l0);
                } else {
                    uu5Var.w0();
                }
                tl8.P(akd.y, uu5Var, xhdVarA6);
                tl8.P(akd.x, uu5Var, scbVarM6);
                tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode6));
                tl8.K(uu5Var);
                tl8.P(akd.w, uu5Var, sr9VarF5);
                if (z11) {
                    uu5Var.i0(-2053900006);
                    j3 = j2;
                    uu5Var2 = uu5Var;
                    rs6.a(ual.K(), null, ttf.p(pr9Var, 16.0f), j3, uu5Var2, 432, 0);
                    ayc.k(uu5Var2, ttf.t(pr9Var, 6.0f));
                    uu5Var2.r(false);
                } else {
                    uu5Var2 = uu5Var;
                    j3 = j2;
                    uu5Var2.i0(-2053636692);
                    uu5Var2.r(false);
                }
                long j9 = j3;
                r4h.b(str, ttf.v(pr9Var, 0.0f, 200.0f, 1), j9, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.m, uu5Var, (i8 & 14) | 48, 24960, 110584);
                uu5Var3 = uu5Var;
                ayc.k(uu5Var3, ttf.t(pr9Var, 4.0f));
                rs6.a(qt.A(), null, ttf.p(pr9Var, 18.0f), j9, uu5Var3, 48, 0);
                uu5Var3.r(true);
                z9 = z11;
                z4 = z112;
                z8 = z113;
            } else {
                uu5Var3.b0();
                z8 = z5;
                z9 = z6;
            }
            f0dVarW = uu5Var3.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: ui6
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        sj6.e(str, z4, z8, z9, et5Var, (uu5) obj, nal.K(i | 1), i2);
                        return woi.a;
                    }
                };
            }
        }
        i3 |= 384;
        z5 = z2;
        i6 = i2 & 8;
        if (i6 != 0) {
            if ((i & 3072) == 0) {
                z6 = z3;
                if (uu5Var3.h(z6)) {
                    i7 = 2048;
                } else {
                    i7 = 1024;
                }
                i3 |= i7;
            }
            if ((i & 24576) == 0) {
                et5Var2 = et5Var;
                if (uu5Var3.i(et5Var2)) {
                    i9 = 16384;
                } else {
                    i9 = 8192;
                }
                i3 |= i9;
            } else {
                et5Var2 = et5Var;
            }
            i8 = i3;
            if ((i8 & 9363) != 9362) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (uu5Var3.Y(i8 & 1, z7)) {
                if (i10 != 0) {
                    z4 = false;
                }
                if (i4 != 0) {
                    z10 = true;
                } else {
                    z10 = z5;
                }
                if (i6 != 0) {
                    z11 = false;
                } else {
                    z11 = z6;
                }
                zk4Var = sl8.a;
                j = ((pl8) uu5Var3.k(zk4Var)).a.s;
                if (!z10) {
                    uu5Var3.i0(1937243813);
                    uu5Var3.r(false);
                    jC = wl2.c(0.38f, j);
                } else if (z4) {
                    uu5Var3.i0(1937245826);
                    jC = ((hc2) uu5Var3.k(p6h.g)).k;
                    uu5Var3.r(false);
                } else {
                    uu5Var3.i0(1937247707);
                    jC = ((pl8) uu5Var3.k(zk4Var)).a.q;
                    uu5Var3.r(false);
                }
                j2 = jC;
                pr9Var = pr9.q;
                boolean z114 = z4;
                boolean z115 = z10;
                sr9 sr9VarG6 = leg.G0(m26.m(pr9Var, et5Var2, z4, z10, uu5Var, 0), 12.0f, 8.0f);
                xhd xhdVarA7 = uhd.a(jn4.a, xe8.E, uu5Var, 48);
                int iHashCode7 = Long.hashCode(uu5Var.U);
                scb scbVarM7 = uu5Var.m();
                sr9 sr9VarF6 = v7h.f0(uu5Var, sr9VarG6);
                u03.d.getClass();
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(ci7.l0);
                } else {
                    uu5Var.w0();
                }
                tl8.P(akd.y, uu5Var, xhdVarA7);
                tl8.P(akd.x, uu5Var, scbVarM7);
                tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode7));
                tl8.K(uu5Var);
                tl8.P(akd.w, uu5Var, sr9VarF6);
                if (z11) {
                    uu5Var.i0(-2053900006);
                    j3 = j2;
                    uu5Var2 = uu5Var;
                    rs6.a(ual.K(), null, ttf.p(pr9Var, 16.0f), j3, uu5Var2, 432, 0);
                    ayc.k(uu5Var2, ttf.t(pr9Var, 6.0f));
                    uu5Var2.r(false);
                } else {
                    uu5Var2 = uu5Var;
                    j3 = j2;
                    uu5Var2.i0(-2053636692);
                    uu5Var2.r(false);
                }
                long j10 = j3;
                r4h.b(str, ttf.v(pr9Var, 0.0f, 200.0f, 1), j10, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.m, uu5Var, (i8 & 14) | 48, 24960, 110584);
                uu5Var3 = uu5Var;
                ayc.k(uu5Var3, ttf.t(pr9Var, 4.0f));
                rs6.a(qt.A(), null, ttf.p(pr9Var, 18.0f), j10, uu5Var3, 48, 0);
                uu5Var3.r(true);
                z9 = z11;
                z4 = z114;
                z8 = z115;
            } else {
                uu5Var3.b0();
                z8 = z5;
                z9 = z6;
            }
            f0dVarW = uu5Var3.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: ui6
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        sj6.e(str, z4, z8, z9, et5Var, (uu5) obj, nal.K(i | 1), i2);
                        return woi.a;
                    }
                };
            }
        }
        i3 |= 3072;
        z6 = z3;
        if ((i & 24576) == 0) {
            et5Var2 = et5Var;
            if (uu5Var3.i(et5Var2)) {
                i9 = 16384;
            } else {
                i9 = 8192;
            }
            i3 |= i9;
        } else {
            et5Var2 = et5Var;
        }
        i8 = i3;
        if ((i8 & 9363) != 9362) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (uu5Var3.Y(i8 & 1, z7)) {
            if (i10 != 0) {
                z4 = false;
            }
            if (i4 != 0) {
                z10 = true;
            } else {
                z10 = z5;
            }
            if (i6 != 0) {
                z11 = false;
            } else {
                z11 = z6;
            }
            zk4Var = sl8.a;
            j = ((pl8) uu5Var3.k(zk4Var)).a.s;
            if (!z10) {
                uu5Var3.i0(1937243813);
                uu5Var3.r(false);
                jC = wl2.c(0.38f, j);
            } else if (z4) {
                uu5Var3.i0(1937245826);
                jC = ((hc2) uu5Var3.k(p6h.g)).k;
                uu5Var3.r(false);
            } else {
                uu5Var3.i0(1937247707);
                jC = ((pl8) uu5Var3.k(zk4Var)).a.q;
                uu5Var3.r(false);
            }
            j2 = jC;
            pr9Var = pr9.q;
            boolean z116 = z4;
            boolean z117 = z10;
            sr9 sr9VarG7 = leg.G0(m26.m(pr9Var, et5Var2, z4, z10, uu5Var, 0), 12.0f, 8.0f);
            xhd xhdVarA8 = uhd.a(jn4.a, xe8.E, uu5Var, 48);
            int iHashCode8 = Long.hashCode(uu5Var.U);
            scb scbVarM8 = uu5Var.m();
            sr9 sr9VarF7 = v7h.f0(uu5Var, sr9VarG7);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, xhdVarA8);
            tl8.P(akd.x, uu5Var, scbVarM8);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode8));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF7);
            if (z11) {
                uu5Var.i0(-2053900006);
                j3 = j2;
                uu5Var2 = uu5Var;
                rs6.a(ual.K(), null, ttf.p(pr9Var, 16.0f), j3, uu5Var2, 432, 0);
                ayc.k(uu5Var2, ttf.t(pr9Var, 6.0f));
                uu5Var2.r(false);
            } else {
                uu5Var2 = uu5Var;
                j3 = j2;
                uu5Var2.i0(-2053636692);
                uu5Var2.r(false);
            }
            long j11 = j3;
            r4h.b(str, ttf.v(pr9Var, 0.0f, 200.0f, 1), j11, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.m, uu5Var, (i8 & 14) | 48, 24960, 110584);
            uu5Var3 = uu5Var;
            ayc.k(uu5Var3, ttf.t(pr9Var, 4.0f));
            rs6.a(qt.A(), null, ttf.p(pr9Var, 18.0f), j11, uu5Var3, 48, 0);
            uu5Var3.r(true);
            z9 = z11;
            z4 = z116;
            z8 = z117;
        } else {
            uu5Var3.b0();
            z8 = z5;
            z9 = z6;
        }
        f0dVarW = uu5Var3.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: ui6
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    sj6.e(str, z4, z8, z9, et5Var, (uu5) obj, nal.K(i | 1), i2);
                    return woi.a;
                }
            };
        }
    }

    public static final void f(final tj6 tj6Var, final boolean z, final wv0 wv0Var, final na4 na4Var, final zb4 zb4Var, e84 e84Var, final jqf jqfVar, final jqf jqfVar2, final jqf jqfVar3, final mx6 mx6Var, final mx6 mx6Var2, final mx6 mx6Var3, final mx6 mx6Var4, final mx6 mx6Var5, final mx6 mx6Var6, final mx6 mx6Var7, final mx6 mx6Var8, final mx6 mx6Var9, final mx6 mx6Var10, final mx6 mx6Var11, final List list, final int i, final int i2, final boolean z2, final boolean z3, final boolean z4, final et5 et5Var, final et5 et5Var2, final et5 et5Var3, final et5 et5Var4, final et5 et5Var5, final et5 et5Var6, uu5 uu5Var, final int i3) {
        e84 e84Var2;
        String strM0;
        String str;
        String str2;
        mx6 mx6Var12;
        mx6 mx6Var13;
        Object next;
        String strQ;
        boolean z5;
        String strN0;
        uu5Var.k0(382149205);
        int i4 = i3 | (uu5Var.e(tj6Var.ordinal()) ? 4 : 2) | (uu5Var.h(z) ? 32 : 16) | (uu5Var.e(wv0Var.ordinal()) ? 256 : 128) | (uu5Var.e(na4Var.ordinal()) ? 2048 : 1024) | (uu5Var.e(zb4Var.ordinal()) ? 16384 : 8192) | (uu5Var.e(e84Var.ordinal()) ? 131072 : 65536) | (uu5Var.e(jqfVar.ordinal()) ? 1048576 : 524288) | (uu5Var.e(jqfVar2.ordinal()) ? 8388608 : 4194304) | (uu5Var.e(jqfVar3.ordinal()) ? 67108864 : 33554432) | (uu5Var.g(mx6Var) ? 536870912 : 268435456);
        int i5 = (uu5Var.g(mx6Var2) ? (char) 4 : (char) 2) | (uu5Var.g(mx6Var3) ? ' ' : (char) 16) | (uu5Var.g(mx6Var4) ? 256 : 128) | (uu5Var.g(mx6Var5) ? 2048 : 1024) | (uu5Var.g(mx6Var6) ? 16384 : 8192) | (uu5Var.g(mx6Var7) ? 131072 : 65536) | (uu5Var.g(mx6Var8) ? 1048576 : 524288) | (uu5Var.g(mx6Var9) ? 8388608 : 4194304) | (uu5Var.g(mx6Var10) ? 67108864 : 33554432) | (uu5Var.g(mx6Var11) ? 536870912 : 268435456);
        int i6 = (uu5Var.g(list) ? 4 : 2) | (uu5Var.e(i) ? 32 : 16) | (uu5Var.e(i2) ? 256 : 128) | (uu5Var.h(z2) ? 2048 : 1024) | (uu5Var.h(z3) ? 16384 : 8192) | (uu5Var.h(z4) ? 131072 : 65536) | (uu5Var.i(et5Var) ? 1048576 : 524288) | (uu5Var.i(et5Var2) ? 8388608 : 4194304) | (uu5Var.i(et5Var3) ? 67108864 : 33554432) | (uu5Var.i(et5Var4) ? 536870912 : 268435456);
        int i7 = (uu5Var.i(et5Var5) ? 4 : 2) | (uu5Var.i(et5Var6) ? 32 : 16);
        if (uu5Var.Y(i4 & 1, ((i4 & 306783379) == 306783378 && (i5 & 306783379) == 306783378 && (i6 & 306783379) == 306783378 && (i7 & 19) == 18) ? false : true)) {
            lqd lqdVarA0 = bf3.a0(uu5Var);
            boolean z6 = wv0Var == wv0.v;
            boolean z7 = tj6Var == tj6.q;
            boolean z8 = tj6Var == tj6.u;
            sr9 sr9VarH0 = leg.H0(bf3.c0(ttf.f(pr9.q, 1.0f), lqdVarA0, false), 16.0f, 0.0f, 2);
            xhd xhdVarA = uhd.a(new ee0(8.0f, true, new ds()), xe8.E, uu5Var, 54);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarH0);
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
            if (z8) {
                uu5Var.i0(-248323281);
                e84Var2 = e84Var;
                String strI0 = ick.i0(e84Var2, uu5Var);
                uu5Var.r(false);
                strM0 = strI0;
            } else {
                e84Var2 = e84Var;
                if (z7) {
                    uu5Var.i0(-248321105);
                    String strL0 = ick.l0(na4Var, uu5Var);
                    uu5Var.r(false);
                    strM0 = strL0;
                } else {
                    uu5Var.i0(-248319185);
                    strM0 = ick.m0(zb4Var, uu5Var);
                    uu5Var.r(false);
                }
            }
            e(strM0, false, false, true, et5Var, uu5Var, ((i6 >> 6) & 57344) | 3072, 6);
            if (z6) {
                uu5Var.i0(892188907);
                if (z8) {
                    uu5Var.i0(-248311729);
                    String strN1 = ick.n0(jqfVar3, uu5Var);
                    uu5Var.r(false);
                    strN0 = strN1;
                } else if (z7) {
                    uu5Var.i0(-248309201);
                    String strN2 = ick.n0(jqfVar, uu5Var);
                    uu5Var.r(false);
                    strN0 = strN2;
                } else {
                    uu5Var.i0(-248306929);
                    strN0 = ick.n0(jqfVar2, uu5Var);
                    uu5Var.r(false);
                }
                e(strN0, false, false, true, et5Var2, uu5Var, ((i6 >> 9) & 57344) | 3072, 6);
                uu5Var.r(false);
            } else {
                uu5Var.i0(892556009);
                uu5Var.r(false);
            }
            if (z2) {
                uu5Var.i0(892626286);
                mx6 mx6Var14 = z8 ? mx6Var3 : z7 ? mx6Var : mx6Var2;
                mx6 mx6Var15 = z8 ? mx6Var6 : z7 ? mx6Var4 : mx6Var5;
                String strD0 = ual.d0(R.string.filter_genres, uu5Var);
                if (((k0) mx6Var14).isEmpty()) {
                    z5 = true;
                } else {
                    String str3 = (String) ql2.K0(mx6Var14);
                    Iterator<E> it = mx6Var15.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!e77.i(((ha4) next).c(), dr4.Q(str3)));
                    ha4 ha4Var = (ha4) next;
                    if (ha4Var == null || (strQ = ha4Var.b()) == null) {
                        strQ = dr4.Q(str3);
                    }
                    if (dr4.L(str3)) {
                        strQ = "−".concat(strQ);
                    }
                    strD0 = strQ;
                    k0 k0Var = (k0) mx6Var14;
                    z5 = true;
                    if (k0Var.b() > 1) {
                        strD0 = strD0 + " +" + (k0Var.b() - 1);
                    }
                }
                str = " +";
                e(strD0, mx6Var14.isEmpty() ^ z5, !z, false, et5Var3, uu5Var, (i6 >> 12) & 57344, 8);
                uu5Var.r(false);
            } else {
                str = " +";
                uu5Var.i0(893728553);
                uu5Var.r(false);
            }
            if (!z3 || z7) {
                str2 = " ";
                uu5Var.i0(894838601);
                uu5Var.r(false);
            } else {
                uu5Var.i0(893814175);
                if (z8) {
                    mx6Var12 = mx6Var8;
                    mx6Var13 = mx6Var10;
                } else {
                    mx6Var12 = mx6Var7;
                    mx6Var13 = mx6Var9;
                }
                String strD1 = ual.d0(R.string.filter_networks, uu5Var);
                if (((k0) mx6Var12).isEmpty()) {
                    uu5Var.i0(894110101);
                } else {
                    uu5Var.i0(894179665);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : mx6Var13) {
                        if (mx6Var12.contains(Integer.valueOf(((oa4) obj).a()))) {
                            arrayList.add(obj);
                        }
                    }
                    List listQ1 = ql2.q1(arrayList, 2);
                    ArrayList arrayList2 = new ArrayList(rl2.t0(listQ1, 10));
                    Iterator it2 = listQ1.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(ick.p0(((oa4) it2.next()).b(), uu5Var));
                    }
                    String strR0 = ql2.R0(arrayList2, ", ", null, null, null, 62);
                    k0 k0Var2 = (k0) mx6Var12;
                    if (k0Var2.b() > 2) {
                        strR0 = strR0 + str + (k0Var2.b() - 2);
                    } else if (strR0.length() == 0) {
                        strR0 = k0Var2.b() + " " + strD1;
                    }
                    strD1 = strR0;
                }
                uu5Var.r(false);
                str2 = " ";
                e(strD1, !mx6Var12.isEmpty(), !z, false, et5Var4, uu5Var, (i6 >> 15) & 57344, 8);
                uu5Var.r(false);
            }
            if (mx6Var11.isEmpty()) {
                uu5Var.i0(895860361);
                uu5Var.r(false);
            } else {
                uu5Var.i0(895025252);
                String strD2 = ual.d0(R.string.filter_watch_providers, uu5Var);
                if (list.isEmpty()) {
                    uu5Var.i0(895156692);
                } else {
                    uu5Var.i0(895226163);
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj2 : mx6Var11) {
                        if (list.contains(Integer.valueOf(((ac4) obj2).a()))) {
                            arrayList3.add(obj2);
                        }
                    }
                    List listQ2 = ql2.q1(arrayList3, 2);
                    Object objT = uu5Var.T();
                    if (objT == a13.a) {
                        objT = new qz4((byte) 20);
                        uu5Var.t0(objT);
                    }
                    String strR1 = ql2.R0(listQ2, ", ", null, null, (gt5) objT, 30);
                    if (list.size() > 2) {
                        strD2 = strR1 + str + (list.size() - 2);
                    } else {
                        if (strR1.length() == 0) {
                            strR1 = list.size() + str2 + strD2;
                        }
                        strD2 = strR1;
                    }
                }
                uu5Var.r(false);
                e(strD2, !list.isEmpty(), !z, false, et5Var5, uu5Var, (i7 << 12) & 57344, 8);
                uu5Var.r(false);
            }
            if (z4) {
                uu5Var.i0(895908225);
                a(z7 ? i : i2, (i7 << 3) & 896, et5Var6, uu5Var, !z);
                uu5Var.r(false);
            } else {
                uu5Var.i0(896192681);
                uu5Var.r(false);
            }
            uu5Var.r(true);
        } else {
            e84Var2 = e84Var;
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            final e84 e84Var3 = e84Var2;
            f0dVarW.d = new ut5(z, wv0Var, na4Var, zb4Var, e84Var3, jqfVar, jqfVar2, jqfVar3, mx6Var, mx6Var2, mx6Var3, mx6Var4, mx6Var5, mx6Var6, mx6Var7, mx6Var8, mx6Var9, mx6Var10, mx6Var11, list, i, i2, z2, z3, z4, et5Var, et5Var2, et5Var3, et5Var4, et5Var5, et5Var6, i3) { // from class: qi6
                public final /* synthetic */ jqf A;
                public final /* synthetic */ mx6 B;
                public final /* synthetic */ mx6 C;
                public final /* synthetic */ mx6 D;
                public final /* synthetic */ mx6 E;
                public final /* synthetic */ mx6 F;
                public final /* synthetic */ mx6 G;
                public final /* synthetic */ mx6 H;
                public final /* synthetic */ mx6 I;
                public final /* synthetic */ mx6 J;
                public final /* synthetic */ mx6 K;
                public final /* synthetic */ mx6 L;
                public final /* synthetic */ List M;
                public final /* synthetic */ int N;
                public final /* synthetic */ int O;
                public final /* synthetic */ boolean P;
                public final /* synthetic */ boolean Q;
                public final /* synthetic */ boolean R;
                public final /* synthetic */ et5 S;
                public final /* synthetic */ et5 T;
                public final /* synthetic */ et5 U;
                public final /* synthetic */ et5 V;
                public final /* synthetic */ et5 W;
                public final /* synthetic */ et5 X;
                public final /* synthetic */ boolean t;
                public final /* synthetic */ wv0 u;
                public final /* synthetic */ na4 v;
                public final /* synthetic */ zb4 w;
                public final /* synthetic */ e84 x;
                public final /* synthetic */ jqf y;
                public final /* synthetic */ jqf z;

                @Override // defpackage.ut5
                public final Object p(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    int iK = nal.K(1);
                    sj6.f(this.q, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, this.I, this.J, this.K, this.L, this.M, this.N, this.O, this.P, this.Q, this.R, this.S, this.T, this.U, this.V, this.W, this.X, (uu5) obj3, iK);
                    return woi.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:347:0x094b A[PHI: r4
      0x094b: PHI (r4v54 java.lang.Object) = (r4v53 java.lang.Object), (r4v63 java.lang.Object), (r4v72 java.lang.Object) binds: [B:346:0x0949, B:339:0x0922, B:332:0x08fb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:351:0x0960  */
    /* JADX WARN: Code duplicated, block: B:581:0x1224  */
    /* JADX WARN: Code duplicated, block: B:582:0x123f  */
    /* JADX WARN: Code duplicated, block: B:584:0x1253  */
    /* JADX WARN: Code duplicated, block: B:587:0x1286  */
    /* JADX WARN: Code duplicated, block: B:588:0x128d  */
    /* JADX WARN: Code duplicated, block: B:591:0x12ad  */
    /* JADX WARN: Code duplicated, block: B:598:0x12dd  */
    /* JADX WARN: Code duplicated, block: B:602:0x1321  */
    /* JADX WARN: Code duplicated, block: B:604:0x1331  */
    /* JADX WARN: Code duplicated, block: B:606:0x1345  */
    /* JADX WARN: Code duplicated, block: B:609:0x1375  */
    /* JADX WARN: Code duplicated, block: B:611:0x137e  */
    /* JADX WARN: Code duplicated, block: B:614:0x1393  */
    /* JADX WARN: Code duplicated, block: B:616:0x13a8  */
    /* JADX WARN: Code duplicated, block: B:619:0x13b7  */
    /* JADX WARN: Code duplicated, block: B:626:0x13e9  */
    /* JADX WARN: Code duplicated, block: B:630:0x1446  */
    /* JADX WARN: Code duplicated, block: B:632:0x1458 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:634:0x145c  */
    /* JADX WARN: Code duplicated, block: B:637:0x1479 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:638:0x147b  */
    /* JADX WARN: Code duplicated, block: B:641:0x1491 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:642:0x1493  */
    /* JADX WARN: Code duplicated, block: B:644:0x14a6  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void g(dwg dwgVar, ooe ooeVar, ooe ooeVar2, gt5 gt5Var, gt5 gt5Var2, gt5 gt5Var3, gt5 gt5Var4, uu5 uu5Var, final int i, final int i2) {
        dwg dwgVar2;
        int i3;
        ooe ooeVar3;
        int i4;
        ooe ooeVar4;
        int i5;
        gt5 gt5Var5;
        int i6;
        gt5 gt5Var6;
        int i7;
        final gt5 gt5Var7;
        final dwg dwgVar3;
        final gt5 gt5Var8;
        final ooe ooeVar5;
        final gt5 gt5Var9;
        final ooe ooeVar6;
        final gt5 gt5Var10;
        gt5 gt5Var11;
        final gt5 gt5Var12;
        final gt5 gt5Var13;
        gt5 gt5Var14;
        ooe ooeVar7;
        Object obj;
        Object obj2;
        qx3 qx3Var;
        rk6 rk6Var;
        List list;
        gt5 gt5Var15;
        gt5 gt5Var16;
        ja3 ja3Var;
        Object obj3;
        ooe ooeVar8;
        e4a e4aVar;
        ml7 ml7Var;
        ml7 ml7Var2;
        Object obj4;
        Object obj5;
        ml7 ml7Var3;
        ml7 ml7Var4;
        ml7 ml7Var5;
        ml7 ml7Var6;
        List list2;
        qx3 qx3Var2;
        ooe ooeVar9;
        yj2 yj2Var;
        byte b;
        Object obj6;
        ml7 ml7Var7;
        Object obj7;
        Object obj8;
        boolean z;
        Object obj9;
        final zz zzVar;
        Object obj10;
        int i8;
        Object obj11;
        mx6 mx6Var;
        boolean z2;
        byte b2;
        mx6 mx6Var2;
        rc5 rc5Var;
        Object obj12;
        uu5 uu5Var2;
        final qh9 qh9VarJ;
        zs6 zs6Var;
        zs6 zs6Var2;
        zs6 zs6Var3;
        Object objT;
        Object obj13;
        String str;
        Integer numH0;
        et5 et5Var;
        qnc qncVar;
        zs6 zs6Var4;
        zs6 zs6Var5;
        fj3 fj3Var;
        Object obj14;
        rk6 rk6Var2;
        uu5 uu5Var3;
        final qh9 qh9VarK;
        Object objT2;
        Object obj15;
        Object obj16;
        String str2;
        Integer numH1;
        String str3;
        Integer numH2;
        final rk6 rk6Var3;
        et5 et5Var2;
        Object obj17;
        rk6 rk6Var4;
        uu5 uu5Var4;
        et5 et5Var3;
        boolean zG;
        byte b3;
        Object obj18;
        rk6 rk6Var5;
        boolean zI;
        Object obj19;
        boolean zI2;
        Object obj20;
        uu5Var.k0(-508093598);
        int i9 = i2 & 1;
        if (i9 != 0) {
            i3 = i | 6;
            dwgVar2 = dwgVar;
        } else {
            dwgVar2 = dwgVar;
            i3 = i | (uu5Var.i(dwgVar2) ? 4 : 2);
        }
        int i10 = i2 & 2;
        if (i10 != 0) {
            i4 = i3 | 48;
            ooeVar3 = ooeVar;
        } else {
            ooeVar3 = ooeVar;
            i4 = i3 | (uu5Var.g(ooeVar3) ? 32 : 16);
        }
        int i11 = i2 & 4;
        if (i11 != 0) {
            i5 = i4 | 384;
            ooeVar4 = ooeVar2;
        } else {
            ooeVar4 = ooeVar2;
            i5 = i4 | (uu5Var.g(ooeVar4) ? 256 : 128);
        }
        int i12 = i2 & 8;
        if (i12 != 0) {
            i6 = i5 | 3072;
            gt5Var5 = gt5Var;
        } else {
            gt5Var5 = gt5Var;
            i6 = i5 | (uu5Var.i(gt5Var5) ? 2048 : 1024);
        }
        int i13 = i2 & 16;
        int i14 = i13 != 0 ? i6 | 24576 : i6 | (uu5Var.i(gt5Var2) ? 16384 : 8192);
        int i15 = i2 & 32;
        int i16 = i15 != 0 ? i14 | 196608 : i14 | (uu5Var.i(gt5Var3) ? 131072 : 65536);
        int i17 = i2 & 64;
        if (i17 != 0) {
            i7 = i16 | 1572864;
            gt5Var6 = gt5Var4;
        } else {
            gt5Var6 = gt5Var4;
            i7 = i16 | (uu5Var.i(gt5Var6) ? 1048576 : 524288);
        }
        if (uu5Var.Y(i7 & 1, (i7 & 599187) != 599186)) {
            dwg dwgVar4 = i9 != 0 ? null : dwgVar2;
            if (i10 != 0) {
                ooeVar3 = null;
            }
            if (i11 != 0) {
                ooeVar4 = null;
            }
            byte b4 = 19;
            Object obj21 = a13.a;
            if (i12 != 0) {
                Object objT3 = uu5Var.T();
                Object obj22 = objT3;
                if (objT3 == obj21) {
                    Object qz4Var = new qz4(b4);
                    uu5Var.t0(qz4Var);
                    obj22 = qz4Var;
                }
                gt5Var11 = (gt5) obj22;
            } else {
                gt5Var11 = gt5Var5;
            }
            byte b5 = 21;
            if (i13 != 0) {
                Object objT4 = uu5Var.T();
                Object obj23 = objT4;
                if (objT4 == obj21) {
                    Object qz4Var2 = new qz4(b5);
                    uu5Var.t0(qz4Var2);
                    obj23 = qz4Var2;
                }
                gt5Var12 = (gt5) obj23;
            } else {
                gt5Var12 = gt5Var2;
            }
            byte b6 = 22;
            if (i15 != 0) {
                Object objT5 = uu5Var.T();
                Object obj24 = objT5;
                if (objT5 == obj21) {
                    Object qz4Var3 = new qz4(b6);
                    uu5Var.t0(qz4Var3);
                    obj24 = qz4Var3;
                }
                gt5Var13 = (gt5) obj24;
            } else {
                gt5Var13 = gt5Var3;
            }
            byte b7 = 23;
            if (i17 != 0) {
                Object objT6 = uu5Var.T();
                Object obj25 = objT6;
                if (objT6 == obj21) {
                    Object qz4Var4 = new qz4(b7);
                    uu5Var.t0(qz4Var4);
                    obj25 = qz4Var4;
                }
                gt5Var6 = (gt5) obj25;
            }
            final gt5 gt5Var17 = gt5Var6;
            wzi wziVarA = zl9.a(uu5Var);
            egc egcVar = zl9.a;
            rk6 rk6Var6 = (rk6) d26.R(r1d.a(rk6.class), wziVarA, null, (szi) uu5Var.k(egcVar), v76.I(wziVarA), uu5Var);
            wzi wziVarA2 = zl9.a(uu5Var);
            qnc qncVar2 = (qnc) d26.R(r1d.a(qnc.class), wziVarA2, null, (szi) uu5Var.k(egcVar), v76.I(wziVarA2), uu5Var);
            wzi wziVarA3 = zl9.a(uu5Var);
            fj3 fj3Var2 = (fj3) d26.R(r1d.a(fj3.class), wziVarA3, null, (szi) uu5Var.k(egcVar), v76.I(wziVarA3), uu5Var);
            e4a e4aVarB = zsk.B(rk6Var6.v, uu5Var);
            Object objT7 = uu5Var.T();
            Object objF = objT7;
            if (objT7 == obj21) {
                objF = cg5.f(uu5Var);
            }
            cyf cyfVar = (cyf) objF;
            Object objT8 = uu5Var.T();
            Object objG = objT8;
            if (objT8 == obj21) {
                objG = tb2.g(uu5Var);
            }
            final ea6 ea6Var = (ea6) objG;
            boolean zA = m(zsk.B((l5g) ((ns7) uu5Var.k(ua8.a)).h().k.getValue(), uu5Var)).a(ds7.w);
            boolean zE = uu5Var.e(h(e4aVarB).t.ordinal()) | uu5Var.g(h(e4aVarB).A) | uu5Var.h(h(e4aVarB).B);
            Object objT9 = uu5Var.T();
            tj6 tj6Var = tj6.q;
            tj6 tj6Var2 = tj6.u;
            if (zE || objT9 == obj21) {
                pw7 pw7VarW = bn1.w();
                Iterator<E> it = h(e4aVarB).A.iterator();
                while (it.hasNext()) {
                    gt5 gt5Var18 = gt5Var11;
                    int iOrdinal = ((x73) it.next()).ordinal();
                    ooe ooeVar10 = ooeVar3;
                    if (iOrdinal == 0) {
                        pw7VarW.add(tj6Var);
                    } else if (iOrdinal == 1) {
                        pw7VarW.add(tj6.t);
                    } else {
                        if (iOrdinal != 2) {
                            qp3.c();
                            return;
                        }
                        pw7VarW.add(tj6Var2);
                    }
                    gt5Var11 = gt5Var18;
                    ooeVar3 = ooeVar10;
                }
                gt5Var14 = gt5Var11;
                ooeVar7 = ooeVar3;
                if (h(e4aVarB).B) {
                    pw7VarW.add(tj6.v);
                }
                Object objN = bn1.n(pw7VarW);
                uu5Var.t0(objN);
                obj = objN;
            } else {
                gt5Var14 = gt5Var11;
                ooeVar7 = ooeVar3;
                obj = objT9;
            }
            List list3 = (List) obj;
            dwg dwgVar5 = (dwgVar4 == null || e77.i(dwgVar4, rk6Var6.w)) ? null : dwgVar4;
            uu5Var.f0(1348382764, Boolean.valueOf(h(e4aVarB).s));
            Integer numT = t(dwgVar5 != null ? dwgVar5.a : null, list3);
            int iIntValue = numT != null ? numT.intValue() : zsk.u(h(e4aVarB).r, 0, zsk.q(list3.size() - 1, 0));
            boolean zI3 = uu5Var.i(list3);
            Object objT10 = uu5Var.T();
            Object obj26 = objT10;
            if (zI3 || objT10 == obj21) {
                Object h76Var = new h76(list3, (byte) 1);
                uu5Var.t0(h76Var);
                obj26 = h76Var;
            }
            qx3 qx3VarB = w2b.b(iIntValue, (et5) obj26, uu5Var, 0, 2);
            uu5Var.t();
            boolean zI4 = uu5Var.i(list3) | uu5Var.g(qx3VarB) | uu5Var.g(e4aVarB);
            Object objT11 = uu5Var.T();
            byte b8 = 5;
            Object obj27 = objT11;
            if (zI4 || objT11 == obj21) {
                Object ma0Var = new ma0(list3, qx3VarB, e4aVarB, b8);
                uu5Var.t0(ma0Var);
                obj27 = ma0Var;
            }
            bv3.d((et5) obj27, uu5Var, 0);
            if (h(e4aVarB).s) {
                uu5Var.i0(-1148831456);
                boolean zI5 = uu5Var.i(rk6Var6) | uu5Var.i(dwgVar4);
                Object objT12 = uu5Var.T();
                Object obj28 = objT12;
                if (zI5 || objT12 == obj21) {
                    Object ttVar = new tt(rk6Var6, dwgVar4, (byte) 19);
                    uu5Var.t0(ttVar);
                    obj28 = ttVar;
                }
                jn4.p((et5) obj28, uu5Var);
                uu5Var.v();
            } else {
                uu5Var.i0(-1148769952);
                uu5Var.v();
            }
            Integer numValueOf = Integer.valueOf(list3.size());
            boolean zG2 = uu5Var.g(qx3VarB) | uu5Var.i(list3);
            Object objT13 = uu5Var.T();
            byte b9 = 10;
            if (zG2 || objT13 == obj21) {
                Object vtVar = new vt(b9, (ja3) null, qx3VarB, list3);
                uu5Var.t0(vtVar);
                obj2 = vtVar;
            } else {
                obj2 = objT13;
            }
            jn4.h((ut5) obj2, uu5Var, numValueOf);
            Object objT14 = uu5Var.T();
            Object obj29 = objT14;
            if (objT14 == obj21) {
                Object objB = jn4.B(uu5Var);
                uu5Var.t0(objB);
                obj29 = objB;
            }
            final hc3 hc3Var = (hc3) obj29;
            int i18 = i7 & 7168;
            boolean zG3 = uu5Var.g(qx3VarB) | uu5Var.i(rk6Var6) | uu5Var.i(list3) | (i18 == 2048);
            Object objT15 = uu5Var.T();
            if (zG3 || objT15 == obj21) {
                gt5 gt5Var19 = gt5Var14;
                objT15 = new ub2(qx3VarB, rk6Var6, list3, gt5Var19, null, (byte) 3);
                qx3Var = qx3VarB;
                rk6Var = rk6Var6;
                list = list3;
                gt5Var15 = gt5Var19;
                uu5Var.t0(objT15);
            } else {
                rk6Var = rk6Var6;
                list = list3;
                qx3Var = qx3VarB;
                gt5Var15 = gt5Var14;
            }
            jn4.i(qx3Var, list, (ut5) objT15, uu5Var);
            boolean zI6 = uu5Var.i(list) | uu5Var.g(qx3Var) | (i18 == 2048);
            Object objT16 = uu5Var.T();
            if (zI6 || objT16 == obj21) {
                gt5 gt5Var20 = gt5Var15;
                Object oy0Var = new oy0((Object) list, (Object) qx3Var, (Object) gt5Var20, (ja3) null, (byte) 14);
                gt5Var16 = gt5Var20;
                ja3Var = null;
                uu5Var.t0(oy0Var);
                obj3 = oy0Var;
            } else {
                gt5Var16 = gt5Var15;
                ja3Var = null;
                obj3 = objT16;
            }
            jn4.i(qx3Var, list, (ut5) obj3, uu5Var);
            boolean zI7 = uu5Var.i(dwgVar5) | uu5Var.i(list) | uu5Var.g(qx3Var);
            Object objT17 = uu5Var.T();
            if (zI7 || objT17 == obj21) {
                objT17 = new oy0((Object) dwgVar5, (Object) list, (Object) qx3Var, ja3Var, (byte) 12);
                uu5Var.t0(objT17);
            }
            jn4.h((ut5) objT17, uu5Var, dwgVar4);
            boolean zI8 = ((i7 & 896) == 256) | uu5Var.i(list) | uu5Var.g(qx3Var);
            Object objT18 = uu5Var.T();
            if (zI8 || objT18 == obj21) {
                ooe ooeVar11 = ooeVar4;
                objT18 = new oy0((Object) ooeVar11, (Object) list, (Object) qx3Var, ja3Var, (byte) 13);
                ooeVar8 = ooeVar11;
                uu5Var.t0(objT18);
            } else {
                ooeVar8 = ooeVar4;
            }
            jn4.j(ooeVar8, list, qx3Var, (ut5) objT18, uu5Var);
            Object[] objArr = new Object[0];
            pq6 pq6Var = ml7.u;
            Object objT19 = uu5Var.T();
            Object obj30 = objT19;
            if (objT19 == obj21) {
                Object my5Var = new my5((byte) 12);
                uu5Var.t0(my5Var);
                obj30 = my5Var;
            }
            ml7 ml7Var8 = (ml7) bf3.Y(objArr, pq6Var, (et5) obj30, uu5Var, 384);
            Object[] objArr2 = new Object[0];
            Object objT20 = uu5Var.T();
            ooe ooeVar12 = ooeVar8;
            Object obj31 = objT20;
            if (objT20 == obj21) {
                Object my5Var2 = new my5((byte) 13);
                uu5Var.t0(my5Var2);
                obj31 = my5Var2;
            }
            ml7 ml7Var9 = (ml7) bf3.Y(objArr2, pq6Var, (et5) obj31, uu5Var, 384);
            Object[] objArr3 = new Object[0];
            Object objT21 = uu5Var.T();
            dwg dwgVar6 = dwgVar4;
            Object obj32 = objT21;
            if (objT21 == obj21) {
                Object my5Var3 = new my5((byte) 14);
                uu5Var.t0(my5Var3);
                obj32 = my5Var3;
            }
            ml7 ml7Var10 = (ml7) bf3.Y(objArr3, pq6Var, (et5) obj32, uu5Var, 384);
            Object[] objArr4 = new Object[0];
            Object objT22 = uu5Var.T();
            Object obj33 = objT22;
            if (objT22 == obj21) {
                Object my5Var4 = new my5((byte) 10);
                uu5Var.t0(my5Var4);
                obj33 = my5Var4;
            }
            ml7 ml7Var11 = (ml7) bf3.Y(objArr4, pq6Var, (et5) obj33, uu5Var, 384);
            Object[] objArr5 = new Object[0];
            Object objT23 = uu5Var.T();
            Object obj34 = objT23;
            if (objT23 == obj21) {
                Object my5Var5 = new my5((byte) 11);
                uu5Var.t0(my5Var5);
                obj34 = my5Var5;
            }
            c4b c4bVar = (c4b) bf3.W(objArr5, (et5) obj34, uu5Var, 48);
            Integer numValueOf2 = Integer.valueOf(h(e4aVarB).r0);
            boolean zG4 = uu5Var.g(e4aVarB) | uu5Var.g(c4bVar) | uu5Var.g(ml7Var8) | uu5Var.g(ml7Var9) | uu5Var.g(ml7Var10) | uu5Var.g(ml7Var11);
            Object objT24 = uu5Var.T();
            if (zG4 || objT24 == obj21) {
                objT24 = new pj6(e4aVarB, c4bVar, ml7Var8, ml7Var9, ml7Var10, ml7Var11, null);
                e4aVar = e4aVarB;
                ml7Var = ml7Var8;
                ml7Var2 = ml7Var11;
                uu5Var.t0(objT24);
            } else {
                ml7Var2 = ml7Var11;
                ml7Var = ml7Var8;
                e4aVar = e4aVarB;
            }
            jn4.h((ut5) objT24, uu5Var, numValueOf2);
            float fC = v8k.c(uu5Var);
            boolean zD = uu5Var.d(fC);
            Object objT25 = uu5Var.T();
            Object obj35 = objT25;
            if (zD || objT25 == obj21) {
                Object objValueOf = Integer.valueOf(v8k.b(fC, 130.0f, 3));
                uu5Var.t0(objValueOf);
                obj35 = objValueOf;
            }
            final int iIntValue2 = ((Number) obj35).intValue();
            boolean zD2 = uu5Var.d(fC);
            Object objT26 = uu5Var.T();
            if (zD2 || objT26 == obj21) {
                Object objValueOf2 = Integer.valueOf(v8k.b(fC, 160.0f, 2));
                uu5Var.t0(objValueOf2);
                obj4 = objValueOf2;
            } else {
                obj4 = objT26;
            }
            final int iIntValue3 = ((Number) obj4).intValue();
            yj2 yj2VarX = ual.X(92.0f, uu5Var);
            w04 w04Var = (w04) uu5Var.k(x13.e);
            WeakHashMap weakHashMap = mak.w;
            float fD = nal.c(e9e.j(uu5Var).f, uu5Var).d();
            Object objT27 = uu5Var.T();
            Object obj36 = objT27;
            if (objT27 == obj21) {
                Object b4bVar = new b4b(0.0f);
                uu5Var.t0(b4bVar);
                obj36 = b4bVar;
            }
            b4b b4bVar2 = (b4b) obj36;
            Object objT28 = uu5Var.T();
            Object obj37 = objT28;
            if (objT28 == obj21) {
                Object objB2 = tl8.B(Boolean.FALSE);
                uu5Var.t0(objB2);
                obj37 = objB2;
            }
            e4a e4aVar2 = (e4a) obj37;
            float fH = ((Boolean) e4aVar2.getValue()).booleanValue() ? b4bVar2.h() : yj2VarX.b();
            final rk6 rk6Var7 = rk6Var;
            byte b10 = 4;
            x3g x3gVarE0 = ayc.e0(1.0f, 400.0f, null, 4);
            Object objT29 = uu5Var.T();
            Object obj38 = objT29;
            if (objT29 == obj21) {
                Object qe2Var = new qe2(e4aVar2, b10);
                uu5Var.t0(qe2Var);
                obj38 = qe2Var;
            }
            zz zzVarB = b00.b(fH, x3gVarE0, "headerSnap", (gt5) obj38, uu5Var, 27648, 4);
            Float fValueOf = Float.valueOf(((Number) zzVarB.getValue()).floatValue());
            Object value = e4aVar2.getValue();
            boolean zG5 = uu5Var.g(yj2VarX) | uu5Var.g(zzVarB);
            Object objT30 = uu5Var.T();
            if (zG5 || objT30 == obj21) {
                Object dc1Var = new dc1(e4aVar2, yj2VarX, zzVarB, (ja3) null);
                uu5Var.t0(dc1Var);
                obj5 = dc1Var;
            } else {
                obj5 = objT30;
            }
            jn4.i(fValueOf, value, (ut5) obj5, uu5Var);
            boolean zI9 = uu5Var.i(list) | uu5Var.g(qx3Var) | uu5Var.g(ml7Var) | uu5Var.g(ml7Var9) | uu5Var.g(ml7Var10) | uu5Var.g(ml7Var2);
            Object objT31 = uu5Var.T();
            if (zI9 || objT31 == obj21) {
                ml7Var3 = ml7Var;
                ml7Var4 = ml7Var2;
                List list4 = list;
                qx3 qx3Var3 = qx3Var;
                ml7Var5 = ml7Var10;
                ml7Var6 = ml7Var9;
                objT31 = new dj6(list4, qx3Var3, ml7Var3, ml7Var6, ml7Var5, ml7Var4, (byte) 0);
                list2 = list4;
                qx3Var2 = qx3Var3;
                uu5Var.t0(objT31);
            } else {
                ml7Var3 = ml7Var;
                ml7Var4 = ml7Var2;
                list2 = list;
                qx3Var2 = qx3Var;
                ml7Var5 = ml7Var10;
                ml7Var6 = ml7Var9;
            }
            e4a e4aVarN = tl8.N((et5) objT31, uu5Var);
            boolean zG6 = ((i7 & 112) == 32) | uu5Var.g(e4aVarN) | uu5Var.g(yj2VarX);
            Object objT32 = uu5Var.T();
            if (zG6 || objT32 == obj21) {
                ooe ooeVar13 = ooeVar7;
                objT32 = new a60(ooeVar13, e4aVarN, e4aVar2, yj2VarX, null);
                ooeVar9 = ooeVar13;
                yj2Var = yj2VarX;
                uu5Var.t0(objT32);
            } else {
                yj2Var = yj2VarX;
                ooeVar9 = ooeVar7;
            }
            int i19 = i7 >> 3;
            jn4.h((ut5) objT32, uu5Var, ooeVar9);
            ak2 ak2VarW = ual.W(yj2Var, e4aVar2, b4bVar2, uu5Var);
            Object[] objArr6 = new Object[0];
            final e4a e4aVar3 = e4aVar;
            boolean zG7 = uu5Var.g(e4aVar3);
            Object objT33 = uu5Var.T();
            Object obj39 = objT33;
            if (zG7 || objT33 == obj21) {
                Object sl1Var = new sl1(e4aVar3, (byte) 24);
                uu5Var.t0(sl1Var);
                obj39 = sl1Var;
            }
            et5 et5Var4 = (et5) obj39;
            boolean zI10 = uu5Var.i(rk6Var7);
            Object objT34 = uu5Var.T();
            byte b11 = 6;
            Object obj40 = objT34;
            if (zI10 || objT34 == obj21) {
                Object ni6Var = new ni6(rk6Var7, b11);
                uu5Var.t0(ni6Var);
                obj40 = ni6Var;
            }
            final qx3 qx3Var4 = qx3Var2;
            final ml7 ml7Var12 = ml7Var3;
            ooe ooeVar14 = ooeVar9;
            v76.f(ml7Var12, 12, objArr6, et5Var4, (et5) obj40, uu5Var, 48, 0);
            Object[] objArr7 = new Object[0];
            boolean zG8 = uu5Var.g(e4aVar3);
            Object objT35 = uu5Var.T();
            Object obj41 = objT35;
            if (zG8 || objT35 == obj21) {
                Object sl1Var2 = new sl1(e4aVar3, (byte) 25);
                uu5Var.t0(sl1Var2);
                obj41 = sl1Var2;
            }
            et5 et5Var5 = (et5) obj41;
            boolean zI11 = uu5Var.i(rk6Var7);
            Object objT36 = uu5Var.T();
            byte b12 = 15;
            Object obj42 = objT36;
            if (zI11 || objT36 == obj21) {
                Object ni6Var2 = new ni6(rk6Var7, b12);
                uu5Var.t0(ni6Var2);
                obj42 = ni6Var2;
            }
            v76.f(ml7Var6, 12, objArr7, et5Var5, (et5) obj42, uu5Var, 48, 0);
            Object[] objArr8 = new Object[0];
            boolean zG9 = uu5Var.g(e4aVar3);
            Object objT37 = uu5Var.T();
            Object obj43 = objT37;
            if (zG9 || objT37 == obj21) {
                Object sl1Var3 = new sl1(e4aVar3, (byte) 26);
                uu5Var.t0(sl1Var3);
                obj43 = sl1Var3;
            }
            et5 et5Var6 = (et5) obj43;
            boolean zI12 = uu5Var.i(rk6Var7);
            Object objT38 = uu5Var.T();
            if (zI12 || objT38 == obj21) {
                b = 0;
                Object ni6Var3 = new ni6(rk6Var7, b);
                uu5Var.t0(ni6Var3);
                obj6 = ni6Var3;
            } else {
                b = 0;
                obj6 = objT38;
            }
            v76.f(ml7Var5, 12, objArr8, et5Var6, (et5) obj6, uu5Var, 48, 0);
            Object[] objArr9 = new Object[b];
            boolean zG10 = uu5Var.g(e4aVar3);
            Object objT39 = uu5Var.T();
            Object obj44 = objT39;
            if (zG10 || objT39 == obj21) {
                Object sl1Var4 = new sl1(e4aVar3, b11);
                uu5Var.t0(sl1Var4);
                obj44 = sl1Var4;
            }
            et5 et5Var7 = (et5) obj44;
            boolean zI13 = uu5Var.i(rk6Var7);
            Object objT40 = uu5Var.T();
            Object obj45 = objT40;
            if (zI13 || objT40 == obj21) {
                Object ni6Var4 = new ni6(rk6Var7, (byte) 1);
                uu5Var.t0(ni6Var4);
                obj45 = ni6Var4;
            }
            v76.f(ml7Var4, 12, objArr9, et5Var7, (et5) obj45, uu5Var, 48, 0);
            final float f = ((cf4) zsk.r(cf4.a(w04Var.k0(yj2Var.b()) + fD + a + 0.0f + 0.0f), cf4.a(0.0f))).q;
            tj6 tj6Var3 = (tj6) ql2.N0(qx3Var4.k(), list2);
            int i20 = tj6Var3 == null ? -1 : rj6.a[tj6Var3.ordinal()];
            if (i20 == -1) {
                ml7Var7 = ml7Var4;
            } else if (i20 == 1) {
                ml7Var7 = ml7Var12;
            } else if (i20 == 2) {
                ml7Var7 = ml7Var6;
            } else if (i20 != 3) {
                if (i20 != 4) {
                    qp3.c();
                    return;
                }
                ml7Var7 = ml7Var4;
            } else {
                ml7Var7 = ml7Var5;
            }
            boolean zG11 = uu5Var.g(ml7Var7);
            Object objT41 = uu5Var.T();
            Object obj46 = objT41;
            if (zG11 || objT41 == obj21) {
                Object objA = gzf.a(new wi6(ml7Var7, (byte) 0));
                uu5Var.t0(objA);
                obj46 = objA;
            }
            d5g d5gVar = (d5g) obj46;
            boolean zG12 = uu5Var.g((Integer) d5gVar.getValue()) | uu5Var.e(qx3Var4.k());
            Object objT42 = uu5Var.T();
            if (zG12 || objT42 == obj21) {
                Integer num = (Integer) d5gVar.getValue();
                if (num != null) {
                    int iIntValue4 = num.intValue();
                    tj6 tj6Var4 = (tj6) ql2.N0(qx3Var4.k(), list2);
                    int i21 = tj6Var4 == null ? -1 : rj6.a[tj6Var4.ordinal()];
                    if (i21 == 1) {
                        qh9 qh9Var = (qh9) ql2.N0(iIntValue4, h(e4aVar3).a.a);
                        if (qh9Var == null || (obj8 = qh9Var.g) == null) {
                            qh9 qh9Var2 = (qh9) ql2.N0(iIntValue4, h(e4aVar3).a.a);
                            if (qh9Var2 != null) {
                                obj7 = qh9Var2.f;
                            } else {
                                obj7 = null;
                            }
                        } else {
                            obj7 = obj8;
                        }
                    } else if (i21 == 2) {
                        qh9 qh9Var3 = (qh9) ql2.N0(iIntValue4, h(e4aVar3).b.a);
                        if (qh9Var3 == null || (obj8 = qh9Var3.g) == null) {
                            qh9 qh9Var4 = (qh9) ql2.N0(iIntValue4, h(e4aVar3).b.a);
                            if (qh9Var4 != null) {
                                obj7 = qh9Var4.f;
                            } else {
                                obj7 = null;
                            }
                        } else {
                            obj7 = obj8;
                        }
                    } else if (i21 != 3) {
                        obj7 = null;
                    } else {
                        qh9 qh9Var5 = (qh9) ql2.N0(iIntValue4, h(e4aVar3).c.a);
                        if (qh9Var5 == null || (obj8 = qh9Var5.g) == null) {
                            qh9 qh9Var6 = (qh9) ql2.N0(iIntValue4, h(e4aVar3).c.a);
                            if (qh9Var6 != null) {
                                obj7 = qh9Var6.f;
                            } else {
                                obj7 = null;
                            }
                        } else {
                            obj7 = obj8;
                        }
                    }
                } else {
                    obj7 = null;
                }
                uu5Var.t0(obj7);
                objT42 = obj7;
            }
            String str4 = (String) objT42;
            Integer num2 = (Integer) d5gVar.getValue();
            e4a e4aVarD = nn2.d(num2 != null ? num2.intValue() : 0, uu5Var, str4);
            long j = ((wl2) ((k3b) e4aVarD.getValue()).q).a;
            long j2 = ((wl2) ((k3b) e4aVarD.getValue()).t).a;
            final zz zzVarA = lsf.a(j, ayc.o0(500, 0, null, 6), "gradientTop", uu5Var, 432, 8);
            final zz zzVarA2 = lsf.a(j2, ayc.o0(500, 0, null, 6), "gradientBottom", uu5Var, 432, 8);
            Object objT43 = uu5Var.T();
            Object obj47 = objT43;
            if (objT43 == obj21) {
                Object objB3 = tl8.B(null);
                uu5Var.t0(objB3);
                obj47 = objB3;
            }
            final e4a e4aVar4 = (e4a) obj47;
            Object objT44 = uu5Var.T();
            Object obj48 = objT44;
            if (objT44 == obj21) {
                Object objB4 = tl8.B(null);
                uu5Var.t0(objB4);
                obj48 = objB4;
            }
            final e4a e4aVar5 = (e4a) obj48;
            Object objT45 = uu5Var.T();
            Object obj49 = objT45;
            if (objT45 == obj21) {
                Object objB5 = tl8.B(null);
                uu5Var.t0(objB5);
                obj49 = objB5;
            }
            final e4a e4aVar6 = (e4a) obj49;
            pg pgVar = new pg((byte) 2);
            boolean zI14 = uu5Var.i(rk6Var7);
            Object objT46 = uu5Var.T();
            if (zI14 || objT46 == obj21) {
                z = false;
                final boolean z3 = false ? 1 : 0;
                Object obj50 = new gt5() { // from class: xi6
                    @Override // defpackage.gt5
                    public final Object j(Object obj51) {
                        byte b13 = z3;
                        woi woiVar = woi.a;
                        rk6 rk6Var8 = rk6Var7;
                        switch (b13) {
                            case 0:
                                rk6Var8.C(new wg6(((Boolean) obj51).booleanValue()));
                                break;
                            case 1:
                                na4 na4Var = (na4) obj51;
                                na4Var.getClass();
                                rk6Var8.C(new rf6(na4Var));
                                break;
                            case 2:
                                zb4 zb4Var = (zb4) obj51;
                                zb4Var.getClass();
                                rk6Var8.C(new vf6(zb4Var));
                                break;
                            case 3:
                                e84 e84Var = (e84) obj51;
                                e84Var.getClass();
                                rk6Var8.C(new mf6(e84Var));
                                break;
                            case 4:
                                jqf jqfVar = (jqf) obj51;
                                jqfVar.getClass();
                                rk6Var8.C(new xf6(jqfVar));
                                break;
                            case 5:
                                jqf jqfVar2 = (jqf) obj51;
                                jqfVar2.getClass();
                                rk6Var8.C(new yf6(jqfVar2));
                                break;
                            case 6:
                                jqf jqfVar3 = (jqf) obj51;
                                jqfVar3.getClass();
                                rk6Var8.C(new wf6(jqfVar3));
                                break;
                            case 7:
                                List list5 = (List) obj51;
                                list5.getClass();
                                rk6Var8.C(new qf6(list5));
                                break;
                            case 8:
                                List list6 = (List) obj51;
                                list6.getClass();
                                rk6Var8.C(new tf6(list6));
                                break;
                            case 9:
                                List list7 = (List) obj51;
                                list7.getClass();
                                rk6Var8.C(new kf6(list7));
                                break;
                            case 10:
                                rc5 rc5Var2 = (rc5) obj51;
                                rc5Var2.getClass();
                                rk6Var8.C(new pf6(rc5Var2));
                                break;
                            case 11:
                                rc5 rc5Var3 = (rc5) obj51;
                                rc5Var3.getClass();
                                rk6Var8.C(new sf6(rc5Var3));
                                break;
                            case 12:
                                ma4 ma4Var = (ma4) obj51;
                                ma4Var.getClass();
                                rk6Var8.C(new of6(ma4Var));
                                break;
                            default:
                                la4 la4Var = (la4) obj51;
                                la4Var.getClass();
                                rk6Var8.C(new nf6(la4Var));
                                break;
                        }
                        return woiVar;
                    }
                };
                uu5Var.t0(obj50);
                obj9 = obj50;
            } else {
                z = false;
                obj9 = objT46;
            }
            Object objA0 = qgl.a0(pgVar, (gt5) obj9, uu5Var);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarL = e77.L(ttf.d(pr9Var, 1.0f), ak2VarW, null);
            wa9 wa9VarC = tn1.c(xe8.u, z);
            int iHashCode = Long.hashCode(ayc.D(uu5Var));
            u13 u13VarB = uu5Var.B();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarL);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.F()) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, wa9VarC);
            tl8.P(akd.x, uu5Var, u13VarB);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            final long j3 = ((pl8) uu5Var.k(sl8.a)).a.p;
            final boolean zBooleanValue = ((Boolean) uu5Var.k(eze.a)).booleanValue();
            sr9 sr9VarL2 = n86.l(ttf.d(pr9Var, 1.0f), ea6Var, -2.0f, uu5Var);
            boolean zH = uu5Var.h(zBooleanValue) | uu5Var.g(zzVarA) | uu5Var.g(zzVarA2) | uu5Var.f(j3);
            Object objT47 = uu5Var.T();
            if (zH || objT47 == obj21) {
                Object obj51 = new gt5() { // from class: yi6
                    @Override // defpackage.gt5
                    public final Object j(Object obj52) {
                        ph4 ph4Var = (ph4) obj52;
                        ph4Var.getClass();
                        boolean z4 = zBooleanValue;
                        long j4 = j3;
                        if (z4) {
                            ph4.U0(ph4Var, new fv7(bn1.O(new wl2(wl2.c(0.3f, ((wl2) zzVarA.getValue()).a)), new wl2(wl2.c(0.15f, ((wl2) zzVarA2.getValue()).a)), new wl2(j4)), null, 0L, ((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (ph4Var.i() & 4294967295L)))) & 4294967295L), 0L, 0L, 0.0f, null, 0, 126);
                        } else {
                            ph4.H0(ph4Var, j4, 0L, 0L, 0.0f, null, 0, 126);
                        }
                        return woi.a;
                    }
                };
                zzVar = zzVarA;
                uu5Var.t0(obj51);
                obj10 = obj51;
            } else {
                zzVar = zzVarA;
                obj10 = objT47;
            }
            tn1.a(0, uu5Var, bv3.r(sr9VarL2, (gt5) obj10));
            sr9 sr9VarB = d26.B(ttf.d(pr9Var, 1.0f), ea6Var, 0.0f, 6);
            final ml7 ml7Var13 = ml7Var6;
            final ml7 ml7Var14 = ml7Var5;
            final ml7 ml7Var15 = ml7Var4;
            final List list5 = list2;
            cz2 cz2VarN = ul8.N(-2007703108, new wt5() { // from class: zi6
                @Override // defpackage.wt5
                public final Object n(Object obj52, Object obj53, Object obj54, Object obj55) {
                    et5 et5Var8;
                    et5 et5Var9;
                    et5 et5Var10;
                    int iIntValue5 = ((Integer) obj53).intValue();
                    uu5 uu5Var5 = (uu5) obj54;
                    int iIntValue6 = ((Integer) obj55).intValue();
                    ((l2b) obj52).getClass();
                    if ((iIntValue6 & 48) == 0) {
                        iIntValue6 |= uu5Var5.e(iIntValue5) ? 32 : 16;
                    }
                    boolean z4 = false;
                    if (uu5Var5.Y(iIntValue6 & 1, (iIntValue6 & 145) != 144)) {
                        int iOrdinal2 = ((tj6) list5.get(iIntValue5)).ordinal();
                        int i22 = iIntValue2;
                        float f2 = f;
                        gt5 gt5Var21 = gt5Var12;
                        rk6 rk6Var8 = rk6Var7;
                        e4a e4aVar7 = e4aVar3;
                        jy1 jy1Var = a13.a;
                        if (iOrdinal2 != 0) {
                            gt5 gt5Var22 = gt5Var13;
                            e4a e4aVar8 = e4aVar6;
                            if (iOrdinal2 == 1) {
                                uu5Var5.i0(-962340580);
                                a3b a3bVar = ((uj6) e4aVar7.getValue()).b;
                                mx6 mx6Var3 = ((uj6) e4aVar7.getValue()).p0;
                                Object objT48 = uu5Var5.T();
                                if (objT48 == jy1Var) {
                                    objT48 = new qe2(e4aVar8, (byte) 6);
                                    uu5Var5.t0(objT48);
                                }
                                gt5 gt5Var23 = (gt5) objT48;
                                boolean zI15 = uu5Var5.i(rk6Var8);
                                Object objT49 = uu5Var5.T();
                                if (zI15 || objT49 == jy1Var) {
                                    objT49 = new ni6(rk6Var8, (byte) 12);
                                    uu5Var5.t0(objT49);
                                }
                                et5 et5Var11 = (et5) objT49;
                                boolean zI16 = uu5Var5.i(rk6Var8);
                                Object objT50 = uu5Var5.T();
                                if (zI16 || objT50 == jy1Var) {
                                    objT50 = new ni6(rk6Var8, (byte) 13);
                                    uu5Var5.t0(objT50);
                                }
                                et5 et5Var12 = (et5) objT50;
                                uj6 uj6Var = (uj6) e4aVar7.getValue();
                                if (uj6Var.f == zb4.y || ((!uj6Var.x || uj6Var.n.isEmpty()) && ((!uj6Var.y || uj6Var.p.isEmpty()) && !(uj6Var.z && uj6Var.n0.c())))) {
                                    uu5Var5.i0(232914066);
                                    uu5Var5.r(false);
                                    et5Var9 = null;
                                } else {
                                    uu5Var5.i0(232811363);
                                    boolean zI17 = uu5Var5.i(rk6Var8);
                                    Object objT51 = uu5Var5.T();
                                    if (zI17 || objT51 == jy1Var) {
                                        objT51 = new ni6(rk6Var8, (byte) 14);
                                        uu5Var5.t0(objT51);
                                    }
                                    uu5Var5.r(false);
                                    et5Var9 = (et5) objT51;
                                }
                                sj6.q(a3bVar, mx6Var3, ml7Var13, i22, f2, gt5Var22, gt5Var23, et5Var11, et5Var12, et5Var9, uu5Var5, 1572864);
                                uu5Var5.r(false);
                            } else if (iOrdinal2 == 2) {
                                uu5Var5.i0(-962313757);
                                a3b a3bVar2 = ((uj6) e4aVar7.getValue()).c;
                                mx6 mx6Var4 = ((uj6) e4aVar7.getValue()).q0;
                                boolean zG13 = uu5Var5.g(gt5Var21) | uu5Var5.g(gt5Var22);
                                Object objT52 = uu5Var5.T();
                                if (zG13 || objT52 == jy1Var) {
                                    objT52 = new gj6(gt5Var21, gt5Var22, (byte) 0);
                                    uu5Var5.t0(objT52);
                                }
                                gt5 gt5Var24 = (gt5) objT52;
                                Object objT53 = uu5Var5.T();
                                if (objT53 == jy1Var) {
                                    objT53 = new qe2(e4aVar8, (byte) 7);
                                    uu5Var5.t0(objT53);
                                }
                                gt5 gt5Var25 = (gt5) objT53;
                                boolean zI18 = uu5Var5.i(rk6Var8);
                                Object objT54 = uu5Var5.T();
                                if (zI18 || objT54 == jy1Var) {
                                    objT54 = new ni6(rk6Var8, (byte) 3);
                                    uu5Var5.t0(objT54);
                                }
                                et5 et5Var13 = (et5) objT54;
                                boolean zI19 = uu5Var5.i(rk6Var8);
                                Object objT55 = uu5Var5.T();
                                if (zI19 || objT55 == jy1Var) {
                                    objT55 = new ni6(rk6Var8, (byte) 4);
                                    uu5Var5.t0(objT55);
                                }
                                et5 et5Var14 = (et5) objT55;
                                uj6 uj6Var2 = (uj6) e4aVar7.getValue();
                                if (uj6Var2.o.isEmpty() && uj6Var2.q.isEmpty()) {
                                    uu5Var5.i0(233875314);
                                    uu5Var5.r(false);
                                    et5Var10 = null;
                                } else {
                                    uu5Var5.i0(233771650);
                                    boolean zI20 = uu5Var5.i(rk6Var8);
                                    Object objT56 = uu5Var5.T();
                                    if (zI20 || objT56 == jy1Var) {
                                        objT56 = new ni6(rk6Var8, (byte) 5);
                                        uu5Var5.t0(objT56);
                                    }
                                    et5Var10 = (et5) objT56;
                                    uu5Var5.r(false);
                                }
                                sj6.q(a3bVar2, mx6Var4, ml7Var14, i22, f2, gt5Var24, gt5Var25, et5Var13, et5Var14, et5Var10, uu5Var5, 1572864);
                                uu5Var5.r(false);
                            } else {
                                if (iOrdinal2 != 3) {
                                    throw q8k.g(-962366825, uu5Var5, false);
                                }
                                uu5Var5.i0(-962283046);
                                a3b a3bVar3 = ((uj6) e4aVar7.getValue()).d;
                                gt5 gt5Var26 = gt5Var17;
                                boolean zG14 = uu5Var5.g(gt5Var26);
                                Object objT57 = uu5Var5.T();
                                if (zG14 || objT57 == jy1Var) {
                                    objT57 = new le2(gt5Var26, (byte) 6);
                                    uu5Var5.t0(objT57);
                                }
                                gt5 gt5Var27 = (gt5) objT57;
                                boolean zI21 = uu5Var5.i(rk6Var8);
                                Object objT58 = uu5Var5.T();
                                if (zI21 || objT58 == jy1Var) {
                                    objT58 = new ni6(rk6Var8, (byte) 7);
                                    uu5Var5.t0(objT58);
                                }
                                et5 et5Var15 = (et5) objT58;
                                boolean zI22 = uu5Var5.i(rk6Var8);
                                Object objT59 = uu5Var5.T();
                                if (zI22 || objT59 == jy1Var) {
                                    objT59 = new ni6(rk6Var8, (byte) 8);
                                    uu5Var5.t0(objT59);
                                }
                                sj6.n(a3bVar3, ml7Var15, iIntValue3, f2, gt5Var27, et5Var15, (et5) objT59, uu5Var5, 0);
                                uu5Var5.r(false);
                            }
                        } else {
                            uu5Var5.i0(-962367640);
                            a3b a3bVar4 = ((uj6) e4aVar7.getValue()).a;
                            mx6 mx6Var5 = ((uj6) e4aVar7.getValue()).o0;
                            Object objT60 = uu5Var5.T();
                            if (objT60 == jy1Var) {
                                objT60 = new qe2(e4aVar5, (byte) 5);
                                uu5Var5.t0(objT60);
                            }
                            gt5 gt5Var28 = (gt5) objT60;
                            boolean zI23 = uu5Var5.i(rk6Var8);
                            Object objT61 = uu5Var5.T();
                            if (zI23 || objT61 == jy1Var) {
                                objT61 = new ni6(rk6Var8, (byte) 9);
                                uu5Var5.t0(objT61);
                            }
                            et5 et5Var16 = (et5) objT61;
                            boolean zI24 = uu5Var5.i(rk6Var8);
                            Object objT62 = uu5Var5.T();
                            if (zI24 || objT62 == jy1Var) {
                                objT62 = new ni6(rk6Var8, (byte) 10);
                                uu5Var5.t0(objT62);
                            }
                            et5 et5Var17 = (et5) objT62;
                            uj6 uj6Var3 = (uj6) e4aVar7.getValue();
                            na4 na4Var = uj6Var3.e;
                            if (na4Var == na4.z) {
                                uu5Var5.i0(232086738);
                                uu5Var5.r(z4);
                                et5Var8 = null;
                            } else if ((uj6Var3.t == wv0.v || na4Var != na4.y) && ((uj6Var3.x && !uj6Var3.m.isEmpty()) || (uj6Var3.z && uj6Var3.m0.c()))) {
                                uu5Var5.i0(231983074);
                                boolean zI25 = uu5Var5.i(rk6Var8);
                                Object objT63 = uu5Var5.T();
                                if (zI25 || objT63 == jy1Var) {
                                    objT63 = new ni6(rk6Var8, (byte) 11);
                                    uu5Var5.t0(objT63);
                                }
                                et5Var8 = (et5) objT63;
                                z4 = false;
                                uu5Var5.r(false);
                            } else {
                                z4 = false;
                                uu5Var5.i0(232086738);
                                uu5Var5.r(z4);
                                et5Var8 = null;
                            }
                            sj6.p(a3bVar4, mx6Var5, ml7Var12, i22, f2, gt5Var21, gt5Var28, et5Var16, et5Var17, et5Var8, uu5Var5, 1572864);
                            uu5Var5.r(z4);
                        }
                    } else {
                        uu5Var5.b0();
                    }
                    return woi.a;
                }
            }, uu5Var);
            final yj2 yj2Var2 = yj2Var;
            e77.d(qx3Var4, sr9VarB, null, null, 1, 0.0f, null, null, false, null, null, null, null, null, cz2VarN, uu5Var, 100687920, 196608, 32492);
            uu5 uu5Var5 = uu5Var;
            boolean zG13 = uu5Var5.g(yj2Var2);
            Object objT48 = uu5Var5.T();
            if (zG13 || objT48 == obj21) {
                i8 = 0;
                Object objA2 = gzf.a(new aj6(yj2Var2, (byte) 0));
                uu5Var5.t0(objA2);
                obj11 = objA2;
            } else {
                i8 = 0;
                obj11 = objT48;
            }
            d5g d5gVar2 = (d5g) obj11;
            zk4 zk4Var = m26.a;
            egc egcVar2 = n86.a;
            ggc ggcVarA = zk4Var.a(uu5Var5.k(egcVar2));
            zk4 zk4Var2 = m26.b;
            uu5Var5.i0(810778350);
            ea6 ea6Var2 = (((Boolean) uu5Var5.k(egcVar2)).booleanValue() && l(d5gVar2)) ? ea6Var : null;
            uu5Var5.v();
            final ml7 ml7Var16 = ml7Var4;
            final ml7 ml7Var17 = ml7Var5;
            final ml7 ml7Var18 = ml7Var6;
            ick.d(new ggc[]{ggcVarA, zk4Var2.a(ea6Var2)}, ul8.N(-1999481508, new ut5() { // from class: bj6
                @Override // defpackage.ut5
                public final Object p(Object obj52, Object obj53) {
                    ml7 ml7Var19;
                    uu5 uu5Var6 = (uu5) obj52;
                    int iIntValue5 = ((Integer) obj53).intValue();
                    if (uu5Var6.Y(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                        List list6 = list5;
                        ArrayList arrayList = new ArrayList(rl2.t0(list6, 10));
                        Iterator it2 = list6.iterator();
                        while (it2.hasNext()) {
                            int iOrdinal2 = ((tj6) it2.next()).ordinal();
                            if (iOrdinal2 == 0) {
                                ml7Var19 = ml7Var12;
                            } else if (iOrdinal2 == 1) {
                                ml7Var19 = ml7Var18;
                            } else if (iOrdinal2 == 2) {
                                ml7Var19 = ml7Var17;
                            } else {
                                if (iOrdinal2 != 3) {
                                    qp3.c();
                                    return null;
                                }
                                ml7Var19 = ml7Var16;
                            }
                            arrayList.add(ml7Var19);
                        }
                        gt5 gt5Var21 = gt5Var17;
                        boolean zG14 = uu5Var6.g(gt5Var21);
                        Object objT49 = uu5Var6.T();
                        if (zG14 || objT49 == a13.a) {
                            objT49 = new bf0(gt5Var21, (byte) 20);
                            uu5Var6.t0(objT49);
                        }
                        e4a e4aVar7 = e4aVar3;
                        boolean z4 = ((uj6) e4aVar7.getValue()).E;
                        qx3 qx3Var5 = qx3Var4;
                        sj6.b(yj2Var2, list6, qx3Var5, arrayList, hc3Var, (et5) objT49, ea6Var, zzVar, z4, ul8.N(167945615, new ld2(list6, qx3Var5, rk6Var7, e4aVar7, e4aVar4), uu5Var6), bn1.o0(ttf.f(pr9.q, 1.0f), 1.0f), uu5Var6, 806879232);
                    } else {
                        uu5Var6.b0();
                    }
                    return woi.a;
                }
            }, uu5Var5), uu5Var5, 48);
            sr9 sr9VarA = yn1.a.a(pr9Var, xe8.B);
            WeakHashMap weakHashMap2 = mak.w;
            final byte b13 = 6;
            ick.b(cyfVar, leg.J0(sr9VarA, 0.0f, 0.0f, 0.0f, nal.c(e9e.j(uu5Var5).e, uu5Var5).a() + 80.0f + 0.0f, 7), uu5Var5, 6, i8);
            uu5Var5.u();
            rm1 rm1VarI = i(e4aVar4);
            int i22 = rm1VarI == null ? -1 : rj6.b[rm1VarI.ordinal()];
            final byte b14 = 7;
            final byte b15 = 9;
            final byte b16 = 8;
            switch (i22) {
                case -1:
                    uu5Var5.i0(-1116753400);
                    uu5Var5.v();
                    uu5Var2 = uu5Var5;
                    qh9VarJ = j(e4aVar5);
                    zs6Var = zs6.z;
                    zs6Var2 = zs6.v;
                    zs6Var3 = zs6.u;
                    if (qh9VarJ == null) {
                        uu5Var2.i0(-1116656185);
                        uu5Var2.v();
                        zs6Var4 = zs6Var2;
                        zs6Var5 = zs6Var3;
                        obj14 = obj21;
                        rk6Var2 = rk6Var7;
                        fj3Var = fj3Var2;
                        qncVar = qncVar2;
                        uu5Var3 = uu5Var2;
                    } else {
                        Map map = qh9VarJ.j;
                        uu5Var2.i0(-1116656184);
                        snc sncVarH = qncVar2.h(qh9VarJ);
                        objT = uu5Var2.T();
                        obj13 = objT;
                        if (objT == obj21) {
                            Object sl1Var5 = new sl1(e4aVar5, (byte) 22);
                            uu5Var2.t0(sl1Var5);
                            obj13 = sl1Var5;
                        }
                        et5 et5Var8 = (et5) obj13;
                        String str5 = qh9VarJ.a;
                        String str6 = qh9VarJ.c;
                        Integer num3 = qh9VarJ.d;
                        String str7 = qh9VarJ.f;
                        String str8 = qh9VarJ.e;
                        Double d = qh9VarJ.h;
                        String str9 = qh9VarJ.m;
                        String str10 = (String) map.get(zs6Var3);
                        str = (String) map.get(zs6Var2);
                        if (str != null) {
                            numH0 = edg.H0(str);
                        } else {
                            numH0 = null;
                        }
                        nj3 nj3VarL = sy1.L(str5, str6, num3, str7, str8, d, str9, str10, numH0, (String) map.get(zs6Var));
                        if (h(e4aVar3).F || h(e4aVar3).e != na4.z) {
                            uu5Var2.i0(198400646);
                            uu5Var2.v();
                            et5Var = null;
                        } else {
                            uu5Var2.i0(198288829);
                            boolean zI15 = uu5Var2.i(rk6Var7) | uu5Var2.i(qh9VarJ);
                            Object objT49 = uu5Var2.T();
                            Object obj52 = objT49;
                            if (zI15 || objT49 == obj21) {
                                final byte b17 = 0;
                                Object obj53 = new et5() { // from class: ej6
                                    @Override // defpackage.et5
                                    public final Object b() {
                                        byte b18 = b17;
                                        woi woiVar = woi.a;
                                        qh9 qh9Var7 = qh9VarJ;
                                        rk6 rk6Var8 = rk6Var7;
                                        switch (b18) {
                                            case 0:
                                                rk6Var8.C(new fg6(qh9Var7.a));
                                                break;
                                            default:
                                                rk6Var8.C(new hg6(qh9Var7.a));
                                                break;
                                        }
                                        return woiVar;
                                    }
                                };
                                uu5Var2.t0(obj53);
                                obj52 = obj53;
                            }
                            et5Var = (et5) obj52;
                            uu5Var2.v();
                        }
                        qncVar = qncVar2;
                        zs6Var4 = zs6Var2;
                        zs6Var5 = zs6Var3;
                        fj3Var = fj3Var2;
                        obj14 = obj21;
                        rk6Var2 = rk6Var7;
                        uu5 uu5Var6 = uu5Var2;
                        roc.a(sncVarH, qncVar, et5Var8, null, null, gt5Var17, fj3Var, nj3VarL, et5Var, null, null, null, null, uu5Var6, (i19 & 458752) | 384, 0, 7704);
                        uu5 uu5Var7 = uu5Var6;
                        uu5Var7.v();
                        uu5Var3 = uu5Var7;
                    }
                    qh9VarK = k(e4aVar6);
                    if (qh9VarK == null) {
                        uu5Var3.i0(-1115364446);
                        uu5Var3.v();
                        rk6Var4 = rk6Var2;
                        obj17 = obj14;
                        uu5Var4 = uu5Var3;
                    } else {
                        Map map2 = qh9VarK.j;
                        uu5Var3.i0(-1115364445);
                        snc sncVarH2 = qncVar.h(qh9VarK);
                        objT2 = uu5Var3.T();
                        obj15 = obj14;
                        obj16 = objT2;
                        if (objT2 == obj15) {
                            Object sl1Var6 = new sl1(e4aVar6, (byte) 23);
                            uu5Var3.t0(sl1Var6);
                            obj16 = sl1Var6;
                        }
                        et5 et5Var9 = (et5) obj16;
                        String str11 = qh9VarK.a;
                        String str12 = qh9VarK.c;
                        Integer num4 = qh9VarK.d;
                        String str13 = qh9VarK.f;
                        String str14 = qh9VarK.e;
                        Double d2 = qh9VarK.h;
                        String str15 = qh9VarK.m;
                        String str16 = (String) map2.get(zs6Var5);
                        str2 = (String) map2.get(zs6Var4);
                        if (str2 != null) {
                            numH1 = edg.H0(str2);
                        } else {
                            numH1 = null;
                        }
                        String str17 = (String) map2.get(zs6Var);
                        str3 = (String) map2.get(zs6.w);
                        if (str3 != null) {
                            numH2 = edg.H0(str3);
                        } else {
                            numH2 = null;
                        }
                        nj3 nj3VarM = sy1.M(d2, num4, numH1, numH2, str11, str12, str13, str14, str15, str16, str17);
                        if (h(r12).F || h(r12).f != zb4.y) {
                            rk6Var3 = rk6Var2;
                            uu5Var3.i0(447747495);
                            uu5Var3.v();
                            et5Var2 = null;
                        } else {
                            uu5Var3.i0(447636639);
                            rk6Var3 = rk6Var2;
                            boolean zI16 = uu5Var3.i(rk6Var3) | uu5Var3.i(qh9VarK);
                            Object objT50 = uu5Var3.T();
                            Object obj54 = objT50;
                            if (zI16 || objT50 == obj15) {
                                final byte b18 = 1;
                                Object obj55 = new et5() { // from class: ej6
                                    @Override // defpackage.et5
                                    public final Object b() {
                                        byte b19 = b18;
                                        woi woiVar = woi.a;
                                        qh9 qh9Var7 = qh9VarK;
                                        rk6 rk6Var8 = rk6Var3;
                                        switch (b19) {
                                            case 0:
                                                rk6Var8.C(new fg6(qh9Var7.a));
                                                break;
                                            default:
                                                rk6Var8.C(new hg6(qh9Var7.a));
                                                break;
                                        }
                                        return woiVar;
                                    }
                                };
                                uu5Var3.t0(obj55);
                                obj54 = obj55;
                            }
                            et5Var2 = (et5) obj54;
                            uu5Var3.v();
                        }
                        uu5 uu5Var8 = uu5Var3;
                        obj17 = obj15;
                        rk6Var4 = rk6Var3;
                        roc.a(sncVarH2, qncVar, et5Var9, null, null, gt5Var17, fj3Var, nj3VarM, et5Var2, null, null, null, null, uu5Var8, 384 | (i19 & 458752), 0, 7704);
                        uu5 uu5Var9 = uu5Var8;
                        uu5Var9.v();
                        uu5Var4 = uu5Var9;
                    }
                    tl8.b(fj3Var, uu5Var4, 0);
                    et5Var3 = (et5) uu5Var4.k(lch.b);
                    if (lch.d(h(e4aVar3).a0, zA, ((Boolean) ((et5) uu5Var4.k(lch.d)).b()).booleanValue())) {
                        uu5Var4.i0(-1113574443);
                        zG = uu5Var4.g(et5Var3);
                        Object objT51 = uu5Var4.T();
                        Object obj56 = obj17;
                        if (!zG || objT51 == obj56) {
                            b3 = 2;
                            Object dk1Var = new dk1(et5Var3, null, b3);
                            uu5Var4.t0(dk1Var);
                            obj18 = dk1Var;
                        } else {
                            b3 = 2;
                            obj18 = objT51;
                        }
                        jn4.h((ut5) obj18, uu5Var4, woi.a);
                        rk6Var5 = rk6Var4;
                        zI = uu5Var4.i(rk6Var5);
                        Object objT52 = uu5Var4.T();
                        obj19 = objT52;
                        if (zI || objT52 == obj56) {
                            Object ni6Var5 = new ni6(rk6Var5, b3);
                            uu5Var4.t0(ni6Var5);
                            obj19 = ni6Var5;
                        }
                        et5 et5Var10 = (et5) obj19;
                        zI2 = uu5Var4.i(objA0);
                        Object objT53 = uu5Var4.T();
                        obj20 = objT53;
                        if (zI2 || objT53 == obj56) {
                            Object bf0Var = new bf0(objA0, (byte) 19);
                            uu5Var4.t0(bf0Var);
                            obj20 = bf0Var;
                        }
                        yg7.l(et5Var10, (et5) obj20, uu5Var4, 0);
                        uu5Var4.v();
                    } else {
                        uu5Var4.i0(-1113256352);
                        uu5Var4.v();
                    }
                    gt5Var8 = gt5Var16;
                    ooeVar5 = ooeVar14;
                    gt5Var10 = gt5Var12;
                    gt5Var7 = gt5Var13;
                    gt5Var9 = gt5Var17;
                    ooeVar6 = ooeVar12;
                    dwgVar3 = dwgVar6;
                    break;
                case 0:
                default:
                    uu5Var5.i0(1349216183);
                    uu5Var5.v();
                    qp3.c();
                    break;
                case 1:
                    final byte b19 = 1;
                    uu5Var5.i0(1349210999);
                    na4 na4Var = h(e4aVar3).e;
                    mx6 mx6Var3 = h(e4aVar3).u;
                    boolean zI17 = uu5Var5.i(rk6Var7);
                    Object objT54 = uu5Var5.T();
                    Object obj57 = objT54;
                    if (zI17 || objT54 == obj21) {
                        Object obj58 = new gt5() { // from class: xi6
                            @Override // defpackage.gt5
                            public final Object j(Object obj59) {
                                byte b110 = b19;
                                woi woiVar = woi.a;
                                rk6 rk6Var8 = rk6Var7;
                                switch (b110) {
                                    case 0:
                                        rk6Var8.C(new wg6(((Boolean) obj59).booleanValue()));
                                        break;
                                    case 1:
                                        na4 na4Var2 = (na4) obj59;
                                        na4Var2.getClass();
                                        rk6Var8.C(new rf6(na4Var2));
                                        break;
                                    case 2:
                                        zb4 zb4Var = (zb4) obj59;
                                        zb4Var.getClass();
                                        rk6Var8.C(new vf6(zb4Var));
                                        break;
                                    case 3:
                                        e84 e84Var = (e84) obj59;
                                        e84Var.getClass();
                                        rk6Var8.C(new mf6(e84Var));
                                        break;
                                    case 4:
                                        jqf jqfVar = (jqf) obj59;
                                        jqfVar.getClass();
                                        rk6Var8.C(new xf6(jqfVar));
                                        break;
                                    case 5:
                                        jqf jqfVar2 = (jqf) obj59;
                                        jqfVar2.getClass();
                                        rk6Var8.C(new yf6(jqfVar2));
                                        break;
                                    case 6:
                                        jqf jqfVar3 = (jqf) obj59;
                                        jqfVar3.getClass();
                                        rk6Var8.C(new wf6(jqfVar3));
                                        break;
                                    case 7:
                                        List list6 = (List) obj59;
                                        list6.getClass();
                                        rk6Var8.C(new qf6(list6));
                                        break;
                                    case 8:
                                        List list7 = (List) obj59;
                                        list7.getClass();
                                        rk6Var8.C(new tf6(list7));
                                        break;
                                    case 9:
                                        List list8 = (List) obj59;
                                        list8.getClass();
                                        rk6Var8.C(new kf6(list8));
                                        break;
                                    case 10:
                                        rc5 rc5Var2 = (rc5) obj59;
                                        rc5Var2.getClass();
                                        rk6Var8.C(new pf6(rc5Var2));
                                        break;
                                    case 11:
                                        rc5 rc5Var3 = (rc5) obj59;
                                        rc5Var3.getClass();
                                        rk6Var8.C(new sf6(rc5Var3));
                                        break;
                                    case 12:
                                        ma4 ma4Var = (ma4) obj59;
                                        ma4Var.getClass();
                                        rk6Var8.C(new of6(ma4Var));
                                        break;
                                    default:
                                        la4 la4Var = (la4) obj59;
                                        la4Var.getClass();
                                        rk6Var8.C(new nf6(la4Var));
                                        break;
                                }
                                return woiVar;
                            }
                        };
                        uu5Var5.t0(obj58);
                        obj57 = obj58;
                    }
                    gt5 gt5Var21 = (gt5) obj57;
                    Object objT55 = uu5Var5.T();
                    Object obj59 = objT55;
                    if (objT55 == obj21) {
                        Object sl1Var7 = new sl1(e4aVar4, b14);
                        uu5Var5.t0(sl1Var7);
                        obj59 = sl1Var7;
                    }
                    ick.l(na4Var, mx6Var3, gt5Var21, (et5) obj59, uu5Var5, 3072);
                    uu5Var5.v();
                    uu5Var2 = uu5Var5;
                    qh9VarJ = j(e4aVar5);
                    zs6Var = zs6.z;
                    zs6Var2 = zs6.v;
                    zs6Var3 = zs6.u;
                    if (qh9VarJ == null) {
                        uu5Var2.i0(-1116656185);
                        uu5Var2.v();
                        zs6Var4 = zs6Var2;
                        zs6Var5 = zs6Var3;
                        obj14 = obj21;
                        rk6Var2 = rk6Var7;
                        fj3Var = fj3Var2;
                        qncVar = qncVar2;
                        uu5Var3 = uu5Var2;
                    } else {
                        Map map3 = qh9VarJ.j;
                        uu5Var2.i0(-1116656184);
                        snc sncVarH3 = qncVar2.h(qh9VarJ);
                        objT = uu5Var2.T();
                        obj13 = objT;
                        if (objT == obj21) {
                            Object sl1Var8 = new sl1(e4aVar5, (byte) 22);
                            uu5Var2.t0(sl1Var8);
                            obj13 = sl1Var8;
                        }
                        et5 et5Var11 = (et5) obj13;
                        String str18 = qh9VarJ.a;
                        String str19 = qh9VarJ.c;
                        Integer num5 = qh9VarJ.d;
                        String str20 = qh9VarJ.f;
                        String str21 = qh9VarJ.e;
                        Double d3 = qh9VarJ.h;
                        String str22 = qh9VarJ.m;
                        String str110 = (String) map3.get(zs6Var3);
                        str = (String) map3.get(zs6Var2);
                        if (str != null) {
                            numH0 = edg.H0(str);
                        } else {
                            numH0 = null;
                        }
                        nj3 nj3VarL2 = sy1.L(str18, str19, num5, str20, str21, d3, str22, str110, numH0, (String) map3.get(zs6Var));
                        if (h(e4aVar3).F) {
                            uu5Var2.i0(198400646);
                            uu5Var2.v();
                            et5Var = null;
                        } else {
                            uu5Var2.i0(198400646);
                            uu5Var2.v();
                            et5Var = null;
                        }
                        qncVar = qncVar2;
                        zs6Var4 = zs6Var2;
                        zs6Var5 = zs6Var3;
                        fj3Var = fj3Var2;
                        obj14 = obj21;
                        rk6Var2 = rk6Var7;
                        uu5 uu5Var10 = uu5Var2;
                        roc.a(sncVarH3, qncVar, et5Var11, null, null, gt5Var17, fj3Var, nj3VarL2, et5Var, null, null, null, null, uu5Var10, (i19 & 458752) | 384, 0, 7704);
                        uu5 uu5Var11 = uu5Var10;
                        uu5Var11.v();
                        uu5Var3 = uu5Var11;
                    }
                    qh9VarK = k(e4aVar6);
                    if (qh9VarK == null) {
                        uu5Var3.i0(-1115364446);
                        uu5Var3.v();
                        rk6Var4 = rk6Var2;
                        obj17 = obj14;
                        uu5Var4 = uu5Var3;
                    } else {
                        Map map4 = qh9VarK.j;
                        uu5Var3.i0(-1115364445);
                        snc sncVarH4 = qncVar.h(qh9VarK);
                        objT2 = uu5Var3.T();
                        obj15 = obj14;
                        obj16 = objT2;
                        if (objT2 == obj15) {
                            Object sl1Var9 = new sl1(e4aVar6, (byte) 23);
                            uu5Var3.t0(sl1Var9);
                            obj16 = sl1Var9;
                        }
                        et5 et5Var12 = (et5) obj16;
                        String str111 = qh9VarK.a;
                        String str112 = qh9VarK.c;
                        Integer num6 = qh9VarK.d;
                        String str113 = qh9VarK.f;
                        String str114 = qh9VarK.e;
                        Double d4 = qh9VarK.h;
                        String str115 = qh9VarK.m;
                        String str116 = (String) map4.get(zs6Var5);
                        str2 = (String) map4.get(zs6Var4);
                        if (str2 != null) {
                            numH1 = edg.H0(str2);
                        } else {
                            numH1 = null;
                        }
                        String str117 = (String) map4.get(zs6Var);
                        str3 = (String) map4.get(zs6.w);
                        if (str3 != null) {
                            numH2 = edg.H0(str3);
                        } else {
                            numH2 = null;
                        }
                        nj3 nj3VarM2 = sy1.M(d4, num6, numH1, numH2, str111, str112, str113, str114, str115, str116, str117);
                        if (h(r12).F) {
                            rk6Var3 = rk6Var2;
                            uu5Var3.i0(447747495);
                            uu5Var3.v();
                            et5Var2 = null;
                        } else {
                            rk6Var3 = rk6Var2;
                            uu5Var3.i0(447747495);
                            uu5Var3.v();
                            et5Var2 = null;
                        }
                        uu5 uu5Var12 = uu5Var3;
                        obj17 = obj15;
                        rk6Var4 = rk6Var3;
                        roc.a(sncVarH4, qncVar, et5Var12, null, null, gt5Var17, fj3Var, nj3VarM2, et5Var2, null, null, null, null, uu5Var12, 384 | (i19 & 458752), 0, 7704);
                        uu5 uu5Var13 = uu5Var12;
                        uu5Var13.v();
                        uu5Var4 = uu5Var13;
                    }
                    tl8.b(fj3Var, uu5Var4, 0);
                    et5Var3 = (et5) uu5Var4.k(lch.b);
                    if (lch.d(h(e4aVar3).a0, zA, ((Boolean) ((et5) uu5Var4.k(lch.d)).b()).booleanValue())) {
                        uu5Var4.i0(-1113574443);
                        zG = uu5Var4.g(et5Var3);
                        Object objT56 = uu5Var4.T();
                        Object obj510 = obj17;
                        if (zG) {
                            b3 = 2;
                            Object dk1Var2 = new dk1(et5Var3, null, b3);
                            uu5Var4.t0(dk1Var2);
                            obj18 = dk1Var2;
                        } else {
                            b3 = 2;
                            Object dk1Var3 = new dk1(et5Var3, null, b3);
                            uu5Var4.t0(dk1Var3);
                            obj18 = dk1Var3;
                        }
                        jn4.h((ut5) obj18, uu5Var4, woi.a);
                        rk6Var5 = rk6Var4;
                        zI = uu5Var4.i(rk6Var5);
                        Object objT57 = uu5Var4.T();
                        obj19 = objT57;
                        if (zI) {
                            Object ni6Var6 = new ni6(rk6Var5, b3);
                            uu5Var4.t0(ni6Var6);
                            obj19 = ni6Var6;
                        } else {
                            Object ni6Var7 = new ni6(rk6Var5, b3);
                            uu5Var4.t0(ni6Var7);
                            obj19 = ni6Var7;
                        }
                        et5 et5Var13 = (et5) obj19;
                        zI2 = uu5Var4.i(objA0);
                        Object objT58 = uu5Var4.T();
                        obj20 = objT58;
                        if (zI2) {
                            Object bf0Var2 = new bf0(objA0, (byte) 19);
                            uu5Var4.t0(bf0Var2);
                            obj20 = bf0Var2;
                        } else {
                            Object bf0Var3 = new bf0(objA0, (byte) 19);
                            uu5Var4.t0(bf0Var3);
                            obj20 = bf0Var3;
                        }
                        yg7.l(et5Var13, (et5) obj20, uu5Var4, 0);
                        uu5Var4.v();
                    } else {
                        uu5Var4.i0(-1113256352);
                        uu5Var4.v();
                    }
                    gt5Var8 = gt5Var16;
                    ooeVar5 = ooeVar14;
                    gt5Var10 = gt5Var12;
                    gt5Var7 = gt5Var13;
                    gt5Var9 = gt5Var17;
                    ooeVar6 = ooeVar12;
                    dwgVar3 = dwgVar6;
                    break;
                case 2:
                    uu5Var5.i0(1349221075);
                    zb4 zb4Var = h(e4aVar3).f;
                    mx6 mx6Var4 = h(e4aVar3).v;
                    boolean zI18 = uu5Var5.i(rk6Var7);
                    Object objT59 = uu5Var5.T();
                    Object obj60 = objT59;
                    if (zI18 || objT59 == obj21) {
                        final byte b20 = 2;
                        Object obj61 = new gt5() { // from class: xi6
                            @Override // defpackage.gt5
                            public final Object j(Object obj511) {
                                byte b110 = b20;
                                woi woiVar = woi.a;
                                rk6 rk6Var8 = rk6Var7;
                                switch (b110) {
                                    case 0:
                                        rk6Var8.C(new wg6(((Boolean) obj511).booleanValue()));
                                        break;
                                    case 1:
                                        na4 na4Var2 = (na4) obj511;
                                        na4Var2.getClass();
                                        rk6Var8.C(new rf6(na4Var2));
                                        break;
                                    case 2:
                                        zb4 zb4Var2 = (zb4) obj511;
                                        zb4Var2.getClass();
                                        rk6Var8.C(new vf6(zb4Var2));
                                        break;
                                    case 3:
                                        e84 e84Var = (e84) obj511;
                                        e84Var.getClass();
                                        rk6Var8.C(new mf6(e84Var));
                                        break;
                                    case 4:
                                        jqf jqfVar = (jqf) obj511;
                                        jqfVar.getClass();
                                        rk6Var8.C(new xf6(jqfVar));
                                        break;
                                    case 5:
                                        jqf jqfVar2 = (jqf) obj511;
                                        jqfVar2.getClass();
                                        rk6Var8.C(new yf6(jqfVar2));
                                        break;
                                    case 6:
                                        jqf jqfVar3 = (jqf) obj511;
                                        jqfVar3.getClass();
                                        rk6Var8.C(new wf6(jqfVar3));
                                        break;
                                    case 7:
                                        List list6 = (List) obj511;
                                        list6.getClass();
                                        rk6Var8.C(new qf6(list6));
                                        break;
                                    case 8:
                                        List list7 = (List) obj511;
                                        list7.getClass();
                                        rk6Var8.C(new tf6(list7));
                                        break;
                                    case 9:
                                        List list8 = (List) obj511;
                                        list8.getClass();
                                        rk6Var8.C(new kf6(list8));
                                        break;
                                    case 10:
                                        rc5 rc5Var2 = (rc5) obj511;
                                        rc5Var2.getClass();
                                        rk6Var8.C(new pf6(rc5Var2));
                                        break;
                                    case 11:
                                        rc5 rc5Var3 = (rc5) obj511;
                                        rc5Var3.getClass();
                                        rk6Var8.C(new sf6(rc5Var3));
                                        break;
                                    case 12:
                                        ma4 ma4Var = (ma4) obj511;
                                        ma4Var.getClass();
                                        rk6Var8.C(new of6(ma4Var));
                                        break;
                                    default:
                                        la4 la4Var = (la4) obj511;
                                        la4Var.getClass();
                                        rk6Var8.C(new nf6(la4Var));
                                        break;
                                }
                                return woiVar;
                            }
                        };
                        uu5Var5.t0(obj61);
                        obj60 = obj61;
                    }
                    gt5 gt5Var22 = (gt5) obj60;
                    Object objT60 = uu5Var5.T();
                    Object obj62 = objT60;
                    if (objT60 == obj21) {
                        Object sl1Var10 = new sl1(e4aVar4, b16);
                        uu5Var5.t0(sl1Var10);
                        obj62 = sl1Var10;
                    }
                    ick.o(zb4Var, mx6Var4, gt5Var22, (et5) obj62, uu5Var5, 3072);
                    uu5Var5.v();
                    uu5Var2 = uu5Var5;
                    qh9VarJ = j(e4aVar5);
                    zs6Var = zs6.z;
                    zs6Var2 = zs6.v;
                    zs6Var3 = zs6.u;
                    if (qh9VarJ == null) {
                        uu5Var2.i0(-1116656185);
                        uu5Var2.v();
                        zs6Var4 = zs6Var2;
                        zs6Var5 = zs6Var3;
                        obj14 = obj21;
                        rk6Var2 = rk6Var7;
                        fj3Var = fj3Var2;
                        qncVar = qncVar2;
                        uu5Var3 = uu5Var2;
                    } else {
                        Map map5 = qh9VarJ.j;
                        uu5Var2.i0(-1116656184);
                        snc sncVarH5 = qncVar2.h(qh9VarJ);
                        objT = uu5Var2.T();
                        obj13 = objT;
                        if (objT == obj21) {
                            Object sl1Var11 = new sl1(e4aVar5, (byte) 22);
                            uu5Var2.t0(sl1Var11);
                            obj13 = sl1Var11;
                        }
                        et5 et5Var14 = (et5) obj13;
                        String str118 = qh9VarJ.a;
                        String str119 = qh9VarJ.c;
                        Integer num7 = qh9VarJ.d;
                        String str23 = qh9VarJ.f;
                        String str24 = qh9VarJ.e;
                        Double d5 = qh9VarJ.h;
                        String str25 = qh9VarJ.m;
                        String str1110 = (String) map5.get(zs6Var3);
                        str = (String) map5.get(zs6Var2);
                        if (str != null) {
                            numH0 = edg.H0(str);
                        } else {
                            numH0 = null;
                        }
                        nj3 nj3VarL3 = sy1.L(str118, str119, num7, str23, str24, d5, str25, str1110, numH0, (String) map5.get(zs6Var));
                        if (h(e4aVar3).F) {
                            uu5Var2.i0(198400646);
                            uu5Var2.v();
                            et5Var = null;
                        } else {
                            uu5Var2.i0(198400646);
                            uu5Var2.v();
                            et5Var = null;
                        }
                        qncVar = qncVar2;
                        zs6Var4 = zs6Var2;
                        zs6Var5 = zs6Var3;
                        fj3Var = fj3Var2;
                        obj14 = obj21;
                        rk6Var2 = rk6Var7;
                        uu5 uu5Var14 = uu5Var2;
                        roc.a(sncVarH5, qncVar, et5Var14, null, null, gt5Var17, fj3Var, nj3VarL3, et5Var, null, null, null, null, uu5Var14, (i19 & 458752) | 384, 0, 7704);
                        uu5 uu5Var15 = uu5Var14;
                        uu5Var15.v();
                        uu5Var3 = uu5Var15;
                    }
                    qh9VarK = k(e4aVar6);
                    if (qh9VarK == null) {
                        uu5Var3.i0(-1115364446);
                        uu5Var3.v();
                        rk6Var4 = rk6Var2;
                        obj17 = obj14;
                        uu5Var4 = uu5Var3;
                    } else {
                        Map map6 = qh9VarK.j;
                        uu5Var3.i0(-1115364445);
                        snc sncVarH6 = qncVar.h(qh9VarK);
                        objT2 = uu5Var3.T();
                        obj15 = obj14;
                        obj16 = objT2;
                        if (objT2 == obj15) {
                            Object sl1Var12 = new sl1(e4aVar6, (byte) 23);
                            uu5Var3.t0(sl1Var12);
                            obj16 = sl1Var12;
                        }
                        et5 et5Var15 = (et5) obj16;
                        String str1111 = qh9VarK.a;
                        String str1112 = qh9VarK.c;
                        Integer num8 = qh9VarK.d;
                        String str1113 = qh9VarK.f;
                        String str1114 = qh9VarK.e;
                        Double d6 = qh9VarK.h;
                        String str1115 = qh9VarK.m;
                        String str1116 = (String) map6.get(zs6Var5);
                        str2 = (String) map6.get(zs6Var4);
                        if (str2 != null) {
                            numH1 = edg.H0(str2);
                        } else {
                            numH1 = null;
                        }
                        String str1117 = (String) map6.get(zs6Var);
                        str3 = (String) map6.get(zs6.w);
                        if (str3 != null) {
                            numH2 = edg.H0(str3);
                        } else {
                            numH2 = null;
                        }
                        nj3 nj3VarM3 = sy1.M(d6, num8, numH1, numH2, str1111, str1112, str1113, str1114, str1115, str1116, str1117);
                        if (h(r12).F) {
                            rk6Var3 = rk6Var2;
                            uu5Var3.i0(447747495);
                            uu5Var3.v();
                            et5Var2 = null;
                        } else {
                            rk6Var3 = rk6Var2;
                            uu5Var3.i0(447747495);
                            uu5Var3.v();
                            et5Var2 = null;
                        }
                        uu5 uu5Var16 = uu5Var3;
                        obj17 = obj15;
                        rk6Var4 = rk6Var3;
                        roc.a(sncVarH6, qncVar, et5Var15, null, null, gt5Var17, fj3Var, nj3VarM3, et5Var2, null, null, null, null, uu5Var16, 384 | (i19 & 458752), 0, 7704);
                        uu5 uu5Var17 = uu5Var16;
                        uu5Var17.v();
                        uu5Var4 = uu5Var17;
                    }
                    tl8.b(fj3Var, uu5Var4, 0);
                    et5Var3 = (et5) uu5Var4.k(lch.b);
                    if (lch.d(h(e4aVar3).a0, zA, ((Boolean) ((et5) uu5Var4.k(lch.d)).b()).booleanValue())) {
                        uu5Var4.i0(-1113574443);
                        zG = uu5Var4.g(et5Var3);
                        Object objT510 = uu5Var4.T();
                        Object obj511 = obj17;
                        if (zG) {
                            b3 = 2;
                            Object dk1Var4 = new dk1(et5Var3, null, b3);
                            uu5Var4.t0(dk1Var4);
                            obj18 = dk1Var4;
                        } else {
                            b3 = 2;
                            Object dk1Var5 = new dk1(et5Var3, null, b3);
                            uu5Var4.t0(dk1Var5);
                            obj18 = dk1Var5;
                        }
                        jn4.h((ut5) obj18, uu5Var4, woi.a);
                        rk6Var5 = rk6Var4;
                        zI = uu5Var4.i(rk6Var5);
                        Object objT511 = uu5Var4.T();
                        obj19 = objT511;
                        if (zI) {
                            Object ni6Var8 = new ni6(rk6Var5, b3);
                            uu5Var4.t0(ni6Var8);
                            obj19 = ni6Var8;
                        } else {
                            Object ni6Var9 = new ni6(rk6Var5, b3);
                            uu5Var4.t0(ni6Var9);
                            obj19 = ni6Var9;
                        }
                        et5 et5Var16 = (et5) obj19;
                        zI2 = uu5Var4.i(objA0);
                        Object objT512 = uu5Var4.T();
                        obj20 = objT512;
                        if (zI2) {
                            Object bf0Var4 = new bf0(objA0, (byte) 19);
                            uu5Var4.t0(bf0Var4);
                            obj20 = bf0Var4;
                        } else {
                            Object bf0Var5 = new bf0(objA0, (byte) 19);
                            uu5Var4.t0(bf0Var5);
                            obj20 = bf0Var5;
                        }
                        yg7.l(et5Var16, (et5) obj20, uu5Var4, 0);
                        uu5Var4.v();
                    } else {
                        uu5Var4.i0(-1113256352);
                        uu5Var4.v();
                    }
                    gt5Var8 = gt5Var16;
                    ooeVar5 = ooeVar14;
                    gt5Var10 = gt5Var12;
                    gt5Var7 = gt5Var13;
                    gt5Var9 = gt5Var17;
                    ooeVar6 = ooeVar12;
                    dwgVar3 = dwgVar6;
                    break;
                case 3:
                    uu5Var5.i0(1349231063);
                    e84 e84Var = h(e4aVar3).g;
                    mx6 mx6Var5 = h(e4aVar3).w;
                    boolean zI19 = uu5Var5.i(rk6Var7);
                    Object objT61 = uu5Var5.T();
                    Object obj63 = objT61;
                    if (zI19 || objT61 == obj21) {
                        final byte b21 = 3;
                        Object obj64 = new gt5() { // from class: xi6
                            @Override // defpackage.gt5
                            public final Object j(Object obj512) {
                                byte b110 = b21;
                                woi woiVar = woi.a;
                                rk6 rk6Var8 = rk6Var7;
                                switch (b110) {
                                    case 0:
                                        rk6Var8.C(new wg6(((Boolean) obj512).booleanValue()));
                                        break;
                                    case 1:
                                        na4 na4Var2 = (na4) obj512;
                                        na4Var2.getClass();
                                        rk6Var8.C(new rf6(na4Var2));
                                        break;
                                    case 2:
                                        zb4 zb4Var2 = (zb4) obj512;
                                        zb4Var2.getClass();
                                        rk6Var8.C(new vf6(zb4Var2));
                                        break;
                                    case 3:
                                        e84 e84Var2 = (e84) obj512;
                                        e84Var2.getClass();
                                        rk6Var8.C(new mf6(e84Var2));
                                        break;
                                    case 4:
                                        jqf jqfVar = (jqf) obj512;
                                        jqfVar.getClass();
                                        rk6Var8.C(new xf6(jqfVar));
                                        break;
                                    case 5:
                                        jqf jqfVar2 = (jqf) obj512;
                                        jqfVar2.getClass();
                                        rk6Var8.C(new yf6(jqfVar2));
                                        break;
                                    case 6:
                                        jqf jqfVar3 = (jqf) obj512;
                                        jqfVar3.getClass();
                                        rk6Var8.C(new wf6(jqfVar3));
                                        break;
                                    case 7:
                                        List list6 = (List) obj512;
                                        list6.getClass();
                                        rk6Var8.C(new qf6(list6));
                                        break;
                                    case 8:
                                        List list7 = (List) obj512;
                                        list7.getClass();
                                        rk6Var8.C(new tf6(list7));
                                        break;
                                    case 9:
                                        List list8 = (List) obj512;
                                        list8.getClass();
                                        rk6Var8.C(new kf6(list8));
                                        break;
                                    case 10:
                                        rc5 rc5Var2 = (rc5) obj512;
                                        rc5Var2.getClass();
                                        rk6Var8.C(new pf6(rc5Var2));
                                        break;
                                    case 11:
                                        rc5 rc5Var3 = (rc5) obj512;
                                        rc5Var3.getClass();
                                        rk6Var8.C(new sf6(rc5Var3));
                                        break;
                                    case 12:
                                        ma4 ma4Var = (ma4) obj512;
                                        ma4Var.getClass();
                                        rk6Var8.C(new of6(ma4Var));
                                        break;
                                    default:
                                        la4 la4Var = (la4) obj512;
                                        la4Var.getClass();
                                        rk6Var8.C(new nf6(la4Var));
                                        break;
                                }
                                return woiVar;
                            }
                        };
                        uu5Var5.t0(obj64);
                        obj63 = obj64;
                    }
                    gt5 gt5Var23 = (gt5) obj63;
                    Object objT62 = uu5Var5.T();
                    Object obj65 = objT62;
                    if (objT62 == obj21) {
                        Object sl1Var13 = new sl1(e4aVar4, b15);
                        uu5Var5.t0(sl1Var13);
                        obj65 = sl1Var13;
                    }
                    ick.a(e84Var, mx6Var5, gt5Var23, (et5) obj65, uu5Var5, 3072);
                    uu5Var5.v();
                    uu5Var2 = uu5Var5;
                    qh9VarJ = j(e4aVar5);
                    zs6Var = zs6.z;
                    zs6Var2 = zs6.v;
                    zs6Var3 = zs6.u;
                    if (qh9VarJ == null) {
                        uu5Var2.i0(-1116656185);
                        uu5Var2.v();
                        zs6Var4 = zs6Var2;
                        zs6Var5 = zs6Var3;
                        obj14 = obj21;
                        rk6Var2 = rk6Var7;
                        fj3Var = fj3Var2;
                        qncVar = qncVar2;
                        uu5Var3 = uu5Var2;
                    } else {
                        Map map7 = qh9VarJ.j;
                        uu5Var2.i0(-1116656184);
                        snc sncVarH7 = qncVar2.h(qh9VarJ);
                        objT = uu5Var2.T();
                        obj13 = objT;
                        if (objT == obj21) {
                            Object sl1Var14 = new sl1(e4aVar5, (byte) 22);
                            uu5Var2.t0(sl1Var14);
                            obj13 = sl1Var14;
                        }
                        et5 et5Var17 = (et5) obj13;
                        String str1118 = qh9VarJ.a;
                        String str1119 = qh9VarJ.c;
                        Integer num9 = qh9VarJ.d;
                        String str26 = qh9VarJ.f;
                        String str27 = qh9VarJ.e;
                        Double d7 = qh9VarJ.h;
                        String str28 = qh9VarJ.m;
                        String str11110 = (String) map7.get(zs6Var3);
                        str = (String) map7.get(zs6Var2);
                        if (str != null) {
                            numH0 = edg.H0(str);
                        } else {
                            numH0 = null;
                        }
                        nj3 nj3VarL4 = sy1.L(str1118, str1119, num9, str26, str27, d7, str28, str11110, numH0, (String) map7.get(zs6Var));
                        if (h(e4aVar3).F) {
                            uu5Var2.i0(198400646);
                            uu5Var2.v();
                            et5Var = null;
                        } else {
                            uu5Var2.i0(198400646);
                            uu5Var2.v();
                            et5Var = null;
                        }
                        qncVar = qncVar2;
                        zs6Var4 = zs6Var2;
                        zs6Var5 = zs6Var3;
                        fj3Var = fj3Var2;
                        obj14 = obj21;
                        rk6Var2 = rk6Var7;
                        uu5 uu5Var18 = uu5Var2;
                        roc.a(sncVarH7, qncVar, et5Var17, null, null, gt5Var17, fj3Var, nj3VarL4, et5Var, null, null, null, null, uu5Var18, (i19 & 458752) | 384, 0, 7704);
                        uu5 uu5Var19 = uu5Var18;
                        uu5Var19.v();
                        uu5Var3 = uu5Var19;
                    }
                    qh9VarK = k(e4aVar6);
                    if (qh9VarK == null) {
                        uu5Var3.i0(-1115364446);
                        uu5Var3.v();
                        rk6Var4 = rk6Var2;
                        obj17 = obj14;
                        uu5Var4 = uu5Var3;
                    } else {
                        Map map8 = qh9VarK.j;
                        uu5Var3.i0(-1115364445);
                        snc sncVarH8 = qncVar.h(qh9VarK);
                        objT2 = uu5Var3.T();
                        obj15 = obj14;
                        obj16 = objT2;
                        if (objT2 == obj15) {
                            Object sl1Var15 = new sl1(e4aVar6, (byte) 23);
                            uu5Var3.t0(sl1Var15);
                            obj16 = sl1Var15;
                        }
                        et5 et5Var18 = (et5) obj16;
                        String str11111 = qh9VarK.a;
                        String str11112 = qh9VarK.c;
                        Integer num10 = qh9VarK.d;
                        String str11113 = qh9VarK.f;
                        String str11114 = qh9VarK.e;
                        Double d8 = qh9VarK.h;
                        String str11115 = qh9VarK.m;
                        String str11116 = (String) map8.get(zs6Var5);
                        str2 = (String) map8.get(zs6Var4);
                        if (str2 != null) {
                            numH1 = edg.H0(str2);
                        } else {
                            numH1 = null;
                        }
                        String str11117 = (String) map8.get(zs6Var);
                        str3 = (String) map8.get(zs6.w);
                        if (str3 != null) {
                            numH2 = edg.H0(str3);
                        } else {
                            numH2 = null;
                        }
                        nj3 nj3VarM4 = sy1.M(d8, num10, numH1, numH2, str11111, str11112, str11113, str11114, str11115, str11116, str11117);
                        if (h(r12).F) {
                            rk6Var3 = rk6Var2;
                            uu5Var3.i0(447747495);
                            uu5Var3.v();
                            et5Var2 = null;
                        } else {
                            rk6Var3 = rk6Var2;
                            uu5Var3.i0(447747495);
                            uu5Var3.v();
                            et5Var2 = null;
                        }
                        uu5 uu5Var110 = uu5Var3;
                        obj17 = obj15;
                        rk6Var4 = rk6Var3;
                        roc.a(sncVarH8, qncVar, et5Var18, null, null, gt5Var17, fj3Var, nj3VarM4, et5Var2, null, null, null, null, uu5Var110, 384 | (i19 & 458752), 0, 7704);
                        uu5 uu5Var111 = uu5Var110;
                        uu5Var111.v();
                        uu5Var4 = uu5Var111;
                    }
                    tl8.b(fj3Var, uu5Var4, 0);
                    et5Var3 = (et5) uu5Var4.k(lch.b);
                    if (lch.d(h(e4aVar3).a0, zA, ((Boolean) ((et5) uu5Var4.k(lch.d)).b()).booleanValue())) {
                        uu5Var4.i0(-1113574443);
                        zG = uu5Var4.g(et5Var3);
                        Object objT513 = uu5Var4.T();
                        Object obj512 = obj17;
                        if (zG) {
                            b3 = 2;
                            Object dk1Var6 = new dk1(et5Var3, null, b3);
                            uu5Var4.t0(dk1Var6);
                            obj18 = dk1Var6;
                        } else {
                            b3 = 2;
                            Object dk1Var7 = new dk1(et5Var3, null, b3);
                            uu5Var4.t0(dk1Var7);
                            obj18 = dk1Var7;
                        }
                        jn4.h((ut5) obj18, uu5Var4, woi.a);
                        rk6Var5 = rk6Var4;
                        zI = uu5Var4.i(rk6Var5);
                        Object objT514 = uu5Var4.T();
                        obj19 = objT514;
                        if (zI) {
                            Object ni6Var10 = new ni6(rk6Var5, b3);
                            uu5Var4.t0(ni6Var10);
                            obj19 = ni6Var10;
                        } else {
                            Object ni6Var11 = new ni6(rk6Var5, b3);
                            uu5Var4.t0(ni6Var11);
                            obj19 = ni6Var11;
                        }
                        et5 et5Var19 = (et5) obj19;
                        zI2 = uu5Var4.i(objA0);
                        Object objT515 = uu5Var4.T();
                        obj20 = objT515;
                        if (zI2) {
                            Object bf0Var6 = new bf0(objA0, (byte) 19);
                            uu5Var4.t0(bf0Var6);
                            obj20 = bf0Var6;
                        } else {
                            Object bf0Var7 = new bf0(objA0, (byte) 19);
                            uu5Var4.t0(bf0Var7);
                            obj20 = bf0Var7;
                        }
                        yg7.l(et5Var19, (et5) obj20, uu5Var4, 0);
                        uu5Var4.v();
                    } else {
                        uu5Var4.i0(-1113256352);
                        uu5Var4.v();
                    }
                    gt5Var8 = gt5Var16;
                    ooeVar5 = ooeVar14;
                    gt5Var10 = gt5Var12;
                    gt5Var7 = gt5Var13;
                    gt5Var9 = gt5Var17;
                    ooeVar6 = ooeVar12;
                    dwgVar3 = dwgVar6;
                    break;
                case 4:
                    byte b22 = 10;
                    uu5Var5.i0(1349241699);
                    jqf jqfVar = h(e4aVar3).h;
                    boolean zI20 = uu5Var5.i(rk6Var7);
                    Object objT63 = uu5Var5.T();
                    Object obj66 = objT63;
                    if (zI20 || objT63 == obj21) {
                        final byte b23 = 4;
                        Object obj67 = new gt5() { // from class: xi6
                            @Override // defpackage.gt5
                            public final Object j(Object obj513) {
                                byte b110 = b23;
                                woi woiVar = woi.a;
                                rk6 rk6Var8 = rk6Var7;
                                switch (b110) {
                                    case 0:
                                        rk6Var8.C(new wg6(((Boolean) obj513).booleanValue()));
                                        break;
                                    case 1:
                                        na4 na4Var2 = (na4) obj513;
                                        na4Var2.getClass();
                                        rk6Var8.C(new rf6(na4Var2));
                                        break;
                                    case 2:
                                        zb4 zb4Var2 = (zb4) obj513;
                                        zb4Var2.getClass();
                                        rk6Var8.C(new vf6(zb4Var2));
                                        break;
                                    case 3:
                                        e84 e84Var2 = (e84) obj513;
                                        e84Var2.getClass();
                                        rk6Var8.C(new mf6(e84Var2));
                                        break;
                                    case 4:
                                        jqf jqfVar2 = (jqf) obj513;
                                        jqfVar2.getClass();
                                        rk6Var8.C(new xf6(jqfVar2));
                                        break;
                                    case 5:
                                        jqf jqfVar3 = (jqf) obj513;
                                        jqfVar3.getClass();
                                        rk6Var8.C(new yf6(jqfVar3));
                                        break;
                                    case 6:
                                        jqf jqfVar4 = (jqf) obj513;
                                        jqfVar4.getClass();
                                        rk6Var8.C(new wf6(jqfVar4));
                                        break;
                                    case 7:
                                        List list6 = (List) obj513;
                                        list6.getClass();
                                        rk6Var8.C(new qf6(list6));
                                        break;
                                    case 8:
                                        List list7 = (List) obj513;
                                        list7.getClass();
                                        rk6Var8.C(new tf6(list7));
                                        break;
                                    case 9:
                                        List list8 = (List) obj513;
                                        list8.getClass();
                                        rk6Var8.C(new kf6(list8));
                                        break;
                                    case 10:
                                        rc5 rc5Var2 = (rc5) obj513;
                                        rc5Var2.getClass();
                                        rk6Var8.C(new pf6(rc5Var2));
                                        break;
                                    case 11:
                                        rc5 rc5Var3 = (rc5) obj513;
                                        rc5Var3.getClass();
                                        rk6Var8.C(new sf6(rc5Var3));
                                        break;
                                    case 12:
                                        ma4 ma4Var = (ma4) obj513;
                                        ma4Var.getClass();
                                        rk6Var8.C(new of6(ma4Var));
                                        break;
                                    default:
                                        la4 la4Var = (la4) obj513;
                                        la4Var.getClass();
                                        rk6Var8.C(new nf6(la4Var));
                                        break;
                                }
                                return woiVar;
                            }
                        };
                        uu5Var5.t0(obj67);
                        obj66 = obj67;
                    }
                    gt5 gt5Var24 = (gt5) obj66;
                    Object objT64 = uu5Var5.T();
                    Object obj68 = objT64;
                    if (objT64 == obj21) {
                        Object sl1Var16 = new sl1(e4aVar4, b22);
                        uu5Var5.t0(sl1Var16);
                        obj68 = sl1Var16;
                    }
                    ick.p(jqfVar, gt5Var24, (et5) obj68, uu5Var5, 384);
                    uu5Var5.v();
                    uu5Var2 = uu5Var5;
                    qh9VarJ = j(e4aVar5);
                    zs6Var = zs6.z;
                    zs6Var2 = zs6.v;
                    zs6Var3 = zs6.u;
                    if (qh9VarJ == null) {
                        uu5Var2.i0(-1116656185);
                        uu5Var2.v();
                        zs6Var4 = zs6Var2;
                        zs6Var5 = zs6Var3;
                        obj14 = obj21;
                        rk6Var2 = rk6Var7;
                        fj3Var = fj3Var2;
                        qncVar = qncVar2;
                        uu5Var3 = uu5Var2;
                    } else {
                        Map map9 = qh9VarJ.j;
                        uu5Var2.i0(-1116656184);
                        snc sncVarH9 = qncVar2.h(qh9VarJ);
                        objT = uu5Var2.T();
                        obj13 = objT;
                        if (objT == obj21) {
                            Object sl1Var17 = new sl1(e4aVar5, (byte) 22);
                            uu5Var2.t0(sl1Var17);
                            obj13 = sl1Var17;
                        }
                        et5 et5Var110 = (et5) obj13;
                        String str11118 = qh9VarJ.a;
                        String str11119 = qh9VarJ.c;
                        Integer num11 = qh9VarJ.d;
                        String str29 = qh9VarJ.f;
                        String str210 = qh9VarJ.e;
                        Double d9 = qh9VarJ.h;
                        String str211 = qh9VarJ.m;
                        String str111110 = (String) map9.get(zs6Var3);
                        str = (String) map9.get(zs6Var2);
                        if (str != null) {
                            numH0 = edg.H0(str);
                        } else {
                            numH0 = null;
                        }
                        nj3 nj3VarL5 = sy1.L(str11118, str11119, num11, str29, str210, d9, str211, str111110, numH0, (String) map9.get(zs6Var));
                        if (h(e4aVar3).F) {
                            uu5Var2.i0(198400646);
                            uu5Var2.v();
                            et5Var = null;
                        } else {
                            uu5Var2.i0(198400646);
                            uu5Var2.v();
                            et5Var = null;
                        }
                        qncVar = qncVar2;
                        zs6Var4 = zs6Var2;
                        zs6Var5 = zs6Var3;
                        fj3Var = fj3Var2;
                        obj14 = obj21;
                        rk6Var2 = rk6Var7;
                        uu5 uu5Var112 = uu5Var2;
                        roc.a(sncVarH9, qncVar, et5Var110, null, null, gt5Var17, fj3Var, nj3VarL5, et5Var, null, null, null, null, uu5Var112, (i19 & 458752) | 384, 0, 7704);
                        uu5 uu5Var113 = uu5Var112;
                        uu5Var113.v();
                        uu5Var3 = uu5Var113;
                    }
                    qh9VarK = k(e4aVar6);
                    if (qh9VarK == null) {
                        uu5Var3.i0(-1115364446);
                        uu5Var3.v();
                        rk6Var4 = rk6Var2;
                        obj17 = obj14;
                        uu5Var4 = uu5Var3;
                    } else {
                        Map map10 = qh9VarK.j;
                        uu5Var3.i0(-1115364445);
                        snc sncVarH10 = qncVar.h(qh9VarK);
                        objT2 = uu5Var3.T();
                        obj15 = obj14;
                        obj16 = objT2;
                        if (objT2 == obj15) {
                            Object sl1Var18 = new sl1(e4aVar6, (byte) 23);
                            uu5Var3.t0(sl1Var18);
                            obj16 = sl1Var18;
                        }
                        et5 et5Var111 = (et5) obj16;
                        String str111111 = qh9VarK.a;
                        String str111112 = qh9VarK.c;
                        Integer num12 = qh9VarK.d;
                        String str111113 = qh9VarK.f;
                        String str111114 = qh9VarK.e;
                        Double d10 = qh9VarK.h;
                        String str111115 = qh9VarK.m;
                        String str111116 = (String) map10.get(zs6Var5);
                        str2 = (String) map10.get(zs6Var4);
                        if (str2 != null) {
                            numH1 = edg.H0(str2);
                        } else {
                            numH1 = null;
                        }
                        String str111117 = (String) map10.get(zs6Var);
                        str3 = (String) map10.get(zs6.w);
                        if (str3 != null) {
                            numH2 = edg.H0(str3);
                        } else {
                            numH2 = null;
                        }
                        nj3 nj3VarM5 = sy1.M(d10, num12, numH1, numH2, str111111, str111112, str111113, str111114, str111115, str111116, str111117);
                        if (h(r12).F) {
                            rk6Var3 = rk6Var2;
                            uu5Var3.i0(447747495);
                            uu5Var3.v();
                            et5Var2 = null;
                        } else {
                            rk6Var3 = rk6Var2;
                            uu5Var3.i0(447747495);
                            uu5Var3.v();
                            et5Var2 = null;
                        }
                        uu5 uu5Var114 = uu5Var3;
                        obj17 = obj15;
                        rk6Var4 = rk6Var3;
                        roc.a(sncVarH10, qncVar, et5Var111, null, null, gt5Var17, fj3Var, nj3VarM5, et5Var2, null, null, null, null, uu5Var114, 384 | (i19 & 458752), 0, 7704);
                        uu5 uu5Var115 = uu5Var114;
                        uu5Var115.v();
                        uu5Var4 = uu5Var115;
                    }
                    tl8.b(fj3Var, uu5Var4, 0);
                    et5Var3 = (et5) uu5Var4.k(lch.b);
                    if (lch.d(h(e4aVar3).a0, zA, ((Boolean) ((et5) uu5Var4.k(lch.d)).b()).booleanValue())) {
                        uu5Var4.i0(-1113574443);
                        zG = uu5Var4.g(et5Var3);
                        Object objT516 = uu5Var4.T();
                        Object obj513 = obj17;
                        if (zG) {
                            b3 = 2;
                            Object dk1Var8 = new dk1(et5Var3, null, b3);
                            uu5Var4.t0(dk1Var8);
                            obj18 = dk1Var8;
                        } else {
                            b3 = 2;
                            Object dk1Var9 = new dk1(et5Var3, null, b3);
                            uu5Var4.t0(dk1Var9);
                            obj18 = dk1Var9;
                        }
                        jn4.h((ut5) obj18, uu5Var4, woi.a);
                        rk6Var5 = rk6Var4;
                        zI = uu5Var4.i(rk6Var5);
                        Object objT517 = uu5Var4.T();
                        obj19 = objT517;
                        if (zI) {
                            Object ni6Var12 = new ni6(rk6Var5, b3);
                            uu5Var4.t0(ni6Var12);
                            obj19 = ni6Var12;
                        } else {
                            Object ni6Var13 = new ni6(rk6Var5, b3);
                            uu5Var4.t0(ni6Var13);
                            obj19 = ni6Var13;
                        }
                        et5 et5Var112 = (et5) obj19;
                        zI2 = uu5Var4.i(objA0);
                        Object objT518 = uu5Var4.T();
                        obj20 = objT518;
                        if (zI2) {
                            Object bf0Var8 = new bf0(objA0, (byte) 19);
                            uu5Var4.t0(bf0Var8);
                            obj20 = bf0Var8;
                        } else {
                            Object bf0Var9 = new bf0(objA0, (byte) 19);
                            uu5Var4.t0(bf0Var9);
                            obj20 = bf0Var9;
                        }
                        yg7.l(et5Var112, (et5) obj20, uu5Var4, 0);
                        uu5Var4.v();
                    } else {
                        uu5Var4.i0(-1113256352);
                        uu5Var4.v();
                    }
                    gt5Var8 = gt5Var16;
                    ooeVar5 = ooeVar14;
                    gt5Var10 = gt5Var12;
                    gt5Var7 = gt5Var13;
                    gt5Var9 = gt5Var17;
                    ooeVar6 = ooeVar12;
                    dwgVar3 = dwgVar6;
                    break;
                case 5:
                    byte b24 = 11;
                    uu5Var5.i0(1349251681);
                    jqf jqfVar2 = h(e4aVar3).i;
                    boolean zI21 = uu5Var5.i(rk6Var7);
                    Object objT65 = uu5Var5.T();
                    Object obj69 = objT65;
                    if (zI21 || objT65 == obj21) {
                        final byte b25 = 5;
                        Object obj70 = new gt5() { // from class: xi6
                            @Override // defpackage.gt5
                            public final Object j(Object obj514) {
                                byte b110 = b25;
                                woi woiVar = woi.a;
                                rk6 rk6Var8 = rk6Var7;
                                switch (b110) {
                                    case 0:
                                        rk6Var8.C(new wg6(((Boolean) obj514).booleanValue()));
                                        break;
                                    case 1:
                                        na4 na4Var2 = (na4) obj514;
                                        na4Var2.getClass();
                                        rk6Var8.C(new rf6(na4Var2));
                                        break;
                                    case 2:
                                        zb4 zb4Var2 = (zb4) obj514;
                                        zb4Var2.getClass();
                                        rk6Var8.C(new vf6(zb4Var2));
                                        break;
                                    case 3:
                                        e84 e84Var2 = (e84) obj514;
                                        e84Var2.getClass();
                                        rk6Var8.C(new mf6(e84Var2));
                                        break;
                                    case 4:
                                        jqf jqfVar3 = (jqf) obj514;
                                        jqfVar3.getClass();
                                        rk6Var8.C(new xf6(jqfVar3));
                                        break;
                                    case 5:
                                        jqf jqfVar4 = (jqf) obj514;
                                        jqfVar4.getClass();
                                        rk6Var8.C(new yf6(jqfVar4));
                                        break;
                                    case 6:
                                        jqf jqfVar5 = (jqf) obj514;
                                        jqfVar5.getClass();
                                        rk6Var8.C(new wf6(jqfVar5));
                                        break;
                                    case 7:
                                        List list6 = (List) obj514;
                                        list6.getClass();
                                        rk6Var8.C(new qf6(list6));
                                        break;
                                    case 8:
                                        List list7 = (List) obj514;
                                        list7.getClass();
                                        rk6Var8.C(new tf6(list7));
                                        break;
                                    case 9:
                                        List list8 = (List) obj514;
                                        list8.getClass();
                                        rk6Var8.C(new kf6(list8));
                                        break;
                                    case 10:
                                        rc5 rc5Var2 = (rc5) obj514;
                                        rc5Var2.getClass();
                                        rk6Var8.C(new pf6(rc5Var2));
                                        break;
                                    case 11:
                                        rc5 rc5Var3 = (rc5) obj514;
                                        rc5Var3.getClass();
                                        rk6Var8.C(new sf6(rc5Var3));
                                        break;
                                    case 12:
                                        ma4 ma4Var = (ma4) obj514;
                                        ma4Var.getClass();
                                        rk6Var8.C(new of6(ma4Var));
                                        break;
                                    default:
                                        la4 la4Var = (la4) obj514;
                                        la4Var.getClass();
                                        rk6Var8.C(new nf6(la4Var));
                                        break;
                                }
                                return woiVar;
                            }
                        };
                        uu5Var5.t0(obj70);
                        obj69 = obj70;
                    }
                    gt5 gt5Var25 = (gt5) obj69;
                    Object objT66 = uu5Var5.T();
                    Object obj71 = objT66;
                    if (objT66 == obj21) {
                        Object sl1Var19 = new sl1(e4aVar4, b24);
                        uu5Var5.t0(sl1Var19);
                        obj71 = sl1Var19;
                    }
                    ick.p(jqfVar2, gt5Var25, (et5) obj71, uu5Var5, 384);
                    uu5Var5.v();
                    uu5Var2 = uu5Var5;
                    qh9VarJ = j(e4aVar5);
                    zs6Var = zs6.z;
                    zs6Var2 = zs6.v;
                    zs6Var3 = zs6.u;
                    if (qh9VarJ == null) {
                        uu5Var2.i0(-1116656185);
                        uu5Var2.v();
                        zs6Var4 = zs6Var2;
                        zs6Var5 = zs6Var3;
                        obj14 = obj21;
                        rk6Var2 = rk6Var7;
                        fj3Var = fj3Var2;
                        qncVar = qncVar2;
                        uu5Var3 = uu5Var2;
                    } else {
                        Map map11 = qh9VarJ.j;
                        uu5Var2.i0(-1116656184);
                        snc sncVarH11 = qncVar2.h(qh9VarJ);
                        objT = uu5Var2.T();
                        obj13 = objT;
                        if (objT == obj21) {
                            Object sl1Var110 = new sl1(e4aVar5, (byte) 22);
                            uu5Var2.t0(sl1Var110);
                            obj13 = sl1Var110;
                        }
                        et5 et5Var113 = (et5) obj13;
                        String str111118 = qh9VarJ.a;
                        String str111119 = qh9VarJ.c;
                        Integer num13 = qh9VarJ.d;
                        String str212 = qh9VarJ.f;
                        String str213 = qh9VarJ.e;
                        Double d11 = qh9VarJ.h;
                        String str214 = qh9VarJ.m;
                        String str1111110 = (String) map11.get(zs6Var3);
                        str = (String) map11.get(zs6Var2);
                        if (str != null) {
                            numH0 = edg.H0(str);
                        } else {
                            numH0 = null;
                        }
                        nj3 nj3VarL6 = sy1.L(str111118, str111119, num13, str212, str213, d11, str214, str1111110, numH0, (String) map11.get(zs6Var));
                        if (h(e4aVar3).F) {
                            uu5Var2.i0(198400646);
                            uu5Var2.v();
                            et5Var = null;
                        } else {
                            uu5Var2.i0(198400646);
                            uu5Var2.v();
                            et5Var = null;
                        }
                        qncVar = qncVar2;
                        zs6Var4 = zs6Var2;
                        zs6Var5 = zs6Var3;
                        fj3Var = fj3Var2;
                        obj14 = obj21;
                        rk6Var2 = rk6Var7;
                        uu5 uu5Var116 = uu5Var2;
                        roc.a(sncVarH11, qncVar, et5Var113, null, null, gt5Var17, fj3Var, nj3VarL6, et5Var, null, null, null, null, uu5Var116, (i19 & 458752) | 384, 0, 7704);
                        uu5 uu5Var117 = uu5Var116;
                        uu5Var117.v();
                        uu5Var3 = uu5Var117;
                    }
                    qh9VarK = k(e4aVar6);
                    if (qh9VarK == null) {
                        uu5Var3.i0(-1115364446);
                        uu5Var3.v();
                        rk6Var4 = rk6Var2;
                        obj17 = obj14;
                        uu5Var4 = uu5Var3;
                    } else {
                        Map map12 = qh9VarK.j;
                        uu5Var3.i0(-1115364445);
                        snc sncVarH12 = qncVar.h(qh9VarK);
                        objT2 = uu5Var3.T();
                        obj15 = obj14;
                        obj16 = objT2;
                        if (objT2 == obj15) {
                            Object sl1Var111 = new sl1(e4aVar6, (byte) 23);
                            uu5Var3.t0(sl1Var111);
                            obj16 = sl1Var111;
                        }
                        et5 et5Var114 = (et5) obj16;
                        String str1111111 = qh9VarK.a;
                        String str1111112 = qh9VarK.c;
                        Integer num14 = qh9VarK.d;
                        String str1111113 = qh9VarK.f;
                        String str1111114 = qh9VarK.e;
                        Double d12 = qh9VarK.h;
                        String str1111115 = qh9VarK.m;
                        String str1111116 = (String) map12.get(zs6Var5);
                        str2 = (String) map12.get(zs6Var4);
                        if (str2 != null) {
                            numH1 = edg.H0(str2);
                        } else {
                            numH1 = null;
                        }
                        String str1111117 = (String) map12.get(zs6Var);
                        str3 = (String) map12.get(zs6.w);
                        if (str3 != null) {
                            numH2 = edg.H0(str3);
                        } else {
                            numH2 = null;
                        }
                        nj3 nj3VarM6 = sy1.M(d12, num14, numH1, numH2, str1111111, str1111112, str1111113, str1111114, str1111115, str1111116, str1111117);
                        if (h(r12).F) {
                            rk6Var3 = rk6Var2;
                            uu5Var3.i0(447747495);
                            uu5Var3.v();
                            et5Var2 = null;
                        } else {
                            rk6Var3 = rk6Var2;
                            uu5Var3.i0(447747495);
                            uu5Var3.v();
                            et5Var2 = null;
                        }
                        uu5 uu5Var118 = uu5Var3;
                        obj17 = obj15;
                        rk6Var4 = rk6Var3;
                        roc.a(sncVarH12, qncVar, et5Var114, null, null, gt5Var17, fj3Var, nj3VarM6, et5Var2, null, null, null, null, uu5Var118, 384 | (i19 & 458752), 0, 7704);
                        uu5 uu5Var119 = uu5Var118;
                        uu5Var119.v();
                        uu5Var4 = uu5Var119;
                    }
                    tl8.b(fj3Var, uu5Var4, 0);
                    et5Var3 = (et5) uu5Var4.k(lch.b);
                    if (lch.d(h(e4aVar3).a0, zA, ((Boolean) ((et5) uu5Var4.k(lch.d)).b()).booleanValue())) {
                        uu5Var4.i0(-1113574443);
                        zG = uu5Var4.g(et5Var3);
                        Object objT519 = uu5Var4.T();
                        Object obj514 = obj17;
                        if (zG) {
                            b3 = 2;
                            Object dk1Var10 = new dk1(et5Var3, null, b3);
                            uu5Var4.t0(dk1Var10);
                            obj18 = dk1Var10;
                        } else {
                            b3 = 2;
                            Object dk1Var11 = new dk1(et5Var3, null, b3);
                            uu5Var4.t0(dk1Var11);
                            obj18 = dk1Var11;
                        }
                        jn4.h((ut5) obj18, uu5Var4, woi.a);
                        rk6Var5 = rk6Var4;
                        zI = uu5Var4.i(rk6Var5);
                        Object objT5110 = uu5Var4.T();
                        obj19 = objT5110;
                        if (zI) {
                            Object ni6Var14 = new ni6(rk6Var5, b3);
                            uu5Var4.t0(ni6Var14);
                            obj19 = ni6Var14;
                        } else {
                            Object ni6Var15 = new ni6(rk6Var5, b3);
                            uu5Var4.t0(ni6Var15);
                            obj19 = ni6Var15;
                        }
                        et5 et5Var115 = (et5) obj19;
                        zI2 = uu5Var4.i(objA0);
                        Object objT5111 = uu5Var4.T();
                        obj20 = objT5111;
                        if (zI2) {
                            Object bf0Var10 = new bf0(objA0, (byte) 19);
                            uu5Var4.t0(bf0Var10);
                            obj20 = bf0Var10;
                        } else {
                            Object bf0Var11 = new bf0(objA0, (byte) 19);
                            uu5Var4.t0(bf0Var11);
                            obj20 = bf0Var11;
                        }
                        yg7.l(et5Var115, (et5) obj20, uu5Var4, 0);
                        uu5Var4.v();
                    } else {
                        uu5Var4.i0(-1113256352);
                        uu5Var4.v();
                    }
                    gt5Var8 = gt5Var16;
                    ooeVar5 = ooeVar14;
                    gt5Var10 = gt5Var12;
                    gt5Var7 = gt5Var13;
                    gt5Var9 = gt5Var17;
                    ooeVar6 = ooeVar12;
                    dwgVar3 = dwgVar6;
                    break;
                case 6:
                    byte b26 = 12;
                    uu5Var5.i0(1349261635);
                    jqf jqfVar3 = h(e4aVar3).j;
                    boolean zI22 = uu5Var5.i(rk6Var7);
                    Object objT67 = uu5Var5.T();
                    Object obj72 = objT67;
                    if (zI22 || objT67 == obj21) {
                        Object obj73 = new gt5() { // from class: xi6
                            @Override // defpackage.gt5
                            public final Object j(Object obj515) {
                                byte b110 = b13;
                                woi woiVar = woi.a;
                                rk6 rk6Var8 = rk6Var7;
                                switch (b110) {
                                    case 0:
                                        rk6Var8.C(new wg6(((Boolean) obj515).booleanValue()));
                                        break;
                                    case 1:
                                        na4 na4Var2 = (na4) obj515;
                                        na4Var2.getClass();
                                        rk6Var8.C(new rf6(na4Var2));
                                        break;
                                    case 2:
                                        zb4 zb4Var2 = (zb4) obj515;
                                        zb4Var2.getClass();
                                        rk6Var8.C(new vf6(zb4Var2));
                                        break;
                                    case 3:
                                        e84 e84Var2 = (e84) obj515;
                                        e84Var2.getClass();
                                        rk6Var8.C(new mf6(e84Var2));
                                        break;
                                    case 4:
                                        jqf jqfVar4 = (jqf) obj515;
                                        jqfVar4.getClass();
                                        rk6Var8.C(new xf6(jqfVar4));
                                        break;
                                    case 5:
                                        jqf jqfVar5 = (jqf) obj515;
                                        jqfVar5.getClass();
                                        rk6Var8.C(new yf6(jqfVar5));
                                        break;
                                    case 6:
                                        jqf jqfVar6 = (jqf) obj515;
                                        jqfVar6.getClass();
                                        rk6Var8.C(new wf6(jqfVar6));
                                        break;
                                    case 7:
                                        List list6 = (List) obj515;
                                        list6.getClass();
                                        rk6Var8.C(new qf6(list6));
                                        break;
                                    case 8:
                                        List list7 = (List) obj515;
                                        list7.getClass();
                                        rk6Var8.C(new tf6(list7));
                                        break;
                                    case 9:
                                        List list8 = (List) obj515;
                                        list8.getClass();
                                        rk6Var8.C(new kf6(list8));
                                        break;
                                    case 10:
                                        rc5 rc5Var2 = (rc5) obj515;
                                        rc5Var2.getClass();
                                        rk6Var8.C(new pf6(rc5Var2));
                                        break;
                                    case 11:
                                        rc5 rc5Var3 = (rc5) obj515;
                                        rc5Var3.getClass();
                                        rk6Var8.C(new sf6(rc5Var3));
                                        break;
                                    case 12:
                                        ma4 ma4Var = (ma4) obj515;
                                        ma4Var.getClass();
                                        rk6Var8.C(new of6(ma4Var));
                                        break;
                                    default:
                                        la4 la4Var = (la4) obj515;
                                        la4Var.getClass();
                                        rk6Var8.C(new nf6(la4Var));
                                        break;
                                }
                                return woiVar;
                            }
                        };
                        uu5Var5.t0(obj73);
                        obj72 = obj73;
                    }
                    gt5 gt5Var26 = (gt5) obj72;
                    Object objT68 = uu5Var5.T();
                    Object obj74 = objT68;
                    if (objT68 == obj21) {
                        Object sl1Var20 = new sl1(e4aVar4, b26);
                        uu5Var5.t0(sl1Var20);
                        obj74 = sl1Var20;
                    }
                    ick.p(jqfVar3, gt5Var26, (et5) obj74, uu5Var5, 384);
                    uu5Var5.v();
                    uu5Var2 = uu5Var5;
                    qh9VarJ = j(e4aVar5);
                    zs6Var = zs6.z;
                    zs6Var2 = zs6.v;
                    zs6Var3 = zs6.u;
                    if (qh9VarJ == null) {
                        uu5Var2.i0(-1116656185);
                        uu5Var2.v();
                        zs6Var4 = zs6Var2;
                        zs6Var5 = zs6Var3;
                        obj14 = obj21;
                        rk6Var2 = rk6Var7;
                        fj3Var = fj3Var2;
                        qncVar = qncVar2;
                        uu5Var3 = uu5Var2;
                    } else {
                        Map map13 = qh9VarJ.j;
                        uu5Var2.i0(-1116656184);
                        snc sncVarH13 = qncVar2.h(qh9VarJ);
                        objT = uu5Var2.T();
                        obj13 = objT;
                        if (objT == obj21) {
                            Object sl1Var112 = new sl1(e4aVar5, (byte) 22);
                            uu5Var2.t0(sl1Var112);
                            obj13 = sl1Var112;
                        }
                        et5 et5Var116 = (et5) obj13;
                        String str1111118 = qh9VarJ.a;
                        String str1111119 = qh9VarJ.c;
                        Integer num15 = qh9VarJ.d;
                        String str215 = qh9VarJ.f;
                        String str216 = qh9VarJ.e;
                        Double d13 = qh9VarJ.h;
                        String str217 = qh9VarJ.m;
                        String str11111110 = (String) map13.get(zs6Var3);
                        str = (String) map13.get(zs6Var2);
                        if (str != null) {
                            numH0 = edg.H0(str);
                        } else {
                            numH0 = null;
                        }
                        nj3 nj3VarL7 = sy1.L(str1111118, str1111119, num15, str215, str216, d13, str217, str11111110, numH0, (String) map13.get(zs6Var));
                        if (h(e4aVar3).F) {
                            uu5Var2.i0(198400646);
                            uu5Var2.v();
                            et5Var = null;
                        } else {
                            uu5Var2.i0(198400646);
                            uu5Var2.v();
                            et5Var = null;
                        }
                        qncVar = qncVar2;
                        zs6Var4 = zs6Var2;
                        zs6Var5 = zs6Var3;
                        fj3Var = fj3Var2;
                        obj14 = obj21;
                        rk6Var2 = rk6Var7;
                        uu5 uu5Var1110 = uu5Var2;
                        roc.a(sncVarH13, qncVar, et5Var116, null, null, gt5Var17, fj3Var, nj3VarL7, et5Var, null, null, null, null, uu5Var1110, (i19 & 458752) | 384, 0, 7704);
                        uu5 uu5Var1111 = uu5Var1110;
                        uu5Var1111.v();
                        uu5Var3 = uu5Var1111;
                    }
                    qh9VarK = k(e4aVar6);
                    if (qh9VarK == null) {
                        uu5Var3.i0(-1115364446);
                        uu5Var3.v();
                        rk6Var4 = rk6Var2;
                        obj17 = obj14;
                        uu5Var4 = uu5Var3;
                    } else {
                        Map map14 = qh9VarK.j;
                        uu5Var3.i0(-1115364445);
                        snc sncVarH14 = qncVar.h(qh9VarK);
                        objT2 = uu5Var3.T();
                        obj15 = obj14;
                        obj16 = objT2;
                        if (objT2 == obj15) {
                            Object sl1Var113 = new sl1(e4aVar6, (byte) 23);
                            uu5Var3.t0(sl1Var113);
                            obj16 = sl1Var113;
                        }
                        et5 et5Var117 = (et5) obj16;
                        String str11111111 = qh9VarK.a;
                        String str11111112 = qh9VarK.c;
                        Integer num16 = qh9VarK.d;
                        String str11111113 = qh9VarK.f;
                        String str11111114 = qh9VarK.e;
                        Double d14 = qh9VarK.h;
                        String str11111115 = qh9VarK.m;
                        String str11111116 = (String) map14.get(zs6Var5);
                        str2 = (String) map14.get(zs6Var4);
                        if (str2 != null) {
                            numH1 = edg.H0(str2);
                        } else {
                            numH1 = null;
                        }
                        String str11111117 = (String) map14.get(zs6Var);
                        str3 = (String) map14.get(zs6.w);
                        if (str3 != null) {
                            numH2 = edg.H0(str3);
                        } else {
                            numH2 = null;
                        }
                        nj3 nj3VarM7 = sy1.M(d14, num16, numH1, numH2, str11111111, str11111112, str11111113, str11111114, str11111115, str11111116, str11111117);
                        if (h(r12).F) {
                            rk6Var3 = rk6Var2;
                            uu5Var3.i0(447747495);
                            uu5Var3.v();
                            et5Var2 = null;
                        } else {
                            rk6Var3 = rk6Var2;
                            uu5Var3.i0(447747495);
                            uu5Var3.v();
                            et5Var2 = null;
                        }
                        uu5 uu5Var1112 = uu5Var3;
                        obj17 = obj15;
                        rk6Var4 = rk6Var3;
                        roc.a(sncVarH14, qncVar, et5Var117, null, null, gt5Var17, fj3Var, nj3VarM7, et5Var2, null, null, null, null, uu5Var1112, 384 | (i19 & 458752), 0, 7704);
                        uu5 uu5Var1113 = uu5Var1112;
                        uu5Var1113.v();
                        uu5Var4 = uu5Var1113;
                    }
                    tl8.b(fj3Var, uu5Var4, 0);
                    et5Var3 = (et5) uu5Var4.k(lch.b);
                    if (lch.d(h(e4aVar3).a0, zA, ((Boolean) ((et5) uu5Var4.k(lch.d)).b()).booleanValue())) {
                        uu5Var4.i0(-1113574443);
                        zG = uu5Var4.g(et5Var3);
                        Object objT5112 = uu5Var4.T();
                        Object obj515 = obj17;
                        if (zG) {
                            b3 = 2;
                            Object dk1Var12 = new dk1(et5Var3, null, b3);
                            uu5Var4.t0(dk1Var12);
                            obj18 = dk1Var12;
                        } else {
                            b3 = 2;
                            Object dk1Var13 = new dk1(et5Var3, null, b3);
                            uu5Var4.t0(dk1Var13);
                            obj18 = dk1Var13;
                        }
                        jn4.h((ut5) obj18, uu5Var4, woi.a);
                        rk6Var5 = rk6Var4;
                        zI = uu5Var4.i(rk6Var5);
                        Object objT5113 = uu5Var4.T();
                        obj19 = objT5113;
                        if (zI) {
                            Object ni6Var16 = new ni6(rk6Var5, b3);
                            uu5Var4.t0(ni6Var16);
                            obj19 = ni6Var16;
                        } else {
                            Object ni6Var17 = new ni6(rk6Var5, b3);
                            uu5Var4.t0(ni6Var17);
                            obj19 = ni6Var17;
                        }
                        et5 et5Var118 = (et5) obj19;
                        zI2 = uu5Var4.i(objA0);
                        Object objT5114 = uu5Var4.T();
                        obj20 = objT5114;
                        if (zI2) {
                            Object bf0Var12 = new bf0(objA0, (byte) 19);
                            uu5Var4.t0(bf0Var12);
                            obj20 = bf0Var12;
                        } else {
                            Object bf0Var13 = new bf0(objA0, (byte) 19);
                            uu5Var4.t0(bf0Var13);
                            obj20 = bf0Var13;
                        }
                        yg7.l(et5Var118, (et5) obj20, uu5Var4, 0);
                        uu5Var4.v();
                    } else {
                        uu5Var4.i0(-1113256352);
                        uu5Var4.v();
                    }
                    gt5Var8 = gt5Var16;
                    ooeVar5 = ooeVar14;
                    gt5Var10 = gt5Var12;
                    gt5Var7 = gt5Var13;
                    gt5Var9 = gt5Var17;
                    ooeVar6 = ooeVar12;
                    dwgVar3 = dwgVar6;
                    break;
                case 7:
                    byte b27 = 13;
                    uu5Var5.i0(1349271253);
                    mx6 mx6Var6 = h(e4aVar3).G;
                    mx6 mx6Var7 = h(e4aVar3).m;
                    boolean z4 = h(e4aVar3).Q;
                    boolean zI23 = uu5Var5.i(rk6Var7);
                    Object objT69 = uu5Var5.T();
                    Object obj75 = objT69;
                    if (zI23 || objT69 == obj21) {
                        Object obj76 = new gt5() { // from class: xi6
                            @Override // defpackage.gt5
                            public final Object j(Object obj516) {
                                byte b110 = b14;
                                woi woiVar = woi.a;
                                rk6 rk6Var8 = rk6Var7;
                                switch (b110) {
                                    case 0:
                                        rk6Var8.C(new wg6(((Boolean) obj516).booleanValue()));
                                        break;
                                    case 1:
                                        na4 na4Var2 = (na4) obj516;
                                        na4Var2.getClass();
                                        rk6Var8.C(new rf6(na4Var2));
                                        break;
                                    case 2:
                                        zb4 zb4Var2 = (zb4) obj516;
                                        zb4Var2.getClass();
                                        rk6Var8.C(new vf6(zb4Var2));
                                        break;
                                    case 3:
                                        e84 e84Var2 = (e84) obj516;
                                        e84Var2.getClass();
                                        rk6Var8.C(new mf6(e84Var2));
                                        break;
                                    case 4:
                                        jqf jqfVar4 = (jqf) obj516;
                                        jqfVar4.getClass();
                                        rk6Var8.C(new xf6(jqfVar4));
                                        break;
                                    case 5:
                                        jqf jqfVar5 = (jqf) obj516;
                                        jqfVar5.getClass();
                                        rk6Var8.C(new yf6(jqfVar5));
                                        break;
                                    case 6:
                                        jqf jqfVar6 = (jqf) obj516;
                                        jqfVar6.getClass();
                                        rk6Var8.C(new wf6(jqfVar6));
                                        break;
                                    case 7:
                                        List list6 = (List) obj516;
                                        list6.getClass();
                                        rk6Var8.C(new qf6(list6));
                                        break;
                                    case 8:
                                        List list7 = (List) obj516;
                                        list7.getClass();
                                        rk6Var8.C(new tf6(list7));
                                        break;
                                    case 9:
                                        List list8 = (List) obj516;
                                        list8.getClass();
                                        rk6Var8.C(new kf6(list8));
                                        break;
                                    case 10:
                                        rc5 rc5Var2 = (rc5) obj516;
                                        rc5Var2.getClass();
                                        rk6Var8.C(new pf6(rc5Var2));
                                        break;
                                    case 11:
                                        rc5 rc5Var3 = (rc5) obj516;
                                        rc5Var3.getClass();
                                        rk6Var8.C(new sf6(rc5Var3));
                                        break;
                                    case 12:
                                        ma4 ma4Var = (ma4) obj516;
                                        ma4Var.getClass();
                                        rk6Var8.C(new of6(ma4Var));
                                        break;
                                    default:
                                        la4 la4Var = (la4) obj516;
                                        la4Var.getClass();
                                        rk6Var8.C(new nf6(la4Var));
                                        break;
                                }
                                return woiVar;
                            }
                        };
                        uu5Var5.t0(obj76);
                        obj75 = obj76;
                    }
                    gt5 gt5Var27 = (gt5) obj75;
                    Object objT70 = uu5Var5.T();
                    Object obj77 = objT70;
                    if (objT70 == obj21) {
                        Object sl1Var21 = new sl1(e4aVar4, b27);
                        uu5Var5.t0(sl1Var21);
                        obj77 = sl1Var21;
                    }
                    ick.f(mx6Var6, mx6Var7, z4, gt5Var27, (et5) obj77, true, uu5Var, 221184, 0);
                    uu5 uu5Var20 = uu5Var;
                    uu5Var20.v();
                    uu5Var2 = uu5Var20;
                    qh9VarJ = j(e4aVar5);
                    zs6Var = zs6.z;
                    zs6Var2 = zs6.v;
                    zs6Var3 = zs6.u;
                    if (qh9VarJ == null) {
                        uu5Var2.i0(-1116656185);
                        uu5Var2.v();
                        zs6Var4 = zs6Var2;
                        zs6Var5 = zs6Var3;
                        obj14 = obj21;
                        rk6Var2 = rk6Var7;
                        fj3Var = fj3Var2;
                        qncVar = qncVar2;
                        uu5Var3 = uu5Var2;
                    } else {
                        Map map15 = qh9VarJ.j;
                        uu5Var2.i0(-1116656184);
                        snc sncVarH15 = qncVar2.h(qh9VarJ);
                        objT = uu5Var2.T();
                        obj13 = objT;
                        if (objT == obj21) {
                            Object sl1Var114 = new sl1(e4aVar5, (byte) 22);
                            uu5Var2.t0(sl1Var114);
                            obj13 = sl1Var114;
                        }
                        et5 et5Var119 = (et5) obj13;
                        String str11111118 = qh9VarJ.a;
                        String str11111119 = qh9VarJ.c;
                        Integer num17 = qh9VarJ.d;
                        String str218 = qh9VarJ.f;
                        String str219 = qh9VarJ.e;
                        Double d15 = qh9VarJ.h;
                        String str2110 = qh9VarJ.m;
                        String str111111110 = (String) map15.get(zs6Var3);
                        str = (String) map15.get(zs6Var2);
                        if (str != null) {
                            numH0 = edg.H0(str);
                        } else {
                            numH0 = null;
                        }
                        nj3 nj3VarL8 = sy1.L(str11111118, str11111119, num17, str218, str219, d15, str2110, str111111110, numH0, (String) map15.get(zs6Var));
                        if (h(e4aVar3).F) {
                            uu5Var2.i0(198400646);
                            uu5Var2.v();
                            et5Var = null;
                        } else {
                            uu5Var2.i0(198400646);
                            uu5Var2.v();
                            et5Var = null;
                        }
                        qncVar = qncVar2;
                        zs6Var4 = zs6Var2;
                        zs6Var5 = zs6Var3;
                        fj3Var = fj3Var2;
                        obj14 = obj21;
                        rk6Var2 = rk6Var7;
                        uu5 uu5Var1114 = uu5Var2;
                        roc.a(sncVarH15, qncVar, et5Var119, null, null, gt5Var17, fj3Var, nj3VarL8, et5Var, null, null, null, null, uu5Var1114, (i19 & 458752) | 384, 0, 7704);
                        uu5 uu5Var1115 = uu5Var1114;
                        uu5Var1115.v();
                        uu5Var3 = uu5Var1115;
                    }
                    qh9VarK = k(e4aVar6);
                    if (qh9VarK == null) {
                        uu5Var3.i0(-1115364446);
                        uu5Var3.v();
                        rk6Var4 = rk6Var2;
                        obj17 = obj14;
                        uu5Var4 = uu5Var3;
                    } else {
                        Map map16 = qh9VarK.j;
                        uu5Var3.i0(-1115364445);
                        snc sncVarH16 = qncVar.h(qh9VarK);
                        objT2 = uu5Var3.T();
                        obj15 = obj14;
                        obj16 = objT2;
                        if (objT2 == obj15) {
                            Object sl1Var115 = new sl1(e4aVar6, (byte) 23);
                            uu5Var3.t0(sl1Var115);
                            obj16 = sl1Var115;
                        }
                        et5 et5Var1110 = (et5) obj16;
                        String str111111111 = qh9VarK.a;
                        String str111111112 = qh9VarK.c;
                        Integer num18 = qh9VarK.d;
                        String str111111113 = qh9VarK.f;
                        String str111111114 = qh9VarK.e;
                        Double d16 = qh9VarK.h;
                        String str111111115 = qh9VarK.m;
                        String str111111116 = (String) map16.get(zs6Var5);
                        str2 = (String) map16.get(zs6Var4);
                        if (str2 != null) {
                            numH1 = edg.H0(str2);
                        } else {
                            numH1 = null;
                        }
                        String str111111117 = (String) map16.get(zs6Var);
                        str3 = (String) map16.get(zs6.w);
                        if (str3 != null) {
                            numH2 = edg.H0(str3);
                        } else {
                            numH2 = null;
                        }
                        nj3 nj3VarM8 = sy1.M(d16, num18, numH1, numH2, str111111111, str111111112, str111111113, str111111114, str111111115, str111111116, str111111117);
                        if (h(r12).F) {
                            rk6Var3 = rk6Var2;
                            uu5Var3.i0(447747495);
                            uu5Var3.v();
                            et5Var2 = null;
                        } else {
                            rk6Var3 = rk6Var2;
                            uu5Var3.i0(447747495);
                            uu5Var3.v();
                            et5Var2 = null;
                        }
                        uu5 uu5Var1116 = uu5Var3;
                        obj17 = obj15;
                        rk6Var4 = rk6Var3;
                        roc.a(sncVarH16, qncVar, et5Var1110, null, null, gt5Var17, fj3Var, nj3VarM8, et5Var2, null, null, null, null, uu5Var1116, 384 | (i19 & 458752), 0, 7704);
                        uu5 uu5Var1117 = uu5Var1116;
                        uu5Var1117.v();
                        uu5Var4 = uu5Var1117;
                    }
                    tl8.b(fj3Var, uu5Var4, 0);
                    et5Var3 = (et5) uu5Var4.k(lch.b);
                    if (lch.d(h(e4aVar3).a0, zA, ((Boolean) ((et5) uu5Var4.k(lch.d)).b()).booleanValue())) {
                        uu5Var4.i0(-1113574443);
                        zG = uu5Var4.g(et5Var3);
                        Object objT5115 = uu5Var4.T();
                        Object obj516 = obj17;
                        if (zG) {
                            b3 = 2;
                            Object dk1Var14 = new dk1(et5Var3, null, b3);
                            uu5Var4.t0(dk1Var14);
                            obj18 = dk1Var14;
                        } else {
                            b3 = 2;
                            Object dk1Var15 = new dk1(et5Var3, null, b3);
                            uu5Var4.t0(dk1Var15);
                            obj18 = dk1Var15;
                        }
                        jn4.h((ut5) obj18, uu5Var4, woi.a);
                        rk6Var5 = rk6Var4;
                        zI = uu5Var4.i(rk6Var5);
                        Object objT5116 = uu5Var4.T();
                        obj19 = objT5116;
                        if (zI) {
                            Object ni6Var18 = new ni6(rk6Var5, b3);
                            uu5Var4.t0(ni6Var18);
                            obj19 = ni6Var18;
                        } else {
                            Object ni6Var19 = new ni6(rk6Var5, b3);
                            uu5Var4.t0(ni6Var19);
                            obj19 = ni6Var19;
                        }
                        et5 et5Var1111 = (et5) obj19;
                        zI2 = uu5Var4.i(objA0);
                        Object objT5117 = uu5Var4.T();
                        obj20 = objT5117;
                        if (zI2) {
                            Object bf0Var14 = new bf0(objA0, (byte) 19);
                            uu5Var4.t0(bf0Var14);
                            obj20 = bf0Var14;
                        } else {
                            Object bf0Var15 = new bf0(objA0, (byte) 19);
                            uu5Var4.t0(bf0Var15);
                            obj20 = bf0Var15;
                        }
                        yg7.l(et5Var1111, (et5) obj20, uu5Var4, 0);
                        uu5Var4.v();
                    } else {
                        uu5Var4.i0(-1113256352);
                        uu5Var4.v();
                    }
                    gt5Var8 = gt5Var16;
                    ooeVar5 = ooeVar14;
                    gt5Var10 = gt5Var12;
                    gt5Var7 = gt5Var13;
                    gt5Var9 = gt5Var17;
                    ooeVar6 = ooeVar12;
                    dwgVar3 = dwgVar6;
                    break;
                case 8:
                    uu5Var5.i0(1349283377);
                    mx6 mx6Var8 = h(e4aVar3).H;
                    mx6 mx6Var9 = h(e4aVar3).n;
                    boolean z5 = h(e4aVar3).R;
                    boolean zI24 = uu5Var5.i(rk6Var7);
                    Object objT71 = uu5Var5.T();
                    Object obj78 = objT71;
                    if (zI24 || objT71 == obj21) {
                        Object obj79 = new gt5() { // from class: xi6
                            @Override // defpackage.gt5
                            public final Object j(Object obj517) {
                                byte b110 = b16;
                                woi woiVar = woi.a;
                                rk6 rk6Var8 = rk6Var7;
                                switch (b110) {
                                    case 0:
                                        rk6Var8.C(new wg6(((Boolean) obj517).booleanValue()));
                                        break;
                                    case 1:
                                        na4 na4Var2 = (na4) obj517;
                                        na4Var2.getClass();
                                        rk6Var8.C(new rf6(na4Var2));
                                        break;
                                    case 2:
                                        zb4 zb4Var2 = (zb4) obj517;
                                        zb4Var2.getClass();
                                        rk6Var8.C(new vf6(zb4Var2));
                                        break;
                                    case 3:
                                        e84 e84Var2 = (e84) obj517;
                                        e84Var2.getClass();
                                        rk6Var8.C(new mf6(e84Var2));
                                        break;
                                    case 4:
                                        jqf jqfVar4 = (jqf) obj517;
                                        jqfVar4.getClass();
                                        rk6Var8.C(new xf6(jqfVar4));
                                        break;
                                    case 5:
                                        jqf jqfVar5 = (jqf) obj517;
                                        jqfVar5.getClass();
                                        rk6Var8.C(new yf6(jqfVar5));
                                        break;
                                    case 6:
                                        jqf jqfVar6 = (jqf) obj517;
                                        jqfVar6.getClass();
                                        rk6Var8.C(new wf6(jqfVar6));
                                        break;
                                    case 7:
                                        List list6 = (List) obj517;
                                        list6.getClass();
                                        rk6Var8.C(new qf6(list6));
                                        break;
                                    case 8:
                                        List list7 = (List) obj517;
                                        list7.getClass();
                                        rk6Var8.C(new tf6(list7));
                                        break;
                                    case 9:
                                        List list8 = (List) obj517;
                                        list8.getClass();
                                        rk6Var8.C(new kf6(list8));
                                        break;
                                    case 10:
                                        rc5 rc5Var2 = (rc5) obj517;
                                        rc5Var2.getClass();
                                        rk6Var8.C(new pf6(rc5Var2));
                                        break;
                                    case 11:
                                        rc5 rc5Var3 = (rc5) obj517;
                                        rc5Var3.getClass();
                                        rk6Var8.C(new sf6(rc5Var3));
                                        break;
                                    case 12:
                                        ma4 ma4Var = (ma4) obj517;
                                        ma4Var.getClass();
                                        rk6Var8.C(new of6(ma4Var));
                                        break;
                                    default:
                                        la4 la4Var = (la4) obj517;
                                        la4Var.getClass();
                                        rk6Var8.C(new nf6(la4Var));
                                        break;
                                }
                                return woiVar;
                            }
                        };
                        uu5Var5.t0(obj79);
                        obj78 = obj79;
                    }
                    gt5 gt5Var28 = (gt5) obj78;
                    Object objT72 = uu5Var5.T();
                    Object obj80 = objT72;
                    if (objT72 == obj21) {
                        Object sl1Var22 = new sl1(e4aVar4, (byte) 14);
                        uu5Var5.t0(sl1Var22);
                        obj80 = sl1Var22;
                    }
                    ick.f(mx6Var8, mx6Var9, z5, gt5Var28, (et5) obj80, true, uu5Var, 221184, 0);
                    uu5 uu5Var21 = uu5Var;
                    uu5Var21.v();
                    uu5Var2 = uu5Var21;
                    qh9VarJ = j(e4aVar5);
                    zs6Var = zs6.z;
                    zs6Var2 = zs6.v;
                    zs6Var3 = zs6.u;
                    if (qh9VarJ == null) {
                        uu5Var2.i0(-1116656185);
                        uu5Var2.v();
                        zs6Var4 = zs6Var2;
                        zs6Var5 = zs6Var3;
                        obj14 = obj21;
                        rk6Var2 = rk6Var7;
                        fj3Var = fj3Var2;
                        qncVar = qncVar2;
                        uu5Var3 = uu5Var2;
                    } else {
                        Map map17 = qh9VarJ.j;
                        uu5Var2.i0(-1116656184);
                        snc sncVarH17 = qncVar2.h(qh9VarJ);
                        objT = uu5Var2.T();
                        obj13 = objT;
                        if (objT == obj21) {
                            Object sl1Var116 = new sl1(e4aVar5, (byte) 22);
                            uu5Var2.t0(sl1Var116);
                            obj13 = sl1Var116;
                        }
                        et5 et5Var1112 = (et5) obj13;
                        String str111111118 = qh9VarJ.a;
                        String str111111119 = qh9VarJ.c;
                        Integer num19 = qh9VarJ.d;
                        String str2111 = qh9VarJ.f;
                        String str2112 = qh9VarJ.e;
                        Double d17 = qh9VarJ.h;
                        String str2113 = qh9VarJ.m;
                        String str1111111110 = (String) map17.get(zs6Var3);
                        str = (String) map17.get(zs6Var2);
                        if (str != null) {
                            numH0 = edg.H0(str);
                        } else {
                            numH0 = null;
                        }
                        nj3 nj3VarL9 = sy1.L(str111111118, str111111119, num19, str2111, str2112, d17, str2113, str1111111110, numH0, (String) map17.get(zs6Var));
                        if (h(e4aVar3).F) {
                            uu5Var2.i0(198400646);
                            uu5Var2.v();
                            et5Var = null;
                        } else {
                            uu5Var2.i0(198400646);
                            uu5Var2.v();
                            et5Var = null;
                        }
                        qncVar = qncVar2;
                        zs6Var4 = zs6Var2;
                        zs6Var5 = zs6Var3;
                        fj3Var = fj3Var2;
                        obj14 = obj21;
                        rk6Var2 = rk6Var7;
                        uu5 uu5Var1118 = uu5Var2;
                        roc.a(sncVarH17, qncVar, et5Var1112, null, null, gt5Var17, fj3Var, nj3VarL9, et5Var, null, null, null, null, uu5Var1118, (i19 & 458752) | 384, 0, 7704);
                        uu5 uu5Var1119 = uu5Var1118;
                        uu5Var1119.v();
                        uu5Var3 = uu5Var1119;
                    }
                    qh9VarK = k(e4aVar6);
                    if (qh9VarK == null) {
                        uu5Var3.i0(-1115364446);
                        uu5Var3.v();
                        rk6Var4 = rk6Var2;
                        obj17 = obj14;
                        uu5Var4 = uu5Var3;
                    } else {
                        Map map18 = qh9VarK.j;
                        uu5Var3.i0(-1115364445);
                        snc sncVarH18 = qncVar.h(qh9VarK);
                        objT2 = uu5Var3.T();
                        obj15 = obj14;
                        obj16 = objT2;
                        if (objT2 == obj15) {
                            Object sl1Var117 = new sl1(e4aVar6, (byte) 23);
                            uu5Var3.t0(sl1Var117);
                            obj16 = sl1Var117;
                        }
                        et5 et5Var1113 = (et5) obj16;
                        String str1111111111 = qh9VarK.a;
                        String str1111111112 = qh9VarK.c;
                        Integer num110 = qh9VarK.d;
                        String str1111111113 = qh9VarK.f;
                        String str1111111114 = qh9VarK.e;
                        Double d18 = qh9VarK.h;
                        String str1111111115 = qh9VarK.m;
                        String str1111111116 = (String) map18.get(zs6Var5);
                        str2 = (String) map18.get(zs6Var4);
                        if (str2 != null) {
                            numH1 = edg.H0(str2);
                        } else {
                            numH1 = null;
                        }
                        String str1111111117 = (String) map18.get(zs6Var);
                        str3 = (String) map18.get(zs6.w);
                        if (str3 != null) {
                            numH2 = edg.H0(str3);
                        } else {
                            numH2 = null;
                        }
                        nj3 nj3VarM9 = sy1.M(d18, num110, numH1, numH2, str1111111111, str1111111112, str1111111113, str1111111114, str1111111115, str1111111116, str1111111117);
                        if (h(r12).F) {
                            rk6Var3 = rk6Var2;
                            uu5Var3.i0(447747495);
                            uu5Var3.v();
                            et5Var2 = null;
                        } else {
                            rk6Var3 = rk6Var2;
                            uu5Var3.i0(447747495);
                            uu5Var3.v();
                            et5Var2 = null;
                        }
                        uu5 uu5Var11110 = uu5Var3;
                        obj17 = obj15;
                        rk6Var4 = rk6Var3;
                        roc.a(sncVarH18, qncVar, et5Var1113, null, null, gt5Var17, fj3Var, nj3VarM9, et5Var2, null, null, null, null, uu5Var11110, 384 | (i19 & 458752), 0, 7704);
                        uu5 uu5Var11111 = uu5Var11110;
                        uu5Var11111.v();
                        uu5Var4 = uu5Var11111;
                    }
                    tl8.b(fj3Var, uu5Var4, 0);
                    et5Var3 = (et5) uu5Var4.k(lch.b);
                    if (lch.d(h(e4aVar3).a0, zA, ((Boolean) ((et5) uu5Var4.k(lch.d)).b()).booleanValue())) {
                        uu5Var4.i0(-1113574443);
                        zG = uu5Var4.g(et5Var3);
                        Object objT5118 = uu5Var4.T();
                        Object obj517 = obj17;
                        if (zG) {
                            b3 = 2;
                            Object dk1Var16 = new dk1(et5Var3, null, b3);
                            uu5Var4.t0(dk1Var16);
                            obj18 = dk1Var16;
                        } else {
                            b3 = 2;
                            Object dk1Var17 = new dk1(et5Var3, null, b3);
                            uu5Var4.t0(dk1Var17);
                            obj18 = dk1Var17;
                        }
                        jn4.h((ut5) obj18, uu5Var4, woi.a);
                        rk6Var5 = rk6Var4;
                        zI = uu5Var4.i(rk6Var5);
                        Object objT5119 = uu5Var4.T();
                        obj19 = objT5119;
                        if (zI) {
                            Object ni6Var110 = new ni6(rk6Var5, b3);
                            uu5Var4.t0(ni6Var110);
                            obj19 = ni6Var110;
                        } else {
                            Object ni6Var111 = new ni6(rk6Var5, b3);
                            uu5Var4.t0(ni6Var111);
                            obj19 = ni6Var111;
                        }
                        et5 et5Var1114 = (et5) obj19;
                        zI2 = uu5Var4.i(objA0);
                        Object objT51110 = uu5Var4.T();
                        obj20 = objT51110;
                        if (zI2) {
                            Object bf0Var16 = new bf0(objA0, (byte) 19);
                            uu5Var4.t0(bf0Var16);
                            obj20 = bf0Var16;
                        } else {
                            Object bf0Var17 = new bf0(objA0, (byte) 19);
                            uu5Var4.t0(bf0Var17);
                            obj20 = bf0Var17;
                        }
                        yg7.l(et5Var1114, (et5) obj20, uu5Var4, 0);
                        uu5Var4.v();
                    } else {
                        uu5Var4.i0(-1113256352);
                        uu5Var4.v();
                    }
                    gt5Var8 = gt5Var16;
                    ooeVar5 = ooeVar14;
                    gt5Var10 = gt5Var12;
                    gt5Var7 = gt5Var13;
                    gt5Var9 = gt5Var17;
                    ooeVar6 = ooeVar12;
                    dwgVar3 = dwgVar6;
                    break;
                case 9:
                    uu5Var5.i0(1349295382);
                    mx6 mx6Var10 = h(e4aVar3).K;
                    mx6 mx6Var11 = h(e4aVar3).o;
                    boolean z6 = h(e4aVar3).S;
                    boolean zI25 = uu5Var5.i(rk6Var7);
                    Object objT73 = uu5Var5.T();
                    Object obj81 = objT73;
                    if (zI25 || objT73 == obj21) {
                        Object obj82 = new gt5() { // from class: xi6
                            @Override // defpackage.gt5
                            public final Object j(Object obj518) {
                                byte b110 = b15;
                                woi woiVar = woi.a;
                                rk6 rk6Var8 = rk6Var7;
                                switch (b110) {
                                    case 0:
                                        rk6Var8.C(new wg6(((Boolean) obj518).booleanValue()));
                                        break;
                                    case 1:
                                        na4 na4Var2 = (na4) obj518;
                                        na4Var2.getClass();
                                        rk6Var8.C(new rf6(na4Var2));
                                        break;
                                    case 2:
                                        zb4 zb4Var2 = (zb4) obj518;
                                        zb4Var2.getClass();
                                        rk6Var8.C(new vf6(zb4Var2));
                                        break;
                                    case 3:
                                        e84 e84Var2 = (e84) obj518;
                                        e84Var2.getClass();
                                        rk6Var8.C(new mf6(e84Var2));
                                        break;
                                    case 4:
                                        jqf jqfVar4 = (jqf) obj518;
                                        jqfVar4.getClass();
                                        rk6Var8.C(new xf6(jqfVar4));
                                        break;
                                    case 5:
                                        jqf jqfVar5 = (jqf) obj518;
                                        jqfVar5.getClass();
                                        rk6Var8.C(new yf6(jqfVar5));
                                        break;
                                    case 6:
                                        jqf jqfVar6 = (jqf) obj518;
                                        jqfVar6.getClass();
                                        rk6Var8.C(new wf6(jqfVar6));
                                        break;
                                    case 7:
                                        List list6 = (List) obj518;
                                        list6.getClass();
                                        rk6Var8.C(new qf6(list6));
                                        break;
                                    case 8:
                                        List list7 = (List) obj518;
                                        list7.getClass();
                                        rk6Var8.C(new tf6(list7));
                                        break;
                                    case 9:
                                        List list8 = (List) obj518;
                                        list8.getClass();
                                        rk6Var8.C(new kf6(list8));
                                        break;
                                    case 10:
                                        rc5 rc5Var2 = (rc5) obj518;
                                        rc5Var2.getClass();
                                        rk6Var8.C(new pf6(rc5Var2));
                                        break;
                                    case 11:
                                        rc5 rc5Var3 = (rc5) obj518;
                                        rc5Var3.getClass();
                                        rk6Var8.C(new sf6(rc5Var3));
                                        break;
                                    case 12:
                                        ma4 ma4Var = (ma4) obj518;
                                        ma4Var.getClass();
                                        rk6Var8.C(new of6(ma4Var));
                                        break;
                                    default:
                                        la4 la4Var = (la4) obj518;
                                        la4Var.getClass();
                                        rk6Var8.C(new nf6(la4Var));
                                        break;
                                }
                                return woiVar;
                            }
                        };
                        uu5Var5.t0(obj82);
                        obj81 = obj82;
                    }
                    gt5 gt5Var29 = (gt5) obj81;
                    Object objT74 = uu5Var5.T();
                    Object obj83 = objT74;
                    if (objT74 == obj21) {
                        Object sl1Var23 = new sl1(e4aVar4, (byte) 15);
                        uu5Var5.t0(sl1Var23);
                        obj83 = sl1Var23;
                    }
                    ick.f(mx6Var10, mx6Var11, z6, gt5Var29, (et5) obj83, false, uu5Var, 24576, 32);
                    uu5 uu5Var22 = uu5Var;
                    uu5Var22.v();
                    uu5Var2 = uu5Var22;
                    qh9VarJ = j(e4aVar5);
                    zs6Var = zs6.z;
                    zs6Var2 = zs6.v;
                    zs6Var3 = zs6.u;
                    if (qh9VarJ == null) {
                        uu5Var2.i0(-1116656185);
                        uu5Var2.v();
                        zs6Var4 = zs6Var2;
                        zs6Var5 = zs6Var3;
                        obj14 = obj21;
                        rk6Var2 = rk6Var7;
                        fj3Var = fj3Var2;
                        qncVar = qncVar2;
                        uu5Var3 = uu5Var2;
                    } else {
                        Map map19 = qh9VarJ.j;
                        uu5Var2.i0(-1116656184);
                        snc sncVarH19 = qncVar2.h(qh9VarJ);
                        objT = uu5Var2.T();
                        obj13 = objT;
                        if (objT == obj21) {
                            Object sl1Var118 = new sl1(e4aVar5, (byte) 22);
                            uu5Var2.t0(sl1Var118);
                            obj13 = sl1Var118;
                        }
                        et5 et5Var1115 = (et5) obj13;
                        String str1111111118 = qh9VarJ.a;
                        String str1111111119 = qh9VarJ.c;
                        Integer num111 = qh9VarJ.d;
                        String str2114 = qh9VarJ.f;
                        String str2115 = qh9VarJ.e;
                        Double d19 = qh9VarJ.h;
                        String str2116 = qh9VarJ.m;
                        String str11111111110 = (String) map19.get(zs6Var3);
                        str = (String) map19.get(zs6Var2);
                        if (str != null) {
                            numH0 = edg.H0(str);
                        } else {
                            numH0 = null;
                        }
                        nj3 nj3VarL10 = sy1.L(str1111111118, str1111111119, num111, str2114, str2115, d19, str2116, str11111111110, numH0, (String) map19.get(zs6Var));
                        if (h(e4aVar3).F) {
                            uu5Var2.i0(198400646);
                            uu5Var2.v();
                            et5Var = null;
                        } else {
                            uu5Var2.i0(198400646);
                            uu5Var2.v();
                            et5Var = null;
                        }
                        qncVar = qncVar2;
                        zs6Var4 = zs6Var2;
                        zs6Var5 = zs6Var3;
                        fj3Var = fj3Var2;
                        obj14 = obj21;
                        rk6Var2 = rk6Var7;
                        uu5 uu5Var11112 = uu5Var2;
                        roc.a(sncVarH19, qncVar, et5Var1115, null, null, gt5Var17, fj3Var, nj3VarL10, et5Var, null, null, null, null, uu5Var11112, (i19 & 458752) | 384, 0, 7704);
                        uu5 uu5Var11113 = uu5Var11112;
                        uu5Var11113.v();
                        uu5Var3 = uu5Var11113;
                    }
                    qh9VarK = k(e4aVar6);
                    if (qh9VarK == null) {
                        uu5Var3.i0(-1115364446);
                        uu5Var3.v();
                        rk6Var4 = rk6Var2;
                        obj17 = obj14;
                        uu5Var4 = uu5Var3;
                    } else {
                        Map map110 = qh9VarK.j;
                        uu5Var3.i0(-1115364445);
                        snc sncVarH110 = qncVar.h(qh9VarK);
                        objT2 = uu5Var3.T();
                        obj15 = obj14;
                        obj16 = objT2;
                        if (objT2 == obj15) {
                            Object sl1Var119 = new sl1(e4aVar6, (byte) 23);
                            uu5Var3.t0(sl1Var119);
                            obj16 = sl1Var119;
                        }
                        et5 et5Var1116 = (et5) obj16;
                        String str11111111111 = qh9VarK.a;
                        String str11111111112 = qh9VarK.c;
                        Integer num112 = qh9VarK.d;
                        String str11111111113 = qh9VarK.f;
                        String str11111111114 = qh9VarK.e;
                        Double d110 = qh9VarK.h;
                        String str11111111115 = qh9VarK.m;
                        String str11111111116 = (String) map110.get(zs6Var5);
                        str2 = (String) map110.get(zs6Var4);
                        if (str2 != null) {
                            numH1 = edg.H0(str2);
                        } else {
                            numH1 = null;
                        }
                        String str11111111117 = (String) map110.get(zs6Var);
                        str3 = (String) map110.get(zs6.w);
                        if (str3 != null) {
                            numH2 = edg.H0(str3);
                        } else {
                            numH2 = null;
                        }
                        nj3 nj3VarM10 = sy1.M(d110, num112, numH1, numH2, str11111111111, str11111111112, str11111111113, str11111111114, str11111111115, str11111111116, str11111111117);
                        if (h(r12).F) {
                            rk6Var3 = rk6Var2;
                            uu5Var3.i0(447747495);
                            uu5Var3.v();
                            et5Var2 = null;
                        } else {
                            rk6Var3 = rk6Var2;
                            uu5Var3.i0(447747495);
                            uu5Var3.v();
                            et5Var2 = null;
                        }
                        uu5 uu5Var11114 = uu5Var3;
                        obj17 = obj15;
                        rk6Var4 = rk6Var3;
                        roc.a(sncVarH110, qncVar, et5Var1116, null, null, gt5Var17, fj3Var, nj3VarM10, et5Var2, null, null, null, null, uu5Var11114, 384 | (i19 & 458752), 0, 7704);
                        uu5 uu5Var11115 = uu5Var11114;
                        uu5Var11115.v();
                        uu5Var4 = uu5Var11115;
                    }
                    tl8.b(fj3Var, uu5Var4, 0);
                    et5Var3 = (et5) uu5Var4.k(lch.b);
                    if (lch.d(h(e4aVar3).a0, zA, ((Boolean) ((et5) uu5Var4.k(lch.d)).b()).booleanValue())) {
                        uu5Var4.i0(-1113574443);
                        zG = uu5Var4.g(et5Var3);
                        Object objT51111 = uu5Var4.T();
                        Object obj518 = obj17;
                        if (zG) {
                            b3 = 2;
                            Object dk1Var18 = new dk1(et5Var3, null, b3);
                            uu5Var4.t0(dk1Var18);
                            obj18 = dk1Var18;
                        } else {
                            b3 = 2;
                            Object dk1Var19 = new dk1(et5Var3, null, b3);
                            uu5Var4.t0(dk1Var19);
                            obj18 = dk1Var19;
                        }
                        jn4.h((ut5) obj18, uu5Var4, woi.a);
                        rk6Var5 = rk6Var4;
                        zI = uu5Var4.i(rk6Var5);
                        Object objT51112 = uu5Var4.T();
                        obj19 = objT51112;
                        if (zI) {
                            Object ni6Var112 = new ni6(rk6Var5, b3);
                            uu5Var4.t0(ni6Var112);
                            obj19 = ni6Var112;
                        } else {
                            Object ni6Var113 = new ni6(rk6Var5, b3);
                            uu5Var4.t0(ni6Var113);
                            obj19 = ni6Var113;
                        }
                        et5 et5Var1117 = (et5) obj19;
                        zI2 = uu5Var4.i(objA0);
                        Object objT51113 = uu5Var4.T();
                        obj20 = objT51113;
                        if (zI2) {
                            Object bf0Var18 = new bf0(objA0, (byte) 19);
                            uu5Var4.t0(bf0Var18);
                            obj20 = bf0Var18;
                        } else {
                            Object bf0Var19 = new bf0(objA0, (byte) 19);
                            uu5Var4.t0(bf0Var19);
                            obj20 = bf0Var19;
                        }
                        yg7.l(et5Var1117, (et5) obj20, uu5Var4, 0);
                        uu5Var4.v();
                    } else {
                        uu5Var4.i0(-1113256352);
                        uu5Var4.v();
                    }
                    gt5Var8 = gt5Var16;
                    ooeVar5 = ooeVar14;
                    gt5Var10 = gt5Var12;
                    gt5Var7 = gt5Var13;
                    gt5Var9 = gt5Var17;
                    ooeVar6 = ooeVar12;
                    dwgVar3 = dwgVar6;
                    break;
                case 10:
                    uu5Var5.i0(-1121155431);
                    boolean z7 = ql2.N0(qx3Var4.k(), list5) == tj6Var2 ? 1 : i8;
                    uj6 uj6VarH = h(e4aVar3);
                    mx6 mx6Var12 = z7 != 0 ? uj6VarH.M : uj6VarH.L;
                    String str30 = h(e4aVar3).N;
                    uj6 uj6VarH2 = h(e4aVar3);
                    if (z7 != 0) {
                        mx6Var = uj6VarH2.q;
                        z2 = h(e4aVar3).P;
                    } else {
                        mx6Var = uj6VarH2.p;
                        z2 = h(e4aVar3).O;
                    }
                    boolean zI26 = uu5Var5.i(rk6Var7) | uu5Var5.h(z7);
                    Object objT75 = uu5Var5.T();
                    Object obj84 = objT75;
                    if (zI26 || objT75 == obj21) {
                        Object zu0Var = new zu0(rk6Var7, z7, (byte) 1);
                        uu5Var5.t0(zu0Var);
                        obj84 = zu0Var;
                    }
                    gt5 gt5Var30 = (gt5) obj84;
                    Object objT76 = uu5Var5.T();
                    Object obj85 = objT76;
                    if (objT76 == obj21) {
                        Object sl1Var24 = new sl1(e4aVar4, (byte) 16);
                        uu5Var5.t0(sl1Var24);
                        obj85 = sl1Var24;
                    }
                    ick.m(mx6Var12, str30, z7, mx6Var, z2, gt5Var30, (et5) obj85, uu5Var5, 1572864);
                    uu5 uu5Var23 = uu5Var5;
                    uu5Var23.v();
                    uu5Var2 = uu5Var23;
                    qh9VarJ = j(e4aVar5);
                    zs6Var = zs6.z;
                    zs6Var2 = zs6.v;
                    zs6Var3 = zs6.u;
                    if (qh9VarJ == null) {
                        uu5Var2.i0(-1116656185);
                        uu5Var2.v();
                        zs6Var4 = zs6Var2;
                        zs6Var5 = zs6Var3;
                        obj14 = obj21;
                        rk6Var2 = rk6Var7;
                        fj3Var = fj3Var2;
                        qncVar = qncVar2;
                        uu5Var3 = uu5Var2;
                    } else {
                        Map map111 = qh9VarJ.j;
                        uu5Var2.i0(-1116656184);
                        snc sncVarH111 = qncVar2.h(qh9VarJ);
                        objT = uu5Var2.T();
                        obj13 = objT;
                        if (objT == obj21) {
                            Object sl1Var1110 = new sl1(e4aVar5, (byte) 22);
                            uu5Var2.t0(sl1Var1110);
                            obj13 = sl1Var1110;
                        }
                        et5 et5Var1118 = (et5) obj13;
                        String str11111111118 = qh9VarJ.a;
                        String str11111111119 = qh9VarJ.c;
                        Integer num113 = qh9VarJ.d;
                        String str2117 = qh9VarJ.f;
                        String str2118 = qh9VarJ.e;
                        Double d111 = qh9VarJ.h;
                        String str2119 = qh9VarJ.m;
                        String str111111111110 = (String) map111.get(zs6Var3);
                        str = (String) map111.get(zs6Var2);
                        if (str != null) {
                            numH0 = edg.H0(str);
                        } else {
                            numH0 = null;
                        }
                        nj3 nj3VarL11 = sy1.L(str11111111118, str11111111119, num113, str2117, str2118, d111, str2119, str111111111110, numH0, (String) map111.get(zs6Var));
                        if (h(e4aVar3).F) {
                            uu5Var2.i0(198400646);
                            uu5Var2.v();
                            et5Var = null;
                        } else {
                            uu5Var2.i0(198400646);
                            uu5Var2.v();
                            et5Var = null;
                        }
                        qncVar = qncVar2;
                        zs6Var4 = zs6Var2;
                        zs6Var5 = zs6Var3;
                        fj3Var = fj3Var2;
                        obj14 = obj21;
                        rk6Var2 = rk6Var7;
                        uu5 uu5Var11116 = uu5Var2;
                        roc.a(sncVarH111, qncVar, et5Var1118, null, null, gt5Var17, fj3Var, nj3VarL11, et5Var, null, null, null, null, uu5Var11116, (i19 & 458752) | 384, 0, 7704);
                        uu5 uu5Var11117 = uu5Var11116;
                        uu5Var11117.v();
                        uu5Var3 = uu5Var11117;
                    }
                    qh9VarK = k(e4aVar6);
                    if (qh9VarK == null) {
                        uu5Var3.i0(-1115364446);
                        uu5Var3.v();
                        rk6Var4 = rk6Var2;
                        obj17 = obj14;
                        uu5Var4 = uu5Var3;
                    } else {
                        Map map112 = qh9VarK.j;
                        uu5Var3.i0(-1115364445);
                        snc sncVarH112 = qncVar.h(qh9VarK);
                        objT2 = uu5Var3.T();
                        obj15 = obj14;
                        obj16 = objT2;
                        if (objT2 == obj15) {
                            Object sl1Var1111 = new sl1(e4aVar6, (byte) 23);
                            uu5Var3.t0(sl1Var1111);
                            obj16 = sl1Var1111;
                        }
                        et5 et5Var1119 = (et5) obj16;
                        String str111111111111 = qh9VarK.a;
                        String str111111111112 = qh9VarK.c;
                        Integer num114 = qh9VarK.d;
                        String str111111111113 = qh9VarK.f;
                        String str111111111114 = qh9VarK.e;
                        Double d112 = qh9VarK.h;
                        String str111111111115 = qh9VarK.m;
                        String str111111111116 = (String) map112.get(zs6Var5);
                        str2 = (String) map112.get(zs6Var4);
                        if (str2 != null) {
                            numH1 = edg.H0(str2);
                        } else {
                            numH1 = null;
                        }
                        String str111111111117 = (String) map112.get(zs6Var);
                        str3 = (String) map112.get(zs6.w);
                        if (str3 != null) {
                            numH2 = edg.H0(str3);
                        } else {
                            numH2 = null;
                        }
                        nj3 nj3VarM11 = sy1.M(d112, num114, numH1, numH2, str111111111111, str111111111112, str111111111113, str111111111114, str111111111115, str111111111116, str111111111117);
                        if (h(r12).F) {
                            rk6Var3 = rk6Var2;
                            uu5Var3.i0(447747495);
                            uu5Var3.v();
                            et5Var2 = null;
                        } else {
                            rk6Var3 = rk6Var2;
                            uu5Var3.i0(447747495);
                            uu5Var3.v();
                            et5Var2 = null;
                        }
                        uu5 uu5Var11118 = uu5Var3;
                        obj17 = obj15;
                        rk6Var4 = rk6Var3;
                        roc.a(sncVarH112, qncVar, et5Var1119, null, null, gt5Var17, fj3Var, nj3VarM11, et5Var2, null, null, null, null, uu5Var11118, 384 | (i19 & 458752), 0, 7704);
                        uu5 uu5Var11119 = uu5Var11118;
                        uu5Var11119.v();
                        uu5Var4 = uu5Var11119;
                    }
                    tl8.b(fj3Var, uu5Var4, 0);
                    et5Var3 = (et5) uu5Var4.k(lch.b);
                    if (lch.d(h(e4aVar3).a0, zA, ((Boolean) ((et5) uu5Var4.k(lch.d)).b()).booleanValue())) {
                        uu5Var4.i0(-1113574443);
                        zG = uu5Var4.g(et5Var3);
                        Object objT51114 = uu5Var4.T();
                        Object obj519 = obj17;
                        if (zG) {
                            b3 = 2;
                            Object dk1Var110 = new dk1(et5Var3, null, b3);
                            uu5Var4.t0(dk1Var110);
                            obj18 = dk1Var110;
                        } else {
                            b3 = 2;
                            Object dk1Var111 = new dk1(et5Var3, null, b3);
                            uu5Var4.t0(dk1Var111);
                            obj18 = dk1Var111;
                        }
                        jn4.h((ut5) obj18, uu5Var4, woi.a);
                        rk6Var5 = rk6Var4;
                        zI = uu5Var4.i(rk6Var5);
                        Object objT51115 = uu5Var4.T();
                        obj19 = objT51115;
                        if (zI) {
                            Object ni6Var114 = new ni6(rk6Var5, b3);
                            uu5Var4.t0(ni6Var114);
                            obj19 = ni6Var114;
                        } else {
                            Object ni6Var115 = new ni6(rk6Var5, b3);
                            uu5Var4.t0(ni6Var115);
                            obj19 = ni6Var115;
                        }
                        et5 et5Var11110 = (et5) obj19;
                        zI2 = uu5Var4.i(objA0);
                        Object objT51116 = uu5Var4.T();
                        obj20 = objT51116;
                        if (zI2) {
                            Object bf0Var110 = new bf0(objA0, (byte) 19);
                            uu5Var4.t0(bf0Var110);
                            obj20 = bf0Var110;
                        } else {
                            Object bf0Var111 = new bf0(objA0, (byte) 19);
                            uu5Var4.t0(bf0Var111);
                            obj20 = bf0Var111;
                        }
                        yg7.l(et5Var11110, (et5) obj20, uu5Var4, 0);
                        uu5Var4.v();
                    } else {
                        uu5Var4.i0(-1113256352);
                        uu5Var4.v();
                    }
                    gt5Var8 = gt5Var16;
                    ooeVar5 = ooeVar14;
                    gt5Var10 = gt5Var12;
                    gt5Var7 = gt5Var13;
                    gt5Var9 = gt5Var17;
                    ooeVar6 = ooeVar12;
                    dwgVar3 = dwgVar6;
                    break;
                case 11:
                    b2 = 19;
                    uu5Var5.i0(-1120204971);
                    boolean z8 = ql2.N0(qx3Var4.k(), list5) == tj6Var ? 1 : i8;
                    uj6 uj6VarH3 = h(e4aVar3);
                    if (z8 != 0) {
                        mx6Var2 = uj6VarH3.I;
                        rc5Var = h(e4aVar3).m0;
                    } else {
                        mx6Var2 = uj6VarH3.J;
                        rc5Var = h(e4aVar3).n0;
                    }
                    mx6 mx6Var13 = rc5Var.k;
                    boolean zI27 = uu5Var5.i(rk6Var7) | uu5Var5.h(z8) | uu5Var5.g(e4aVar3);
                    Object objT77 = uu5Var5.T();
                    Object obj86 = objT77;
                    if (zI27 || objT77 == obj21) {
                        Object cj6Var = new cj6(rk6Var7, z8, e4aVar3);
                        uu5Var5.t0(cj6Var);
                        obj86 = cj6Var;
                    }
                    gt5 gt5Var31 = (gt5) obj86;
                    Object objT78 = uu5Var5.T();
                    Object obj87 = objT78;
                    if (objT78 == obj21) {
                        Object sl1Var25 = new sl1(e4aVar4, (byte) 17);
                        uu5Var5.t0(sl1Var25);
                        obj87 = sl1Var25;
                    }
                    ick.t(mx6Var2, mx6Var13, gt5Var31, (et5) obj87, uu5Var5, 3072);
                    uu5Var5.v();
                    uu5Var2 = uu5Var5;
                    qh9VarJ = j(e4aVar5);
                    zs6Var = zs6.z;
                    zs6Var2 = zs6.v;
                    zs6Var3 = zs6.u;
                    if (qh9VarJ == null) {
                        uu5Var2.i0(-1116656185);
                        uu5Var2.v();
                        zs6Var4 = zs6Var2;
                        zs6Var5 = zs6Var3;
                        obj14 = obj21;
                        rk6Var2 = rk6Var7;
                        fj3Var = fj3Var2;
                        qncVar = qncVar2;
                        uu5Var3 = uu5Var2;
                    } else {
                        Map map113 = qh9VarJ.j;
                        uu5Var2.i0(-1116656184);
                        snc sncVarH113 = qncVar2.h(qh9VarJ);
                        objT = uu5Var2.T();
                        obj13 = objT;
                        if (objT == obj21) {
                            Object sl1Var1112 = new sl1(e4aVar5, (byte) 22);
                            uu5Var2.t0(sl1Var1112);
                            obj13 = sl1Var1112;
                        }
                        et5 et5Var11111 = (et5) obj13;
                        String str111111111118 = qh9VarJ.a;
                        String str111111111119 = qh9VarJ.c;
                        Integer num115 = qh9VarJ.d;
                        String str21110 = qh9VarJ.f;
                        String str21111 = qh9VarJ.e;
                        Double d113 = qh9VarJ.h;
                        String str21112 = qh9VarJ.m;
                        String str1111111111110 = (String) map113.get(zs6Var3);
                        str = (String) map113.get(zs6Var2);
                        if (str != null) {
                            numH0 = edg.H0(str);
                        } else {
                            numH0 = null;
                        }
                        nj3 nj3VarL12 = sy1.L(str111111111118, str111111111119, num115, str21110, str21111, d113, str21112, str1111111111110, numH0, (String) map113.get(zs6Var));
                        if (h(e4aVar3).F) {
                            uu5Var2.i0(198400646);
                            uu5Var2.v();
                            et5Var = null;
                        } else {
                            uu5Var2.i0(198400646);
                            uu5Var2.v();
                            et5Var = null;
                        }
                        qncVar = qncVar2;
                        zs6Var4 = zs6Var2;
                        zs6Var5 = zs6Var3;
                        fj3Var = fj3Var2;
                        obj14 = obj21;
                        rk6Var2 = rk6Var7;
                        uu5 uu5Var111110 = uu5Var2;
                        roc.a(sncVarH113, qncVar, et5Var11111, null, null, gt5Var17, fj3Var, nj3VarL12, et5Var, null, null, null, null, uu5Var111110, (i19 & 458752) | 384, 0, 7704);
                        uu5 uu5Var111111 = uu5Var111110;
                        uu5Var111111.v();
                        uu5Var3 = uu5Var111111;
                    }
                    qh9VarK = k(e4aVar6);
                    if (qh9VarK == null) {
                        uu5Var3.i0(-1115364446);
                        uu5Var3.v();
                        rk6Var4 = rk6Var2;
                        obj17 = obj14;
                        uu5Var4 = uu5Var3;
                    } else {
                        Map map114 = qh9VarK.j;
                        uu5Var3.i0(-1115364445);
                        snc sncVarH114 = qncVar.h(qh9VarK);
                        objT2 = uu5Var3.T();
                        obj15 = obj14;
                        obj16 = objT2;
                        if (objT2 == obj15) {
                            Object sl1Var1113 = new sl1(e4aVar6, (byte) 23);
                            uu5Var3.t0(sl1Var1113);
                            obj16 = sl1Var1113;
                        }
                        et5 et5Var11112 = (et5) obj16;
                        String str1111111111111 = qh9VarK.a;
                        String str1111111111112 = qh9VarK.c;
                        Integer num116 = qh9VarK.d;
                        String str1111111111113 = qh9VarK.f;
                        String str1111111111114 = qh9VarK.e;
                        Double d114 = qh9VarK.h;
                        String str1111111111115 = qh9VarK.m;
                        String str1111111111116 = (String) map114.get(zs6Var5);
                        str2 = (String) map114.get(zs6Var4);
                        if (str2 != null) {
                            numH1 = edg.H0(str2);
                        } else {
                            numH1 = null;
                        }
                        String str1111111111117 = (String) map114.get(zs6Var);
                        str3 = (String) map114.get(zs6.w);
                        if (str3 != null) {
                            numH2 = edg.H0(str3);
                        } else {
                            numH2 = null;
                        }
                        nj3 nj3VarM12 = sy1.M(d114, num116, numH1, numH2, str1111111111111, str1111111111112, str1111111111113, str1111111111114, str1111111111115, str1111111111116, str1111111111117);
                        if (h(r12).F) {
                            rk6Var3 = rk6Var2;
                            uu5Var3.i0(447747495);
                            uu5Var3.v();
                            et5Var2 = null;
                        } else {
                            rk6Var3 = rk6Var2;
                            uu5Var3.i0(447747495);
                            uu5Var3.v();
                            et5Var2 = null;
                        }
                        uu5 uu5Var111112 = uu5Var3;
                        obj17 = obj15;
                        rk6Var4 = rk6Var3;
                        roc.a(sncVarH114, qncVar, et5Var11112, null, null, gt5Var17, fj3Var, nj3VarM12, et5Var2, null, null, null, null, uu5Var111112, 384 | (i19 & 458752), 0, 7704);
                        uu5 uu5Var111113 = uu5Var111112;
                        uu5Var111113.v();
                        uu5Var4 = uu5Var111113;
                    }
                    tl8.b(fj3Var, uu5Var4, 0);
                    et5Var3 = (et5) uu5Var4.k(lch.b);
                    if (lch.d(h(e4aVar3).a0, zA, ((Boolean) ((et5) uu5Var4.k(lch.d)).b()).booleanValue())) {
                        uu5Var4.i0(-1113574443);
                        zG = uu5Var4.g(et5Var3);
                        Object objT51117 = uu5Var4.T();
                        Object obj5110 = obj17;
                        if (zG) {
                            b3 = 2;
                            Object dk1Var112 = new dk1(et5Var3, null, b3);
                            uu5Var4.t0(dk1Var112);
                            obj18 = dk1Var112;
                        } else {
                            b3 = 2;
                            Object dk1Var113 = new dk1(et5Var3, null, b3);
                            uu5Var4.t0(dk1Var113);
                            obj18 = dk1Var113;
                        }
                        jn4.h((ut5) obj18, uu5Var4, woi.a);
                        rk6Var5 = rk6Var4;
                        zI = uu5Var4.i(rk6Var5);
                        Object objT51118 = uu5Var4.T();
                        obj19 = objT51118;
                        if (zI) {
                            Object ni6Var116 = new ni6(rk6Var5, b3);
                            uu5Var4.t0(ni6Var116);
                            obj19 = ni6Var116;
                        } else {
                            Object ni6Var117 = new ni6(rk6Var5, b3);
                            uu5Var4.t0(ni6Var117);
                            obj19 = ni6Var117;
                        }
                        et5 et5Var11113 = (et5) obj19;
                        zI2 = uu5Var4.i(objA0);
                        Object objT51119 = uu5Var4.T();
                        obj20 = objT51119;
                        if (zI2) {
                            Object bf0Var112 = new bf0(objA0, (byte) 19);
                            uu5Var4.t0(bf0Var112);
                            obj20 = bf0Var112;
                        } else {
                            Object bf0Var113 = new bf0(objA0, (byte) 19);
                            uu5Var4.t0(bf0Var113);
                            obj20 = bf0Var113;
                        }
                        yg7.l(et5Var11113, (et5) obj20, uu5Var4, 0);
                        uu5Var4.v();
                    } else {
                        uu5Var4.i0(-1113256352);
                        uu5Var4.v();
                    }
                    gt5Var8 = gt5Var16;
                    ooeVar5 = ooeVar14;
                    gt5Var10 = gt5Var12;
                    gt5Var7 = gt5Var13;
                    gt5Var9 = gt5Var17;
                    ooeVar6 = ooeVar12;
                    dwgVar3 = dwgVar6;
                    break;
                case 12:
                    final byte b28 = 10;
                    b2 = 19;
                    uu5Var5.i0(1349379123);
                    u47 u47Var = new u47(1920, 2027);
                    u47 u47Var2 = new u47(i8, 400);
                    wv0 wv0Var = h(e4aVar3).t;
                    wv0 wv0Var2 = wv0.u;
                    boolean z9 = wv0Var != wv0Var2 ? 1 : i8;
                    boolean z10 = h(e4aVar3).t == wv0.w ? 1 : i8;
                    boolean z11 = (h(e4aVar3).t == wv0Var2 || h(e4aVar3).t == wv0.x) ? 1 : i8;
                    mx6<ac4> mx6Var14 = h(e4aVar3).I;
                    ArrayList arrayList = new ArrayList(rl2.t0(mx6Var14, 10));
                    for (ac4 ac4Var : mx6Var14) {
                        arrayList.add(qgl.m0(Integer.valueOf(ac4Var.a()), ac4Var.b()));
                    }
                    yc5 yc5Var = new yc5(false, u47Var, u47Var2, z9, z10, false, z11, arrayList, 64);
                    rc5 rc5Var2 = h(e4aVar3).m0;
                    boolean zI28 = uu5Var5.i(rk6Var7);
                    Object objT79 = uu5Var5.T();
                    Object obj88 = objT79;
                    if (zI28 || objT79 == obj21) {
                        Object obj89 = new gt5() { // from class: xi6
                            @Override // defpackage.gt5
                            public final Object j(Object obj5111) {
                                byte b110 = b28;
                                woi woiVar = woi.a;
                                rk6 rk6Var8 = rk6Var7;
                                switch (b110) {
                                    case 0:
                                        rk6Var8.C(new wg6(((Boolean) obj5111).booleanValue()));
                                        break;
                                    case 1:
                                        na4 na4Var2 = (na4) obj5111;
                                        na4Var2.getClass();
                                        rk6Var8.C(new rf6(na4Var2));
                                        break;
                                    case 2:
                                        zb4 zb4Var2 = (zb4) obj5111;
                                        zb4Var2.getClass();
                                        rk6Var8.C(new vf6(zb4Var2));
                                        break;
                                    case 3:
                                        e84 e84Var2 = (e84) obj5111;
                                        e84Var2.getClass();
                                        rk6Var8.C(new mf6(e84Var2));
                                        break;
                                    case 4:
                                        jqf jqfVar4 = (jqf) obj5111;
                                        jqfVar4.getClass();
                                        rk6Var8.C(new xf6(jqfVar4));
                                        break;
                                    case 5:
                                        jqf jqfVar5 = (jqf) obj5111;
                                        jqfVar5.getClass();
                                        rk6Var8.C(new yf6(jqfVar5));
                                        break;
                                    case 6:
                                        jqf jqfVar6 = (jqf) obj5111;
                                        jqfVar6.getClass();
                                        rk6Var8.C(new wf6(jqfVar6));
                                        break;
                                    case 7:
                                        List list6 = (List) obj5111;
                                        list6.getClass();
                                        rk6Var8.C(new qf6(list6));
                                        break;
                                    case 8:
                                        List list7 = (List) obj5111;
                                        list7.getClass();
                                        rk6Var8.C(new tf6(list7));
                                        break;
                                    case 9:
                                        List list8 = (List) obj5111;
                                        list8.getClass();
                                        rk6Var8.C(new kf6(list8));
                                        break;
                                    case 10:
                                        rc5 rc5Var3 = (rc5) obj5111;
                                        rc5Var3.getClass();
                                        rk6Var8.C(new pf6(rc5Var3));
                                        break;
                                    case 11:
                                        rc5 rc5Var4 = (rc5) obj5111;
                                        rc5Var4.getClass();
                                        rk6Var8.C(new sf6(rc5Var4));
                                        break;
                                    case 12:
                                        ma4 ma4Var = (ma4) obj5111;
                                        ma4Var.getClass();
                                        rk6Var8.C(new of6(ma4Var));
                                        break;
                                    default:
                                        la4 la4Var = (la4) obj5111;
                                        la4Var.getClass();
                                        rk6Var8.C(new nf6(la4Var));
                                        break;
                                }
                                return woiVar;
                            }
                        };
                        uu5Var5.t0(obj89);
                        obj88 = obj89;
                    }
                    gt5 gt5Var32 = (gt5) obj88;
                    Object objT80 = uu5Var5.T();
                    Object obj90 = objT80;
                    if (objT80 == obj21) {
                        Object sl1Var26 = new sl1(e4aVar4, (byte) 18);
                        uu5Var5.t0(sl1Var26);
                        obj90 = sl1Var26;
                    }
                    o7g.b(yc5Var, rc5Var2, gt5Var32, (et5) obj90, uu5Var5, 3072);
                    uu5Var5.v();
                    uu5Var2 = uu5Var5;
                    qh9VarJ = j(e4aVar5);
                    zs6Var = zs6.z;
                    zs6Var2 = zs6.v;
                    zs6Var3 = zs6.u;
                    if (qh9VarJ == null) {
                        uu5Var2.i0(-1116656185);
                        uu5Var2.v();
                        zs6Var4 = zs6Var2;
                        zs6Var5 = zs6Var3;
                        obj14 = obj21;
                        rk6Var2 = rk6Var7;
                        fj3Var = fj3Var2;
                        qncVar = qncVar2;
                        uu5Var3 = uu5Var2;
                    } else {
                        Map map115 = qh9VarJ.j;
                        uu5Var2.i0(-1116656184);
                        snc sncVarH115 = qncVar2.h(qh9VarJ);
                        objT = uu5Var2.T();
                        obj13 = objT;
                        if (objT == obj21) {
                            Object sl1Var1114 = new sl1(e4aVar5, (byte) 22);
                            uu5Var2.t0(sl1Var1114);
                            obj13 = sl1Var1114;
                        }
                        et5 et5Var11114 = (et5) obj13;
                        String str1111111111118 = qh9VarJ.a;
                        String str1111111111119 = qh9VarJ.c;
                        Integer num117 = qh9VarJ.d;
                        String str21113 = qh9VarJ.f;
                        String str21114 = qh9VarJ.e;
                        Double d115 = qh9VarJ.h;
                        String str21115 = qh9VarJ.m;
                        String str11111111111110 = (String) map115.get(zs6Var3);
                        str = (String) map115.get(zs6Var2);
                        if (str != null) {
                            numH0 = edg.H0(str);
                        } else {
                            numH0 = null;
                        }
                        nj3 nj3VarL13 = sy1.L(str1111111111118, str1111111111119, num117, str21113, str21114, d115, str21115, str11111111111110, numH0, (String) map115.get(zs6Var));
                        if (h(e4aVar3).F) {
                            uu5Var2.i0(198400646);
                            uu5Var2.v();
                            et5Var = null;
                        } else {
                            uu5Var2.i0(198400646);
                            uu5Var2.v();
                            et5Var = null;
                        }
                        qncVar = qncVar2;
                        zs6Var4 = zs6Var2;
                        zs6Var5 = zs6Var3;
                        fj3Var = fj3Var2;
                        obj14 = obj21;
                        rk6Var2 = rk6Var7;
                        uu5 uu5Var111114 = uu5Var2;
                        roc.a(sncVarH115, qncVar, et5Var11114, null, null, gt5Var17, fj3Var, nj3VarL13, et5Var, null, null, null, null, uu5Var111114, (i19 & 458752) | 384, 0, 7704);
                        uu5 uu5Var111115 = uu5Var111114;
                        uu5Var111115.v();
                        uu5Var3 = uu5Var111115;
                    }
                    qh9VarK = k(e4aVar6);
                    if (qh9VarK == null) {
                        uu5Var3.i0(-1115364446);
                        uu5Var3.v();
                        rk6Var4 = rk6Var2;
                        obj17 = obj14;
                        uu5Var4 = uu5Var3;
                    } else {
                        Map map116 = qh9VarK.j;
                        uu5Var3.i0(-1115364445);
                        snc sncVarH116 = qncVar.h(qh9VarK);
                        objT2 = uu5Var3.T();
                        obj15 = obj14;
                        obj16 = objT2;
                        if (objT2 == obj15) {
                            Object sl1Var1115 = new sl1(e4aVar6, (byte) 23);
                            uu5Var3.t0(sl1Var1115);
                            obj16 = sl1Var1115;
                        }
                        et5 et5Var11115 = (et5) obj16;
                        String str11111111111111 = qh9VarK.a;
                        String str11111111111112 = qh9VarK.c;
                        Integer num118 = qh9VarK.d;
                        String str11111111111113 = qh9VarK.f;
                        String str11111111111114 = qh9VarK.e;
                        Double d116 = qh9VarK.h;
                        String str11111111111115 = qh9VarK.m;
                        String str11111111111116 = (String) map116.get(zs6Var5);
                        str2 = (String) map116.get(zs6Var4);
                        if (str2 != null) {
                            numH1 = edg.H0(str2);
                        } else {
                            numH1 = null;
                        }
                        String str11111111111117 = (String) map116.get(zs6Var);
                        str3 = (String) map116.get(zs6.w);
                        if (str3 != null) {
                            numH2 = edg.H0(str3);
                        } else {
                            numH2 = null;
                        }
                        nj3 nj3VarM13 = sy1.M(d116, num118, numH1, numH2, str11111111111111, str11111111111112, str11111111111113, str11111111111114, str11111111111115, str11111111111116, str11111111111117);
                        if (h(r12).F) {
                            rk6Var3 = rk6Var2;
                            uu5Var3.i0(447747495);
                            uu5Var3.v();
                            et5Var2 = null;
                        } else {
                            rk6Var3 = rk6Var2;
                            uu5Var3.i0(447747495);
                            uu5Var3.v();
                            et5Var2 = null;
                        }
                        uu5 uu5Var111116 = uu5Var3;
                        obj17 = obj15;
                        rk6Var4 = rk6Var3;
                        roc.a(sncVarH116, qncVar, et5Var11115, null, null, gt5Var17, fj3Var, nj3VarM13, et5Var2, null, null, null, null, uu5Var111116, 384 | (i19 & 458752), 0, 7704);
                        uu5 uu5Var111117 = uu5Var111116;
                        uu5Var111117.v();
                        uu5Var4 = uu5Var111117;
                    }
                    tl8.b(fj3Var, uu5Var4, 0);
                    et5Var3 = (et5) uu5Var4.k(lch.b);
                    if (lch.d(h(e4aVar3).a0, zA, ((Boolean) ((et5) uu5Var4.k(lch.d)).b()).booleanValue())) {
                        uu5Var4.i0(-1113574443);
                        zG = uu5Var4.g(et5Var3);
                        Object objT511110 = uu5Var4.T();
                        Object obj5111 = obj17;
                        if (zG) {
                            b3 = 2;
                            Object dk1Var114 = new dk1(et5Var3, null, b3);
                            uu5Var4.t0(dk1Var114);
                            obj18 = dk1Var114;
                        } else {
                            b3 = 2;
                            Object dk1Var115 = new dk1(et5Var3, null, b3);
                            uu5Var4.t0(dk1Var115);
                            obj18 = dk1Var115;
                        }
                        jn4.h((ut5) obj18, uu5Var4, woi.a);
                        rk6Var5 = rk6Var4;
                        zI = uu5Var4.i(rk6Var5);
                        Object objT511111 = uu5Var4.T();
                        obj19 = objT511111;
                        if (zI) {
                            Object ni6Var118 = new ni6(rk6Var5, b3);
                            uu5Var4.t0(ni6Var118);
                            obj19 = ni6Var118;
                        } else {
                            Object ni6Var119 = new ni6(rk6Var5, b3);
                            uu5Var4.t0(ni6Var119);
                            obj19 = ni6Var119;
                        }
                        et5 et5Var11116 = (et5) obj19;
                        zI2 = uu5Var4.i(objA0);
                        Object objT511112 = uu5Var4.T();
                        obj20 = objT511112;
                        if (zI2) {
                            Object bf0Var114 = new bf0(objA0, (byte) 19);
                            uu5Var4.t0(bf0Var114);
                            obj20 = bf0Var114;
                        } else {
                            Object bf0Var115 = new bf0(objA0, (byte) 19);
                            uu5Var4.t0(bf0Var115);
                            obj20 = bf0Var115;
                        }
                        yg7.l(et5Var11116, (et5) obj20, uu5Var4, 0);
                        uu5Var4.v();
                    } else {
                        uu5Var4.i0(-1113256352);
                        uu5Var4.v();
                    }
                    gt5Var8 = gt5Var16;
                    ooeVar5 = ooeVar14;
                    gt5Var10 = gt5Var12;
                    gt5Var7 = gt5Var13;
                    gt5Var9 = gt5Var17;
                    ooeVar6 = ooeVar12;
                    dwgVar3 = dwgVar6;
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    uu5Var5.i0(1349405840);
                    u47 u47Var3 = new u47(1920, 2027);
                    u47 u47Var4 = new u47(i8, 400);
                    wv0 wv0Var3 = h(e4aVar3).t;
                    wv0 wv0Var4 = wv0.u;
                    boolean z12 = wv0Var3 != wv0Var4 ? 1 : i8;
                    boolean z13 = h(e4aVar3).t == wv0.w ? 1 : i8;
                    boolean z14 = (h(e4aVar3).t == wv0Var4 || h(e4aVar3).t == wv0.x) ? 1 : i8;
                    mx6<ac4> mx6Var15 = h(e4aVar3).J;
                    ArrayList arrayList2 = new ArrayList(rl2.t0(mx6Var15, 10));
                    for (ac4 ac4Var2 : mx6Var15) {
                        arrayList2.add(qgl.m0(Integer.valueOf(ac4Var2.a()), ac4Var2.b()));
                    }
                    yc5 yc5Var2 = new yc5(true, u47Var3, u47Var4, z12, z13, false, z14, arrayList2, 64);
                    rc5 rc5Var3 = h(e4aVar3).n0;
                    boolean zI29 = uu5Var5.i(rk6Var7);
                    Object objT81 = uu5Var5.T();
                    Object obj91 = objT81;
                    if (zI29 || objT81 == obj21) {
                        final byte b29 = 11;
                        Object obj92 = new gt5() { // from class: xi6
                            @Override // defpackage.gt5
                            public final Object j(Object obj5112) {
                                byte b110 = b29;
                                woi woiVar = woi.a;
                                rk6 rk6Var8 = rk6Var7;
                                switch (b110) {
                                    case 0:
                                        rk6Var8.C(new wg6(((Boolean) obj5112).booleanValue()));
                                        break;
                                    case 1:
                                        na4 na4Var2 = (na4) obj5112;
                                        na4Var2.getClass();
                                        rk6Var8.C(new rf6(na4Var2));
                                        break;
                                    case 2:
                                        zb4 zb4Var2 = (zb4) obj5112;
                                        zb4Var2.getClass();
                                        rk6Var8.C(new vf6(zb4Var2));
                                        break;
                                    case 3:
                                        e84 e84Var2 = (e84) obj5112;
                                        e84Var2.getClass();
                                        rk6Var8.C(new mf6(e84Var2));
                                        break;
                                    case 4:
                                        jqf jqfVar4 = (jqf) obj5112;
                                        jqfVar4.getClass();
                                        rk6Var8.C(new xf6(jqfVar4));
                                        break;
                                    case 5:
                                        jqf jqfVar5 = (jqf) obj5112;
                                        jqfVar5.getClass();
                                        rk6Var8.C(new yf6(jqfVar5));
                                        break;
                                    case 6:
                                        jqf jqfVar6 = (jqf) obj5112;
                                        jqfVar6.getClass();
                                        rk6Var8.C(new wf6(jqfVar6));
                                        break;
                                    case 7:
                                        List list6 = (List) obj5112;
                                        list6.getClass();
                                        rk6Var8.C(new qf6(list6));
                                        break;
                                    case 8:
                                        List list7 = (List) obj5112;
                                        list7.getClass();
                                        rk6Var8.C(new tf6(list7));
                                        break;
                                    case 9:
                                        List list8 = (List) obj5112;
                                        list8.getClass();
                                        rk6Var8.C(new kf6(list8));
                                        break;
                                    case 10:
                                        rc5 rc5Var4 = (rc5) obj5112;
                                        rc5Var4.getClass();
                                        rk6Var8.C(new pf6(rc5Var4));
                                        break;
                                    case 11:
                                        rc5 rc5Var5 = (rc5) obj5112;
                                        rc5Var5.getClass();
                                        rk6Var8.C(new sf6(rc5Var5));
                                        break;
                                    case 12:
                                        ma4 ma4Var = (ma4) obj5112;
                                        ma4Var.getClass();
                                        rk6Var8.C(new of6(ma4Var));
                                        break;
                                    default:
                                        la4 la4Var = (la4) obj5112;
                                        la4Var.getClass();
                                        rk6Var8.C(new nf6(la4Var));
                                        break;
                                }
                                return woiVar;
                            }
                        };
                        uu5Var5.t0(obj92);
                        obj91 = obj92;
                    }
                    gt5 gt5Var33 = (gt5) obj91;
                    Object objT82 = uu5Var5.T();
                    if (objT82 == obj21) {
                        b2 = 19;
                        Object sl1Var27 = new sl1(e4aVar4, b2);
                        uu5Var5.t0(sl1Var27);
                        obj12 = sl1Var27;
                    } else {
                        b2 = 19;
                        obj12 = objT82;
                    }
                    o7g.b(yc5Var2, rc5Var3, gt5Var33, (et5) obj12, uu5Var5, 3072);
                    uu5Var5.v();
                    uu5Var2 = uu5Var5;
                    qh9VarJ = j(e4aVar5);
                    zs6Var = zs6.z;
                    zs6Var2 = zs6.v;
                    zs6Var3 = zs6.u;
                    if (qh9VarJ == null) {
                        uu5Var2.i0(-1116656185);
                        uu5Var2.v();
                        zs6Var4 = zs6Var2;
                        zs6Var5 = zs6Var3;
                        obj14 = obj21;
                        rk6Var2 = rk6Var7;
                        fj3Var = fj3Var2;
                        qncVar = qncVar2;
                        uu5Var3 = uu5Var2;
                    } else {
                        Map map117 = qh9VarJ.j;
                        uu5Var2.i0(-1116656184);
                        snc sncVarH117 = qncVar2.h(qh9VarJ);
                        objT = uu5Var2.T();
                        obj13 = objT;
                        if (objT == obj21) {
                            Object sl1Var1116 = new sl1(e4aVar5, (byte) 22);
                            uu5Var2.t0(sl1Var1116);
                            obj13 = sl1Var1116;
                        }
                        et5 et5Var11117 = (et5) obj13;
                        String str11111111111118 = qh9VarJ.a;
                        String str11111111111119 = qh9VarJ.c;
                        Integer num119 = qh9VarJ.d;
                        String str21116 = qh9VarJ.f;
                        String str21117 = qh9VarJ.e;
                        Double d117 = qh9VarJ.h;
                        String str21118 = qh9VarJ.m;
                        String str111111111111110 = (String) map117.get(zs6Var3);
                        str = (String) map117.get(zs6Var2);
                        if (str != null) {
                            numH0 = edg.H0(str);
                        } else {
                            numH0 = null;
                        }
                        nj3 nj3VarL14 = sy1.L(str11111111111118, str11111111111119, num119, str21116, str21117, d117, str21118, str111111111111110, numH0, (String) map117.get(zs6Var));
                        if (h(e4aVar3).F) {
                            uu5Var2.i0(198400646);
                            uu5Var2.v();
                            et5Var = null;
                        } else {
                            uu5Var2.i0(198400646);
                            uu5Var2.v();
                            et5Var = null;
                        }
                        qncVar = qncVar2;
                        zs6Var4 = zs6Var2;
                        zs6Var5 = zs6Var3;
                        fj3Var = fj3Var2;
                        obj14 = obj21;
                        rk6Var2 = rk6Var7;
                        uu5 uu5Var111118 = uu5Var2;
                        roc.a(sncVarH117, qncVar, et5Var11117, null, null, gt5Var17, fj3Var, nj3VarL14, et5Var, null, null, null, null, uu5Var111118, (i19 & 458752) | 384, 0, 7704);
                        uu5 uu5Var111119 = uu5Var111118;
                        uu5Var111119.v();
                        uu5Var3 = uu5Var111119;
                    }
                    qh9VarK = k(e4aVar6);
                    if (qh9VarK == null) {
                        uu5Var3.i0(-1115364446);
                        uu5Var3.v();
                        rk6Var4 = rk6Var2;
                        obj17 = obj14;
                        uu5Var4 = uu5Var3;
                    } else {
                        Map map118 = qh9VarK.j;
                        uu5Var3.i0(-1115364445);
                        snc sncVarH118 = qncVar.h(qh9VarK);
                        objT2 = uu5Var3.T();
                        obj15 = obj14;
                        obj16 = objT2;
                        if (objT2 == obj15) {
                            Object sl1Var1117 = new sl1(e4aVar6, (byte) 23);
                            uu5Var3.t0(sl1Var1117);
                            obj16 = sl1Var1117;
                        }
                        et5 et5Var11118 = (et5) obj16;
                        String str111111111111111 = qh9VarK.a;
                        String str111111111111112 = qh9VarK.c;
                        Integer num1110 = qh9VarK.d;
                        String str111111111111113 = qh9VarK.f;
                        String str111111111111114 = qh9VarK.e;
                        Double d118 = qh9VarK.h;
                        String str111111111111115 = qh9VarK.m;
                        String str111111111111116 = (String) map118.get(zs6Var5);
                        str2 = (String) map118.get(zs6Var4);
                        if (str2 != null) {
                            numH1 = edg.H0(str2);
                        } else {
                            numH1 = null;
                        }
                        String str111111111111117 = (String) map118.get(zs6Var);
                        str3 = (String) map118.get(zs6.w);
                        if (str3 != null) {
                            numH2 = edg.H0(str3);
                        } else {
                            numH2 = null;
                        }
                        nj3 nj3VarM14 = sy1.M(d118, num1110, numH1, numH2, str111111111111111, str111111111111112, str111111111111113, str111111111111114, str111111111111115, str111111111111116, str111111111111117);
                        if (h(r12).F) {
                            rk6Var3 = rk6Var2;
                            uu5Var3.i0(447747495);
                            uu5Var3.v();
                            et5Var2 = null;
                        } else {
                            rk6Var3 = rk6Var2;
                            uu5Var3.i0(447747495);
                            uu5Var3.v();
                            et5Var2 = null;
                        }
                        uu5 uu5Var1111110 = uu5Var3;
                        obj17 = obj15;
                        rk6Var4 = rk6Var3;
                        roc.a(sncVarH118, qncVar, et5Var11118, null, null, gt5Var17, fj3Var, nj3VarM14, et5Var2, null, null, null, null, uu5Var1111110, 384 | (i19 & 458752), 0, 7704);
                        uu5 uu5Var1111111 = uu5Var1111110;
                        uu5Var1111111.v();
                        uu5Var4 = uu5Var1111111;
                    }
                    tl8.b(fj3Var, uu5Var4, 0);
                    et5Var3 = (et5) uu5Var4.k(lch.b);
                    if (lch.d(h(e4aVar3).a0, zA, ((Boolean) ((et5) uu5Var4.k(lch.d)).b()).booleanValue())) {
                        uu5Var4.i0(-1113574443);
                        zG = uu5Var4.g(et5Var3);
                        Object objT511113 = uu5Var4.T();
                        Object obj5112 = obj17;
                        if (zG) {
                            b3 = 2;
                            Object dk1Var116 = new dk1(et5Var3, null, b3);
                            uu5Var4.t0(dk1Var116);
                            obj18 = dk1Var116;
                        } else {
                            b3 = 2;
                            Object dk1Var117 = new dk1(et5Var3, null, b3);
                            uu5Var4.t0(dk1Var117);
                            obj18 = dk1Var117;
                        }
                        jn4.h((ut5) obj18, uu5Var4, woi.a);
                        rk6Var5 = rk6Var4;
                        zI = uu5Var4.i(rk6Var5);
                        Object objT511114 = uu5Var4.T();
                        obj19 = objT511114;
                        if (zI) {
                            Object ni6Var1110 = new ni6(rk6Var5, b3);
                            uu5Var4.t0(ni6Var1110);
                            obj19 = ni6Var1110;
                        } else {
                            Object ni6Var1111 = new ni6(rk6Var5, b3);
                            uu5Var4.t0(ni6Var1111);
                            obj19 = ni6Var1111;
                        }
                        et5 et5Var11119 = (et5) obj19;
                        zI2 = uu5Var4.i(objA0);
                        Object objT511115 = uu5Var4.T();
                        obj20 = objT511115;
                        if (zI2) {
                            Object bf0Var116 = new bf0(objA0, (byte) 19);
                            uu5Var4.t0(bf0Var116);
                            obj20 = bf0Var116;
                        } else {
                            Object bf0Var117 = new bf0(objA0, (byte) 19);
                            uu5Var4.t0(bf0Var117);
                            obj20 = bf0Var117;
                        }
                        yg7.l(et5Var11119, (et5) obj20, uu5Var4, 0);
                        uu5Var4.v();
                    } else {
                        uu5Var4.i0(-1113256352);
                        uu5Var4.v();
                    }
                    gt5Var8 = gt5Var16;
                    ooeVar5 = ooeVar14;
                    gt5Var10 = gt5Var12;
                    gt5Var7 = gt5Var13;
                    gt5Var9 = gt5Var17;
                    ooeVar6 = ooeVar12;
                    dwgVar3 = dwgVar6;
                    break;
                case 14:
                    uu5Var5.i0(1349431696);
                    ma4 ma4Var = h(e4aVar3).k;
                    boolean zI30 = uu5Var5.i(rk6Var7);
                    Object objT83 = uu5Var5.T();
                    Object obj93 = objT83;
                    if (zI30 || objT83 == obj21) {
                        final byte b30 = 12;
                        Object obj94 = new gt5() { // from class: xi6
                            @Override // defpackage.gt5
                            public final Object j(Object obj5113) {
                                byte b110 = b30;
                                woi woiVar = woi.a;
                                rk6 rk6Var8 = rk6Var7;
                                switch (b110) {
                                    case 0:
                                        rk6Var8.C(new wg6(((Boolean) obj5113).booleanValue()));
                                        break;
                                    case 1:
                                        na4 na4Var2 = (na4) obj5113;
                                        na4Var2.getClass();
                                        rk6Var8.C(new rf6(na4Var2));
                                        break;
                                    case 2:
                                        zb4 zb4Var2 = (zb4) obj5113;
                                        zb4Var2.getClass();
                                        rk6Var8.C(new vf6(zb4Var2));
                                        break;
                                    case 3:
                                        e84 e84Var2 = (e84) obj5113;
                                        e84Var2.getClass();
                                        rk6Var8.C(new mf6(e84Var2));
                                        break;
                                    case 4:
                                        jqf jqfVar4 = (jqf) obj5113;
                                        jqfVar4.getClass();
                                        rk6Var8.C(new xf6(jqfVar4));
                                        break;
                                    case 5:
                                        jqf jqfVar5 = (jqf) obj5113;
                                        jqfVar5.getClass();
                                        rk6Var8.C(new yf6(jqfVar5));
                                        break;
                                    case 6:
                                        jqf jqfVar6 = (jqf) obj5113;
                                        jqfVar6.getClass();
                                        rk6Var8.C(new wf6(jqfVar6));
                                        break;
                                    case 7:
                                        List list6 = (List) obj5113;
                                        list6.getClass();
                                        rk6Var8.C(new qf6(list6));
                                        break;
                                    case 8:
                                        List list7 = (List) obj5113;
                                        list7.getClass();
                                        rk6Var8.C(new tf6(list7));
                                        break;
                                    case 9:
                                        List list8 = (List) obj5113;
                                        list8.getClass();
                                        rk6Var8.C(new kf6(list8));
                                        break;
                                    case 10:
                                        rc5 rc5Var4 = (rc5) obj5113;
                                        rc5Var4.getClass();
                                        rk6Var8.C(new pf6(rc5Var4));
                                        break;
                                    case 11:
                                        rc5 rc5Var5 = (rc5) obj5113;
                                        rc5Var5.getClass();
                                        rk6Var8.C(new sf6(rc5Var5));
                                        break;
                                    case 12:
                                        ma4 ma4Var2 = (ma4) obj5113;
                                        ma4Var2.getClass();
                                        rk6Var8.C(new of6(ma4Var2));
                                        break;
                                    default:
                                        la4 la4Var = (la4) obj5113;
                                        la4Var.getClass();
                                        rk6Var8.C(new nf6(la4Var));
                                        break;
                                }
                                return woiVar;
                            }
                        };
                        uu5Var5.t0(obj94);
                        obj93 = obj94;
                    }
                    gt5 gt5Var34 = (gt5) obj93;
                    Object objT84 = uu5Var5.T();
                    Object obj95 = objT84;
                    if (objT84 == obj21) {
                        Object sl1Var28 = new sl1(e4aVar4, (byte) 20);
                        uu5Var5.t0(sl1Var28);
                        obj95 = sl1Var28;
                    }
                    ick.k(ma4Var, gt5Var34, (et5) obj95, uu5Var5, 384);
                    uu5Var5.v();
                    uu5Var2 = uu5Var5;
                    qh9VarJ = j(e4aVar5);
                    zs6Var = zs6.z;
                    zs6Var2 = zs6.v;
                    zs6Var3 = zs6.u;
                    if (qh9VarJ == null) {
                        uu5Var2.i0(-1116656185);
                        uu5Var2.v();
                        zs6Var4 = zs6Var2;
                        zs6Var5 = zs6Var3;
                        obj14 = obj21;
                        rk6Var2 = rk6Var7;
                        fj3Var = fj3Var2;
                        qncVar = qncVar2;
                        uu5Var3 = uu5Var2;
                    } else {
                        Map map119 = qh9VarJ.j;
                        uu5Var2.i0(-1116656184);
                        snc sncVarH119 = qncVar2.h(qh9VarJ);
                        objT = uu5Var2.T();
                        obj13 = objT;
                        if (objT == obj21) {
                            Object sl1Var1118 = new sl1(e4aVar5, (byte) 22);
                            uu5Var2.t0(sl1Var1118);
                            obj13 = sl1Var1118;
                        }
                        et5 et5Var111110 = (et5) obj13;
                        String str111111111111118 = qh9VarJ.a;
                        String str111111111111119 = qh9VarJ.c;
                        Integer num1111 = qh9VarJ.d;
                        String str21119 = qh9VarJ.f;
                        String str211110 = qh9VarJ.e;
                        Double d119 = qh9VarJ.h;
                        String str211111 = qh9VarJ.m;
                        String str1111111111111110 = (String) map119.get(zs6Var3);
                        str = (String) map119.get(zs6Var2);
                        if (str != null) {
                            numH0 = edg.H0(str);
                        } else {
                            numH0 = null;
                        }
                        nj3 nj3VarL15 = sy1.L(str111111111111118, str111111111111119, num1111, str21119, str211110, d119, str211111, str1111111111111110, numH0, (String) map119.get(zs6Var));
                        if (h(e4aVar3).F) {
                            uu5Var2.i0(198400646);
                            uu5Var2.v();
                            et5Var = null;
                        } else {
                            uu5Var2.i0(198400646);
                            uu5Var2.v();
                            et5Var = null;
                        }
                        qncVar = qncVar2;
                        zs6Var4 = zs6Var2;
                        zs6Var5 = zs6Var3;
                        fj3Var = fj3Var2;
                        obj14 = obj21;
                        rk6Var2 = rk6Var7;
                        uu5 uu5Var1111112 = uu5Var2;
                        roc.a(sncVarH119, qncVar, et5Var111110, null, null, gt5Var17, fj3Var, nj3VarL15, et5Var, null, null, null, null, uu5Var1111112, (i19 & 458752) | 384, 0, 7704);
                        uu5 uu5Var1111113 = uu5Var1111112;
                        uu5Var1111113.v();
                        uu5Var3 = uu5Var1111113;
                    }
                    qh9VarK = k(e4aVar6);
                    if (qh9VarK == null) {
                        uu5Var3.i0(-1115364446);
                        uu5Var3.v();
                        rk6Var4 = rk6Var2;
                        obj17 = obj14;
                        uu5Var4 = uu5Var3;
                    } else {
                        Map map1110 = qh9VarK.j;
                        uu5Var3.i0(-1115364445);
                        snc sncVarH1110 = qncVar.h(qh9VarK);
                        objT2 = uu5Var3.T();
                        obj15 = obj14;
                        obj16 = objT2;
                        if (objT2 == obj15) {
                            Object sl1Var1119 = new sl1(e4aVar6, (byte) 23);
                            uu5Var3.t0(sl1Var1119);
                            obj16 = sl1Var1119;
                        }
                        et5 et5Var111111 = (et5) obj16;
                        String str1111111111111111 = qh9VarK.a;
                        String str1111111111111112 = qh9VarK.c;
                        Integer num1112 = qh9VarK.d;
                        String str1111111111111113 = qh9VarK.f;
                        String str1111111111111114 = qh9VarK.e;
                        Double d1110 = qh9VarK.h;
                        String str1111111111111115 = qh9VarK.m;
                        String str1111111111111116 = (String) map1110.get(zs6Var5);
                        str2 = (String) map1110.get(zs6Var4);
                        if (str2 != null) {
                            numH1 = edg.H0(str2);
                        } else {
                            numH1 = null;
                        }
                        String str1111111111111117 = (String) map1110.get(zs6Var);
                        str3 = (String) map1110.get(zs6.w);
                        if (str3 != null) {
                            numH2 = edg.H0(str3);
                        } else {
                            numH2 = null;
                        }
                        nj3 nj3VarM15 = sy1.M(d1110, num1112, numH1, numH2, str1111111111111111, str1111111111111112, str1111111111111113, str1111111111111114, str1111111111111115, str1111111111111116, str1111111111111117);
                        if (h(r12).F) {
                            rk6Var3 = rk6Var2;
                            uu5Var3.i0(447747495);
                            uu5Var3.v();
                            et5Var2 = null;
                        } else {
                            rk6Var3 = rk6Var2;
                            uu5Var3.i0(447747495);
                            uu5Var3.v();
                            et5Var2 = null;
                        }
                        uu5 uu5Var1111114 = uu5Var3;
                        obj17 = obj15;
                        rk6Var4 = rk6Var3;
                        roc.a(sncVarH1110, qncVar, et5Var111111, null, null, gt5Var17, fj3Var, nj3VarM15, et5Var2, null, null, null, null, uu5Var1111114, 384 | (i19 & 458752), 0, 7704);
                        uu5 uu5Var1111115 = uu5Var1111114;
                        uu5Var1111115.v();
                        uu5Var4 = uu5Var1111115;
                    }
                    tl8.b(fj3Var, uu5Var4, 0);
                    et5Var3 = (et5) uu5Var4.k(lch.b);
                    if (lch.d(h(e4aVar3).a0, zA, ((Boolean) ((et5) uu5Var4.k(lch.d)).b()).booleanValue())) {
                        uu5Var4.i0(-1113574443);
                        zG = uu5Var4.g(et5Var3);
                        Object objT511116 = uu5Var4.T();
                        Object obj5113 = obj17;
                        if (zG) {
                            b3 = 2;
                            Object dk1Var118 = new dk1(et5Var3, null, b3);
                            uu5Var4.t0(dk1Var118);
                            obj18 = dk1Var118;
                        } else {
                            b3 = 2;
                            Object dk1Var119 = new dk1(et5Var3, null, b3);
                            uu5Var4.t0(dk1Var119);
                            obj18 = dk1Var119;
                        }
                        jn4.h((ut5) obj18, uu5Var4, woi.a);
                        rk6Var5 = rk6Var4;
                        zI = uu5Var4.i(rk6Var5);
                        Object objT511117 = uu5Var4.T();
                        obj19 = objT511117;
                        if (zI) {
                            Object ni6Var1112 = new ni6(rk6Var5, b3);
                            uu5Var4.t0(ni6Var1112);
                            obj19 = ni6Var1112;
                        } else {
                            Object ni6Var1113 = new ni6(rk6Var5, b3);
                            uu5Var4.t0(ni6Var1113);
                            obj19 = ni6Var1113;
                        }
                        et5 et5Var111112 = (et5) obj19;
                        zI2 = uu5Var4.i(objA0);
                        Object objT511118 = uu5Var4.T();
                        obj20 = objT511118;
                        if (zI2) {
                            Object bf0Var118 = new bf0(objA0, (byte) 19);
                            uu5Var4.t0(bf0Var118);
                            obj20 = bf0Var118;
                        } else {
                            Object bf0Var119 = new bf0(objA0, (byte) 19);
                            uu5Var4.t0(bf0Var119);
                            obj20 = bf0Var119;
                        }
                        yg7.l(et5Var111112, (et5) obj20, uu5Var4, 0);
                        uu5Var4.v();
                    } else {
                        uu5Var4.i0(-1113256352);
                        uu5Var4.v();
                    }
                    gt5Var8 = gt5Var16;
                    ooeVar5 = ooeVar14;
                    gt5Var10 = gt5Var12;
                    gt5Var7 = gt5Var13;
                    gt5Var9 = gt5Var17;
                    ooeVar6 = ooeVar12;
                    dwgVar3 = dwgVar6;
                    break;
                case 15:
                    uu5Var5.i0(1349440762);
                    la4 la4Var = h(e4aVar3).l;
                    boolean zI31 = uu5Var5.i(rk6Var7);
                    Object objT85 = uu5Var5.T();
                    Object obj96 = objT85;
                    if (zI31 || objT85 == obj21) {
                        final byte b31 = 13;
                        Object obj97 = new gt5() { // from class: xi6
                            @Override // defpackage.gt5
                            public final Object j(Object obj5114) {
                                byte b110 = b31;
                                woi woiVar = woi.a;
                                rk6 rk6Var8 = rk6Var7;
                                switch (b110) {
                                    case 0:
                                        rk6Var8.C(new wg6(((Boolean) obj5114).booleanValue()));
                                        break;
                                    case 1:
                                        na4 na4Var2 = (na4) obj5114;
                                        na4Var2.getClass();
                                        rk6Var8.C(new rf6(na4Var2));
                                        break;
                                    case 2:
                                        zb4 zb4Var2 = (zb4) obj5114;
                                        zb4Var2.getClass();
                                        rk6Var8.C(new vf6(zb4Var2));
                                        break;
                                    case 3:
                                        e84 e84Var2 = (e84) obj5114;
                                        e84Var2.getClass();
                                        rk6Var8.C(new mf6(e84Var2));
                                        break;
                                    case 4:
                                        jqf jqfVar4 = (jqf) obj5114;
                                        jqfVar4.getClass();
                                        rk6Var8.C(new xf6(jqfVar4));
                                        break;
                                    case 5:
                                        jqf jqfVar5 = (jqf) obj5114;
                                        jqfVar5.getClass();
                                        rk6Var8.C(new yf6(jqfVar5));
                                        break;
                                    case 6:
                                        jqf jqfVar6 = (jqf) obj5114;
                                        jqfVar6.getClass();
                                        rk6Var8.C(new wf6(jqfVar6));
                                        break;
                                    case 7:
                                        List list6 = (List) obj5114;
                                        list6.getClass();
                                        rk6Var8.C(new qf6(list6));
                                        break;
                                    case 8:
                                        List list7 = (List) obj5114;
                                        list7.getClass();
                                        rk6Var8.C(new tf6(list7));
                                        break;
                                    case 9:
                                        List list8 = (List) obj5114;
                                        list8.getClass();
                                        rk6Var8.C(new kf6(list8));
                                        break;
                                    case 10:
                                        rc5 rc5Var4 = (rc5) obj5114;
                                        rc5Var4.getClass();
                                        rk6Var8.C(new pf6(rc5Var4));
                                        break;
                                    case 11:
                                        rc5 rc5Var5 = (rc5) obj5114;
                                        rc5Var5.getClass();
                                        rk6Var8.C(new sf6(rc5Var5));
                                        break;
                                    case 12:
                                        ma4 ma4Var2 = (ma4) obj5114;
                                        ma4Var2.getClass();
                                        rk6Var8.C(new of6(ma4Var2));
                                        break;
                                    default:
                                        la4 la4Var2 = (la4) obj5114;
                                        la4Var2.getClass();
                                        rk6Var8.C(new nf6(la4Var2));
                                        break;
                                }
                                return woiVar;
                            }
                        };
                        uu5Var5.t0(obj97);
                        obj96 = obj97;
                    }
                    gt5 gt5Var35 = (gt5) obj96;
                    Object objT86 = uu5Var5.T();
                    Object obj98 = objT86;
                    if (objT86 == obj21) {
                        Object sl1Var29 = new sl1(e4aVar4, (byte) 21);
                        uu5Var5.t0(sl1Var29);
                        obj98 = sl1Var29;
                    }
                    ick.j(la4Var, gt5Var35, (et5) obj98, uu5Var5, 384);
                    uu5Var5.v();
                    uu5Var2 = uu5Var5;
                    qh9VarJ = j(e4aVar5);
                    zs6Var = zs6.z;
                    zs6Var2 = zs6.v;
                    zs6Var3 = zs6.u;
                    if (qh9VarJ == null) {
                        uu5Var2.i0(-1116656185);
                        uu5Var2.v();
                        zs6Var4 = zs6Var2;
                        zs6Var5 = zs6Var3;
                        obj14 = obj21;
                        rk6Var2 = rk6Var7;
                        fj3Var = fj3Var2;
                        qncVar = qncVar2;
                        uu5Var3 = uu5Var2;
                    } else {
                        Map map1111 = qh9VarJ.j;
                        uu5Var2.i0(-1116656184);
                        snc sncVarH1111 = qncVar2.h(qh9VarJ);
                        objT = uu5Var2.T();
                        obj13 = objT;
                        if (objT == obj21) {
                            Object sl1Var11110 = new sl1(e4aVar5, (byte) 22);
                            uu5Var2.t0(sl1Var11110);
                            obj13 = sl1Var11110;
                        }
                        et5 et5Var111113 = (et5) obj13;
                        String str1111111111111118 = qh9VarJ.a;
                        String str1111111111111119 = qh9VarJ.c;
                        Integer num1113 = qh9VarJ.d;
                        String str211112 = qh9VarJ.f;
                        String str211113 = qh9VarJ.e;
                        Double d1111 = qh9VarJ.h;
                        String str211114 = qh9VarJ.m;
                        String str11111111111111110 = (String) map1111.get(zs6Var3);
                        str = (String) map1111.get(zs6Var2);
                        if (str != null) {
                            numH0 = edg.H0(str);
                        } else {
                            numH0 = null;
                        }
                        nj3 nj3VarL16 = sy1.L(str1111111111111118, str1111111111111119, num1113, str211112, str211113, d1111, str211114, str11111111111111110, numH0, (String) map1111.get(zs6Var));
                        if (h(e4aVar3).F) {
                            uu5Var2.i0(198400646);
                            uu5Var2.v();
                            et5Var = null;
                        } else {
                            uu5Var2.i0(198400646);
                            uu5Var2.v();
                            et5Var = null;
                        }
                        qncVar = qncVar2;
                        zs6Var4 = zs6Var2;
                        zs6Var5 = zs6Var3;
                        fj3Var = fj3Var2;
                        obj14 = obj21;
                        rk6Var2 = rk6Var7;
                        uu5 uu5Var1111116 = uu5Var2;
                        roc.a(sncVarH1111, qncVar, et5Var111113, null, null, gt5Var17, fj3Var, nj3VarL16, et5Var, null, null, null, null, uu5Var1111116, (i19 & 458752) | 384, 0, 7704);
                        uu5 uu5Var1111117 = uu5Var1111116;
                        uu5Var1111117.v();
                        uu5Var3 = uu5Var1111117;
                    }
                    qh9VarK = k(e4aVar6);
                    if (qh9VarK == null) {
                        uu5Var3.i0(-1115364446);
                        uu5Var3.v();
                        rk6Var4 = rk6Var2;
                        obj17 = obj14;
                        uu5Var4 = uu5Var3;
                    } else {
                        Map map1112 = qh9VarK.j;
                        uu5Var3.i0(-1115364445);
                        snc sncVarH1112 = qncVar.h(qh9VarK);
                        objT2 = uu5Var3.T();
                        obj15 = obj14;
                        obj16 = objT2;
                        if (objT2 == obj15) {
                            Object sl1Var11111 = new sl1(e4aVar6, (byte) 23);
                            uu5Var3.t0(sl1Var11111);
                            obj16 = sl1Var11111;
                        }
                        et5 et5Var111114 = (et5) obj16;
                        String str11111111111111111 = qh9VarK.a;
                        String str11111111111111112 = qh9VarK.c;
                        Integer num1114 = qh9VarK.d;
                        String str11111111111111113 = qh9VarK.f;
                        String str11111111111111114 = qh9VarK.e;
                        Double d1112 = qh9VarK.h;
                        String str11111111111111115 = qh9VarK.m;
                        String str11111111111111116 = (String) map1112.get(zs6Var5);
                        str2 = (String) map1112.get(zs6Var4);
                        if (str2 != null) {
                            numH1 = edg.H0(str2);
                        } else {
                            numH1 = null;
                        }
                        String str11111111111111117 = (String) map1112.get(zs6Var);
                        str3 = (String) map1112.get(zs6.w);
                        if (str3 != null) {
                            numH2 = edg.H0(str3);
                        } else {
                            numH2 = null;
                        }
                        nj3 nj3VarM16 = sy1.M(d1112, num1114, numH1, numH2, str11111111111111111, str11111111111111112, str11111111111111113, str11111111111111114, str11111111111111115, str11111111111111116, str11111111111111117);
                        if (h(r12).F) {
                            rk6Var3 = rk6Var2;
                            uu5Var3.i0(447747495);
                            uu5Var3.v();
                            et5Var2 = null;
                        } else {
                            rk6Var3 = rk6Var2;
                            uu5Var3.i0(447747495);
                            uu5Var3.v();
                            et5Var2 = null;
                        }
                        uu5 uu5Var1111118 = uu5Var3;
                        obj17 = obj15;
                        rk6Var4 = rk6Var3;
                        roc.a(sncVarH1112, qncVar, et5Var111114, null, null, gt5Var17, fj3Var, nj3VarM16, et5Var2, null, null, null, null, uu5Var1111118, 384 | (i19 & 458752), 0, 7704);
                        uu5 uu5Var1111119 = uu5Var1111118;
                        uu5Var1111119.v();
                        uu5Var4 = uu5Var1111119;
                    }
                    tl8.b(fj3Var, uu5Var4, 0);
                    et5Var3 = (et5) uu5Var4.k(lch.b);
                    if (lch.d(h(e4aVar3).a0, zA, ((Boolean) ((et5) uu5Var4.k(lch.d)).b()).booleanValue())) {
                        uu5Var4.i0(-1113574443);
                        zG = uu5Var4.g(et5Var3);
                        Object objT511119 = uu5Var4.T();
                        Object obj5114 = obj17;
                        if (zG) {
                            b3 = 2;
                            Object dk1Var1110 = new dk1(et5Var3, null, b3);
                            uu5Var4.t0(dk1Var1110);
                            obj18 = dk1Var1110;
                        } else {
                            b3 = 2;
                            Object dk1Var1111 = new dk1(et5Var3, null, b3);
                            uu5Var4.t0(dk1Var1111);
                            obj18 = dk1Var1111;
                        }
                        jn4.h((ut5) obj18, uu5Var4, woi.a);
                        rk6Var5 = rk6Var4;
                        zI = uu5Var4.i(rk6Var5);
                        Object objT5111110 = uu5Var4.T();
                        obj19 = objT5111110;
                        if (zI) {
                            Object ni6Var1114 = new ni6(rk6Var5, b3);
                            uu5Var4.t0(ni6Var1114);
                            obj19 = ni6Var1114;
                        } else {
                            Object ni6Var1115 = new ni6(rk6Var5, b3);
                            uu5Var4.t0(ni6Var1115);
                            obj19 = ni6Var1115;
                        }
                        et5 et5Var111115 = (et5) obj19;
                        zI2 = uu5Var4.i(objA0);
                        Object objT5111111 = uu5Var4.T();
                        obj20 = objT5111111;
                        if (zI2) {
                            Object bf0Var1110 = new bf0(objA0, (byte) 19);
                            uu5Var4.t0(bf0Var1110);
                            obj20 = bf0Var1110;
                        } else {
                            Object bf0Var1111 = new bf0(objA0, (byte) 19);
                            uu5Var4.t0(bf0Var1111);
                            obj20 = bf0Var1111;
                        }
                        yg7.l(et5Var111115, (et5) obj20, uu5Var4, 0);
                        uu5Var4.v();
                    } else {
                        uu5Var4.i0(-1113256352);
                        uu5Var4.v();
                    }
                    gt5Var8 = gt5Var16;
                    ooeVar5 = ooeVar14;
                    gt5Var10 = gt5Var12;
                    gt5Var7 = gt5Var13;
                    gt5Var9 = gt5Var17;
                    ooeVar6 = ooeVar12;
                    dwgVar3 = dwgVar6;
                    break;
            }
            return;
        }
        uu5Var.b0();
        gt5Var7 = gt5Var3;
        dwgVar3 = dwgVar2;
        gt5Var8 = gt5Var5;
        ooeVar5 = ooeVar3;
        gt5Var9 = gt5Var6;
        ooeVar6 = ooeVar4;
        gt5Var10 = gt5Var2;
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.g(new ut5(ooeVar5, ooeVar6, gt5Var8, gt5Var10, gt5Var7, gt5Var9, i, i2) { // from class: fj6
                public final /* synthetic */ ooe t;
                public final /* synthetic */ ooe u;
                public final /* synthetic */ gt5 v;
                public final /* synthetic */ gt5 w;
                public final /* synthetic */ gt5 x;
                public final /* synthetic */ gt5 y;
                public final /* synthetic */ byte z;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.z = i2;
                }

                @Override // defpackage.ut5
                public final Object p(Object obj99, Object obj100) {
                    ((Integer) obj100).getClass();
                    int iK = nal.K(1);
                    sj6.g(this.q, this.t, this.u, this.v, this.w, this.x, this.y, (uu5) obj99, iK, this.z);
                    return woi.a;
                }
            });
        }
    }

    public static final uj6 h(e4a e4aVar) {
        return (uj6) e4aVar.getValue();
    }

    public static final rm1 i(e4a e4aVar) {
        return (rm1) e4aVar.getValue();
    }

    public static final qh9 j(e4a e4aVar) {
        return (qh9) e4aVar.getValue();
    }

    public static final qh9 k(e4a e4aVar) {
        return (qh9) e4aVar.getValue();
    }

    public static final boolean l(d5g d5gVar) {
        return ((Boolean) d5gVar.getValue()).booleanValue();
    }

    public static final ds7 m(e4a e4aVar) {
        return (ds7) e4aVar.getValue();
    }

    public static final void n(a3b a3bVar, ml7 ml7Var, int i, float f, final gt5 gt5Var, et5 et5Var, et5 et5Var2, uu5 uu5Var, int i2) {
        uu5Var.k0(926690029);
        int i3 = i2 | (uu5Var.g(a3bVar) ? 4 : 2) | (uu5Var.g(ml7Var) ? 32 : 16) | (uu5Var.e(i) ? 256 : 128) | (uu5Var.d(f) ? 2048 : 1024) | (uu5Var.i(gt5Var) ? 16384 : 8192) | (uu5Var.i(et5Var) ? 131072 : 65536) | (uu5Var.i(et5Var2) ? 1048576 : 524288);
        if (uu5Var.Y(i3 & 1, (599187 & i3) != 599186)) {
            v2 v2Var = a3bVar.a;
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = new sp5((byte) 19);
                uu5Var.t0(objT);
            }
            gt5 gt5Var2 = (gt5) objT;
            Object objT2 = uu5Var.T();
            if (objT2 == jy1Var) {
                objT2 = new un(ja4.q);
                uu5Var.t0(objT2);
            }
            int i4 = i3 << 3;
            d(a3bVar, v2Var, ml7Var, i, f, gt5Var2, et5Var, et5Var2, null, (gt5) ((fu5) objT2), ul8.N(1368283718, new yt5() { // from class: kj6
                @Override // defpackage.yt5
                public final Object o(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
                    qk7 qk7Var = (qk7) obj;
                    ((Integer) obj2).getClass();
                    ka4 ka4Var = (ka4) obj3;
                    uu5 uu5Var2 = (uu5) obj5;
                    qk7Var.getClass();
                    ka4Var.getClass();
                    ((ja4) obj4).getClass();
                    String str = ka4Var.c;
                    List list = ka4Var.j;
                    ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new rqb(null, null, (String) it.next(), null));
                    }
                    qw7 qw7Var = new qw7(str, arrayList, e77.i(ka4Var.e, "private"), ka4Var.h, null, null, null, 0, null, null, 2020);
                    gt5 gt5Var3 = gt5Var;
                    boolean zG = uu5Var2.g(gt5Var3) | uu5Var2.i(ka4Var);
                    Object objT3 = uu5Var2.T();
                    if (zG || objT3 == a13.a) {
                        objT3 = new ik5(gt5Var3, ka4Var, (byte) 7);
                        uu5Var2.t0(objT3);
                    }
                    yg7.e(8, 8, (et5) objT3, null, uu5Var2, qw7Var, ttf.f(pr9.q, 1.0f).K(et9.a(qk7Var, true)));
                    return woi.a;
                }
            }, uu5Var), uu5Var, (i3 & 14) | 196608 | (i4 & 896) | (i4 & 7168) | (57344 & i4) | (3670016 & i4) | (i4 & 29360128), 256);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new lj6(a3bVar, ml7Var, i, f, gt5Var, et5Var, et5Var2, i2);
        }
    }

    /* JADX WARN: Failed to calculate best type for var: r22v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r22v0 ??, new type: uu5
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to set immutable type for var: r22v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r22v0 ??, new type: uu5
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Multi-variable type inference failed. Error: jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r22v0 uu5, new type: uu5
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.applyResolvedVars(TypeSearch.java:100)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.run(TypeSearch.java:76)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.runMultiVariableSearch(FixTypesVisitor.java:119)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    public static final void o(ma4 ma4Var, la4 la4Var, et5 et5Var, et5 et5Var2, boolean z, boolean z2, uu5 uu5Var, int i) {
        ma4 ma4Var2;
        uu5Var.k0(531156581);
        int i2 = i | (uu5Var.e(ma4Var.ordinal()) ? 4 : 2) | (uu5Var.e(la4Var.ordinal()) ? 32 : 16) | (uu5Var.h(z) ? 16384 : 8192) | (uu5Var.h(z2) ? 131072 : 65536);
        if (uu5Var.Y(i2 & 1, (74899 & i2) != 74898)) {
            sr9 sr9VarH0 = leg.H0(bf3.c0(ttf.f(pr9.q, 1.0f), bf3.a0(uu5Var), false), 16.0f, 0.0f, 2);
            xhd xhdVarA = uhd.a(new ee0(8.0f, true, new ds()), xe8.D, uu5Var, 6);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarH0);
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
            if (z) {
                uu5Var.i0(-953954762);
                ma4Var2 = ma4Var;
                e(ick.k0(ma4Var2, uu5Var), false, false, true, et5Var, uu5Var, 27648, 6);
                uu5Var.r(false);
            } else {
                ma4Var2 = ma4Var;
                uu5Var.i0(-953767367);
                uu5Var.r(false);
            }
            if (z2) {
                uu5Var.i0(-953732802);
                e(ick.j0(la4Var, uu5Var), la4Var != la4.t, false, !z, et5Var2, uu5Var, 24576, 4);
                uu5Var.r(false);
            } else {
                uu5Var.i0(-953460839);
                uu5Var.r(false);
            }
            uu5Var.r(r7);
        } else {
            ma4Var2 = ma4Var;
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new vd(ma4Var2, la4Var, et5Var, et5Var2, z, z2, i);
        }
    }

    public static final void p(a3b a3bVar, mx6 mx6Var, ml7 ml7Var, int i, float f, gt5 gt5Var, gt5 gt5Var2, et5 et5Var, et5 et5Var2, et5 et5Var3, uu5 uu5Var, int i2) {
        gt5 gt5Var3;
        uu5Var.k0(556816282);
        int i3 = i2 | (uu5Var.g(a3bVar) ? 4 : 2) | (uu5Var.g(mx6Var) ? 32 : 16) | (uu5Var.g(ml7Var) ? 256 : 128) | (uu5Var.e(i) ? 2048 : 1024) | (uu5Var.d(f) ? 16384 : 8192) | (uu5Var.i(gt5Var) ? 131072 : 65536) | (uu5Var.i(et5Var) ? 8388608 : 4194304) | (uu5Var.i(et5Var2) ? 67108864 : 33554432) | (uu5Var.i(et5Var3) ? 536870912 : 268435456);
        byte b = 0;
        if (uu5Var.Y(i3 & 1, (306783379 & i3) != 306783378)) {
            Object objT = uu5Var.T();
            if (objT == a13.a) {
                objT = new sp5((byte) 17);
                uu5Var.t0(objT);
            }
            gt5Var3 = gt5Var2;
            int i4 = (i3 & 14) | 196608 | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (57344 & i3);
            int i5 = i3 >> 3;
            d(a3bVar, mx6Var, ml7Var, i, f, (gt5) objT, et5Var, et5Var2, et5Var3, null, ul8.N(-227695016, new hj6(gt5Var3, gt5Var, b), uu5Var), uu5Var, i4 | (3670016 & i5) | (29360128 & i5) | (i5 & 234881024), 512);
        } else {
            gt5Var3 = gt5Var2;
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ij6(a3bVar, mx6Var, ml7Var, i, f, gt5Var, gt5Var3, et5Var, et5Var2, et5Var3, i2, (byte) 0);
        }
    }

    public static final void q(a3b a3bVar, mx6 mx6Var, ml7 ml7Var, int i, float f, gt5 gt5Var, gt5 gt5Var2, et5 et5Var, et5 et5Var2, et5 et5Var3, uu5 uu5Var, int i2) {
        gt5 gt5Var3;
        uu5Var.k0(1147219473);
        int i3 = i2 | (uu5Var.g(a3bVar) ? 4 : 2) | (uu5Var.g(mx6Var) ? 32 : 16) | (uu5Var.g(ml7Var) ? 256 : 128) | (uu5Var.e(i) ? 2048 : 1024) | (uu5Var.d(f) ? 16384 : 8192) | (uu5Var.i(gt5Var) ? 131072 : 65536) | (uu5Var.i(et5Var) ? 8388608 : 4194304) | (uu5Var.i(et5Var2) ? 67108864 : 33554432) | (uu5Var.i(et5Var3) ? 536870912 : 268435456);
        byte b = 1;
        if (uu5Var.Y(i3 & 1, (306783379 & i3) != 306783378)) {
            Object objT = uu5Var.T();
            if (objT == a13.a) {
                objT = new sp5((byte) 18);
                uu5Var.t0(objT);
            }
            gt5Var3 = gt5Var2;
            int i4 = (i3 & 14) | 196608 | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (57344 & i3);
            int i5 = i3 >> 3;
            d(a3bVar, mx6Var, ml7Var, i, f, (gt5) objT, et5Var, et5Var2, et5Var3, null, ul8.N(-956297325, new hj6(gt5Var3, gt5Var, b), uu5Var), uu5Var, i4 | (3670016 & i5) | (29360128 & i5) | (i5 & 234881024), 512);
        } else {
            gt5Var3 = gt5Var2;
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ij6(a3bVar, mx6Var, ml7Var, i, f, gt5Var, gt5Var3, et5Var, et5Var2, et5Var3, i2, (byte) 1);
        }
    }

    public static final void r(final String str, final boolean z, final t5h t5hVar, final String str2, final gt5 gt5Var, final et5 et5Var, uu5 uu5Var, final int i) {
        uu5Var.k0(-267558926);
        int i2 = i | (uu5Var.g(str) ? 4 : 2) | (uu5Var.h(z) ? 32 : 16) | (uu5Var.g(t5hVar) ? 256 : 128) | (uu5Var.i(gt5Var) ? 16384 : 8192) | (uu5Var.i(et5Var) ? 131072 : 65536);
        if (uu5Var.Y(i2 & 1, (74899 & i2) != 74898)) {
            Object objT = uu5Var.T();
            if (objT == a13.a) {
                objT = tb2.h(uu5Var);
            }
            c3a c3aVar = (c3a) objT;
            zz zzVarB = b00.b(z ? 1.0f : 0.0f, ayc.o0(250, 0, null, 6), str2, null, uu5Var, 3120, 20);
            zk4 zk4Var = p6h.g;
            r4h.b(str, ayc.p(pr9.q, c3aVar, null, false, null, null, et5Var, 28), rn3.G(((hc2) uu5Var.k(zk4Var)).b, ((hc2) uu5Var.k(zk4Var)).a, ((Number) zzVarB.getValue()).floatValue()), null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, gt5Var, t5h.a(t5hVar, 0L, 0L, null, null, 0L, new wie(wl2.c(0.6f, -72057594037927936L), 1065353216L, 4.0f), 0L, null, null, 0, 16769023), uu5Var, i2 & 14, ((i2 << 6) & 3670016) | 24960, 45048);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5(str, z, t5hVar, str2, gt5Var, et5Var, i) { // from class: vi6
                public final /* synthetic */ String q;
                public final /* synthetic */ boolean t;
                public final /* synthetic */ t5h u;
                public final /* synthetic */ String v;
                public final /* synthetic */ gt5 w;
                public final /* synthetic */ et5 x;

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(3073);
                    sj6.r(this.q, this.t, this.u, this.v, this.w, this.x, (uu5) obj, iK);
                    return woi.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:77:0x0230  */
    /* JADX WARN: Code duplicated, block: B:78:0x0232  */
    /* JADX WARN: Code duplicated, block: B:81:0x0239  */
    /* JADX WARN: Code duplicated, block: B:82:0x023b  */
    /* JADX WARN: Code duplicated, block: B:86:0x0249  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v23 */
    public static final void s(List list, int i, gt5 gt5Var, boolean z, et5 et5Var, uu5 uu5Var, int i2) {
        Object obj;
        ?? r4;
        boolean z2;
        int i3;
        int i4;
        String strL;
        boolean z3;
        boolean z4;
        boolean zE;
        Object objT;
        gt5 gt5Var2 = gt5Var;
        et5 et5Var2 = et5Var;
        uu5Var.k0(1597070493);
        int i5 = i2 | (uu5Var.g(list) ? 4 : 2) | (uu5Var.e(i) ? 32 : 16) | (uu5Var.i(gt5Var2) ? 256 : 128) | (uu5Var.h(z) ? 2048 : 1024) | (uu5Var.i(et5Var2) ? 16384 : 8192);
        if (uu5Var.Y(i5 & 1, (i5 & 9363) != 9362)) {
            sr9 sr9VarJ0 = leg.J0(ttf.f(pr9.q, 1.0f), 16.0f, 0.0f, 16.0f, 0.0f, 10);
            ee0 ee0Var = new ee0(24.0f, true, new ds());
            qg1 qg1Var = xe8.E;
            xhd xhdVarA = uhd.a(ee0Var, qg1Var, uu5Var, 54);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarJ0);
            u03.d.getClass();
            uu5Var.m0();
            boolean z5 = uu5Var.T;
            za7 za7Var = ci7.l0;
            if (z5) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var, xhdVarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var, numValueOf);
            tl8.K(uu5Var);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var, sr9VarF0);
            boolean z6 = (i5 & 14) == 4;
            Object objT2 = uu5Var.T();
            Object obj2 = a13.a;
            if (z6 || objT2 == obj2) {
                objT2 = new b4b(1.0f);
                uu5Var.t0(objT2);
            }
            b4b b4bVar = (b4b) objT2;
            t5h t5hVar = ((pl8) uu5Var.k(sl8.a)).b.f;
            long j = t5hVar.a.c;
            float fH = b4bVar.h();
            qt.f(j);
            long jM = qt.M(e6h.c(j) * fH, j & 1095216660480L);
            long j2 = t5hVar.b.d;
            float fH2 = b4bVar.h();
            qt.f(j2);
            t5h t5hVarA = t5h.a(t5hVar, 0L, jM, po5.w, null, 0L, null, qt.M(fH2 * e6h.c(j2), j2 & 1095216660480L), null, null, 0, 16646137);
            boolean zG = uu5Var.g(b4bVar);
            Object objT3 = uu5Var.T();
            if (zG || objT3 == obj2) {
                objT3 = new d2(b4bVar, (byte) 26);
                uu5Var.t0(objT3);
            }
            gt5 gt5Var3 = (gt5) objT3;
            if (1.0f <= 0.0d) {
                h17.a("invalid weight; must be greater than zero");
            }
            xj7 xj7Var = new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
            xhd xhdVarA2 = uhd.a(new ee0(24.0f, true, new ds()), qg1Var, uu5Var, 54);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, xj7Var);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, xhdVarA2);
            tl8.P(e00Var2, uu5Var, scbVarM2);
            tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF1);
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                obj = tj6.v;
                if (!zHasNext) {
                    break;
                }
                Object next = it.next();
                if (((tj6) next) != obj) {
                    arrayList.add(next);
                }
            }
            uu5Var.i0(-1297049350);
            int size = arrayList.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj3 = arrayList.get(i6);
                i6++;
                tj6 tj6Var = (tj6) obj3;
                int iIndexOf = list.indexOf(tj6Var);
                int iOrdinal = tj6Var.ordinal();
                if (iOrdinal == 0) {
                    z2 = false;
                    i3 = 1059742476;
                    i4 = R.string.home_tab_movies;
                } else if (iOrdinal != 1) {
                    if (iOrdinal == 2) {
                        z2 = false;
                        i3 = 1059747435;
                        i4 = R.string.home_tab_anime;
                    } else {
                        if (iOrdinal != 3) {
                            throw q8k.g(1059741144, uu5Var, false);
                        }
                        strL = cg5.l(uu5Var, 1059749899, R.string.home_tab_lists, uu5Var, false);
                    }
                    if (i == iIndexOf) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if ((i5 & 896) == 256) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    zE = z4 | uu5Var.e(iIndexOf);
                    objT = uu5Var.T();
                    if (zE || objT == obj2) {
                        objT = new oi6(gt5Var, iIndexOf, (byte) 0);
                        uu5Var.t0(objT);
                    }
                    r(strL, z3, t5hVarA, "tabAnimation", gt5Var3, (et5) objT, uu5Var, 3072);
                    arrayList = arrayList;
                    obj2 = obj2;
                } else {
                    z2 = false;
                    i3 = 1059744971;
                    i4 = R.string.home_tab_shows;
                }
                strL = cg5.l(uu5Var, i3, i4, uu5Var, z2);
                if (i == iIndexOf) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if ((i5 & 896) == 256) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                zE = z4 | uu5Var.e(iIndexOf);
                objT = uu5Var.T();
                if (zE) {
                    objT = new oi6(gt5Var, iIndexOf, (byte) 0);
                    uu5Var.t0(objT);
                } else {
                    objT = new oi6(gt5Var, iIndexOf, (byte) 0);
                    uu5Var.t0(objT);
                }
                r(strL, z3, t5hVarA, "tabAnimation", gt5Var3, (et5) objT, uu5Var, 3072);
                arrayList = arrayList;
                obj2 = obj2;
            }
            gt5Var2 = gt5Var;
            Object obj4 = obj2;
            uu5Var.r(false);
            if (1.0f <= 0.0d) {
                h17.a("invalid weight; must be greater than zero");
            }
            ayc.k(uu5Var, new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true));
            int iIndexOf2 = list.indexOf(obj);
            if (iIndexOf2 >= 0) {
                uu5Var.i0(-1552910645);
                String strD0 = ual.d0(R.string.home_tab_lists, uu5Var);
                boolean z7 = i == iIndexOf2;
                boolean zE2 = ((i5 & 896) == 256) | uu5Var.e(iIndexOf2);
                Object objT4 = uu5Var.T();
                if (zE2 || objT4 == obj4) {
                    objT4 = new oi6(gt5Var2, iIndexOf2, (byte) 1);
                    uu5Var.t0(objT4);
                }
                et5 et5Var3 = (et5) objT4;
                r4 = 1;
                r(strD0, z7, t5hVarA, "listsTabAnimation", gt5Var3, et5Var3, uu5Var, 3072);
                uu5Var.r(false);
            } else {
                r4 = 1;
                uu5Var.i0(-1552524323);
                uu5Var.r(false);
            }
            uu5Var.r(r4);
            if (z) {
                uu5Var.i0(-471982914);
                et5Var2 = et5Var;
                m26.f(null, ul8.N(981225934, new gv0((Object) et5Var2, (byte) 3), uu5Var), uu5Var, 48, r4);
                uu5Var.r(false);
            } else {
                et5Var2 = et5Var;
                uu5Var.i0(-471549503);
                uu5Var.r(false);
            }
            uu5Var.r(r4);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new pi6(list, i, gt5Var2, z, et5Var2, i2);
        }
    }

    public static final Integer t(th9 th9Var, List list) {
        tj6 tj6Var;
        if (th9Var != null) {
            int iOrdinal = th9Var.ordinal();
            if (iOrdinal == 0) {
                tj6Var = tj6.q;
            } else if (iOrdinal == 1) {
                tj6Var = tj6.t;
            } else if (iOrdinal == 2) {
                tj6Var = tj6.u;
            } else {
                if (iOrdinal != 3) {
                    qp3.c();
                    return null;
                }
                tj6Var = tj6.v;
            }
            Integer numValueOf = Integer.valueOf(list.indexOf(tj6Var));
            if (numValueOf.intValue() >= 0) {
                return numValueOf;
            }
        }
        return null;
    }

    public static final sh9 u(tj6 tj6Var) {
        int iOrdinal = tj6Var.ordinal();
        if (iOrdinal == 0) {
            return sh9.q;
        }
        if (iOrdinal == 1) {
            return sh9.t;
        }
        if (iOrdinal == 2) {
            return sh9.u;
        }
        if (iOrdinal == 3) {
            return null;
        }
        qp3.c();
        return null;
    }
}
