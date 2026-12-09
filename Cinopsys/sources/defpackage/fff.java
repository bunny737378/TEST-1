package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class fff {
    public final l0f a;

    public fff(l0f l0fVar) {
        l0fVar.getClass();
        this.a = l0fVar;
    }

    public static zi8 a(xaf xafVar) {
        zi8 zi8Var = new zi8();
        Long lD = xafVar.d();
        if (lD != null) {
        }
        String strE = xafVar.e();
        if (strE != null) {
        }
        String strB = xafVar.b();
        if (strB != null) {
        }
        String strF = xafVar.f();
        if (strF != null) {
        }
        String strG = xafVar.g();
        if (strG != null) {
        }
        String strC = xafVar.c();
        if (strC != null) {
        }
        String strA = xafVar.a();
        if (strA != null) {
            zi8Var.put(zs6.y, strA);
        }
        return zi8Var.b();
    }

    public static ea8 b(String str) {
        if (str == null || xcg.X0(str)) {
            return null;
        }
        try {
            return ca8.b(ea8.Companion, xcg.t1(str, 'T'));
        } catch (Exception unused) {
            return null;
        }
    }

    public static String d(xaf xafVar) {
        String strValueOf;
        Long lD = xafVar.d();
        if (lD != null && (strValueOf = String.valueOf(lD.longValue())) != null) {
            return strValueOf;
        }
        ds.r("Simkl DTO missing required ids.simkl");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0116  */
    /* JADX WARN: Code duplicated, block: B:40:0x011d  */
    /* JADX WARN: Code duplicated, block: B:49:0x013b  */
    public static List e(List list, ArrayList arrayList, String str) {
        ArrayList arrayList2;
        int size;
        int i;
        Integer numI;
        Integer numValueOf;
        yaf yafVar = yaf.t;
        zaf zafVar = zaf.t;
        String strY = c6e.Y(yafVar, str, zafVar);
        int i2 = 0;
        if (!list.isEmpty()) {
            ArrayList arrayList3 = new ArrayList(rl2.t0(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                omf omfVar = (omf) it.next();
                int iC = omfVar.c();
                Integer numB = omfVar.b();
                if (numB == null) {
                    int size2 = omfVar.a().size();
                    numValueOf = size2 > 0 ? Integer.valueOf(size2) : null;
                } else {
                    numValueOf = numB;
                }
                arrayList3.add(new d0e(iC, 2040, null, null, numValueOf, null, c6e.Y(yafVar, omfVar.d(), zafVar), null, null, null));
            }
            arrayList2 = arrayList3;
        } else {
            if (arrayList.isEmpty()) {
                return mp4.q;
            }
            ArrayList arrayList4 = new ArrayList();
            int size3 = arrayList.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj = arrayList.get(i3);
                i3++;
                Integer numI2 = ((o9f) obj).i();
                if (numI2 != null) {
                    arrayList4.add(numI2);
                }
            }
            List<k3b> listN1 = ql2.n1(jk8.Z(dr4.y(new htb(arrayList4, (byte) 1))), new y8f((byte) 8));
            arrayList2 = new ArrayList(rl2.t0(listN1, 10));
            for (k3b k3bVar : listN1) {
                arrayList2.add(new d0e(((Number) k3bVar.q).intValue(), 2040, null, null, Integer.valueOf(((Number) k3bVar.t).intValue()), null, strY, null, null, null));
            }
        }
        if (arrayList2.isEmpty()) {
            if (!arrayList.isEmpty()) {
                size = arrayList.size();
                i = 0;
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    numI = ((o9f) obj2).i();
                    if (numI == null) {
                    }
                }
            }
            if (i2 > 0) {
                return ql2.g1(arrayList2, new d0e(0, 2040, null, null, Integer.valueOf(i2), null, strY, null, null, null));
            }
        } else {
            int size4 = arrayList2.size();
            int i4 = 0;
            while (i4 < size4) {
                Object obj3 = arrayList2.get(i4);
                i4++;
                if (((d0e) obj3).h() == 0) {
                }
            }
            if (!arrayList.isEmpty()) {
                size = arrayList.size();
                i = 0;
                while (i < size) {
                    Object obj4 = arrayList.get(i);
                    i++;
                    numI = ((o9f) obj4).i();
                    if (numI == null && numI.intValue() == 0 && (i2 = i2 + 1) < 0) {
                        bn1.a0();
                        throw null;
                    }
                }
            }
            if (i2 > 0) {
                return ql2.g1(arrayList2, new d0e(0, 2040, null, null, Integer.valueOf(i2), null, strY, null, null, null));
            }
        }
        return arrayList2;
    }

    public static String f(String str) {
        if (str != null) {
            return wl6.a(str);
        }
        return null;
    }

    public static String h(aqf aqfVar) {
        String strA = aqfVar.a();
        if (strA != null) {
            if (xcg.X0(strA)) {
                strA = null;
            }
            if (strA != null) {
                return "https://www.youtube.com/watch?v=".concat(strA);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0039  */
    /* JADX WARN: Code duplicated, block: B:17:0x003f A[PHI: r3
      0x003f: PHI (r3v4 java.lang.String) = (r3v3 java.lang.String), (r3v6 java.lang.String) binds: [B:16:0x003d, B:14:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:19:0x004b  */
    /* JADX WARN: Code duplicated, block: B:23:0x0059  */
    /* JADX WARN: Code duplicated, block: B:26:0x0062  */
    /* JADX WARN: Code duplicated, block: B:30:0x0072  */
    public static ArrayList j(List list) {
        String strValueOf;
        wh9 wh9Var;
        boolean z;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            sqf sqfVar = (sqf) it.next();
            Long lD = sqfVar.c().d();
            qh9 qh9Var = null;
            if (lD != null && (strValueOf = String.valueOf(lD.longValue())) != null) {
                String strB = sqfVar.b();
                if (strB == null) {
                    strB = sqfVar.e();
                    if (strB != null) {
                        if (!e77.i(sqfVar.f(), "movie") || o7g.j0(null, sqfVar.a())) {
                            wh9Var = wh9.t;
                        } else {
                            wh9Var = wh9.u;
                        }
                        wh9 wh9Var2 = wh9Var;
                        if (sqfVar.a() == null || e77.i(sqfVar.f(), "anime")) {
                            z = true;
                        } else {
                            z = false;
                        }
                        qh9Var = new qh9(strValueOf, wh9Var2, wl6.a(strB), sqfVar.g(), null, c6e.Y(yaf.t, sqfVar.d(), zaf.t), null, null, z, a(sqfVar.c()), null, null, null, null, null, null, null, 130048);
                    }
                } else {
                    if (xcg.X0(strB)) {
                        strB = null;
                    }
                    if (strB == null) {
                        strB = sqfVar.e();
                        if (strB != null) {
                            if (e77.i(sqfVar.f(), "movie")) {
                                wh9Var = wh9.t;
                            } else {
                                wh9Var = wh9.t;
                            }
                            wh9 wh9Var3 = wh9Var;
                            if (sqfVar.a() == null) {
                                z = true;
                            } else {
                                z = true;
                            }
                            qh9Var = new qh9(strValueOf, wh9Var3, wl6.a(strB), sqfVar.g(), null, c6e.Y(yaf.t, sqfVar.d(), zaf.t), null, null, z, a(sqfVar.c()), null, null, null, null, null, null, null, 130048);
                        }
                    } else {
                        if (e77.i(sqfVar.f(), "movie")) {
                            wh9Var = wh9.t;
                        } else {
                            wh9Var = wh9.t;
                        }
                        wh9 wh9Var4 = wh9Var;
                        if (sqfVar.a() == null) {
                            z = true;
                        } else {
                            z = true;
                        }
                        qh9Var = new qh9(strValueOf, wh9Var4, wl6.a(strB), sqfVar.g(), null, c6e.Y(yaf.t, sqfVar.d(), zaf.t), null, null, z, a(sqfVar.c()), null, null, null, null, null, null, null, 130048);
                    }
                }
            }
            if (qh9Var != null) {
                arrayList.add(qh9Var);
            }
        }
        return arrayList;
    }

    public final List c(List list) {
        xaf xafVarC;
        Long lD;
        String strValueOf;
        List<qlf> list2 = list == null ? mp4.q : list;
        ArrayList arrayList = new ArrayList();
        for (qlf qlfVar : list2) {
            String strF = qlfVar.f();
            lf9 lf9Var = null;
            if (strF != null && (xafVarC = qlfVar.c()) != null && (lD = xafVarC.d()) != null && (strValueOf = String.valueOf(lD.longValue())) != null) {
                lf9Var = new lf9(new qh9(strValueOf, o7g.j0(null, qlfVar.a()) ? wh9.t : wh9.u, wl6.a(q6e.R((v30) this.a.j.q.getValue(), strF, qlfVar.b())), qlfVar.g(), null, c6e.Y(yaf.t, qlfVar.d(), zaf.t), null, null, true, a(xafVarC), null, null, null, null, null, null, null, 130048), qlfVar.e(), e77.i(qlfVar.h(), Boolean.TRUE));
            }
            if (lf9Var != null) {
                arrayList.add(lf9Var);
            }
        }
        return ql2.n1(arrayList, new y8f((byte) 7));
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0074  */
    public final qh9 g(lmf lmfVar, x73 x73Var) {
        wh9 wh9Var;
        wkf wkfVarA;
        lmfVar.getClass();
        x73Var.getClass();
        boolean z = x73Var == x73.u || lmfVar.a() != null || e77.i(lmfVar.p(), "anime") || e77.i(lmfVar.b(), "anime");
        String strR = z ? q6e.R((v30) this.a.j.q.getValue(), lmfVar.m(), lmfVar.n()) : lmfVar.m();
        String strD = d(lmfVar.e());
        if (x73Var == x73.q) {
            wh9Var = wh9.t;
        } else {
            String strA = lmfVar.a();
            if (strA == null) {
                strA = lmfVar.p();
            }
            if (o7g.j0(lmfVar.o(), strA)) {
                wh9Var = wh9.t;
            } else {
                wh9Var = wh9.u;
            }
        }
        wh9 wh9Var2 = wh9Var;
        String strA2 = wl6.a(strR);
        Integer numQ = lmfVar.q();
        if (numQ == null) {
            gu3 gu3Var = gu3.a;
            numQ = gu3.G(lmfVar.j());
        }
        Integer num = numQ;
        String strF = f(lmfVar.g());
        String strY = c6e.Y(yaf.t, lmfVar.h(), zaf.t);
        String strY2 = c6e.Y(yaf.u, lmfVar.c(), zaf.u);
        iqf iqfVarI = lmfVar.i();
        Double dA = (iqfVarI == null || (wkfVarA = iqfVarI.a()) == null) ? null : wkfVarA.a();
        zi8 zi8VarA = a(lmfVar.e());
        z1d z1dVar = fmf.a;
        Integer numA = fmf.a(lmfVar.k());
        String strJ = lmfVar.j();
        List listD = lmfVar.d();
        if (listD == null) {
            listD = mp4.q;
        }
        return new qh9(strD, wh9Var2, strA2, num, strF, strY, strY2, dA, z, zi8VarA, numA, null, strJ, listD, lmfVar.f(), lmfVar.l(), lmfVar.o(), 2048);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006d  */
    public final qh9 i(fqf fqfVar, x73 x73Var) {
        String strL;
        wh9 wh9Var;
        wkf wkfVarA;
        fqfVar.getClass();
        boolean z = x73Var == x73.u || fqfVar.a() != null || e77.i(fqfVar.o(), "anime");
        if (z) {
            v30 v30Var = (v30) this.a.j.q.getValue();
            String strM = fqfVar.m();
            if (strM == null) {
                strM = fqfVar.l();
            }
            strL = q6e.R(v30Var, strM, fqfVar.l());
        } else {
            strL = fqfVar.l();
        }
        String strD = d(fqfVar.d());
        if (x73Var == x73.q) {
            wh9Var = wh9.t;
        } else {
            String strA = fqfVar.a();
            if (strA == null) {
                strA = fqfVar.o();
            }
            if (o7g.j0(fqfVar.n(), strA)) {
                wh9Var = wh9.t;
            } else {
                wh9Var = wh9.u;
            }
        }
        wh9 wh9Var2 = wh9Var;
        String strA2 = wl6.a(strL);
        Integer numP = fqfVar.p();
        if (numP == null) {
            gu3 gu3Var = gu3.a;
            numP = gu3.G(fqfVar.i());
        }
        Integer num = numP;
        String strF = f(fqfVar.f());
        String strY = c6e.Y(yaf.t, fqfVar.g(), zaf.t);
        String strY2 = c6e.Y(yaf.u, fqfVar.b(), zaf.u);
        iqf iqfVarH = fqfVar.h();
        Double dA = (iqfVarH == null || (wkfVarA = iqfVarH.a()) == null) ? null : wkfVarA.a();
        zi8 zi8VarA = a(fqfVar.d());
        z1d z1dVar = fmf.a;
        Integer numA = fmf.a(fqfVar.j());
        String strI = fqfVar.i();
        List listC = fqfVar.c();
        if (listC == null) {
            listC = mp4.q;
        }
        return new qh9(strD, wh9Var2, strA2, num, strF, strY, strY2, dA, z, zi8VarA, numA, null, strI, listC, fqfVar.e(), fqfVar.k(), fqfVar.n(), 2048);
    }
}
