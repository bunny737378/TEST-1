package defpackage;

import com.cinopsys.movieshows.R;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public abstract class oah {
    public static final z2a a = m47.a(0, 5, 10, 15, 20, 25, 30, 35, 40, 45, 50, 55);
    public static final z2a b;
    public static final z2a c;

    static {
        z2a z2aVarA = m47.a(12, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11);
        b = z2aVarA;
        z2a z2aVar = new z2a(z2aVarA.b);
        int[] iArr = z2aVarA.a;
        int i = z2aVarA.b;
        for (int i2 = 0; i2 < i; i2++) {
            z2aVar.a((iArr[i2] % 12) + 12);
        }
        c = z2aVar;
    }

    public static final void a(sr9 sr9Var, float f, cz2 cz2Var, uu5 uu5Var, int i) {
        uu5Var.k0(-1041042571);
        int i2 = (uu5Var.g(sr9Var) ? 4 : 2) | i | (uu5Var.d(f) ? 32 : 16);
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            boolean z = (i2 & 112) == 32;
            Object objT = uu5Var.T();
            if (z || objT == a13.a) {
                objT = new lah(f);
                uu5Var.t0(objT);
            }
            wa9 wa9Var = (wa9) objT;
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9Var);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, wa9Var);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            fk2.t(6, cz2Var, uu5Var, true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new y5e(sr9Var, f, cz2Var, i, (byte) 1);
        }
    }

    public static final void b(go goVar, aah aahVar, uu5 uu5Var, int i) {
        int i2;
        uu5Var.k0(-1980690316);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? uu5Var.g(goVar) : uu5Var.i(goVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.g(aahVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.g(null) ? 256 : 128;
        }
        byte b2 = 1;
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            float f = (q6e.z(uu5Var) == 1 && goVar.q.q) ? 132.0f : 100.0f;
            boolean z = (i2 & 14) == 4 || ((i2 & 8) != 0 && uu5Var.i(goVar));
            Object objT = uu5Var.T();
            if (z || objT == a13.a) {
                objT = new eah(goVar, (byte) 0);
                uu5Var.t0(objT);
            }
            ick.d(new ggc[]{r4h.a.a(wki.a(3, uu5Var)), x13.j.a(eh7.q)}, ul8.N(-1100528716, new ybg(f, goVar, aahVar, (et5) objT), uu5Var), uu5Var, 48);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new cah(goVar, aahVar, i, b2);
        }
    }

    public static final void c(int i, go goVar, uu5 uu5Var, sr9 sr9Var, aah aahVar, boolean z) {
        int i2;
        sr9 sr9Var2;
        uu5Var.k0(-478841003);
        if ((i & 6) == 0) {
            i2 = (uu5Var.g(sr9Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.i(goVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.g(aahVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var.h(z) ? 2048 : 1024;
        }
        if (uu5Var.Y(i2 & 1, (i2 & 1171) != 1170)) {
            sj5 sj5Var = (sj5) uu5Var.k(x13.f);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = fk2.g(uu5Var);
            }
            ck5 ck5Var = (ck5) objT;
            Object objT2 = uu5Var.T();
            if (objT2 == jy1Var) {
                objT2 = fk2.g(uu5Var);
            }
            ck5 ck5Var2 = (ck5) objT2;
            Object objT3 = uu5Var.T();
            if (objT3 == jy1Var) {
                objT3 = fk2.g(uu5Var);
            }
            ck5 ck5Var3 = (ck5) objT3;
            Object objT4 = uu5Var.T();
            if (objT4 == jy1Var) {
                objT4 = fk2.g(uu5Var);
            }
            ck5 ck5Var4 = (ck5) objT4;
            sr9Var2 = sr9Var;
            sr9 sr9VarF = wpa.f(bv3.t(v76.w(sr9Var2, aahVar.a, khd.a).K(new ji2(goVar, z, goVar.q.f(), jn4.i0(0, uu5Var))), new b5h(goVar, aahVar, (byte) 1)));
            v76.d(goVar.q.f() == 1 ? a : b, sr9VarF, jn4.i0(3, uu5Var), null, ul8.N(747010833, new u14(goVar, aahVar, ck5Var, ck5Var2, z, sj5Var, ck5Var4, ck5Var3), uu5Var), uu5Var, 24576, 8);
        } else {
            sr9Var2 = sr9Var;
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new bah(sr9Var2, goVar, aahVar, z, i);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:65:0x0167, code lost:
    
        r5 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void d(defpackage.sr9 r37, defpackage.go r38, int r39, boolean r40, defpackage.sj5 r41, boolean r42, defpackage.uu5 r43, int r44) {
        /*
            Method dump skipped, instruction units count: 928
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oah.d(sr9, go, int, boolean, sj5, boolean, uu5, int):void");
    }

    public static final void e(int i, uu5 uu5Var, sr9 sr9Var) {
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(2100674302);
        int i2 = i | (uu5Var.g(sr9Var) ? 4 : 2);
        if (uu5Var2.Y(i2 & 1, (i2 & 3) != 2)) {
            t5h t5hVar = (t5h) uu5Var2.k(r4h.a);
            vu7.a(0.5f);
            t5h t5hVarA = t5h.a(t5hVar, 0L, 0L, null, null, 0L, null, 0L, null, new yu7(0.5f, 17, 0), 0, 15695871);
            Object objT = uu5Var2.T();
            if (objT == a13.a) {
                objT = new j4h((byte) 14);
                uu5Var2.t0(objT);
            }
            sr9 sr9VarA = a8e.a(sr9Var, (gt5) objT);
            wa9 wa9VarC = tn1.c(xe8.y, false);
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
            tl8.P(akd.y, uu5Var2, wa9VarC);
            tl8.P(akd.x, uu5Var2, scbVarM);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF0);
            r4h.b(":", tl8.G(pr9.q, 0.0f, -4.0f, 1), dn2.e(17, uu5Var2), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVarA, uu5Var, 54, 0, 131064);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new db(sr9Var, i, (byte) 27);
        }
    }

    public static final void f(go goVar, aah aahVar, uu5 uu5Var, int i) {
        int i2;
        boolean z;
        uu5Var.k0(-2034719658);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? uu5Var.g(goVar) : uu5Var.i(goVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.g(aahVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.g(null) ? 256 : 128;
        }
        byte b2 = 0;
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            bo2 bo2VarA = zn2.a(jn4.e, xe8.G, uu5Var, 6);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF0 = v7h.f0(uu5Var, pr9Var);
            u03.d.getClass();
            uu5Var.m0();
            boolean z2 = uu5Var.T;
            za7 za7Var = ci7.l0;
            if (z2) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var, bo2VarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var, numValueOf);
            tl8.K(uu5Var);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var, sr9VarF0);
            b(goVar, aahVar, uu5Var, i2 & 1022);
            if (goVar.q.q) {
                z = true;
                uu5Var.i0(-1222586602);
                uu5Var.r(false);
            } else {
                uu5Var.i0(-1223300625);
                sr9 sr9VarJ0 = leg.J0(pr9Var, 0.0f, 16.0f, 0.0f, 0.0f, 13);
                wa9 wa9VarC = tn1.c(xe8.u, false);
                int iHashCode2 = Long.hashCode(uu5Var.U);
                scb scbVarM2 = uu5Var.m();
                sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarJ0);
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
                g(ttf.q(pr9Var, 216.0f, 38.0f), goVar, x(aahVar, uu5Var), uu5Var, (i2 << 3) & 7280);
                z = true;
                uu5Var.r(true);
                uu5Var.r(false);
            }
            uu5Var.r(z);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new cah(goVar, aahVar, i, b2);
        }
    }

    public static final void g(sr9 sr9Var, go goVar, u9h u9hVar, uu5 uu5Var, int i) {
        int i2;
        uu5Var.k0(-606031626);
        if ((i & 6) == 0) {
            i2 = (uu5Var.g(sr9Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? uu5Var.g(goVar) : uu5Var.i(goVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.g(u9hVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var.g(null) ? 2048 : 1024;
        }
        if (uu5Var.Y(i2 & 1, (i2 & 1171) != 1170)) {
            uu5Var.i0(1754694070);
            boolean z = (i2 & 7168) == 2048;
            Object objT = uu5Var.T();
            if (z || objT == a13.a) {
                objT = new ou((byte) 11);
                uu5Var.t0(objT);
            }
            uu5Var.r(false);
            fje fjeVarB = kje.b(14, uu5Var);
            kje.b(6, uu5Var);
            fjeVarB.getClass();
            jhd jhdVar = (jhd) fjeVarB;
            i(sr9Var, goVar, u9hVar, (wa9) objT, kje.c(jhdVar), kje.a(jhdVar), uu5Var, (i2 & 1022) | ((i2 << 9) & 3670016));
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new dah(sr9Var, goVar, u9hVar, i, (byte) 1);
        }
    }

    public static final void h(int i, go goVar, uu5 uu5Var, sr9 sr9Var, aah aahVar, boolean z) {
        int i2;
        uu5Var.k0(901507182);
        if ((i & 6) == 0) {
            i2 = (uu5Var.i(goVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        byte b2 = 16;
        if ((i & 48) == 0) {
            i2 |= uu5Var.g(sr9Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.g(aahVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var.h(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= uu5Var.g(null) ? 16384 : 8192;
        }
        if (uu5Var.Y(i2 & 1, (i2 & 9363) != 9362)) {
            uu5Var.d0();
            if ((i & 1) != 0 && !uu5Var.D()) {
                uu5Var.b0();
            }
            uu5Var.s();
            Object objT = uu5Var.T();
            if (objT == a13.a) {
                objT = new j4h(b2);
                uu5Var.t0(objT);
            }
            sr9 sr9VarB = a8e.b(sr9Var, false, (gt5) objT);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var, 48);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarB);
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
            f(goVar, aahVar, uu5Var, (i2 & 14) | ((i2 >> 3) & 112) | ((i2 >> 6) & 896));
            ayc.k(uu5Var, ttf.t(pr9.q, 36.0f));
            c((i2 & 7168) | ((i2 << 3) & 112) | (i2 & 896), goVar, uu5Var, new oi2(), aahVar, z);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new bah(goVar, sr9Var, aahVar, z, i, (byte) 2);
        }
    }

    public static final void i(sr9 sr9Var, final go goVar, u9h u9hVar, wa9 wa9Var, jhd jhdVar, jhd jhdVar2, uu5 uu5Var, int i) {
        int i2;
        boolean z;
        boolean z2;
        Object obj;
        uu5Var.k0(889485609);
        if ((i & 6) == 0) {
            i2 = (uu5Var.g(sr9Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? uu5Var.g(goVar) : uu5Var.i(goVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.g(u9hVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var.g(wa9Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= uu5Var.g(jhdVar) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i2 |= uu5Var.g(jhdVar2) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= uu5Var.g(null) ? 1048576 : 524288;
        }
        int i3 = i2 | 12582912;
        if (uu5Var.Y(i3 & 1, (4793491 & i3) != 4793490)) {
            final t5h t5hVarA = wki.a(13, uu5Var);
            String strA = bv3.A(R.string.m3c_time_picker_period_toggle_description, uu5Var);
            int i4 = i3 & 112;
            boolean z3 = i4 == 32 || ((i3 & 64) != 0 && uu5Var.i(goVar));
            Object objT = uu5Var.T();
            Object obj2 = a13.a;
            Object obj3 = objT;
            if (z3 || objT == obj2) {
                Object gahVar = new gah(goVar, (byte) 3);
                uu5Var.t0(gahVar);
                obj3 = gahVar;
            }
            sr9 sr9VarP = pyk.p(sr9Var, (gt5) obj3);
            boolean zG = uu5Var.g(strA);
            Object objT2 = uu5Var.T();
            Object obj4 = objT2;
            if (zG || objT2 == obj2) {
                Object b5fVar = new b5f(strA, (byte) 19);
                uu5Var.t0(b5fVar);
                obj4 = b5fVar;
            }
            sr9 sr9VarY = s6e.Y(a8e.b(sr9VarP, false, (gt5) obj4));
            uu5Var.i0(97227921);
            uu5Var.r(false);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarK = sr9VarY.K(pr9Var).K(d77.d(pr9Var, goVar.z));
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarK);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, wa9Var);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            uu5Var.i0(-263114224);
            if (goVar.q.q) {
                z = true;
                z2 = false;
                uu5Var.i0(-259637822);
                uu5Var.r(false);
            } else {
                uu5Var.i0(-263078202);
                uu5Var.i0(-261379712);
                boolean z4 = !s(goVar);
                boolean z5 = i4 == 32 || ((i3 & 64) != 0 && uu5Var.i(goVar));
                Object objT3 = uu5Var.T();
                if (z5 || objT3 == obj2) {
                    z = true;
                    Object eahVar = new eah(goVar, (byte) 1);
                    uu5Var.t0(eahVar);
                    obj = eahVar;
                } else {
                    z = true;
                    obj = objT3;
                }
                final byte b2 = 0;
                int i5 = (i3 & 896) | 196608 | ((i3 >> 6) & 57344);
                m(z4, (et5) obj, u9hVar, null, ul8.N(844669755, new vt5() { // from class: hah
                    @Override // defpackage.vt5
                    public final Object g(Object obj5, Object obj6, Object obj7) {
                        byte b3 = b2;
                        woi woiVar = woi.a;
                        go goVar2 = goVar;
                        switch (b3) {
                            case 0:
                                uu5 uu5Var2 = (uu5) obj6;
                                int iIntValue = ((Integer) obj7).intValue();
                                if (!uu5Var2.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    uu5Var2.b0();
                                } else {
                                    boolean zS = oah.s(goVar2);
                                    t5h t5hVarA2 = t5hVarA;
                                    if (!zS) {
                                        t5hVarA2 = t5h.a(t5hVarA2, 0L, 0L, po5.A, null, 0L, null, 0L, null, null, 0, 16777211);
                                    }
                                    r4h.b(bv3.A(R.string.m3c_time_picker_am, uu5Var2), null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVarA2, uu5Var2, 0, 0, 131070);
                                }
                                break;
                            default:
                                uu5 uu5Var3 = (uu5) obj6;
                                int iIntValue2 = ((Integer) obj7).intValue();
                                if (!uu5Var3.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                    uu5Var3.b0();
                                } else {
                                    boolean zS2 = oah.s(goVar2);
                                    t5h t5hVarA3 = t5hVarA;
                                    if (zS2) {
                                        t5hVarA3 = t5h.a(t5hVarA3, 0L, 0L, po5.A, null, 0L, null, 0L, null, null, 0, 16777211);
                                    }
                                    r4h.b(bv3.A(R.string.m3c_time_picker_pm, uu5Var3), null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVarA3, uu5Var3, 0, 0, 131070);
                                }
                                break;
                        }
                        return woiVar;
                    }
                }, uu5Var), uu5Var, i5);
                boolean zS = s(goVar);
                boolean z6 = (i4 == 32 || ((i3 & 64) != 0 && uu5Var.i(goVar))) ? z ? 1 : 0 : false;
                Object objT4 = uu5Var.T();
                Object obj5 = objT4;
                if (z6 || objT4 == obj2) {
                    Object eahVar2 = new eah(goVar, (byte) 2);
                    uu5Var.t0(eahVar2);
                    obj5 = eahVar2;
                }
                final byte b3 = z ? (byte) 1 : (byte) 0;
                m(zS, (et5) obj5, u9hVar, null, ul8.N(-632095374, new vt5() { // from class: hah
                    @Override // defpackage.vt5
                    public final Object g(Object obj6, Object obj7, Object obj8) {
                        byte b4 = b3;
                        woi woiVar = woi.a;
                        go goVar2 = goVar;
                        switch (b4) {
                            case 0:
                                uu5 uu5Var2 = (uu5) obj7;
                                int iIntValue = ((Integer) obj8).intValue();
                                if (!uu5Var2.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    uu5Var2.b0();
                                } else {
                                    boolean zS2 = oah.s(goVar2);
                                    t5h t5hVarA2 = t5hVarA;
                                    if (!zS2) {
                                        t5hVarA2 = t5h.a(t5hVarA2, 0L, 0L, po5.A, null, 0L, null, 0L, null, null, 0, 16777211);
                                    }
                                    r4h.b(bv3.A(R.string.m3c_time_picker_am, uu5Var2), null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVarA2, uu5Var2, 0, 0, 131070);
                                }
                                break;
                            default:
                                uu5 uu5Var3 = (uu5) obj7;
                                int iIntValue2 = ((Integer) obj8).intValue();
                                if (!uu5Var3.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                    uu5Var3.b0();
                                } else {
                                    boolean zS3 = oah.s(goVar2);
                                    t5h t5hVarA3 = t5hVarA;
                                    if (zS3) {
                                        t5hVarA3 = t5h.a(t5hVarA3, 0L, 0L, po5.A, null, 0L, null, 0L, null, null, 0, 16777211);
                                    }
                                    r4h.b(bv3.A(R.string.m3c_time_picker_pm, uu5Var3), null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVarA3, uu5Var3, 0, 0, 131070);
                                }
                                break;
                        }
                        return woiVar;
                    }
                }, uu5Var), uu5Var, i5);
                z2 = false;
                uu5Var.r(false);
                uu5Var.r(false);
            }
            uu5Var.i0(-259612775);
            uu5Var.r(z2);
            uu5Var.r(z2);
            uu5Var.r(z);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new az2((Object) sr9Var, (Object) goVar, (Object) u9hVar, (Object) wa9Var, (Object) jhdVar, (Object) jhdVar2, i, (byte) 4);
        }
    }

    public static final void j(rah rahVar, sr9 sr9Var, aah aahVar, int i, uu5 uu5Var, int i2) {
        sr9 sr9Var2;
        aah aahVar2;
        int i3;
        int i4;
        sr9 sr9Var3;
        int i5;
        aah aahVar3;
        uu5Var.k0(-619286452);
        int i6 = i2 | (uu5Var.g(rahVar) ? 4 : 2) | 1200;
        if (uu5Var.Y(i6 & 1, (i6 & 1171) != 1170)) {
            uu5Var.d0();
            if ((i2 & 1) == 0 || uu5Var.D()) {
                cn2 cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
                aah aahVar4 = cn2Var.r0;
                if (aahVar4 == null) {
                    aah aahVar5 = new aah(dn2.d(cn2Var, 38), dn2.d(cn2Var, 25), dn2.d(cn2Var, 37), dn2.d(cn2Var, 23), dn2.d(cn2Var, 9), dn2.d(cn2Var, 17), dn2.d(cn2Var, 26), dn2.d(cn2Var, 40), dn2.d(cn2Var, 10), dn2.d(cn2Var, 18), dn2.d(cn2Var, 26), dn2.d(cn2Var, 38), dn2.d(cn2Var, 10), dn2.d(cn2Var, 17));
                    cn2Var.r0 = aahVar5;
                    aahVar4 = aahVar5;
                }
                int iZ = q6e.z(uu5Var);
                i4 = i6 & (-8065);
                sr9Var3 = pr9.q;
                aah aahVar6 = aahVar4;
                i5 = iZ;
                aahVar3 = aahVar6;
            } else {
                uu5Var.b0();
                aahVar3 = aahVar;
                i5 = i;
                i4 = i6 & (-8065);
                sr9Var3 = sr9Var;
            }
            uu5Var.s();
            k(rahVar, sr9Var3, aahVar3, i5, uu5Var, i4 & 8190);
            aahVar2 = aahVar3;
            i3 = i5;
            sr9Var2 = sr9Var3;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
            aahVar2 = aahVar;
            i3 = i;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new lu(rahVar, sr9Var2, aahVar2, i3, i2);
        }
    }

    public static final void k(rah rahVar, sr9 sr9Var, aah aahVar, int i, uu5 uu5Var, int i2) {
        int i3;
        uu5 uu5Var2;
        Integer num;
        go goVar;
        uu5Var.k0(-3751149);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? uu5Var.g(rahVar) : uu5Var.i(rahVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= uu5Var.g(sr9Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= uu5Var.g(aahVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= uu5Var.e(i) ? 2048 : 1024;
        }
        int i4 = i3 | 24576;
        if (uu5Var.Y(i4 & 1, (i4 & 9363) != 9362)) {
            uu5Var.d0();
            if ((i2 & 1) != 0 && !uu5Var.D()) {
                uu5Var.b0();
            }
            uu5Var.s();
            boolean z = (((Boolean) rpe.Y(0, 7, uu5Var).getValue()).booleanValue() || (((l27) ((n27) ((m27) uu5Var.k(x13.i))).a.getValue()).a == 2)) ? false : true;
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = new p1d();
                uu5Var.t0(objT);
            }
            p1d p1dVar = (p1d) objT;
            int i5 = i4 & 14;
            boolean z2 = i5 == 4 || ((i4 & 8) != 0 && uu5Var.g(rahVar));
            Object objT2 = uu5Var.T();
            if (z2 || objT2 == jy1Var) {
                objT2 = new go(rahVar, p1dVar);
                uu5Var.t0(objT2);
            }
            go goVar2 = (go) objT2;
            Integer numValueOf = Integer.valueOf(rahVar.u.h());
            Integer numValueOf2 = Integer.valueOf(rahVar.v.h());
            boolean zI = uu5Var.i(p1dVar) | uu5Var.i(goVar2) | (i5 == 4 || ((i4 & 8) != 0 && uu5Var.i(rahVar)));
            Object objT3 = uu5Var.T();
            if (zI || objT3 == jy1Var) {
                num = numValueOf;
                ryd rydVar = new ryd(p1dVar, goVar2, rahVar, null, (byte) 14);
                goVar = goVar2;
                uu5Var.t0(rydVar);
                objT3 = rydVar;
            } else {
                goVar = goVar2;
                num = numValueOf;
            }
            jn4.i(num, numValueOf2, (ut5) objT3, uu5Var);
            if (i == 1) {
                uu5Var.i0(-80438663);
                uu5Var2 = uu5Var;
                p(58352 & i4, goVar, uu5Var2, sr9Var, aahVar, z);
                uu5Var2.r(false);
            } else {
                uu5Var2 = uu5Var;
                uu5Var2.i0(-80220361);
                h(58352 & i4, goVar, uu5Var2, sr9Var, aahVar, z);
                uu5Var2.r(false);
            }
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ts5(rahVar, sr9Var, aahVar, i, i2);
        }
    }

    public static final void l(sr9 sr9Var, int i, go goVar, int i2, u9h u9hVar, et5 et5Var, uu5 uu5Var, int i3) {
        s0h s0hVar = u9hVar.g;
        uu5Var.k0(1881663166);
        int i4 = 2;
        int i5 = i3 | (uu5Var.g(sr9Var) ? 4 : 2) | (uu5Var.e(i) ? 32 : 16) | (uu5Var.g(goVar) ? 256 : 128) | (uu5Var.e(i2) ? 2048 : 1024) | (uu5Var.g(u9hVar) ? 16384 : 8192) | (uu5Var.g(null) ? 1048576 : 524288) | (uu5Var.i(et5Var) ? 8388608 : 4194304);
        if (uu5Var.Y(i5 & 1, (4793491 & i5) != 4793490)) {
            Boolean bool = Boolean.TRUE;
            Object objT = uu5Var.T();
            ja3 ja3Var = null;
            Object obj = a13.a;
            if (objT == obj) {
                objT = new sy(i4, ja3Var, (byte) 12);
                uu5Var.t0(objT);
            }
            jn4.h((ut5) objT, uu5Var, bool);
            boolean z = goVar.q.f() == i2;
            String strA = bv3.A(i2 == 0 ? R.string.m3c_time_picker_hour_selection : R.string.m3c_time_picker_minute_selection, uu5Var);
            uu5Var.i0(97093122);
            uu5Var.r(false);
            long j = z ? s0hVar.e : s0hVar.f;
            uu5Var.i0(97097664);
            uu5Var.r(false);
            long jB = s0hVar.b(true, false, z);
            boolean zG = uu5Var.g(strA);
            Object objT2 = uu5Var.T();
            if (zG || objT2 == obj) {
                objT2 = new b5f(strA, (byte) 20);
                uu5Var.t0(objT2);
            }
            sr9 sr9VarB = a8e.b(sr9Var, true, (gt5) objT2);
            uu5Var.i0(97116675);
            fje fjeVarB = kje.b(14, uu5Var);
            uu5Var.r(false);
            uu5Var.i0(-1284022049);
            uu5Var.r(false);
            boolean z2 = ((i5 & 7168) == 2048) | ((i5 & 896) == 256) | ((i5 & 29360128) == 8388608);
            Object objT3 = uu5Var.T();
            if (z2 || objT3 == obj) {
                objT3 = new w10(i2, goVar, et5Var);
                uu5Var.t0(objT3);
            }
            gjg.b(z, (et5) objT3, sr9VarB, false, fjeVarB, j, 0L, 0.0f, null, null, ul8.N(-320986392, new rpa(i2, goVar, i, jB), uu5Var), uu5Var, 0, 1480);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new rf1(sr9Var, i, goVar, i2, u9hVar, et5Var, i3);
        }
    }

    public static final void m(boolean z, et5 et5Var, u9h u9hVar, jhd jhdVar, cz2 cz2Var, uu5 uu5Var, int i) {
        int i2;
        jhd jhdVar2;
        int i3;
        jhd jhdVar3;
        uu5Var.k0(1699743818);
        if ((i & 6) == 0) {
            i2 = (uu5Var.h(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.i(et5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.g(u9hVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= uu5Var.g(null) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= uu5Var.i(cz2Var) ? 131072 : 65536;
        }
        if (uu5Var.Y(i2 & 1, (74899 & i2) != 74898)) {
            uu5Var.d0();
            if ((i & 1) == 0 || uu5Var.D()) {
                i3 = i2 & (-7169);
                jhdVar3 = khd.a;
            } else {
                uu5Var.b0();
                i3 = i2 & (-7169);
                jhdVar3 = jhdVar;
            }
            uu5Var.s();
            uu5Var.i0(-595946704);
            float f = foh.a;
            long j = u9hVar.d;
            long j2 = u9hVar.f;
            long j3 = u9hVar.c;
            long j4 = u9hVar.e;
            ned nedVar = in2.u;
            long jE = rn3.e(0.0f, 0.0f, 0.0f, 0.0f, nedVar);
            long jE2 = rn3.e(0.0f, 0.0f, 0.0f, 0.0f, nedVar);
            cn2 cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
            eoh eohVar = cn2Var.j0;
            if (eohVar == null) {
                eohVar = new eoh(dn2.d(cn2Var, 36), dn2.d(cn2Var, 18), wl2.c(0.1f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 18)), dn2.d(cn2Var, 25), dn2.d(cn2Var, 9));
                cn2Var.j0 = eohVar;
            }
            if (j == 16) {
                j = eohVar.a;
            }
            eoh eohVar2 = new eoh(j, j2 != 16 ? j2 : eohVar.b, jE != 16 ? jE : eohVar.c, jE2 != 16 ? jE2 : eohVar.d, j3 != 16 ? j3 : eohVar.e, j4 != 16 ? j4 : eohVar.f);
            joh johVar = new joh(khd.a, khd.b(12.0f), khd.b(12.0f));
            boolean z2 = (i3 & 112) == 32;
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (z2 || objT == jy1Var) {
                objT = new i4c(et5Var, (byte) 24);
                uu5Var.t0(objT);
            }
            gt5 gt5Var = (gt5) objT;
            sr9 sr9VarD = ttf.d(bn1.o0(pr9.q, z ? 0.0f : 1.0f), 1.0f);
            int i4 = i3 & 14;
            boolean z3 = i4 == 4;
            Object objT2 = uu5Var.T();
            if (z3 || objT2 == jy1Var) {
                objT2 = new q21((byte) 19, z);
                uu5Var.t0(objT2);
            }
            q6e.j(z, gt5Var, a8e.b(sr9VarD, false, (gt5) objT2), 0.0f, false, johVar, eohVar2, null, new s1b(0.0f, 0.0f, 0.0f, 0.0f), cz2Var, uu5Var, i4, ((i3 >> 9) & 896) | 6);
            uu5Var.r(false);
            jhdVar2 = jhdVar3;
        } else {
            uu5Var.b0();
            jhdVar2 = jhdVar;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new rf1(z, (Object) et5Var, (Object) u9hVar, (Object) jhdVar2, cz2Var, i, (byte) 6);
        }
    }

    public static final void n(go goVar, aah aahVar, uu5 uu5Var, int i) {
        int i2;
        boolean z;
        uu5Var.k0(-407468860);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? uu5Var.g(goVar) : uu5Var.i(goVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.g(aahVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.g(null) ? 256 : 128;
        }
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            xhd xhdVarA = uhd.a(jn4.e, xe8.D, uu5Var, 6);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF0 = v7h.f0(uu5Var, pr9Var);
            u03.d.getClass();
            uu5Var.m0();
            boolean z2 = uu5Var.T;
            za7 za7Var = ci7.l0;
            if (z2) {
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
            b(goVar, aahVar, uu5Var, i2 & 1022);
            if (goVar.q.q) {
                z = true;
                uu5Var.i0(1694341818);
                uu5Var.r(false);
            } else {
                uu5Var.i0(1693443283);
                sr9 sr9VarJ0 = leg.J0(pr9Var, 4.0f, 0.0f, 0.0f, 0.0f, 14);
                wa9 wa9VarC = tn1.c(xe8.u, false);
                int iHashCode2 = Long.hashCode(uu5Var.U);
                scb scbVarM2 = uu5Var.m();
                sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarJ0);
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
                o(ttf.q(pr9Var, 52.0f, 80.0f), goVar, x(aahVar, uu5Var), uu5Var, (i2 << 3) & 7280);
                z = true;
                uu5Var.r(true);
                uu5Var.r(false);
            }
            uu5Var.r(z);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new cah(goVar, aahVar, i, (byte) 2);
        }
    }

    public static final void o(sr9 sr9Var, go goVar, u9h u9hVar, uu5 uu5Var, int i) {
        int i2;
        u9h u9hVar2;
        uu5Var.k0(-2040118428);
        if ((i & 6) == 0) {
            i2 = (uu5Var.g(sr9Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? uu5Var.g(goVar) : uu5Var.i(goVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            u9hVar2 = u9hVar;
            i2 |= uu5Var.g(u9hVar2) ? 256 : 128;
        } else {
            u9hVar2 = u9hVar;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var.g(null) ? 2048 : 1024;
        }
        if (uu5Var.Y(i2 & 1, (i2 & 1171) != 1170)) {
            uu5Var.i0(914467264);
            boolean z = (i2 & 7168) == 2048;
            Object objT = uu5Var.T();
            if (z || objT == a13.a) {
                objT = new ou((byte) 12);
                uu5Var.t0(objT);
            }
            uu5Var.r(false);
            fje fjeVarB = kje.b(14, uu5Var);
            kje.b(6, uu5Var);
            fjeVarB.getClass();
            jhd jhdVar = (jhd) fjeVarB;
            jhd jhdVarD = kje.d(jhdVar);
            df4 df4Var = gje.i;
            i(sr9Var, goVar, u9hVar2, (wa9) objT, jhdVarD, jhd.b(jhdVar, df4Var, df4Var, null, null, 12), uu5Var, (i2 & 1022) | ((i2 << 9) & 3670016));
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new dah(sr9Var, goVar, u9hVar, i, (byte) 0);
        }
    }

    public static final void p(int i, go goVar, uu5 uu5Var, sr9 sr9Var, aah aahVar, boolean z) {
        int i2;
        uu5Var.k0(362821824);
        if ((i & 6) == 0) {
            i2 = (uu5Var.i(goVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.g(sr9Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.g(aahVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var.h(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= uu5Var.g(null) ? 16384 : 8192;
        }
        if (uu5Var.Y(i2 & 1, (i2 & 9363) != 9362)) {
            uu5Var.d0();
            if ((i & 1) != 0 && !uu5Var.D()) {
                uu5Var.b0();
            }
            uu5Var.s();
            Object objT = uu5Var.T();
            if (objT == a13.a) {
                objT = new j4h((byte) 15);
                uu5Var.t0(objT);
            }
            sr9 sr9VarB = a8e.b(sr9Var, false, (gt5) objT);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.H, uu5Var, 48);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarB);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, bo2VarA);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            n(goVar, aahVar, uu5Var, (i2 & 14) | ((i2 >> 3) & 112) | ((i2 >> 6) & 896));
            pr9 pr9Var = pr9.q;
            ayc.k(uu5Var, ttf.h(pr9Var, 36.0f));
            c((i2 & 7168) | ((i2 << 3) & 112) | (i2 & 896), goVar, uu5Var, ttf.p(pr9Var, 256.0f), aahVar, z);
            bvc.s(pr9Var, 24.0f, uu5Var, true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new bah(goVar, sr9Var, aahVar, z, i, (byte) 1);
        }
    }

    public static final int q(go goVar) {
        if (goVar.q.q) {
            return goVar.b() % 24;
        }
        if (goVar.b() % 12 == 0) {
            return 12;
        }
        return s(goVar) ? goVar.b() - 12 : goVar.b();
    }

    public static final long r(go goVar) {
        float fJ;
        float f;
        float fJ2 = (goVar.j() / 256.0f) * 24.0f;
        rah rahVar = goVar.q;
        if (rahVar.q && s(goVar) && rahVar.f() == 0) {
            fJ = goVar.j();
            f = 0.26953125f;
        } else {
            fJ = goVar.j();
            f = 0.39453125f;
        }
        float f2 = ((cf4) zsk.r(new cf4((fJ * f) - fJ2), new cf4(0.0f))).q + fJ2;
        return (((long) Float.floatToRawIntBits((goVar.j() / 2.0f) + (((float) Math.cos(((Number) goVar.C.d()).floatValue())) * f2))) << 32) | (((long) Float.floatToRawIntBits((goVar.j() / 2.0f) + (f2 * ((float) Math.sin(((Number) goVar.C.d()).floatValue()))))) & 4294967295L);
    }

    public static final boolean s(qah qahVar) {
        return qahVar.b() >= 12;
    }

    public static final boolean t(qah qahVar, int i) {
        if (qahVar.g()) {
            return i >= 0 && i < 24;
        }
        if (s(qahVar)) {
            return 12 <= i && i < 24;
        }
        return i >= 0 && i < 12;
    }

    public static final void u(qah qahVar, float f, float f2, float f3, long j) {
        if (qahVar.f() == 0 && qahVar.g()) {
            float fHypot = (float) Math.hypot(((int) (j >> 32)) - f, ((int) (j & 4294967295L)) - f2);
            if (s(qahVar)) {
                qahVar.c(qahVar.b() - (fHypot >= f3 ? 12 : 0));
            } else {
                qahVar.c(qahVar.b() + (fHypot < f3 ? 12 : 0));
            }
        }
    }

    public static final String v(int i, int i2, uu5 uu5Var, boolean z) {
        int i3;
        if (i == 1) {
            i3 = R.string.m3c_time_picker_minute_suffix;
        } else {
            i3 = z ? R.string.m3c_time_picker_hour_24h_suffix : R.string.m3c_time_picker_hour_suffix;
        }
        Object[] objArr = {Integer.valueOf(i2)};
        String strA = bv3.A(i3, uu5Var);
        Locale locale = ((kd8) uu5Var.k(x13.l)).a;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 1);
        return String.format(locale, strA, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public static final Object w(go goVar, float f, float f2, float f3, boolean z, long j, id5 id5Var, la3 la3Var) {
        nah nahVar;
        float f4;
        float fRint;
        float f5;
        float f6;
        long j2;
        boolean z2;
        float f7;
        float f8;
        go goVar2;
        boolean z3;
        go goVar3;
        if (la3Var instanceof nah) {
            nahVar = (nah) la3Var;
            int i = nahVar.D;
            if ((i & Integer.MIN_VALUE) != 0) {
                nahVar.D = i - Integer.MIN_VALUE;
            } else {
                nahVar = new nah(la3Var);
            }
        } else {
            nahVar = new nah(la3Var);
        }
        nah nahVar2 = nahVar;
        Object obj = nahVar2.C;
        int i2 = nahVar2.D;
        jc3 jc3Var = jc3.q;
        if (i2 != 0) {
            if (i2 == 1) {
                float f9 = nahVar2.z;
                long j3 = nahVar2.B;
                z2 = nahVar2.A;
                float f10 = nahVar2.y;
                f7 = nahVar2.x;
                f6 = nahVar2.w;
                goVar2 = nahVar2.v;
                d26.N(obj);
                f8 = f9;
                j2 = j3;
                f5 = f10;
            } else {
                if (i2 != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                z3 = nahVar2.A;
                goVar3 = nahVar2.v;
                d26.N(obj);
            }
            z2 = z3;
            goVar2 = goVar3;
            if (z2) {
                goVar2.p(1);
            }
            return woi.a;
        }
        d26.N(obj);
        float fAtan2 = ((float) Math.atan2(f2 - ((int) (j & 4294967295L)), f - ((int) (j >> 32)))) - 1.5707964f;
        if (fAtan2 < 0.0f) {
            fAtan2 += 6.2831855f;
        }
        if (goVar.q.f() == 1) {
            f4 = 0.10471976f;
            fRint = ((float) Math.rint((fAtan2 / 0.10471976f) / 5.0f)) * 5.0f;
        } else {
            f4 = 0.5235988f;
            fRint = (float) Math.rint(fAtan2 / 0.5235988f);
        }
        float f11 = fRint * f4;
        u(goVar, f, f2, f3, j);
        nahVar2.v = goVar;
        nahVar2.w = f;
        nahVar2.x = f2;
        f5 = f3;
        nahVar2.y = f5;
        nahVar2.A = z;
        nahVar2.B = j;
        nahVar2.z = f11;
        nahVar2.D = 1;
        if (goVar.n(f11, id5Var, true, nahVar2) != jc3Var) {
            f6 = f;
            j2 = j;
            z2 = z;
            f7 = f2;
            f8 = f11;
            goVar2 = goVar;
        }
        return jc3Var;
        if (goVar2.q.f() == 0 && z2) {
            nahVar2.v = goVar2;
            nahVar2.w = f6;
            nahVar2.x = f7;
            nahVar2.y = f5;
            nahVar2.A = z2;
            nahVar2.B = j2;
            nahVar2.z = f8;
            nahVar2.D = 2;
            if (bf3.p(100L, nahVar2) != jc3Var) {
                z3 = z2;
                goVar3 = goVar2;
                z2 = z3;
                goVar2 = goVar3;
            }
            return jc3Var;
        }
        if (z2) {
            goVar2.p(1);
        }
        return woi.a;
    }

    public static final u9h x(aah aahVar, uu5 uu5Var) {
        return new u9h(aahVar.c, aahVar.d, aahVar.g, aahVar.h, aahVar.i, aahVar.j, g.l(aahVar.m, aahVar.n, aahVar.k, aahVar.l, 0L, 0L, 0L, uu5Var, 2147483596));
    }
}
