package defpackage;

import android.content.Context;
import com.cinopsys.movieshows.R;
import com.cinopsys.movieshows.core.database.db.CinopsysDatabase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class qkg {
    public static final ArrayList a;

    static {
        List<fce> list = ege.e;
        list.getClass();
        ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
        for (fce fceVar : list) {
            Integer num = fceVar.a;
            gt5 gt5Var = fceVar.b;
            List list2 = fceVar.c;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list2) {
                if (!ege.f.contains(((ece) obj).a)) {
                    arrayList2.add(obj);
                }
            }
            arrayList.add(new fce(num, gt5Var, arrayList2));
        }
        ArrayList arrayList3 = new ArrayList(rl2.t0(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            arrayList3.add(new fce(null, null, ((fce) obj2).c));
        }
        a = arrayList3;
    }

    public static final void a(final wv0 wv0Var, final kie kieVar, rkg rkgVar, et5 et5Var, et5 et5Var2, et5 et5Var3, cz2 cz2Var, uu5 uu5Var, int i) {
        int i2;
        Object obj;
        uu5Var.k0(-2142766960);
        if ((i & 6) == 0) {
            i2 = (uu5Var.e(wv0Var.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.i(kieVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.i(rkgVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var.i(et5Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= uu5Var.i(et5Var2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= uu5Var.i(et5Var3) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            obj = cz2Var;
            i2 |= uu5Var.i(obj) ? 1048576 : 524288;
        } else {
            obj = cz2Var;
        }
        int i3 = i2;
        if (uu5Var.Y(i3 & 1, (599187 & i3) != 599186)) {
            int i4 = i3 & 14;
            boolean z = i4 == 4;
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (z || objT == jy1Var) {
                kieVar.getClass();
                wv0Var.getClass();
                objT = kieVar.l.F(wv0Var);
                uu5Var.t0(objT);
            }
            Boolean bool = Boolean.TRUE;
            e4a e4aVarZ = zsk.z((rg5) objT, bool, uu5Var, 48);
            boolean z2 = i4 == 4;
            Object objT2 = uu5Var.T();
            if (z2 || objT2 == jy1Var) {
                kieVar.getClass();
                wv0Var.getClass();
                objT2 = kieVar.l.y0(wv0Var);
                uu5Var.t0(objT2);
            }
            e4a e4aVarZ2 = zsk.z((rg5) objT2, bool, uu5Var, 48);
            boolean z3 = wv0Var == rkgVar.a;
            hw0 hw0VarA = rkgVar.a(wv0Var);
            boolean z4 = z3;
            boolean z5 = rkgVar.c;
            boolean zBooleanValue = ((Boolean) e4aVarZ.getValue()).booleanValue();
            boolean zBooleanValue2 = ((Boolean) e4aVarZ2.getValue()).booleanValue();
            boolean zI = uu5Var.i(kieVar) | (i4 == 4);
            Object objT3 = uu5Var.T();
            if (zI || objT3 == jy1Var) {
                final byte b = 0;
                objT3 = new gt5() { // from class: mkg
                    @Override // defpackage.gt5
                    public final Object j(Object obj2) {
                        byte b2 = b;
                        woi woiVar = woi.a;
                        boolean zBooleanValue3 = ((Boolean) obj2).booleanValue();
                        switch (b2) {
                            case 0:
                                kie kieVar2 = kieVar;
                                kieVar2.getClass();
                                wv0 wv0Var2 = wv0Var;
                                wv0Var2.getClass();
                                i53.A(e9e.r(kieVar2), null, null, new iie(kieVar2, wv0Var2, zBooleanValue3, null, (byte) 0), 3);
                                break;
                            default:
                                kie kieVar3 = kieVar;
                                kieVar3.getClass();
                                wv0 wv0Var3 = wv0Var;
                                wv0Var3.getClass();
                                if (!((Boolean) kieVar3.A.s.q.getValue()).booleanValue()) {
                                    i53.A(e9e.r(kieVar3), null, null, new iie(kieVar3, wv0Var3, zBooleanValue3, null, (byte) 1), 3);
                                }
                                break;
                        }
                        return woiVar;
                    }
                };
                uu5Var.t0(objT3);
            }
            gt5 gt5Var = (gt5) objT3;
            boolean zI2 = uu5Var.i(kieVar) | (i4 == 4);
            Object objT4 = uu5Var.T();
            if (zI2 || objT4 == jy1Var) {
                final byte b2 = 1;
                objT4 = new gt5() { // from class: mkg
                    @Override // defpackage.gt5
                    public final Object j(Object obj2) {
                        byte b3 = b2;
                        woi woiVar = woi.a;
                        boolean zBooleanValue3 = ((Boolean) obj2).booleanValue();
                        switch (b3) {
                            case 0:
                                kie kieVar2 = kieVar;
                                kieVar2.getClass();
                                wv0 wv0Var2 = wv0Var;
                                wv0Var2.getClass();
                                i53.A(e9e.r(kieVar2), null, null, new iie(kieVar2, wv0Var2, zBooleanValue3, null, (byte) 0), 3);
                                break;
                            default:
                                kie kieVar3 = kieVar;
                                kieVar3.getClass();
                                wv0 wv0Var3 = wv0Var;
                                wv0Var3.getClass();
                                if (!((Boolean) kieVar3.A.s.q.getValue()).booleanValue()) {
                                    i53.A(e9e.r(kieVar3), null, null, new iie(kieVar3, wv0Var3, zBooleanValue3, null, (byte) 1), 3);
                                }
                                break;
                        }
                        return woiVar;
                    }
                };
                uu5Var.t0(objT4);
            }
            dbg.c(hw0VarA, z4, z5, zBooleanValue, zBooleanValue2, gt5Var, (gt5) objT4, et5Var2, et5Var, et5Var3, ul8.N(-229533572, new ob(z4, obj, (Object) kieVar, (Object) wv0Var, (Object) rkgVar, (byte) 27), uu5Var), uu5Var, ((i3 << 9) & 29360128) | ((i3 << 15) & 234881024) | ((i3 << 12) & 1879048192));
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new o20((Object) wv0Var, (Object) kieVar, (Object) rkgVar, (Object) et5Var, (Object) et5Var2, (Object) et5Var3, (qt5) cz2Var, i, (byte) 5);
        }
    }

    public static final void b(lhe lheVar, boolean z, kie kieVar, et5 et5Var, et5 et5Var2, et5 et5Var3, et5 et5Var4, uu5 uu5Var, int i) {
        int i2;
        pr9 pr9Var;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(802412215);
        int i3 = i | (uu5Var2.g(lheVar) ? 4 : 2) | (uu5Var2.h(z) ? 32 : 16) | (uu5Var2.i(kieVar) ? 256 : 128) | (uu5Var2.i(et5Var) ? 2048 : 1024) | (uu5Var2.i(et5Var2) ? 16384 : 8192) | (uu5Var2.i(et5Var3) ? 131072 : 65536) | (uu5Var2.i(et5Var4) ? 1048576 : 524288);
        if (uu5Var2.Y(i3 & 1, (599187 & i3) != 599186)) {
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            pr9 pr9Var2 = pr9.q;
            sr9 sr9VarF0 = v7h.f0(uu5Var2, pr9Var2);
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
            a7e.o0(ual.d0(R.string.sync_picker_backup_heading, uu5Var2), ual.d0(R.string.sync_picker_backup_sub, uu5Var2), null, uu5Var2, 0, 4);
            jy1 jy1Var = a13.a;
            if (z) {
                uu5Var2.i0(824078243);
                boolean zI = uu5Var2.i(kieVar);
                Object objT = uu5Var2.T();
                if (zI || objT == jy1Var) {
                    objT = new o31(kieVar, (byte) 17);
                    uu5Var2.t0(objT);
                }
                et5 et5Var5 = (et5) objT;
                boolean zI2 = uu5Var2.i(kieVar);
                Object objT2 = uu5Var2.T();
                if (zI2 || objT2 == jy1Var) {
                    objT2 = new o31(kieVar, (byte) 18);
                    uu5Var2.t0(objT2);
                }
                et5 et5Var6 = (et5) objT2;
                boolean zI3 = uu5Var2.i(kieVar);
                Object objT3 = uu5Var2.T();
                if (zI3 || objT3 == jy1Var) {
                    objT3 = new o31(kieVar, (byte) 19);
                    uu5Var2.t0(objT3);
                }
                et5 et5Var7 = (et5) objT3;
                boolean zI4 = uu5Var2.i(kieVar);
                Object objT4 = uu5Var2.T();
                if (zI4 || objT4 == jy1Var) {
                    objT4 = new o31(kieVar, (byte) 20);
                    uu5Var2.t0(objT4);
                }
                i2 = i3;
                pr9Var = pr9Var2;
                jz1.k(lheVar, et5Var5, et5Var6, et5Var7, (et5) objT4, et5Var, et5Var4, ttf.f(pr9Var2, 1.0f), uu5Var2, (i3 & 14) | 12582912 | ((i3 << 6) & 458752) | (i3 & 3670016));
                uu5Var2 = uu5Var2;
                uu5Var2.r(false);
            } else {
                i2 = i3;
                pr9Var = pr9Var2;
                uu5Var2.i0(824672048);
                a7e.f(((i2 >> 6) & 112) | 390, 0, et5Var, uu5Var2, ttf.f(pr9Var, 1.0f), false);
                uu5Var2.r(false);
            }
            ayc.k(uu5Var2, ttf.h(pr9Var, 12.0f));
            boolean zI5 = uu5Var2.i(kieVar);
            Object objT5 = uu5Var2.T();
            if (zI5 || objT5 == jy1Var) {
                objT5 = new q31(kieVar, (byte) 14);
                uu5Var2.t0(objT5);
            }
            gt5 gt5Var = (gt5) objT5;
            boolean zI6 = uu5Var2.i(kieVar);
            Object objT6 = uu5Var2.T();
            if (zI6 || objT6 == jy1Var) {
                objT6 = new o31(kieVar, (byte) 21);
                uu5Var2.t0(objT6);
            }
            et5 et5Var8 = (et5) objT6;
            boolean zI7 = uu5Var2.i(kieVar);
            Object objT7 = uu5Var2.T();
            if (zI7 || objT7 == jy1Var) {
                objT7 = new o31(kieVar, (byte) 22);
                uu5Var2.t0(objT7);
            }
            uu5 uu5Var3 = uu5Var2;
            gk7.f(lheVar, et5Var2, gt5Var, et5Var8, (et5) objT7, et5Var3, ttf.f(pr9Var, 1.0f), uu5Var3, (i2 & 14) | 1572864 | ((i2 >> 9) & 112) | (i2 & 458752));
            uu5Var2 = uu5Var3;
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new pt0(lheVar, z, kieVar, et5Var, et5Var2, et5Var3, et5Var4, i);
        }
    }

    public static final void c(i41 i41Var, gt5 gt5Var, et5 et5Var, uu5 uu5Var, int i) {
        i41 i41Var2;
        uu5Var.k0(69767123);
        int i2 = i | (uu5Var.e(i41Var.ordinal()) ? 4 : 2) | (uu5Var.i(gt5Var) ? 32 : 16) | (uu5Var.i(et5Var) ? 256 : 128);
        byte b = 0;
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            i41Var2 = i41Var;
            qf2.a(et5Var, null, null, 0L, null, null, null, ul8.N(1338030682, new kkg(b, i41Var2, gt5Var), uu5Var), uu5Var, ((i2 >> 6) & 14) | 12582912, 126);
        } else {
            i41Var2 = i41Var;
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new lkg(i41Var2, gt5Var, et5Var, i, (byte) 0);
        }
    }

    public static final void d(int i, uu5 uu5Var, boolean z) {
        uu5Var.k0(-1561336909);
        int i2 = (uu5Var.h(z) ? 4 : 2) | i;
        if (uu5Var.Y(i2 & 1, (i2 & 3) != 2)) {
            Context context = (Context) uu5Var.k(st.b);
            Boolean boolValueOf = Boolean.valueOf(z);
            boolean zI = ((i2 & 14) == 4) | uu5Var.i(context);
            Object objT = uu5Var.T();
            if (zI || objT == a13.a) {
                objT = new g5a(z, context, null);
                uu5Var.t0(objT);
            }
            jn4.h((ut5) objT, uu5Var, boolValueOf);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new x10((byte) 29, i, z);
        }
    }

    public static final void e(i41 i41Var, gt5 gt5Var, et5 et5Var, uu5 uu5Var, int i) {
        i41 i41Var2;
        uu5Var.k0(1184338770);
        int i2 = i | (uu5Var.e(i41Var.ordinal()) ? 4 : 2) | (uu5Var.i(gt5Var) ? 32 : 16) | (uu5Var.i(et5Var) ? 256 : 128);
        byte b = 1;
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            i41Var2 = i41Var;
            qf2.a(et5Var, null, null, 0L, null, null, null, ul8.N(-1842364967, new kkg(b, i41Var2, gt5Var), uu5Var), uu5Var, ((i2 >> 6) & 14) | 12582912, 126);
        } else {
            i41Var2 = i41Var;
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new lkg(i41Var2, gt5Var, et5Var, i, (byte) 1);
        }
    }

    public static final void f(kie kieVar, wv0 wv0Var, rkg rkgVar, uu5 uu5Var, int i) {
        c83 c83Var;
        rg5 my0Var;
        uu5Var.k0(666130100);
        int i2 = (uu5Var.i(kieVar) ? 4 : 2) | i | (uu5Var.e(wv0Var.ordinal()) ? 32 : 16) | (uu5Var.i(rkgVar) ? 256 : 128);
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            kieVar.getClass();
            wv0Var.getClass();
            uy0 uy0Var = kieVar.d;
            cn3 cn3Var = uy0Var.d;
            int iOrdinal = wv0Var.ordinal();
            if (iOrdinal != 1) {
                if (iOrdinal == 2) {
                    my0Var = new my0(uy0Var.c.d, uy0Var, (byte) 0);
                } else if (iOrdinal != 3) {
                    my0Var = new ba0(null, (byte) 7);
                } else {
                    oyc oycVar = uy0Var.b.b;
                    String strName = wv0Var.name();
                    cn3Var.getClass();
                    strName.getClass();
                    c83Var = new c83(oycVar, new k81(cn3Var.a.b(), cn3Var, strName, (byte) 1), new ny0(uy0Var, null, (byte) 1), (byte) 1);
                }
                o7g.h(wv0Var, (xy0) zsk.z(my0Var, null, uu5Var, 48).getValue(), rkgVar.a(wv0Var).b, uu5Var, (i2 >> 3) & 14);
            } else {
                oyc oycVar2 = uy0Var.a.b;
                String strName2 = wv0Var.name();
                cn3Var.getClass();
                strName2.getClass();
                c83Var = new c83(oycVar2, new k81(cn3Var.a.b(), cn3Var, strName2, (byte) 1), new ny0(uy0Var, null, (byte) 0), (byte) 1);
            }
            my0Var = c83Var;
            o7g.h(wv0Var, (xy0) zsk.z(my0Var, null, uu5Var, 48).getValue(), rkgVar.a(wv0Var).b, uu5Var, (i2 >> 3) & 14);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ybg((Object) kieVar, (Object) wv0Var, (Object) rkgVar, i, (byte) 4);
        }
    }

    public static final void g(rkg rkgVar, uu5 uu5Var, int i) {
        uu5Var.k0(1013740436);
        int i2 = (uu5Var.i(rkgVar) ? 4 : 2) | i;
        if (uu5Var.Y(i2 & 1, (i2 & 3) != 2)) {
            c4b c4bVar = (c4b) uu5Var.k(qf2.e);
            boolean z = (c4bVar != null ? c4bVar.h() : 0) > 0;
            boolean zG = uu5Var.g(rkgVar) | uu5Var.h(z);
            Object objT = uu5Var.T();
            if (zG || objT == a13.a) {
                rkgVar.getClass();
                objT = (z || rkgVar.b.isEmpty()) ? tp4.q : ual.a0(fch.w);
                uu5Var.t0(objT);
            }
            lch.b(ech.y, (Set) objT, uu5Var, 6);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new f7e(rkgVar, i, (byte) 8);
        }
    }

    public static final void h(List list, dr6 dr6Var, qfe qfeVar, gce gceVar, uu5 uu5Var, int i) {
        uu5Var.k0(-1540658155);
        int i2 = i | (uu5Var.g(list) ? 4 : 2) | (uu5Var.g(dr6Var) ? 32 : 16) | (uu5Var.g(qfeVar) ? 256 : 128) | (uu5Var.e(gceVar == null ? -1 : gceVar.ordinal()) ? 2048 : 1024);
        if (uu5Var.Y(i2 & 1, (i2 & 1171) != 1170)) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                List list2 = ((fce) obj).c;
                if (list2 == null || !list2.isEmpty()) {
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        if (z6e.Z((ece) it.next(), qfeVar)) {
                            arrayList.add(obj);
                            break;
                        }
                    }
                }
            }
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                fce fceVar = (fce) arrayList.get(i3);
                ayc.k(uu5Var, ttf.h(pr9.q, 22.0f));
                h7e.o(fceVar, dr6Var, gceVar, qfeVar, uu5Var, 8 | (i2 & 112) | ((i2 >> 3) & 896) | ((i2 << 3) & 7168));
            }
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ied((byte) 26, i, (Object) list, (Object) dr6Var, (Object) qfeVar, (Object) gceVar);
        }
    }

    public static final void i(kie kieVar, cyf cyfVar, uu5 uu5Var, int i) {
        int i2;
        String strE0;
        uu5Var.k0(-1032408804);
        if ((i & 6) == 0) {
            i2 = (uu5Var.i(kieVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.g(cyfVar) ? 32 : 16;
        }
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            wv0 wv0Var = (wv0) zsk.B(kieVar.k0, uu5Var).getValue();
            if (wv0Var == null) {
                uu5Var.i0(-229672303);
                uu5Var.r(false);
                strE0 = null;
            } else {
                uu5Var.i0(-229672302);
                strE0 = ual.e0(R.string.backend_signed_in_switch_later, new Object[]{e77.n(wv0Var, uu5Var)}, uu5Var);
                uu5Var.r(false);
            }
            boolean zG = uu5Var.g(strE0) | uu5Var.i(kieVar) | ((i2 & 112) == 32);
            Object objT = uu5Var.T();
            if (zG || objT == a13.a) {
                objT = new rzd(strE0, kieVar, cyfVar, (ja3) null);
                uu5Var.t0(objT);
            }
            jn4.h((ut5) objT, uu5Var, strE0);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new d40((Object) kieVar, (Object) cyfVar, i, (byte) 25);
        }
    }

    public static final void j(kie kieVar, qge qgeVar, et5 et5Var, final et5 et5Var2, final et5 et5Var3, gt5 gt5Var, gce gceVar, wv0 wv0Var, boolean z, gl glVar, uu5 uu5Var, int i) {
        kie kieVar2;
        gl glVar2;
        gl glVar3;
        int i2;
        gl glVar4;
        gl glVar5;
        cyf cyfVar;
        wv0 wv0Var2;
        e4a e4aVar;
        gce gceVar2;
        wv0 wv0Var3;
        e4a e4aVar2;
        e4a e4aVar3;
        jy1 jy1Var;
        boolean z2;
        e4a e4aVar4;
        uu5 uu5Var2 = uu5Var;
        kieVar.getClass();
        qgeVar.getClass();
        et5Var.getClass();
        et5Var2.getClass();
        et5Var3.getClass();
        gt5Var.getClass();
        uu5Var2.k0(1557935914);
        int i3 = i | (uu5Var2.i(kieVar) ? 4 : 2) | (uu5Var2.g(qgeVar) ? 32 : 16) | (uu5Var2.i(et5Var) ? 256 : 128) | (uu5Var2.i(et5Var2) ? 2048 : 1024) | (uu5Var2.i(et5Var3) ? 16384 : 8192) | (uu5Var2.i(gt5Var) ? 131072 : 65536) | (uu5Var2.e(gceVar == null ? -1 : gceVar.ordinal()) ? 1048576 : 524288) | (uu5Var2.e(wv0Var != null ? wv0Var.ordinal() : -1) ? 8388608 : 4194304) | (uu5Var2.h(z) ? 67108864 : 33554432) | 268435456;
        if (uu5Var2.Y(i3 & 1, (i3 & 306783379) != 306783378)) {
            uu5Var2.d0();
            if ((i & 1) == 0 || uu5Var2.D()) {
                wzi wziVarA = zl9.a(uu5Var2);
                pzi pziVarR = d26.R(r1d.a(gl.class), wziVarA, null, (szi) uu5Var2.k(zl9.a), v76.I(wziVarA), uu5Var2);
                uu5Var2 = uu5Var2;
                glVar3 = (gl) pziVarR;
                i2 = i3 & (-1879048193);
            } else {
                uu5Var2.b0();
                i2 = i3 & (-1879048193);
                glVar3 = glVar;
            }
            int i4 = i2;
            uu5Var2.s();
            l6g l6gVar = st.b;
            final Context context = (Context) uu5Var2.k(l6gVar);
            final e4a e4aVarB = zsk.B(kieVar.i0, uu5Var2);
            final e4a e4aVarB2 = zsk.B(kieVar.j0, uu5Var2);
            e4a e4aVarB3 = zsk.B(glVar3.i, uu5Var2);
            e4a e4aVarB4 = zsk.B(glVar3.j, uu5Var2);
            final qfe qfeVarQ = q6e.Q((lhe) e4aVarB.getValue(), (rkg) e4aVarB2.getValue(), (zk) e4aVarB3.getValue(), uu5Var2);
            Object objT = uu5Var2.T();
            jy1 jy1Var2 = a13.a;
            if (objT == jy1Var2) {
                objT = cg5.f(uu5Var2);
            }
            cyf cyfVar2 = (cyf) objT;
            zk zkVar = (zk) e4aVarB3.getValue();
            dj4 dj4Var = (dj4) e4aVarB4.getValue();
            zkVar.getClass();
            dj4Var.getClass();
            cyfVar2.getClass();
            Context context2 = (Context) uu5Var2.k(l6gVar);
            Object objT2 = uu5Var2.T();
            if (objT2 == jy1Var2) {
                objT2 = tl8.B(Boolean.FALSE);
                uu5Var2.t0(objT2);
            }
            e4a e4aVar5 = (e4a) objT2;
            ng ngVar = new ng("application/gzip");
            boolean zI = uu5Var2.i(glVar3);
            Object objT3 = uu5Var2.T();
            if (zI || objT3 == jy1Var2) {
                objT3 = new al(glVar3, (byte) 2);
                uu5Var2.t0(objT3);
            }
            ti8 ti8VarA0 = qgl.a0(ngVar, (gt5) objT3, uu5Var2);
            Object objT4 = uu5Var2.T();
            if (objT4 == jy1Var2) {
                objT4 = jn4.B(uu5Var2);
                uu5Var2.t0(objT4);
            }
            hc3 hc3Var = (hc3) objT4;
            ng ngVar2 = new ng("application/json");
            boolean zI2 = uu5Var2.i(glVar3);
            Object objT5 = uu5Var2.T();
            if (zI2 || objT5 == jy1Var2) {
                objT5 = new al(glVar3, (byte) 3);
                uu5Var2.t0(objT5);
            }
            ti8 ti8VarA1 = qgl.a0(ngVar2, (gt5) objT5, uu5Var2);
            String strD0 = ual.d0(R.string.settings_legacy_backup_export_success, uu5Var2);
            String strD1 = ual.d0(R.string.settings_legacy_backup_export_failed, uu5Var2);
            String strD2 = ual.d0(R.string.settings_legacy_backup_restore_success, uu5Var2);
            String strD3 = ual.d0(R.string.settings_legacy_backup_restore_failed, uu5Var2);
            zp7 zp7Var = zkVar.o;
            boolean zG = uu5Var2.g(zkVar) | uu5Var2.g(strD0) | uu5Var2.g(strD1) | uu5Var2.i(glVar3);
            gl glVar6 = glVar3;
            Object objT6 = uu5Var2.T();
            if (zG || objT6 == jy1Var2) {
                objT6 = new lg0(zkVar, cyfVar2, strD0, strD1, glVar6, null, (byte) 5);
                glVar4 = glVar6;
                cyfVar2 = cyfVar2;
                uu5Var2.t0(objT6);
            } else {
                glVar4 = glVar6;
            }
            jn4.h((ut5) objT6, uu5Var2, zp7Var);
            boolean zG2 = uu5Var2.g(zkVar) | uu5Var2.i(dj4Var) | uu5Var2.g(strD2) | uu5Var2.g(strD3) | uu5Var2.i(glVar4) | uu5Var2.i(hc3Var);
            Object objT7 = uu5Var2.T();
            if (zG2 || objT7 == jy1Var2) {
                cyf cyfVar3 = cyfVar2;
                gl glVar7 = glVar4;
                objT7 = new l45(zkVar, dj4Var, strD2, strD3, glVar7, hc3Var, cyfVar3, (ja3) null);
                glVar5 = glVar7;
                cyfVar = cyfVar3;
                uu5Var2.t0(objT7);
            } else {
                glVar5 = glVar4;
                cyfVar = cyfVar2;
            }
            jn4.h((ut5) objT7, uu5Var2, dj4Var);
            if (((Boolean) e4aVar5.getValue()).booleanValue()) {
                uu5Var2.i0(-523009365);
                Object objT8 = uu5Var2.T();
                if (objT8 == jy1Var2) {
                    objT8 = new ss5(e4aVar5, (byte) 11);
                    uu5Var2.t0(objT8);
                }
                cs4.t((et5) objT8, ul8.N(-40012377, new kj4(glVar5, e4aVar5, (byte) 14), uu5Var2), null, ul8.N(-215134679, new iu(e4aVar5, (byte) 2), uu5Var2), wpa.x, wpa.y, null, null, uu5Var2, 1772598, 404);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(-522147348);
                uu5Var2.r(false);
            }
            boolean z3 = (dj4Var instanceof cj4) || (dj4Var instanceof wi4);
            boolean zH = uu5Var2.h(z3) | uu5Var2.g(ti8VarA0) | uu5Var2.g(ti8VarA1);
            Object objT9 = uu5Var2.T();
            if (zH || objT9 == jy1Var2) {
                objT9 = new qp7(z3, new sm4(ti8VarA0, context2, ti8VarA1, (byte) 12), new ss5(e4aVar5, (byte) 12));
                uu5Var2.t0(objT9);
            }
            qp7 qp7Var = (qp7) objT9;
            Object[] objArr = new Object[0];
            Object objT10 = uu5Var2.T();
            if (objT10 == jy1Var2) {
                objT10 = new neg((byte) 5);
                uu5Var2.t0(objT10);
            }
            e4a e4aVar6 = (e4a) bf3.W(objArr, (et5) objT10, uu5Var2, 48);
            lhe lheVar = (lhe) e4aVarB.getValue();
            zk zkVar2 = (zk) e4aVarB3.getValue();
            boolean zG3 = uu5Var2.g(e4aVar6) | ((i4 & 112) == 32);
            Object objT11 = uu5Var2.T();
            if (zG3 || objT11 == jy1Var2) {
                objT11 = new ghe(qgeVar, e4aVar6, (byte) 25);
                uu5Var2.t0(objT11);
            }
            et5 et5Var4 = (et5) objT11;
            et5 et5Var5 = qgeVar.a;
            et5 et5Var6 = qgeVar.b;
            et5 et5Var7 = qgeVar.c;
            gt5 gt5Var2 = qgeVar.d;
            gt5 gt5Var3 = qgeVar.e;
            et5 et5Var8 = qgeVar.f;
            et5 et5Var9 = qgeVar.g;
            et5 et5Var10 = qgeVar.h;
            et5 et5Var11 = qgeVar.i;
            et5 et5Var12 = qgeVar.j;
            et5 et5Var13 = qgeVar.k;
            et5 et5Var14 = qgeVar.l;
            et5 et5Var15 = qgeVar.m;
            et5Var4.getClass();
            qge qgeVar2 = new qge(et5Var5, et5Var6, et5Var7, gt5Var2, gt5Var3, et5Var8, et5Var9, et5Var10, et5Var11, et5Var12, et5Var13, et5Var14, et5Var15, et5Var4);
            int i5 = i4 & 14;
            uu5 uu5Var3 = uu5Var2;
            final dr6 dr6VarP = q6e.P(kieVar, glVar5, lheVar, zkVar2, qfeVarQ, qgeVar2, null, qp7Var, uu5Var3, i5, 64);
            gl glVar8 = glVar5;
            final kie kieVar3 = kieVar;
            Object objT12 = uu5Var3.T();
            ja3 ja3Var = null;
            if (objT12 == jy1Var2) {
                objT12 = tl8.B(ja3Var);
                uu5Var3.t0(objT12);
            }
            final e4a e4aVar7 = (e4a) objT12;
            Object objT13 = uu5Var3.T();
            if (objT13 == jy1Var2) {
                objT13 = tl8.B(Boolean.FALSE);
                uu5Var3.t0(objT13);
            }
            e4a e4aVar8 = (e4a) objT13;
            wv0 wv0Var4 = ((rkg) e4aVarB2.getValue()).a;
            Object[] objArr2 = new Object[0];
            boolean z4 = (i4 & 234881024) == 67108864;
            Object objT14 = uu5Var3.T();
            if (z4 || objT14 == jy1Var2) {
                objT14 = new n31((byte) 2, z);
                uu5Var3.t0(objT14);
            }
            final e4a e4aVar9 = (e4a) bf3.W(objArr2, (et5) objT14, uu5Var3, 0);
            bch bchVar = (bch) uu5Var3.k(lch.a);
            Boolean bool = (Boolean) e4aVar9.getValue();
            bool.getClass();
            boolean zG4 = uu5Var3.g(e4aVar9) | uu5Var3.i(bchVar);
            Object objT15 = uu5Var3.T();
            if (zG4 || objT15 == jy1Var2) {
                objT15 = new lhg((byte) 3, ja3Var, bchVar, e4aVar9);
                uu5Var3.t0(objT15);
            }
            jn4.h((ut5) objT15, uu5Var3, bool);
            g((rkg) e4aVarB2.getValue(), uu5Var3, 0);
            boolean z5 = (i4 & 29360128) == 8388608;
            Object objT16 = uu5Var3.T();
            if (z5 || objT16 == jy1Var2) {
                wv0Var2 = wv0Var;
                objT16 = new sbe((byte) 21, ja3Var, (Object) wv0Var2, (Object) e4aVar8);
                uu5Var3.t0(objT16);
            } else {
                wv0Var2 = wv0Var;
            }
            jn4.h((ut5) objT16, uu5Var3, wv0Var2);
            boolean zG5 = ((i4 & 3670016) == 1048576) | uu5Var3.g(e4aVar6) | uu5Var3.e(wv0Var4.ordinal());
            Object objT17 = uu5Var3.T();
            if (zG5 || objT17 == jy1Var2) {
                e4aVar = e4aVar8;
                gceVar2 = gceVar;
                y7a y7aVar = new y7a((Object) gceVar2, (Object) wv0Var4, (Object) e4aVar6, (Object) e4aVar7, (ja3) null, (byte) 18);
                wv0Var3 = wv0Var4;
                e4aVar2 = e4aVar6;
                uu5Var3.t0(y7aVar);
                objT17 = y7aVar;
            } else {
                e4aVar2 = e4aVar6;
                wv0Var3 = wv0Var4;
                gceVar2 = gceVar;
                e4aVar = e4aVar8;
            }
            jn4.h((ut5) objT17, uu5Var3, gceVar2);
            String str = ((lhe) e4aVarB.getValue()).v0;
            boolean zI3 = uu5Var3.i(glVar8);
            Object objT18 = uu5Var3.T();
            byte b = 17;
            if (zI3 || objT18 == jy1Var2) {
                objT18 = new tf1(glVar8, ja3Var, b);
                uu5Var3.t0(objT18);
            }
            jn4.h((ut5) objT18, uu5Var3, str);
            String str2 = ((lhe) e4aVarB.getValue()).v0;
            final boolean z6 = !(str2 == null || xcg.X0(str2));
            boolean z7 = ((rkg) e4aVarB2.getValue()).c;
            final e4a e4aVarZ = zsk.z(kieVar3.q0, deb.v, uu5Var3, 48);
            e4a e4aVarZ2 = zsk.z(kieVar3.p0, Boolean.FALSE, uu5Var3, 48);
            Object objT19 = uu5Var3.T();
            if (objT19 == jy1Var2) {
                objT19 = tl8.B(ja3Var);
                uu5Var3.t0(objT19);
            }
            final e4a e4aVar10 = (e4a) objT19;
            v2 v2Var = ((rkg) e4aVarB2.getValue()).b;
            ArrayList arrayList = new ArrayList();
            for (Object obj : v2Var) {
                hw0 hw0Var = (hw0) obj;
                hw0Var.getClass();
                if (hw0Var.b()) {
                    arrayList.add(obj);
                }
            }
            final ArrayList arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
            int size = arrayList.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj2 = arrayList.get(i6);
                i6++;
                arrayList2.add(((hw0) obj2).a);
                ja3Var = ja3Var;
            }
            ja3 ja3Var2 = ja3Var;
            Object objT20 = uu5Var3.T();
            if (objT20 == jy1Var2) {
                objT20 = tl8.B(ja3Var2);
                uu5Var3.t0(objT20);
            }
            final e4a e4aVar11 = (e4a) objT20;
            Object objT21 = uu5Var3.T();
            if (objT21 == jy1Var2) {
                objT21 = tl8.B(ja3Var2);
                uu5Var3.t0(objT21);
            }
            e4a e4aVar12 = (e4a) objT21;
            boolean z8 = ((rkg) e4aVarB2.getValue()).a(wv0Var3).f;
            Object objT22 = uu5Var3.T();
            if (objT22 == jy1Var2) {
                objT22 = tl8.B(ja3Var2);
                uu5Var3.t0(objT22);
            }
            final e4a e4aVar13 = (e4a) objT22;
            Object[] objArr3 = new Object[0];
            Object objT23 = uu5Var3.T();
            final wv0 wv0Var5 = wv0Var3;
            if (objT23 == jy1Var2) {
                objT23 = new neg((byte) 6);
                uu5Var3.t0(objT23);
            }
            e4a e4aVar14 = (e4a) bf3.W(objArr3, (et5) objT23, uu5Var3, 48);
            Boolean boolValueOf = Boolean.valueOf(z8);
            boolean zH2 = uu5Var3.h(z8) | uu5Var3.g(e4aVar14) | uu5Var3.e(wv0Var5.ordinal());
            Object objT24 = uu5Var3.T();
            if (zH2 || objT24 == jy1Var2) {
                objT24 = new rzd(z8, e4aVar13, wv0Var5, e4aVar14, (ja3) null);
                uu5Var3.t0(objT24);
            }
            jn4.h((ut5) objT24, uu5Var3, boolValueOf);
            Object objT25 = uu5Var3.T();
            if (objT25 == jy1Var2) {
                objT25 = jn4.B(uu5Var3);
                uu5Var3.t0(objT25);
            }
            final hc3 hc3Var2 = (hc3) objT25;
            String strE0 = ual.e0(R.string.backend_switch_wait, new Object[]{e77.n(wv0Var5, uu5Var3)}, uu5Var3);
            boolean zI4 = uu5Var3.i(hc3Var2) | uu5Var3.g(strE0);
            Object objT26 = uu5Var3.T();
            if (zI4 || objT26 == jy1Var2) {
                objT26 = new jme(hc3Var2, cyfVar, strE0, (byte) 1);
                uu5Var3.t0(objT26);
            }
            et5 et5Var16 = (et5) objT26;
            uu5Var3.i0(-1767044739);
            ws4 ws4Var = wv0.z;
            int iQ = kk8.Q(rl2.t0(ws4Var, 10));
            if (iQ < 16) {
                iQ = 16;
            }
            final LinkedHashMap linkedHashMap = new LinkedHashMap(iQ);
            for (g2 g2Var = new g2(ws4Var); g2Var.hasNext(); g2Var = g2Var) {
                Object next = g2Var.next();
                linkedHashMap.put(next, ual.e0(R.string.backend_switch_wait, new Object[]{e77.n((wv0) next, uu5Var3)}, uu5Var3));
            }
            uu5Var3.r(false);
            i(kieVar3, cyfVar, uu5Var3, i5 | 48);
            String strD4 = ual.d0(R.string.error_generic_suggestion, uu5Var3);
            boolean zI5 = uu5Var3.i(kieVar3) | uu5Var3.g(strE0) | uu5Var3.g(strD4);
            Object objT27 = uu5Var3.T();
            if (zI5 || objT27 == jy1Var2) {
                y7a y7aVar2 = new y7a((Object) kieVar3, cyfVar, strE0, strD4, (ja3) null, (byte) 19);
                e4aVar3 = e4aVar12;
                kieVar3 = kieVar3;
                uu5Var3.t0(y7aVar2);
                objT27 = y7aVar2;
            } else {
                e4aVar3 = e4aVar12;
            }
            jn4.h((ut5) objT27, uu5Var3, kieVar3);
            boolean zI6 = uu5Var3.i(kieVar3) | uu5Var3.i(context);
            Object objT28 = uu5Var3.T();
            if (zI6 || objT28 == jy1Var2) {
                objT28 = new fhe(kieVar3, context, ja3Var2, (byte) 1);
                uu5Var3.t0(objT28);
            }
            woi woiVar = woi.a;
            jn4.h((ut5) objT28, uu5Var3, woiVar);
            boolean zI7 = uu5Var3.i(kieVar3);
            Object objT29 = uu5Var3.T();
            if (zI7 || objT29 == jy1Var2) {
                objT29 = new y31((byte) 2, null, kieVar3);
                uu5Var3.t0(objT29);
            }
            jn4.h((ut5) objT29, uu5Var3, woiVar);
            pg pgVar = new pg((byte) 4);
            boolean zI8 = uu5Var3.i(kieVar3);
            Object objT30 = uu5Var3.T();
            if (zI8 || objT30 == jy1Var2) {
                objT30 = new q31(kieVar3, (byte) 8);
                uu5Var3.t0(objT30);
            }
            final ti8 ti8VarA2 = qgl.a0(pgVar, (gt5) objT30, uu5Var3);
            pg pgVar2 = new pg((byte) 0);
            boolean zI9 = uu5Var3.i(kieVar3);
            Object objT31 = uu5Var3.T();
            if (zI9 || objT31 == jy1Var2) {
                objT31 = new q31(kieVar3, (byte) 9);
                uu5Var3.t0(objT31);
            }
            final ti8 ti8VarA3 = qgl.a0(pgVar2, (gt5) objT31, uu5Var3);
            final lqd lqdVarA0 = bf3.a0(uu5Var3);
            final wch wchVarA0 = h6e.A0(ech.y, !lqdVarA0.h.a(), false, null, uu5Var3, 6, 12);
            boolean zBooleanValue = ((Boolean) uu5Var3.k(n86.a)).booleanValue();
            pr9 pr9Var = pr9.q;
            sr9 sr9VarD = ttf.d(pr9Var, 1.0f);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode = Long.hashCode(uu5Var3.U);
            scb scbVarM = uu5Var3.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var3, sr9VarD);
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
            final e4a e4aVar15 = e4aVar;
            e4a e4aVar16 = e4aVar3;
            final e4a e4aVar17 = e4aVar2;
            final cyf cyfVar4 = cyfVar;
            m26.b(n86.q(uu5Var3), lqdVarA0, ul8.N(-90388574, new wh(zBooleanValue, et5Var, e4aVar9), uu5Var3), v76.w(ttf.d(pr9Var, 1.0f), ((pl8) uu5Var3.k(sl8.a)).a.n, qt.e), ul8.N(937012796, new wt5() { // from class: fkg
                @Override // defpackage.wt5
                public final Object n(Object obj3, Object obj4, Object obj5, Object obj6) {
                    kie kieVar4;
                    kie kieVar5;
                    cf4 cf4Var = (cf4) obj4;
                    uu5 uu5Var4 = (uu5) obj5;
                    int iIntValue = ((Integer) obj6).intValue();
                    ((do2) obj3).getClass();
                    if ((iIntValue & 48) == 0) {
                        iIntValue |= uu5Var4.d(cf4Var.q) ? 32 : 16;
                    }
                    if (uu5Var4.Y(iIntValue & 1, (iIntValue & 145) != 144)) {
                        pr9 pr9Var2 = pr9.q;
                        sr9 sr9VarH0 = leg.H0(bf3.c0(ttf.d(pr9Var2, 1.0f), lqdVarA0, true), 16.0f, 0.0f, 2);
                        be0 be0Var = jn4.c;
                        bo2 bo2VarA = zn2.a(be0Var, xe8.G, uu5Var4, 0);
                        int iHashCode2 = Long.hashCode(uu5Var4.U);
                        scb scbVarM2 = uu5Var4.m();
                        sr9 sr9VarF1 = v7h.f0(uu5Var4, sr9VarH0);
                        u03.d.getClass();
                        uu5Var4.m0();
                        boolean z9 = uu5Var4.T;
                        za7 za7Var = ci7.l0;
                        if (z9) {
                            uu5Var4.l(za7Var);
                        } else {
                            uu5Var4.w0();
                        }
                        e00 e00Var = akd.y;
                        tl8.P(e00Var, uu5Var4, bo2VarA);
                        e00 e00Var2 = akd.x;
                        tl8.P(e00Var2, uu5Var4, scbVarM2);
                        Integer numValueOf = Integer.valueOf(iHashCode2);
                        e00 e00Var3 = akd.z;
                        tl8.P(e00Var3, uu5Var4, numValueOf);
                        tl8.K(uu5Var4);
                        e00 e00Var4 = akd.w;
                        tl8.P(e00Var4, uu5Var4, sr9VarF1);
                        pg1 pg1Var = xe8.H;
                        sr9 sr9VarE = bv3.e(ttf.v(new tk6(pg1Var), 0.0f, ((ih) uu5Var4.k(v8k.e)).c, 1), null, 3);
                        bo2 bo2VarA2 = zn2.a(be0Var, pg1Var, uu5Var4, 48);
                        int iHashCode3 = Long.hashCode(uu5Var4.U);
                        scb scbVarM3 = uu5Var4.m();
                        sr9 sr9VarF2 = v7h.f0(uu5Var4, sr9VarE);
                        uu5Var4.m0();
                        if (uu5Var4.T) {
                            uu5Var4.l(za7Var);
                        } else {
                            uu5Var4.w0();
                        }
                        tl8.P(e00Var, uu5Var4, bo2VarA2);
                        tl8.P(e00Var2, uu5Var4, scbVarM3);
                        tb2.x(iHashCode3, uu5Var4, e00Var3, uu5Var4);
                        tl8.P(e00Var4, uu5Var4, sr9VarF2);
                        ayc.k(uu5Var4, ttf.h(pr9Var2, 12.0f + cf4Var.q + 0.0f));
                        e4a e4aVar18 = e4aVar9;
                        boolean zG6 = uu5Var4.g(e4aVar18);
                        Object objT32 = uu5Var4.T();
                        jy1 jy1Var3 = a13.a;
                        if (zG6 || objT32 == jy1Var3) {
                            objT32 = new t7g(e4aVar18, (byte) 5);
                            uu5Var4.t0(objT32);
                        }
                        h6e.T(wchVarA0, null, 0.0f, (et5) objT32, uu5Var4, 384, 2);
                        a7e.o0(ual.d0(R.string.sync_picker_group_heading, uu5Var4), ual.d0(R.string.backend_grid_hint, uu5Var4), ttf.f(pr9Var2, 1.0f), uu5Var4, 384, 0);
                        e4a e4aVar19 = e4aVarB2;
                        rkg rkgVar = (rkg) e4aVar19.getValue();
                        ArrayList arrayList3 = arrayList2;
                        int size2 = arrayList3.size();
                        e4a e4aVar20 = e4aVarZ;
                        Set set = size2 >= 2 ? (Set) e4aVar20.getValue() : deb.v;
                        boolean zG7 = uu5Var4.g(e4aVar19);
                        wv0 wv0Var6 = wv0Var5;
                        boolean zE = zG7 | uu5Var4.e(wv0Var6.ordinal());
                        e4a e4aVar21 = e4aVar13;
                        boolean zG8 = zE | uu5Var4.g(e4aVar21);
                        kie kieVar6 = kieVar3;
                        boolean zI10 = zG8 | uu5Var4.i(kieVar6);
                        hc3 hc3Var3 = hc3Var2;
                        boolean zI11 = zI10 | uu5Var4.i(hc3Var3);
                        LinkedHashMap linkedHashMap2 = linkedHashMap;
                        boolean zI12 = zI11 | uu5Var4.i(linkedHashMap2);
                        Object objT33 = uu5Var4.T();
                        if (zI12 || objT33 == jy1Var3) {
                            objT33 = new pkg(wv0Var6, kieVar6, hc3Var3, e4aVar19, e4aVar21, e4aVar11, cyfVar4, linkedHashMap2);
                            kieVar4 = kieVar6;
                            uu5Var4.t0(objT33);
                        } else {
                            kieVar4 = kieVar6;
                        }
                        gt5 gt5Var4 = (gt5) ((fu5) objT33);
                        e4a e4aVar22 = e4aVar17;
                        boolean zG9 = uu5Var4.g(e4aVar22);
                        Object objT34 = uu5Var4.T();
                        if (zG9 || objT34 == jy1Var3) {
                            objT34 = new axe(e4aVar22, (byte) 16);
                            uu5Var4.t0(objT34);
                        }
                        gt5 gt5Var5 = (gt5) objT34;
                        boolean zI13 = uu5Var4.i(kieVar4);
                        Object objT35 = uu5Var4.T();
                        if (zI13 || objT35 == jy1Var3) {
                            kie kieVar7 = kieVar4;
                            objT35 = new kne(1, kieVar7, kie.class, "signIn", "signIn(Lcom/cinopsys/movieshows/core/common/Backend;)V", 0, (byte) 15);
                            kieVar5 = kieVar7;
                            uu5Var4.t0(objT35);
                        } else {
                            kieVar5 = kieVar4;
                        }
                        rpe.e(rkgVar, set, gt5Var4, gt5Var5, (gt5) ((fu5) objT35), ttf.f(pr9Var2, 1.0f), uu5Var4, 196608);
                        uu5 uu5Var5 = uu5Var4;
                        int size3 = arrayList3.size();
                        e4a e4aVar23 = e4aVar7;
                        if (size3 >= 2) {
                            bvc.p(22.0f, -2052001205, uu5Var5, uu5Var5, pr9Var2);
                            Set set2 = (Set) e4aVar20.getValue();
                            boolean z10 = ((Boolean) e4aVar15.getValue()).booleanValue() || ((gce) e4aVar23.getValue()) == gce.g0;
                            boolean zI14 = uu5Var5.i(kieVar5);
                            Object objT36 = uu5Var5.T();
                            if (zI14 || objT36 == jy1Var3) {
                                objT36 = new x31(kieVar5, e4aVar10, (byte) 1);
                                uu5Var5.t0(objT36);
                            }
                            jz1.h(arrayList3, set2, z10, (ut5) objT36, null, uu5Var5, 0);
                            uu5Var5 = uu5Var5;
                            uu5Var5.r(false);
                        } else {
                            uu5Var5.i0(-2051563950);
                            uu5Var5.r(false);
                        }
                        List list = ege.d;
                        gce gceVar3 = (gce) e4aVar23.getValue();
                        dr6 dr6Var = dr6VarP;
                        qfe qfeVar = qfeVarQ;
                        qkg.h(list, dr6Var, qfeVar, gceVar3, uu5Var5, 0);
                        ayc.k(uu5Var5, ttf.h(pr9Var2, 22.0f));
                        e4a e4aVar24 = e4aVarB;
                        lhe lheVar2 = (lhe) e4aVar24.getValue();
                        boolean zI15 = uu5Var5.i(kieVar5);
                        ti8 ti8Var = ti8VarA2;
                        boolean zI16 = zI15 | uu5Var5.i(ti8Var);
                        Object objT37 = uu5Var5.T();
                        if (zI16 || objT37 == jy1Var3) {
                            objT37 = new ghe(kieVar5, ti8Var, (byte) 24);
                            uu5Var5.t0(objT37);
                        }
                        et5 et5Var17 = (et5) objT37;
                        ti8 ti8Var2 = ti8VarA3;
                        boolean zI17 = uu5Var5.i(ti8Var2);
                        Context context3 = context;
                        boolean zI18 = zI17 | uu5Var5.i(context3);
                        Object objT38 = uu5Var5.T();
                        if (zI18 || objT38 == jy1Var3) {
                            objT38 = new s31(ti8Var2, context3, (byte) 2);
                            uu5Var5.t0(objT38);
                        }
                        uu5 uu5Var6 = uu5Var5;
                        qkg.b(lheVar2, z6, kieVar5, et5Var17, (et5) objT38, et5Var2, et5Var3, uu5Var6, 0);
                        qkg.h(ege.i, dr6Var, qfeVar, (gce) e4aVar23.getValue(), uu5Var6, 0);
                        qkg.d(0, uu5Var6, ((lhe) e4aVar24.getValue()).H0);
                        ayc.k(uu5Var6, ttf.h(pr9Var2, 80.0f));
                        uu5Var6.r(true);
                        uu5Var6.r(true);
                    } else {
                        uu5Var4.b0();
                    }
                    return woi.a;
                }
            }, uu5Var), uu5Var, 24960);
            ick.b(cyfVar4, yn1.a.a(pr9Var, xe8.B), uu5Var, 6, 0);
            uu5Var.r(true);
            lhe lheVar2 = (lhe) e4aVarB.getValue();
            rkg rkgVar = (rkg) e4aVarB2.getValue();
            wv0 wv0Var6 = (wv0) e4aVar11.getValue();
            Object objT32 = uu5Var.T();
            if (objT32 == jy1Var2) {
                objT32 = new axe(e4aVar11, (byte) 13);
                uu5Var.t0(objT32);
            }
            gt5 gt5Var4 = (gt5) objT32;
            wv0 wv0Var7 = (wv0) e4aVar17.getValue();
            boolean zG6 = uu5Var.g(e4aVar17);
            Object objT33 = uu5Var.T();
            if (zG6 || objT33 == jy1Var2) {
                objT33 = new axe(e4aVar17, (byte) 14);
                uu5Var.t0(objT33);
            }
            gt5 gt5Var5 = (gt5) objT33;
            wv0 wv0Var8 = (wv0) e4aVar16.getValue();
            Object objT34 = uu5Var.T();
            if (objT34 == jy1Var2) {
                objT34 = new axe(e4aVar16, (byte) 15);
                uu5Var.t0(objT34);
            }
            gt5 gt5Var6 = (gt5) objT34;
            wv0 wv0Var9 = (wv0) e4aVar13.getValue();
            boolean zG7 = uu5Var.g(e4aVar13);
            Object objT35 = uu5Var.T();
            if (zG7 || objT35 == jy1Var2) {
                objT35 = new axe(e4aVar13, (byte) 17);
                uu5Var.t0(objT35);
            }
            k(kieVar, lheVar2, rkgVar, wv0Var6, gt5Var4, wv0Var7, gt5Var5, wv0Var8, gt5Var6, wv0Var9, (gt5) objT35, et5Var16, dr6VarP, qfeVarQ, (gce) e4aVar7.getValue(), gt5Var, uu5Var, i5 | 100687872, i4 & 458752);
            kieVar2 = kieVar;
            uu5Var2 = uu5Var;
            if (((Boolean) e4aVar9.getValue()).booleanValue()) {
                uu5Var2.i0(-1766829453);
                boolean zG8 = uu5Var2.g(e4aVar9);
                Object objT36 = uu5Var2.T();
                jy1Var = jy1Var2;
                if (zG8 || objT36 == jy1Var) {
                    objT36 = new t7g(e4aVar9, (byte) 6);
                    uu5Var2.t0(objT36);
                }
                z2 = false;
                jlg.j(wv0Var5, (et5) objT36, uu5Var2, 0);
            } else {
                jy1Var = jy1Var2;
                z2 = false;
                uu5Var2.i0(1062931960);
            }
            uu5Var2.r(z2);
            wv0 wv0Var10 = (wv0) e4aVar10.getValue();
            if (wv0Var10 == null) {
                uu5Var2.i0(1063063554);
                uu5Var2.r(z2);
            } else {
                uu5Var2.i0(1063063555);
                boolean zBooleanValue2 = ((Boolean) e4aVarZ2.getValue()).booleanValue();
                boolean zI10 = uu5Var2.i(kieVar2) | uu5Var2.e(wv0Var10.ordinal());
                Object objT37 = uu5Var2.T();
                if (zI10 || objT37 == jy1Var) {
                    e4aVar4 = e4aVar10;
                    objT37 = new etd((Object) kieVar2, (Object) wv0Var10, (Object) e4aVar4, (byte) 18);
                    uu5Var2.t0(objT37);
                } else {
                    e4aVar4 = e4aVar10;
                }
                et5 et5Var17 = (et5) objT37;
                Object objT38 = uu5Var2.T();
                if (objT38 == jy1Var) {
                    objT38 = new t7g(e4aVar4, (byte) 7);
                    uu5Var2.t0(objT38);
                }
                u6e.f(wv0Var10, zBooleanValue2, et5Var17, (et5) objT38, uu5Var2, 3072);
                uu5Var2.r(z2);
            }
            glVar2 = glVar8;
        } else {
            kieVar2 = kieVar;
            uu5Var2.b0();
            glVar2 = glVar;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new oa2(kieVar2, qgeVar, et5Var, et5Var2, et5Var3, gt5Var, gceVar, wv0Var, z, glVar2, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r0v32 */
    /* JADX WARN: Type inference failed for: r0v41 */
    /* JADX WARN: Type inference failed for: r0v42 */
    /* JADX WARN: Type inference failed for: r0v43, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v68 */
    /* JADX WARN: Type inference failed for: r1v39 */
    /* JADX WARN: Type inference failed for: r1v40 */
    /* JADX WARN: Type inference failed for: r1v49 */
    /* JADX WARN: Type inference failed for: r1v50 */
    /* JADX WARN: Type inference failed for: r1v58 */
    /* JADX WARN: Type inference failed for: r1v59 */
    /* JADX WARN: Type inference failed for: r5v10, types: [uu5] */
    /* JADX WARN: Type inference failed for: r5v12, types: [uu5] */
    /* JADX WARN: Type inference failed for: r5v13, types: [uu5] */
    /* JADX WARN: Type inference failed for: r5v14, types: [uu5] */
    /* JADX WARN: Type inference failed for: r5v16, types: [uu5] */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v4, types: [uu5] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v26 */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r6v28 */
    /* JADX WARN: Type inference failed for: r6v29 */
    /* JADX WARN: Type inference failed for: r6v30 */
    /* JADX WARN: Type inference failed for: r6v37 */
    /* JADX WARN: Type inference failed for: r6v38 */
    /* JADX WARN: Type inference failed for: r7v17, types: [uu5] */
    /* JADX WARN: Type inference failed for: r7v20, types: [uu5] */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v6, types: [boolean, byte, int] */
    public static final void k(kie kieVar, lhe lheVar, final rkg rkgVar, final wv0 wv0Var, final gt5 gt5Var, final wv0 wv0Var2, final gt5 gt5Var2, final wv0 wv0Var3, final gt5 gt5Var3, final wv0 wv0Var4, final gt5 gt5Var4, final et5 et5Var, final dr6 dr6Var, qfe qfeVar, final gce gceVar, final gt5 gt5Var5, uu5 uu5Var, final int i, final int i2) {
        int i3;
        int i4;
        lhe lheVar2;
        kie kieVar2;
        final qfe qfeVar2;
        ?? r5;
        iz0 iz0Var;
        Object gkgVar;
        int i5;
        uu5 uu5Var2;
        kie kieVar3;
        final kie kieVar4;
        boolean z;
        gt5 gt5Var6;
        et5 et5Var2;
        final ?? r9;
        ?? r6;
        final wv0 wv0Var5;
        Object obj;
        boolean z2;
        rkg rkgVar2;
        ?? r0;
        final kie kieVar5;
        ?? r7;
        byte b;
        ?? r8;
        Object obj2;
        rkg rkgVar3 = rkgVar;
        uu5Var.k0(-104774604);
        if ((i & 6) == 0) {
            i3 = i | (uu5Var.i(kieVar) ? 4 : 2);
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= uu5Var.g(lheVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= uu5Var.i(rkgVar3) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= uu5Var.e(wv0Var == null ? -1 : wv0Var.ordinal()) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= uu5Var.i(gt5Var) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i3 |= uu5Var.e(wv0Var2 == null ? -1 : wv0Var2.ordinal()) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i3 |= uu5Var.i(gt5Var2) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= uu5Var.e(wv0Var3 == null ? -1 : wv0Var3.ordinal()) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i3 |= uu5Var.i(gt5Var3) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            i3 |= uu5Var.e(wv0Var4 == null ? -1 : wv0Var4.ordinal()) ? 536870912 : 268435456;
        }
        int i6 = i3;
        if ((i2 & 6) == 0) {
            i4 = i2 | (uu5Var.i(gt5Var4) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= uu5Var.i(et5Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= (i2 & 512) == 0 ? uu5Var.g(dr6Var) : uu5Var.i(dr6Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= (i2 & 4096) == 0 ? uu5Var.g(qfeVar) : uu5Var.i(qfeVar) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= uu5Var.e(gceVar != null ? gceVar.ordinal() : -1) ? 16384 : 8192;
        }
        if ((i2 & 196608) == 0) {
            i4 |= uu5Var.i(gt5Var5) ? 131072 : 65536;
        }
        if (uu5Var.Y(i6 & 1, ((306783379 & i6) == 306783378 && (i4 & 74899) == 74898) ? false : true)) {
            jy1 jy1Var = a13.a;
            if (wv0Var == null) {
                uu5Var.i0(1101598356);
                uu5Var.r(false);
                kieVar4 = kieVar;
                jy1Var = jy1Var;
                r9 = 0;
                i6 = i6;
                r6 = uu5Var;
            } else {
                uu5Var.i0(1101598357);
                hw0 hw0VarA = rkgVar.a(wv0Var);
                boolean z3 = wv0Var == rkgVar3.a;
                boolean z4 = hw0VarA.d;
                boolean z5 = z3;
                iz0 iz0Var2 = iz0.u;
                if (z4) {
                    iz0Var = iz0.t;
                } else {
                    iz0Var = z5 ? iz0.q : iz0Var2;
                }
                int i7 = i6 & 57344;
                int i8 = i4 & 112;
                boolean zE = (i7 == 16384) | uu5Var.e(wv0Var.ordinal()) | uu5Var.i(rkgVar3) | uu5Var.i(kieVar) | (i8 == 32);
                Object objT = uu5Var.T();
                if (zE || objT == jy1Var) {
                    i5 = i8;
                    uu5Var2 = uu5Var;
                    gkgVar = new gkg(gt5Var, wv0Var, rkgVar3, kieVar, et5Var);
                    rkgVar3 = rkgVar3;
                    kieVar3 = kieVar;
                    uu5Var2.t0(gkgVar);
                } else {
                    i5 = i8;
                    gkgVar = objT;
                    uu5Var2 = uu5Var;
                    kieVar3 = kieVar;
                }
                et5 et5Var3 = (et5) gkgVar;
                if (iz0Var == iz0Var2) {
                    uu5Var2.i0(-2030384665);
                    boolean zI = (i7 == 16384) | uu5Var2.i(rkgVar3) | (i5 == 32) | uu5Var2.i(kieVar3) | uu5Var2.e(wv0Var.ordinal());
                    Object objT2 = uu5Var2.T();
                    if (zI || objT2 == jy1Var) {
                        kie kieVar6 = kieVar3;
                        gt5Var6 = gt5Var;
                        gkg gkgVar2 = new gkg(gt5Var6, rkgVar3, et5Var, kieVar6, wv0Var);
                        kieVar4 = kieVar6;
                        uu5Var2.t0(gkgVar2);
                        objT2 = gkgVar2;
                    } else {
                        kieVar4 = kieVar3;
                        gt5Var6 = gt5Var;
                    }
                    z = false;
                    uu5Var2.r(false);
                    et5Var2 = (et5) objT2;
                } else {
                    kieVar4 = kieVar3;
                    z = false;
                    gt5Var6 = gt5Var;
                    uu5Var2.i0(-2030202695);
                    uu5Var2.r(false);
                    et5Var2 = null;
                }
                boolean z6 = i7 == 16384 ? true : z;
                Object objT3 = uu5Var2.T();
                if (z6 || objT3 == jy1Var) {
                    objT3 = new fxe(gt5Var6, (byte) 26);
                    uu5Var2.t0(objT3);
                }
                boolean z7 = z;
                uu5 uu5Var3 = uu5Var2;
                u6e.c(wv0Var, iz0Var, et5Var3, et5Var2, (et5) objT3, uu5Var3, 0);
                uu5Var3.r(z7);
                r6 = uu5Var3;
                r9 = z7;
            }
            if (wv0Var4 == null) {
                r6.i0(1102608615);
                r6.r(r9);
            } else {
                r6.i0(1102608616);
                kieVar4.getClass();
                ir7 ir7Var = kieVar4.t;
                ir7Var.getClass();
                ur7 ur7Var = ir7Var.b;
                ur7Var.getClass();
                int iIntValue = ((Number) zsk.z(jn4.D(((CinopsysDatabase) jk8.R(wv0Var4, ur7Var.a)).U().a, new String[]{"watch_history"}, new mqi(2, null, (byte) 14)), Integer.valueOf((int) r9), r6, 48).getValue()).intValue();
                int i9 = i4 & 14;
                int i10 = (i9 == 4 ? 1 : r9) | (r6.i(kieVar4) ? 1 : 0) | (r6.e(wv0Var4.ordinal()) ? 1 : 0);
                Object objT4 = r6.T();
                Object obj3 = objT4;
                if (i10 != 0 || objT4 == jy1Var) {
                    final byte b2 = 1;
                    et5 et5Var4 = new et5() { // from class: hkg
                        @Override // defpackage.et5
                        public final Object b() {
                            byte b3 = b2;
                            wv0 wv0Var6 = wv0Var4;
                            kie kieVar7 = kieVar4;
                            woi woiVar = woi.a;
                            gt5 gt5Var7 = gt5Var4;
                            switch (b3) {
                                case 0:
                                    gt5Var7.j(null);
                                    kie kieVar8 = kieVar4;
                                    ew0 ew0Var = kieVar8.A;
                                    wv0 wv0Var7 = wv0Var4;
                                    wv0Var7.getClass();
                                    boolean z8 = wv0Var7 == kieVar8.b;
                                    if ((z8 && ((Boolean) ew0Var.s.q.getValue()).booleanValue()) || ((Set) ew0Var.l.getValue()).contains(wv0Var7)) {
                                        kieVar8.n0.j(Boolean.TRUE);
                                    } else {
                                        kieVar8.g("sign out of " + wv0Var7, new d09(kieVar8, wv0Var7, z8, null, (byte) 1));
                                    }
                                    break;
                                case 1:
                                    gt5Var7.j(null);
                                    kieVar7.getClass();
                                    wv0Var6.getClass();
                                    kieVar7.g("upload " + wv0Var6 + " library", new hie(kieVar7, wv0Var6, null, (byte) 1));
                                    break;
                                default:
                                    gt5Var7.j(null);
                                    kieVar7.getClass();
                                    wv0Var6.getClass();
                                    kieVar7.g("remove " + wv0Var6 + " library", new hie(kieVar7, wv0Var6, null, (byte) 0));
                                    break;
                            }
                            return woiVar;
                        }
                    };
                    r6.t0(et5Var4);
                    obj3 = et5Var4;
                }
                et5 et5Var5 = (et5) obj3;
                int i11 = (i9 == 4 ? 1 : r9) | (r6.i(kieVar4) ? 1 : 0) | (r6.e(wv0Var4.ordinal()) ? 1 : 0);
                Object objT5 = r6.T();
                Object obj4 = objT5;
                if (i11 != 0 || objT5 == jy1Var) {
                    final byte b3 = 2;
                    et5 et5Var6 = new et5() { // from class: hkg
                        @Override // defpackage.et5
                        public final Object b() {
                            byte b4 = b3;
                            wv0 wv0Var6 = wv0Var4;
                            kie kieVar7 = kieVar4;
                            woi woiVar = woi.a;
                            gt5 gt5Var7 = gt5Var4;
                            switch (b4) {
                                case 0:
                                    gt5Var7.j(null);
                                    kie kieVar8 = kieVar4;
                                    ew0 ew0Var = kieVar8.A;
                                    wv0 wv0Var7 = wv0Var4;
                                    wv0Var7.getClass();
                                    boolean z8 = wv0Var7 == kieVar8.b;
                                    if ((z8 && ((Boolean) ew0Var.s.q.getValue()).booleanValue()) || ((Set) ew0Var.l.getValue()).contains(wv0Var7)) {
                                        kieVar8.n0.j(Boolean.TRUE);
                                    } else {
                                        kieVar8.g("sign out of " + wv0Var7, new d09(kieVar8, wv0Var7, z8, null, (byte) 1));
                                    }
                                    break;
                                case 1:
                                    gt5Var7.j(null);
                                    kieVar7.getClass();
                                    wv0Var6.getClass();
                                    kieVar7.g("upload " + wv0Var6 + " library", new hie(kieVar7, wv0Var6, null, (byte) 1));
                                    break;
                                default:
                                    gt5Var7.j(null);
                                    kieVar7.getClass();
                                    wv0Var6.getClass();
                                    kieVar7.g("remove " + wv0Var6 + " library", new hie(kieVar7, wv0Var6, null, (byte) 0));
                                    break;
                            }
                            return woiVar;
                        }
                    };
                    r6.t0(et5Var6);
                    obj4 = et5Var6;
                }
                et5 et5Var7 = (et5) obj4;
                ?? r10 = i9 == 4 ? 1 : r9;
                Object objT6 = r6.T();
                Object obj5 = objT6;
                if (r10 != 0 || objT6 == jy1Var) {
                    fxe fxeVar = new fxe(gt5Var4, (byte) 27);
                    r6.t0(fxeVar);
                    obj5 = fxeVar;
                }
                u6e.k(wv0Var4, iIntValue, et5Var5, et5Var7, (et5) obj5, r6, 0);
                r6.r(r9);
            }
            if (wv0Var2 == null) {
                r6.i0(1103141784);
                r6.r(r9);
                r0 = r9;
                kieVar5 = kieVar4;
                z2 = true;
                qfeVar2 = qfeVar;
                rkgVar2 = rkgVar;
                r7 = r6;
            } else {
                r6.i0(1103141785);
                int i12 = i6 & 3670016;
                ?? r11 = i12 == 1048576 ? 1 : r9;
                Object objT7 = r6.T();
                Object obj6 = objT7;
                if (r11 != 0 || objT7 == jy1Var) {
                    fxe fxeVar2 = new fxe(gt5Var2, (byte) 28);
                    r6.t0(fxeVar2);
                    obj6 = fxeVar2;
                }
                et5 et5Var8 = (et5) obj6;
                int i13 = (i12 == 1048576 ? 1 : r9) | ((i6 & 234881024) == 67108864 ? 1 : r9) | (r6.e(wv0Var2.ordinal()) ? 1 : 0);
                Object objT8 = r6.T();
                if (i13 != 0 || objT8 == jy1Var) {
                    wv0Var5 = wv0Var2;
                    et5 et5Var9 = new et5() { // from class: jkg
                        @Override // defpackage.et5
                        public final Object b() {
                            byte b4 = r9;
                            woi woiVar = woi.a;
                            wv0 wv0Var6 = wv0Var5;
                            gt5 gt5Var7 = gt5Var3;
                            gt5 gt5Var8 = gt5Var2;
                            switch (b4) {
                                case 0:
                                    gt5Var8.j(null);
                                    gt5Var7.j(wv0Var6);
                                    break;
                                default:
                                    gt5Var8.j(null);
                                    gt5Var7.j(wv0Var6);
                                    break;
                            }
                            return woiVar;
                        }
                    };
                    r6.t0(et5Var9);
                    obj = et5Var9;
                } else {
                    wv0Var5 = wv0Var2;
                    obj = objT8;
                }
                et5 et5Var10 = (et5) obj;
                int i14 = (i12 == 1048576 ? 1 : r9) | ((i4 & 458752) == 131072 ? 1 : r9) | (r6.e(wv0Var5.ordinal()) ? 1 : 0);
                Object objT9 = r6.T();
                Object obj7 = objT9;
                if (i14 != 0 || objT9 == jy1Var) {
                    final byte b4 = 1;
                    et5 et5Var11 = new et5() { // from class: jkg
                        @Override // defpackage.et5
                        public final Object b() {
                            byte b5 = b4;
                            woi woiVar = woi.a;
                            wv0 wv0Var6 = wv0Var5;
                            gt5 gt5Var7 = gt5Var5;
                            gt5 gt5Var8 = gt5Var2;
                            switch (b5) {
                                case 0:
                                    gt5Var8.j(null);
                                    gt5Var7.j(wv0Var6);
                                    break;
                                default:
                                    gt5Var8.j(null);
                                    gt5Var7.j(wv0Var6);
                                    break;
                            }
                            return woiVar;
                        }
                    };
                    r6.t0(et5Var11);
                    obj7 = et5Var11;
                }
                qfeVar2 = qfeVar;
                ?? r12 = r6;
                z2 = true;
                a(wv0Var5, kieVar, rkgVar, et5Var8, et5Var10, (et5) obj7, ul8.N(1688312712, new ybg((Object) dr6Var, (Object) qfeVar2, (Object) gceVar, (byte) 3), r6), r12, ((i6 << 3) & 112) | 1572864 | (i6 & 896));
                rkgVar2 = rkgVar;
                ?? r13 = r12;
                r0 = 0;
                kieVar5 = kieVar;
                r13.r(false);
                r7 = r13;
            }
            if (wv0Var3 == null) {
                r7.i0(1103714695);
                r7.r(r0);
            } else {
                r7.i0(1103714696);
                boolean z8 = wv0Var3 == rkgVar2.a ? z2 : false;
                kieVar5.getClass();
                gw0 gw0Var = kieVar5.B;
                Set set = gw0.b;
                boolean zB = gw0Var.b(wv0Var3, ty1.e0, null);
                int i15 = i6 & 234881024;
                boolean zI2 = (i15 == 67108864 ? z2 : false) | r7.i(kieVar5) | r7.e(wv0Var3.ordinal());
                Object objT10 = r7.T();
                Object obj8 = objT10;
                if (zI2 || objT10 == jy1Var) {
                    final byte b5 = 0;
                    et5 et5Var12 = new et5() { // from class: hkg
                        @Override // defpackage.et5
                        public final Object b() {
                            byte b6 = b5;
                            wv0 wv0Var6 = wv0Var3;
                            kie kieVar7 = kieVar5;
                            woi woiVar = woi.a;
                            gt5 gt5Var7 = gt5Var3;
                            switch (b6) {
                                case 0:
                                    gt5Var7.j(null);
                                    kie kieVar8 = kieVar5;
                                    ew0 ew0Var = kieVar8.A;
                                    wv0 wv0Var7 = wv0Var3;
                                    wv0Var7.getClass();
                                    boolean z9 = wv0Var7 == kieVar8.b;
                                    if ((z9 && ((Boolean) ew0Var.s.q.getValue()).booleanValue()) || ((Set) ew0Var.l.getValue()).contains(wv0Var7)) {
                                        kieVar8.n0.j(Boolean.TRUE);
                                    } else {
                                        kieVar8.g("sign out of " + wv0Var7, new d09(kieVar8, wv0Var7, z9, null, (byte) 1));
                                    }
                                    break;
                                case 1:
                                    gt5Var7.j(null);
                                    kieVar7.getClass();
                                    wv0Var6.getClass();
                                    kieVar7.g("upload " + wv0Var6 + " library", new hie(kieVar7, wv0Var6, null, (byte) 1));
                                    break;
                                default:
                                    gt5Var7.j(null);
                                    kieVar7.getClass();
                                    wv0Var6.getClass();
                                    kieVar7.g("remove " + wv0Var6 + " library", new hie(kieVar7, wv0Var6, null, (byte) 0));
                                    break;
                            }
                            return woiVar;
                        }
                    };
                    r7.t0(et5Var12);
                    obj8 = et5Var12;
                }
                et5 et5Var13 = (et5) obj8;
                if (i15 != 67108864) {
                    z2 = false;
                }
                Object objT11 = r7.T();
                Object obj9 = objT11;
                if (z2 || objT11 == jy1Var) {
                    fxe fxeVar3 = new fxe(gt5Var3, (byte) 25);
                    r7.t0(fxeVar3);
                    obj9 = fxeVar3;
                }
                u6e.t(wv0Var3, z8, zB, et5Var13, (et5) obj9, r7, 0);
                r7.r(false);
            }
            if (lheVar.P0) {
                r7.i0(1104141008);
                boolean zI3 = r7.i(kieVar5);
                Object objT12 = r7.T();
                Object obj10 = objT12;
                if (zI3 || objT12 == jy1Var) {
                    q31 q31Var = new q31(kieVar5, (byte) 10);
                    r7.t0(q31Var);
                    obj10 = q31Var;
                }
                gt5 gt5Var7 = (gt5) obj10;
                boolean zI4 = r7.i(kieVar5);
                Object objT13 = r7.T();
                Object obj11 = objT13;
                if (zI4 || objT13 == jy1Var) {
                    o31 o31Var = new o31(kieVar5, (byte) 11);
                    r7.t0(o31Var);
                    obj11 = o31Var;
                }
                a7e.r(gt5Var7, (et5) obj11, r7, 0);
                r7.r(false);
            } else {
                r7.i0(1104415854);
                r7.r(false);
            }
            if (lheVar.j1) {
                r7.i0(1104465361);
                i41 i41Var = lheVar.T0;
                boolean zI5 = r7.i(kieVar5);
                Object objT14 = r7.T();
                Object obj12 = objT14;
                if (zI5 || objT14 == jy1Var) {
                    q31 q31Var2 = new q31(kieVar5, (byte) 11);
                    r7.t0(q31Var2);
                    obj12 = q31Var2;
                }
                gt5 gt5Var8 = (gt5) obj12;
                boolean zI6 = r7.i(kieVar5);
                Object objT15 = r7.T();
                Object obj13 = objT15;
                if (zI6 || objT15 == jy1Var) {
                    o31 o31Var2 = new o31(kieVar5, (byte) 12);
                    r7.t0(o31Var2);
                    obj13 = o31Var2;
                }
                e(i41Var, gt5Var8, (et5) obj13, r7, 0);
                r7.r(false);
            } else {
                r7.i0(1104739246);
                r7.r(false);
            }
            if (lheVar.M0) {
                r7.i0(1104888356);
                oi4 oi4Var = lheVar.N0;
                boolean z9 = lheVar.O0;
                boolean z10 = lheVar.Q0;
                boolean zI7 = r7.i(kieVar5);
                Object objT16 = r7.T();
                Object obj14 = objT16;
                if (zI7 || objT16 == jy1Var) {
                    q31 q31Var3 = new q31(kieVar5, (byte) 12);
                    r7.t0(q31Var3);
                    obj14 = q31Var3;
                }
                gt5 gt5Var9 = (gt5) obj14;
                boolean zI8 = r7.i(kieVar5);
                Object objT17 = r7.T();
                Object obj15 = objT17;
                if (zI8 || objT17 == jy1Var) {
                    o31 o31Var3 = new o31(kieVar5, (byte) 13);
                    r7.t0(o31Var3);
                    obj15 = o31Var3;
                }
                et5 et5Var14 = (et5) obj15;
                boolean zI9 = r7.i(kieVar5);
                Object objT18 = r7.T();
                Object obj16 = objT18;
                if (zI9 || objT18 == jy1Var) {
                    o31 o31Var4 = new o31(kieVar5, (byte) 14);
                    r7.t0(o31Var4);
                    obj16 = o31Var4;
                }
                et5 et5Var15 = (et5) obj16;
                boolean zI10 = r7.i(kieVar5);
                Object objT19 = r7.T();
                if (zI10 || objT19 == jy1Var) {
                    o31 o31Var5 = new o31(kieVar5, (byte) 15);
                    r7.t0(o31Var5);
                    obj2 = o31Var5;
                } else {
                    obj2 = objT19;
                }
                kie kieVar7 = kieVar5;
                ?? r14 = r7;
                kieVar2 = kieVar7;
                lheVar2 = lheVar;
                b = 13;
                a7e.u(oi4Var, z9, z10, gt5Var9, et5Var14, et5Var15, (et5) obj2, r14, 0);
                ?? r15 = r14;
                r15.r(false);
                r8 = r15;
            } else {
                lheVar2 = lheVar;
                kieVar2 = kieVar5;
                b = 13;
                r7.i0(1105420750);
                r7.r(false);
                r8 = r7;
            }
            if (lheVar2.R0) {
                r8.i0(1105470257);
                i41 i41Var2 = lheVar2.u0;
                boolean zI11 = r8.i(kieVar2);
                Object objT20 = r8.T();
                Object obj17 = objT20;
                if (zI11 || objT20 == jy1Var) {
                    q31 q31Var4 = new q31(kieVar2, b);
                    r8.t0(q31Var4);
                    obj17 = q31Var4;
                }
                gt5 gt5Var10 = (gt5) obj17;
                boolean zI12 = r8.i(kieVar2);
                Object objT21 = r8.T();
                Object obj18 = objT21;
                if (zI12 || objT21 == jy1Var) {
                    o31 o31Var6 = new o31(kieVar2, (byte) 16);
                    r8.t0(o31Var6);
                    obj18 = o31Var6;
                }
                c(i41Var2, gt5Var10, (et5) obj18, r8, 0);
                r8.r(false);
                r5 = r8;
            } else {
                r8.i0(1105744142);
                r8.r(false);
                r5 = r8;
            }
        } else {
            lheVar2 = lheVar;
            kieVar2 = kieVar;
            uu5 uu5Var4 = uu5Var;
            qfeVar2 = qfeVar;
            uu5Var4.b0();
            r5 = uu5Var4;
        }
        f0d f0dVarW = r5.w();
        if (f0dVarW != null) {
            final kie kieVar8 = kieVar2;
            final lhe lheVar3 = lheVar2;
            f0dVarW.d = new ut5() { // from class: ikg
                @Override // defpackage.ut5
                public final Object p(Object obj19, Object obj20) {
                    ((Integer) obj20).getClass();
                    int iK = nal.K(i | 1);
                    int iK2 = nal.K(i2);
                    qkg.k(kieVar8, lheVar3, rkgVar, wv0Var, gt5Var, wv0Var2, gt5Var2, wv0Var3, gt5Var3, wv0Var4, gt5Var4, et5Var, dr6Var, qfeVar2, gceVar, gt5Var5, (uu5) obj19, iK, iK2);
                    return woi.a;
                }
            };
        }
    }

    public static final void l(int i, uu5 uu5Var, boolean z) {
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(2037956082);
        int i2 = i | (uu5Var.h(z) ? 4 : 2);
        if (!uu5Var2.Y(i2 & 1, (i2 & 3) != 2)) {
            uu5Var2.b0();
        } else if (z) {
            uu5Var2.i0(-907999608);
            m26.d(ual.d0(R.string.sync_backup_screen_title, uu5Var2), leg.J0(pr9.q, 8.0f, 0.0f, 0.0f, 0.0f, 14), null, null, uu5Var2, 48, 12);
            uu5Var2.r(false);
        } else {
            uu5Var2.i0(-907829790);
            r4h.b(ual.d0(R.string.sync_backup_screen_title, uu5Var2), null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var, 0, 0, 262142);
            uu5Var2 = uu5Var;
            uu5Var2.r(false);
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new x10((byte) 28, i, z);
        }
    }
}
