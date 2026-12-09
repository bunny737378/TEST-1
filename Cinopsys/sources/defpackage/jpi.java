package defpackage;

import android.content.res.Configuration;
import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.Locale;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public abstract class jpi {
    public static final zk4 a = new zk4(new u3i(27), (byte) 1);

    public static final void a(m9 m9Var, do7 do7Var, String str, uu5 uu5Var, int i) {
        do7 do7Var2 = do7Var;
        String str2 = str;
        do7Var2.getClass();
        uu5Var.k0(1257836023);
        int i2 = i | (uu5Var.i(m9Var) ? 4 : 2) | (uu5Var.g(do7Var2) ? 32 : 16);
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            uu5Var.i0(1894611115);
            l6g l6gVar = x13.e;
            w04 w04Var = (w04) uu5Var.k(l6gVar);
            WeakHashMap weakHashMap = mak.w;
            int iN0 = w04Var.N0(nal.c(e9e.j(uu5Var).f, uu5Var).d() + 56.0f + 0.0f);
            uu5Var.r(false);
            int iN1 = ((w04) uu5Var.k(l6gVar)).N0(24.0f);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = new c4b(0);
                uu5Var.t0(objT);
            }
            c4b c4bVar = (c4b) objT;
            int i3 = i2 & 112;
            boolean zI = (i3 == 32) | uu5Var.i(str2);
            Object objT2 = uu5Var.T();
            if (zI || objT2 == jy1Var) {
                ttg ttgVar = new ttg(do7Var2, str2, c4bVar, null, (byte) 8);
                do7Var2 = do7Var2;
                c4bVar = c4bVar;
                str2 = str2;
                uu5Var.t0(ttgVar);
                objT2 = ttgVar;
            }
            jn4.i(do7Var2, str2, (ut5) objT2, uu5Var);
            boolean zI2 = uu5Var.i(m9Var) | (i3 == 32) | uu5Var.i(str2) | uu5Var.e(iN0) | uu5Var.e(iN1);
            Object objT3 = uu5Var.T();
            if (zI2 || objT3 == jy1Var) {
                s44 s44Var = new s44(m9Var, do7Var2, iN1, iN0, str2, c4bVar, (ja3) null);
                uu5Var.t0(s44Var);
                objT3 = s44Var;
            }
            jn4.h((ut5) objT3, uu5Var, m9Var);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ybg((Object) m9Var, (Object) do7Var, (Object) str, i, (byte) 13);
        }
    }

    public static final void b(final m9 m9Var, final boolean z, final nb1 nb1Var, final et5 et5Var, sr9 sr9Var, uu5 uu5Var, int i) {
        s6 s6Var = m9Var.a;
        uu5Var.k0(-1886290208);
        int i2 = i | (uu5Var.i(m9Var) ? 4 : 2) | (uu5Var.h(z) ? 32 : 16) | (uu5Var.g(nb1Var) ? 256 : 128) | (uu5Var.i(et5Var) ? 2048 : 1024) | (uu5Var.g(sr9Var) ? 16384 : 8192);
        if (uu5Var.Y(i2 & 1, (i2 & 9363) != 9362)) {
            w81 w81VarA = x71.a(s6Var, m9Var.c);
            final long jI = f81.i(w81VarA) << 32;
            final cn2 cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
            long jU = rn3.u(wl2.c(0.08f, jI), cn2Var.G);
            long jK = ick.K(f81.i(w81VarA), ((long) rn3.Y(jU)) & 4294967295L, 4.8d, ((hc2) uu5Var.k(p6h.g)).l) << 32;
            final sbk sbkVarN = z6.n(uu5Var);
            final Locale locale = ((Configuration) uu5Var.k(st.a)).getLocales().get(0);
            final String strD0 = ual.d0(z6.k(s6Var), uu5Var);
            String strD1 = ual.d0(z6.j(w81VarA), uu5Var);
            String strE0 = ual.e0(R.string.achievement_unlock_name, new Object[]{strD0, strD1}, uu5Var);
            int iA1 = xcg.a1(strE0, strD1, 0, 6);
            StringBuilder sb = new StringBuilder(16);
            ArrayList arrayList = new ArrayList();
            sb.append(strE0);
            if (iA1 >= 0) {
                arrayList.add(new y30(new f2g(jK, 0L, (po5) null, (fo5) null, (io5) null, (gn5) null, (String) null, 0L, (ge1) null, (f4h) null, (pd8) null, 0L, (j0h) null, (wie) null, 65534), iA1, strD1.length() + iA1, null, 8));
            }
            String string = sb.toString();
            ArrayList arrayList2 = new ArrayList(arrayList.size());
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                arrayList2.add(((y30) arrayList.get(i3)).a(sb.length()));
                i3++;
                arrayList = arrayList;
            }
            final b40 b40Var = new b40(string, arrayList2);
            final gt5 gt5Var = (gt5) uu5Var.k(roc.a);
            boolean zG = uu5Var.g(m9Var);
            Object objT = uu5Var.T();
            Object obj = a13.a;
            if (zG || objT == obj) {
                objT = g9.a(s6Var, m9Var.d);
                uu5Var.t0(objT);
            }
            final qb1 qb1Var = (qb1) objT;
            boolean zG2 = ((i2 & 896) == 256) | uu5Var.g(qb1Var);
            Object objT2 = uu5Var.T();
            if (zG2 || objT2 == obj) {
                objT2 = new pb(nb1Var, qb1Var, (byte) 2);
                uu5Var.t0(objT2);
            }
            final et5 et5Var2 = (et5) objT2;
            gjg.a(ttf.f(ttf.v(sr9Var, 0.0f, g06.b, 1), 1.0f), g06.a, jU, 0L, 0.0f, 1.0f, h8e.c(1.0f, wl2.c(0.6f, jI)), ul8.N(1264745147, new ut5() { // from class: gpi
                @Override // defpackage.ut5
                public final Object p(Object obj2, Object obj3) {
                    cn2 cn2Var2;
                    uu5 uu5Var2 = (uu5) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    if (uu5Var2.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                        qg1 qg1Var = xe8.D;
                        ce0 ce0Var = jn4.a;
                        xhd xhdVarA = uhd.a(ce0Var, qg1Var, uu5Var2, 48);
                        int iHashCode = Long.hashCode(uu5Var2.U);
                        scb scbVarM = uu5Var2.m();
                        pr9 pr9Var = pr9.q;
                        sr9 sr9VarF0 = v7h.f0(uu5Var2, pr9Var);
                        u03.d.getClass();
                        uu5Var2.m0();
                        boolean z2 = uu5Var2.T;
                        za7 za7Var = ci7.l0;
                        if (z2) {
                            uu5Var2.l(za7Var);
                        } else {
                            uu5Var2.w0();
                        }
                        e00 e00Var = akd.y;
                        tl8.P(e00Var, uu5Var2, xhdVarA);
                        e00 e00Var2 = akd.x;
                        tl8.P(e00Var2, uu5Var2, scbVarM);
                        Integer numValueOf = Integer.valueOf(iHashCode);
                        e00 e00Var3 = akd.z;
                        tl8.P(e00Var3, uu5Var2, numValueOf);
                        tl8.K(uu5Var2);
                        e00 e00Var4 = akd.w;
                        xj7 xj7VarH = bvc.h(uu5Var2, sr9VarF0, e00Var4, 1.0f, true);
                        m9 m9Var2 = m9Var;
                        boolean zI = uu5Var2.i(m9Var2);
                        sbk sbkVar = sbkVarN;
                        boolean zI2 = zI | uu5Var2.i(sbkVar);
                        Object objT3 = uu5Var2.T();
                        jy1 jy1Var = a13.a;
                        if (zI2 || objT3 == jy1Var) {
                            objT3 = new b5h(m9Var2, sbkVar, (byte) 6);
                            uu5Var2.t0(objT3);
                        }
                        sr9 sr9VarJ0 = leg.J0(ayc.q(a8e.b(xj7VarH, true, (gt5) objT3), false, ual.e0(R.string.edit_profile_open_service, new Object[]{strD0}, uu5Var2), null, et5Var2, 13), 16.0f, 12.0f, 0.0f, 12.0f, 4);
                        xhd xhdVarA2 = uhd.a(ce0Var, qg1Var, uu5Var2, 48);
                        int iHashCode2 = Long.hashCode(uu5Var2.U);
                        scb scbVarM2 = uu5Var2.m();
                        sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarJ0);
                        uu5Var2.m0();
                        if (uu5Var2.T) {
                            uu5Var2.l(za7Var);
                        } else {
                            uu5Var2.w0();
                        }
                        tl8.P(e00Var, uu5Var2, xhdVarA2);
                        tl8.P(e00Var2, uu5Var2, scbVarM2);
                        tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
                        tl8.P(e00Var4, uu5Var2, sr9VarF1);
                        w81 w81VarA2 = x71.a(m9Var2.a, m9Var2.b);
                        nb1 nb1Var2 = nb1Var;
                        qb1 qb1Var2 = qb1Var;
                        sr9 sr9VarG = hb1.g(pr9Var, nb1Var2, qb1Var2);
                        Object objT4 = uu5Var2.T();
                        if (objT4 == jy1Var) {
                            objT4 = new w4i((byte) 16);
                            uu5Var2.t0(objT4);
                        }
                        pa.d(w81VarA2, qb1Var2, z, a8e.a(sr9VarG, (gt5) objT4), uu5Var2, 384);
                        sr9 sr9VarJ1 = leg.J0(pr9Var, 12.0f, 2.0f, 0.0f, 0.0f, 12);
                        bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
                        int iHashCode3 = Long.hashCode(uu5Var2.U);
                        scb scbVarM3 = uu5Var2.m();
                        sr9 sr9VarF2 = v7h.f0(uu5Var2, sr9VarJ1);
                        uu5Var2.m0();
                        if (uu5Var2.T) {
                            uu5Var2.l(za7Var);
                        } else {
                            uu5Var2.w0();
                        }
                        tl8.P(e00Var, uu5Var2, bo2VarA);
                        tl8.P(e00Var2, uu5Var2, scbVarM3);
                        tb2.x(iHashCode3, uu5Var2, e00Var3, uu5Var2);
                        tl8.P(e00Var4, uu5Var2, sr9VarF2);
                        String strD2 = ual.d0(z6.p(nsh.g(m9Var2)), uu5Var2);
                        Locale locale2 = locale;
                        locale2.getClass();
                        String upperCase = strD2.toUpperCase(locale2);
                        upperCase.getClass();
                        zk4 zk4Var = sl8.a;
                        t5h t5hVar = ((pl8) uu5Var2.k(zk4Var)).b.n;
                        po5 po5Var = po5.z;
                        long jD = qt.D(1);
                        cn2 cn2Var3 = cn2Var;
                        r4h.b(upperCase, null, cn2Var3.s, null, 0L, null, po5Var, jD, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var2, 102236160, 0, 130746);
                        r4h.c(b40Var, null, cn2Var3.q, 0L, po5Var, 0L, null, 0L, 0, false, 0, 0, null, null, ((pl8) uu5Var2.k(zk4Var)).b.i, uu5Var2, 1572864, 0, 262074);
                        r4h.b(z6.q(m9Var2, sbkVar), null, cn2Var3.q, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.k, uu5Var2, 0, 0, 131066);
                        if (m9Var2.e > 0) {
                            uu5Var2.i0(-1128849445);
                            gt5 gt5Var2 = gt5Var;
                            boolean zG3 = uu5Var2.g(gt5Var2);
                            Object objT5 = uu5Var2.T();
                            if (zG3 || objT5 == jy1Var) {
                                objT5 = new fxe(gt5Var2, (byte) 29);
                                uu5Var2.t0(objT5);
                            }
                            cn2Var2 = cn2Var3;
                            gjg.c((et5) objT5, leg.J0(pr9Var, 0.0f, 8.0f, 0.0f, 0.0f, 13), false, khd.a, wl2.c(0.16f, jI), cn2Var3.q, 0.0f, 0.0f, null, null, ul8.N(428213271, new d9h(sbkVar, m9Var2, (byte) 4), uu5Var2), uu5Var2, 48, 964);
                            uu5Var2.r(false);
                        } else {
                            cn2Var2 = cn2Var3;
                            uu5Var2.i0(-1128009531);
                            uu5Var2.r(false);
                        }
                        uu5Var2.r(true);
                        uu5Var2.r(true);
                        ick.g(et5Var, ttf.p(pr9Var, 48.0f), false, null, null, null, ul8.N(145209465, new f7e(cn2Var2, (byte) 12), uu5Var2), uu5Var2, 1572912, 60);
                        uu5Var2.r(true);
                    } else {
                        uu5Var2.b0();
                    }
                    return woi.a;
                }
            }, uu5Var), uu5Var, 12779520, 24);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new hpi(m9Var, z, nb1Var, et5Var, sr9Var, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003d  */
    /* JADX WARN: Code duplicated, block: B:20:0x003f  */
    /* JADX WARN: Code duplicated, block: B:23:0x0047 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x0049  */
    /* JADX WARN: Code duplicated, block: B:27:0x0055  */
    /* JADX WARN: Code duplicated, block: B:29:0x005b  */
    /* JADX WARN: Code duplicated, block: B:32:0x0067  */
    /* JADX WARN: Code duplicated, block: B:34:0x0071  */
    /* JADX WARN: Code duplicated, block: B:36:0x0077  */
    /* JADX WARN: Code duplicated, block: B:37:0x0083  */
    /* JADX WARN: Code duplicated, block: B:39:0x0088  */
    /* JADX WARN: Code duplicated, block: B:41:0x008e  */
    /* JADX WARN: Code duplicated, block: B:42:0x009b  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:48:0x0123  */
    /* JADX WARN: Code duplicated, block: B:51:0x012f  */
    /* JADX WARN: Code duplicated, block: B:52:0x013c A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:53:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:? A[RETURN, SYNTHETIC] */
    public static final void c(final kpi kpiVar, sr9 sr9Var, float f, uu5 uu5Var, final int i, final int i2) {
        float f2;
        boolean z;
        final sr9 sr9Var2;
        final float f3;
        f0d f0dVarW;
        ut5 ut5Var;
        final float f4;
        m9 m9VarA;
        final pr9 pr9Var;
        mpi mpiVar;
        nb1 nb1Var;
        boolean zI;
        Object objT;
        ja3 ja3Var;
        kpiVar.getClass();
        uu5Var.k0(-1323848824);
        int i3 = (uu5Var.g(kpiVar) ? 4 : 2) | i;
        int i4 = i3 | 48;
        int i5 = i2 & 4;
        if (i5 == 0) {
            if ((i & 384) == 0) {
                f2 = f;
                i4 |= uu5Var.d(f2) ? 256 : 128;
            }
            if ((i4 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (uu5Var.Y(i4 & 1, z)) {
                if (i5 != 0) {
                    f2 = 16.0f;
                }
                f4 = f2;
                m9VarA = kpiVar.a();
                pr9Var = pr9.q;
                if (m9VarA == null) {
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        return;
                    }
                    final byte b = 0;
                    ut5Var = new ut5() { // from class: fpi
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            byte b2 = b;
                            woi woiVar = woi.a;
                            short s = i;
                            switch (b2) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int iK = nal.K(s | 1);
                                    jpi.c(kpiVar, pr9Var, f4, (uu5) obj, iK, i2);
                                    break;
                                case 1:
                                    ((Integer) obj2).getClass();
                                    int iK2 = nal.K(s | 1);
                                    jpi.c(kpiVar, pr9Var, f4, (uu5) obj, iK2, i2);
                                    break;
                                case 2:
                                    ((Integer) obj2).getClass();
                                    int iK3 = nal.K(s | 1);
                                    jpi.c(kpiVar, pr9Var, f4, (uu5) obj, iK3, i2);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int iK4 = nal.K(s | 1);
                                    jpi.c(kpiVar, pr9Var, f4, (uu5) obj, iK4, i2);
                                    break;
                            }
                            return woiVar;
                        }
                    };
                } else {
                    mpiVar = (mpi) uu5Var.k(a);
                    if (mpiVar == null) {
                        f0dVarW = uu5Var.w();
                        if (f0dVarW != null) {
                            return;
                        }
                        final byte b2 = 1;
                        ut5Var = new ut5() { // from class: fpi
                            @Override // defpackage.ut5
                            public final Object p(Object obj, Object obj2) {
                                byte b3 = b2;
                                woi woiVar = woi.a;
                                short s = i;
                                switch (b3) {
                                    case 0:
                                        ((Integer) obj2).getClass();
                                        int iK = nal.K(s | 1);
                                        jpi.c(kpiVar, pr9Var, f4, (uu5) obj, iK, i2);
                                        break;
                                    case 1:
                                        ((Integer) obj2).getClass();
                                        int iK2 = nal.K(s | 1);
                                        jpi.c(kpiVar, pr9Var, f4, (uu5) obj, iK2, i2);
                                        break;
                                    case 2:
                                        ((Integer) obj2).getClass();
                                        int iK3 = nal.K(s | 1);
                                        jpi.c(kpiVar, pr9Var, f4, (uu5) obj, iK3, i2);
                                        break;
                                    default:
                                        ((Integer) obj2).getClass();
                                        int iK4 = nal.K(s | 1);
                                        jpi.c(kpiVar, pr9Var, f4, (uu5) obj, iK4, i2);
                                        break;
                                }
                                return woiVar;
                            }
                        };
                    } else {
                        nb1Var = kpiVar.c;
                        if (nb1Var == null) {
                            f0dVarW = uu5Var.w();
                            if (f0dVarW != null) {
                                return;
                            }
                            final byte b3 = 2;
                            ut5Var = new ut5() { // from class: fpi
                                @Override // defpackage.ut5
                                public final Object p(Object obj, Object obj2) {
                                    byte b4 = b3;
                                    woi woiVar = woi.a;
                                    short s = i;
                                    switch (b4) {
                                        case 0:
                                            ((Integer) obj2).getClass();
                                            int iK = nal.K(s | 1);
                                            jpi.c(kpiVar, pr9Var, f4, (uu5) obj, iK, i2);
                                            break;
                                        case 1:
                                            ((Integer) obj2).getClass();
                                            int iK2 = nal.K(s | 1);
                                            jpi.c(kpiVar, pr9Var, f4, (uu5) obj, iK2, i2);
                                            break;
                                        case 2:
                                            ((Integer) obj2).getClass();
                                            int iK3 = nal.K(s | 1);
                                            jpi.c(kpiVar, pr9Var, f4, (uu5) obj, iK3, i2);
                                            break;
                                        default:
                                            ((Integer) obj2).getClass();
                                            int iK4 = nal.K(s | 1);
                                            jpi.c(kpiVar, pr9Var, f4, (uu5) obj, iK4, i2);
                                            break;
                                    }
                                    return woiVar;
                                }
                            };
                        } else {
                            zI = uu5Var.i(mpiVar) | uu5Var.i(m9VarA);
                            objT = uu5Var.T();
                            ja3Var = null;
                            if (zI || objT == a13.a) {
                                objT = new lhg((byte) 11, ja3Var, mpiVar, m9VarA);
                                uu5Var.t0(objT);
                            }
                            jn4.h((ut5) objT, uu5Var, m9VarA);
                            ul8.c(kpiVar.b, pr9Var, qr4.d(new x3g(1.0f, 400.0f, new a57(4294967297L)), 14).a(qr4.f(ayc.o0(250, 0, null, 6), 0.0f, 2)), qr4.m(ayc.o0(260, 0, null, 6), 14).a(qr4.g(ayc.o0(160, 0, null, 6), 0.0f, 2)), null, ul8.N(2086739376, new qf0(m9VarA, kpiVar, nb1Var, mpiVar, f4), uu5Var), uu5Var, 199728, 16);
                            sr9Var2 = pr9Var;
                            f3 = f4;
                        }
                    }
                }
                f0dVarW.d = ut5Var;
            }
            uu5Var.b0();
            sr9Var2 = sr9Var;
            f3 = f2;
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                final byte b4 = 3;
                ut5Var = new ut5() { // from class: fpi
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        byte b5 = b4;
                        woi woiVar = woi.a;
                        short s = i;
                        switch (b5) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iK = nal.K(s | 1);
                                jpi.c(kpiVar, sr9Var2, f3, (uu5) obj, iK, i2);
                                break;
                            case 1:
                                ((Integer) obj2).getClass();
                                int iK2 = nal.K(s | 1);
                                jpi.c(kpiVar, sr9Var2, f3, (uu5) obj, iK2, i2);
                                break;
                            case 2:
                                ((Integer) obj2).getClass();
                                int iK3 = nal.K(s | 1);
                                jpi.c(kpiVar, sr9Var2, f3, (uu5) obj, iK3, i2);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iK4 = nal.K(s | 1);
                                jpi.c(kpiVar, sr9Var2, f3, (uu5) obj, iK4, i2);
                                break;
                        }
                        return woiVar;
                    }
                };
                f0dVarW.d = ut5Var;
            }
        }
        i4 = i3 | 432;
        f2 = f;
        if ((i4 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (uu5Var.Y(i4 & 1, z)) {
            if (i5 != 0) {
                f2 = 16.0f;
            }
            f4 = f2;
            m9VarA = kpiVar.a();
            pr9Var = pr9.q;
            if (m9VarA == null) {
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    return;
                }
                final byte b5 = 0;
                ut5Var = new ut5() { // from class: fpi
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        byte b6 = b5;
                        woi woiVar = woi.a;
                        short s = i;
                        switch (b6) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iK = nal.K(s | 1);
                                jpi.c(kpiVar, pr9Var, f4, (uu5) obj, iK, i2);
                                break;
                            case 1:
                                ((Integer) obj2).getClass();
                                int iK2 = nal.K(s | 1);
                                jpi.c(kpiVar, pr9Var, f4, (uu5) obj, iK2, i2);
                                break;
                            case 2:
                                ((Integer) obj2).getClass();
                                int iK3 = nal.K(s | 1);
                                jpi.c(kpiVar, pr9Var, f4, (uu5) obj, iK3, i2);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iK4 = nal.K(s | 1);
                                jpi.c(kpiVar, pr9Var, f4, (uu5) obj, iK4, i2);
                                break;
                        }
                        return woiVar;
                    }
                };
            } else {
                mpiVar = (mpi) uu5Var.k(a);
                if (mpiVar == null) {
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        return;
                    }
                    final byte b6 = 1;
                    ut5Var = new ut5() { // from class: fpi
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            byte b7 = b6;
                            woi woiVar = woi.a;
                            short s = i;
                            switch (b7) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int iK = nal.K(s | 1);
                                    jpi.c(kpiVar, pr9Var, f4, (uu5) obj, iK, i2);
                                    break;
                                case 1:
                                    ((Integer) obj2).getClass();
                                    int iK2 = nal.K(s | 1);
                                    jpi.c(kpiVar, pr9Var, f4, (uu5) obj, iK2, i2);
                                    break;
                                case 2:
                                    ((Integer) obj2).getClass();
                                    int iK3 = nal.K(s | 1);
                                    jpi.c(kpiVar, pr9Var, f4, (uu5) obj, iK3, i2);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int iK4 = nal.K(s | 1);
                                    jpi.c(kpiVar, pr9Var, f4, (uu5) obj, iK4, i2);
                                    break;
                            }
                            return woiVar;
                        }
                    };
                } else {
                    nb1Var = kpiVar.c;
                    if (nb1Var == null) {
                        f0dVarW = uu5Var.w();
                        if (f0dVarW != null) {
                            return;
                        }
                        final byte b7 = 2;
                        ut5Var = new ut5() { // from class: fpi
                            @Override // defpackage.ut5
                            public final Object p(Object obj, Object obj2) {
                                byte b8 = b7;
                                woi woiVar = woi.a;
                                short s = i;
                                switch (b8) {
                                    case 0:
                                        ((Integer) obj2).getClass();
                                        int iK = nal.K(s | 1);
                                        jpi.c(kpiVar, pr9Var, f4, (uu5) obj, iK, i2);
                                        break;
                                    case 1:
                                        ((Integer) obj2).getClass();
                                        int iK2 = nal.K(s | 1);
                                        jpi.c(kpiVar, pr9Var, f4, (uu5) obj, iK2, i2);
                                        break;
                                    case 2:
                                        ((Integer) obj2).getClass();
                                        int iK3 = nal.K(s | 1);
                                        jpi.c(kpiVar, pr9Var, f4, (uu5) obj, iK3, i2);
                                        break;
                                    default:
                                        ((Integer) obj2).getClass();
                                        int iK4 = nal.K(s | 1);
                                        jpi.c(kpiVar, pr9Var, f4, (uu5) obj, iK4, i2);
                                        break;
                                }
                                return woiVar;
                            }
                        };
                    } else {
                        zI = uu5Var.i(mpiVar) | uu5Var.i(m9VarA);
                        objT = uu5Var.T();
                        ja3Var = null;
                        if (zI) {
                            objT = new lhg((byte) 11, ja3Var, mpiVar, m9VarA);
                            uu5Var.t0(objT);
                        } else {
                            objT = new lhg((byte) 11, ja3Var, mpiVar, m9VarA);
                            uu5Var.t0(objT);
                        }
                        jn4.h((ut5) objT, uu5Var, m9VarA);
                        ul8.c(kpiVar.b, pr9Var, qr4.d(new x3g(1.0f, 400.0f, new a57(4294967297L)), 14).a(qr4.f(ayc.o0(250, 0, null, 6), 0.0f, 2)), qr4.m(ayc.o0(260, 0, null, 6), 14).a(qr4.g(ayc.o0(160, 0, null, 6), 0.0f, 2)), null, ul8.N(2086739376, new qf0(m9VarA, kpiVar, nb1Var, mpiVar, f4), uu5Var), uu5Var, 199728, 16);
                        sr9Var2 = pr9Var;
                        f3 = f4;
                    }
                }
            }
            f0dVarW.d = ut5Var;
        }
        uu5Var.b0();
        sr9Var2 = sr9Var;
        f3 = f2;
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            final byte b8 = 3;
            ut5Var = new ut5() { // from class: fpi
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    byte b9 = b8;
                    woi woiVar = woi.a;
                    short s = i;
                    switch (b9) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iK = nal.K(s | 1);
                            jpi.c(kpiVar, sr9Var2, f3, (uu5) obj, iK, i2);
                            break;
                        case 1:
                            ((Integer) obj2).getClass();
                            int iK2 = nal.K(s | 1);
                            jpi.c(kpiVar, sr9Var2, f3, (uu5) obj, iK2, i2);
                            break;
                        case 2:
                            ((Integer) obj2).getClass();
                            int iK3 = nal.K(s | 1);
                            jpi.c(kpiVar, sr9Var2, f3, (uu5) obj, iK3, i2);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iK4 = nal.K(s | 1);
                            jpi.c(kpiVar, sr9Var2, f3, (uu5) obj, iK4, i2);
                            break;
                    }
                    return woiVar;
                }
            };
            f0dVarW.d = ut5Var;
        }
    }

    public static final zk4 d() {
        return a;
    }

    public static final kpi e(int i, int i2, uu5 uu5Var, boolean z) {
        boolean z2;
        Object s6cVar;
        uu5Var.i0(127421059);
        if ((i2 & 1) != 0) {
            z = true;
        }
        int i3 = (i2 & 2) != 0 ? 0 : 1;
        Object objT = uu5Var.T();
        Object obj = a13.a;
        if (objT == obj) {
            objT = new kpi();
            uu5Var.t0(objT);
        }
        kpi kpiVar = (kpi) objT;
        mpi mpiVar = (mpi) uu5Var.k(a);
        if (mpiVar == null) {
            uu5Var.r(false);
            return kpiVar;
        }
        nb1 nb1VarH = hb1.h(uu5Var);
        kpiVar.c = nb1VarH;
        f4a f4aVar = kpiVar.b;
        Boolean boolValueOf = Boolean.valueOf(z);
        boolean zH = uu5Var.h(z) | uu5Var.i(mpiVar);
        Object objT2 = uu5Var.T();
        if (zH || objT2 == obj) {
            objT2 = new qt0(z, (Object) mpiVar, (Object) kpiVar, (byte) 9);
            uu5Var.t0(objT2);
        }
        jn4.d(mpiVar, boolValueOf, (gt5) objT2, uu5Var);
        e4a e4aVarB = zsk.B(mpiVar.d, uu5Var);
        if (((Boolean) ((et5) uu5Var.k(lch.d)).b()).booleanValue()) {
            uu5Var.i0(-749833405);
            uu5Var.r(false);
            z2 = true;
        } else {
            uu5Var.i0(-2102397741);
            c4b c4bVar = (c4b) uu5Var.k(qf2.e);
            boolean z3 = (c4bVar != null ? c4bVar.h() : 0) > i3;
            uu5Var.r(false);
            z2 = z3;
        }
        m9 m9Var = (m9) e4aVarB.getValue();
        Boolean boolValueOf2 = Boolean.valueOf(z2);
        boolean zG = uu5Var.g(e4aVarB) | uu5Var.h(z2);
        Object objT3 = uu5Var.T();
        ja3 ja3Var = null;
        if (zG || objT3 == obj) {
            s6cVar = new s6c((Object) kpiVar, z2, (Object) e4aVarB, ja3Var, (byte) 6);
            uu5Var.t0(s6cVar);
        } else {
            s6cVar = objT3;
        }
        jn4.i(m9Var, boolValueOf2, (ut5) s6cVar, uu5Var);
        Object value = f4aVar.t.getValue();
        Object value2 = f4aVar.u.getValue();
        Object objT4 = uu5Var.T();
        if (objT4 == obj) {
            objT4 = new tf1(kpiVar, ja3Var, (byte) 20);
            uu5Var.t0(objT4);
        }
        jn4.i(value, value2, (ut5) objT4, uu5Var);
        hb1.a(nb1VarH, null, i3 > 0, uu5Var, 0, 2);
        uu5Var.r(false);
        return kpiVar;
    }
}
