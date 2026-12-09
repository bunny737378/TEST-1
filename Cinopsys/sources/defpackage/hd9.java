package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public abstract class hd9 {
    public static final fv7 a = pp6.A(100.0f, bn1.O(new wl2(0), new wl2(wl2.c(0.7f, -72057594037927936L))));
    public static final fv7 b = pp6.A(50.0f, bn1.O(new wl2(0), new wl2(wl2.c(0.3f, -72057594037927936L)), new wl2(wl2.c(0.8f, -72057594037927936L))));

    public static final void a(final qh9 qh9Var, final boolean z, final ja4 ja4Var, final et5 et5Var, final sr9 sr9Var, final et5 et5Var2, uu5 uu5Var, final int i) {
        int i2;
        sr9 sr9Var2;
        et5 et5Var3;
        uu5 uu5Var2 = uu5Var;
        et5Var.getClass();
        uu5Var2.k0(1419447837);
        if ((i & 6) == 0) {
            i2 = (uu5Var2.i(qh9Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var2.h(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var2.e(ja4Var.ordinal()) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var2.i(et5Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            sr9Var2 = sr9Var;
            i2 |= uu5Var2.g(sr9Var2) ? 16384 : 8192;
        } else {
            sr9Var2 = sr9Var;
        }
        if ((196608 & i) == 0) {
            et5Var3 = et5Var2;
            i2 |= uu5Var2.i(et5Var3) ? 131072 : 65536;
        } else {
            et5Var3 = et5Var2;
        }
        if (uu5Var2.Y(i2 & 1, (74899 & i2) != 74898)) {
            String str = (String) qh9Var.j.get(zs6.v);
            Integer numG0 = str != null ? edg.G0(10, str) : null;
            wh9 wh9Var = z ? wh9.t : wh9.u;
            int iOrdinal = ja4Var.ordinal();
            if (iOrdinal == 0) {
                int i3 = i2;
                uu5Var2.i0(-1476991757);
                d(qh9Var.c, qh9Var.f, et5Var, sr9Var, et5Var2, 0.0f, 0.0f, null, qh9Var.a, z, wh9Var, numG0, null, null, uu5Var, (i3 >> 3) & 65408, (i3 << 6) & 7168, 200672);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
            } else if (iOrdinal == 1) {
                int i4 = i2;
                uu5Var2.i0(-1476555773);
                b(qh9Var.c, qh9Var.g, qh9Var.f, et5Var, sr9Var, et5Var2, 0.0f, null, qh9Var.a, z, wh9Var, numG0, uu5Var2, i4 & 523264, (i4 << 6) & 7168);
                uu5Var2.r(false);
            } else {
                if (iOrdinal != 2) {
                    throw q8k.g(-1710213542, uu5Var2, false);
                }
                uu5Var2.i0(-1476071615);
                int i5 = i2;
                et5 et5Var4 = et5Var3;
                c(qh9Var.c, qh9Var.g, qh9Var.f, et5Var, sr9Var2, et5Var4, 0.0f, null, qh9Var.a, z, wh9Var, numG0, uu5Var2, i5 & 523264, (i5 << 6) & 7168);
                uu5Var2.r(false);
            }
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: dd9
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    hd9.a(qh9Var, z, ja4Var, et5Var, sr9Var, et5Var2, (uu5) obj, nal.K(i | 1));
                    return woi.a;
                }
            };
        }
    }

    public static final void b(String str, String str2, String str3, et5 et5Var, sr9 sr9Var, et5 et5Var2, float f, jsh jshVar, String str4, boolean z, wh9 wh9Var, Integer num, uu5 uu5Var, int i, int i2) {
        int i3;
        String str5;
        Integer num2;
        float f2;
        jsh jshVar2;
        boolean z2;
        et5 et5Var3;
        boolean z3;
        boolean z4;
        jsh jshVar3;
        uu5 uu5Var2 = uu5Var;
        str.getClass();
        et5Var.getClass();
        uu5Var2.k0(567491429);
        if ((i & 6) == 0) {
            i3 = (uu5Var2.g(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= uu5Var2.g(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            str5 = str3;
            i3 |= uu5Var2.g(str5) ? 256 : 128;
        } else {
            str5 = str3;
        }
        if ((i & 3072) == 0) {
            i3 |= uu5Var2.i(et5Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= uu5Var2.g(sr9Var) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i3 |= uu5Var2.i(et5Var2) ? 131072 : 65536;
        }
        int i4 = i3 | 920125440;
        int i5 = i2 | 54;
        if ((i2 & 384) == 0) {
            i5 |= uu5Var2.g(str4) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i5 |= uu5Var2.h(z) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i5 |= uu5Var2.e(wh9Var == null ? -1 : wh9Var.ordinal()) ? 16384 : 8192;
        }
        if ((i2 & 196608) == 0) {
            num2 = num;
            i5 |= uu5Var2.g(num2) ? 131072 : 65536;
        } else {
            num2 = num;
        }
        int i6 = i5;
        if (uu5Var2.Y(i4 & 1, ((306783379 & i4) == 306783378 && (i6 & 74899) == 74898) ? false : true)) {
            Context context = (Context) uu5Var2.k(st.b);
            l76 l76Var = (l76) uu5Var2.k(x13.h);
            int i7 = (i6 >> 12) & 126;
            int i8 = i4 << 3;
            int i9 = (i6 << 3) & 7168;
            String strP = e77.P(wh9Var, num2, str2, str4, uu5Var2, i7 | (i8 & 896) | i9);
            String strR = e77.R(wh9Var, num, str5, str4, uu5Var, i7 | (i4 & 896) | i9);
            if (strP != null) {
                strR = strP;
            }
            boolean z5 = strR == null || strR.length() == 0;
            boolean zG = uu5Var.g(strR);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (zG || objT == jy1Var) {
                if (strR != null) {
                    hv6 hv6Var = new hv6(context);
                    hv6Var.c = strR;
                    objT = hv6Var.a();
                } else {
                    objT = null;
                }
                uu5Var.t0(objT);
            }
            kv6 kv6Var = (kv6) objT;
            k3b k3bVarD0 = qgl.d0(0, 1, uu5Var);
            c3a c3aVar = (c3a) k3bVarD0.q;
            sr9 sr9VarK = d26.f(1.3675214f, ttf.f(sr9Var, 1.0f), false).K((sr9) k3bVarD0.t);
            if (et5Var2 == null) {
                uu5Var.i0(1147586711);
                uu5Var.r(false);
                z2 = false;
                et5Var3 = null;
            } else {
                uu5Var.i0(1147586712);
                boolean zI = uu5Var.i(l76Var) | uu5Var.g(et5Var2);
                Object objT2 = uu5Var.T();
                if (zI || objT2 == jy1Var) {
                    objT2 = new ed9(l76Var, et5Var2, (byte) 1);
                    uu5Var.t0(objT2);
                }
                z2 = false;
                uu5Var.r(false);
                et5Var3 = (et5) objT2;
            }
            sr9 sr9VarR = ayc.r(sr9VarK, c3aVar, null, false, null, null, et5Var3, et5Var, 444);
            wa9 wa9VarC = tn1.c(xe8.u, z2);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarR);
            u03.d.getClass();
            uu5Var.m0();
            boolean z6 = uu5Var.T;
            za7 za7Var = ci7.l0;
            if (z6) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var, wa9VarC);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var, numValueOf);
            tl8.K(uu5Var);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var, sr9VarF0);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarG = dtk.g(ttf.d(pr9Var, 1.0f), khd.b(8.0f));
            zk4 zk4Var = sl8.a;
            sr9 sr9VarA = pz6.a(v76.w(sr9VarG, ((pl8) uu5Var.k(zk4Var)).a.I, qt.e), c3aVar, (tz6) uu5Var.k(pz6.a));
            wa9 wa9VarC2 = tn1.c(xe8.A, false);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarA);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, wa9VarC2);
            tl8.P(e00Var2, uu5Var, scbVarM2);
            tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF1);
            if (z5 || kv6Var == null) {
                z3 = false;
                z4 = true;
                uu5Var.i0(823289673);
                uu5Var.r(false);
            } else {
                uu5Var.i0(822869716);
                z4 = true;
                qgl.a(kv6Var, str, ttf.d(pr9Var, 1.0f), s73.a, uu5Var, (i8 & 112) | 1573248, 1976);
                tn1.a(6, uu5Var, v76.v(ttf.d(pr9Var, 1.0f), a, null, 6));
                z3 = false;
                uu5Var.r(false);
            }
            boolean z7 = z4;
            r4h.b(str, leg.F0(pr9Var, 12.0f), -4294967296L, null, 0L, null, po5.y, 0L, null, null, 0L, 2, false, 2, 0, null, ((pl8) uu5Var.k(zk4Var)).b.i, uu5Var, (i4 & 14) | 1573296, 24960, 110520);
            uu5Var.r(z7);
            sr9 sr9VarG2 = tl8.G(leg.J0(yn1.a.a(pr9Var, xe8.w), 0.0f, 0.0f, 8.0f, 0.0f, 11), 0.0f, -2.0f, z7 ? 1 : 0);
            jsh jshVar4 = jsh.q;
            if (str4 != null) {
                uu5Var.i0(-1741368709);
                r9g.d(str4, z, sr9VarG2, null, false, uu5Var, (i6 >> 6) & 126, 24);
                uu5Var2 = uu5Var;
                uu5Var2.r(z3);
                jshVar3 = jshVar4;
            } else {
                uu5Var.i0(-1741191854);
                jshVar3 = jshVar4;
                r9g.c(jshVar3, false, sr9VarG2, false, false, false, false, null, null, null, uu5Var, ((i4 >> 21) & 126) | ((i4 >> 18) & 7168) | ((i6 << 12) & 57344) | ((i6 << 18) & 29360128), 864);
                uu5Var2 = uu5Var;
                uu5Var2.r(z3);
            }
            uu5Var2.r(z7);
            jshVar2 = jshVar3;
            f2 = 8.0f;
        } else {
            uu5Var2.b0();
            f2 = f;
            jshVar2 = jshVar;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new gd9(str, str2, str3, et5Var, sr9Var, et5Var2, f2, jshVar2, str4, z, wh9Var, num, i, i2, (byte) 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v26 */
    public static final void c(String str, String str2, String str3, et5 et5Var, sr9 sr9Var, et5 et5Var2, float f, jsh jshVar, String str4, boolean z, wh9 wh9Var, Integer num, uu5 uu5Var, int i, int i2) {
        int i3;
        Integer num2;
        float f2;
        jsh jshVar2;
        uu5 uu5Var2;
        boolean z2;
        et5 et5Var3;
        pr9 pr9Var;
        e00 e00Var;
        e00 e00Var2;
        e00 e00Var3;
        e00 e00Var4;
        et5 et5Var4;
        boolean z3;
        ?? r9;
        uu5 uu5Var3;
        ?? r0;
        uu5 uu5Var4;
        jsh jshVar3;
        uu5 uu5Var5;
        uu5 uu5Var6 = uu5Var;
        str.getClass();
        et5Var.getClass();
        uu5Var6.k0(-1262505437);
        if ((i & 6) == 0) {
            i3 = (uu5Var6.g(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= uu5Var6.g(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= uu5Var6.g(str3) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= uu5Var6.i(et5Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= uu5Var6.g(sr9Var) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i3 |= uu5Var6.i(et5Var2) ? 131072 : 65536;
        }
        int i4 = i3 | 920125440;
        int i5 = i2 | 54;
        if ((i2 & 384) == 0) {
            i5 |= uu5Var6.g(str4) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i5 |= uu5Var6.h(z) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i5 |= uu5Var6.e(wh9Var == null ? -1 : wh9Var.ordinal()) ? 16384 : 8192;
        }
        if ((i2 & 196608) == 0) {
            num2 = num;
            i5 |= uu5Var6.g(num2) ? 131072 : 65536;
        } else {
            num2 = num;
        }
        int i6 = i5;
        if (uu5Var6.Y(i4 & 1, ((306783379 & i4) == 306783378 && (i6 & 74899) == 74898) ? false : true)) {
            Context context = (Context) uu5Var6.k(st.b);
            l76 l76Var = (l76) uu5Var6.k(x13.h);
            int i7 = (i6 >> 12) & 126;
            int i8 = i4 << 3;
            int i9 = (i6 << 3) & 7168;
            String strP = e77.P(wh9Var, num2, str2, str4, uu5Var6, i7 | (i8 & 896) | i9);
            uu5 uu5Var7 = uu5Var;
            String strR = e77.R(wh9Var, num, str3, str4, uu5Var7, i7 | (i4 & 896) | i9);
            if (strP == null) {
                strP = strR;
            }
            boolean z4 = strP == null || strP.length() == 0;
            boolean zG = uu5Var7.g(strP);
            Object objT = uu5Var7.T();
            Object obj = a13.a;
            if (zG || objT == obj) {
                if (strP != null) {
                    hv6 hv6Var = new hv6(context);
                    hv6Var.c = strP;
                    objT = hv6Var.a();
                } else {
                    objT = null;
                }
                uu5Var7.t0(objT);
            }
            kv6 kv6Var = (kv6) objT;
            k3b k3bVarD0 = qgl.d0(0, 1, uu5Var7);
            c3a c3aVar = (c3a) k3bVarD0.q;
            sr9 sr9VarK = d26.f(2.0f, ttf.f(sr9Var, 1.0f), false).K((sr9) k3bVarD0.t);
            if (et5Var2 == null) {
                uu5Var7.i0(-269174055);
                uu5Var7.r(false);
                z2 = false;
                et5Var3 = null;
            } else {
                uu5Var7.i0(-269174054);
                boolean zI = uu5Var7.i(l76Var) | uu5Var7.g(et5Var2);
                Object objT2 = uu5Var7.T();
                if (zI || objT2 == obj) {
                    objT2 = new ed9(l76Var, et5Var2, (byte) 2);
                    uu5Var7.t0(objT2);
                }
                z2 = false;
                uu5Var7.r(false);
                et5Var3 = (et5) objT2;
            }
            sr9 sr9VarR = ayc.r(sr9VarK, c3aVar, null, false, null, null, et5Var3, et5Var, 444);
            wa9 wa9VarC = tn1.c(xe8.u, z2);
            int iHashCode = Long.hashCode(uu5Var7.U);
            scb scbVarM = uu5Var7.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var7, sr9VarR);
            u03.d.getClass();
            uu5Var7.m0();
            boolean z5 = uu5Var7.T;
            et5 et5Var5 = ci7.l0;
            if (z5) {
                uu5Var7.l(et5Var5);
            } else {
                uu5Var7.w0();
            }
            e00 e00Var5 = akd.y;
            tl8.P(e00Var5, uu5Var7, wa9VarC);
            e00 e00Var6 = akd.x;
            tl8.P(e00Var6, uu5Var7, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var7 = akd.z;
            tl8.P(e00Var7, uu5Var7, numValueOf);
            tl8.K(uu5Var7);
            e00 e00Var8 = akd.w;
            tl8.P(e00Var8, uu5Var7, sr9VarF0);
            pr9 pr9Var2 = pr9.q;
            boolean z6 = z4;
            sr9 sr9VarG = dtk.g(ttf.d(pr9Var2, 1.0f), khd.b(12.0f));
            egc egcVar = sl8.a;
            sr9 sr9VarA = pz6.a(v76.w(sr9VarG, ((pl8) uu5Var7.k(egcVar)).a.I, qt.e), c3aVar, (tz6) uu5Var7.k(pz6.a));
            wa9 wa9VarC2 = tn1.c(xe8.A, false);
            int iHashCode2 = Long.hashCode(uu5Var7.U);
            scb scbVarM2 = uu5Var7.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var7, sr9VarA);
            uu5Var7.m0();
            if (uu5Var7.T) {
                uu5Var7.l(et5Var5);
            } else {
                uu5Var7.w0();
            }
            tl8.P(e00Var5, uu5Var7, wa9VarC2);
            tl8.P(e00Var6, uu5Var7, scbVarM2);
            tb2.x(iHashCode2, uu5Var7, e00Var7, uu5Var7);
            tl8.P(e00Var8, uu5Var7, sr9VarF1);
            if (z6 || kv6Var == null) {
                pr9Var = pr9Var2;
                e00Var = e00Var6;
                e00Var2 = e00Var7;
                uu5Var7.i0(-1517059050);
                sr9 sr9VarD = ttf.d(pr9Var, 1.0f);
                wa9 wa9VarC3 = tn1.c(xe8.y, false);
                int iHashCode3 = Long.hashCode(uu5Var7.U);
                scb scbVarM3 = uu5Var7.m();
                sr9 sr9VarF2 = v7h.f0(uu5Var7, sr9VarD);
                uu5Var7.m0();
                if (uu5Var7.T) {
                    uu5Var7.l(et5Var5);
                } else {
                    uu5Var7.w0();
                }
                tl8.P(e00Var5, uu5Var7, wa9VarC3);
                tl8.P(e00Var, uu5Var7, scbVarM3);
                tb2.x(iHashCode3, uu5Var7, e00Var2, uu5Var7);
                e00Var3 = e00Var8;
                tl8.P(e00Var3, uu5Var7, sr9VarF2);
                int i10 = (i4 & 14) | 432;
                e00Var4 = e00Var5;
                et5Var4 = et5Var5;
                r4h.b(str, leg.F0(pr9Var, 16.0f), -4294967296L, null, 0L, null, null, 0L, null, new xyg(3), 0L, 2, false, 2, 0, null, ((pl8) uu5Var7.k(egcVar)).b.f, uu5Var, i10, 24960, 109560);
                uu5 uu5Var8 = uu5Var;
                z3 = true;
                uu5Var8.r(true);
                r9 = 0;
                uu5Var8.r(false);
                uu5Var3 = uu5Var8;
            } else {
                uu5Var7.i0(-1517505388);
                int i11 = (i8 & 112) | 1573248;
                pr9Var = pr9Var2;
                e00Var = e00Var6;
                e00Var2 = e00Var7;
                qgl.a(kv6Var, str, ttf.d(pr9Var2, 1.0f), s73.a, uu5Var7, i11, 1976);
                tn1.a(6, uu5Var7, v76.v(ttf.d(pr9Var, 1.0f), b, null, 6));
                r9 = 0;
                uu5Var7.r(false);
                e00Var4 = e00Var5;
                et5Var4 = et5Var5;
                e00Var3 = e00Var8;
                z3 = true;
                uu5Var3 = uu5Var7;
            }
            if (z6) {
                r0 = z3;
                uu5Var3.i0(-1515975445);
                uu5Var3.r(r9);
                uu5Var4 = uu5Var3;
            } else {
                uu5Var3.i0(-1516437686);
                sr9 sr9VarF3 = leg.F0(pr9Var, 16.0f);
                bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var3, r9);
                int iHashCode4 = Long.hashCode(uu5Var3.U);
                scb scbVarM4 = uu5Var3.m();
                sr9 sr9VarF4 = v7h.f0(uu5Var3, sr9VarF3);
                uu5Var3.m0();
                if (uu5Var3.T) {
                    uu5Var3.l(et5Var4);
                } else {
                    uu5Var3.w0();
                }
                tl8.P(e00Var4, uu5Var3, bo2VarA);
                tl8.P(e00Var, uu5Var3, scbVarM4);
                tb2.x(iHashCode4, uu5Var3, e00Var2, uu5Var3);
                tl8.P(e00Var3, uu5Var3, sr9VarF4);
                boolean z7 = z3;
                r4h.b(str, null, -4294967296L, null, 0L, null, po5.A, 0L, null, null, 0L, 2, false, 2, 0, null, ((pl8) uu5Var3.k(egcVar)).b.g, uu5Var, (i4 & 14) | 1573248, 24960, 110522);
                uu5 uu5Var9 = uu5Var;
                uu5Var9.r(z7);
                uu5Var9.r(false);
                r0 = z7;
                uu5Var4 = uu5Var9;
            }
            uu5Var4.r(r0);
            sr9 sr9VarG2 = tl8.G(leg.J0(yn1.a.a(pr9Var, xe8.w), 0.0f, 0.0f, 8.0f, 0.0f, 11), 0.0f, -2.0f, r0);
            jsh jshVar4 = jsh.q;
            if (str4 != null) {
                uu5Var4.i0(-1784824803);
                r9g.d(str4, z, sr9VarG2, null, false, uu5Var, (i6 >> 6) & 126, 24);
                uu5 uu5Var10 = uu5Var;
                uu5Var10.r(false);
                jshVar3 = jshVar4;
                uu5Var5 = uu5Var10;
            } else {
                uu5Var4.i0(-1784647948);
                jshVar3 = jshVar4;
                r9g.c(jshVar3, false, sr9VarG2, false, false, false, false, null, null, null, uu5Var, ((i4 >> 21) & 126) | ((i4 >> 18) & 7168) | ((i6 << 12) & 57344) | ((i6 << 18) & 29360128), 864);
                uu5 uu5Var11 = uu5Var;
                uu5Var11.r(false);
                uu5Var5 = uu5Var11;
            }
            uu5Var5.r(r0);
            jshVar2 = jshVar3;
            f2 = 12.0f;
            uu5Var2 = uu5Var5;
        } else {
            uu5Var6.b0();
            f2 = f;
            jshVar2 = jshVar;
            uu5Var2 = uu5Var6;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new gd9(str, str2, str3, et5Var, sr9Var, et5Var2, f2, jshVar2, str4, z, wh9Var, num, i, i2, (byte) 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x013d  */
    /* JADX WARN: Code duplicated, block: B:106:0x0146 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:107:0x0148  */
    /* JADX WARN: Code duplicated, block: B:108:0x014a  */
    /* JADX WARN: Code duplicated, block: B:110:0x014d  */
    /* JADX WARN: Code duplicated, block: B:112:0x0150  */
    /* JADX WARN: Code duplicated, block: B:113:0x0152  */
    /* JADX WARN: Code duplicated, block: B:115:0x0156  */
    /* JADX WARN: Code duplicated, block: B:116:0x0158  */
    /* JADX WARN: Code duplicated, block: B:118:0x015c  */
    /* JADX WARN: Code duplicated, block: B:119:0x015e  */
    /* JADX WARN: Code duplicated, block: B:125:0x019e  */
    /* JADX WARN: Code duplicated, block: B:129:0x01b1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:130:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:131:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:135:0x0201  */
    /* JADX WARN: Code duplicated, block: B:136:0x020d  */
    /* JADX WARN: Code duplicated, block: B:140:0x0226  */
    /* JADX WARN: Code duplicated, block: B:144:0x0241  */
    /* JADX WARN: Code duplicated, block: B:145:0x0243  */
    /* JADX WARN: Code duplicated, block: B:149:0x024d  */
    /* JADX WARN: Code duplicated, block: B:152:0x0290  */
    /* JADX WARN: Code duplicated, block: B:153:0x0294  */
    /* JADX WARN: Code duplicated, block: B:156:0x0304  */
    /* JADX WARN: Code duplicated, block: B:157:0x0308  */
    /* JADX WARN: Code duplicated, block: B:162:0x034e  */
    /* JADX WARN: Code duplicated, block: B:165:0x0366  */
    /* JADX WARN: Code duplicated, block: B:166:0x0372  */
    /* JADX WARN: Code duplicated, block: B:168:0x0395  */
    /* JADX WARN: Code duplicated, block: B:169:0x0399  */
    /* JADX WARN: Code duplicated, block: B:172:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:173:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:175:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:176:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:180:0x0427  */
    /* JADX WARN: Code duplicated, block: B:181:0x0446  */
    /* JADX WARN: Code duplicated, block: B:183:0x0493  */
    /* JADX WARN: Code duplicated, block: B:186:0x04aa  */
    /* JADX WARN: Code duplicated, block: B:188:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x008b  */
    /* JADX WARN: Code duplicated, block: B:45:0x0091  */
    /* JADX WARN: Code duplicated, block: B:47:0x0095  */
    /* JADX WARN: Code duplicated, block: B:49:0x009d  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:61:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:68:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:77:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:78:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:84:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:86:0x0104  */
    /* JADX WARN: Code duplicated, block: B:87:0x0107  */
    /* JADX WARN: Code duplicated, block: B:88:0x0109 A[PHI: r20
      0x0109: PHI (r20v4 int) = (r20v3 int), (r20v17 int), (r20v18 int) binds: [B:81:0x00f6, B:87:0x0107, B:86:0x0104] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:91:0x0111  */
    /* JADX WARN: Code duplicated, block: B:93:0x0115  */
    /* JADX WARN: Code duplicated, block: B:95:0x011d  */
    /* JADX WARN: Code duplicated, block: B:96:0x0120  */
    /* JADX WARN: Code duplicated, block: B:97:0x0122 A[PHI: r20
      0x0122: PHI (r20v6 int) = (r20v5 int), (r20v13 int), (r20v14 int) binds: [B:90:0x010f, B:96:0x0120, B:95:0x011d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v30 */
    public static final void d(final String str, final String str2, final et5 et5Var, final sr9 sr9Var, et5 et5Var2, float f, float f2, jsh jshVar, String str3, boolean z, final wh9 wh9Var, final Integer num, cz2 cz2Var, cz2 cz2Var2, uu5 uu5Var, final int i, final int i2, final int i3) {
        int i4;
        et5 et5Var3;
        int i5;
        int i6;
        int i7;
        String str4;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        boolean z2;
        final float f3;
        final float f4;
        final jsh jshVar2;
        final boolean z3;
        final cz2 cz2Var3;
        final cz2 cz2Var4;
        final et5 et5Var4;
        final String str5;
        f0d f0dVarW;
        et5 et5Var5;
        boolean z4;
        cz2 cz2Var5;
        cz2 cz2Var6;
        Context context;
        l76 l76Var;
        cz2 cz2Var7;
        String str6;
        String strR;
        boolean z5;
        boolean zG;
        cz2 cz2Var8;
        Object objT;
        boolean z6;
        int i17;
        kpe kpeVarA;
        boolean zI;
        Object objT2;
        boolean z7;
        et5 et5Var6;
        boolean z8;
        boolean z9;
        Object objT3;
        rg1 rg1Var;
        boolean z10;
        za7 za7Var;
        e00 e00Var;
        e00 e00Var2;
        e00 e00Var3;
        e00 e00Var4;
        pr9 pr9Var;
        za7 za7Var2;
        boolean z11;
        uu5 uu5Var2;
        yn1 yn1Var;
        Integer num2;
        ?? r2;
        sr9 sr9VarG;
        jsh jshVar3;
        boolean z12;
        String str7;
        float f5;
        jsh jshVar4;
        uu5 uu5Var3;
        int i18;
        int iOrdinal;
        str.getClass();
        et5Var.getClass();
        uu5Var.k0(-71710994);
        if ((i & 6) == 0) {
            i4 = (uu5Var.g(str) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i & 48) == 0) {
            i4 |= uu5Var.g(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i4 |= uu5Var.i(et5Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i4 |= uu5Var.g(sr9Var) ? 2048 : 1024;
        }
        int i19 = i3 & 16;
        if (i19 == 0) {
            if ((i & 24576) == 0) {
                et5Var3 = et5Var2;
                i4 |= uu5Var.i(et5Var3) ? 16384 : 8192;
            }
            i5 = i4 | 920322048;
            i6 = i2 | 54;
            i7 = i3 & 4096;
            if (i7 != 0) {
                i8 = i2 | 438;
                str4 = str3;
            } else {
                if ((i2 & 384) == 0) {
                    str4 = str3;
                    if (uu5Var.g(str4)) {
                        i9 = 256;
                    } else {
                        i9 = 128;
                    }
                    i6 |= i9;
                } else {
                    str4 = str3;
                }
                i8 = i6;
            }
            i10 = i3 & 8192;
            if (i10 != 0) {
                i8 |= 3072;
            } else if ((i2 & 3072) == 0) {
                if (uu5Var.h(z)) {
                    i11 = 2048;
                } else {
                    i11 = 1024;
                }
                i8 |= i11;
            }
            if ((i2 & 24576) == 0) {
                if (wh9Var == null) {
                    iOrdinal = -1;
                } else {
                    iOrdinal = wh9Var.ordinal();
                }
                i8 |= uu5Var.e(iOrdinal) ? 16384 : 8192;
            }
            if ((196608 & i2) == 0) {
                if (uu5Var.g(num)) {
                    i18 = 131072;
                } else {
                    i18 = 65536;
                }
                i8 |= i18;
            }
            i12 = i3 & 65536;
            i13 = 1572864;
            if (i12 != 0) {
                i8 |= i13;
            } else if ((i2 & 1572864) == 0) {
                if (uu5Var.i(cz2Var)) {
                    i13 = 1048576;
                } else {
                    i13 = 524288;
                }
                i8 |= i13;
            }
            i14 = i3 & 131072;
            i15 = 12582912;
            if (i14 != 0) {
                i8 |= i15;
            } else if ((i2 & 12582912) == 0) {
                if (uu5Var.i(cz2Var2)) {
                    i15 = 8388608;
                } else {
                    i15 = 4194304;
                }
                i8 |= i15;
            }
            i16 = i8;
            if ((306783379 & i5) == 306783378 || (i16 & 4793491) != 4793490) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (uu5Var.Y(i5 & 1, z2)) {
                if (i19 != 0) {
                    et5Var5 = null;
                } else {
                    et5Var5 = et5Var3;
                }
                if (i7 != 0) {
                    str4 = null;
                }
                if (i10 != 0) {
                    z4 = true;
                } else {
                    z4 = z;
                }
                if (i12 != 0) {
                    cz2Var5 = null;
                } else {
                    cz2Var5 = cz2Var;
                }
                if (i14 != 0) {
                    cz2Var6 = null;
                } else {
                    cz2Var6 = cz2Var2;
                }
                context = (Context) uu5Var.k(st.b);
                l76Var = (l76) uu5Var.k(x13.h);
                int i20 = i5 << 3;
                cz2Var7 = cz2Var5;
                str6 = str4;
                strR = e77.R(wh9Var, num, str2, str6, uu5Var, ((i16 >> 12) & 126) | (i20 & 896) | ((i16 << 3) & 7168));
                if (strR != null || strR.length() == 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                zG = uu5Var.g(strR);
                cz2Var8 = cz2Var6;
                objT = uu5Var.T();
                z6 = z4;
                jy1 jy1Var = a13.a;
                if (zG || objT == jy1Var) {
                    if (strR != null) {
                        hv6 hv6Var = new hv6(context);
                        hv6Var.c = strR;
                        objT = hv6Var.a();
                    } else {
                        objT = null;
                    }
                    uu5Var.t0(objT);
                }
                kv6 kv6Var = (kv6) objT;
                k3b k3bVarD0 = qgl.d0(0, 1, uu5Var);
                c3a c3aVar = (c3a) k3bVarD0.q;
                sr9 sr9Var2 = (sr9) k3bVarD0.t;
                i17 = i16 >> 6;
                kpeVarA = fpe.a(str6, khd.b(8.0f), uu5Var, i17 & 14, 0);
                sr9 sr9VarK = d26.f(0.6666667f, ttf.t(sr9Var, 120.0f), false).K(kpeVarA.a).K(sr9Var2);
                if (et5Var5 == null) {
                    uu5Var.i0(-1741566386);
                    uu5Var.r(false);
                    et5Var6 = null;
                } else {
                    uu5Var.i0(-1741566385);
                    zI = uu5Var.i(l76Var) | uu5Var.g(et5Var5);
                    objT2 = uu5Var.T();
                    if (!zI || objT2 == jy1Var) {
                        z7 = false;
                        objT2 = new ed9(l76Var, et5Var5, (byte) 0);
                        uu5Var.t0(objT2);
                    } else {
                        z7 = false;
                    }
                    uu5Var.r(z7);
                    et5Var6 = (et5) objT2;
                }
                boolean zI2 = uu5Var.i(kpeVarA);
                if ((i5 & 896) == 256) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                z9 = zI2 | z8;
                objT3 = uu5Var.T();
                if (z9 || objT3 == jy1Var) {
                    objT3 = new tt(kpeVarA, et5Var, (byte) 29);
                    uu5Var.t0(objT3);
                }
                sr9 sr9VarR = ayc.r(sr9VarK, c3aVar, null, false, null, null, et5Var6, (et5) objT3, 444);
                rg1Var = xe8.u;
                wa9 wa9VarC = tn1.c(rg1Var, false);
                int iHashCode = Long.hashCode(uu5Var.U);
                scb scbVarM = uu5Var.m();
                sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarR);
                u03.d.getClass();
                uu5Var.m0();
                z10 = uu5Var.T;
                za7Var = ci7.l0;
                if (z10) {
                    uu5Var.l(za7Var);
                } else {
                    uu5Var.w0();
                }
                e00Var = akd.y;
                tl8.P(e00Var, uu5Var, wa9VarC);
                e00Var2 = akd.x;
                tl8.P(e00Var2, uu5Var, scbVarM);
                Integer numValueOf = Integer.valueOf(iHashCode);
                e00Var3 = akd.z;
                tl8.P(e00Var3, uu5Var, numValueOf);
                tl8.K(uu5Var);
                e00Var4 = akd.w;
                tl8.P(e00Var4, uu5Var, sr9VarF0);
                pr9Var = pr9.q;
                et5 et5Var7 = et5Var5;
                sr9 sr9VarA = pz6.a(v76.w(dtk.g(ttf.d(pr9Var, 1.0f), khd.b(8.0f)), ((pl8) uu5Var.k(sl8.a)).a.I, qt.e), c3aVar, (tz6) uu5Var.k(pz6.a));
                wa9 wa9VarC2 = tn1.c(xe8.y, false);
                int iHashCode2 = Long.hashCode(uu5Var.U);
                scb scbVarM2 = uu5Var.m();
                sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarA);
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(za7Var);
                } else {
                    uu5Var.w0();
                }
                tl8.P(e00Var, uu5Var, wa9VarC2);
                tl8.P(e00Var2, uu5Var, scbVarM2);
                tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
                tl8.P(e00Var4, uu5Var, sr9VarF1);
                e(i5 & 14, uu5Var, str);
                if (!z5 || kv6Var == null) {
                    za7Var2 = za7Var;
                    uu5 uu5Var4 = uu5Var;
                    z11 = false;
                    uu5Var4.i0(-37030904);
                    uu5Var4.r(false);
                    uu5Var2 = uu5Var4;
                } else {
                    uu5Var.i0(-37279803);
                    za7Var2 = za7Var;
                    uu5 uu5Var5 = uu5Var;
                    qgl.a(kv6Var, str, ttf.d(pr9Var, 1.0f), s73.a, uu5Var5, (i20 & 112) | 1573248, 1976);
                    z11 = false;
                    uu5Var5.r(false);
                    uu5Var2 = uu5Var5;
                }
                yn1Var = yn1.a;
                if (cz2Var7 == 0) {
                    uu5Var2.i0(-36995596);
                    uu5Var2.r(z11);
                    num2 = 0;
                } else {
                    uu5Var2.i0(-36995595);
                    sr9 sr9VarA2 = yn1Var.a(pr9Var, rg1Var);
                    wa9 wa9VarC3 = tn1.c(rg1Var, z11);
                    int iHashCode3 = Long.hashCode(uu5Var2.U);
                    scb scbVarM3 = uu5Var2.m();
                    sr9 sr9VarF2 = v7h.f0(uu5Var2, sr9VarA2);
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(za7Var2);
                    } else {
                        uu5Var2.w0();
                    }
                    tl8.P(e00Var, uu5Var2, wa9VarC3);
                    tl8.P(e00Var2, uu5Var2, scbVarM3);
                    tb2.x(iHashCode3, uu5Var2, e00Var3, uu5Var2);
                    tl8.P(e00Var4, uu5Var2, sr9VarF2);
                    num2 = 0;
                    cz2Var7.p(uu5Var2, null);
                    uu5Var2.r(true);
                    z11 = false;
                    uu5Var2.r(false);
                }
                if (cz2Var8 == 0) {
                    uu5Var2.i0(-36821872);
                    uu5Var2.r(z11);
                    r2 = 1;
                } else {
                    uu5Var2.i0(-36821871);
                    sr9 sr9VarA3 = yn1Var.a(pr9Var, xe8.B);
                    wa9 wa9VarC4 = tn1.c(rg1Var, z11);
                    int iHashCode4 = Long.hashCode(uu5Var2.U);
                    scb scbVarM4 = uu5Var2.m();
                    sr9 sr9VarF3 = v7h.f0(uu5Var2, sr9VarA3);
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(za7Var2);
                    } else {
                        uu5Var2.w0();
                    }
                    tl8.P(e00Var, uu5Var2, wa9VarC4);
                    tl8.P(e00Var2, uu5Var2, scbVarM4);
                    tb2.x(iHashCode4, uu5Var2, e00Var3, uu5Var2);
                    tl8.P(e00Var4, uu5Var2, sr9VarF3);
                    cz2Var8.p(uu5Var2, num2);
                    r2 = 1;
                    uu5Var2.r(true);
                    z11 = false;
                    uu5Var2.r(false);
                }
                uu5Var2.r(r2);
                sr9VarG = tl8.G(leg.J0(yn1Var.a(pr9Var, xe8.w), 0.0f, 0.0f, 8.0f, 0.0f, 11), 0.0f, -2.0f, r2);
                jshVar3 = jsh.q;
                if (str6 != null) {
                    uu5Var2.i0(-693854330);
                    uu5 uu5Var6 = uu5Var2;
                    f5 = 120.0f;
                    r9g.d(str6, z6, sr9VarG, null, false, uu5Var6, i17 & 126, 24);
                    str7 = str6;
                    z12 = z6;
                    uu5Var6.r(z11);
                    jshVar4 = jshVar3;
                    uu5Var3 = uu5Var6;
                } else {
                    z12 = z6;
                    str7 = str6;
                    uu5 uu5Var7 = uu5Var2;
                    f5 = 120.0f;
                    uu5Var7.i0(-693677475);
                    jshVar4 = jshVar3;
                    r9g.c(jshVar4, false, sr9VarG, false, false, false, false, null, null, null, uu5Var, ((i5 >> 21) & 126) | ((i5 >> 18) & 7168) | ((i16 << 12) & 57344) | ((i16 << 18) & 29360128), 864);
                    uu5 uu5Var8 = uu5Var;
                    uu5Var8.r(z11);
                    uu5Var3 = uu5Var8;
                }
                uu5Var3.r(r2);
                cz2Var3 = cz2Var7;
                cz2Var4 = cz2Var8;
                f3 = f5;
                z3 = z12;
                jshVar2 = jshVar4;
                f4 = 8.0f;
                str5 = str7;
                et5Var4 = et5Var7;
            } else {
                uu5Var.b0();
                f3 = f;
                f4 = f2;
                jshVar2 = jshVar;
                z3 = z;
                cz2Var3 = cz2Var;
                cz2Var4 = cz2Var2;
                et5Var4 = et5Var3;
                str5 = str4;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: fd9
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iK = nal.K(i | 1);
                        int iK2 = nal.K(i2);
                        hd9.d(str, str2, et5Var, sr9Var, et5Var4, f3, f4, jshVar2, str5, z3, wh9Var, num, cz2Var3, cz2Var4, (uu5) obj, iK, iK2, i3);
                        return woi.a;
                    }
                };
            }
        }
        i4 |= 24576;
        et5Var3 = et5Var2;
        i5 = i4 | 920322048;
        i6 = i2 | 54;
        i7 = i3 & 4096;
        if (i7 != 0) {
            i8 = i2 | 438;
            str4 = str3;
        } else {
            if ((i2 & 384) == 0) {
                str4 = str3;
                if (uu5Var.g(str4)) {
                    i9 = 256;
                } else {
                    i9 = 128;
                }
                i6 |= i9;
            } else {
                str4 = str3;
            }
            i8 = i6;
        }
        i10 = i3 & 8192;
        if (i10 != 0) {
            i8 |= 3072;
        } else if ((i2 & 3072) == 0) {
            if (uu5Var.h(z)) {
                i11 = 2048;
            } else {
                i11 = 1024;
            }
            i8 |= i11;
        }
        if ((i2 & 24576) == 0) {
            if (wh9Var == null) {
                iOrdinal = -1;
            } else {
                iOrdinal = wh9Var.ordinal();
            }
            i8 |= uu5Var.e(iOrdinal) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            if (uu5Var.g(num)) {
                i18 = 131072;
            } else {
                i18 = 65536;
            }
            i8 |= i18;
        }
        i12 = i3 & 65536;
        i13 = 1572864;
        if (i12 != 0) {
            i8 |= i13;
        } else if ((i2 & 1572864) == 0) {
            if (uu5Var.i(cz2Var)) {
                i13 = 1048576;
            } else {
                i13 = 524288;
            }
            i8 |= i13;
        }
        i14 = i3 & 131072;
        i15 = 12582912;
        if (i14 != 0) {
            i8 |= i15;
        } else if ((i2 & 12582912) == 0) {
            if (uu5Var.i(cz2Var2)) {
                i15 = 8388608;
            } else {
                i15 = 4194304;
            }
            i8 |= i15;
        }
        i16 = i8;
        if ((306783379 & i5) == 306783378) {
            z2 = true;
        } else {
            z2 = true;
        }
        if (uu5Var.Y(i5 & 1, z2)) {
            if (i19 != 0) {
                et5Var5 = null;
            } else {
                et5Var5 = et5Var3;
            }
            if (i7 != 0) {
                str4 = null;
            }
            if (i10 != 0) {
                z4 = true;
            } else {
                z4 = z;
            }
            if (i12 != 0) {
                cz2Var5 = null;
            } else {
                cz2Var5 = cz2Var;
            }
            if (i14 != 0) {
                cz2Var6 = null;
            } else {
                cz2Var6 = cz2Var2;
            }
            context = (Context) uu5Var.k(st.b);
            l76Var = (l76) uu5Var.k(x13.h);
            int i21 = i5 << 3;
            cz2Var7 = cz2Var5;
            str6 = str4;
            strR = e77.R(wh9Var, num, str2, str6, uu5Var, ((i16 >> 12) & 126) | (i21 & 896) | ((i16 << 3) & 7168));
            if (strR != null) {
                z5 = true;
            } else {
                z5 = true;
            }
            zG = uu5Var.g(strR);
            cz2Var8 = cz2Var6;
            objT = uu5Var.T();
            z6 = z4;
            jy1 jy1Var2 = a13.a;
            if (zG) {
                if (strR != null) {
                    hv6 hv6Var2 = new hv6(context);
                    hv6Var2.c = strR;
                    objT = hv6Var2.a();
                } else {
                    objT = null;
                }
                uu5Var.t0(objT);
            } else {
                if (strR != null) {
                    hv6 hv6Var3 = new hv6(context);
                    hv6Var3.c = strR;
                    objT = hv6Var3.a();
                } else {
                    objT = null;
                }
                uu5Var.t0(objT);
            }
            kv6 kv6Var2 = (kv6) objT;
            k3b k3bVarD1 = qgl.d0(0, 1, uu5Var);
            c3a c3aVar2 = (c3a) k3bVarD1.q;
            sr9 sr9Var3 = (sr9) k3bVarD1.t;
            i17 = i16 >> 6;
            kpeVarA = fpe.a(str6, khd.b(8.0f), uu5Var, i17 & 14, 0);
            sr9 sr9VarK2 = d26.f(0.6666667f, ttf.t(sr9Var, 120.0f), false).K(kpeVarA.a).K(sr9Var3);
            if (et5Var5 == null) {
                uu5Var.i0(-1741566386);
                uu5Var.r(false);
                et5Var6 = null;
            } else {
                uu5Var.i0(-1741566385);
                zI = uu5Var.i(l76Var) | uu5Var.g(et5Var5);
                objT2 = uu5Var.T();
                if (zI) {
                    z7 = false;
                    objT2 = new ed9(l76Var, et5Var5, (byte) 0);
                    uu5Var.t0(objT2);
                } else {
                    z7 = false;
                    objT2 = new ed9(l76Var, et5Var5, (byte) 0);
                    uu5Var.t0(objT2);
                }
                uu5Var.r(z7);
                et5Var6 = (et5) objT2;
            }
            boolean zI3 = uu5Var.i(kpeVarA);
            if ((i5 & 896) == 256) {
                z8 = true;
            } else {
                z8 = false;
            }
            z9 = zI3 | z8;
            objT3 = uu5Var.T();
            if (z9) {
                objT3 = new tt(kpeVarA, et5Var, (byte) 29);
                uu5Var.t0(objT3);
            } else {
                objT3 = new tt(kpeVarA, et5Var, (byte) 29);
                uu5Var.t0(objT3);
            }
            sr9 sr9VarR2 = ayc.r(sr9VarK2, c3aVar2, null, false, null, null, et5Var6, (et5) objT3, 444);
            rg1Var = xe8.u;
            wa9 wa9VarC5 = tn1.c(rg1Var, false);
            int iHashCode5 = Long.hashCode(uu5Var.U);
            scb scbVarM5 = uu5Var.m();
            sr9 sr9VarF4 = v7h.f0(uu5Var, sr9VarR2);
            u03.d.getClass();
            uu5Var.m0();
            z10 = uu5Var.T;
            za7Var = ci7.l0;
            if (z10) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            e00Var = akd.y;
            tl8.P(e00Var, uu5Var, wa9VarC5);
            e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var, scbVarM5);
            Integer numValueOf2 = Integer.valueOf(iHashCode5);
            e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var, numValueOf2);
            tl8.K(uu5Var);
            e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var, sr9VarF4);
            pr9Var = pr9.q;
            et5 et5Var8 = et5Var5;
            sr9 sr9VarA4 = pz6.a(v76.w(dtk.g(ttf.d(pr9Var, 1.0f), khd.b(8.0f)), ((pl8) uu5Var.k(sl8.a)).a.I, qt.e), c3aVar2, (tz6) uu5Var.k(pz6.a));
            wa9 wa9VarC6 = tn1.c(xe8.y, false);
            int iHashCode6 = Long.hashCode(uu5Var.U);
            scb scbVarM6 = uu5Var.m();
            sr9 sr9VarF5 = v7h.f0(uu5Var, sr9VarA4);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, wa9VarC6);
            tl8.P(e00Var2, uu5Var, scbVarM6);
            tb2.x(iHashCode6, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF5);
            e(i5 & 14, uu5Var, str);
            if (z5) {
                za7Var2 = za7Var;
                uu5 uu5Var9 = uu5Var;
                z11 = false;
                uu5Var9.i0(-37030904);
                uu5Var9.r(false);
                uu5Var2 = uu5Var9;
            } else {
                za7Var2 = za7Var;
                uu5 uu5Var10 = uu5Var;
                z11 = false;
                uu5Var10.i0(-37030904);
                uu5Var10.r(false);
                uu5Var2 = uu5Var10;
            }
            yn1Var = yn1.a;
            if (cz2Var7 == 0) {
                uu5Var2.i0(-36995596);
                uu5Var2.r(z11);
                num2 = 0;
            } else {
                uu5Var2.i0(-36995595);
                sr9 sr9VarA5 = yn1Var.a(pr9Var, rg1Var);
                wa9 wa9VarC7 = tn1.c(rg1Var, z11);
                int iHashCode7 = Long.hashCode(uu5Var2.U);
                scb scbVarM7 = uu5Var2.m();
                sr9 sr9VarF6 = v7h.f0(uu5Var2, sr9VarA5);
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(za7Var2);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(e00Var, uu5Var2, wa9VarC7);
                tl8.P(e00Var2, uu5Var2, scbVarM7);
                tb2.x(iHashCode7, uu5Var2, e00Var3, uu5Var2);
                tl8.P(e00Var4, uu5Var2, sr9VarF6);
                num2 = 0;
                cz2Var7.p(uu5Var2, null);
                uu5Var2.r(true);
                z11 = false;
                uu5Var2.r(false);
            }
            if (cz2Var8 == 0) {
                uu5Var2.i0(-36821872);
                uu5Var2.r(z11);
                r2 = 1;
            } else {
                uu5Var2.i0(-36821871);
                sr9 sr9VarA6 = yn1Var.a(pr9Var, xe8.B);
                wa9 wa9VarC8 = tn1.c(rg1Var, z11);
                int iHashCode8 = Long.hashCode(uu5Var2.U);
                scb scbVarM8 = uu5Var2.m();
                sr9 sr9VarF7 = v7h.f0(uu5Var2, sr9VarA6);
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(za7Var2);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(e00Var, uu5Var2, wa9VarC8);
                tl8.P(e00Var2, uu5Var2, scbVarM8);
                tb2.x(iHashCode8, uu5Var2, e00Var3, uu5Var2);
                tl8.P(e00Var4, uu5Var2, sr9VarF7);
                cz2Var8.p(uu5Var2, num2);
                r2 = 1;
                uu5Var2.r(true);
                z11 = false;
                uu5Var2.r(false);
            }
            uu5Var2.r(r2);
            sr9VarG = tl8.G(leg.J0(yn1Var.a(pr9Var, xe8.w), 0.0f, 0.0f, 8.0f, 0.0f, 11), 0.0f, -2.0f, r2);
            jshVar3 = jsh.q;
            if (str6 != null) {
                uu5Var2.i0(-693854330);
                uu5 uu5Var11 = uu5Var2;
                f5 = 120.0f;
                r9g.d(str6, z6, sr9VarG, null, false, uu5Var11, i17 & 126, 24);
                str7 = str6;
                z12 = z6;
                uu5Var11.r(z11);
                jshVar4 = jshVar3;
                uu5Var3 = uu5Var11;
            } else {
                z12 = z6;
                str7 = str6;
                uu5 uu5Var12 = uu5Var2;
                f5 = 120.0f;
                uu5Var12.i0(-693677475);
                jshVar4 = jshVar3;
                r9g.c(jshVar4, false, sr9VarG, false, false, false, false, null, null, null, uu5Var, ((i5 >> 21) & 126) | ((i5 >> 18) & 7168) | ((i16 << 12) & 57344) | ((i16 << 18) & 29360128), 864);
                uu5 uu5Var13 = uu5Var;
                uu5Var13.r(z11);
                uu5Var3 = uu5Var13;
            }
            uu5Var3.r(r2);
            cz2Var3 = cz2Var7;
            cz2Var4 = cz2Var8;
            f3 = f5;
            z3 = z12;
            jshVar2 = jshVar4;
            f4 = 8.0f;
            str5 = str7;
            et5Var4 = et5Var8;
        } else {
            uu5Var.b0();
            f3 = f;
            f4 = f2;
            jshVar2 = jshVar;
            z3 = z;
            cz2Var3 = cz2Var;
            cz2Var4 = cz2Var2;
            et5Var4 = et5Var3;
            str5 = str4;
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: fd9
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(i | 1);
                    int iK2 = nal.K(i2);
                    hd9.d(str, str2, et5Var, sr9Var, et5Var4, f3, f4, jshVar2, str5, z3, wh9Var, num, cz2Var3, cz2Var4, (uu5) obj, iK, iK2, i3);
                    return woi.a;
                }
            };
        }
    }

    public static final void e(int i, uu5 uu5Var, String str) {
        int i2;
        uu5Var.k0(-265600038);
        if ((i & 6) == 0) {
            i2 = (uu5Var.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (uu5Var.Y(i2 & 1, (i2 & 3) != 2)) {
            zk4 zk4Var = sl8.a;
            r4h.b(str, leg.F0(pr9.q, 8.0f), ((pl8) uu5Var.k(zk4Var)).a.q, null, 0L, null, null, 0L, null, new xyg(3), 0L, 2, false, 3, 0, null, ((pl8) uu5Var.k(zk4Var)).b.k, uu5Var, (i2 & 14) | 48, 24960, 109560);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new jj3(str, i, (byte) 2);
        }
    }
}
