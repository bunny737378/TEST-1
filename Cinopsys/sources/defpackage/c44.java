package defpackage;

import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c44 {
    public static final long a = qt.D(13);
    public static final float b = 12.0f;
    public static final float c = 52.0f;
    public static final float d = 2.0f;
    public static final List e = bn1.O(new wl2(-281474976710656L), new wl2(-4294967296L), new wl2(-72057594037927936L));

    public static final void a(x44 x44Var, gt5 gt5Var, l8g l8gVar, sr9 sr9Var, uu5 uu5Var, int i) {
        int i2;
        x44Var.getClass();
        gt5Var.getClass();
        l8gVar.getClass();
        uu5Var.k0(1370750387);
        if ((i & 6) == 0) {
            i2 = (uu5Var.g(x44Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.i(gt5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.g(l8gVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var.g(sr9Var) ? 2048 : 1024;
        }
        if (uu5Var.Y(i2 & 1, (i2 & 1171) != 1170)) {
            w8g.a(x44Var.h, ul8.N(81872068, new aj(x44Var, gt5Var, sr9Var, l8gVar), uu5Var), uu5Var, 48, 0);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new lm((Object) x44Var, (Object) gt5Var, (Object) l8gVar, sr9Var, i, (byte) 7);
        }
    }

    public static final void b(ea6 ea6Var, float f, uu5 uu5Var, int i) {
        int i2;
        uu5 uu5Var2;
        float f2;
        byte b2;
        Object obj;
        List list;
        int i3;
        ea6 ea6Var2 = ea6Var;
        ea6Var2.getClass();
        uu5Var.k0(1110315318);
        int i4 = i & 6;
        yn1 yn1Var = yn1.a;
        if (i4 == 0) {
            i2 = (uu5Var.g(yn1Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.g(ea6Var2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.d(f) ? 256 : 128;
        }
        int i5 = i2;
        if (uu5Var.Y(i5 & 1, (i5 & 147) != 146)) {
            cn2 cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
            t8g t8gVar = (t8g) uu5Var.k(w8g.a);
            long j = t8gVar.m;
            long j2 = t8gVar.l;
            boolean zF = uu5Var.f(j) | uu5Var.f(j2) | uu5Var.f(cn2Var.q);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (zF || objT == jy1Var) {
                List listO = bn1.O(new wl2(j2), new wl2(cn2Var.q));
                u47 u47Var = new u47(0, 20, 1);
                ArrayList arrayList = new ArrayList(rl2.t0(u47Var, 10));
                Iterator it = u47Var.iterator();
                while (true) {
                    t47 t47Var = (t47) it;
                    if (!t47Var.u) {
                        break;
                    } else {
                        arrayList.add(Float.valueOf(t47Var.nextInt() / 20.0f));
                    }
                }
                int size = arrayList.size();
                int i6 = 0;
                loop1: while (true) {
                    if (i6 >= size) {
                        obj = null;
                        break;
                    }
                    obj = arrayList.get(i6);
                    i6++;
                    long jC = wl2.c(((Number) obj).floatValue(), j);
                    List list2 = e;
                    if (list2 != null && list2.isEmpty()) {
                        break;
                    }
                    Iterator it2 = list2.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break loop1;
                        }
                        list = listO;
                        long j3 = ((wl2) it2.next()).a;
                        if (!list.isEmpty()) {
                            Iterator it3 = list.iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    i3 = size;
                                    long j4 = j3;
                                    if (((float) ick.D(bf3.e(((wl2) it3.next()).a), bf3.e(rn3.u(jC, j3)))) >= 4.5f) {
                                        size = i3;
                                        j3 = j4;
                                    }
                                } else {
                                    continue;
                                }
                            }
                        }
                        listO = list;
                        size = size;
                    }
                    listO = list;
                    size = i3;
                }
                Float f3 = (Float) obj;
                objT = Float.valueOf(f3 != null ? f3.floatValue() : 1.0f);
                uu5Var.t0(objT);
            }
            float fFloatValue = ((Number) objT).floatValue();
            sr9 sr9VarB = yn1Var.b(pr9.q);
            boolean z = g86.a;
            f2 = f;
            mp7 mp7VarA = a86.a(new d86(fFloatValue, f, j, j, false));
            boolean z2 = (i5 & 896) == 256;
            Object objT2 = uu5Var.T();
            if (z2 || objT2 == jy1Var) {
                objT2 = new h24(f2, (byte) 1);
                uu5Var.t0(objT2);
            }
            ea6Var2 = ea6Var;
            uu5Var2 = uu5Var;
            sr9 sr9VarG = n86.g(sr9VarB, ea6Var2, mp7VarA, (et5) objT2, j, uu5Var2, i5 & 112, 48);
            b2 = 0;
            tn1.a(0, uu5Var2, sr9VarG);
        } else {
            uu5Var2 = uu5Var;
            f2 = f;
            b2 = 0;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new r34(ea6Var2, f2, i, b2);
        }
    }

    public static final void c(do7 do7Var, yj2 yj2Var, e4a e4aVar, uu5 uu5Var, int i) {
        do7 do7Var2;
        yj2 yj2Var2;
        e4a e4aVar2;
        uu5Var.k0(1708255287);
        int i2 = (uu5Var.g(do7Var) ? 4 : 2) | i | (uu5Var.g(yj2Var) ? 32 : 16);
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            boolean z = ((i2 & 14) == 4) | ((i2 & 112) == 32);
            Object objT = uu5Var.T();
            if (z || objT == a13.a) {
                do7Var2 = do7Var;
                yj2Var2 = yj2Var;
                e4aVar2 = e4aVar;
                xg3 xg3Var = new xg3(do7Var2, yj2Var2, e4aVar2, null, (byte) 4);
                uu5Var.t0(xg3Var);
                objT = xg3Var;
            } else {
                do7Var2 = do7Var;
                yj2Var2 = yj2Var;
                e4aVar2 = e4aVar;
            }
            jn4.i(do7Var2, yj2Var2, (ut5) objT, uu5Var);
        } else {
            do7Var2 = do7Var;
            yj2Var2 = yj2Var;
            e4aVar2 = e4aVar;
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new yd3(do7Var2, yj2Var2, e4aVar2, i, (byte) 7);
        }
    }

    public static final void d(yj2 yj2Var, e4a e4aVar, b4b b4bVar, uu5 uu5Var, int i) {
        uu5Var.k0(-407304235);
        int i2 = (uu5Var.g(yj2Var) ? 4 : 2) | i;
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            Boolean bool = (Boolean) e4aVar.getValue();
            boolean zBooleanValue = bool.booleanValue();
            float fH = b4bVar.h();
            Float fValueOf = Float.valueOf(fH);
            boolean zH = uu5Var.h(zBooleanValue) | ((i2 & 14) == 4) | uu5Var.d(fH);
            Object objT = uu5Var.T();
            if (zH || objT == a13.a) {
                y34 y34Var = new y34(zBooleanValue, yj2Var, fH, e4aVar, (ja3) null);
                uu5Var.t0(y34Var);
                objT = y34Var;
            }
            jn4.i(bool, fValueOf, (ut5) objT, uu5Var);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new yd3(yj2Var, e4aVar, b4bVar, i, (byte) 5);
        }
    }

    public static final void e(z9h z9hVar, y9h y9hVar, zd9 zd9Var, do7 do7Var, et5 et5Var, gt5 gt5Var, et5 et5Var2, uu5 uu5Var, int i) {
        zd9 zd9Var2;
        String strA;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(1502684673);
        byte b2 = 2;
        int i2 = i | (uu5Var2.e(z9hVar.ordinal()) ? 4 : 2) | (uu5Var2.g(y9hVar) ? 32 : 16) | (uu5Var2.e(zd9Var.ordinal()) ? 256 : 128) | (uu5Var2.g(do7Var) ? 2048 : 1024) | (uu5Var2.i(et5Var) ? 16384 : 8192) | (uu5Var2.i(gt5Var) ? 131072 : 65536) | (uu5Var2.i(et5Var2) ? 1048576 : 524288);
        if (uu5Var2.Y(i2 & 1, (599187 & i2) != 599186)) {
            sr9 sr9VarH0 = leg.H0(ttf.h(ttf.f(pr9.q, 1.0f), 56.0f), 4.0f, 0.0f, 2);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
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
            int i3 = i2 >> 12;
            m26.g(i3 & 14, 2, et5Var, uu5Var2, null, ual.d0(R.string.back, uu5Var2));
            int i4 = i2 >> 6;
            m26.c(new xj7(1.0f, true), do7Var, ul8.N(1726364319, new bu2(t5h.a(((pl8) uu5Var2.k(sl8.a)).b.h, 0L, 0L, po5.z, null, 0L, new wie(wl2.c(0.6f, -72057594037927936L), 1065353216L, 4.0f), 0L, null, null, 0, 16769019), b2), uu5Var2), uu5Var2, (i4 & 112) | 384, 0);
            int iOrdinal = z9hVar.ordinal();
            if (iOrdinal == 0) {
                uu5Var2.i0(-577555038);
                uu5Var2.r(false);
                strA = null;
            } else if (iOrdinal == 1) {
                uu5Var2.i0(-577881157);
                w9h w9hVar = y9hVar instanceof w9h ? (w9h) y9hVar : null;
                strA = w9hVar != null ? x7g.a(x7g.h(new ea8(w9hVar.a, w9hVar.b, 1))) : null;
                if (strA == null) {
                    strA = cg5.l(uu5Var2, -1404110650, R.string.stats_select_month, uu5Var2, false);
                } else {
                    uu5Var2.i0(-1404114649);
                    uu5Var2.r(false);
                }
                uu5Var2.r(false);
            } else {
                if (iOrdinal != 2) {
                    throw q8k.g(-1404115783, uu5Var2, false);
                }
                uu5Var2.i0(-577683935);
                x9h x9hVar = y9hVar instanceof x9h ? (x9h) y9hVar : null;
                strA = x9hVar != null ? String.valueOf(x9hVar.a) : null;
                if (strA == null) {
                    strA = cg5.l(uu5Var2, -1404106427, R.string.stats_select_year, uu5Var2, false);
                } else {
                    uu5Var2.i0(-1404108287);
                    uu5Var2.r(false);
                }
                uu5Var2.r(false);
            }
            if (strA == null) {
                uu5Var2.i0(762952329);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(762952330);
                h7e.m(strA, et5Var2, null, new wie(wl2.c(0.5f, -72057594037927936L), 1065353216L, 3.0f), uu5Var2, (i2 >> 15) & 112);
                uu5Var2 = uu5Var2;
                uu5Var2.r(false);
            }
            zd9Var2 = zd9Var;
            q6e.h(zd9Var2, gt5Var, 0, uu5Var2, (i4 & 14) | (i3 & 112));
            uu5Var2.r(true);
        } else {
            zd9Var2 = zd9Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new t34(z9hVar, y9hVar, zd9Var2, do7Var, et5Var, gt5Var, et5Var2, i);
        }
    }

    public static final void f(ea6 ea6Var, uu5 uu5Var, int i) {
        uu5Var.k0(-1763052012);
        int i2 = (uu5Var.g(ea6Var) ? 4 : 2) | i;
        if (uu5Var.Y(i2 & 1, (i2 & 3) != 2)) {
            tn1.a(0, uu5Var, v76.w(n86.l(ttf.d(pr9.q, 1.0f), ea6Var, -2.0f, uu5Var), ((t8g) uu5Var.k(w8g.a)).m, qt.e));
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new f6(ea6Var, i, (byte) 21);
        }
    }

    public static final void g(z9h z9hVar, y9h y9hVar, zd9 zd9Var, boolean z, yj2 yj2Var, ea6 ea6Var, do7 do7Var, gt5 gt5Var, et5 et5Var, gt5 gt5Var2, et5 et5Var2, gt5 gt5Var3, uu5 uu5Var, int i) {
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(946281082);
        int i2 = i | (uu5Var2.e(z9hVar.ordinal()) ? 4 : 2) | (uu5Var2.g(y9hVar) ? 32 : 16) | (uu5Var2.e(zd9Var.ordinal()) ? 256 : 128) | (uu5Var2.h(z) ? 2048 : 1024) | (uu5Var2.g(yj2Var) ? 16384 : 8192) | (uu5Var2.g(ea6Var) ? 131072 : 65536) | (uu5Var2.g(do7Var) ? 1048576 : 524288) | (uu5Var2.i(gt5Var) ? 8388608 : 4194304) | (uu5Var2.i(et5Var) ? 67108864 : 33554432) | (uu5Var2.i(gt5Var2) ? 536870912 : 268435456);
        if (uu5Var2.Y(i2 & 1, ((306783379 & i2) == 306783378 && (('0' | (uu5Var2.i(et5Var2) ? (char) 4 : (char) 2)) & 19) == 18) ? false : true)) {
            w04 w04Var = (w04) uu5Var2.k(x13.e);
            boolean z2 = (3670016 & i2) == 1048576;
            Object objT = uu5Var2.T();
            if (z2 || objT == a13.a) {
                objT = gzf.a(new i52(do7Var, (byte) 3));
                uu5Var2.t0(objT);
            }
            zz zzVarB = b00.b(((Boolean) ((d5g) objT).getValue()).booleanValue() ? 1.0f : 0.0f, ayc.o0(300, 0, null, 6), "hazeProgress", null, uu5Var2, 3072, 20);
            sr9 sr9VarH = dtk.h(ttf.f(pr9.q, 1.0f));
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarH);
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
            if (((Number) zzVarB.getValue()).floatValue() > 0.0f) {
                uu5Var2.i0(1741971523);
                b(ea6Var, ((Number) zzVarB.getValue()).floatValue(), uu5Var2, 6 | ((i2 >> 12) & 112));
            } else {
                uu5Var2.i0(-1833423998);
            }
            uu5Var2.r(false);
            uu5Var2 = uu5Var2;
            m26.h(ea6Var, false, ul8.N(-182511489, new bf1(z9hVar, y9hVar, zd9Var, do7Var, et5Var, gt5Var2, et5Var2, yj2Var, z, gt5Var3, w04Var, gt5Var), uu5Var2), uu5Var2, ((i2 >> 15) & 14) | 384, 2);
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new bf1(z9hVar, y9hVar, zd9Var, z, yj2Var, ea6Var, do7Var, gt5Var, et5Var, gt5Var2, et5Var2, gt5Var3, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:87:0x0144  */
    /* JADX WARN: Code duplicated, block: B:88:0x0146  */
    public static final void h(x44 x44Var, gt5 gt5Var, l8g l8gVar, do7 do7Var, ea6 ea6Var, s7g s7gVar, float f, et5 et5Var, uu5 uu5Var, int i) {
        boolean zContains;
        uu5Var.k0(1378872697);
        int i2 = i | (uu5Var.g(x44Var) ? 4 : 2) | (uu5Var.i(gt5Var) ? 32 : 16) | (uu5Var.g(l8gVar) ? 256 : 128) | (uu5Var.g(do7Var) ? 2048 : 1024) | (uu5Var.g(ea6Var) ? 16384 : 8192) | (uu5Var.g(s7gVar) ? 131072 : 65536) | (uu5Var.d(f) ? 1048576 : 524288) | (uu5Var.i(et5Var) ? 8388608 : 4194304);
        if (uu5Var.Y(i2 & 1, (4793491 & i2) != 4793490)) {
            zd9 zd9Var = x44Var.h;
            dab dabVarR0 = hz1.r0(x44Var);
            sx6 sx6Var = dabVarR0.a;
            boolean z = dabVarR0.b;
            boolean z2 = x44Var.b().a instanceof v9h;
            ArrayList arrayList = new ArrayList();
            for (Object obj : i9g.M) {
                i9g i9gVar = (i9g) obj;
                int iOrdinal = i9gVar.ordinal();
                boolean z3 = z;
                if (iOrdinal != 0) {
                    zd9 zd9Var2 = zd9.q;
                    if (iOrdinal != 1) {
                        zd9 zd9Var3 = zd9.t;
                        switch (iOrdinal) {
                            case 7:
                                if (!z3 && z2 && zd9Var != zd9Var2) {
                                    ecb ecbVarC = x44Var.c();
                                    mx6 mx6Var = zd9Var == zd9Var3 ? ecbVarC.I : ecbVarC.J;
                                    if (mx6Var == null || !mx6Var.isEmpty()) {
                                        Iterator<E> it = mx6Var.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                if (((pr7) it.next()).b > 0) {
                                                    zContains = true;
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                }
                                zContains = false;
                                break;
                            case 8:
                                if (z3 || !z2 || zd9Var == zd9Var3 || x44Var.c().K.isEmpty()) {
                                    zContains = false;
                                } else {
                                    zContains = true;
                                }
                                break;
                            case 9:
                                zu5[] zu5VarArr = {zu5.t, zu5.u};
                                int i3 = 0;
                                while (true) {
                                    if (i3 >= 2) {
                                        zContains = false;
                                    } else if (sx6Var.contains(zu5VarArr[i3])) {
                                        zContains = true;
                                    } else {
                                        i3++;
                                    }
                                    break;
                                }
                                break;
                            case 10:
                                zContains = z3;
                                break;
                            default:
                                if (z3 || !c6e.k0(x44Var.c(), i9gVar, z2)) {
                                    zContains = false;
                                } else {
                                    zContains = true;
                                }
                                break;
                        }
                    } else {
                        if (!z3 && zd9Var == zd9Var2) {
                            h3j h3jVar = x44Var.c().a;
                            if (h3jVar.b > 0 && h3jVar.c > 0) {
                                zContains = true;
                            }
                        }
                        zContains = false;
                    }
                } else {
                    zContains = sx6Var.contains(zu5.q);
                }
                if (zContains) {
                    arrayList.add(obj);
                }
                z = z3;
            }
            mx6 mx6VarH0 = ayc.h0(arrayList);
            t8g t8gVar = (t8g) uu5Var.k(w8g.a);
            k9g k9gVarB = w8g.b(uu5Var);
            Object objT = uu5Var.T();
            Object obj2 = a13.a;
            if (objT == obj2) {
                gu3 gu3Var = gu3.a;
                objT = gu3.N();
                uu5Var.t0(objT);
            }
            q8g q8gVar = new q8g(x44Var, mx6VarH0, s7gVar, t8gVar, k9gVarB, l8gVar, gt5Var, et5Var, (ea8) objT);
            zz zzVarB = b00.b(x44Var.b().c ? 0.6f : 1.0f, ayc.o0(200, 0, null, 6), "refreshDim", null, uu5Var, 3072, 20);
            sr9 sr9VarB = d26.B(ttf.d(pr9.q, 1.0f), ea6Var, 0.0f, 6);
            boolean zG = uu5Var.g(zzVarB);
            Object objT2 = uu5Var.T();
            if (zG || objT2 == obj2) {
                objT2 = new cb(zzVarB, (byte) 15);
                uu5Var.t0(objT2);
            }
            sr9 sr9VarZ = ick.Z(sr9VarB, (gt5) objT2);
            s1b s1bVarM = leg.M(0.0f, f, 0.0f, 32.0f, 5);
            boolean zI = uu5Var.i(q8gVar);
            Object objT3 = uu5Var.T();
            if (zI || objT3 == obj2) {
                objT3 = new p34(q8gVar, (byte) 0);
                uu5Var.t0(objT3);
            }
            gk7.b(sr9VarZ, do7Var, s1bVarM, null, null, null, false, null, null, (gt5) objT3, uu5Var, (i2 >> 6) & 112, 0, 1016);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new q34(x44Var, gt5Var, l8gVar, do7Var, ea6Var, s7gVar, f, et5Var, i);
        }
    }

    public static final void i(int i, uu5 uu5Var, sr9 sr9Var) {
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-1067408574);
        int i2 = i | (uu5Var.g(sr9Var) ? 4 : 2);
        if (uu5Var2.Y(i2 & 1, (i2 & 3) != 2)) {
            sr9 sr9VarG0 = leg.G0(ttf.f(sr9Var, 1.0f), 16.0f, 4.0f);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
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
            tl8.P(akd.y, uu5Var2, bo2VarA);
            tl8.P(akd.x, uu5Var2, scbVarM);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF0);
            String strD0 = ual.d0(R.string.stats_syncing_data, uu5Var2);
            zk4 zk4Var = sl8.a;
            r4h.b(strD0, null, ((pl8) uu5Var2.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.o, uu5Var, 0, 0, 131066);
            uu5Var2 = uu5Var;
            r4c.d(ttf.h(leg.J0(ttf.f(pr9.q, 1.0f), 0.0f, 4.0f, 0.0f, 0.0f, 13), d), 0L, 0L, 0, 0.0f, uu5Var2, 0, 30);
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new db(sr9Var, i, (byte) 4);
        }
    }

    public static final void j(z9h z9hVar, qx3 qx3Var, gt5 gt5Var, uu5 uu5Var, int i) {
        uu5Var.k0(203268964);
        int i2 = (uu5Var.e(z9hVar.ordinal()) ? 4 : 2) | i | (uu5Var.g(qx3Var) ? 32 : 16) | (uu5Var.i(gt5Var) ? 256 : 128);
        byte b2 = 1;
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            e4a e4aVarN = tl8.N(gt5Var, uu5Var);
            int i3 = i2 & 112;
            boolean zG = (i3 == 32) | uu5Var.g(e4aVarN);
            Object objT = uu5Var.T();
            ja3 ja3Var = null;
            jy1 jy1Var = a13.a;
            if (zG || objT == jy1Var) {
                objT = new n93((byte) 8, ja3Var, qx3Var, e4aVarN);
                uu5Var.t0(objT);
            }
            jn4.h((ut5) objT, uu5Var, qx3Var);
            boolean z = (i3 == 32) | ((i2 & 14) == 4);
            Object objT2 = uu5Var.T();
            if (z || objT2 == jy1Var) {
                objT2 = new x34(qx3Var, z9hVar, ja3Var, b2);
                uu5Var.t0(objT2);
            }
            jn4.h((ut5) objT2, uu5Var, z9hVar);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new yd3(z9hVar, qx3Var, gt5Var, false, i, (byte) 8);
        }
    }

    public static final void k(y9h y9hVar, zd9 zd9Var, do7 do7Var, uu5 uu5Var, int i) {
        uu5Var.k0(-873758782);
        int i2 = (uu5Var.g(y9hVar) ? 4 : 2) | i | (uu5Var.e(zd9Var.ordinal()) ? 32 : 16) | (uu5Var.g(do7Var) ? 256 : 128);
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            e4a e4aVarN = tl8.N(new k3b(y9hVar, zd9Var), uu5Var);
            boolean zG = uu5Var.g(e4aVarN) | ((i2 & 896) == 256);
            Object objT = uu5Var.T();
            if (zG || objT == a13.a) {
                objT = new a44(e4aVarN, do7Var, (ja3) null);
                uu5Var.t0(objT);
            }
            jn4.h((ut5) objT, uu5Var, do7Var);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new yd3(y9hVar, zd9Var, do7Var, i, (byte) 6);
        }
    }

    public static final int l(y9h y9hVar) {
        y9hVar.getClass();
        if (y9hVar.equals(v9h.a)) {
            return R.string.stats_card_faces_all_time;
        }
        if (y9hVar instanceof w9h) {
            return R.string.stats_card_faces_month;
        }
        if (y9hVar instanceof x9h) {
            return R.string.stats_card_faces_year;
        }
        qp3.c();
        return 0;
    }

    public static final void m(mn7 mn7Var, q8g q8gVar, i9g i9gVar, cz2 cz2Var) {
        int iIndexOf = q8gVar.b.indexOf(i9gVar);
        if (iIndexOf < 0) {
            return;
        }
        String str = i9gVar.q;
        mn7Var.s0(str, str, new cz2(1463807907, true, new g20(i9gVar, iIndexOf, q8gVar, cz2Var, (byte) 1)));
    }

    public static final Integer n(i9g i9gVar, y9h y9hVar) {
        i9gVar.getClass();
        switch (i9gVar.ordinal()) {
            case 0:
            case 2:
            case 3:
            case 10:
                return null;
            case 1:
                return Integer.valueOf(R.string.ov_watch_time_split);
            case 4:
                return Integer.valueOf(R.string.stats_card_your_days);
            case 5:
                return Integer.valueOf(R.string.stats_card_when);
            case 6:
                return Integer.valueOf(R.string.stats_card_hall_of_fame);
            case 7:
                return Integer.valueOf(R.string.ov_library_status);
            case 8:
                return Integer.valueOf(R.string.ov_longest_marathons);
            case 9:
                return Integer.valueOf(R.string.stats_card_most_played);
            case 11:
                return Integer.valueOf(R.string.stats_highest_rated);
            case 12:
                return Integer.valueOf(R.string.stats_card_ratings);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return Integer.valueOf(R.string.stats_card_taste);
            case 14:
                return Integer.valueOf(l(y9hVar));
            case 15:
                return Integer.valueOf(R.string.stats_recently_watched);
            case 16:
                return Integer.valueOf(R.string.stats_studios);
            case 17:
                return Integer.valueOf(R.string.stats_at_a_glance);
            default:
                qp3.c();
                return null;
        }
    }
}
