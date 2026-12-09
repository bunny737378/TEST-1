package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class vwh implements y84 {
    public final x9i a;
    public final ki6 b;
    public final List c;
    public final ws4 d;

    public vwh(x9i x9iVar, ki6 ki6Var) {
        x9iVar.getClass();
        ki6Var.getClass();
        this.a = x9iVar;
        this.b = ki6Var;
        this.c = bn1.O(tv1.q, tv1.u);
        this.d = ew1.x;
    }

    @Override // defpackage.y84
    public final Object b(ja3 ja3Var) {
        return mp4.q;
    }

    @Override // defpackage.y84
    public final Object c(ii iiVar) {
        return this.b.c(iiVar);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0078  */
    /* JADX WARN: Code duplicated, block: B:29:0x0088  */
    /* JADX WARN: Code duplicated, block: B:75:0x008f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x0072 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v18, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r25v0, types: [vwh] */
    @Override // defpackage.y84
    public final Object d(ew1 ew1Var, String str, int i, rc5 rc5Var, la3 la3Var) {
        twh twhVar;
        dx3 dx3Var;
        ?? arrayList;
        dw1 dw1Var;
        String str2;
        l1i l1iVar;
        String strB;
        String strA;
        if (la3Var instanceof twh) {
            twhVar = (twh) la3Var;
            int i2 = twhVar.y;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                twhVar.y = i2 - Integer.MIN_VALUE;
            } else {
                twhVar = new twh(this, la3Var);
            }
        } else {
            twhVar = new twh(this, la3Var);
        }
        twh twhVar2 = twhVar;
        Object objL = twhVar2.w;
        int i3 = twhVar2.y;
        String str3 = null;
        if (i3 == 0) {
            d26.N(objL);
            dx3 dx3Var2 = new dx3(str, i);
            String str4 = (String) dx3Var2.d;
            ew1 ew1Var2 = ew1.v;
            jc3 jc3Var = jc3.q;
            if (ew1Var == ew1Var2) {
                int i4 = dx3Var2.a;
                zi8 zi8VarF = rc5Var.f();
                twhVar2.v = dx3Var2;
                twhVar2.y = 1;
                objL = n(str4, i4, zi8VarF, twhVar2);
                if (objL != jc3Var) {
                    dx3Var = dx3Var2;
                    arrayList = new ArrayList();
                    for (rv1 rv1Var : (Iterable) objL) {
                        str2 = rv1Var.b;
                        if (str2 != null) {
                            dw1Var = null;
                        } else {
                            dw1Var = null;
                        }
                        if (dw1Var != null) {
                            arrayList.add(dw1Var);
                        }
                    }
                }
            } else {
                String str5 = ew1Var.q;
                int i5 = dx3Var2.a;
                zi8 zi8VarF2 = rc5Var.f();
                twhVar2.v = dx3Var2;
                twhVar2.y = 2;
                objL = l(str5, str4, i5, zi8VarF2, twhVar2);
                if (objL != jc3Var) {
                    dx3Var = dx3Var2;
                    arrayList = (List) objL;
                }
            }
            return jc3Var;
        }
        if (i3 == 1) {
            dx3Var = twhVar2.v;
            d26.N(objL);
            arrayList = new ArrayList();
            while (r2.hasNext()) {
                str2 = rv1Var.b;
                if (str2 != null || (l1iVar = rv1Var.a) == null) {
                    dw1Var = null;
                } else {
                    dw1Var = new dw1(str2, l1iVar);
                }
                if (dw1Var != null) {
                    arrayList.add(dw1Var);
                }
            }
        } else {
            if (i3 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            dx3Var = twhVar2.v;
            d26.N(objL);
            arrayList = (List) objL;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            String str6 = ((dw1) obj).a;
            dx3Var.getClass();
            str6.getClass();
            ea8 ea8VarF = gu3.F(str6);
            if (ea8VarF != null) {
                ea8 ea8Var = (ea8) dx3Var.b;
                ea8 ea8Var2 = (ea8) dx3Var.c;
                ea8Var.getClass();
                int i6 = ka8.v;
                if (k2a.B(ea8Var, ea8Var2).contains(ea8VarF)) {
                    arrayList2.add(obj);
                }
            }
        }
        ArrayList arrayList3 = new ArrayList(rl2.t0(arrayList2, 10));
        int size = arrayList2.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj2 = arrayList2.get(i7);
            i7++;
            dw1 dw1Var2 = (dw1) obj2;
            l1i l1iVar2 = dw1Var2.b;
            String str7 = dw1Var2.a;
            String strValueOf = String.valueOf(l1iVar2.c.a);
            l1i l1iVar3 = dw1Var2.b;
            yyh yyhVar = l1iVar3.c;
            bzh bzhVar = l1iVar3.u;
            Integer num = yyhVar.d;
            String str8 = yyhVar.c;
            String str9 = l1iVar3.a;
            Integer num2 = l1iVar3.b;
            if (bzhVar != null) {
                strB = bzhVar.b();
                strA = bzhVar.a();
            } else {
                strB = str3;
                strA = strB;
            }
            String str10 = l1iVar3.e;
            String strZ = cz1.Z(str7);
            String str11 = strZ == null ? str7 : strZ;
            Double d = l1iVar3.k;
            Integer num3 = l1iVar3.f;
            int i8 = size;
            String str12 = l1iVar3.z;
            List list = l1iVar3.r;
            if (list == null) {
                list = mp4.q;
            }
            List list2 = list;
            vth vthVar = l1iVar3.v;
            arrayList3.add(new cw1(strValueOf, num, str9, num2, str8, strB, strA, str10, str7, str11, d, num3, str12, list2, vthVar != null ? vthVar.a : null, 2048));
            size = i8;
            str3 = null;
        }
        return arrayList3;
    }

    @Override // defpackage.y84
    public final Object e(ii iiVar) {
        return this.b.b(iiVar);
    }

    @Override // defpackage.y84
    public final List f() {
        return this.c;
    }

    @Override // defpackage.y84
    public final List g() {
        return this.d;
    }

    @Override // defpackage.y84
    public final int h() {
        return 180;
    }

    @Override // defpackage.y84
    public final Object i(String str, tv1 tv1Var, ja3 ja3Var) {
        return null;
    }

    @Override // defpackage.y84
    public final int j() {
        return 180;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x007a  */
    /* JADX WARN: Code duplicated, block: B:30:0x008e  */
    /* JADX WARN: Code duplicated, block: B:72:0x0095 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x0074 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v25, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r34v0, types: [vwh] */
    @Override // defpackage.y84
    public final Object k(tv1 tv1Var, bx1 bx1Var, String str, int i, rc5 rc5Var, la3 la3Var) {
        swh swhVar;
        dx3 dx3Var;
        ?? arrayList;
        ax1 ax1Var;
        String str2;
        zwh zwhVar;
        hai haiVar;
        String strB;
        String strA;
        if (la3Var instanceof swh) {
            swhVar = (swh) la3Var;
            int i2 = swhVar.y;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                swhVar.y = i2 - Integer.MIN_VALUE;
            } else {
                swhVar = new swh(this, la3Var);
            }
        } else {
            swhVar = new swh(this, la3Var);
        }
        Object obj = swhVar.w;
        int i3 = swhVar.y;
        String str3 = null;
        if (i3 == 0) {
            d26.N(obj);
            dx3 dx3Var2 = new dx3(str, i);
            String str4 = (String) dx3Var2.d;
            bx1 bx1Var2 = bx1.u;
            jc3 jc3Var = jc3.q;
            if (bx1Var == bx1Var2) {
                int i4 = dx3Var2.a;
                zi8 zi8VarF = rc5Var.f();
                swhVar.v = dx3Var2;
                swhVar.y = 1;
                Object objN = n(str4, i4, zi8VarF, swhVar);
                if (objN != jc3Var) {
                    obj = objN;
                    dx3Var = dx3Var2;
                    arrayList = new ArrayList();
                    for (rv1 rv1Var : (Iterable) obj) {
                        str2 = rv1Var.e;
                        if (str2 != null) {
                            ax1Var = null;
                        } else {
                            ax1Var = null;
                        }
                        if (ax1Var != null) {
                            arrayList.add(ax1Var);
                        }
                    }
                }
            } else {
                String str5 = bx1Var.q;
                int i5 = dx3Var2.a;
                zi8 zi8VarF2 = rc5Var.f();
                swhVar.v = dx3Var2;
                swhVar.y = 2;
                Object objM = m(str5, str4, i5, zi8VarF2, swhVar);
                if (objM != jc3Var) {
                    obj = objM;
                    dx3Var = dx3Var2;
                    arrayList = (List) obj;
                }
            }
            return jc3Var;
        }
        if (i3 == 1) {
            dx3Var = swhVar.v;
            d26.N(obj);
            arrayList = new ArrayList();
            while (r2.hasNext()) {
                str2 = rv1Var.e;
                if (str2 != null || (zwhVar = rv1Var.d) == null || (haiVar = rv1Var.c) == null) {
                    ax1Var = null;
                } else {
                    ax1Var = new ax1(str2, zwhVar, haiVar);
                }
                if (ax1Var != null) {
                    arrayList.add(ax1Var);
                }
            }
        } else {
            if (i3 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            dx3Var = swhVar.v;
            d26.N(obj);
            arrayList = (List) obj;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (dx3Var.e(((ax1) obj2).a)) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList(rl2.t0(arrayList2, 10));
        int size = arrayList2.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj3 = arrayList2.get(i6);
            i6++;
            ax1 ax1Var2 = (ax1) obj3;
            hai haiVar2 = ax1Var2.c;
            String str6 = ax1Var2.a;
            zwh zwhVar2 = ax1Var2.b;
            String strValueOf = String.valueOf(haiVar2.c.a);
            hai haiVar3 = ax1Var2.c;
            yyh yyhVar = haiVar3.c;
            bzh bzhVar = haiVar3.u;
            Integer num = yyhVar.d;
            String str7 = haiVar3.a;
            String str8 = yyhVar.c;
            Integer num2 = haiVar3.b;
            if (bzhVar != null) {
                strB = bzhVar.b();
                strA = bzhVar.a();
            } else {
                strB = str3;
                strA = strB;
            }
            String str9 = haiVar3.e;
            int i7 = zwhVar2.a;
            int i8 = size;
            int i9 = zwhVar2.b;
            String str10 = zwhVar2.d;
            String strValueOf2 = String.valueOf(zwhVar2.f.a);
            String strA0 = cz1.a0(str6);
            String str11 = strA0 == null ? str6 : strA0;
            Double d = haiVar3.k;
            vw1 vw1VarB0 = cz1.b0(str6);
            Integer num3 = haiVar3.f;
            String str12 = haiVar3.y;
            List list = haiVar3.r;
            if (list == null) {
                list = mp4.q;
            }
            List list2 = list;
            Integer num4 = haiVar3.x;
            String str13 = haiVar3.A;
            vth vthVar = haiVar3.v;
            arrayList3.add(new ev1(strValueOf, num, str7, num2, str8, strB, strA, str9, i7, i9, str10, strValueOf2, str6, str11, d, vw1VarB0, num3, str12, list2, num4, str13, vthVar != null ? vthVar.a : null, zwhVar2.n, 32768));
            size = i8;
            str3 = null;
        }
        return arrayList3;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object l(String str, String str2, int i, zi8 zi8Var, la3 la3Var) {
        qwh qwhVar;
        if (la3Var instanceof qwh) {
            qwhVar = (qwh) la3Var;
            int i2 = qwhVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                qwhVar.x = i2 - Integer.MIN_VALUE;
            } else {
                qwhVar = new qwh(this, la3Var);
            }
        } else {
            qwhVar = new qwh(this, la3Var);
        }
        qwh qwhVar2 = qwhVar;
        Object objB = qwhVar2.v;
        int i3 = qwhVar2.x;
        if (i3 == 0) {
            d26.N(objB);
            qwhVar2.x = 1;
            objB = x9i.b(this.a, str, str2, i, zi8Var, qwhVar2);
            jc3 jc3Var = jc3.q;
            if (objB == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objB);
        }
        pbd pbdVar = (pbd) objB;
        if (pbdVar.a()) {
            List list = (List) pbdVar.d;
            return list == null ? mp4.q : list;
        }
        w46.g(pbdVar);
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object m(String str, String str2, int i, zi8 zi8Var, la3 la3Var) {
        rwh rwhVar;
        if (la3Var instanceof rwh) {
            rwhVar = (rwh) la3Var;
            int i2 = rwhVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                rwhVar.x = i2 - Integer.MIN_VALUE;
            } else {
                rwhVar = new rwh(this, la3Var);
            }
        } else {
            rwhVar = new rwh(this, la3Var);
        }
        rwh rwhVar2 = rwhVar;
        Object objC = rwhVar2.v;
        int i3 = rwhVar2.x;
        if (i3 == 0) {
            d26.N(objC);
            rwhVar2.x = 1;
            objC = x9i.c(this.a, str, str2, i, zi8Var, rwhVar2);
            jc3 jc3Var = jc3.q;
            if (objC == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objC);
        }
        pbd pbdVar = (pbd) objC;
        if (pbdVar.a()) {
            List list = (List) pbdVar.d;
            return list == null ? mp4.q : list;
        }
        w46.g(pbdVar);
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object n(String str, int i, zi8 zi8Var, la3 la3Var) {
        uwh uwhVar;
        if (la3Var instanceof uwh) {
            uwhVar = (uwh) la3Var;
            int i2 = uwhVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                uwhVar.x = i2 - Integer.MIN_VALUE;
            } else {
                uwhVar = new uwh(this, la3Var);
            }
        } else {
            uwhVar = new uwh(this, la3Var);
        }
        uwh uwhVar2 = uwhVar;
        Object objE = uwhVar2.v;
        int i3 = uwhVar2.x;
        if (i3 == 0) {
            d26.N(objE);
            uwhVar2.x = 1;
            bm2 bm2Var = this.a.a;
            objE = bm2Var.e(qo6.b, "calendars/releases/hot/{start_date}/{days}", new p9i(str, i, zi8Var), new s9i(bm2Var, (byte) 12), uwhVar2);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objE);
        }
        pbd pbdVar = (pbd) objE;
        if (pbdVar.a()) {
            List list = (List) pbdVar.d;
            return list == null ? mp4.q : list;
        }
        w46.g(pbdVar);
        return null;
    }
}
