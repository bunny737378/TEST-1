package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.LocaleList;
import android.util.Log;
import com.cinopsys.movieshows.CinopsysApp;
import com.cinopsys.movieshows.R;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class h7e {
    public static jw6 a;
    public static jw6 b;

    public static final void A(String str, d17 d17Var, sr9 sr9Var, cz2 cz2Var, uu5 uu5Var, int i, int i2) {
        sr9 sr9Var2;
        int i3;
        sr9 sr9Var3;
        uu5Var.k0(1608633662);
        int i4 = i | (uu5Var.g(str) ? 4 : 2) | (uu5Var.g(d17Var) ? 32 : 16);
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 = i4 | 384;
            sr9Var2 = sr9Var;
        } else {
            sr9Var2 = sr9Var;
            i3 = i4 | (uu5Var.g(sr9Var2) ? 256 : 128);
        }
        if (uu5Var.Y(i3 & 1, (i3 & 1171) != 1170)) {
            sr9 sr9Var4 = i5 != 0 ? pr9.q : sr9Var2;
            bo2 bo2VarA = zn2.a(new ee0(6.0f, true, new ds()), xe8.G, uu5Var, 6);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9Var4);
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
            Set set = fke.a;
            int i6 = (i3 & 14) | 1597440;
            sr9Var3 = sr9Var4;
            leg.I(str, null, fke.o(new t5h(wl2.c(0.8f, d17Var.a), 0L, null, null, cki.a, 0L, 0L, 0, 0, 0L, null, null, 0, 16777182), 36.0f, 42.0f, po5.z), null, 2, false, 1, 0, null, uu5Var, i6, 938);
            fk2.t(6, cz2Var, uu5Var, true);
        } else {
            uu5Var.b0();
            sr9Var3 = sr9Var2;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new cj9(str, d17Var, sr9Var3, cz2Var, i, i2);
        }
    }

    public static final void B(rke rkeVar, d17 d17Var, uu5 uu5Var, int i) {
        uu5Var.k0(151425420);
        int i2 = (uu5Var.g(rkeVar) ? 4 : 2) | i | (uu5Var.g(d17Var) ? 32 : 16);
        byte b2 = 1;
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            ayc.k(uu5Var, ttf.h(pr9.q, 24.0f));
            l(rkeVar.b == nz1.q ? 2954361355555045376L : 4107282855866925056L, uu5Var, 0);
            z(rkeVar, d17Var, uu5Var, i2 & 126);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new w8h(rkeVar, d17Var, i, b2);
        }
    }

    public static final void C(String str, String str2, String str3, String str4, jw6 jw6Var, String str5, et5 et5Var, et5 et5Var2, sr9 sr9Var, String str6, uu5 uu5Var, int i) {
        sr9 sr9Var2;
        e00 e00Var;
        e00 e00Var2;
        za7 za7Var;
        e00 e00Var3;
        e00 e00Var4;
        qg1 qg1Var;
        uu5 uu5Var2 = uu5Var;
        str.getClass();
        str5.getClass();
        et5Var.getClass();
        et5Var2.getClass();
        uu5Var2.k0(19027009);
        int i2 = i | (uu5Var2.g(str) ? 4 : 2) | (uu5Var2.g(str2) ? 32 : 16) | (uu5Var2.g(str3) ? 256 : 128) | (uu5Var2.g(str4) ? 2048 : 1024) | (uu5Var2.g(jw6Var) ? 16384 : 8192) | (uu5Var2.g(str5) ? 131072 : 65536) | (uu5Var2.i(et5Var) ? 1048576 : 524288) | (uu5Var2.i(et5Var2) ? 8388608 : 4194304) | 100663296 | (uu5Var2.g(str6) ? 536870912 : 268435456);
        if (uu5Var2.Y(i2 & 1, (i2 & 306783379) != 306783378)) {
            k3b k3bVarD0 = qgl.d0(0, 1, uu5Var2);
            c3a c3aVar = (c3a) k3bVarD0.q;
            sr9 sr9Var3 = (sr9) k3bVarD0.t;
            kpe kpeVarA = fpe.a(str6, khd.b(4.0f), uu5Var2, (i2 >> 27) & 14, 0);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarK = ttf.f(pr9Var, 1.0f).K(sr9Var3);
            tz6 tz6Var = (tz6) uu5Var2.k(pz6.a);
            boolean zI = uu5Var2.i(kpeVarA) | ((i2 & 3670016) == 1048576);
            Object objT = uu5Var2.T();
            if (zI || objT == a13.a) {
                objT = new mk4(kpeVarA, et5Var, (byte) 14);
                uu5Var2.t0(objT);
            }
            sr9 sr9VarG0 = leg.G0(ayc.r(sr9VarK, c3aVar, tz6Var, false, null, null, et5Var2, (et5) objT, 444), 16.0f, 8.0f);
            qg1 qg1Var2 = xe8.E;
            xhd xhdVarA = uhd.a(new ee0(12.0f, true, new ds()), qg1Var2, uu5Var2, 54);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarG0);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z = uu5Var2.T;
            za7 za7Var2 = ci7.l0;
            if (z) {
                uu5Var2.l(za7Var2);
            } else {
                uu5Var2.w0();
            }
            e00 e00Var5 = akd.y;
            tl8.P(e00Var5, uu5Var2, xhdVarA);
            e00 e00Var6 = akd.x;
            tl8.P(e00Var6, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var7 = akd.z;
            tl8.P(e00Var7, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var8 = akd.w;
            tl8.P(e00Var8, uu5Var2, sr9VarF0);
            qgl.a(str4, null, v76.w(dtk.g(ttf.q(pr9Var, 44.0f, 66.0f).K(kpeVarA.a), khd.b(4.0f)), akd.n(uu5Var2).r, qt.e), s73.a, uu5Var, ((i2 >> 9) & 14) | 1572912, 1976);
            uu5 uu5Var3 = uu5Var;
            xj7 xj7Var = new xj7(1.0f, true);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var3, 0);
            int iHashCode2 = Long.hashCode(uu5Var3.U);
            scb scbVarM2 = uu5Var3.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var3, xj7Var);
            uu5Var3.m0();
            if (uu5Var3.T) {
                uu5Var3.l(za7Var2);
            } else {
                uu5Var3.w0();
            }
            tl8.P(e00Var5, uu5Var3, bo2VarA);
            tl8.P(e00Var6, uu5Var3, scbVarM2);
            tb2.x(iHashCode2, uu5Var3, e00Var7, uu5Var3);
            tl8.P(e00Var8, uu5Var3, sr9VarF1);
            if (str2 == null || str2.length() == 0) {
                e00Var = e00Var6;
                e00Var2 = e00Var8;
                za7Var = za7Var2;
                e00Var3 = e00Var7;
                e00Var4 = e00Var5;
                qg1Var = qg1Var2;
                uu5Var3.i0(1666339387);
                uu5Var3.r(false);
            } else {
                uu5Var3.i0(1666009330);
                e00Var = e00Var6;
                e00Var2 = e00Var8;
                za7Var = za7Var2;
                e00Var3 = e00Var7;
                e00Var4 = e00Var5;
                qg1Var = qg1Var2;
                r4h.b(str2, null, ((hc2) uu5Var3.k(p6h.g)).i, null, 0L, null, po5.z, 0L, null, null, 0L, 2, false, 1, 0, null, akd.o(uu5Var3).o, uu5Var, ((i2 >> 3) & 14) | 1572864, 24960, 110522);
                uu5Var3 = uu5Var;
                uu5Var3.r(false);
            }
            xhd xhdVarA2 = uhd.a(new ee0(4.0f, true, new ds()), qg1Var, uu5Var3, 54);
            int iHashCode3 = Long.hashCode(uu5Var3.U);
            scb scbVarM3 = uu5Var3.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var3, pr9Var);
            uu5Var3.m0();
            if (uu5Var3.T) {
                uu5Var3.l(za7Var);
            } else {
                uu5Var3.w0();
            }
            tl8.P(e00Var4, uu5Var3, xhdVarA2);
            tl8.P(e00Var, uu5Var3, scbVarM3);
            tb2.x(iHashCode3, uu5Var3, e00Var3, uu5Var3);
            tl8.P(e00Var2, uu5Var3, sr9VarF2);
            int i3 = i2 >> 12;
            rs6.a(jw6Var, str5, ttf.p(pr9Var, 16.0f), ((hc2) uu5Var3.k(p6h.g)).i, uu5Var3, (i3 & 14) | 384 | (i3 & 112), 0);
            r4h.b(str, null, akd.n(uu5Var).q, null, 0L, null, po5.y, 0L, null, null, 0L, 2, false, 1, 0, null, akd.o(uu5Var).k, uu5Var, (i2 & 14) | 1572864, 24960, 110522);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
            if (str3 == null || xcg.X0(str3)) {
                uu5Var2.i0(1667490107);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(1667203295);
                r4h.b(str3, null, akd.n(uu5Var2).s, null, 0L, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, akd.o(uu5Var2).l, uu5Var, (i2 >> 6) & 14, 24960, 110586);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
            }
            uu5Var2.r(true);
            uu5Var2.r(true);
            sr9Var2 = pr9Var;
        } else {
            uu5Var2.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new eyd(str, str2, str3, str4, jw6Var, str5, et5Var, et5Var2, sr9Var2, str6, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x00ca A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:107:0x0111 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:108:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x005d  */
    /* JADX WARN: Code duplicated, block: B:31:0x005f  */
    /* JADX WARN: Code duplicated, block: B:34:0x0068 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x006a  */
    /* JADX WARN: Code duplicated, block: B:36:0x006d  */
    /* JADX WARN: Code duplicated, block: B:39:0x0076  */
    /* JADX WARN: Code duplicated, block: B:42:0x008f  */
    /* JADX WARN: Code duplicated, block: B:43:0x0092  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:60:0x0114 A[LOOP:1: B:55:0x00f9->B:60:0x0114, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:63:0x011c  */
    /* JADX WARN: Code duplicated, block: B:65:0x0124  */
    /* JADX WARN: Code duplicated, block: B:78:0x0167  */
    /* JADX WARN: Code duplicated, block: B:79:0x0169  */
    /* JADX WARN: Code duplicated, block: B:83:0x0172  */
    /* JADX WARN: Code duplicated, block: B:86:0x0196  */
    /* JADX WARN: Code duplicated, block: B:87:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:89:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:92:0x020b  */
    /* JADX WARN: Code duplicated, block: B:94:0x012b A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [dfd] */
    public static final void D(ued uedVar, efd efdVar, sr9 sr9Var, gt5 gt5Var, boolean z, int i, int i2, uu5 uu5Var, int i3, int i4) {
        sr9 sr9Var2;
        int i5;
        boolean z2;
        gt5 gt5Var2;
        boolean z3;
        int i6;
        int i7;
        f0d f0dVarW;
        sr9 sr9Var3;
        Object objT;
        jy1 jy1Var;
        gt5 gt5Var3;
        ffd ffdVar;
        int i8;
        boolean z4;
        boolean zG;
        Object objT2;
        String str;
        String strF1;
        Object obj;
        Object obj2;
        ?? r0;
        Object objA;
        Iterator it;
        Object next;
        Iterator it2;
        b40 b40Var;
        boolean z5;
        Object objT3;
        Map map;
        sr9 sr9Var4;
        gt5 gt5Var4;
        uu5 uu5Var2 = uu5Var;
        efdVar.getClass();
        Map map2 = efdVar.b;
        uu5Var2.k0(659990650);
        byte b2 = 4;
        int i9 = (i3 & 6) == 0 ? (uu5Var2.g(uedVar) ? 4 : 2) | i3 : i3;
        if ((i3 & 48) == 0) {
            i9 |= uu5Var2.g(efdVar) ? 32 : 16;
        }
        int i10 = i4 & 2;
        if (i10 == 0) {
            if ((i3 & 384) == 0) {
                sr9Var2 = sr9Var;
                i9 |= uu5Var2.g(sr9Var2) ? 256 : 128;
            }
            i5 = 1797120 | i9;
            if ((599187 & i5) != 599186) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (uu5Var2.Y(i5 & 1, z2)) {
                if (i10 != 0) {
                    sr9Var3 = pr9.q;
                } else {
                    sr9Var3 = sr9Var2;
                }
                objT = uu5Var2.T();
                jy1Var = a13.a;
                if (objT == jy1Var) {
                    objT = new j4h(b2);
                    uu5Var2.t0(objT);
                }
                gt5Var3 = (gt5) objT;
                ffdVar = hfd.b(uedVar, uu5Var2).h;
                long jC = ted.c(uedVar, uu5Var2);
                i8 = i5 & 112;
                if (i8 == 32) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                zG = z4 | uu5Var2.g(ffdVar) | uu5Var2.f(jC);
                objT2 = uu5Var2.T();
                if (zG || objT2 == jy1Var) {
                    if (ffdVar == null) {
                        ffdVar = ffd.i;
                    }
                    ffd ffdVarA = ffdVar.a();
                    z30 z30Var = new z30();
                    b40 b40Var2 = efdVar.a;
                    z30Var.c(b40Var2);
                    for (a40 a40Var : b40Var2.b(b40Var2.t.length(), dfd.b)) {
                        String str2 = dfd.b;
                        Object obj3 = a40Var.a;
                        int i11 = a40Var.c;
                        int i12 = a40Var.b;
                        str = (String) obj3;
                        str.getClass();
                        strF1 = xcg.f1(str, "format:");
                        obj = null;
                        if (strF1 == str) {
                            it = ((List) dfd.c.getValue()).iterator();
                            while (it.hasNext()) {
                                next = it.next();
                                it2 = it;
                                if (e77.i(((dfd) next).a, str)) {
                                    obj = next;
                                    break;
                                }
                                it = it2;
                            }
                            obj = (dfd) obj;
                        } else {
                            obj2 = map2.get(strF1);
                            if (obj2 instanceof dfd) {
                                obj = (dfd) obj2;
                            }
                        }
                        r0 = obj;
                        if (r0 == 0 && (objA = r0.a(ffdVarA)) != null) {
                            if (objA instanceof f2g) {
                                z30Var.a((f2g) objA, i12, i11);
                            } else if (objA instanceof ov7) {
                                z30Var.u.add(new y30((ov7) objA, i12, i11, null, 8));
                            }
                        }
                    }
                    objT2 = z30Var.j();
                    uu5Var2.t0(objT2);
                }
                b40Var = (b40) objT2;
                if (i8 == 32) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                objT3 = uu5Var2.T();
                if (z5 || objT3 == jy1Var) {
                    objT3 = jk8.a0(d9e.W(ql2.C0(map2.entrySet()), new ysc((byte) 27)));
                    uu5Var2.t0(objT3);
                }
                map = (Map) objT3;
                if (map.isEmpty()) {
                    uu5Var2.i0(-578200116);
                    ted.a(uedVar, b40Var, sr9Var3, gt5Var3, null, uu5Var, (i5 & 8078) | ((i5 >> 3) & 57344) | ((i5 << 3) & 458752) | (i5 & 3670016), 64);
                    sr9Var4 = sr9Var3;
                    uu5Var.r(false);
                    gt5Var4 = gt5Var3;
                    uu5Var2 = uu5Var;
                } else {
                    sr9Var4 = sr9Var3;
                    uu5Var2.i0(-577999298);
                    vsd vsdVar = new vsd((byte) 11, gt5Var3, (Object) map, (Object) uedVar, (Object) b40Var);
                    gt5Var4 = gt5Var3;
                    uu5Var2 = uu5Var2;
                    qt.a(sr9Var4, null, ul8.N(-457052428, vsdVar, uu5Var2), uu5Var2, ((i5 >> 6) & 14) | 3072, 6);
                    uu5Var2.r(false);
                }
                i7 = Integer.MAX_VALUE;
                gt5Var2 = gt5Var4;
                sr9Var2 = sr9Var4;
                z3 = true;
                i6 = 1;
            } else {
                uu5Var2.b0();
                gt5Var2 = gt5Var;
                z3 = z;
                i6 = i;
                i7 = i2;
            }
            f0dVarW = uu5Var2.w();
            if (f0dVarW != null) {
                f0dVarW.d = new tv7(uedVar, efdVar, sr9Var2, gt5Var2, z3, i6, i7, i3, i4);
            }
        }
        i9 |= 384;
        sr9Var2 = sr9Var;
        i5 = 1797120 | i9;
        if ((599187 & i5) != 599186) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (uu5Var2.Y(i5 & 1, z2)) {
            if (i10 != 0) {
                sr9Var3 = pr9.q;
            } else {
                sr9Var3 = sr9Var2;
            }
            objT = uu5Var2.T();
            jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = new j4h(b2);
                uu5Var2.t0(objT);
            }
            gt5Var3 = (gt5) objT;
            ffdVar = hfd.b(uedVar, uu5Var2).h;
            long jC2 = ted.c(uedVar, uu5Var2);
            i8 = i5 & 112;
            if (i8 == 32) {
                z4 = true;
            } else {
                z4 = false;
            }
            zG = z4 | uu5Var2.g(ffdVar) | uu5Var2.f(jC2);
            objT2 = uu5Var2.T();
            if (zG) {
                if (ffdVar == null) {
                    ffdVar = ffd.i;
                }
                ffd ffdVarA2 = ffdVar.a();
                z30 z30Var2 = new z30();
                b40 b40Var3 = efdVar.a;
                z30Var2.c(b40Var3);
                while (r12.hasNext()) {
                    String str3 = dfd.b;
                    Object obj4 = a40Var.a;
                    int i13 = a40Var.c;
                    int i14 = a40Var.b;
                    str = (String) obj4;
                    str.getClass();
                    strF1 = xcg.f1(str, "format:");
                    obj = null;
                    if (strF1 == str) {
                        it = ((List) dfd.c.getValue()).iterator();
                        while (it.hasNext()) {
                            next = it.next();
                            it2 = it;
                            if (e77.i(((dfd) next).a, str)) {
                                obj = next;
                                break;
                            }
                            it = it2;
                        }
                        obj = (dfd) obj;
                    } else {
                        obj2 = map2.get(strF1);
                        if (obj2 instanceof dfd) {
                            obj = (dfd) obj2;
                        }
                    }
                    r0 = obj;
                    if (r0 == 0) {
                    }
                }
                objT2 = z30Var2.j();
                uu5Var2.t0(objT2);
            } else {
                if (ffdVar == null) {
                    ffdVar = ffd.i;
                }
                ffd ffdVarA3 = ffdVar.a();
                z30 z30Var3 = new z30();
                b40 b40Var4 = efdVar.a;
                z30Var3.c(b40Var4);
                while (r12.hasNext()) {
                    String str4 = dfd.b;
                    Object obj5 = a40Var.a;
                    int i15 = a40Var.c;
                    int i16 = a40Var.b;
                    str = (String) obj5;
                    str.getClass();
                    strF1 = xcg.f1(str, "format:");
                    obj = null;
                    if (strF1 == str) {
                        it = ((List) dfd.c.getValue()).iterator();
                        while (it.hasNext()) {
                            next = it.next();
                            it2 = it;
                            if (e77.i(((dfd) next).a, str)) {
                                obj = next;
                                break;
                            }
                            it = it2;
                        }
                        obj = (dfd) obj;
                    } else {
                        obj2 = map2.get(strF1);
                        if (obj2 instanceof dfd) {
                            obj = (dfd) obj2;
                        }
                    }
                    r0 = obj;
                    if (r0 == 0) {
                    }
                }
                objT2 = z30Var3.j();
                uu5Var2.t0(objT2);
            }
            b40Var = (b40) objT2;
            if (i8 == 32) {
                z5 = true;
            } else {
                z5 = false;
            }
            objT3 = uu5Var2.T();
            if (z5) {
                objT3 = jk8.a0(d9e.W(ql2.C0(map2.entrySet()), new ysc((byte) 27)));
                uu5Var2.t0(objT3);
            } else {
                objT3 = jk8.a0(d9e.W(ql2.C0(map2.entrySet()), new ysc((byte) 27)));
                uu5Var2.t0(objT3);
            }
            map = (Map) objT3;
            if (map.isEmpty()) {
                uu5Var2.i0(-578200116);
                ted.a(uedVar, b40Var, sr9Var3, gt5Var3, null, uu5Var, (i5 & 8078) | ((i5 >> 3) & 57344) | ((i5 << 3) & 458752) | (i5 & 3670016), 64);
                sr9Var4 = sr9Var3;
                uu5Var.r(false);
                gt5Var4 = gt5Var3;
                uu5Var2 = uu5Var;
            } else {
                sr9Var4 = sr9Var3;
                uu5Var2.i0(-577999298);
                vsd vsdVar2 = new vsd((byte) 11, gt5Var3, (Object) map, (Object) uedVar, (Object) b40Var);
                gt5Var4 = gt5Var3;
                uu5Var2 = uu5Var2;
                qt.a(sr9Var4, null, ul8.N(-457052428, vsdVar2, uu5Var2), uu5Var2, ((i5 >> 6) & 14) | 3072, 6);
                uu5Var2.r(false);
            }
            i7 = Integer.MAX_VALUE;
            gt5Var2 = gt5Var4;
            sr9Var2 = sr9Var4;
            z3 = true;
            i6 = 1;
        } else {
            uu5Var2.b0();
            gt5Var2 = gt5Var;
            z3 = z;
            i6 = i;
            i7 = i2;
        }
        f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new tv7(uedVar, efdVar, sr9Var2, gt5Var2, z3, i6, i7, i3, i4);
        }
    }

    public static final void E(rke rkeVar, fz1 fz1Var, d17 d17Var, boolean z, long j, hf5 hf5Var, lie lieVar, uu5 uu5Var, int i) {
        float f;
        long j2;
        long jU;
        boolean z2;
        rke rkeVar2;
        d17 d17Var2 = d17Var;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(1472868150);
        int i2 = i | (uu5Var2.g(rkeVar) ? 4 : 2) | (uu5Var2.g(fz1Var) ? 32 : 16) | (uu5Var2.g(d17Var2) ? 256 : 128) | (uu5Var2.h(z) ? 2048 : 1024) | (uu5Var2.f(j) ? 16384 : 8192) | (uu5Var2.g(hf5Var) ? 131072 : 65536) | (uu5Var2.g(lieVar) ? 1048576 : 524288);
        if (uu5Var2.Y(i2 & 1, (599187 & i2) != 599186)) {
            bz1 bz1Var = rkeVar.a;
            nz1 nz1Var = rkeVar.b;
            k3b k3bVar = bz1Var == bz1.v ? new k3b(162, 243) : new k3b(288, 432);
            int iIntValue = ((Number) k3bVar.q).intValue();
            ((Number) k3bVar.t).intValue();
            fje ma3Var = z ? dg2.c : new ma3(54.0f);
            nz1 nz1Var2 = nz1.q;
            if (nz1Var == nz1Var2) {
                j2 = -72057594037927936L;
                f = 0.06f;
            } else {
                f = 0.1f;
                j2 = -4294967296L;
            }
            long jC = wl2.c(f, j2);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarQ = fke.q(ttf.f(pr9Var, 1.0f), 54.0f, nz1Var == nz1Var2 ? 0.18f : 0.35f);
            int iOrdinal = nz1Var.ordinal();
            if (iOrdinal == 0) {
                jU = -4294967296L;
            } else if (iOrdinal == 1) {
                jU = rn3.u(wl2.c(0.09f, -4294967296L), j);
            } else {
                if (iOrdinal != 2) {
                    qp3.c();
                    return;
                }
                jU = -65840843625332736L;
            }
            sr9 sr9VarD = ual.d(v76.w(sr9VarQ, jU, ma3Var), 1.5f, jC, ma3Var);
            be0 be0Var = jn4.c;
            pg1 pg1Var = xe8.G;
            bo2 bo2VarA = zn2.a(be0Var, pg1Var, uu5Var2, 0);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarD);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z3 = uu5Var2.T;
            za7 za7Var = ci7.l0;
            if (z3) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var2, bo2VarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var2, sr9VarF0);
            sr9 sr9VarI0 = leg.I0(48.0f, 48.0f, 48.0f, z ? 0.0f : 48.0f, pr9Var);
            bo2 bo2VarA2 = zn2.a(be0Var, pg1Var, uu5Var2, 0);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarI0);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, bo2VarA2);
            tl8.P(e00Var2, uu5Var2, scbVarM2);
            tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF1);
            int i3 = i2 & 14;
            h(rkeVar, fz1Var, d17Var, hf5Var.a(iIntValue), !(lieVar != null && lieVar.c), uu5Var, i2 & 1022);
            uu5Var2 = uu5Var;
            if (lieVar != null) {
                bvc.p(72.0f, 51089683, uu5Var2, uu5Var2, pr9Var);
                d17Var2 = d17Var;
                rkeVar2 = rkeVar;
                ch2.i(rkeVar2, d17Var2, lieVar, hf5Var, null, false, uu5Var2, 196608 | i3 | ((i2 >> 3) & 112) | ((i2 >> 12) & 896) | ((i2 >> 6) & 7168), 16);
                z2 = false;
                uu5Var2.r(false);
            } else {
                z2 = false;
                rkeVar2 = rkeVar;
                d17Var2 = d17Var;
                uu5Var2.i0(51217496);
                uu5Var2.r(false);
            }
            uu5Var2.r(true);
            if (z) {
                uu5Var2.i0(10349399);
                B(rkeVar2, d17Var2, uu5Var2, i3 | ((i2 >> 3) & 112));
            } else {
                uu5Var2.i0(320853474);
            }
            uu5Var2.r(z2);
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new du6(rkeVar, fz1Var, d17Var2, z, j, hf5Var, lieVar, i);
        }
    }

    public static final void F(final rke rkeVar, final fz1 fz1Var, gt5 gt5Var, uu5 uu5Var, int i) {
        j27 j27Var;
        long j;
        uu5 uu5Var2;
        uu5 uu5Var3 = uu5Var;
        nz1 nz1Var = rkeVar.b;
        bz1 bz1Var = rkeVar.a;
        gt5Var.getClass();
        uu5Var3.k0(1831581980);
        int i2 = 2;
        int i3 = i | (uu5Var3.g(rkeVar) ? 4 : 2) | (uu5Var3.g(fz1Var) ? 32 : 16) | (uu5Var3.i(gt5Var) ? 256 : 128);
        if (uu5Var3.Y(i3 & 1, (i3 & 147) != 146)) {
            final d17 d17VarW = dq4.w(nz1Var);
            ir5 ir5VarE = tz1.e(bz1Var);
            boolean z = (rkeVar.k == null && rkeVar.u == null) ? false : true;
            long jV = ch2.v(nz1Var, fz1Var, uu5Var3);
            int iOrdinal = bz1Var.ordinal();
            if (iOrdinal == 0) {
                i2 = 4;
            } else if (iOrdinal == 1) {
                i2 = 3;
            } else if (iOrdinal != 2) {
                qp3.c();
                return;
            }
            int i4 = i3 & 14;
            j27 j27VarS = ch2.s(rkeVar, ch2.a, 840, i2, false, uu5Var3, i4 | 25024, 32);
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
            if (rkeVar.s == null || fz1Var.b == null) {
                j27Var = j27VarS;
                j = jV;
                uu5Var2 = uu5Var3;
                uu5Var2.i0(-218323776);
                uu5Var2.r(false);
            } else {
                uu5Var3.i0(-218411227);
                rt6 rt6Var = fz1Var.b;
                int i5 = (bz1Var.q * 9) / 20;
                j27Var = j27VarS;
                j = jV;
                ch2.a(rt6Var, i5, j, 0.0f, uu5Var3, 0, 8);
                uu5Var2 = uu5Var3;
                uu5Var2.r(false);
            }
            int size = ((List) j27Var.t).size() - 1;
            boolean zI = ((i3 & 896) == 256) | uu5Var2.i(j27Var);
            Object objT = uu5Var2.T();
            if (zI || objT == a13.a) {
                objT = new xa2(gt5Var, j27Var, (byte) 4);
                uu5Var2.t0(objT);
            }
            final long j2 = j;
            final j27 j27Var2 = j27Var;
            final boolean z2 = z;
            tz1.d(ir5VarE, size, null, (gt5) objT, null, ul8.N(2065786795, new vt5() { // from class: x8h
                @Override // defpackage.vt5
                public final Object g(Object obj, Object obj2, Object obj3) {
                    int iIntValue = ((Integer) obj).intValue();
                    uu5 uu5Var4 = (uu5) obj2;
                    int iIntValue2 = ((Integer) obj3).intValue();
                    if ((iIntValue2 & 6) == 0) {
                        iIntValue2 |= uu5Var4.e(iIntValue) ? 4 : 2;
                    }
                    if (uu5Var4.Y(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                        j27 j27Var3 = j27Var2;
                        h7e.E(rkeVar, fz1Var, d17VarW, z2, j2, j27Var3.s(iIntValue), j27Var3.Q(iIntValue), uu5Var4, 0);
                    } else {
                        uu5Var4.b0();
                    }
                    return woi.a;
                }
            }, uu5Var2), uu5Var2, 196608, 20);
            uu5Var3 = uu5Var;
            fke.d(rkeVar, ir5VarE.c, d17VarW.b, fz1Var, uu5Var3, i4 | ((i3 << 6) & 7168), 0);
            uu5Var3.r(true);
        } else {
            uu5Var3.b0();
        }
        f0d f0dVarW = uu5Var3.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ab2(rkeVar, fz1Var, gt5Var, i, (byte) 4);
        }
    }

    public static final void G(List list, x9h x9hVar, gt5 gt5Var, et5 et5Var, uu5 uu5Var, int i) {
        list.getClass();
        gt5Var.getClass();
        et5Var.getClass();
        uu5Var.k0(-996588475);
        int i2 = i | (uu5Var.g(list) ? 4 : 2) | (uu5Var.i(x9hVar) ? 32 : 16) | (uu5Var.i(gt5Var) ? 256 : 128) | (uu5Var.i(et5Var) ? 2048 : 1024);
        byte b2 = 0;
        if (uu5Var.Y(i2 & 1, (i2 & 1171) != 1170)) {
            qf2.a(et5Var, null, i53.J(6, 2, null, uu5Var), 0L, null, null, null, ul8.N(-2044092404, new d9g(list, x9hVar, gt5Var, b2), uu5Var), uu5Var, ((i2 >> 9) & 14) | 12582912, 122);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ied((byte) 22, i, (Object) list, (Object) x9hVar, (Object) gt5Var, (Object) et5Var);
        }
    }

    public static x1j H(String str, String str2, String str3, fdf fdfVar, re6 re6Var) {
        String str4;
        k3b k3bVarW = leg.W(str3);
        Integer num = (Integer) k3bVarW.q;
        Integer num2 = (Integer) k3bVarW.t;
        obf obfVar = fdfVar.c;
        Integer numG0 = (obfVar == null || (str4 = obfVar.d) == null) ? null : edg.G0(10, str4);
        String str5 = fdfVar.a;
        return new x1j(str, str3, "watch", "movie", str2, numG0, str5 != null ? wl6.a(str5) : null, fdfVar.b, null, null, null, null, null, null, null, num, num2, 0L, se6.q, re6Var, 15007233);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x004b  */
    /* JADX WARN: Code duplicated, block: B:22:0x0057 A[LOOP:0: B:19:0x0049->B:22:0x0057, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:25:0x0031 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x003d -> B:18:0x0040). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object I(defpackage.ujg r6, defpackage.bd1 r7) {
        /*
            boolean r0 = r7 instanceof defpackage.b7e
            if (r0 == 0) goto L13
            r0 = r7
            b7e r0 = (defpackage.b7e) r0
            int r1 = r0.x
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.x = r1
            goto L18
        L13:
            b7e r0 = new b7e
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.w
            int r1 = r0.x
            r2 = 1
            if (r1 == 0) goto L2e
            if (r1 != r2) goto L27
            ujg r6 = r0.v
            defpackage.d26.N(r7)
            goto L40
        L27:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r6)
            r6 = 0
            return r6
        L2e:
            defpackage.d26.N(r7)
        L31:
            r0.v = r6
            r0.x = r2
            cmb r7 = defpackage.cmb.t
            java.lang.Object r7 = r6.d(r7, r0)
            jc3 r1 = defpackage.jc3.q
            if (r7 != r1) goto L40
            return r1
        L40:
            bmb r7 = (defpackage.bmb) r7
            java.util.List r1 = r7.a
            int r3 = r1.size()
            r4 = 0
        L49:
            if (r4 >= r3) goto L5a
            java.lang.Object r5 = r1.get(r4)
            jmb r5 = (defpackage.jmb) r5
            boolean r5 = defpackage.q7b.B(r5)
            if (r5 == 0) goto L31
            int r4 = r4 + 1
            goto L49
        L5a:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h7e.I(ujg, bd1):java.lang.Object");
    }

    public static final Object J(omb ombVar, jt9 jt9Var, o0h o0hVar, ja3 ja3Var) {
        vjg vjgVar = (vjg) ombVar;
        vjgVar.getClass();
        fzi fziVar = rn3.S(vjgVar).T;
        iv ivVar = new iv();
        ivVar.b = fziVar;
        Object objV = zr4.v(ombVar, new tm7(ivVar, jt9Var, o0hVar, null), ja3Var);
        return objV == jc3.q ? objV : woi.a;
    }

    public static zjg K(long j, long j2, long j3, long j4, uu5 uu5Var, int i) {
        long jE = dn2.e(10, uu5Var);
        long jE2 = (i & 16) != 0 ? dn2.e(23, uu5Var) : j3;
        long jE3 = (i & 32) != 0 ? dn2.e(38, uu5Var) : j4;
        long jE4 = dn2.e(23, uu5Var);
        long jE5 = dn2.e(38, uu5Var);
        long jC = wl2.c(1.0f, dn2.e(34, uu5Var));
        zk4 zk4Var = sl8.a;
        return new zjg(j, j2, jE, jE2, jE3, jE4, jE5, rn3.u(jC, ((pl8) uu5Var.k(zk4Var)).a.p), rn3.u(wl2.c(0.12f, dn2.e(17, uu5Var)), ((pl8) uu5Var.k(zk4Var)).a.p), rn3.u(wl2.c(0.38f, dn2.e(17, uu5Var)), ((pl8) uu5Var.k(zk4Var)).a.p), rn3.u(wl2.c(0.38f, dn2.e(17, uu5Var)), ((pl8) uu5Var.k(zk4Var)).a.p), rn3.u(wl2.c(0.12f, dn2.e(38, uu5Var)), ((pl8) uu5Var.k(zk4Var)).a.p), rn3.u(wl2.c(0.12f, dn2.e(17, uu5Var)), ((pl8) uu5Var.k(zk4Var)).a.p), rn3.u(wl2.c(0.38f, dn2.e(38, uu5Var)), ((pl8) uu5Var.k(zk4Var)).a.p));
    }

    public static x1j L(String str, long j, int i, ibf ibfVar, String str2, fdf fdfVar, re6 re6Var) {
        long j2;
        int i2;
        String string;
        Long l;
        k3b k3bVarW = leg.W(str2);
        Integer num = (Integer) k3bVarW.q;
        Integer num2 = (Integer) k3bVarW.t;
        lbf lbfVar = ibfVar.c;
        int i3 = ibfVar.a;
        if (lbfVar == null || (l = lbfVar.a) == null || (string = String.valueOf(l.longValue())) == null) {
            StringBuilder sb = new StringBuilder();
            j2 = j;
            sb.append(j2);
            sb.append(":");
            i2 = i;
            sb.append(i2);
            sb.append(":");
            sb.append(i3);
            string = sb.toString();
        } else {
            j2 = j;
            i2 = i;
        }
        String str3 = string;
        String strValueOf = String.valueOf(j2);
        String str4 = fdfVar.a;
        return new x1j(str, str2, "watch", "episode", str3, null, null, null, strValueOf, str4 != null ? wl6.a(str4) : null, Integer.valueOf(i2), Integer.valueOf(i3), null, null, null, num, num2, 0L, se6.q, re6Var, 15000001);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x00cb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x0175  */
    /* JADX WARN: Code duplicated, block: B:93:0x00bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x000d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x0178 A[SYNTHETIC] */
    public static kgb M(nkh nkhVar) {
        String str;
        gc5 gc5Var;
        String str2;
        List list = nkhVar.b;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            gc5 gc5Var2 = null;
            if (!it.hasNext()) {
                break;
            }
            kkh kkhVar = (kkh) it.next();
            String str3 = kkhVar.b;
            int i = kkhVar.a;
            boolean zI = e77.i(str3, "movie");
            if (zI) {
                str2 = kkhVar.c;
            } else {
                if (e77.i(kkhVar.b, "tv")) {
                    str2 = kkhVar.d;
                }
                if (gc5Var2 != null) {
                    arrayList.add(gc5Var2);
                }
            }
            if (str2 != null) {
                String str4 = !xcg.X0(str2) ? str2 : null;
                if (str4 != null) {
                    String str5 = zI ? kkhVar.h : kkhVar.i;
                    String strValueOf = String.valueOf(i);
                    Integer numG0 = str5 != null ? edg.G0(10, xcg.x1(4, str5)) : null;
                    String str6 = kkhVar.k;
                    String strConcat = str6 != null ? "https://image.tmdb.org/t/p/w500".concat(str6) : null;
                    String str7 = kkhVar.g;
                    Integer num = kkhVar.l;
                    String str8 = kkhVar.r;
                    String str9 = (str8 == null || xcg.X0(str8)) ? null : str8;
                    Double d = kkhVar.n;
                    gc5Var2 = new gc5(strValueOf, str4, numG0, strConcat, (String) null, str7, (List) null, num, (String) null, zI, str5, Integer.valueOf(i), str9, (d == null || d.doubleValue() <= 0.0d) ? null : d, (Integer) null, (String) null, (List) null, (List) null, true, 495632);
                }
            }
            if (gc5Var2 != null) {
                arrayList.add(gc5Var2);
            }
        }
        List<qkh> list2 = nkhVar.c;
        ArrayList arrayList2 = new ArrayList();
        for (qkh qkhVar : list2) {
            String str10 = qkhVar.b;
            int i2 = qkhVar.a;
            boolean zI2 = e77.i(str10, "movie");
            if (zI2) {
                str = qkhVar.c;
            } else {
                if (e77.i(qkhVar.b, "tv")) {
                    str = qkhVar.d;
                } else {
                    gc5Var = null;
                }
                if (gc5Var != null) {
                    arrayList2.add(gc5Var);
                }
            }
            if (str == null) {
                gc5Var = null;
            } else {
                String str11 = !xcg.X0(str) ? str : null;
                if (str11 != null) {
                    String str12 = zI2 ? qkhVar.i : qkhVar.j;
                    String strValueOf2 = String.valueOf(i2);
                    Integer numG1 = str12 != null ? edg.G0(10, xcg.x1(4, str12)) : null;
                    String str13 = qkhVar.l;
                    String strConcat2 = str13 != null ? "https://image.tmdb.org/t/p/w500".concat(str13) : null;
                    String str14 = qkhVar.g;
                    List listN = str14 != null ? bn1.N(str14) : null;
                    Integer num2 = qkhVar.m;
                    Integer numValueOf = Integer.valueOf(i2);
                    String str15 = qkhVar.r;
                    String str16 = (str15 == null || xcg.X0(str15)) ? null : str15;
                    Double d2 = qkhVar.n;
                    gc5Var = new gc5(strValueOf2, str11, numG1, strConcat2, (String) null, (String) null, listN, num2, (String) null, zI2, str12, numValueOf, str16, (d2 == null || d2.doubleValue() <= 0.0d) ? null : d2, (Integer) null, (String) null, (List) null, (List) null, false, 1019920);
                } else {
                    gc5Var = null;
                }
            }
            if (gc5Var != null) {
                arrayList2.add(gc5Var);
            }
        }
        return new kgb(dbb.W(ql2.f1(arrayList, arrayList2)));
    }

    public static final int N(CharSequence charSequence, int i) {
        int length = charSequence.length();
        while (i < length) {
            if (charSequence.charAt(i) == '\n') {
                return i;
            }
            i++;
        }
        return charSequence.length();
    }

    public static final int O(CharSequence charSequence, int i) {
        while (i > 0) {
            if (charSequence.charAt(i - 1) == '\n') {
                return i;
            }
            i--;
        }
        return 0;
    }

    public static final String P(cte cteVar) {
        cteVar.getClass();
        return (String) cteVar.E.get(zs6.u);
    }

    public static final rm Q(z1h z1hVar) {
        if (z1hVar instanceof z1h) {
            return z1hVar.a;
        }
        w46.s("Unknown position: ", z1hVar);
        return null;
    }

    public static final b40 R(c4h c4hVar) {
        b40 b40Var = c4hVar.a;
        long j = c4hVar.b;
        b40Var.getClass();
        return b40Var.subSequence(h5h.g(j), h5h.f(j));
    }

    public static final String S(cte cteVar) {
        cteVar.getClass();
        return (String) cteVar.E.get(zs6.z);
    }

    public static final jw6 T() {
        jw6 jw6Var = a;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Outlined.StarOutline", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVarJ = b3.j(22.0f, 9.24f, -7.19f, -0.62f);
        q6bVarJ.h(12.0f, 2.0f);
        q6bVarJ.h(9.19f, 8.63f);
        q6bVarJ.h(2.0f, 9.24f);
        q6bVarJ.i(5.46f, 4.73f);
        q6bVarJ.h(5.82f, 21.0f);
        q6bVarJ.h(12.0f, 17.27f);
        q6bVarJ.h(18.18f, 21.0f);
        bvc.t(q6bVarJ, -1.63f, -7.03f, 22.0f, 9.24f);
        q6bVarJ.j(12.0f, 15.4f);
        q6bVarJ.i(-3.76f, 2.27f);
        q6bVarJ.i(1.0f, -4.28f);
        q6bVarJ.i(-3.32f, -2.88f);
        q6bVarJ.i(4.38f, -0.38f);
        q6bVarJ.h(12.0f, 6.1f);
        q6bVarJ.i(1.71f, 4.04f);
        q6bVarJ.i(4.38f, 0.38f);
        q6bVarJ.i(-3.32f, 2.88f);
        bvc.t(q6bVarJ, 1.0f, 4.28f, 12.0f, 15.4f);
        iw6.a(iw6Var, q6bVarJ.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        a = jw6VarB;
        return jw6VarB;
    }

    public static final b40 U(c4h c4hVar, int i) {
        b40 b40Var = c4hVar.a;
        b40 b40Var2 = c4hVar.a;
        long j = c4hVar.b;
        int iF = h5h.f(j);
        int iF2 = h5h.f(j);
        int length = iF2 + i;
        if (((iF2 ^ length) & (i ^ length)) < 0) {
            length = b40Var2.t.length();
        }
        return b40Var.subSequence(iF, Math.min(length, b40Var2.t.length()));
    }

    public static final b40 V(c4h c4hVar, int i) {
        b40 b40Var = c4hVar.a;
        long j = c4hVar.b;
        int iG = h5h.g(j);
        int i2 = iG - i;
        if (((i ^ iG) & (iG ^ i2)) < 0) {
            i2 = 0;
        }
        return b40Var.subSequence(Math.max(0, i2), h5h.g(j));
    }

    public static final Integer W(cte cteVar) {
        cteVar.getClass();
        String str = (String) cteVar.E.get(zs6.v);
        if (str != null) {
            return edg.G0(10, str);
        }
        return null;
    }

    public static final Integer X(cte cteVar) {
        cteVar.getClass();
        String str = (String) cteVar.E.get(zs6.w);
        if (str != null) {
            return edg.G0(10, str);
        }
        return null;
    }

    public static final boolean Y(bmb bmbVar) {
        return bmbVar.c == 2;
    }

    public static final boolean Z(String str) {
        return (str == null || str.length() == 0 || e77.i(str, "0")) ? false : true;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 22701. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public static final void a(java.lang.CharSequence r43, defpackage.ut5 r44, defpackage.z1h r45, defpackage.cz2 r46, defpackage.cz2 r47, defpackage.cz2 r48, defpackage.cz2 r49, defpackage.cz2 r50, boolean r51, boolean r52, boolean r53, defpackage.u57 r54, defpackage.s1b r55, defpackage.s0h r56, defpackage.cz2 r57, defpackage.uu5 r58, int r59, int r60) {
        /*
            Method dump skipped, instruction units count: 2270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h7e.a(java.lang.CharSequence, ut5, z1h, cz2, cz2, cz2, cz2, cz2, boolean, boolean, boolean, u57, s1b, s0h, cz2, uu5, int, int):void");
    }

    public static final b9e a0(BufferedReader bufferedReader) {
        return new s53(new lv7(bufferedReader, (byte) 0));
    }

    public static final void b(int i, uu5 uu5Var, sr9 sr9Var) {
        sr9 sr9Var2;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-1609184663);
        int i2 = i | 6;
        if (uu5Var2.Y(i2 & 1, (i2 & 3) != 2)) {
            Context context = (Context) uu5Var2.k(st.b);
            boolean zI = uu5Var2.i(context);
            Object objT = uu5Var2.T();
            if (zI || objT == a13.a) {
                objT = new zf2(context, (byte) 12);
                uu5Var2.t0(objT);
            }
            pr9 pr9Var = pr9.q;
            sr9 sr9VarG0 = leg.G0(m26.m(pr9Var, (et5) objT, false, false, uu5Var2, 6), 12.0f, 8.0f);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarG0);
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
            jw6 jw6VarY = gk7.y();
            sr9 sr9VarP = ttf.p(pr9Var, 16.0f);
            zk4 zk4Var = sl8.a;
            rs6.a(jw6VarY, null, sr9VarP, ((pl8) uu5Var2.k(zk4Var)).a.q, uu5Var, 432, 0);
            ayc.k(uu5Var, ttf.t(pr9Var, 6.0f));
            r4h.b(ual.d0(R.string.new_smart_list, uu5Var), null, ((pl8) uu5Var.k(zk4Var)).a.q, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.m, uu5Var, 0, 0, 131066);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
            sr9Var2 = pr9Var;
        } else {
            uu5Var2.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new db(sr9Var2, i, (byte) 26);
        }
    }

    public static final float b0(uu5 uu5Var) {
        long j = ((pl8) uu5Var.k(sl8.a)).b.l.b.d;
        long jC = qt.C(16.0d);
        if ((1095216660480L & j) != 4294967296L) {
            j = jC;
        }
        return ((w04) uu5Var.k(x13.e)).N(j) / 2.0f;
    }

    /* JADX WARN: Code duplicated, block: B:278:0x055c  */
    /* JADX WARN: Code duplicated, block: B:280:0x0560  */
    /* JADX WARN: Code duplicated, block: B:283:0x059f  */
    /* JADX WARN: Code duplicated, block: B:284:0x05a3  */
    public static final void c(ut5 ut5Var, final CharSequence charSequence, final cz2 cz2Var, cz2 cz2Var2, final cz2 cz2Var3, final cz2 cz2Var4, final cz2 cz2Var5, final cz2 cz2Var6, final boolean z, final z1h z1hVar, final w1h w1hVar, final w1h w1hVar2, final w1h w1hVar3, final gt5 gt5Var, final cz2 cz2Var7, cz2 cz2Var8, s1b s1bVar, uu5 uu5Var, final int i, final int i2) {
        int i3;
        int i4;
        w1h w1hVar4;
        ut5 ut5Var2;
        cz2 cz2Var9;
        cz2 cz2Var10;
        s1b s1bVar2;
        uu5 uu5Var2;
        float f;
        Object ivaVar;
        int i5;
        boolean z2;
        cz2 cz2Var11;
        rg1 rg1Var;
        cz2 cz2Var12;
        float f2;
        boolean z3;
        w1h w1hVar5;
        boolean z4;
        Object objT;
        boolean zI;
        rg1 rg1Var2 = xe8.u;
        uu5Var.k0(720589198);
        int i6 = i & 6;
        pr9 pr9Var = pr9.q;
        if (i6 == 0) {
            i3 = i | (uu5Var.g(pr9Var) ? 4 : 2);
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= uu5Var.i(ut5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= (i & 512) == 0 ? uu5Var.g(charSequence) : uu5Var.i(charSequence) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= uu5Var.i(cz2Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= uu5Var.i(cz2Var2) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i3 |= uu5Var.i(cz2Var3) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i3 |= uu5Var.i(cz2Var4) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= uu5Var.i(cz2Var5) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= uu5Var.i(cz2Var6) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= uu5Var.h(z) ? 536870912 : 268435456;
        }
        int i7 = i3;
        if ((i2 & 6) == 0) {
            i4 = i2 | ((i2 & 8) == 0 ? uu5Var.g(z1hVar) : uu5Var.i(z1hVar) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= (i2 & 64) == 0 ? uu5Var.g(w1hVar) : uu5Var.i(w1hVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= (i2 & 512) == 0 ? uu5Var.g(w1hVar2) : uu5Var.i(w1hVar2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            if ((i2 & 4096) == 0) {
                w1hVar4 = w1hVar3;
                zI = uu5Var.g(w1hVar4);
            } else {
                w1hVar4 = w1hVar3;
                zI = uu5Var.i(w1hVar4);
            }
            i4 |= zI ? 2048 : 1024;
        } else {
            w1hVar4 = w1hVar3;
        }
        if ((i2 & 24576) == 0) {
            i4 |= uu5Var.i(gt5Var) ? 16384 : 8192;
        }
        if ((i2 & 196608) == 0) {
            i4 |= uu5Var.i(cz2Var7) ? 131072 : 65536;
        }
        if ((i2 & 1572864) == 0) {
            i4 |= uu5Var.i(cz2Var8) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i4 |= uu5Var.g(s1bVar) ? 8388608 : 4194304;
        }
        int i8 = i4;
        if (uu5Var.Y(i7 & 1, ((i7 & 306783379) == 306783378 && (4793491 & i8) == 4793490) ? false : true)) {
            float fM0 = m0(uu5Var);
            int i9 = i8 & 112;
            boolean zD = ((57344 & i8) == 16384) | ((i7 & 1879048192) == 536870912) | ((i8 & 14) == 4 || ((i8 & 8) != 0 && uu5Var.g(z1hVar))) | (i9 == 32 || ((i8 & 64) != 0 && uu5Var.g(w1hVar))) | ((i8 & 896) == 256 || ((i8 & 512) != 0 && uu5Var.g(w1hVar2))) | ((i8 & 7168) == 2048 || ((i8 & 4096) != 0 && uu5Var.g(w1hVar4))) | ((29360128 & i8) == 8388608) | uu5Var.d(fM0);
            Object objT2 = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (zD || objT2 == jy1Var) {
                f = fM0;
                uu5Var2 = uu5Var;
                i5 = i9;
                ivaVar = new iva(gt5Var, z, z1hVar, w1hVar, w1hVar2, w1hVar3, s1bVar, f);
                uu5Var2.t0(ivaVar);
            } else {
                uu5Var2 = uu5Var;
                i5 = i9;
                f = fM0;
                ivaVar = objT2;
            }
            iva ivaVar2 = (iva) ivaVar;
            eh7 eh7Var = (eh7) uu5Var2.k(x13.j);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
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
            tl8.P(e00Var, uu5Var2, ivaVar2);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            int i10 = i5;
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var2, sr9VarF0);
            cz2Var7.p(uu5Var2, Integer.valueOf((i8 >> 15) & 14));
            lm9 lm9Var = lm9.q;
            if (cz2Var3 != null) {
                uu5Var2.i0(1958829341);
                sr9 sr9VarK = f81.m(pr9Var, "Leading").K(lm9Var);
                wa9 wa9VarC = tn1.c(xe8.y, false);
                int iHashCode2 = Long.hashCode(uu5Var2.U);
                scb scbVarM2 = uu5Var2.m();
                sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarK);
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(za7Var);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(e00Var, uu5Var2, wa9VarC);
                tl8.P(e00Var2, uu5Var2, scbVarM2);
                tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
                tl8.P(e00Var4, uu5Var2, sr9VarF1);
                z2 = false;
                bjb.v((i7 >> 15) & 14, cz2Var3, uu5Var2, true, false);
            } else {
                z2 = false;
                uu5Var2.i0(1959075357);
                uu5Var2.r(false);
            }
            if (cz2Var4 != null) {
                uu5Var2.i0(1959118075);
                sr9 sr9VarK2 = f81.m(pr9Var, "Trailing").K(lm9Var);
                wa9 wa9VarC2 = tn1.c(xe8.y, z2);
                int iHashCode3 = Long.hashCode(uu5Var2.U);
                scb scbVarM3 = uu5Var2.m();
                sr9 sr9VarF2 = v7h.f0(uu5Var2, sr9VarK2);
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(za7Var);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(e00Var, uu5Var2, wa9VarC2);
                tl8.P(e00Var2, uu5Var2, scbVarM3);
                tb2.x(iHashCode3, uu5Var2, e00Var3, uu5Var2);
                tl8.P(e00Var4, uu5Var2, sr9VarF2);
                bjb.v((i7 >> 18) & 14, cz2Var4, uu5Var2, true, false);
            } else {
                uu5Var2.i0(1959366013);
                uu5Var2.r(z2);
            }
            s1bVar2 = s1bVar;
            float fU = leg.U(s1bVar2, eh7Var);
            float fT = leg.T(s1bVar2, eh7Var);
            if (cz2Var3 != null) {
                fU -= f;
                if (fU < 0.0f) {
                    fU = 0.0f;
                }
            }
            float f3 = fU;
            if (cz2Var4 != null) {
                fT -= f;
                if (fT < 0.0f) {
                    fT = 0.0f;
                }
            }
            if (cz2Var5 != null) {
                uu5Var2.i0(1960069992);
                sr9 sr9VarJ0 = leg.J0(ttf.x(ttf.j(f81.m(pr9Var, "Prefix"), 24.0f, 0.0f, 2), 3), f3, 0.0f, 2.0f, 0.0f, 10);
                rg1Var = rg1Var2;
                wa9 wa9VarC3 = tn1.c(rg1Var, false);
                int iHashCode4 = Long.hashCode(uu5Var2.U);
                scb scbVarM4 = uu5Var2.m();
                sr9 sr9VarF3 = v7h.f0(uu5Var2, sr9VarJ0);
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(za7Var);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(e00Var, uu5Var2, wa9VarC3);
                tl8.P(e00Var2, uu5Var2, scbVarM4);
                tb2.x(iHashCode4, uu5Var2, e00Var3, uu5Var2);
                tl8.P(e00Var4, uu5Var2, sr9VarF3);
                cz2Var11 = cz2Var5;
                bjb.v((i7 >> 21) & 14, cz2Var11, uu5Var2, true, false);
            } else {
                cz2Var11 = cz2Var5;
                rg1Var = rg1Var2;
                uu5Var2.i0(1960397693);
                uu5Var2.r(false);
            }
            if (cz2Var6 != null) {
                uu5Var2.i0(1960440938);
                f2 = fT;
                sr9 sr9VarJ1 = leg.J0(ttf.x(ttf.j(f81.m(pr9Var, "Suffix"), 24.0f, 0.0f, 2), 3), 2.0f, 0.0f, f2, 0.0f, 10);
                wa9 wa9VarC4 = tn1.c(rg1Var, false);
                int iHashCode5 = Long.hashCode(uu5Var2.U);
                scb scbVarM5 = uu5Var2.m();
                sr9 sr9VarF4 = v7h.f0(uu5Var2, sr9VarJ1);
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(za7Var);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(e00Var, uu5Var2, wa9VarC4);
                tl8.P(e00Var2, uu5Var2, scbVarM5);
                tb2.x(iHashCode5, uu5Var2, e00Var3, uu5Var2);
                tl8.P(e00Var4, uu5Var2, sr9VarF4);
                cz2Var12 = cz2Var6;
                bjb.v((i7 >> 24) & 14, cz2Var12, uu5Var2, true, false);
            } else {
                cz2Var12 = cz2Var6;
                f2 = fT;
                uu5Var2.i0(1960766717);
                uu5Var2.r(false);
            }
            sr9 sr9VarJ2 = leg.J0(ttf.x(ttf.j(pr9Var, 24.0f, 0.0f, 2), 3), cz2Var11 == null ? f3 : 0.0f, 0.0f, cz2Var12 == null ? f2 : 0.0f, 0.0f, 10);
            if (cz2Var != null) {
                uu5Var2.i0(1961136702);
                cz2Var.g(f81.m(pr9Var, "Hint").K(sr9VarJ2), uu5Var2, Integer.valueOf((i7 >> 6) & 112));
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(1961227997);
                uu5Var2.r(false);
            }
            sr9 sr9VarK3 = t0(f81.m(pr9Var, "TextField"), charSequence, (cz2Var11 == null && cz2Var12 == null) ? false : true).K(sr9VarJ2);
            wa9 wa9VarC5 = tn1.c(rg1Var, true);
            int iHashCode6 = Long.hashCode(uu5Var2.U);
            scb scbVarM6 = uu5Var2.m();
            sr9 sr9VarF5 = v7h.f0(uu5Var2, sr9VarK3);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, wa9VarC5);
            tl8.P(e00Var2, uu5Var2, scbVarM6);
            tb2.x(iHashCode6, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF5);
            ut5Var2 = ut5Var;
            ut5Var2.p(uu5Var2, Integer.valueOf((i7 >> 3) & 14));
            uu5Var2.r(true);
            if (cz2Var2 != null) {
                uu5Var2.i0(1962015552);
                if (i10 != 32) {
                    if ((i8 & 64) != 0) {
                        w1hVar5 = w1hVar;
                        if (uu5Var2.i(w1hVar5)) {
                        }
                        objT = uu5Var2.T();
                        if (z4 || objT == jy1Var) {
                            objT = new p1h(w1hVar5, (byte) 0);
                            uu5Var2.t0(objT);
                        }
                        sr9 sr9VarK4 = f81.m(ttf.x(qt.J(pr9Var, new k21((et5) objT, (byte) 13)), 3), "Label").K(pr9Var);
                        wa9 wa9VarC6 = tn1.c(rg1Var, false);
                        int iHashCode7 = Long.hashCode(uu5Var2.U);
                        scb scbVarM7 = uu5Var2.m();
                        sr9 sr9VarF6 = v7h.f0(uu5Var2, sr9VarK4);
                        uu5Var2.m0();
                        if (uu5Var2.T) {
                            uu5Var2.l(za7Var);
                        } else {
                            uu5Var2.w0();
                        }
                        tl8.P(e00Var, uu5Var2, wa9VarC6);
                        tl8.P(e00Var2, uu5Var2, scbVarM7);
                        tb2.x(iHashCode7, uu5Var2, e00Var3, uu5Var2);
                        tl8.P(e00Var4, uu5Var2, sr9VarF6);
                        cz2Var9 = cz2Var2;
                        bjb.v((i7 >> 12) & 14, cz2Var9, uu5Var2, true, false);
                    } else {
                        w1hVar5 = w1hVar;
                    }
                    z4 = false;
                    objT = uu5Var2.T();
                    if (z4) {
                        objT = new p1h(w1hVar5, (byte) 0);
                        uu5Var2.t0(objT);
                    } else {
                        objT = new p1h(w1hVar5, (byte) 0);
                        uu5Var2.t0(objT);
                    }
                    sr9 sr9VarK5 = f81.m(ttf.x(qt.J(pr9Var, new k21((et5) objT, (byte) 13)), 3), "Label").K(pr9Var);
                    wa9 wa9VarC7 = tn1.c(rg1Var, false);
                    int iHashCode8 = Long.hashCode(uu5Var2.U);
                    scb scbVarM8 = uu5Var2.m();
                    sr9 sr9VarF7 = v7h.f0(uu5Var2, sr9VarK5);
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(za7Var);
                    } else {
                        uu5Var2.w0();
                    }
                    tl8.P(e00Var, uu5Var2, wa9VarC7);
                    tl8.P(e00Var2, uu5Var2, scbVarM8);
                    tb2.x(iHashCode8, uu5Var2, e00Var3, uu5Var2);
                    tl8.P(e00Var4, uu5Var2, sr9VarF7);
                    cz2Var9 = cz2Var2;
                    bjb.v((i7 >> 12) & 14, cz2Var9, uu5Var2, true, false);
                } else {
                    w1hVar5 = w1hVar;
                }
                z4 = true;
                objT = uu5Var2.T();
                if (z4) {
                    objT = new p1h(w1hVar5, (byte) 0);
                    uu5Var2.t0(objT);
                } else {
                    objT = new p1h(w1hVar5, (byte) 0);
                    uu5Var2.t0(objT);
                }
                sr9 sr9VarK6 = f81.m(ttf.x(qt.J(pr9Var, new k21((et5) objT, (byte) 13)), 3), "Label").K(pr9Var);
                wa9 wa9VarC8 = tn1.c(rg1Var, false);
                int iHashCode9 = Long.hashCode(uu5Var2.U);
                scb scbVarM9 = uu5Var2.m();
                sr9 sr9VarF8 = v7h.f0(uu5Var2, sr9VarK6);
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(za7Var);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(e00Var, uu5Var2, wa9VarC8);
                tl8.P(e00Var2, uu5Var2, scbVarM9);
                tb2.x(iHashCode9, uu5Var2, e00Var3, uu5Var2);
                tl8.P(e00Var4, uu5Var2, sr9VarF8);
                cz2Var9 = cz2Var2;
                bjb.v((i7 >> 12) & 14, cz2Var9, uu5Var2, true, false);
            } else {
                cz2Var9 = cz2Var2;
                uu5Var2.i0(1962412445);
                uu5Var2.r(false);
            }
            if (cz2Var8 != null) {
                uu5Var2.i0(1962460960);
                sr9 sr9VarE0 = leg.E0(ttf.x(ttf.j(f81.m(pr9Var, "Supporting"), 16.0f, 0.0f, 2), 3), new s1b(16.0f, 4.0f, 16.0f, 0.0f));
                wa9 wa9VarC9 = tn1.c(rg1Var, false);
                int iHashCode10 = Long.hashCode(uu5Var2.U);
                scb scbVarM10 = uu5Var2.m();
                sr9 sr9VarF9 = v7h.f0(uu5Var2, sr9VarE0);
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(za7Var);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(e00Var, uu5Var2, wa9VarC9);
                tl8.P(e00Var2, uu5Var2, scbVarM10);
                tb2.x(iHashCode10, uu5Var2, e00Var3, uu5Var2);
                tl8.P(e00Var4, uu5Var2, sr9VarF9);
                cz2Var10 = cz2Var8;
                z3 = true;
                bjb.v((i8 >> 18) & 14, cz2Var10, uu5Var2, true, false);
            } else {
                cz2Var10 = cz2Var8;
                z3 = true;
                uu5Var2.i0(1962796349);
                uu5Var2.r(false);
            }
            uu5Var2.r(z3);
        } else {
            ut5Var2 = ut5Var;
            cz2Var9 = cz2Var2;
            cz2Var10 = cz2Var8;
            s1bVar2 = s1bVar;
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            final ut5 ut5Var3 = ut5Var2;
            final cz2 cz2Var13 = cz2Var9;
            final cz2 cz2Var14 = cz2Var10;
            final s1b s1bVar3 = s1bVar2;
            f0dVarW.d = new ut5() { // from class: q1h
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(i | 1);
                    int iK2 = nal.K(i2);
                    h7e.c(ut5Var3, charSequence, cz2Var, cz2Var13, cz2Var3, cz2Var4, cz2Var5, cz2Var6, z, z1hVar, w1hVar, w1hVar2, w1hVar3, gt5Var, cz2Var7, cz2Var14, s1bVar3, (uu5) obj, iK, iK2);
                    return woi.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00f5 A[Catch: all -> 0x010b, TryCatch #0 {all -> 0x010b, blocks: (B:13:0x002d, B:50:0x00dd, B:52:0x00e5, B:54:0x00e9, B:56:0x00f5, B:58:0x0101, B:46:0x00b8), top: B:66:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0101 A[Catch: all -> 0x010b, TRY_LEAVE, TryCatch #0 {all -> 0x010b, blocks: (B:13:0x002d, B:50:0x00dd, B:52:0x00e5, B:54:0x00e9, B:56:0x00f5, B:58:0x0101, B:46:0x00b8), top: B:66:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0104 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0071, code lost:
    
        if (r14 != r6) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object c0(defpackage.ujg r10, defpackage.jt9 r11, defpackage.iv r12, defpackage.bmb r13, defpackage.bd1 r14) {
        /*
            Method dump skipped, instruction units count: 275
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h7e.c0(ujg, jt9, iv, bmb, bd1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:124:0x0205  */
    /* JADX WARN: Code duplicated, block: B:127:0x022a  */
    /* JADX WARN: Code duplicated, block: B:129:0x0233  */
    /* JADX WARN: Code duplicated, block: B:141:0x0259  */
    /* JADX WARN: Code duplicated, block: B:153:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:166:0x0318  */
    /* JADX WARN: Code duplicated, block: B:168:0x031e  */
    /* JADX WARN: Code duplicated, block: B:169:0x0323  */
    /* JADX WARN: Code duplicated, block: B:177:0x0340  */
    /* JADX WARN: Code duplicated, block: B:183:0x0370  */
    /* JADX WARN: Code duplicated, block: B:185:0x0376 A[PHI: r23
      0x0376: PHI (r23v6 int) = (r23v0 int), (r23v8 int) binds: [B:184:0x0374, B:182:0x036d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:186:0x0378  */
    /* JADX WARN: Code duplicated, block: B:189:0x037f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:190:0x0381  */
    /* JADX WARN: Code duplicated, block: B:193:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:195:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:201:0x03bd A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:202:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:205:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:206:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:209:0x040a  */
    /* JADX WARN: Code duplicated, block: B:211:0x040e  */
    /* JADX WARN: Code duplicated, block: B:213:0x041f  */
    /* JADX WARN: Code duplicated, block: B:214:0x0425  */
    /* JADX WARN: Code duplicated, block: B:216:0x042a  */
    /* JADX WARN: Code duplicated, block: B:218:0x0442  */
    /* JADX WARN: Code duplicated, block: B:220:0x0446  */
    /* JADX WARN: Code duplicated, block: B:222:0x0452  */
    /* JADX WARN: Code duplicated, block: B:223:0x0459 A[PHI: r13
      0x0459: PHI (r13v10 d4h) = (r13v9 d4h), (r13v9 d4h), (r13v13 d4h) binds: [B:217:0x0440, B:221:0x0450, B:212:0x041d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:224:0x045b  */
    /* JADX WARN: Code duplicated, block: B:226:0x045f  */
    /* JADX WARN: Code duplicated, block: B:228:0x0469  */
    /* JADX WARN: Code duplicated, block: B:230:0x046d  */
    /* JADX WARN: Code duplicated, block: B:233:0x048d  */
    /* JADX WARN: Code duplicated, block: B:236:0x0493  */
    /* JADX WARN: Code duplicated, block: B:239:0x04db  */
    /* JADX WARN: Code duplicated, block: B:240:0x04de  */
    /* JADX WARN: Code duplicated, block: B:243:0x04e3  */
    /* JADX WARN: Code duplicated, block: B:244:0x04e6  */
    /* JADX WARN: Code duplicated, block: B:247:0x04f1  */
    /* JADX WARN: Code duplicated, block: B:250:0x04f6  */
    /* JADX WARN: Code duplicated, block: B:253:0x0532 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:254:0x0534  */
    /* JADX WARN: Code duplicated, block: B:255:0x053d  */
    /* JADX WARN: Code duplicated, block: B:256:0x0560  */
    /* JADX WARN: Code duplicated, block: B:258:0x056f  */
    /* JADX WARN: Code duplicated, block: B:259:0x0585  */
    /* JADX WARN: Code duplicated, block: B:262:0x05aa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:263:0x05ac  */
    /* JADX WARN: Code duplicated, block: B:264:0x05af  */
    /* JADX WARN: Code duplicated, block: B:265:0x05b1 A[PHI: r1
      0x05b1: PHI (r1v12 dkb) = (r1v11 dkb), (r1v26 dkb) binds: [B:261:0x05a8, B:264:0x05af] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:268:0x060d  */
    /* JADX WARN: Code duplicated, block: B:271:0x0613  */
    /* JADX WARN: Code duplicated, block: B:274:0x0636 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:275:0x0638  */
    /* JADX WARN: Code duplicated, block: B:276:0x063b  */
    /* JADX WARN: Code duplicated, block: B:277:0x063c A[PHI: r6
      0x063c: PHI (r6v22 pjb) = (r6v21 pjb), (r6v35 pjb) binds: [B:273:0x0634, B:276:0x063b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:279:0x0640  */
    /* JADX WARN: Code duplicated, block: B:282:0x0645  */
    /* JADX WARN: Code duplicated, block: B:283:0x0648  */
    /* JADX WARN: Code duplicated, block: B:286:0x06cb  */
    /* JADX WARN: Code duplicated, block: B:288:0x06fb  */
    public static final void d(ngi ngiVar, s0h s0hVar, boolean z, boolean z2, boolean z3, boolean z4, rgi rgiVar, t5h t5hVar, t5h t5hVar2, cz2 cz2Var, uu5 uu5Var, int i) {
        long j;
        znk znkVar;
        boolean z5;
        int i2;
        ngi ngiVarO;
        jy1 jy1Var;
        int i3;
        boolean z6;
        Object objQ;
        int i4;
        int i5;
        int i6;
        boolean z7;
        Object objT;
        boolean z8;
        Object objT2;
        ngi ngiVar2;
        ngi ngiVarO2;
        float fFloatValue;
        t5h t5hVar3;
        e4h e4hVar;
        e4h e4hVar2;
        boolean z9;
        d4h d4hVar;
        d4h d4hVar2;
        xo1 xo1Var;
        float fW;
        e4h zo1Var;
        long jW;
        po5 po5Var;
        po5 po5Var2;
        ge1 ge1Var;
        float f;
        ge1 ge1Var2;
        float f2;
        f4h f4hVar;
        f4h f4hVar2;
        f4h f4hVar3;
        f4h f4hVar4;
        wie wieVar;
        wie wieVar2;
        ngi ngiVar3;
        ngi ngiVar4;
        f4h f4hVar5;
        float f3;
        long j2;
        long j3;
        wie wieVar3;
        dkb dkbVar;
        dkb dkbVar2;
        dkb dkbVar3;
        h4h h4hVar;
        h4h h4hVar2;
        pjb pjbVar;
        pjb pjbVar2;
        pjb pjbVar3;
        boolean z10;
        boolean z11;
        pjb pjbVar4;
        t5h t5hVarA;
        long jG;
        boolean z12;
        syf syfVarR;
        gt5 gt5VarE;
        syf syfVarU;
        int i7;
        boolean z13;
        Object objQ2;
        int i8;
        boolean z14;
        Object objT3;
        o27 o27Var;
        long j4;
        boolean z15;
        Object objT4;
        znk znkVar2 = rgiVar.a;
        f4b f4bVar = rgiVar.c;
        ee2 ee2Var = ee2.M;
        uu5Var.k0(376119213);
        int i9 = i | (uu5Var.g(ngiVar) ? 4 : 2) | (uu5Var.g(s0hVar) ? 32 : 16) | (uu5Var.h(z) ? 256 : 128) | (uu5Var.h(z2) ? 2048 : 1024) | (uu5Var.h(z3) ? 16384 : 8192) | (uu5Var.h(z4) ? 131072 : 65536) | (uu5Var.g(rgiVar) ? 1048576 : 524288) | (uu5Var.g(t5hVar) ? 8388608 : 4194304) | (uu5Var.g(t5hVar2) ? 67108864 : 33554432) | (uu5Var.i(cz2Var) ? 536870912 : 268435456);
        if (uu5Var.Y(i9 & 1, (i9 & 306783379) != 306783378)) {
            Object objT5 = uu5Var.T();
            jy1 jy1Var2 = a13.a;
            if (objT5 == jy1Var2) {
                objT5 = new u1h();
                uu5Var.t0(objT5);
            }
            u1h u1hVar = (u1h) objT5;
            if (!z) {
                j = s0hVar.z;
            } else if (z2) {
                j = s0hVar.A;
            } else {
                j = z3 ? s0hVar.x : s0hVar.y;
            }
            if (z4) {
                uu5Var.i0(-601510006);
                long jC = t5hVar.c();
                if (z4 && jC == 16) {
                    jC = j;
                }
                long jC2 = t5hVar2.c();
                if (z4 && jC2 == 16) {
                    jC2 = j;
                }
                id5 id5VarI0 = jn4.i0(4, uu5Var);
                int i10 = ((i9 >> 18) & 14) | 384;
                o27 o27Var2 = (o27) f4bVar.getValue();
                uu5Var.i0(-759924327);
                int[] iArr = v1h.a;
                long j5 = iArr[o27Var2.ordinal()] == 1 ? jC : jC2;
                uu5Var.r(false);
                en2 en2VarF = wl2.f(j5);
                boolean zG = uu5Var.g(en2VarF);
                Object objT6 = uu5Var.T();
                if (zG || objT6 == jy1Var2) {
                    zji zjiVar = new zji(ee2Var, new uo1(en2VarF, (byte) 1));
                    uu5Var.t0(zjiVar);
                    objT6 = zjiVar;
                }
                zji zjiVar2 = (zji) objT6;
                int i11 = (i10 & 14) | 3072;
                if (rgiVar.h()) {
                    i7 = i11;
                    zjiVar2 = zjiVar2;
                    znkVar = znkVar2;
                    z13 = false;
                    uu5Var.i0(1666827533);
                    uu5Var.r(false);
                    objQ2 = znkVar.q();
                } else {
                    uu5Var.i0(1666573488);
                    i7 = i11;
                    boolean z16 = (((i11 & 14) ^ 6) > 4 && uu5Var.g(rgiVar)) || (i7 & 6) == 4;
                    objQ2 = uu5Var.T();
                    if (z16 || objQ2 == jy1Var2) {
                        syf syfVarR2 = xw2.r();
                        gt5 gt5VarE2 = syfVarR2 != null ? syfVarR2.e() : null;
                        syf syfVarU2 = xw2.u(syfVarR2);
                        znkVar = znkVar2;
                        try {
                            Object objQ3 = znkVar.q();
                            xw2.x(syfVarR2, syfVarU2, gt5VarE2);
                            uu5Var.t0(objQ3);
                            objQ2 = objQ3;
                        } catch (Throwable th) {
                            xw2.x(syfVarR2, syfVarU2, gt5VarE2);
                            throw th;
                        }
                    } else {
                        znkVar = znkVar2;
                    }
                    z13 = false;
                    uu5Var.r(false);
                }
                uu5Var.i0(-759924327);
                long j6 = iArr[((o27) objQ2).ordinal()] == 1 ? jC : jC2;
                uu5Var.r(z13);
                wl2 wl2Var = new wl2(j6);
                int i12 = i7 & 14;
                int i13 = i12 ^ 6;
                if (i13 <= 4 || !uu5Var.g(rgiVar)) {
                    i8 = i12;
                    if ((i7 & 6) != 4) {
                        z14 = false;
                    }
                    objT3 = uu5Var.T();
                    if (z14 || objT3 == jy1Var2) {
                        objT3 = gzf.a(new b92(rgiVar, (byte) 12));
                        uu5Var.t0(objT3);
                    }
                    o27Var = (o27) ((d5g) objT3).getValue();
                    uu5Var.i0(-759924327);
                    if (iArr[o27Var.ordinal()] == 1) {
                        j4 = jC;
                    } else {
                        j4 = jC2;
                    }
                    uu5Var.r(false);
                    wl2 wl2Var2 = new wl2(j4);
                    z15 = (i13 <= 4 && uu5Var.g(rgiVar)) || (i7 & 6) == 4;
                    objT4 = uu5Var.T();
                    if (z15 || objT4 == jy1Var2) {
                        objT4 = gzf.a(new b92(rgiVar, (byte) 13));
                        uu5Var.t0(objT4);
                    }
                    uu5Var.i0(1730286052);
                    z5 = false;
                    uu5Var.r(false);
                    i2 = 4;
                    ngiVarO = bki.o(rgiVar, wl2Var, wl2Var2, id5VarI0, zjiVar2, uu5Var, i8 | 196608);
                    uu5Var.r(false);
                } else {
                    i8 = i12;
                }
                z14 = true;
                objT3 = uu5Var.T();
                if (z14) {
                    objT3 = gzf.a(new b92(rgiVar, (byte) 12));
                    uu5Var.t0(objT3);
                } else {
                    objT3 = gzf.a(new b92(rgiVar, (byte) 12));
                    uu5Var.t0(objT3);
                }
                o27Var = (o27) ((d5g) objT3).getValue();
                uu5Var.i0(-759924327);
                if (iArr[o27Var.ordinal()] == 1) {
                    j4 = jC;
                } else {
                    j4 = jC2;
                }
                uu5Var.r(false);
                wl2 wl2Var3 = new wl2(j4);
                if (i13 <= 4) {
                }
                objT4 = uu5Var.T();
                if (z15) {
                    objT4 = gzf.a(new b92(rgiVar, (byte) 13));
                    uu5Var.t0(objT4);
                } else {
                    objT4 = gzf.a(new b92(rgiVar, (byte) 13));
                    uu5Var.t0(objT4);
                }
                uu5Var.i0(1730286052);
                z5 = false;
                uu5Var.r(false);
                i2 = 4;
                ngiVarO = bki.o(rgiVar, wl2Var, wl2Var3, id5VarI0, zjiVar2, uu5Var, i8 | 196608);
                uu5Var.r(false);
            } else {
                znkVar = znkVar2;
                f4bVar = f4bVar;
                z5 = false;
                i2 = 4;
                uu5Var.i0(-601031335);
                uu5Var.r(false);
                ngiVarO = null;
            }
            id5 id5VarI1 = jn4.i0(i2, uu5Var);
            int i14 = ((i9 >> 18) & 14) | 384;
            uu5Var.i0(1139343725);
            uu5Var.r(z5);
            en2 en2VarF2 = wl2.f(j);
            boolean zG2 = uu5Var.g(en2VarF2);
            Object objT7 = uu5Var.T();
            if (zG2) {
                jy1Var = jy1Var2;
            } else {
                jy1Var = jy1Var2;
                if (objT7 == jy1Var) {
                }
                zji zjiVar3 = (zji) objT7;
                i3 = (i14 & 14) | 3072;
                if (rgiVar.h()) {
                    ngiVarO = ngiVarO;
                    z6 = false;
                    uu5Var.i0(1666827533);
                    uu5Var.r(false);
                    objQ = znkVar.q();
                } else {
                    uu5Var.i0(1666573488);
                    z12 = (((i3 & 14) ^ 6) <= 4 && uu5Var.g(rgiVar)) || (i3 & 6) == 4;
                    objQ = uu5Var.T();
                    if (z12 || objQ == jy1Var) {
                        syfVarR = xw2.r();
                        if (syfVarR != null) {
                            gt5VarE = syfVarR.e();
                        } else {
                            gt5VarE = null;
                        }
                        syfVarU = xw2.u(syfVarR);
                        try {
                            Object objQ4 = znkVar.q();
                            xw2.x(syfVarR, syfVarU, gt5VarE);
                            uu5Var.t0(objQ4);
                            objQ = objQ4;
                        } catch (Throwable th2) {
                            xw2.x(syfVarR, syfVarU, gt5VarE);
                            throw th2;
                        }
                    }
                    z6 = false;
                    uu5Var.r(false);
                }
                uu5Var.i0(1139343725);
                uu5Var.r(z6);
                wl2 wl2Var4 = new wl2(j);
                i4 = i3 & 14;
                i5 = i4 ^ 6;
                if (i5 > 4 || !uu5Var.g(rgiVar)) {
                    i6 = i4;
                    if ((i3 & 6) != 4) {
                        z7 = false;
                    }
                    objT = uu5Var.T();
                    if (z7 || objT == jy1Var) {
                        objT = gzf.a(new b92(rgiVar, (byte) 8));
                        uu5Var.t0(objT);
                    }
                    uu5Var.i0(1139343725);
                    uu5Var.r(false);
                    wl2 wl2Var5 = new wl2(j);
                    z8 = (i5 <= 4 && uu5Var.g(rgiVar)) || (i3 & 6) == 4;
                    objT2 = uu5Var.T();
                    if (z8 || objT2 == jy1Var) {
                        objT2 = gzf.a(new b92(rgiVar, (byte) 9));
                        uu5Var.t0(objT2);
                    }
                    uu5Var.i0(-1207102280);
                    uu5Var.r(false);
                    ngiVar2 = ngiVarO;
                    ngiVarO2 = bki.o(rgiVar, wl2Var4, wl2Var5, id5VarI1, zjiVar3, uu5Var, i6 | 196608);
                    if (ngiVar != null) {
                        fFloatValue = ((Number) ngiVar.B.getValue()).floatValue();
                    } else {
                        fFloatValue = 1.0f;
                    }
                    f2g f2gVar = t5hVar2.a;
                    f2g f2gVar2 = t5hVar.a;
                    kn2 kn2Var = g2g.c;
                    e4hVar = f2gVar.b;
                    e4hVar2 = f2gVar2.b;
                    z9 = e4hVar instanceof zo1;
                    d4hVar = d4h.a;
                    if (z9) {
                        d4hVar2 = d4hVar;
                        if (e4hVar2 instanceof zo1) {
                            zo1 zo1Var2 = (zo1) e4hVar;
                            zo1 zo1Var3 = (zo1) e4hVar2;
                            xo1Var = (xo1) g2g.b(zo1Var2.a, zo1Var3.a, fFloatValue);
                            fW = tl8.w(zo1Var2.b, zo1Var3.b, fFloatValue);
                            if (xo1Var == null) {
                                zo1Var = d4hVar2;
                            } else if (xo1Var instanceof h1g) {
                                jW = e9e.w(fW, ((h1g) xo1Var).a);
                                if (jW != 16) {
                                    zo1Var = new kn2(jW);
                                } else {
                                    zo1Var = d4hVar2;
                                }
                            } else {
                                if (!(xo1Var instanceof pie)) {
                                    qp3.c();
                                    return;
                                }
                                zo1Var = new zo1((pie) xo1Var, fW);
                            }
                        } else {
                            zo1Var = (e4h) g2g.b(e4hVar, e4hVar2, fFloatValue);
                        }
                    } else if (e4hVar2 instanceof zo1) {
                        zo1Var = (e4h) g2g.b(e4hVar, e4hVar2, fFloatValue);
                    } else {
                        d4hVar2 = d4hVar;
                        jG = rn3.G(e4hVar.b(), e4hVar2.b(), fFloatValue);
                        if (jG != 16) {
                            zo1Var = new kn2(jG);
                        } else {
                            zo1Var = d4hVar2;
                        }
                    }
                    e4h e4hVar3 = zo1Var;
                    gn5 gn5Var = (gn5) g2g.b(f2gVar.g, f2gVar2.g, fFloatValue);
                    long jC3 = g2g.c(f2gVar.c, f2gVar2.c, fFloatValue);
                    po5Var = f2gVar.d;
                    if (po5Var == null) {
                        po5Var = po5.x;
                    }
                    po5Var2 = f2gVar2.d;
                    if (po5Var2 == null) {
                        po5Var2 = po5.x;
                    }
                    po5 po5Var3 = new po5(zsk.u(tl8.x(fFloatValue, po5Var.q, po5Var2.q), 1, 1000));
                    fo5 fo5Var = (fo5) g2g.b(f2gVar.e, f2gVar2.e, fFloatValue);
                    io5 io5Var = (io5) g2g.b(f2gVar.f, f2gVar2.f, fFloatValue);
                    String str = (String) g2g.b(f2gVar.h, f2gVar2.h, fFloatValue);
                    long jC4 = g2g.c(f2gVar.i, f2gVar2.i, fFloatValue);
                    ge1Var = f2gVar.j;
                    if (ge1Var != null) {
                        f = ge1Var.a;
                    } else {
                        f = 0.0f;
                    }
                    ge1Var2 = f2gVar2.j;
                    if (ge1Var2 != null) {
                        f2 = ge1Var2.a;
                    } else {
                        f2 = 0.0f;
                    }
                    float fW2 = tl8.w(f, f2, fFloatValue);
                    f4hVar = f2gVar.k;
                    f4hVar2 = f4h.c;
                    if (f4hVar == null) {
                        f4hVar = f4hVar2;
                    }
                    f4hVar3 = f2gVar2.k;
                    if (f4hVar3 != null) {
                        f4hVar2 = f4hVar3;
                    }
                    f4hVar4 = new f4h(tl8.w(f4hVar.a, f4hVar2.a, fFloatValue), tl8.w(f4hVar.b, f4hVar2.b, fFloatValue));
                    pd8 pd8Var = (pd8) g2g.b(f2gVar.l, f2gVar2.l, fFloatValue);
                    long jG2 = rn3.G(f2gVar.m, f2gVar2.m, fFloatValue);
                    j0h j0hVar = (j0h) g2g.b(f2gVar.n, f2gVar2.n, fFloatValue);
                    wieVar = f2gVar.o;
                    wieVar2 = f2gVar2.o;
                    if (wieVar != null) {
                        ngiVar3 = ngiVar2;
                        ngiVar4 = ngiVarO2;
                        f4hVar5 = f4hVar4;
                        f3 = wieVar.c;
                        j2 = wieVar.b;
                        j3 = wieVar.a;
                        if (wieVar2 == null) {
                            wieVar3 = new wie(rn3.G(j3, wl2.c(0.0f, j3), fFloatValue), xg7.w0(j2, j2, fFloatValue), tl8.w(f3, f3, fFloatValue));
                        } else {
                            wieVar3 = new wie(rn3.G(wieVar.a, wieVar2.a, fFloatValue), xg7.w0(wieVar.b, wieVar2.b, fFloatValue), tl8.w(wieVar.c, wieVar2.c, fFloatValue));
                        }
                    } else if (wieVar2 == null) {
                        ngiVar3 = ngiVar2;
                        ngiVar4 = ngiVarO2;
                        f4hVar5 = f4hVar4;
                        wieVar3 = null;
                    } else {
                        float f4 = wieVar2.c;
                        long j7 = wieVar2.b;
                        f4hVar5 = f4hVar4;
                        long j8 = wieVar2.a;
                        ngiVar3 = ngiVar2;
                        ngiVar4 = ngiVarO2;
                        wieVar3 = new wie(rn3.G(wl2.c(0.0f, j8), j8, fFloatValue), xg7.w0(j7, j7, fFloatValue), tl8.w(f4, f4, fFloatValue));
                    }
                    dkbVar = f2gVar.p;
                    dkbVar2 = f2gVar2.p;
                    if (dkbVar != null) {
                        dkbVar3 = dkbVar;
                    } else if (dkbVar2 == null) {
                        dkbVar3 = null;
                    } else {
                        dkbVar = dkb.a;
                        dkbVar3 = dkbVar;
                    }
                    f2g f2gVar3 = new f2g(e4hVar3, jC3, po5Var3, fo5Var, io5Var, gn5Var, str, jC4, new ge1(fW2), f4hVar5, pd8Var, jG2, j0hVar, wieVar3, dkbVar3, (qh4) g2g.b(f2gVar.q, f2gVar2.q, fFloatValue));
                    t3b t3bVar = t5hVar2.b;
                    t3b t3bVar2 = t5hVar.b;
                    int i15 = u3b.b;
                    int i16 = ((xyg) g2g.b(new xyg(t3bVar.b), new xyg(t3bVar2.b), fFloatValue)).a;
                    int i17 = ((n0h) g2g.b(new n0h(t3bVar.c), new n0h(t3bVar2.c), fFloatValue)).a;
                    long jC5 = g2g.c(t3bVar.d, t3bVar2.d, fFloatValue);
                    h4hVar = t3bVar.e;
                    if (h4hVar == null) {
                        h4hVar = h4h.c;
                    }
                    h4hVar2 = t3bVar2.e;
                    if (h4hVar2 == null) {
                        h4hVar2 = h4h.c;
                    }
                    h4h h4hVar3 = new h4h(g2g.c(h4hVar.a, h4hVar2.a, fFloatValue), g2g.c(h4hVar.b, h4hVar2.b, fFloatValue));
                    pjbVar = t3bVar.f;
                    pjbVar2 = t3bVar2.f;
                    pjbVar3 = pjb.c;
                    if (pjbVar != null) {
                        z10 = pjbVar.a;
                        if (pjbVar2 == null) {
                            pjbVar2 = pjbVar3;
                        }
                        z11 = pjbVar2.a;
                        if (z10 == z11) {
                            pjbVar4 = pjbVar;
                        } else {
                            pjbVar4 = new pjb(((vo4) g2g.b(new vo4(pjbVar.b), new vo4(pjbVar2.b), fFloatValue)).a, ((Boolean) g2g.b(Boolean.valueOf(z10), Boolean.valueOf(z11), fFloatValue)).booleanValue());
                        }
                    } else if (pjbVar2 == null) {
                        pjbVar4 = null;
                    } else {
                        pjbVar = pjbVar3;
                        z10 = pjbVar.a;
                        if (pjbVar2 == null) {
                            pjbVar2 = pjbVar3;
                        }
                        z11 = pjbVar2.a;
                        if (z10 == z11) {
                            pjbVar4 = pjbVar;
                        } else {
                            pjbVar4 = new pjb(((vo4) g2g.b(new vo4(pjbVar.b), new vo4(pjbVar2.b), fFloatValue)).a, ((Boolean) g2g.b(Boolean.valueOf(z10), Boolean.valueOf(z11), fFloatValue)).booleanValue());
                        }
                    }
                    t5hVar3 = new t5h(f2gVar3, new t3b(i16, i17, jC5, h4hVar3, pjbVar4, (yu7) g2g.b(t3bVar.g, t3bVar2.g, fFloatValue), ((ku7) g2g.b(new ku7(t3bVar.h), new ku7(t3bVar2.h), fFloatValue)).a, ((fr6) g2g.b(new fr6(t3bVar.i), new fr6(t3bVar2.i), fFloatValue)).a, (e5h) g2g.b(t3bVar.j, t3bVar2.j, fFloatValue)));
                    if (z4) {
                        ngiVar3.getClass();
                        t5hVarA = t5h.a(t5hVar3, ((wl2) ngiVar3.B.getValue()).a, 0L, null, null, 0L, null, 0L, null, null, 0, 16777214);
                    } else {
                        t5hVarA = t5hVar3;
                    }
                    e(((wl2) ngiVar4.B.getValue()).a, t5hVarA, ul8.N(57043598, new nge((Object) cz2Var, (Object) u1hVar, (byte) 27), uu5Var), uu5Var, 384);
                } else {
                    i6 = i4;
                }
                z7 = true;
                objT = uu5Var.T();
                if (z7) {
                    objT = gzf.a(new b92(rgiVar, (byte) 8));
                    uu5Var.t0(objT);
                } else {
                    objT = gzf.a(new b92(rgiVar, (byte) 8));
                    uu5Var.t0(objT);
                }
                uu5Var.i0(1139343725);
                uu5Var.r(false);
                wl2 wl2Var6 = new wl2(j);
                if (i5 <= 4) {
                }
                objT2 = uu5Var.T();
                if (z8) {
                    objT2 = gzf.a(new b92(rgiVar, (byte) 9));
                    uu5Var.t0(objT2);
                } else {
                    objT2 = gzf.a(new b92(rgiVar, (byte) 9));
                    uu5Var.t0(objT2);
                }
                uu5Var.i0(-1207102280);
                uu5Var.r(false);
                ngiVar2 = ngiVarO;
                ngiVarO2 = bki.o(rgiVar, wl2Var4, wl2Var6, id5VarI1, zjiVar3, uu5Var, i6 | 196608);
                if (ngiVar != null) {
                    fFloatValue = ((Number) ngiVar.B.getValue()).floatValue();
                } else {
                    fFloatValue = 1.0f;
                }
                f2g f2gVar4 = t5hVar2.a;
                f2g f2gVar5 = t5hVar.a;
                kn2 kn2Var2 = g2g.c;
                e4hVar = f2gVar4.b;
                e4hVar2 = f2gVar5.b;
                z9 = e4hVar instanceof zo1;
                d4hVar = d4h.a;
                if (z9) {
                    d4hVar2 = d4hVar;
                    if (e4hVar2 instanceof zo1) {
                        zo1 zo1Var4 = (zo1) e4hVar;
                        zo1 zo1Var5 = (zo1) e4hVar2;
                        xo1Var = (xo1) g2g.b(zo1Var4.a, zo1Var5.a, fFloatValue);
                        fW = tl8.w(zo1Var4.b, zo1Var5.b, fFloatValue);
                        if (xo1Var == null) {
                            zo1Var = d4hVar2;
                        } else if (xo1Var instanceof h1g) {
                            jW = e9e.w(fW, ((h1g) xo1Var).a);
                            if (jW != 16) {
                                zo1Var = new kn2(jW);
                            } else {
                                zo1Var = d4hVar2;
                            }
                        } else {
                            if (!(xo1Var instanceof pie)) {
                                qp3.c();
                                return;
                            }
                            zo1Var = new zo1((pie) xo1Var, fW);
                        }
                    } else {
                        zo1Var = (e4h) g2g.b(e4hVar, e4hVar2, fFloatValue);
                    }
                } else if (e4hVar2 instanceof zo1) {
                    d4hVar2 = d4hVar;
                    jG = rn3.G(e4hVar.b(), e4hVar2.b(), fFloatValue);
                    if (jG != 16) {
                        zo1Var = new kn2(jG);
                    } else {
                        zo1Var = d4hVar2;
                    }
                } else {
                    zo1Var = (e4h) g2g.b(e4hVar, e4hVar2, fFloatValue);
                }
                e4h e4hVar4 = zo1Var;
                gn5 gn5Var2 = (gn5) g2g.b(f2gVar4.g, f2gVar5.g, fFloatValue);
                long jC6 = g2g.c(f2gVar4.c, f2gVar5.c, fFloatValue);
                po5Var = f2gVar4.d;
                if (po5Var == null) {
                    po5Var = po5.x;
                }
                po5Var2 = f2gVar5.d;
                if (po5Var2 == null) {
                    po5Var2 = po5.x;
                }
                po5 po5Var4 = new po5(zsk.u(tl8.x(fFloatValue, po5Var.q, po5Var2.q), 1, 1000));
                fo5 fo5Var2 = (fo5) g2g.b(f2gVar4.e, f2gVar5.e, fFloatValue);
                io5 io5Var2 = (io5) g2g.b(f2gVar4.f, f2gVar5.f, fFloatValue);
                String str2 = (String) g2g.b(f2gVar4.h, f2gVar5.h, fFloatValue);
                long jC7 = g2g.c(f2gVar4.i, f2gVar5.i, fFloatValue);
                ge1Var = f2gVar4.j;
                if (ge1Var != null) {
                    f = ge1Var.a;
                } else {
                    f = 0.0f;
                }
                ge1Var2 = f2gVar5.j;
                if (ge1Var2 != null) {
                    f2 = ge1Var2.a;
                } else {
                    f2 = 0.0f;
                }
                float fW3 = tl8.w(f, f2, fFloatValue);
                f4hVar = f2gVar4.k;
                f4hVar2 = f4h.c;
                if (f4hVar == null) {
                    f4hVar = f4hVar2;
                }
                f4hVar3 = f2gVar5.k;
                if (f4hVar3 != null) {
                    f4hVar2 = f4hVar3;
                }
                f4hVar4 = new f4h(tl8.w(f4hVar.a, f4hVar2.a, fFloatValue), tl8.w(f4hVar.b, f4hVar2.b, fFloatValue));
                pd8 pd8Var2 = (pd8) g2g.b(f2gVar4.l, f2gVar5.l, fFloatValue);
                long jG3 = rn3.G(f2gVar4.m, f2gVar5.m, fFloatValue);
                j0h j0hVar2 = (j0h) g2g.b(f2gVar4.n, f2gVar5.n, fFloatValue);
                wieVar = f2gVar4.o;
                wieVar2 = f2gVar5.o;
                if (wieVar != null) {
                    ngiVar3 = ngiVar2;
                    ngiVar4 = ngiVarO2;
                    f4hVar5 = f4hVar4;
                    f3 = wieVar.c;
                    j2 = wieVar.b;
                    j3 = wieVar.a;
                    if (wieVar2 == null) {
                        wieVar3 = new wie(rn3.G(j3, wl2.c(0.0f, j3), fFloatValue), xg7.w0(j2, j2, fFloatValue), tl8.w(f3, f3, fFloatValue));
                    } else {
                        wieVar3 = new wie(rn3.G(wieVar.a, wieVar2.a, fFloatValue), xg7.w0(wieVar.b, wieVar2.b, fFloatValue), tl8.w(wieVar.c, wieVar2.c, fFloatValue));
                    }
                } else if (wieVar2 == null) {
                    ngiVar3 = ngiVar2;
                    ngiVar4 = ngiVarO2;
                    f4hVar5 = f4hVar4;
                    wieVar3 = null;
                } else {
                    float f5 = wieVar2.c;
                    long j9 = wieVar2.b;
                    f4hVar5 = f4hVar4;
                    long j10 = wieVar2.a;
                    ngiVar3 = ngiVar2;
                    ngiVar4 = ngiVarO2;
                    wieVar3 = new wie(rn3.G(wl2.c(0.0f, j10), j10, fFloatValue), xg7.w0(j9, j9, fFloatValue), tl8.w(f5, f5, fFloatValue));
                }
                dkbVar = f2gVar4.p;
                dkbVar2 = f2gVar5.p;
                if (dkbVar != null) {
                    dkbVar3 = dkbVar;
                } else if (dkbVar2 == null) {
                    dkbVar3 = null;
                } else {
                    dkbVar = dkb.a;
                    dkbVar3 = dkbVar;
                }
                f2g f2gVar6 = new f2g(e4hVar4, jC6, po5Var4, fo5Var2, io5Var2, gn5Var2, str2, jC7, new ge1(fW3), f4hVar5, pd8Var2, jG3, j0hVar2, wieVar3, dkbVar3, (qh4) g2g.b(f2gVar4.q, f2gVar5.q, fFloatValue));
                t3b t3bVar3 = t5hVar2.b;
                t3b t3bVar4 = t5hVar.b;
                int i18 = u3b.b;
                int i19 = ((xyg) g2g.b(new xyg(t3bVar3.b), new xyg(t3bVar4.b), fFloatValue)).a;
                int i110 = ((n0h) g2g.b(new n0h(t3bVar3.c), new n0h(t3bVar4.c), fFloatValue)).a;
                long jC8 = g2g.c(t3bVar3.d, t3bVar4.d, fFloatValue);
                h4hVar = t3bVar3.e;
                if (h4hVar == null) {
                    h4hVar = h4h.c;
                }
                h4hVar2 = t3bVar4.e;
                if (h4hVar2 == null) {
                    h4hVar2 = h4h.c;
                }
                h4h h4hVar4 = new h4h(g2g.c(h4hVar.a, h4hVar2.a, fFloatValue), g2g.c(h4hVar.b, h4hVar2.b, fFloatValue));
                pjbVar = t3bVar3.f;
                pjbVar2 = t3bVar4.f;
                pjbVar3 = pjb.c;
                if (pjbVar != null) {
                    z10 = pjbVar.a;
                    if (pjbVar2 == null) {
                        pjbVar2 = pjbVar3;
                    }
                    z11 = pjbVar2.a;
                    if (z10 == z11) {
                        pjbVar4 = pjbVar;
                    } else {
                        pjbVar4 = new pjb(((vo4) g2g.b(new vo4(pjbVar.b), new vo4(pjbVar2.b), fFloatValue)).a, ((Boolean) g2g.b(Boolean.valueOf(z10), Boolean.valueOf(z11), fFloatValue)).booleanValue());
                    }
                } else if (pjbVar2 == null) {
                    pjbVar4 = null;
                } else {
                    pjbVar = pjbVar3;
                    z10 = pjbVar.a;
                    if (pjbVar2 == null) {
                        pjbVar2 = pjbVar3;
                    }
                    z11 = pjbVar2.a;
                    if (z10 == z11) {
                        pjbVar4 = pjbVar;
                    } else {
                        pjbVar4 = new pjb(((vo4) g2g.b(new vo4(pjbVar.b), new vo4(pjbVar2.b), fFloatValue)).a, ((Boolean) g2g.b(Boolean.valueOf(z10), Boolean.valueOf(z11), fFloatValue)).booleanValue());
                    }
                }
                t5hVar3 = new t5h(f2gVar6, new t3b(i19, i110, jC8, h4hVar4, pjbVar4, (yu7) g2g.b(t3bVar3.g, t3bVar4.g, fFloatValue), ((ku7) g2g.b(new ku7(t3bVar3.h), new ku7(t3bVar4.h), fFloatValue)).a, ((fr6) g2g.b(new fr6(t3bVar3.i), new fr6(t3bVar4.i), fFloatValue)).a, (e5h) g2g.b(t3bVar3.j, t3bVar4.j, fFloatValue)));
                if (z4) {
                    ngiVar3.getClass();
                    t5hVarA = t5h.a(t5hVar3, ((wl2) ngiVar3.B.getValue()).a, 0L, null, null, 0L, null, 0L, null, null, 0, 16777214);
                } else {
                    t5hVarA = t5hVar3;
                }
                e(((wl2) ngiVar4.B.getValue()).a, t5hVarA, ul8.N(57043598, new nge((Object) cz2Var, (Object) u1hVar, (byte) 27), uu5Var), uu5Var, 384);
            }
            zji zjiVar4 = new zji(ee2Var, new uo1(en2VarF2, (byte) 1));
            uu5Var.t0(zjiVar4);
            objT7 = zjiVar4;
            zji zjiVar5 = (zji) objT7;
            i3 = (i14 & 14) | 3072;
            if (rgiVar.h()) {
                uu5Var.i0(1666573488);
                if (((i3 & 14) ^ 6) <= 4) {
                }
                objQ = uu5Var.T();
                if (z12) {
                    syfVarR = xw2.r();
                    if (syfVarR != null) {
                        gt5VarE = syfVarR.e();
                    } else {
                        gt5VarE = null;
                    }
                    syfVarU = xw2.u(syfVarR);
                    Object objQ5 = znkVar.q();
                    xw2.x(syfVarR, syfVarU, gt5VarE);
                    uu5Var.t0(objQ5);
                    objQ = objQ5;
                } else {
                    syfVarR = xw2.r();
                    if (syfVarR != null) {
                        gt5VarE = syfVarR.e();
                    } else {
                        gt5VarE = null;
                    }
                    syfVarU = xw2.u(syfVarR);
                    Object objQ6 = znkVar.q();
                    xw2.x(syfVarR, syfVarU, gt5VarE);
                    uu5Var.t0(objQ6);
                    objQ = objQ6;
                }
                z6 = false;
                uu5Var.r(false);
            } else {
                ngiVarO = ngiVarO;
                z6 = false;
                uu5Var.i0(1666827533);
                uu5Var.r(false);
                objQ = znkVar.q();
            }
            uu5Var.i0(1139343725);
            uu5Var.r(z6);
            wl2 wl2Var7 = new wl2(j);
            i4 = i3 & 14;
            i5 = i4 ^ 6;
            if (i5 > 4) {
                i6 = i4;
                if ((i3 & 6) != 4) {
                    z7 = true;
                } else {
                    z7 = false;
                }
            } else {
                i6 = i4;
                if ((i3 & 6) != 4) {
                    z7 = true;
                } else {
                    z7 = false;
                }
            }
            objT = uu5Var.T();
            if (z7) {
                objT = gzf.a(new b92(rgiVar, (byte) 8));
                uu5Var.t0(objT);
            } else {
                objT = gzf.a(new b92(rgiVar, (byte) 8));
                uu5Var.t0(objT);
            }
            uu5Var.i0(1139343725);
            uu5Var.r(false);
            wl2 wl2Var8 = new wl2(j);
            if (i5 <= 4) {
            }
            objT2 = uu5Var.T();
            if (z8) {
                objT2 = gzf.a(new b92(rgiVar, (byte) 9));
                uu5Var.t0(objT2);
            } else {
                objT2 = gzf.a(new b92(rgiVar, (byte) 9));
                uu5Var.t0(objT2);
            }
            uu5Var.i0(-1207102280);
            uu5Var.r(false);
            ngiVar2 = ngiVarO;
            ngiVarO2 = bki.o(rgiVar, wl2Var7, wl2Var8, id5VarI1, zjiVar5, uu5Var, i6 | 196608);
            if (ngiVar != null) {
                fFloatValue = ((Number) ngiVar.B.getValue()).floatValue();
            } else {
                fFloatValue = 1.0f;
            }
            f2g f2gVar7 = t5hVar2.a;
            f2g f2gVar8 = t5hVar.a;
            kn2 kn2Var3 = g2g.c;
            e4hVar = f2gVar7.b;
            e4hVar2 = f2gVar8.b;
            z9 = e4hVar instanceof zo1;
            d4hVar = d4h.a;
            if (z9) {
                d4hVar2 = d4hVar;
                if (e4hVar2 instanceof zo1) {
                    zo1 zo1Var6 = (zo1) e4hVar;
                    zo1 zo1Var7 = (zo1) e4hVar2;
                    xo1Var = (xo1) g2g.b(zo1Var6.a, zo1Var7.a, fFloatValue);
                    fW = tl8.w(zo1Var6.b, zo1Var7.b, fFloatValue);
                    if (xo1Var == null) {
                        zo1Var = d4hVar2;
                    } else if (xo1Var instanceof h1g) {
                        jW = e9e.w(fW, ((h1g) xo1Var).a);
                        if (jW != 16) {
                            zo1Var = new kn2(jW);
                        } else {
                            zo1Var = d4hVar2;
                        }
                    } else {
                        if (!(xo1Var instanceof pie)) {
                            qp3.c();
                            return;
                        }
                        zo1Var = new zo1((pie) xo1Var, fW);
                    }
                } else {
                    zo1Var = (e4h) g2g.b(e4hVar, e4hVar2, fFloatValue);
                }
            } else if (e4hVar2 instanceof zo1) {
                d4hVar2 = d4hVar;
                jG = rn3.G(e4hVar.b(), e4hVar2.b(), fFloatValue);
                if (jG != 16) {
                    zo1Var = new kn2(jG);
                } else {
                    zo1Var = d4hVar2;
                }
            } else {
                zo1Var = (e4h) g2g.b(e4hVar, e4hVar2, fFloatValue);
            }
            e4h e4hVar5 = zo1Var;
            gn5 gn5Var3 = (gn5) g2g.b(f2gVar7.g, f2gVar8.g, fFloatValue);
            long jC9 = g2g.c(f2gVar7.c, f2gVar8.c, fFloatValue);
            po5Var = f2gVar7.d;
            if (po5Var == null) {
                po5Var = po5.x;
            }
            po5Var2 = f2gVar8.d;
            if (po5Var2 == null) {
                po5Var2 = po5.x;
            }
            po5 po5Var5 = new po5(zsk.u(tl8.x(fFloatValue, po5Var.q, po5Var2.q), 1, 1000));
            fo5 fo5Var3 = (fo5) g2g.b(f2gVar7.e, f2gVar8.e, fFloatValue);
            io5 io5Var3 = (io5) g2g.b(f2gVar7.f, f2gVar8.f, fFloatValue);
            String str3 = (String) g2g.b(f2gVar7.h, f2gVar8.h, fFloatValue);
            long jC10 = g2g.c(f2gVar7.i, f2gVar8.i, fFloatValue);
            ge1Var = f2gVar7.j;
            if (ge1Var != null) {
                f = ge1Var.a;
            } else {
                f = 0.0f;
            }
            ge1Var2 = f2gVar8.j;
            if (ge1Var2 != null) {
                f2 = ge1Var2.a;
            } else {
                f2 = 0.0f;
            }
            float fW4 = tl8.w(f, f2, fFloatValue);
            f4hVar = f2gVar7.k;
            f4hVar2 = f4h.c;
            if (f4hVar == null) {
                f4hVar = f4hVar2;
            }
            f4hVar3 = f2gVar8.k;
            if (f4hVar3 != null) {
                f4hVar2 = f4hVar3;
            }
            f4hVar4 = new f4h(tl8.w(f4hVar.a, f4hVar2.a, fFloatValue), tl8.w(f4hVar.b, f4hVar2.b, fFloatValue));
            pd8 pd8Var3 = (pd8) g2g.b(f2gVar7.l, f2gVar8.l, fFloatValue);
            long jG4 = rn3.G(f2gVar7.m, f2gVar8.m, fFloatValue);
            j0h j0hVar3 = (j0h) g2g.b(f2gVar7.n, f2gVar8.n, fFloatValue);
            wieVar = f2gVar7.o;
            wieVar2 = f2gVar8.o;
            if (wieVar != null) {
                ngiVar3 = ngiVar2;
                ngiVar4 = ngiVarO2;
                f4hVar5 = f4hVar4;
                f3 = wieVar.c;
                j2 = wieVar.b;
                j3 = wieVar.a;
                if (wieVar2 == null) {
                    wieVar3 = new wie(rn3.G(j3, wl2.c(0.0f, j3), fFloatValue), xg7.w0(j2, j2, fFloatValue), tl8.w(f3, f3, fFloatValue));
                } else {
                    wieVar3 = new wie(rn3.G(wieVar.a, wieVar2.a, fFloatValue), xg7.w0(wieVar.b, wieVar2.b, fFloatValue), tl8.w(wieVar.c, wieVar2.c, fFloatValue));
                }
            } else if (wieVar2 == null) {
                ngiVar3 = ngiVar2;
                ngiVar4 = ngiVarO2;
                f4hVar5 = f4hVar4;
                wieVar3 = null;
            } else {
                float f6 = wieVar2.c;
                long j11 = wieVar2.b;
                f4hVar5 = f4hVar4;
                long j12 = wieVar2.a;
                ngiVar3 = ngiVar2;
                ngiVar4 = ngiVarO2;
                wieVar3 = new wie(rn3.G(wl2.c(0.0f, j12), j12, fFloatValue), xg7.w0(j11, j11, fFloatValue), tl8.w(f6, f6, fFloatValue));
            }
            dkbVar = f2gVar7.p;
            dkbVar2 = f2gVar8.p;
            if (dkbVar != null) {
                dkbVar3 = dkbVar;
            } else if (dkbVar2 == null) {
                dkbVar3 = null;
            } else {
                dkbVar = dkb.a;
                dkbVar3 = dkbVar;
            }
            f2g f2gVar9 = new f2g(e4hVar5, jC9, po5Var5, fo5Var3, io5Var3, gn5Var3, str3, jC10, new ge1(fW4), f4hVar5, pd8Var3, jG4, j0hVar3, wieVar3, dkbVar3, (qh4) g2g.b(f2gVar7.q, f2gVar8.q, fFloatValue));
            t3b t3bVar5 = t5hVar2.b;
            t3b t3bVar6 = t5hVar.b;
            int i111 = u3b.b;
            int i112 = ((xyg) g2g.b(new xyg(t3bVar5.b), new xyg(t3bVar6.b), fFloatValue)).a;
            int i113 = ((n0h) g2g.b(new n0h(t3bVar5.c), new n0h(t3bVar6.c), fFloatValue)).a;
            long jC11 = g2g.c(t3bVar5.d, t3bVar6.d, fFloatValue);
            h4hVar = t3bVar5.e;
            if (h4hVar == null) {
                h4hVar = h4h.c;
            }
            h4hVar2 = t3bVar6.e;
            if (h4hVar2 == null) {
                h4hVar2 = h4h.c;
            }
            h4h h4hVar5 = new h4h(g2g.c(h4hVar.a, h4hVar2.a, fFloatValue), g2g.c(h4hVar.b, h4hVar2.b, fFloatValue));
            pjbVar = t3bVar5.f;
            pjbVar2 = t3bVar6.f;
            pjbVar3 = pjb.c;
            if (pjbVar != null) {
                z10 = pjbVar.a;
                if (pjbVar2 == null) {
                    pjbVar2 = pjbVar3;
                }
                z11 = pjbVar2.a;
                if (z10 == z11) {
                    pjbVar4 = pjbVar;
                } else {
                    pjbVar4 = new pjb(((vo4) g2g.b(new vo4(pjbVar.b), new vo4(pjbVar2.b), fFloatValue)).a, ((Boolean) g2g.b(Boolean.valueOf(z10), Boolean.valueOf(z11), fFloatValue)).booleanValue());
                }
            } else if (pjbVar2 == null) {
                pjbVar4 = null;
            } else {
                pjbVar = pjbVar3;
                z10 = pjbVar.a;
                if (pjbVar2 == null) {
                    pjbVar2 = pjbVar3;
                }
                z11 = pjbVar2.a;
                if (z10 == z11) {
                    pjbVar4 = pjbVar;
                } else {
                    pjbVar4 = new pjb(((vo4) g2g.b(new vo4(pjbVar.b), new vo4(pjbVar2.b), fFloatValue)).a, ((Boolean) g2g.b(Boolean.valueOf(z10), Boolean.valueOf(z11), fFloatValue)).booleanValue());
                }
            }
            t5hVar3 = new t5h(f2gVar9, new t3b(i112, i113, jC11, h4hVar5, pjbVar4, (yu7) g2g.b(t3bVar5.g, t3bVar6.g, fFloatValue), ((ku7) g2g.b(new ku7(t3bVar5.h), new ku7(t3bVar6.h), fFloatValue)).a, ((fr6) g2g.b(new fr6(t3bVar5.i), new fr6(t3bVar6.i), fFloatValue)).a, (e5h) g2g.b(t3bVar5.j, t3bVar6.j, fFloatValue)));
            if (z4) {
                ngiVar3.getClass();
                t5hVarA = t5h.a(t5hVar3, ((wl2) ngiVar3.B.getValue()).a, 0L, null, null, 0L, null, 0L, null, null, 0, 16777214);
            } else {
                t5hVarA = t5hVar3;
            }
            e(((wl2) ngiVar4.B.getValue()).a, t5hVarA, ul8.N(57043598, new nge((Object) cz2Var, (Object) u1hVar, (byte) 27), uu5Var), uu5Var, 384);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new r1h(ngiVar, s0hVar, z, z2, z3, z4, rgiVar, t5hVar, t5hVar2, cz2Var, i, (byte) 0);
        }
    }

    public static x1j d0(String str, String str2, String str3, scf scfVar, re6 re6Var) {
        String str4;
        k3b k3bVarW = leg.W(str3);
        Integer num = (Integer) k3bVarW.q;
        Integer num2 = (Integer) k3bVarW.t;
        obf obfVar = scfVar.c;
        Integer numG0 = (obfVar == null || (str4 = obfVar.d) == null) ? null : edg.G0(10, str4);
        String str5 = scfVar.a;
        return new x1j(str, str3, "watch", "movie", str2, numG0, str5 != null ? wl6.a(str5) : null, scfVar.b, null, null, null, null, scfVar.g, null, null, num, num2, 0L, se6.q, re6Var, 14999041);
    }

    public static final void e(long j, t5h t5hVar, cz2 cz2Var, uu5 uu5Var, int i) {
        uu5 uu5Var2;
        cz2 cz2Var2;
        t5h t5hVar2;
        long j2;
        uu5Var.k0(396611577);
        int i2 = (uu5Var.f(j) ? 4 : 2) | i | (uu5Var.g(t5hVar) ? 32 : 16);
        if ((i & 384) == 0) {
            i2 |= uu5Var.i(cz2Var) ? 256 : 128;
        }
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            uu5Var2 = uu5Var;
            fcb.m(j, t5hVar, cz2Var, uu5Var2, i2 & 1022);
            j2 = j;
            t5hVar2 = t5hVar;
            cz2Var2 = cz2Var;
        } else {
            uu5Var2 = uu5Var;
            cz2Var2 = cz2Var;
            t5hVar2 = t5hVar;
            j2 = j;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new w77(j2, t5hVar2, cz2Var2, i);
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:14:0x004d
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    public static final defpackage.zn7 e0(java.lang.String r18) {
        /*
            Method dump skipped, instruction units count: 680
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h7e.e0(java.lang.String):zn7");
    }

    public static final void f(long j, cz2 cz2Var, uu5 uu5Var, int i) {
        uu5Var.k0(590397809);
        int i2 = (uu5Var.f(j) ? 4 : 2) | i | (uu5Var.i(cz2Var) ? 32 : 16);
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            ick.c(lra.j(j, a73.a), cz2Var, uu5Var, 8 | (i2 & 112));
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ka2(j, cz2Var, i);
        }
    }

    public static teb f0(tkh tkhVar) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        wkh wkhVar = tkhVar.m;
        int i = tkhVar.a;
        String strValueOf = String.valueOf(i);
        String str9 = tkhVar.b;
        if (str9 == null) {
            str9 = "";
        }
        String str10 = str9;
        String str11 = tkhVar.c;
        if (str11 == null || xcg.X0(str11)) {
            str11 = null;
        }
        String str12 = tkhVar.d;
        String str13 = tkhVar.e;
        String str14 = tkhVar.f;
        String str15 = tkhVar.g;
        Integer num = tkhVar.h;
        if (num != null && num.intValue() == 1) {
            str = "female";
        } else if (num == null || num.intValue() != 2) {
            str = (num == null || num.intValue() != 3) ? null : "non-binary";
        } else {
            str = "male";
        }
        String str16 = tkhVar.i;
        String strG = tkhVar.g();
        zi8 zi8Var = new zi8();
        zi8Var.put(zs6.v, String.valueOf(i));
        if (wkhVar == null || (str2 = wkhVar.a) == null) {
            str2 = tkhVar.k;
        }
        if (str2 != null) {
            zi8Var.put(zs6.u, str2);
        }
        zi8 zi8VarB = zi8Var.b();
        if (wkhVar != null) {
            str3 = wkhVar.e;
            str4 = wkhVar.d;
            str5 = wkhVar.c;
        } else {
            str3 = null;
            str4 = null;
            str5 = null;
        }
        if (wkhVar != null) {
            String str17 = wkhVar.g;
            str7 = wkhVar.f;
            str8 = wkhVar.b;
            str6 = str17;
        } else {
            str6 = null;
            str7 = null;
            str8 = null;
        }
        return new teb(strValueOf, str10, str11, str12, str13, str14, str15, str, str16, strG, zi8VarB, new rzf(136, str3, str4, str5, str6, str7, str8));
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0045  */
    /* JADX WARN: Code duplicated, block: B:21:0x004b  */
    /* JADX WARN: Code duplicated, block: B:23:0x0051  */
    /* JADX WARN: Code duplicated, block: B:25:0x0059  */
    /* JADX WARN: Code duplicated, block: B:26:0x005c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0069  */
    /* JADX WARN: Code duplicated, block: B:31:0x006b  */
    /* JADX WARN: Code duplicated, block: B:34:0x0074  */
    /* JADX WARN: Code duplicated, block: B:36:0x0081  */
    /* JADX WARN: Code duplicated, block: B:42:0x009a  */
    /* JADX WARN: Code duplicated, block: B:44:0x009e  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:59:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:62:0x012c  */
    /* JADX WARN: Code duplicated, block: B:63:0x012f  */
    /* JADX WARN: Code duplicated, block: B:66:0x013b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:67:0x013d  */
    /* JADX WARN: Code duplicated, block: B:70:0x016b  */
    /* JADX WARN: Code duplicated, block: B:71:0x016d  */
    /* JADX WARN: Code duplicated, block: B:74:0x0174 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:75:0x0176  */
    /* JADX WARN: Code duplicated, block: B:78:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:79:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:81:0x021c  */
    /* JADX WARN: Code duplicated, block: B:84:0x022f  */
    /* JADX WARN: Code duplicated, block: B:86:? A[RETURN, SYNTHETIC] */
    public static final void g(final boolean z, final et5 et5Var, sr9 sr9Var, boolean z2, int i, jhd jhdVar, s1b s1bVar, cz2 cz2Var, uu5 uu5Var, final int i2, final int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        s1b s1bVar2;
        int i8;
        boolean z3;
        final cz2 cz2Var2;
        final sr9 sr9Var2;
        final boolean z4;
        final jhd jhdVar2;
        final s1b s1bVar3;
        final int i9;
        f0d f0dVarW;
        jhd jhdVar3;
        int i10;
        boolean z5;
        s1b s1bVar4;
        sr9 sr9Var3;
        Object objT;
        Object obj;
        c30 c30VarB0;
        cn2 cn2Var;
        hc2 hc2Var;
        long j;
        b30 b30VarO0;
        boolean z6;
        boolean z7;
        long j2;
        boolean zG;
        Object objT2;
        boolean z8;
        Object objT3;
        et5Var.getClass();
        uu5Var.k0(3063593);
        int i11 = i2 | (uu5Var.h(z) ? 4 : 2) | (uu5Var.i(et5Var) ? 32 : 16) | 28032;
        if ((i3 & 32) == 0) {
            i4 = i;
            int i12 = uu5Var.e(i4) ? 131072 : 65536;
            i5 = i11 | i12;
            i6 = 524288 | i5;
            i7 = i3 & 128;
            if (i7 != 0) {
                if ((i2 & 12582912) == 0) {
                    s1bVar2 = s1bVar;
                    if (uu5Var.g(s1bVar2)) {
                        i8 = 8388608;
                    } else {
                        i8 = 4194304;
                    }
                    i6 |= i8;
                }
                if ((38347923 & i6) != 38347922) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (uu5Var.Y(i6 & 1, z3)) {
                    uu5Var.d0();
                    if ((i2 & 1) != 0 || uu5Var.D()) {
                        if ((i3 & 32) != 0) {
                            i6 &= -458753;
                            i4 = 0;
                        }
                        jhdVar3 = khd.a;
                        int i13 = i6 & (-3670017);
                        pr9 pr9Var = pr9.q;
                        if (i7 != 0) {
                            s1bVar2 = new s1b(14.0f, 8.0f, 14.0f, 8.0f);
                        }
                        i10 = i13;
                        z5 = true;
                        s1bVar4 = s1bVar2;
                        sr9Var3 = pr9Var;
                    } else {
                        uu5Var.b0();
                        if ((i3 & 32) != 0) {
                            i6 &= -458753;
                        }
                        z5 = z2;
                        jhdVar3 = jhdVar;
                        i10 = i6 & (-3670017);
                        s1bVar4 = s1bVar2;
                        sr9Var3 = sr9Var;
                    }
                    uu5Var.s();
                    objT = uu5Var.T();
                    obj = a13.a;
                    if (objT == obj) {
                        objT = tb2.h(uu5Var);
                    }
                    c3a c3aVar = (c3a) objT;
                    c30VarB0 = qgl.b0(c3aVar, 0.96f, uu5Var, 54, 0);
                    cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
                    hc2Var = (hc2) uu5Var.k(p6h.g);
                    if (z) {
                        j = hc2Var.j;
                    } else {
                        j = 0;
                    }
                    if (g06.f(uu5Var)) {
                        b30VarO0 = ayc.d0();
                        z6 = false;
                    } else {
                        b30VarO0 = ayc.o0(150, 0, null, 6);
                        z6 = false;
                    }
                    jhd jhdVar4 = jhdVar3;
                    z7 = z6;
                    long j3 = j;
                    int i14 = i4;
                    s1b s1bVar5 = s1bVar4;
                    zz zzVarA = lsf.a(j3, b30VarO0, "pill-tint", uu5Var, 384, 8);
                    if (z) {
                        j2 = hc2Var.k;
                    } else {
                        j2 = cn2Var.q;
                    }
                    zG = uu5Var.g(c30VarB0);
                    objT2 = uu5Var.T();
                    if (zG || objT2 == obj) {
                        objT2 = new ow6(z5, c30VarB0);
                        uu5Var.t0(objT2);
                    }
                    s1bVar3 = s1bVar5;
                    sr9 sr9VarP = ayc.p(ick.Z(sr9Var3, (gt5) objT2), c3aVar, null, z5, null, new hgd(i14), et5Var, 8);
                    if ((i10 & 14) == 4) {
                        z8 = true;
                    } else {
                        z8 = z7;
                    }
                    objT3 = uu5Var.T();
                    if (z8 || objT3 == obj) {
                        objT3 = new q21((byte) 18, z);
                        uu5Var.t0(objT3);
                    }
                    sr9 sr9VarB = a8e.b(sr9VarP, z7, (gt5) objT3);
                    yk6 yk6Var = x57.a;
                    sr9 sr9VarG = dtk.g(sr9VarB.K(lm9.q), jhdVar4);
                    long j4 = cn2Var.G;
                    dl6 dl6Var = qt.e;
                    sr9 sr9VarW = v76.w(v76.w(sr9VarG, j4, dl6Var), ((wl2) zzVarA.getValue()).a, dl6Var);
                    ll1 ll1VarC = h8e.c(1.0f, cn2Var.B);
                    sr9 sr9VarE0 = leg.E0(ttf.j(ual.e(sr9VarW, ll1VarC.a, ll1VarC.b, jhdVar4), 38.0f, 0.0f, 2), s1bVar3);
                    wa9 wa9VarC = tn1.c(xe8.y, z7);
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
                    tl8.P(akd.y, uu5Var, wa9VarC);
                    tl8.P(akd.x, uu5Var, scbVarM);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF0);
                    cz2Var2 = cz2Var;
                    ick.c(lra.j(j2, a73.a), cz2Var2, uu5Var, 56);
                    uu5Var.r(true);
                    sr9Var2 = sr9Var3;
                    jhdVar2 = jhdVar4;
                    i9 = i14;
                    z4 = z5;
                } else {
                    cz2Var2 = cz2Var;
                    uu5Var.b0();
                    sr9Var2 = sr9Var;
                    z4 = z2;
                    jhdVar2 = jhdVar;
                    s1bVar3 = s1bVar2;
                    i9 = i4;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: lne
                        @Override // defpackage.ut5
                        public final Object p(Object obj2, Object obj3) {
                            ((Integer) obj3).getClass();
                            h7e.g(z, et5Var, sr9Var2, z4, i9, jhdVar2, s1bVar3, cz2Var2, (uu5) obj2, nal.K(i2 | 1), i3);
                            return woi.a;
                        }
                    };
                }
            }
            i6 = 13107200 | i5;
            s1bVar2 = s1bVar;
            if ((38347923 & i6) != 38347922) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (uu5Var.Y(i6 & 1, z3)) {
                uu5Var.d0();
                if ((i2 & 1) != 0) {
                    if ((i3 & 32) != 0) {
                        i6 &= -458753;
                        i4 = 0;
                    }
                    jhdVar3 = khd.a;
                    int i15 = i6 & (-3670017);
                    pr9 pr9Var2 = pr9.q;
                    if (i7 != 0) {
                        s1bVar2 = new s1b(14.0f, 8.0f, 14.0f, 8.0f);
                    }
                    i10 = i15;
                    z5 = true;
                    s1bVar4 = s1bVar2;
                    sr9Var3 = pr9Var2;
                } else {
                    if ((i3 & 32) != 0) {
                        i6 &= -458753;
                        i4 = 0;
                    }
                    jhdVar3 = khd.a;
                    int i16 = i6 & (-3670017);
                    pr9 pr9Var3 = pr9.q;
                    if (i7 != 0) {
                        s1bVar2 = new s1b(14.0f, 8.0f, 14.0f, 8.0f);
                    }
                    i10 = i16;
                    z5 = true;
                    s1bVar4 = s1bVar2;
                    sr9Var3 = pr9Var3;
                }
                uu5Var.s();
                objT = uu5Var.T();
                obj = a13.a;
                if (objT == obj) {
                    objT = tb2.h(uu5Var);
                }
                c3a c3aVar2 = (c3a) objT;
                c30VarB0 = qgl.b0(c3aVar2, 0.96f, uu5Var, 54, 0);
                cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
                hc2Var = (hc2) uu5Var.k(p6h.g);
                if (z) {
                    j = hc2Var.j;
                } else {
                    j = 0;
                }
                if (g06.f(uu5Var)) {
                    b30VarO0 = ayc.d0();
                    z6 = false;
                } else {
                    b30VarO0 = ayc.o0(150, 0, null, 6);
                    z6 = false;
                }
                jhd jhdVar5 = jhdVar3;
                z7 = z6;
                long j5 = j;
                int i17 = i4;
                s1b s1bVar6 = s1bVar4;
                zz zzVarA2 = lsf.a(j5, b30VarO0, "pill-tint", uu5Var, 384, 8);
                if (z) {
                    j2 = hc2Var.k;
                } else {
                    j2 = cn2Var.q;
                }
                zG = uu5Var.g(c30VarB0);
                objT2 = uu5Var.T();
                if (zG) {
                    objT2 = new ow6(z5, c30VarB0);
                    uu5Var.t0(objT2);
                } else {
                    objT2 = new ow6(z5, c30VarB0);
                    uu5Var.t0(objT2);
                }
                s1bVar3 = s1bVar6;
                sr9 sr9VarP2 = ayc.p(ick.Z(sr9Var3, (gt5) objT2), c3aVar2, null, z5, null, new hgd(i17), et5Var, 8);
                if ((i10 & 14) == 4) {
                    z8 = true;
                } else {
                    z8 = z7;
                }
                objT3 = uu5Var.T();
                if (z8) {
                    objT3 = new q21((byte) 18, z);
                    uu5Var.t0(objT3);
                } else {
                    objT3 = new q21((byte) 18, z);
                    uu5Var.t0(objT3);
                }
                sr9 sr9VarB2 = a8e.b(sr9VarP2, z7, (gt5) objT3);
                yk6 yk6Var2 = x57.a;
                sr9 sr9VarG2 = dtk.g(sr9VarB2.K(lm9.q), jhdVar5);
                long j6 = cn2Var.G;
                dl6 dl6Var2 = qt.e;
                sr9 sr9VarW2 = v76.w(v76.w(sr9VarG2, j6, dl6Var2), ((wl2) zzVarA2.getValue()).a, dl6Var2);
                ll1 ll1VarC2 = h8e.c(1.0f, cn2Var.B);
                sr9 sr9VarE1 = leg.E0(ttf.j(ual.e(sr9VarW2, ll1VarC2.a, ll1VarC2.b, jhdVar5), 38.0f, 0.0f, 2), s1bVar3);
                wa9 wa9VarC2 = tn1.c(xe8.y, z7);
                int iHashCode2 = Long.hashCode(uu5Var.U);
                scb scbVarM2 = uu5Var.m();
                sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarE1);
                u03.d.getClass();
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(ci7.l0);
                } else {
                    uu5Var.w0();
                }
                tl8.P(akd.y, uu5Var, wa9VarC2);
                tl8.P(akd.x, uu5Var, scbVarM2);
                tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode2));
                tl8.K(uu5Var);
                tl8.P(akd.w, uu5Var, sr9VarF1);
                cz2Var2 = cz2Var;
                ick.c(lra.j(j2, a73.a), cz2Var2, uu5Var, 56);
                uu5Var.r(true);
                sr9Var2 = sr9Var3;
                jhdVar2 = jhdVar5;
                i9 = i17;
                z4 = z5;
            } else {
                cz2Var2 = cz2Var;
                uu5Var.b0();
                sr9Var2 = sr9Var;
                z4 = z2;
                jhdVar2 = jhdVar;
                s1bVar3 = s1bVar2;
                i9 = i4;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: lne
                    @Override // defpackage.ut5
                    public final Object p(Object obj2, Object obj3) {
                        ((Integer) obj3).getClass();
                        h7e.g(z, et5Var, sr9Var2, z4, i9, jhdVar2, s1bVar3, cz2Var2, (uu5) obj2, nal.K(i2 | 1), i3);
                        return woi.a;
                    }
                };
            }
        }
        i4 = i;
        i5 = i11 | i12;
        i6 = 524288 | i5;
        i7 = i3 & 128;
        if (i7 != 0) {
            if ((i2 & 12582912) == 0) {
                s1bVar2 = s1bVar;
                if (uu5Var.g(s1bVar2)) {
                    i8 = 8388608;
                } else {
                    i8 = 4194304;
                }
                i6 |= i8;
            }
            if ((38347923 & i6) != 38347922) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (uu5Var.Y(i6 & 1, z3)) {
                uu5Var.d0();
                if ((i2 & 1) != 0) {
                    if ((i3 & 32) != 0) {
                        i6 &= -458753;
                        i4 = 0;
                    }
                    jhdVar3 = khd.a;
                    int i18 = i6 & (-3670017);
                    pr9 pr9Var4 = pr9.q;
                    if (i7 != 0) {
                        s1bVar2 = new s1b(14.0f, 8.0f, 14.0f, 8.0f);
                    }
                    i10 = i18;
                    z5 = true;
                    s1bVar4 = s1bVar2;
                    sr9Var3 = pr9Var4;
                } else {
                    if ((i3 & 32) != 0) {
                        i6 &= -458753;
                        i4 = 0;
                    }
                    jhdVar3 = khd.a;
                    int i19 = i6 & (-3670017);
                    pr9 pr9Var5 = pr9.q;
                    if (i7 != 0) {
                        s1bVar2 = new s1b(14.0f, 8.0f, 14.0f, 8.0f);
                    }
                    i10 = i19;
                    z5 = true;
                    s1bVar4 = s1bVar2;
                    sr9Var3 = pr9Var5;
                }
                uu5Var.s();
                objT = uu5Var.T();
                obj = a13.a;
                if (objT == obj) {
                    objT = tb2.h(uu5Var);
                }
                c3a c3aVar3 = (c3a) objT;
                c30VarB0 = qgl.b0(c3aVar3, 0.96f, uu5Var, 54, 0);
                cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
                hc2Var = (hc2) uu5Var.k(p6h.g);
                if (z) {
                    j = hc2Var.j;
                } else {
                    j = 0;
                }
                if (g06.f(uu5Var)) {
                    b30VarO0 = ayc.d0();
                    z6 = false;
                } else {
                    b30VarO0 = ayc.o0(150, 0, null, 6);
                    z6 = false;
                }
                jhd jhdVar6 = jhdVar3;
                z7 = z6;
                long j7 = j;
                int i110 = i4;
                s1b s1bVar7 = s1bVar4;
                zz zzVarA3 = lsf.a(j7, b30VarO0, "pill-tint", uu5Var, 384, 8);
                if (z) {
                    j2 = hc2Var.k;
                } else {
                    j2 = cn2Var.q;
                }
                zG = uu5Var.g(c30VarB0);
                objT2 = uu5Var.T();
                if (zG) {
                    objT2 = new ow6(z5, c30VarB0);
                    uu5Var.t0(objT2);
                } else {
                    objT2 = new ow6(z5, c30VarB0);
                    uu5Var.t0(objT2);
                }
                s1bVar3 = s1bVar7;
                sr9 sr9VarP3 = ayc.p(ick.Z(sr9Var3, (gt5) objT2), c3aVar3, null, z5, null, new hgd(i110), et5Var, 8);
                if ((i10 & 14) == 4) {
                    z8 = true;
                } else {
                    z8 = z7;
                }
                objT3 = uu5Var.T();
                if (z8) {
                    objT3 = new q21((byte) 18, z);
                    uu5Var.t0(objT3);
                } else {
                    objT3 = new q21((byte) 18, z);
                    uu5Var.t0(objT3);
                }
                sr9 sr9VarB3 = a8e.b(sr9VarP3, z7, (gt5) objT3);
                yk6 yk6Var3 = x57.a;
                sr9 sr9VarG3 = dtk.g(sr9VarB3.K(lm9.q), jhdVar6);
                long j8 = cn2Var.G;
                dl6 dl6Var3 = qt.e;
                sr9 sr9VarW3 = v76.w(v76.w(sr9VarG3, j8, dl6Var3), ((wl2) zzVarA3.getValue()).a, dl6Var3);
                ll1 ll1VarC3 = h8e.c(1.0f, cn2Var.B);
                sr9 sr9VarE2 = leg.E0(ttf.j(ual.e(sr9VarW3, ll1VarC3.a, ll1VarC3.b, jhdVar6), 38.0f, 0.0f, 2), s1bVar3);
                wa9 wa9VarC3 = tn1.c(xe8.y, z7);
                int iHashCode3 = Long.hashCode(uu5Var.U);
                scb scbVarM3 = uu5Var.m();
                sr9 sr9VarF2 = v7h.f0(uu5Var, sr9VarE2);
                u03.d.getClass();
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(ci7.l0);
                } else {
                    uu5Var.w0();
                }
                tl8.P(akd.y, uu5Var, wa9VarC3);
                tl8.P(akd.x, uu5Var, scbVarM3);
                tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode3));
                tl8.K(uu5Var);
                tl8.P(akd.w, uu5Var, sr9VarF2);
                cz2Var2 = cz2Var;
                ick.c(lra.j(j2, a73.a), cz2Var2, uu5Var, 56);
                uu5Var.r(true);
                sr9Var2 = sr9Var3;
                jhdVar2 = jhdVar6;
                i9 = i110;
                z4 = z5;
            } else {
                cz2Var2 = cz2Var;
                uu5Var.b0();
                sr9Var2 = sr9Var;
                z4 = z2;
                jhdVar2 = jhdVar;
                s1bVar3 = s1bVar2;
                i9 = i4;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: lne
                    @Override // defpackage.ut5
                    public final Object p(Object obj2, Object obj3) {
                        ((Integer) obj3).getClass();
                        h7e.g(z, et5Var, sr9Var2, z4, i9, jhdVar2, s1bVar3, cz2Var2, (uu5) obj2, nal.K(i2 | 1), i3);
                        return woi.a;
                    }
                };
            }
        }
        i6 = 13107200 | i5;
        s1bVar2 = s1bVar;
        if ((38347923 & i6) != 38347922) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (uu5Var.Y(i6 & 1, z3)) {
            uu5Var.d0();
            if ((i2 & 1) != 0) {
                if ((i3 & 32) != 0) {
                    i6 &= -458753;
                    i4 = 0;
                }
                jhdVar3 = khd.a;
                int i111 = i6 & (-3670017);
                pr9 pr9Var6 = pr9.q;
                if (i7 != 0) {
                    s1bVar2 = new s1b(14.0f, 8.0f, 14.0f, 8.0f);
                }
                i10 = i111;
                z5 = true;
                s1bVar4 = s1bVar2;
                sr9Var3 = pr9Var6;
            } else {
                if ((i3 & 32) != 0) {
                    i6 &= -458753;
                    i4 = 0;
                }
                jhdVar3 = khd.a;
                int i112 = i6 & (-3670017);
                pr9 pr9Var7 = pr9.q;
                if (i7 != 0) {
                    s1bVar2 = new s1b(14.0f, 8.0f, 14.0f, 8.0f);
                }
                i10 = i112;
                z5 = true;
                s1bVar4 = s1bVar2;
                sr9Var3 = pr9Var7;
            }
            uu5Var.s();
            objT = uu5Var.T();
            obj = a13.a;
            if (objT == obj) {
                objT = tb2.h(uu5Var);
            }
            c3a c3aVar4 = (c3a) objT;
            c30VarB0 = qgl.b0(c3aVar4, 0.96f, uu5Var, 54, 0);
            cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
            hc2Var = (hc2) uu5Var.k(p6h.g);
            if (z) {
                j = hc2Var.j;
            } else {
                j = 0;
            }
            if (g06.f(uu5Var)) {
                b30VarO0 = ayc.d0();
                z6 = false;
            } else {
                b30VarO0 = ayc.o0(150, 0, null, 6);
                z6 = false;
            }
            jhd jhdVar7 = jhdVar3;
            z7 = z6;
            long j9 = j;
            int i113 = i4;
            s1b s1bVar8 = s1bVar4;
            zz zzVarA4 = lsf.a(j9, b30VarO0, "pill-tint", uu5Var, 384, 8);
            if (z) {
                j2 = hc2Var.k;
            } else {
                j2 = cn2Var.q;
            }
            zG = uu5Var.g(c30VarB0);
            objT2 = uu5Var.T();
            if (zG) {
                objT2 = new ow6(z5, c30VarB0);
                uu5Var.t0(objT2);
            } else {
                objT2 = new ow6(z5, c30VarB0);
                uu5Var.t0(objT2);
            }
            s1bVar3 = s1bVar8;
            sr9 sr9VarP4 = ayc.p(ick.Z(sr9Var3, (gt5) objT2), c3aVar4, null, z5, null, new hgd(i113), et5Var, 8);
            if ((i10 & 14) == 4) {
                z8 = true;
            } else {
                z8 = z7;
            }
            objT3 = uu5Var.T();
            if (z8) {
                objT3 = new q21((byte) 18, z);
                uu5Var.t0(objT3);
            } else {
                objT3 = new q21((byte) 18, z);
                uu5Var.t0(objT3);
            }
            sr9 sr9VarB4 = a8e.b(sr9VarP4, z7, (gt5) objT3);
            yk6 yk6Var4 = x57.a;
            sr9 sr9VarG4 = dtk.g(sr9VarB4.K(lm9.q), jhdVar7);
            long j10 = cn2Var.G;
            dl6 dl6Var4 = qt.e;
            sr9 sr9VarW4 = v76.w(v76.w(sr9VarG4, j10, dl6Var4), ((wl2) zzVarA4.getValue()).a, dl6Var4);
            ll1 ll1VarC4 = h8e.c(1.0f, cn2Var.B);
            sr9 sr9VarE3 = leg.E0(ttf.j(ual.e(sr9VarW4, ll1VarC4.a, ll1VarC4.b, jhdVar7), 38.0f, 0.0f, 2), s1bVar3);
            wa9 wa9VarC4 = tn1.c(xe8.y, z7);
            int iHashCode4 = Long.hashCode(uu5Var.U);
            scb scbVarM4 = uu5Var.m();
            sr9 sr9VarF3 = v7h.f0(uu5Var, sr9VarE3);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, wa9VarC4);
            tl8.P(akd.x, uu5Var, scbVarM4);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode4));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF3);
            cz2Var2 = cz2Var;
            ick.c(lra.j(j2, a73.a), cz2Var2, uu5Var, 56);
            uu5Var.r(true);
            sr9Var2 = sr9Var3;
            jhdVar2 = jhdVar7;
            i9 = i113;
            z4 = z5;
        } else {
            cz2Var2 = cz2Var;
            uu5Var.b0();
            sr9Var2 = sr9Var;
            z4 = z2;
            jhdVar2 = jhdVar;
            s1bVar3 = s1bVar2;
            i9 = i4;
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: lne
                @Override // defpackage.ut5
                public final Object p(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    h7e.g(z, et5Var, sr9Var2, z4, i9, jhdVar2, s1bVar3, cz2Var2, (uu5) obj2, nal.K(i2 | 1), i3);
                    return woi.a;
                }
            };
        }
    }

    public static final ybh g0(List list, ech echVar, xch xchVar, Set set, Set set2, long j) {
        list.getClass();
        echVar.getClass();
        xchVar.getClass();
        LinkedHashMap linkedHashMap = xchVar.d;
        set.getClass();
        set2.getClass();
        long j2 = xchVar.c;
        Object obj = null;
        if (j2 == 0) {
            return null;
        }
        long j3 = j - j2;
        if (j3 < 86400000 || j - xchVar.b < 86400000) {
            return null;
        }
        long j4 = j3 / 86400000;
        for (Object obj2 : list) {
            ybh ybhVar = (ybh) obj2;
            ech echVar2 = ybhVar.b;
            g85 g85Var = ybhVar.a;
            if (echVar2 == echVar && set.contains(g85Var) && set2.contains(ybhVar.c) && !xchVar.a.contains(g85Var.name())) {
                Integer num = (Integer) linkedHashMap.get("shown_" + g85Var.name());
                if ((num != null ? num.intValue() : 0) < 2) {
                    Integer num2 = (Integer) linkedHashMap.get("visits_" + echVar.name());
                    if ((num2 != null ? num2.intValue() : 0) >= ybhVar.d && j4 >= ybhVar.e) {
                        obj = obj2;
                        break;
                    }
                } else {
                    continue;
                }
            }
        }
        return (ybh) obj;
    }

    /*  JADX ERROR: StackOverflowError in pass: SimplifyVisitor
        java.lang.StackOverflowError
        	at jadx.core.dex.nodes.InsnNode.getRegisterArgs(InsnNode.java:200)
        	at jadx.core.dex.nodes.InsnNode.getRegisterArgs(InsnNode.java:203)
        	at jadx.core.dex.regions.conditions.IfCondition.getRegisterArgs(IfCondition.java:259)
        	at jadx.core.dex.instructions.mods.TernaryInsn.getRegisterArgs(TernaryInsn.java:59)
        	at jadx.core.dex.nodes.InsnNode.getRegisterArgs(InsnNode.java:203)
        	at jadx.core.dex.regions.conditions.IfCondition.getRegisterArgs(IfCondition.java:259)
        	at jadx.core.dex.regions.conditions.IfCondition.getRegisterArgs(IfCondition.java:262)
        	at jadx.core.dex.instructions.mods.TernaryInsn.rebindArgs(TernaryInsn.java:97)
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:517)
        	at jadx.core.dex.instructions.mods.TernaryInsn.rebindArgs(TernaryInsn.java:100)
        */
    public static final void h(defpackage.rke r54, defpackage.fz1 r55, defpackage.d17 r56, int r57, boolean r58, defpackage.uu5 r59, int r60) {
        /*
            Method dump skipped, instruction units count: 1006
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h7e.h(rke, fz1, d17, int, boolean, uu5, int):void");
    }

    public static final t5h h0(uu5 uu5Var) {
        return t5h.a(((pl8) uu5Var.k(sl8.a)).b.m, 0L, qt.D(14), null, null, 0L, null, 0L, null, null, 0, 16777213);
    }

    /* JADX WARN: Code duplicated, block: B:248:0x04be  */
    /* JADX WARN: Code duplicated, block: B:251:0x04f7  */
    /* JADX WARN: Code duplicated, block: B:252:0x04fb  */
    public static final void i(final ut5 ut5Var, CharSequence charSequence, final cz2 cz2Var, cz2 cz2Var2, final cz2 cz2Var3, final cz2 cz2Var4, final cz2 cz2Var5, final cz2 cz2Var6, final boolean z, final z1h z1hVar, w1h w1hVar, final w1h w1hVar2, final w1h w1hVar3, final cz2 cz2Var7, cz2 cz2Var8, final s1b s1bVar, uu5 uu5Var, final int i, final int i2) {
        int i3;
        int i4;
        w1h w1hVar4;
        ut5 ut5Var2;
        CharSequence charSequence2;
        cz2 cz2Var9;
        w1h w1hVar5;
        cz2 cz2Var10;
        uu5 uu5Var2;
        Object l2hVar;
        uu5 uu5Var3;
        rg1 rg1Var;
        boolean z2;
        eh7 eh7Var;
        rg1 rg1Var2;
        za7 za7Var;
        cz2 cz2Var11;
        boolean z3;
        boolean z4;
        Object objT;
        boolean zI;
        rg1 rg1Var3 = xe8.y;
        rg1 rg1Var4 = xe8.u;
        uu5Var.k0(908032139);
        int i5 = i & 6;
        pr9 pr9Var = pr9.q;
        if (i5 == 0) {
            i3 = i | (uu5Var.g(pr9Var) ? 4 : 2);
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= uu5Var.i(ut5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= (i & 512) == 0 ? uu5Var.g(charSequence) : uu5Var.i(charSequence) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= uu5Var.i(cz2Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= uu5Var.i(cz2Var2) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i3 |= uu5Var.i(cz2Var3) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i3 |= uu5Var.i(cz2Var4) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= uu5Var.i(cz2Var5) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= uu5Var.i(cz2Var6) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= uu5Var.h(z) ? 536870912 : 268435456;
        }
        int i6 = i3;
        if ((i2 & 6) == 0) {
            i4 = i2 | ((i2 & 8) == 0 ? uu5Var.g(z1hVar) : uu5Var.i(z1hVar) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= (i2 & 64) == 0 ? uu5Var.g(w1hVar) : uu5Var.i(w1hVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= (i2 & 512) == 0 ? uu5Var.g(w1hVar2) : uu5Var.i(w1hVar2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            if ((i2 & 4096) == 0) {
                w1hVar4 = w1hVar3;
                zI = uu5Var.g(w1hVar4);
            } else {
                w1hVar4 = w1hVar3;
                zI = uu5Var.i(w1hVar4);
            }
            i4 |= zI ? 2048 : 1024;
        } else {
            w1hVar4 = w1hVar3;
        }
        if ((i2 & 24576) == 0) {
            cz2 cz2Var12 = cz2Var7;
            i4 |= uu5Var.i(cz2Var12) ? 16384 : 8192;
            ut5Var2 = cz2Var12;
        } else {
            ut5Var2 = cz2Var7;
        }
        if ((i2 & 196608) == 0) {
            i4 |= uu5Var.i(cz2Var8) ? 131072 : 65536;
        }
        if ((i2 & 1572864) == 0) {
            i4 |= uu5Var.g(s1bVar) ? 1048576 : 524288;
        }
        int i7 = i4;
        if (uu5Var.Y(i6 & 1, ((i6 & 306783379) == 306783378 && (599187 & i7) == 599186) ? false : true)) {
            float fB0 = b0(uu5Var);
            int i8 = i7 & 112;
            boolean zD = ((i6 & 1879048192) == 536870912) | ((i7 & 14) == 4 || ((i7 & 8) != 0 && uu5Var.g(z1hVar))) | (i8 == 32 || ((i7 & 64) != 0 && uu5Var.g(w1hVar))) | ((i7 & 896) == 256 || ((i7 & 512) != 0 && uu5Var.g(w1hVar2))) | ((i7 & 7168) == 2048 || ((i7 & 4096) != 0 && uu5Var.g(w1hVar4))) | ((3670016 & i7) == 1048576) | uu5Var.d(fB0);
            Object objT2 = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (zD || objT2 == jy1Var) {
                uu5 uu5Var4 = uu5Var;
                l2hVar = new l2h(z, z1hVar, w1hVar, w1hVar2, w1hVar4, s1bVar, fB0);
                uu5Var4.t0(l2hVar);
                uu5Var3 = uu5Var4;
            } else {
                l2hVar = objT2;
                uu5Var3 = uu5Var;
            }
            l2h l2hVar2 = (l2h) l2hVar;
            eh7 eh7Var2 = (eh7) uu5Var3.k(x13.j);
            int iHashCode = Long.hashCode(uu5Var3.U);
            scb scbVarM = uu5Var3.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var3, pr9Var);
            u03.d.getClass();
            uu5Var3.m0();
            boolean z5 = uu5Var3.T;
            za7 za7Var2 = ci7.l0;
            if (z5) {
                uu5Var3.l(za7Var2);
            } else {
                uu5Var3.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var3, l2hVar2);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var3, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var3, numValueOf);
            tl8.K(uu5Var3);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var3, sr9VarF0);
            ut5Var2.p(uu5Var3, Integer.valueOf((i7 >> 12) & 14));
            lm9 lm9Var = lm9.q;
            if (cz2Var3 != null) {
                uu5Var3.i0(-556998400);
                sr9 sr9VarM = f81.m(pr9Var, "Leading");
                yk6 yk6Var = x57.a;
                sr9 sr9VarK = sr9VarM.K(lm9Var);
                rg1Var = rg1Var3;
                wa9 wa9VarC = tn1.c(rg1Var, false);
                int iHashCode2 = Long.hashCode(uu5Var3.U);
                scb scbVarM2 = uu5Var3.m();
                sr9 sr9VarF1 = v7h.f0(uu5Var3, sr9VarK);
                uu5Var3.m0();
                eh7Var = eh7Var2;
                if (uu5Var3.T) {
                    uu5Var3.l(za7Var2);
                } else {
                    uu5Var3.w0();
                }
                tl8.P(e00Var, uu5Var3, wa9VarC);
                tl8.P(e00Var2, uu5Var3, scbVarM2);
                tb2.x(iHashCode2, uu5Var3, e00Var3, uu5Var3);
                tl8.P(e00Var4, uu5Var3, sr9VarF1);
                z2 = false;
                bjb.v((i6 >> 15) & 14, cz2Var3, uu5Var3, true, false);
            } else {
                rg1Var = rg1Var3;
                z2 = false;
                eh7Var = eh7Var2;
                uu5Var3.i0(-556752384);
                uu5Var3.r(false);
            }
            if (cz2Var4 != null) {
                uu5Var3.i0(-556709666);
                sr9 sr9VarM2 = f81.m(pr9Var, "Trailing");
                yk6 yk6Var2 = x57.a;
                sr9 sr9VarK2 = sr9VarM2.K(lm9Var);
                wa9 wa9VarC2 = tn1.c(rg1Var, z2);
                int iHashCode3 = Long.hashCode(uu5Var3.U);
                scb scbVarM3 = uu5Var3.m();
                sr9 sr9VarF2 = v7h.f0(uu5Var3, sr9VarK2);
                uu5Var3.m0();
                if (uu5Var3.T) {
                    uu5Var3.l(za7Var2);
                } else {
                    uu5Var3.w0();
                }
                tl8.P(e00Var, uu5Var3, wa9VarC2);
                tl8.P(e00Var2, uu5Var3, scbVarM3);
                tb2.x(iHashCode3, uu5Var3, e00Var3, uu5Var3);
                tl8.P(e00Var4, uu5Var3, sr9VarF2);
                bjb.v((i6 >> 18) & 14, cz2Var4, uu5Var3, true, false);
            } else {
                uu5Var3.i0(-556461728);
                uu5Var3.r(z2);
            }
            eh7 eh7Var3 = eh7Var;
            float fU = leg.U(s1bVar, eh7Var3);
            float fT = leg.T(s1bVar, eh7Var3);
            float fM0 = m0(uu5Var3);
            if (cz2Var3 != null) {
                fU -= fM0;
                if (fU < 0.0f) {
                    fU = 0.0f;
                }
            }
            float f = fU;
            if (cz2Var4 != null) {
                fT -= fM0;
                if (fT < 0.0f) {
                    fT = 0.0f;
                }
            }
            if (cz2Var5 != null) {
                uu5Var3.i0(-555685333);
                sr9 sr9VarJ0 = leg.J0(ttf.x(ttf.j(f81.m(pr9Var, "Prefix"), 24.0f, 0.0f, 2), 3), f, 0.0f, 2.0f, 0.0f, 10);
                rg1Var2 = rg1Var4;
                wa9 wa9VarC3 = tn1.c(rg1Var2, false);
                int iHashCode4 = Long.hashCode(uu5Var3.U);
                scb scbVarM4 = uu5Var3.m();
                sr9 sr9VarF3 = v7h.f0(uu5Var3, sr9VarJ0);
                uu5Var3.m0();
                if (uu5Var3.T) {
                    uu5Var3.l(za7Var2);
                } else {
                    uu5Var3.w0();
                }
                tl8.P(e00Var, uu5Var3, wa9VarC3);
                tl8.P(e00Var2, uu5Var3, scbVarM4);
                tb2.x(iHashCode4, uu5Var3, e00Var3, uu5Var3);
                tl8.P(e00Var4, uu5Var3, sr9VarF3);
                bjb.v((i6 >> 21) & 14, cz2Var5, uu5Var3, true, false);
            } else {
                rg1Var2 = rg1Var4;
                uu5Var3.i0(-555357632);
                uu5Var3.r(false);
            }
            if (cz2Var6 != null) {
                uu5Var3.i0(-555314387);
                sr9 sr9VarJ1 = leg.J0(ttf.x(ttf.j(f81.m(pr9Var, "Suffix"), 24.0f, 0.0f, 2), 3), 2.0f, 0.0f, fT, 0.0f, 10);
                wa9 wa9VarC4 = tn1.c(rg1Var2, false);
                za7Var = za7Var2;
                int iHashCode5 = Long.hashCode(uu5Var3.U);
                scb scbVarM5 = uu5Var3.m();
                sr9 sr9VarF4 = v7h.f0(uu5Var3, sr9VarJ1);
                uu5Var3.m0();
                if (uu5Var3.T) {
                    uu5Var3.l(za7Var);
                } else {
                    uu5Var3.w0();
                }
                tl8.P(e00Var, uu5Var3, wa9VarC4);
                tl8.P(e00Var2, uu5Var3, scbVarM5);
                tb2.x(iHashCode5, uu5Var3, e00Var3, uu5Var3);
                tl8.P(e00Var4, uu5Var3, sr9VarF4);
                bjb.v((i6 >> 24) & 14, cz2Var6, uu5Var3, true, false);
            } else {
                za7Var = za7Var2;
                uu5Var3.i0(-554988608);
                uu5Var3.r(false);
            }
            rg1 rg1Var5 = rg1Var2;
            sr9 sr9VarJ2 = leg.J0(pr9Var, f, 0.0f, fT, 0.0f, 10);
            if (cz2Var != null) {
                uu5Var3.i0(-554488733);
                sr9 sr9VarM3 = f81.m(pr9Var, "Label");
                if (i8 != 32) {
                    w1hVar5 = w1hVar;
                    z4 = (i7 & 64) != 0 && uu5Var3.i(w1hVar5);
                    objT = uu5Var3.T();
                    if (z4 || objT == jy1Var) {
                        objT = new p1h(w1hVar5, (byte) 1);
                        uu5Var3.t0(objT);
                    }
                    sr9 sr9VarK3 = ttf.x(qt.J(sr9VarM3, new k21((et5) objT, (byte) 13)), 3).K(sr9VarJ2);
                    wa9 wa9VarC5 = tn1.c(rg1Var5, false);
                    int iHashCode6 = Long.hashCode(uu5Var3.U);
                    scb scbVarM6 = uu5Var3.m();
                    sr9 sr9VarF5 = v7h.f0(uu5Var3, sr9VarK3);
                    uu5Var3.m0();
                    if (uu5Var3.T) {
                        uu5Var3.l(za7Var);
                    } else {
                        uu5Var3.w0();
                    }
                    tl8.P(e00Var, uu5Var3, wa9VarC5);
                    tl8.P(e00Var2, uu5Var3, scbVarM6);
                    tb2.x(iHashCode6, uu5Var3, e00Var3, uu5Var3);
                    tl8.P(e00Var4, uu5Var3, sr9VarF5);
                    bjb.v((i6 >> 9) & 14, cz2Var, uu5Var3, true, false);
                } else {
                    w1hVar5 = w1hVar;
                }
                objT = uu5Var3.T();
                if (z4) {
                    objT = new p1h(w1hVar5, (byte) 1);
                    uu5Var3.t0(objT);
                } else {
                    objT = new p1h(w1hVar5, (byte) 1);
                    uu5Var3.t0(objT);
                }
                sr9 sr9VarK4 = ttf.x(qt.J(sr9VarM3, new k21((et5) objT, (byte) 13)), 3).K(sr9VarJ2);
                wa9 wa9VarC6 = tn1.c(rg1Var5, false);
                int iHashCode7 = Long.hashCode(uu5Var3.U);
                scb scbVarM7 = uu5Var3.m();
                sr9 sr9VarF6 = v7h.f0(uu5Var3, sr9VarK4);
                uu5Var3.m0();
                if (uu5Var3.T) {
                    uu5Var3.l(za7Var);
                } else {
                    uu5Var3.w0();
                }
                tl8.P(e00Var, uu5Var3, wa9VarC6);
                tl8.P(e00Var2, uu5Var3, scbVarM7);
                tb2.x(iHashCode7, uu5Var3, e00Var3, uu5Var3);
                tl8.P(e00Var4, uu5Var3, sr9VarF6);
                bjb.v((i6 >> 9) & 14, cz2Var, uu5Var3, true, false);
            } else {
                w1hVar5 = w1hVar;
                uu5Var3.i0(-554091840);
                uu5Var3.r(false);
            }
            sr9 sr9VarJ3 = leg.J0(ttf.x(ttf.j(pr9Var, 24.0f, 0.0f, 2), 3), cz2Var5 == null ? f : 0.0f, 0.0f, cz2Var6 == null ? fT : 0.0f, 0.0f, 10);
            if (cz2Var2 != null) {
                uu5Var3.i0(-553721855);
                cz2 cz2Var13 = cz2Var2;
                cz2Var13.g(f81.m(pr9Var, "Hint").K(sr9VarJ3), uu5Var3, Integer.valueOf((i6 >> 9) & 112));
                uu5Var3.r(false);
                cz2Var11 = cz2Var13;
            } else {
                cz2Var11 = cz2Var2;
                uu5Var3.i0(-553630560);
                uu5Var3.r(false);
            }
            charSequence2 = charSequence;
            sr9 sr9VarK5 = t0(f81.m(pr9Var, "TextField"), charSequence2, (cz2Var5 == null && cz2Var6 == null) ? false : true).K(sr9VarJ3);
            wa9 wa9VarC7 = tn1.c(rg1Var5, true);
            int iHashCode8 = Long.hashCode(uu5Var3.U);
            scb scbVarM8 = uu5Var3.m();
            sr9 sr9VarF7 = v7h.f0(uu5Var3, sr9VarK5);
            uu5Var3.m0();
            if (uu5Var3.T) {
                uu5Var3.l(za7Var);
            } else {
                uu5Var3.w0();
            }
            tl8.P(e00Var, uu5Var3, wa9VarC7);
            tl8.P(e00Var2, uu5Var3, scbVarM8);
            tb2.x(iHashCode8, uu5Var3, e00Var3, uu5Var3);
            tl8.P(e00Var4, uu5Var3, sr9VarF7);
            ut5Var.p(uu5Var3, Integer.valueOf((i6 >> 3) & 14));
            uu5Var3.r(true);
            if (cz2Var8 != null) {
                uu5Var3.i0(-553246997);
                sr9 sr9VarE0 = leg.E0(ttf.x(ttf.j(f81.m(pr9Var, "Supporting"), 16.0f, 0.0f, 2), 3), new s1b(16.0f, 4.0f, 16.0f, 0.0f));
                wa9 wa9VarC8 = tn1.c(rg1Var5, false);
                int iHashCode9 = Long.hashCode(uu5Var3.U);
                scb scbVarM9 = uu5Var3.m();
                sr9 sr9VarF8 = v7h.f0(uu5Var3, sr9VarE0);
                uu5Var3.m0();
                if (uu5Var3.T) {
                    uu5Var3.l(za7Var);
                } else {
                    uu5Var3.w0();
                }
                tl8.P(e00Var, uu5Var3, wa9VarC8);
                tl8.P(e00Var2, uu5Var3, scbVarM9);
                tb2.x(iHashCode9, uu5Var3, e00Var3, uu5Var3);
                tl8.P(e00Var4, uu5Var3, sr9VarF8);
                cz2Var9 = cz2Var8;
                z3 = true;
                bjb.v((i7 >> 15) & 14, cz2Var9, uu5Var3, true, false);
            } else {
                cz2Var9 = cz2Var8;
                z3 = true;
                uu5Var3.i0(-552857792);
                uu5Var3.r(false);
            }
            uu5Var3.r(z3);
            uu5Var2 = uu5Var3;
            cz2Var10 = cz2Var11;
        } else {
            charSequence2 = charSequence;
            cz2Var9 = cz2Var8;
            uu5 uu5Var5 = uu5Var;
            w1hVar5 = w1hVar;
            cz2Var10 = cz2Var2;
            uu5Var5.b0();
            uu5Var2 = uu5Var5;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            final cz2 cz2Var14 = cz2Var9;
            final cz2 cz2Var15 = cz2Var10;
            final w1h w1hVar6 = w1hVar5;
            final CharSequence charSequence3 = charSequence2;
            f0dVarW.d = new ut5() { // from class: s1h
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(i | 1);
                    int iK2 = nal.K(i2);
                    h7e.i(ut5Var, charSequence3, cz2Var, cz2Var15, cz2Var3, cz2Var4, cz2Var5, cz2Var6, z, z1hVar, w1hVar6, w1hVar2, w1hVar3, cz2Var7, cz2Var14, s1bVar, (uu5) obj, iK, iK2);
                    return woi.a;
                }
            };
        }
    }

    public static final ArrayList i0(BufferedReader bufferedReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        try {
            for (String str : (s53) a0(bufferedReader)) {
                str.getClass();
                arrayList.add(str);
            }
            bufferedReader.close();
            return arrayList;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                nal.g(bufferedReader, th);
                throw th2;
            }
        }
    }

    public static final void j(cz2 cz2Var, cz2 cz2Var2, cz2 cz2Var3, t5h t5hVar, long j, long j2, uu5 uu5Var, int i) {
        cz2 cz2Var4;
        long j3;
        t5h t5hVar2;
        boolean z;
        boolean z2;
        long j4 = j;
        uu5Var.k0(-321841045);
        int i2 = i | (uu5Var.i(cz2Var) ? 4 : 2) | (uu5Var.i(cz2Var2) ? 32 : 16) | (uu5Var.i(cz2Var3) ? 256 : 128) | (uu5Var.g(t5hVar) ? 2048 : 1024) | (uu5Var.f(j4) ? 16384 : 8192) | (uu5Var.f(j2) ? 131072 : 65536);
        if (uu5Var.Y(i2 & 1, (74899 & i2) != 74898)) {
            float f = cz2Var3 == null ? 8.0f : 0.0f;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarJ0 = leg.J0(pr9Var, 16.0f, 0.0f, f, 0.0f, 10);
            Object objT = uu5Var.T();
            if (objT == a13.a) {
                objT = new ou((byte) 10);
                uu5Var.t0(objT);
            }
            wa9 wa9Var = (wa9) objT;
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarJ0);
            u03.d.getClass();
            uu5Var.m0();
            boolean z3 = uu5Var.T;
            za7 za7Var = ci7.l0;
            if (z3) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var, wa9Var);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var, numValueOf);
            tl8.K(uu5Var);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var, sr9VarF0);
            sr9 sr9VarH0 = leg.H0(f81.m(pr9Var, "text"), 0.0f, 6.0f, 1);
            rg1 rg1Var = xe8.u;
            wa9 wa9VarC = tn1.c(rg1Var, false);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarH0);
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
            fk2.t(i2 & 14, cz2Var, uu5Var, true);
            if (cz2Var2 != null) {
                uu5Var.i0(989211000);
                sr9 sr9VarM = f81.m(pr9Var, "action");
                wa9 wa9VarC2 = tn1.c(rg1Var, false);
                int iHashCode3 = Long.hashCode(uu5Var.U);
                scb scbVarM3 = uu5Var.m();
                sr9 sr9VarF2 = v7h.f0(uu5Var, sr9VarM);
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(za7Var);
                } else {
                    uu5Var.w0();
                }
                tl8.P(e00Var, uu5Var, wa9VarC2);
                tl8.P(e00Var2, uu5Var, scbVarM3);
                tb2.x(iHashCode3, uu5Var, e00Var3, uu5Var);
                tl8.P(e00Var4, uu5Var, sr9VarF2);
                j4 = j;
                t5hVar2 = t5hVar;
                ick.d(new ggc[]{lra.j(j4, a73.a), r4h.a.a(t5hVar2)}, cz2Var2, uu5Var, i2 & 112);
                uu5Var.r(true);
                z = false;
                uu5Var.r(false);
            } else {
                t5hVar2 = t5hVar;
                j4 = j;
                z = false;
                uu5Var.i0(989526208);
                uu5Var.r(false);
            }
            if (cz2Var3 != null) {
                uu5Var.i0(989574568);
                sr9 sr9VarM2 = f81.m(pr9Var, "dismissAction");
                wa9 wa9VarC3 = tn1.c(rg1Var, z);
                int iHashCode4 = Long.hashCode(uu5Var.U);
                scb scbVarM4 = uu5Var.m();
                sr9 sr9VarF3 = v7h.f0(uu5Var, sr9VarM2);
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(za7Var);
                } else {
                    uu5Var.w0();
                }
                tl8.P(e00Var, uu5Var, wa9VarC3);
                tl8.P(e00Var2, uu5Var, scbVarM4);
                tb2.x(iHashCode4, uu5Var, e00Var3, uu5Var);
                tl8.P(e00Var4, uu5Var, sr9VarF3);
                j3 = j2;
                cz2Var4 = cz2Var3;
                ick.c(lra.j(j3, a73.a), cz2Var4, uu5Var, 8 | ((i2 >> 3) & 112));
                z2 = true;
                uu5Var.r(true);
                uu5Var.r(false);
            } else {
                cz2Var4 = cz2Var3;
                z2 = true;
                j3 = j2;
                uu5Var.i0(989843648);
                uu5Var.r(z);
            }
            uu5Var.r(z2);
        } else {
            cz2Var4 = cz2Var3;
            j3 = j2;
            t5hVar2 = t5hVar;
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new dyf(cz2Var, cz2Var2, cz2Var4, t5hVar2, j4, j3, i);
        }
    }

    public static final ut5 j0(uu5 uu5Var) {
        gt5 gt5Var = (gt5) uu5Var.k(roc.a);
        boolean z = (((Configuration) uu5Var.k(st.a)).uiMode & 48) == 32;
        Context applicationContext = ((Context) uu5Var.k(st.b)).getApplicationContext();
        applicationContext.getClass();
        CinopsysApp cinopsysApp = (CinopsysApp) applicationContext;
        boolean zG = uu5Var.g(gt5Var) | uu5Var.h(z) | uu5Var.g(cinopsysApp);
        Object objT = uu5Var.T();
        if (zG || objT == a13.a) {
            objT = new kd0((Object) cinopsysApp, (Object) gt5Var, z, (byte) 20);
            uu5Var.t0(objT);
        }
        return (ut5) objT;
    }

    public static final void k(List list, w9h w9hVar, ut5 ut5Var, et5 et5Var, uu5 uu5Var, int i) {
        list.getClass();
        ut5Var.getClass();
        et5Var.getClass();
        uu5Var.k0(1452563228);
        int i2 = i | (uu5Var.g(list) ? 4 : 2) | (uu5Var.i(w9hVar) ? 32 : 16) | (uu5Var.i(ut5Var) ? 256 : 128) | (uu5Var.i(et5Var) ? 2048 : 1024);
        if (uu5Var.Y(i2 & 1, (i2 & 1171) != 1170)) {
            qf2.a(et5Var, null, i53.J(6, 2, null, uu5Var), 0L, null, null, null, ul8.N(-176365277, new dne(list, w9hVar, ut5Var, (byte) 8), uu5Var), uu5Var, ((i2 >> 9) & 14) | 12582912, 122);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ied((byte) 21, i, (Object) list, (Object) w9hVar, (Object) ut5Var, (Object) et5Var);
        }
    }

    public static ArrayList k0(List list, List list2) {
        mp4 mp4Var;
        obf obfVar;
        Long l;
        String string;
        String strZ;
        String strL;
        obf obfVar2;
        Long l2;
        zcf zcfVar;
        List list3;
        ibf ibfVar;
        list.getClass();
        list2.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            mp4Var = mp4.q;
            if (!zHasNext) {
                break;
            }
            cdf cdfVar = (cdf) it.next();
            fdf fdfVarF = cdfVar.f();
            List<zcf> list4 = cdfVar.n;
            if (fdfVarF != null && (obfVar2 = fdfVarF.c) != null && (l2 = obfVar2.a) != null) {
                long jLongValue = l2.longValue();
                boolean zJ0 = o7g.j0(fdfVarF.f, cdfVar.i);
                re6 re6Var = re6.q;
                if (zJ0) {
                    gu3 gu3Var = gu3.a;
                    String str = cdfVar.a;
                    if (str == null) {
                        str = (list4 == null || (zcfVar = (zcf) ql2.M0(list4)) == null || (list3 = zcfVar.b) == null || (ibfVar = (ibf) ql2.M0(list3)) == null) ? null : ibfVar.b;
                        if (str != null) {
                        }
                    }
                    String strZ2 = gu3.z(str);
                    z1d z1dVar = iaf.a;
                    arrayList.add(H(b3.l(jLongValue, "simkl_movie_", "_", strZ2), String.valueOf(jLongValue), strZ2, fdfVarF, re6Var));
                } else {
                    if (list4 == null) {
                        list4 = mp4Var;
                    }
                    for (zcf zcfVar2 : list4) {
                        List<ibf> list5 = zcfVar2.b;
                        if (list5 == null) {
                            list5 = mp4Var;
                        }
                        for (ibf ibfVar2 : list5) {
                            gu3 gu3Var2 = gu3.a;
                            String str2 = ibfVar2.b;
                            if (str2 != null) {
                                String strZ3 = gu3.z(str2);
                                z1d z1dVar2 = iaf.a;
                                int i = zcfVar2.a;
                                int i2 = ibfVar2.a;
                                StringBuilder sbP = fk2.p(i, jLongValue, "simkl_ep_", "_");
                                sbP.append("_");
                                sbP.append(i2);
                                sbP.append("_");
                                sbP.append(strZ3);
                                arrayList.add(L(sbP.toString(), jLongValue, zcfVar2.a, ibfVar2, strZ3, fdfVarF, re6Var));
                            }
                        }
                    }
                }
            }
        }
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            cdf cdfVar2 = (cdf) it2.next();
            fdf fdfVarF2 = cdfVar2.f();
            Long l3 = cdfVar2.l;
            if (fdfVarF2 != null && (obfVar = fdfVarF2.c) != null && (l = obfVar.a) != null) {
                long jLongValue2 = l.longValue();
                gu3 gu3Var3 = gu3.a;
                String str3 = cdfVar2.a;
                if (str3 != null) {
                    String strZ4 = gu3.z(str3);
                    boolean zJ1 = o7g.j0(fdfVarF2.f, cdfVar2.i);
                    re6 re6Var2 = re6.t;
                    if (zJ1) {
                        if (l3 != null) {
                            strL = iaf.k(l3.longValue());
                        } else {
                            z1d z1dVar3 = iaf.a;
                            strL = b3.l(jLongValue2, "simkl_rw_", "_", strZ4);
                        }
                        arrayList.add(H(strL, String.valueOf(jLongValue2), strZ4, fdfVarF2, re6Var2));
                    } else {
                        List list6 = cdfVar2.n;
                        if (list6 == null) {
                            list6 = mp4Var;
                        }
                        Iterator it3 = list6.iterator();
                        while (it3.hasNext()) {
                            zcf zcfVar3 = (zcf) it3.next();
                            List<ibf> list7 = zcfVar3.b;
                            int i3 = zcfVar3.a;
                            if (list7 == null) {
                                list7 = mp4Var;
                            }
                            for (ibf ibfVar3 : list7) {
                                Iterator it4 = it2;
                                Iterator it5 = it3;
                                if (l3 != null) {
                                    long jLongValue3 = l3.longValue();
                                    z1d z1dVar4 = iaf.a;
                                    string = iaf.j(i3, ibfVar3.a, jLongValue3);
                                } else {
                                    z1d z1dVar5 = iaf.a;
                                    int i4 = ibfVar3.a;
                                    StringBuilder sbP2 = fk2.p(i3, jLongValue2, "simkl_rwep_", "_");
                                    sbP2.append("_");
                                    sbP2.append(i4);
                                    sbP2.append("_");
                                    sbP2.append(strZ4);
                                    string = sbP2.toString();
                                }
                                String str4 = string;
                                String str5 = ibfVar3.b;
                                if (str5 != null) {
                                    gu3 gu3Var4 = gu3.a;
                                    strZ = gu3.z(str5);
                                } else {
                                    strZ = strZ4;
                                }
                                int i5 = i3;
                                arrayList.add(L(str4, jLongValue2, zcfVar3.a, ibfVar3, strZ, fdfVarF2, re6Var2));
                                it3 = it5;
                                i3 = i5;
                                it2 = it4;
                            }
                        }
                    }
                }
            }
            it2 = it2;
        }
        return arrayList;
    }

    public static final void l(long j, uu5 uu5Var, int i) {
        uu5Var.k0(-1613002967);
        int i2 = (uu5Var.f(j) ? 4 : 2) | i;
        if (uu5Var.Y(i2 & 1, (i2 & 3) != 2)) {
            sr9 sr9VarH = ttf.h(ttf.f(pr9.q, 1.0f), 60.0f);
            boolean z = (i2 & 14) == 4;
            Object objT = uu5Var.T();
            if (z || objT == a13.a) {
                objT = new xa(j, (byte) 25);
                uu5Var.t0(objT);
            }
            bn1.a(sr9VarH, (gt5) objT, uu5Var, 6);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new e11(j, i, (byte) 11);
        }
    }

    public static final k3b l0() {
        LocaleList locales = Resources.getSystem().getConfiguration().getLocales();
        locales.getClass();
        Locale locale = locales.isEmpty() ? Locale.ENGLISH : locales.get(0);
        String languageTag = locale.toLanguageTag();
        languageTag.getClass();
        Locale locale2 = Locale.ROOT;
        locale2.getClass();
        String lowerCase = languageTag.toLowerCase(locale2);
        lowerCase.getClass();
        String language = locale.getLanguage();
        language.getClass();
        locale2.getClass();
        String lowerCase2 = language.toLowerCase(locale2);
        lowerCase2.getClass();
        return new k3b(lowerCase, lowerCase2);
    }

    public static final void m(String str, et5 et5Var, sr9 sr9Var, wie wieVar, uu5 uu5Var, int i) {
        sr9 sr9Var2;
        int i2;
        t5h t5hVarA;
        uu5 uu5Var2 = uu5Var;
        et5Var.getClass();
        uu5Var2.k0(1588483978);
        int i3 = i | (uu5Var2.g(str) ? 4 : 2) | (uu5Var2.i(et5Var) ? 32 : 16) | 384 | (uu5Var2.g(wieVar) ? 2048 : 1024);
        if (uu5Var2.Y(i3 & 1, (i3 & 1171) != 1170)) {
            long j = ((t8g) uu5Var2.k(w8g.a)).l;
            t5h t5hVarA2 = t5h.a(((pl8) uu5Var2.k(sl8.a)).b.m, 0L, 0L, po5.z, null, 0L, null, 0L, null, null, 0, 16777211);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarH0 = leg.H0(ayc.q(ttf.j(pr9Var, 48.0f, 0.0f, 2), false, null, new hgd(6), et5Var, 11), 12.0f, 0.0f, 2);
            xhd xhdVarA = uhd.a(new ee0(4.0f, true, new ds()), xe8.E, uu5Var2, 54);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarH0);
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
            if (wieVar != null) {
                i2 = i3;
                t5hVarA = t5h.a(t5hVarA2, 0L, 0L, null, null, 0L, wieVar, 0L, null, null, 0, 16769023);
            } else {
                i2 = i3;
                t5hVarA = t5hVarA2;
            }
            r4h.b(str, null, j, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVarA, uu5Var2, i2 & 14, 0, 131066);
            jw6 jw6VarB = zr4.e;
            if (jw6VarB == null) {
                iw6 iw6Var = new iw6("Rounded.KeyboardArrowDown", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                h1g h1gVar = new h1g(-72057594037927936L);
                q6b q6bVarE = cg5.e(8.12f, 9.29f, 12.0f, 13.17f);
                q6bVarE.i(3.88f, -3.88f);
                q6bVarE.e(0.39f, -0.39f, 1.02f, -0.39f, 1.41f, 0.0f);
                q6bVarE.e(0.39f, 0.39f, 0.39f, 1.02f, 0.0f, 1.41f);
                q6bVarE.i(-4.59f, 4.59f);
                q6bVarE.e(-0.39f, 0.39f, -1.02f, 0.39f, -1.41f, 0.0f);
                q6bVarE.h(6.7f, 10.7f);
                q6bVarE.e(-0.39f, -0.39f, -0.39f, -1.02f, 0.0f, -1.41f);
                q6bVarE.e(0.39f, -0.38f, 1.03f, -0.39f, 1.42f, 0.0f);
                q6bVarE.c();
                iw6.a(iw6Var, q6bVarE.a, 0, h1gVar);
                jw6VarB = iw6Var.b();
                zr4.e = jw6VarB;
            }
            rs6.a(jw6VarB, null, ttf.p(pr9Var, 18.0f), j, uu5Var, 432, 0);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
            sr9Var2 = pr9Var;
        } else {
            uu5Var2.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ied((Object) str, et5Var, (Object) sr9Var2, (Object) wieVar, i, (byte) 20);
        }
    }

    public static final float m0(uu5 uu5Var) {
        float f = ((cf4) uu5Var.k(x57.c)).q;
        if (Float.isNaN(f)) {
            f = 0.0f;
        }
        float f2 = (f - 24.0f) / 2.0f;
        if (f2 < 0.0f) {
            return 0.0f;
        }
        return f2;
    }

    public static final void n(String str, et5 et5Var, et5 et5Var2, uu5 uu5Var, int i) {
        str.getClass();
        et5Var.getClass();
        et5Var2.getClass();
        uu5Var.k0(2092347068);
        int i2 = i | (uu5Var.g(str) ? 4 : 2) | (uu5Var.i(et5Var) ? 32 : 16) | (uu5Var.i(et5Var2) ? 256 : 128);
        byte b2 = 1;
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            qf2.a(et5Var, null, null, 0L, null, null, null, ul8.N(824971285, new u08(str, et5Var, et5Var2, b2), uu5Var), uu5Var, ((i2 >> 3) & 14) | 12582912, 126);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new v08(str, et5Var, et5Var2, i, (byte) 2);
        }
    }

    public static final qw7 n0(iwf iwfVar, boolean z, uu5 uu5Var) {
        String strL;
        String str = iwfVar.b;
        ArrayList arrayList = iwfVar.e;
        String strS0 = c6e.s0(iwfVar.d, uu5Var, 1);
        if (!z || iwfVar.c) {
            uu5Var.i0(359998993);
            uu5Var.r(false);
            strL = null;
        } else {
            strL = cg5.l(uu5Var, 1397084601, R.string.smart_list_on_device, uu5Var, false);
        }
        return new qw7(str, arrayList, false, null, strS0, null, strL, 0, null, null, 1880);
    }

    public static final void o(final fce fceVar, final Object obj, final gce gceVar, final qfe qfeVar, uu5 uu5Var, final int i) {
        final fce fceVar2;
        final Object obj2;
        final gce gceVar2;
        final qfe qfeVar2;
        String strE0;
        fceVar.getClass();
        uu5Var.k0(788856008);
        int i2 = (i & 6) == 0 ? ((i & 8) == 0 ? uu5Var.g(fceVar) : uu5Var.i(fceVar) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? uu5Var.g(obj) : uu5Var.i(obj) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.e(gceVar == null ? -1 : gceVar.ordinal()) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= (i & 4096) == 0 ? uu5Var.g(qfeVar) : uu5Var.i(qfeVar) ? 2048 : 1024;
        }
        if (uu5Var.Y(i2 & 1, (i2 & 1171) != 1170)) {
            uu5Var.d0();
            if ((i & 1) != 0 && !uu5Var.D()) {
                uu5Var.b0();
            }
            uu5Var.s();
            List list = fceVar.c;
            ArrayList arrayList = new ArrayList();
            for (Object obj3 : list) {
                if (z6e.Z((ece) obj3, qfeVar)) {
                    arrayList.add(obj3);
                }
            }
            if (arrayList.isEmpty()) {
                f0d f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    final byte b2 = 0;
                    f0dVarW.d = new ut5() { // from class: dge
                        @Override // defpackage.ut5
                        public final Object p(Object obj4, Object obj5) {
                            byte b3 = b2;
                            woi woiVar = woi.a;
                            int i3 = i;
                            switch (b3) {
                                case 0:
                                    ((Integer) obj5).getClass();
                                    int iK = nal.K(i3 | 1);
                                    h7e.o(fceVar, obj, gceVar, qfeVar, (uu5) obj4, iK);
                                    break;
                                default:
                                    ((Integer) obj5).getClass();
                                    int iK2 = nal.K(i3 | 1);
                                    h7e.o(fceVar, obj, gceVar, qfeVar, (uu5) obj4, iK2);
                                    break;
                            }
                            return woiVar;
                        }
                    };
                    return;
                }
                return;
            }
            fceVar2 = fceVar;
            obj2 = obj;
            qfeVar2 = qfeVar;
            gceVar2 = gceVar;
            gt5 gt5Var = fceVar2.b;
            String str = null;
            List list2 = gt5Var != null ? (List) gt5Var.j(qfeVar2) : null;
            if (list2 == null) {
                list2 = mp4.q;
            }
            Object[] array = list2.toArray(new Object[0]);
            Integer num = fceVar2.a;
            if (num == null) {
                uu5Var.i0(-1251272562);
                uu5Var.r(false);
            } else {
                uu5Var.i0(-1251272561);
                int iIntValue = num.intValue();
                if (array.length == 0) {
                    strE0 = cg5.l(uu5Var, 1400064039, iIntValue, uu5Var, false);
                } else {
                    uu5Var.i0(1400064819);
                    strE0 = ual.e0(iIntValue, Arrays.copyOf(array, array.length), uu5Var);
                    uu5Var.r(false);
                }
                str = strE0;
                uu5Var.r(false);
            }
            c6e.s(str, ul8.N(-938624850, new hed(arrayList, gceVar2, obj2, (byte) 5), uu5Var), uu5Var, 48);
        } else {
            fceVar2 = fceVar;
            obj2 = obj;
            gceVar2 = gceVar;
            qfeVar2 = qfeVar;
            uu5Var.b0();
        }
        f0d f0dVarW2 = uu5Var.w();
        if (f0dVarW2 != null) {
            final byte b3 = 1;
            f0dVarW2.d = new ut5() { // from class: dge
                @Override // defpackage.ut5
                public final Object p(Object obj4, Object obj5) {
                    byte b4 = b3;
                    woi woiVar = woi.a;
                    int i3 = i;
                    switch (b4) {
                        case 0:
                            ((Integer) obj5).getClass();
                            int iK = nal.K(i3 | 1);
                            h7e.o(fceVar2, obj2, gceVar2, qfeVar2, (uu5) obj4, iK);
                            break;
                        default:
                            ((Integer) obj5).getClass();
                            int iK2 = nal.K(i3 | 1);
                            h7e.o(fceVar2, obj2, gceVar2, qfeVar2, (uu5) obj4, iK2);
                            break;
                    }
                    return woiVar;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0068  */
    /* JADX WARN: Code duplicated, block: B:38:0x0097 A[PHI: r6
      0x0097: PHI (r6v3 java.lang.String) = (r6v10 java.lang.String), (r6v11 java.lang.String) binds: [B:36:0x0093, B:33:0x008d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:40:0x009a  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:58:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:66:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:73:0x0103  */
    public static final uoe o0(z7f z7fVar) {
        String strE;
        tcf tcfVar;
        String str;
        String str2;
        String str3;
        String str4;
        fbf fbfVar;
        String str5;
        String str6;
        cbf cbfVar;
        int iIntValue;
        boolean z;
        boolean z2;
        Integer num;
        z7fVar.getClass();
        if (!e77.i(z7fVar.l, "collaborator")) {
            return null;
        }
        wa7 wa7Var = z7fVar.m;
        if (wa7Var instanceof pb7) {
            String strV0 = h6e.v0(wa7Var, "id", "user_id", "simkl_id");
            String strV1 = h6e.v0(wa7Var, "name", "username", "user_name");
            tcfVar = new tcf(strV0, strV1, h6e.v0(wa7Var, "avatar", "avatar_url", "picture", "image"));
            if (strV0 == null && strV1 == null) {
                tcfVar = null;
            }
        } else if (!(wa7Var instanceof zb7) || (strE = xa7.e((zb7) wa7Var)) == null) {
            tcfVar = null;
        } else {
            if (xcg.X0(strE)) {
                strE = null;
            }
            if (strE != null) {
                tcfVar = new tcf(null, strE, null);
            } else {
                tcfVar = null;
            }
        }
        String str7 = z7fVar.f;
        boolean z3 = str7 == null || str7.equals("regular");
        String strValueOf = String.valueOf(z7fVar.a);
        String str8 = z7fVar.b;
        String str9 = str8 == null ? "" : str8;
        if (tcfVar != null) {
            str = tcfVar.a;
            if (str == null) {
                str = tcfVar.b;
            } else {
                str2 = str;
            }
            if (tcfVar != null) {
                String str10 = tcfVar.b;
                str4 = tcfVar.c;
                str3 = str10;
            } else {
                str3 = null;
                str4 = null;
            }
            fbfVar = z7fVar.d;
            if (fbfVar != null) {
                str5 = fbfVar.b;
                if (str5 == null) {
                    str5 = fbfVar.a;
                }
            } else {
                str5 = null;
            }
            if (str5 != null || xcg.X0(str5)) {
                str6 = null;
            } else {
                str6 = str5;
            }
            cbfVar = z7fVar.i;
            if (cbfVar != null || (num = cbfVar.a) == null) {
                iIntValue = 0;
            } else {
                iIntValue = num.intValue();
            }
            if (z3 || !(z7fVar.h().contains("full") || z7fVar.h().contains("add"))) {
                z = false;
            } else {
                z = true;
            }
            if (z3 || !(z7fVar.h().contains("full") || z7fVar.h().contains("delete"))) {
                z2 = false;
            } else {
                z2 = true;
            }
            return new uoe(strValueOf, str9, str2, str3, str4, str6, iIntValue, z, z2, null, z7fVar.g, z7fVar.j, 512);
        }
        str = null;
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        if (tcfVar != null) {
            String str11 = tcfVar.b;
            str4 = tcfVar.c;
            str3 = str11;
        } else {
            str3 = null;
            str4 = null;
        }
        fbfVar = z7fVar.d;
        if (fbfVar != null) {
            str5 = fbfVar.b;
            if (str5 == null) {
                str5 = fbfVar.a;
            }
        } else {
            str5 = null;
        }
        if (str5 != null) {
            str6 = null;
        } else {
            str6 = null;
        }
        cbfVar = z7fVar.i;
        if (cbfVar != null) {
            iIntValue = 0;
        } else {
            iIntValue = 0;
        }
        if (z3) {
            z = false;
        } else {
            z = false;
        }
        if (z3) {
            z2 = false;
        } else {
            z2 = false;
        }
        return new uoe(strValueOf, str9, str2, str3, str4, str6, iIntValue, z, z2, null, z7fVar.g, z7fVar.j, 512);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0082  */
    public static final void p(final List list, final Object obj, final gce gceVar, sr9 sr9Var, qfe qfeVar, final do7 do7Var, final float f, cz2 cz2Var, final cz2 cz2Var2, uu5 uu5Var, final int i, final int i2) {
        int i3;
        cz2 cz2Var3;
        final sr9 sr9Var2;
        final qfe qfeVar2;
        final cz2 cz2Var4;
        qfe qfeVar3;
        sr9 sr9Var3;
        qfe qfeVar4;
        final List list2;
        gce gceVar2;
        final int i4;
        ee0 ee0Var;
        cz2 cz2Var5;
        qfe qfeVar5;
        int i5;
        list.getClass();
        uu5Var.k0(1376593524);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? uu5Var.g(list) : uu5Var.i(list) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= (i & 64) == 0 ? uu5Var.g(obj) : uu5Var.i(obj) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= uu5Var.e(gceVar == null ? -1 : gceVar.ordinal()) ? 256 : 128;
        }
        int i6 = i3 | 3072;
        if ((i & 24576) == 0) {
            if ((i2 & 16) != 0) {
                i5 = 8192;
            } else {
                if ((32768 & i) == 0 ? uu5Var.g(qfeVar) : uu5Var.i(qfeVar)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
            }
            i6 |= i5;
        }
        if ((i & 196608) == 0) {
            i6 |= uu5Var.g(do7Var) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i6 |= uu5Var.d(f) ? 1048576 : 524288;
        }
        int i7 = i2 & 128;
        if (i7 != 0) {
            i6 |= 12582912;
            cz2Var3 = cz2Var;
        } else {
            cz2Var3 = cz2Var;
            if ((i & 12582912) == 0) {
                i6 |= uu5Var.i(cz2Var3) ? 8388608 : 4194304;
            }
        }
        if ((i & 100663296) == 0) {
            i6 |= uu5Var.i(cz2Var2) ? 67108864 : 33554432;
        }
        if (uu5Var.Y(i6 & 1, (i6 & 38347923) != 38347922)) {
            uu5Var.d0();
            if ((i & 1) == 0 || uu5Var.D()) {
                if ((i2 & 16) != 0) {
                    qfeVar3 = new qfe(false, false, "", false, false, false, false, false, false, false, false);
                    i6 &= -57345;
                } else {
                    qfeVar3 = qfeVar;
                }
                if (i7 != 0) {
                    cz2Var3 = null;
                }
                sr9Var3 = pr9.q;
                qfeVar4 = qfeVar3;
            } else {
                uu5Var.b0();
                if ((i2 & 16) != 0) {
                    i6 &= -57345;
                }
                sr9Var3 = sr9Var;
                qfeVar4 = qfeVar;
            }
            int i8 = i6;
            uu5Var.s();
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = tl8.B(null);
                uu5Var.t0(objT);
            }
            final e4a e4aVar = (e4a) objT;
            int i9 = cz2Var3 != null ? 1 : 0;
            int i10 = i8 & 14;
            boolean zE = ((i8 & 896) == 256) | (i10 == 4 || ((i8 & 8) != 0 && uu5Var.i(list))) | ((((i8 & 458752) ^ 196608) > 131072 && uu5Var.g(do7Var)) || (i8 & 196608) == 131072) | uu5Var.e(i9);
            Object objT2 = uu5Var.T();
            if (zE || objT2 == jy1Var) {
                list2 = list;
                int i11 = i9;
                gceVar2 = gceVar;
                objT2 = new hz8(gceVar2, list2, do7Var, i11, e4aVar, (ja3) null);
                uu5Var.t0(objT2);
            } else {
                list2 = list;
                gceVar2 = gceVar;
            }
            jn4.h((ut5) objT2, uu5Var, gceVar2);
            boolean zBooleanValue = ((Boolean) uu5Var.k(n86.a)).booleanValue();
            sr9 sr9VarH0 = leg.H0(ttf.d(leg.J0(sr9Var3, 0.0f, zBooleanValue ? 0.0f : 16.0f, 0.0f, 0.0f, 13), 1.0f), 16.0f, 0.0f, 2);
            s1b s1bVarM = leg.M(0.0f, zBooleanValue ? f + 16.0f + 0.0f : 0.0f, 0.0f, 0.0f, 13);
            ee0 ee0Var2 = new ee0(24.0f, true, new ds());
            boolean z = ((29360128 & r23) == 8388608) | (i10 == 4 || ((i8 & 8) != 0 && uu5Var.i(list2))) | ((r23 & 112) == 32 || ((r23 & 64) != 0 && uu5Var.i(obj))) | ((((57344 & r23) ^ 24576) > 16384 && uu5Var.i(qfeVar4)) || (r23 & 24576) == 16384) | ((234881024 & r23) == 67108864);
            Object objT3 = uu5Var.T();
            if (z || objT3 == jy1Var) {
                final cz2 cz2Var6 = cz2Var3;
                i4 = r23;
                ee0Var = ee0Var2;
                final qfe qfeVar6 = qfeVar4;
                gt5 gt5Var = new gt5() { // from class: bge
                    @Override // defpackage.gt5
                    public final Object j(Object obj2) {
                        mn7 mn7Var = (mn7) obj2;
                        mn7Var.getClass();
                        cz2 cz2Var7 = cz2Var6;
                        if (cz2Var7 != null) {
                            mn7.t0(mn7Var, "catalog_header", new cz2(774250646, true, new i20(cz2Var7, (byte) 9)), 2);
                        }
                        int i12 = 0;
                        for (Object obj3 : list2) {
                            int i13 = i12 + 1;
                            if (i12 < 0) {
                                bn1.b0();
                                throw null;
                            }
                            mn7.t0(mn7Var, bjb.C(i12, "catalog_group_"), new cz2(-1715283421, true, new pp5((fce) obj3, obj, qfeVar6, i4, e4aVar)), 2);
                            i12 = i13;
                        }
                        cz2 cz2Var8 = cz2Var2;
                        if (cz2Var8 != null) {
                            mn7.t0(mn7Var, "catalog_footer", new cz2(1064876621, true, new i20(cz2Var8, (byte) 10)), 2);
                        }
                        return woi.a;
                    }
                };
                cz2Var5 = cz2Var6;
                qfeVar5 = qfeVar6;
                uu5Var.t0(gt5Var);
                objT3 = gt5Var;
            } else {
                cz2Var5 = cz2Var3;
                i4 = r23;
                qfeVar5 = qfeVar4;
                ee0Var = ee0Var2;
            }
            gk7.b(sr9VarH0, do7Var, s1bVarM, ee0Var, null, null, false, null, null, (gt5) objT3, uu5Var, ((i4 >> 12) & 112) | 24576, 0, 1000);
            cz2Var4 = cz2Var5;
            qfeVar2 = qfeVar5;
            sr9Var2 = sr9Var3;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
            qfeVar2 = qfeVar;
            cz2Var4 = cz2Var3;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: cge
                @Override // defpackage.ut5
                public final Object p(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    h7e.p(list, obj, gceVar, sr9Var2, qfeVar2, do7Var, f, cz2Var4, cz2Var2, (uu5) obj2, nal.K(i | 1), i2);
                    return woi.a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v2, types: [dfg] */
    /* JADX WARN: Type inference failed for: r20v0, types: [dfg] */
    /* JADX WARN: Type inference failed for: r2v3, types: [dfg] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [sqb] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r8v1, types: [xbb] */
    public static final y46 p0(jtb jtbVar, List list) {
        y46 y46Var;
        efg efgVar;
        ?? sqbVar;
        uqb uqbVar;
        ftb ftbVarA;
        uqb uqbVar2;
        d1d d1dVar;
        String str = jtbVar.c;
        String str2 = jtbVar.d;
        if (dbb.l0(str2) == ntb.SUBS) {
            int i = 10;
            ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                itb itbVar = (itb) it.next();
                str.getClass();
                itbVar.getClass();
                ArrayList arrayList2 = itbVar.d.b;
                ArrayList arrayList3 = new ArrayList(rl2.t0(arrayList2, i));
                int i2 = 0;
                for (int size = arrayList2.size(); i2 < size; size = size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    gtb gtbVar = (gtb) obj;
                    gtbVar.getClass();
                    String str3 = gtbVar.d;
                    str3.getClass();
                    xbb xbbVarD0 = vbb.d0(str3);
                    Integer numValueOf = Integer.valueOf(gtbVar.f);
                    d1d[] d1dVarArrValues = d1d.values();
                    int length = d1dVarArrValues.length;
                    String str4 = str;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= length) {
                            d1dVar = null;
                            break;
                        }
                        d1dVar = d1dVarArrValues[i3];
                        int i4 = i3;
                        if (e77.i(d1dVar.a(), numValueOf)) {
                            break;
                        }
                        i3 = i4 + 1;
                    }
                    if (d1dVar == null) {
                        d1dVar = d1d.UNKNOWN;
                    }
                    d1d d1dVar2 = d1dVar;
                    Integer numValueOf2 = Integer.valueOf(gtbVar.e);
                    String str5 = gtbVar.a;
                    str5.getClass();
                    ArrayList arrayList4 = arrayList2;
                    long j = gtbVar.b;
                    String str6 = gtbVar.c;
                    str6.getClass();
                    arrayList3.add(new uqb(xbbVarD0, d1dVar2, numValueOf2, new sqb(j, str5, str6)));
                    str = str4;
                    arrayList2 = arrayList4;
                }
                String str7 = str;
                String str8 = itbVar.a;
                str8.getClass();
                String str9 = itbVar.b;
                ArrayList arrayList5 = itbVar.e;
                String str10 = itbVar.c;
                str10.getClass();
                wpc wpcVar = itbVar.f;
                str = str7;
                arrayList.add(new z46(str, str8, str9, arrayList3, arrayList5, jtbVar, str10, null, wpcVar != null ? new e46(wpcVar.t, wpcVar.u) : null));
                i = 10;
            }
            y46Var = null;
            efgVar = new efg(arrayList);
        } else {
            y46Var = null;
            efgVar = null;
        }
        ?? B = efgVar != null ? efgVar.b() : y46Var;
        Object obj2 = (B == 0 || (uqbVar2 = (uqb) ql2.T0(B.d())) == null) ? y46Var : uqbVar2.v;
        if (dbb.l0(str2) != ntb.INAPP || (ftbVarA = jtbVar.a()) == null) {
            sqbVar = y46Var;
        } else {
            String str11 = ftbVarA.a;
            str11.getClass();
            long j2 = ftbVarA.b;
            String str12 = ftbVarA.c;
            str12.getClass();
            sqbVar = new sqb(j2, str11, str12);
        }
        if (sqbVar == 0) {
            if (obj2 == null) {
                return y46Var;
            }
            sqbVar = obj2;
        }
        ?? r2 = B;
        str.getClass();
        Object id = r2 != 0 ? r2.getId() : y46Var;
        ntb ntbVarL0 = dbb.l0(str2);
        ?? r3 = id;
        String str13 = jtbVar.f;
        str13.getClass();
        String str14 = jtbVar.e;
        str14.getClass();
        String str15 = jtbVar.g;
        str15.getClass();
        return new y46(str, r3, ntbVarL0, sqbVar, str13, str14, str15, (r2 == 0 || (uqbVar = (uqb) ql2.T0(r2.d())) == null) ? y46Var : uqbVar.q, efgVar, efgVar != null ? efgVar.d() : y46Var, jtbVar, null);
    }

    public static final void q(String str, gt5 gt5Var, sr9 sr9Var, uu5 uu5Var, int i) {
        str.getClass();
        gt5Var.getClass();
        uu5Var.k0(1093132300);
        byte b2 = 16;
        int i2 = i | (uu5Var.g(str) ? 4 : 2) | (uu5Var.i(gt5Var) ? 32 : 16) | (uu5Var.g(sr9Var) ? 256 : 128);
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = fk2.g(uu5Var);
            }
            ck5 ck5Var = (ck5) objT;
            Object objT2 = uu5Var.T();
            if (objT2 == jy1Var) {
                objT2 = new t6a(ck5Var, null, b2);
                uu5Var.t0(objT2);
            }
            jn4.h((ut5) objT2, uu5Var, woi.a);
            sr9 sr9VarD = d77.d(ttf.f(sr9Var, 1.0f), ck5Var);
            zk4 zk4Var = sl8.a;
            dbg.i(str, gt5Var, sr9VarD, false, t5h.a(((pl8) uu5Var.k(zk4Var)).b.j, ((pl8) uu5Var.k(zk4Var)).a.q, 0L, null, null, 0L, null, 0L, null, null, 0, 16777214), new xd7(0, 0, 3, 119), null, true, 0, 0, null, null, null, new h1g(((pl8) uu5Var.k(zk4Var)).a.a), ul8.N(83313263, new df2(str, (byte) 14), uu5Var), uu5Var, (i2 & 14) | 102236160 | (i2 & 112), 16024);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new hed((Object) str, (Object) gt5Var, (Object) sr9Var, i, (byte) 11);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r6v45 */
    /* JADX WARN: Type inference failed for: r6v46, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v47 */
    /* JADX WARN: Type inference failed for: r7v0, types: [np4] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.util.LinkedHashMap] */
    public static final ArrayList q0(List list) {
        ?? arrayList;
        ?? linkedHashMap;
        String strL;
        Object objB;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            jtb jtbVar = (jtb) it.next();
            ArrayList arrayList3 = jtbVar.j;
            int i = 0;
            mp4 mp4Var = mp4.q;
            if (arrayList3 != null) {
                arrayList = new ArrayList();
                int size = arrayList3.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList3.get(i2);
                    i2++;
                    itb itbVar = (itb) obj;
                    itbVar.getClass();
                    if (itbVar.d.b.size() == 1) {
                        arrayList.add(obj);
                    }
                }
            } else {
                arrayList = mp4Var;
            }
            ArrayList arrayList4 = jtbVar.j;
            if (arrayList4 != null) {
                linkedHashMap = new LinkedHashMap();
                int size2 = arrayList4.size();
                while (i < size2) {
                    Object obj2 = arrayList4.get(i);
                    i++;
                    String str = ((itb) obj2).a;
                    Object objU = linkedHashMap.get(str);
                    if (objU == null) {
                        objU = cg5.u(str, linkedHashMap);
                    }
                    ((List) objU).add(obj2);
                }
            } else {
                linkedHashMap = np4.q;
            }
            boolean zIsEmpty = arrayList.isEmpty();
            ?? r6 = arrayList;
            if (zIsEmpty) {
                r6 = 0;
            }
            if (r6 != 0) {
                Iterator it2 = r6.iterator();
                while (it2.hasNext()) {
                    List list2 = (List) linkedHashMap.get(((itb) it2.next()).a);
                    if (list2 == null) {
                        list2 = mp4Var;
                    }
                    y46 y46VarP0 = p0(jtbVar, list2);
                    if (y46VarP0 != null) {
                        arrayList2.add(y46VarP0);
                    } else {
                        qe8 qe8Var = qe8.RC_ERROR;
                        vlc vlcVar = new vlc(qe8Var, jtbVar, (byte) 2);
                        switch (ye8.a[qe8Var.ordinal()]) {
                            case 1:
                                se8 se8Var = se8.DEBUG;
                                if (m23.a.compareTo(se8Var) <= 0) {
                                    strL = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                                    objB = vlcVar.b();
                                    Log.d(strL, (String) objB);
                                }
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) vlcVar.b());
                                break;
                            case 3:
                                se8 se8Var2 = se8.WARN;
                                if (m23.a.compareTo(se8Var2) <= 0) {
                                    Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                }
                                break;
                            case 4:
                                se8 se8Var3 = se8.INFO;
                                if (m23.a.compareTo(se8Var3) <= 0) {
                                    Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                }
                                break;
                            case 5:
                                se8 se8Var4 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var4) <= 0) {
                                    strL = bjb.l(se8Var4, new StringBuilder("[Purchases] - "));
                                    objB = vlcVar.b();
                                    Log.d(strL, (String) objB);
                                }
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) vlcVar.b());
                                break;
                            case 7:
                                se8 se8Var5 = se8.INFO;
                                if (m23.a.compareTo(se8Var5) <= 0) {
                                    Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                }
                                break;
                            case 8:
                                se8 se8Var6 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var6) <= 0) {
                                    strL = bjb.l(se8Var6, new StringBuilder("[Purchases] - "));
                                    objB = vlcVar.b();
                                    Log.d(strL, (String) objB);
                                }
                                break;
                            case 9:
                                se8 se8Var7 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var7) <= 0) {
                                    strL = bjb.l(se8Var7, new StringBuilder("[Purchases] - "));
                                    objB = vlcVar.b();
                                    Log.d(strL, (String) objB);
                                }
                                break;
                            case 10:
                                se8 se8Var8 = se8.WARN;
                                if (m23.a.compareTo(se8Var8) <= 0) {
                                    Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                }
                                break;
                            case 11:
                                se8 se8Var9 = se8.WARN;
                                if (m23.a.compareTo(se8Var9) <= 0) {
                                    Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                }
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) vlcVar.b());
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8 se8Var10 = se8.WARN;
                                if (m23.a.compareTo(se8Var10) <= 0) {
                                    Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                }
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) vlcVar.b());
                                break;
                            default:
                                qp3.c();
                                return null;
                        }
                    }
                }
            } else {
                y46 y46VarP1 = p0(jtbVar, mp4Var);
                if (y46VarP1 != null) {
                    arrayList2.add(y46VarP1);
                } else {
                    qe8 qe8Var2 = qe8.RC_ERROR;
                    vlc vlcVar2 = new vlc(qe8Var2, jtbVar, (byte) 1);
                    switch (ye8.a[qe8Var2.ordinal()]) {
                        case 1:
                            se8 se8Var11 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var11) <= 0) {
                                Log.d(bjb.l(se8Var11, new StringBuilder("[Purchases] - ")), (String) vlcVar2.b());
                            }
                            break;
                        case 2:
                            Log.e("[Purchases] - ERROR", (String) vlcVar2.b());
                            break;
                        case 3:
                            se8 se8Var12 = se8.WARN;
                            if (m23.a.compareTo(se8Var12) <= 0) {
                                Log.w(bjb.l(se8Var12, new StringBuilder("[Purchases] - ")), (String) vlcVar2.b());
                            }
                            break;
                        case 4:
                            se8 se8Var13 = se8.INFO;
                            if (m23.a.compareTo(se8Var13) <= 0) {
                                Log.i(bjb.l(se8Var13, new StringBuilder("[Purchases] - ")), (String) vlcVar2.b());
                            }
                            break;
                        case 5:
                            se8 se8Var14 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var14) <= 0) {
                                Log.d(bjb.l(se8Var14, new StringBuilder("[Purchases] - ")), (String) vlcVar2.b());
                            }
                            break;
                        case 6:
                            Log.e("[Purchases] - ERROR", (String) vlcVar2.b());
                            break;
                        case 7:
                            se8 se8Var15 = se8.INFO;
                            if (m23.a.compareTo(se8Var15) <= 0) {
                                Log.i(bjb.l(se8Var15, new StringBuilder("[Purchases] - ")), (String) vlcVar2.b());
                            }
                            break;
                        case 8:
                            se8 se8Var16 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var16) <= 0) {
                                Log.d(bjb.l(se8Var16, new StringBuilder("[Purchases] - ")), (String) vlcVar2.b());
                            }
                            break;
                        case 9:
                            se8 se8Var17 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var17) <= 0) {
                                Log.d(bjb.l(se8Var17, new StringBuilder("[Purchases] - ")), (String) vlcVar2.b());
                            }
                            break;
                        case 10:
                            se8 se8Var18 = se8.WARN;
                            if (m23.a.compareTo(se8Var18) <= 0) {
                                Log.w(bjb.l(se8Var18, new StringBuilder("[Purchases] - ")), (String) vlcVar2.b());
                            }
                            break;
                        case 11:
                            se8 se8Var19 = se8.WARN;
                            if (m23.a.compareTo(se8Var19) <= 0) {
                                Log.w(bjb.l(se8Var19, new StringBuilder("[Purchases] - ")), (String) vlcVar2.b());
                            }
                            break;
                        case 12:
                            Log.e("[Purchases] - ERROR", (String) vlcVar2.b());
                            break;
                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                            se8 se8Var20 = se8.WARN;
                            if (m23.a.compareTo(se8Var20) <= 0) {
                                Log.w(bjb.l(se8Var20, new StringBuilder("[Purchases] - ")), (String) vlcVar2.b());
                            }
                            break;
                        case 14:
                            Log.e("[Purchases] - ERROR", (String) vlcVar2.b());
                            break;
                        default:
                            qp3.c();
                            return null;
                    }
                }
            }
        }
        return arrayList2;
    }

    public static final void r(final String str, final List list, final gt5 gt5Var, final sr9 sr9Var, final do7 do7Var, final float f, uu5 uu5Var, final int i) {
        int i2;
        List list2;
        gt5 gt5Var2;
        f0d f0dVarW;
        ut5 ut5Var;
        str.getClass();
        list.getClass();
        gt5Var.getClass();
        uu5Var.k0(1639899117);
        if ((i & 6) == 0) {
            i2 = (uu5Var.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? uu5Var.g(list) : uu5Var.i(list) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.i(gt5Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var.g(sr9Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= uu5Var.g(do7Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= uu5Var.d(f) ? 131072 : 65536;
        }
        if (uu5Var.Y(i2 & 1, (74899 & i2) != 74898)) {
            uu5Var.d0();
            if ((i & 1) != 0 && !uu5Var.D()) {
                uu5Var.b0();
            }
            uu5Var.s();
            if (list.isEmpty()) {
                uu5Var.i0(-1018115041);
                sr9 sr9VarJ0 = leg.J0(ttf.d(sr9Var, 1.0f), 0.0f, f, 0.0f, 0.0f, 13);
                wa9 wa9VarC = tn1.c(xe8.v, false);
                int iHashCode = Long.hashCode(uu5Var.U);
                scb scbVarM = uu5Var.m();
                sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarJ0);
                u03.d.getClass();
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(ci7.l0);
                } else {
                    uu5Var.w0();
                }
                tl8.P(akd.y, uu5Var, wa9VarC);
                tl8.P(akd.x, uu5Var, scbVarM);
                tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
                tl8.K(uu5Var);
                tl8.P(akd.w, uu5Var, sr9VarF0);
                String strE0 = ual.e0(R.string.settings_search_empty, new Object[]{str}, uu5Var);
                zk4 zk4Var = sl8.a;
                r4h.b(strE0, leg.F0(pr9.q, 24.0f), ((pl8) uu5Var.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.k, uu5Var, 48, 0, 131064);
                uu5Var.r(true);
                uu5Var.r(false);
                f0dVarW = uu5Var.w();
                if (f0dVarW == null) {
                    return;
                }
                final byte b2 = 0;
                ut5Var = new ut5() { // from class: ihe
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        byte b3 = b2;
                        woi woiVar = woi.a;
                        int i3 = i;
                        switch (b3) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iK = nal.K(i3 | 1);
                                h7e.r(str, list, gt5Var, sr9Var, do7Var, f, (uu5) obj, iK);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iK2 = nal.K(i3 | 1);
                                h7e.r(str, list, gt5Var, sr9Var, do7Var, f, (uu5) obj, iK2);
                                break;
                        }
                        return woiVar;
                    }
                };
            } else {
                gt5Var2 = gt5Var;
                boolean z = true;
                list2 = list;
                uu5Var.i0(-1017694123);
                uu5Var.r(false);
                sr9 sr9VarD = ttf.d(sr9Var, 1.0f);
                s1b s1bVar = new s1b(16.0f, f + 8.0f + 0.0f, 16.0f, 8.0f);
                boolean z2 = (i2 & 112) == 32 || ((i2 & 64) != 0 && uu5Var.i(list2));
                if ((i2 & 896) != 256) {
                    z = false;
                }
                boolean z3 = z2 | z;
                Object objT = uu5Var.T();
                if (z3 || objT == a13.a) {
                    objT = new ai1(list2, gt5Var2);
                    uu5Var.t0(objT);
                }
                gk7.b(sr9VarD, do7Var, s1bVar, null, null, null, false, null, null, (gt5) objT, uu5Var, (i2 >> 9) & 112, 0, 1016);
            }
            f0dVarW.d = ut5Var;
        }
        list2 = list;
        gt5Var2 = gt5Var;
        uu5Var.b0();
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            final byte b3 = 1;
            final List list3 = list2;
            final gt5 gt5Var3 = gt5Var2;
            ut5Var = new ut5() { // from class: ihe
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    byte b4 = b3;
                    woi woiVar = woi.a;
                    int i3 = i;
                    switch (b4) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iK = nal.K(i3 | 1);
                            h7e.r(str, list3, gt5Var3, sr9Var, do7Var, f, (uu5) obj, iK);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iK2 = nal.K(i3 | 1);
                            h7e.r(str, list3, gt5Var3, sr9Var, do7Var, f, (uu5) obj, iK2);
                            break;
                    }
                    return woiVar;
                }
            };
            f0dVarW.d = ut5Var;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x009a, code lost:
    
        if (r15 == r6) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object r0(defpackage.ujg r12, defpackage.o0h r13, defpackage.bmb r14, defpackage.bd1 r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 210
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h7e.r0(ujg, o0h, bmb, bd1):java.lang.Object");
    }

    public static final void s(iwf iwfVar, et5 et5Var, et5 et5Var2, uu5 uu5Var, int i) {
        et5Var.getClass();
        et5Var2.getClass();
        uu5Var.k0(-1694429437);
        byte b2 = 2;
        int i2 = i | (uu5Var.g(iwfVar) ? 4 : 2) | (uu5Var.i(et5Var) ? 32 : 16) | (uu5Var.i(et5Var2) ? 256 : 128);
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            qf2.a(et5Var, null, null, 0L, null, null, null, ul8.N(765632092, new ixe(iwfVar, et5Var2, b2), uu5Var), uu5Var, ((i2 >> 3) & 14) | 12582912, 126);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new hed((Object) iwfVar, et5Var, (Object) et5Var2, i, (byte) 17);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00c5, code lost:
    
        if (r15 == r6) goto L45;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object s0(defpackage.ujg r11, defpackage.o0h r12, defpackage.bmb r13, int r14, defpackage.bd1 r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 252
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h7e.s0(ujg, o0h, bmb, int, bd1):java.lang.Object");
    }

    public static final void t(iwf iwfVar, et5 et5Var, et5 et5Var2, sr9 sr9Var, uu5 uu5Var, int i) {
        et5Var.getClass();
        uu5Var.k0(-2026188150);
        int i2 = (uu5Var.g(iwfVar) ? 4 : 2) | i | (uu5Var.i(et5Var) ? 32 : 16) | (uu5Var.i(et5Var2) ? 256 : 128) | (uu5Var.g(sr9Var) ? 2048 : 1024);
        if (uu5Var.Y(i2 & 1, (i2 & 1171) != 1170)) {
            yg7.e(8 | (i2 & 112) | ((i2 >> 3) & 896) | ((i2 << 3) & 7168), 0, et5Var, et5Var2, uu5Var, n0(iwfVar, false, uu5Var), sr9Var);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new kvf(iwfVar, et5Var, et5Var2, sr9Var, i, (byte) 1);
        }
    }

    public static final sr9 t0(sr9 sr9Var, CharSequence charSequence, boolean z) {
        sr9 sr9VarB = pr9.q;
        if (z && charSequence.length() > 0) {
            sr9VarB = a8e.b(sr9VarB, false, new tof((Object) charSequence, (byte) 18));
        }
        return sr9Var.K(sr9VarB);
    }

    public static final void u(iwf iwfVar, et5 et5Var, et5 et5Var2, sr9 sr9Var, uu5 uu5Var, int i) {
        et5Var.getClass();
        uu5Var.k0(-2014098329);
        int i2 = (uu5Var.g(iwfVar) ? 4 : 2) | i | (uu5Var.i(et5Var) ? 32 : 16) | (uu5Var.i(et5Var2) ? 256 : 128) | (uu5Var.g(sr9Var) ? 2048 : 1024);
        if (uu5Var.Y(i2 & 1, (i2 & 1171) != 1170)) {
            yg7.f(8 | (i2 & 112) | (i2 & 896) | (i2 & 7168), 0, et5Var, et5Var2, uu5Var, n0(iwfVar, true, uu5Var), sr9Var);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new kvf(iwfVar, et5Var, et5Var2, sr9Var, i, (byte) 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v9 */
    public static final void v(txf txfVar, et5 et5Var, sr9 sr9Var, cz2 cz2Var, uu5 uu5Var, int i) {
        int i2;
        int i3;
        ?? r2;
        txfVar.getClass();
        et5Var.getClass();
        uu5Var.k0(19847618);
        if ((i & 6) == 0) {
            i2 = (uu5Var.g(txfVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.i(et5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.g(sr9Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var.i(cz2Var) ? 2048 : 1024;
        }
        if (uu5Var.Y(i2 & 1, (i2 & 1171) != 1170)) {
            sr9 sr9VarH0 = leg.H0(ttf.h(ttf.f(sr9Var, 1.0f), 40.0f), 16.0f, 0.0f, 2);
            qg1 qg1Var = xe8.E;
            ce0 ce0Var = jn4.a;
            xhd xhdVarA = uhd.a(ce0Var, qg1Var, uu5Var, 48);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarH0);
            u03.d.getClass();
            uu5Var.m0();
            boolean z = uu5Var.T;
            za7 za7Var = ci7.l0;
            if (z) {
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
            sr9 sr9VarJ0 = leg.J0(new xj7(1.0f, true), 0.0f, 0.0f, 12.0f, 0.0f, 11);
            xhd xhdVarA2 = uhd.a(ce0Var, qg1Var, uu5Var, 48);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarJ0);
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
            uxf uxfVar = txfVar.a;
            uxfVar.getClass();
            int iOrdinal = uxfVar.ordinal();
            if (iOrdinal == 0) {
                i3 = R.string.sort_rank;
            } else if (iOrdinal == 1) {
                i3 = R.string.sort_title;
            } else {
                if (iOrdinal != 2) {
                    qp3.c();
                    return;
                }
                i3 = R.string.sort_updated_at;
            }
            aab.P(ual.d0(i3, uu5Var), Boolean.valueOf(txfVar.b == i1g.q), et5Var, null, uu5Var, (i2 << 3) & 896);
            uu5Var.r(true);
            if (cz2Var == null) {
                uu5Var.i0(323850242);
                r2 = 0;
            } else {
                r2 = 0;
                uu5Var.i0(323850243);
                m26.f(null, ul8.N(1665801926, new xua(cz2Var, (byte) 4), uu5Var), uu5Var, 48, 1);
            }
            uu5Var.r(r2);
            if (((Boolean) uu5Var.k(n86.a)).booleanValue()) {
                b3.r(8.0f, 1118829509, uu5Var, uu5Var, pr9.q);
            } else {
                uu5Var.i0(324013892);
            }
            uu5Var.r(r2);
            b(r2, uu5Var, null);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new lm(txfVar, et5Var, sr9Var, cz2Var, i);
        }
    }

    public static final void w(final sr9 sr9Var, final cz2 cz2Var, final cz2 cz2Var2, final fje fjeVar, final long j, final long j2, final long j3, final long j4, final cz2 cz2Var3, uu5 uu5Var, final int i) {
        int i2;
        cz2 cz2Var4;
        cz2 cz2Var5;
        fje fjeVar2;
        long j5;
        cz2 cz2Var6;
        uu5Var.k0(-1218779924);
        if ((i & 6) == 0) {
            i2 = (uu5Var.g(sr9Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            cz2Var4 = cz2Var;
            i2 |= uu5Var.i(cz2Var4) ? 32 : 16;
        } else {
            cz2Var4 = cz2Var;
        }
        if ((i & 384) == 0) {
            cz2Var5 = cz2Var2;
            i2 |= uu5Var.i(cz2Var5) ? 256 : 128;
        } else {
            cz2Var5 = cz2Var2;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var.h(false) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            fjeVar2 = fjeVar;
            i2 |= uu5Var.g(fjeVar2) ? 16384 : 8192;
        } else {
            fjeVar2 = fjeVar;
        }
        if ((196608 & i) == 0) {
            i2 |= uu5Var.f(j) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= uu5Var.f(j2) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            j5 = j3;
            i2 |= uu5Var.f(j5) ? 8388608 : 4194304;
        } else {
            j5 = j3;
        }
        if ((100663296 & i) == 0) {
            i2 |= uu5Var.f(j4) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            cz2Var6 = cz2Var3;
            i2 |= uu5Var.i(cz2Var6) ? 536870912 : 268435456;
        } else {
            cz2Var6 = cz2Var3;
        }
        if (uu5Var.Y(i2 & 1, (i2 & 306783379) != 306783378)) {
            uu5Var.d0();
            if ((i & 1) != 0 && !uu5Var.D()) {
                uu5Var.b0();
            }
            uu5Var.s();
            cz2 cz2VarN = ul8.N(-1343524879, new g7a(cz2Var4, cz2Var6, cz2Var5, j5, j4), uu5Var);
            int i3 = (i2 & 14) | 12582912;
            int i4 = i2 >> 9;
            gjg.a(sr9Var, fjeVar2, j, j2, 0.0f, 6.0f, null, cz2VarN, uu5Var, i3 | (i4 & 112) | (i4 & 896) | (i4 & 7168), 80);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: fyf
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(i | 1);
                    h7e.w(sr9Var, cz2Var, cz2Var2, fjeVar, j, j2, j3, j4, cz2Var3, (uu5) obj, iK);
                    return woi.a;
                }
            };
        }
    }

    public static final void x(final wxf wxfVar, sr9 sr9Var, fje fjeVar, long j, long j2, long j3, long j4, long j5, uu5 uu5Var, final int i) {
        int i2;
        final sr9 sr9Var2;
        final fje fjeVar2;
        final long j6;
        final long j7;
        final long j8;
        final long j9;
        final long j10;
        long jE;
        long jE2;
        long jE3;
        long jE4;
        long jE5;
        sr9 sr9Var3;
        int i3;
        long j11;
        cz2 cz2VarN;
        uu5Var.k0(274621471);
        byte b2 = 4;
        if ((i & 6) == 0) {
            i2 = (uu5Var.g(wxfVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i4 = i2 | 432;
        if ((i & 3072) == 0) {
            i4 = i2 | 1456;
        }
        if ((i & 24576) == 0) {
            i4 |= 8192;
        }
        if ((196608 & i) == 0) {
            i4 |= 65536;
        }
        if ((1572864 & i) == 0) {
            i4 |= 524288;
        }
        if ((12582912 & i) == 0) {
            i4 |= 4194304;
        }
        if ((100663296 & i) == 0) {
            i4 |= 33554432;
        }
        if (uu5Var.Y(i4 & 1, (38347923 & i4) != 38347922)) {
            uu5Var.d0();
            if ((i & 1) == 0 || uu5Var.D()) {
                fje fjeVarB = kje.b(4, uu5Var);
                jE = dn2.e(5, uu5Var);
                jE2 = dn2.e(3, uu5Var);
                jE3 = dn2.e(4, uu5Var);
                jE4 = dn2.e(4, uu5Var);
                jE5 = dn2.e(3, uu5Var);
                int i5 = i4 & (-268434433);
                fjeVar2 = fjeVarB;
                sr9Var3 = pr9.q;
                i3 = i5;
            } else {
                uu5Var.b0();
                sr9Var3 = sr9Var;
                jE = j;
                jE2 = j2;
                jE3 = j3;
                jE4 = j4;
                jE5 = j5;
                i3 = i4 & (-268434433);
                fjeVar2 = fjeVar;
            }
            uu5Var.s();
            String str = ((zxf) wxfVar).a.b;
            if (str != null) {
                uu5Var.i0(-663827885);
                long j12 = jE3;
                j11 = j12;
                cz2VarN = ul8.N(-1378313599, new d11(j12, (Object) wxfVar, (Object) str, (byte) 4), uu5Var);
                uu5Var.r(false);
            } else {
                j11 = jE3;
                uu5Var.i0(-663528921);
                uu5Var.r(false);
                cz2VarN = null;
            }
            ((zxf) wxfVar).a.getClass();
            uu5Var.i0(-662527001);
            uu5Var.r(false);
            int i6 = ((i3 << 3) & 7168) | 805306368;
            cz2 cz2Var = cz2VarN;
            long j13 = jE4;
            j6 = jE;
            j7 = jE2;
            long j14 = jE5;
            w(leg.F0(sr9Var3, 12.0f), cz2Var, null, fjeVar2, j6, j7, j13, j14, ul8.N(-1266389126, new f7e(wxfVar, b2), uu5Var), uu5Var, i6);
            j10 = j14;
            sr9Var2 = sr9Var3;
            j9 = j13;
            j8 = j11;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
            fjeVar2 = fjeVar;
            j6 = j;
            j7 = j2;
            j8 = j3;
            j9 = j4;
            j10 = j5;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: eyf
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(i | 1);
                    h7e.x(wxfVar, sr9Var2, fjeVar2, j6, j7, j8, j9, j10, (uu5) obj, iK);
                    return woi.a;
                }
            };
        }
    }

    public static final void y(et5 et5Var, gce gceVar, u3g u3gVar, uu5 uu5Var, int i) {
        u3g u3gVar2;
        u3g u3gVar3;
        et5Var.getClass();
        uu5Var.k0(579732235);
        byte b2 = 2;
        int i2 = i | (uu5Var.i(et5Var) ? 4 : 2) | (uu5Var.e(gceVar == null ? -1 : gceVar.ordinal()) ? 32 : 16) | 128;
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            uu5Var.d0();
            if ((i & 1) == 0 || uu5Var.D()) {
                wzi wziVarA = zl9.a(uu5Var);
                u3gVar3 = (u3g) d26.R(r1d.a(u3g.class), wziVarA, null, (szi) uu5Var.k(zl9.a), v76.I(wziVarA), uu5Var);
            } else {
                uu5Var.b0();
                u3gVar3 = u3gVar;
            }
            uu5Var.s();
            e4a e4aVarB = zsk.B(u3gVar3.f, uu5Var);
            do7 do7VarA = fo7.a(0, 3, uu5Var);
            m26.b(n86.q(uu5Var), do7VarA, ul8.N(747024637, new dhe(et5Var, b2), uu5Var), v76.w(ttf.d(pr9.q, 1.0f), ((pl8) uu5Var.k(sl8.a)).a.n, qt.e), ul8.N(1736450199, new og0(u3gVar3, gceVar, do7VarA, e4aVarB, (byte) 5), uu5Var), uu5Var, 24960);
            u3gVar2 = u3gVar3;
        } else {
            uu5Var.b0();
            u3gVar2 = u3gVar;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new hed(et5Var, (Object) gceVar, (Object) u3gVar2, i, (byte) 19);
        }
    }

    public static final void z(rke rkeVar, d17 d17Var, uu5 uu5Var, int i) {
        d17 d17Var2 = d17Var;
        uu5Var.k0(-1593816839);
        byte b2 = 2;
        int i2 = (uu5Var.g(rkeVar) ? 4 : 2) | i | (uu5Var.g(d17Var2) ? 32 : 16);
        byte b3 = 0;
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            Set set = fke.a;
            t5h t5hVarO = fke.o(new t5h(d17Var2.a, 0L, null, null, cki.a, 0L, 0L, 0, 0, 0L, null, null, 0, 16777182), 36.0f, 51.0f, po5.A);
            sr9 sr9VarI0 = leg.I0(48.0f, 24.0f, 48.0f, 48.0f, ttf.h(ttf.f(pr9.q, 1.0f), 195.0f));
            xhd xhdVarA = uhd.a(new ee0(48.0f, true, new ds()), xe8.D, uu5Var, 6);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarI0);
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
            String str = rkeVar.k;
            qke qkeVar = rkeVar.v;
            if (str == null) {
                uu5Var.i0(763120685);
                uu5Var.r(false);
            } else {
                uu5Var.i0(763120686);
                A(qkeVar.b, d17Var2, null, ul8.N(771490347, new ybg((Object) str, (Object) rkeVar, (Object) d17Var2, (byte) 10), uu5Var), uu5Var, (i2 & 112) | 3072, 4);
                uu5Var.r(false);
            }
            String str2 = rkeVar.u;
            if (str2 == null) {
                uu5Var.i0(763945905);
                uu5Var.r(false);
                d17Var2 = d17Var;
            } else {
                uu5Var.i0(763945906);
                d17Var2 = d17Var;
                A(qkeVar.c, d17Var2, new xj7(1.0f, true), ul8.N(-319589214, new i26(str2, t5hVarO, b2), uu5Var), uu5Var, (i2 & 112) | 3072, 0);
                uu5Var.r(false);
            }
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new w8h(rkeVar, d17Var2, i, b3);
        }
    }
}
