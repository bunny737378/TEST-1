package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class e29 {
    public final t69 a;
    public final j49 b;
    public final utg c;
    public final ate d;
    public final rud e;
    public final wu4 f;
    public final mv9 g;
    public final sc6 h;
    public final rza i;
    public final j4e j;
    public final w1j k;
    public final ef8 l;
    public final v4a m;
    public final v70 n;

    public e29(t69 t69Var, j49 j49Var, utg utgVar, ate ateVar, rud rudVar, wu4 wu4Var, mv9 mv9Var, ok2 ok2Var, sc6 sc6Var, rza rzaVar, j4e j4eVar, w1j w1jVar) {
        t69Var.getClass();
        j49Var.getClass();
        utgVar.getClass();
        ateVar.getClass();
        rudVar.getClass();
        wu4Var.getClass();
        mv9Var.getClass();
        ok2Var.getClass();
        sc6Var.getClass();
        rzaVar.getClass();
        j4eVar.getClass();
        w1jVar.getClass();
        this.a = t69Var;
        this.b = j49Var;
        this.c = utgVar;
        this.d = ateVar;
        this.e = rudVar;
        this.f = wu4Var;
        this.g = mv9Var;
        this.h = sc6Var;
        this.i = rzaVar;
        this.j = j4eVar;
        this.k = w1jVar;
        this.l = new ef8("MdblistPushProcessor");
        this.m = new v4a();
        ateVar.getClass();
        rudVar.getClass();
        wu4Var.getClass();
        mv9Var.getClass();
        ok2Var.getClass();
        rzaVar.getClass();
        v70 v70Var = new v70();
        v70Var.q = ateVar;
        v70Var.t = rudVar;
        v70Var.u = wu4Var;
        v70Var.v = mv9Var;
        v70Var.w = ok2Var;
        v70Var.x = rzaVar;
        this.n = v70Var;
    }

    public static Set h(ia9 ia9Var, List list) {
        Integer numC;
        List listA = ia9Var != null ? ia9Var.a() : null;
        mp4 mp4Var = mp4.q;
        if (listA == null) {
            listA = mp4Var;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = listA.iterator();
        while (it.hasNext()) {
            zs8 zs8VarA = ((s99) it.next()).a();
            String strValueOf = (zs8VarA == null || (numC = zs8VarA.c()) == null) ? null : String.valueOf(numC.intValue());
            if (strValueOf != null) {
                arrayList.add(strValueOf);
            }
        }
        if (list == null) {
            list = mp4Var;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            if (f29.a((y99) obj)) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList2.get(i);
            i++;
            Integer numK0 = xg7.K0((y99) obj2);
            String strValueOf2 = numK0 != null ? String.valueOf(numK0.intValue()) : null;
            if (strValueOf2 != null) {
                arrayList3.add(strValueOf2);
            }
        }
        return ql2.D1(ql2.f1(arrayList, arrayList3));
    }

    public static ArrayList i(vtg vtgVar) {
        String strN = vtgVar.n();
        if (strN == null) {
            strN = "";
        }
        List listM1 = xcg.m1(strN, new String[]{","}, 6);
        ArrayList arrayList = new ArrayList(rl2.t0(listM1, 10));
        Iterator it = listM1.iterator();
        while (it.hasNext()) {
            arrayList.add(xcg.y1((String) it.next()).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    public static v09 j(v09 v09Var, v09 v09Var2) {
        return new v09(v09Var2.e() + v09Var.e(), v09Var2.c() + v09Var.c(), v09Var2.b() + v09Var.b(), v09Var.d() || v09Var2.d());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object m(o1d o1dVar, e29 e29Var, ArrayList arrayList, ut5 ut5Var, ut5 ut5Var2, la3 la3Var) {
        p19 p19Var;
        v09 v09Var;
        Object objZ;
        if (la3Var instanceof p19) {
            p19Var = (p19) la3Var;
            int i = p19Var.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                p19Var.z = i - Integer.MIN_VALUE;
            } else {
                p19Var = new p19(la3Var);
            }
        } else {
            p19Var = new p19(la3Var);
        }
        Object obj = p19Var.y;
        int i2 = p19Var.z;
        if (i2 == 0) {
            d26.N(obj);
            if (!((v09) o1dVar.q).d()) {
                v09Var = (v09) o1dVar.q;
                p19Var.v = o1dVar;
                p19Var.w = e29Var;
                p19Var.x = v09Var;
                p19Var.z = 1;
                objZ = e29Var.z(arrayList, ut5Var, ut5Var2, p19Var);
                jc3 jc3Var = jc3.q;
                if (objZ == jc3Var) {
                    return jc3Var;
                }
            }
            return woi.a;
        }
        if (i2 != 1) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        v09 v09Var2 = p19Var.x;
        e29Var = p19Var.w;
        o1d o1dVar2 = p19Var.v;
        d26.N(obj);
        v09Var = v09Var2;
        o1dVar = o1dVar2;
        objZ = obj;
        e29Var.getClass();
        o1dVar.q = j(v09Var, (v09) objZ);
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:61:0x018f  */
    /* JADX WARN: Code duplicated, block: B:63:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:65:0x01a4 A[PHI: r1 r4 r8 r13
      0x01a4: PHI (r1v5 int) = (r1v3 int), (r1v7 int) binds: [B:60:0x018d, B:64:0x01a3] A[DONT_GENERATE, DONT_INLINE]
      0x01a4: PHI (r4v9 java.util.List) = (r4v7 java.util.List), (r4v10 java.util.List) binds: [B:60:0x018d, B:64:0x01a3] A[DONT_GENERATE, DONT_INLINE]
      0x01a4: PHI (r8v16 java.util.List) = (r8v14 java.util.List), (r8v17 java.util.List) binds: [B:60:0x018d, B:64:0x01a3] A[DONT_GENERATE, DONT_INLINE]
      0x01a4: PHI (r13v10 java.util.List) = (r13v8 java.util.List), (r13v11 java.util.List) binds: [B:60:0x018d, B:64:0x01a3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:68:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object A(List list, uw8 uw8Var, ut5 ut5Var, la3 la3Var) {
        c29 c29Var;
        List list2;
        int i;
        List list3;
        List list4;
        ut5 ut5Var2;
        List list5;
        p99 p99VarC;
        List list6;
        List list7;
        List list8;
        if (la3Var instanceof c29) {
            c29Var = (c29) la3Var;
            int i2 = c29Var.C;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c29Var.C = i2 - Integer.MIN_VALUE;
            } else {
                c29Var = new c29(this, la3Var);
            }
        } else {
            c29Var = new c29(this, la3Var);
        }
        Object obj = c29Var.A;
        int i3 = c29Var.C;
        Object obj2 = jc3.q;
        if (i3 != 0) {
            if (i3 == 1) {
                i = c29Var.z;
                list3 = c29Var.y;
                list5 = c29Var.x;
                ut5Var2 = c29Var.w;
                list2 = c29Var.v;
                d26.N(obj);
            } else {
                if (i3 == 2) {
                    i = c29Var.z;
                    list3 = c29Var.y;
                    list4 = c29Var.x;
                    list6 = c29Var.v;
                    d26.N(obj);
                    list2 = list6;
                    int i4 = i;
                    list7 = list4;
                    c29Var.v = null;
                    c29Var.w = null;
                    c29Var.x = list7;
                    c29Var.y = list3;
                    c29Var.z = i4;
                    c29Var.C = 3;
                    if (c(list2, c29Var) != obj2) {
                        list8 = list3;
                    }
                    return obj2;
                }
                if (i3 != 3) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                list8 = c29Var.y;
                list7 = c29Var.x;
                d26.N(obj);
            }
            return new v09(list8.size(), 0, list7.size(), 10);
        }
        d26.N(obj);
        Set setH = h(null, uw8Var != null ? uw8Var.b() : null);
        int iA = (uw8Var == null || (p99VarC = uw8Var.c()) == null) ? 0 : p99VarC.a();
        if (setH.isEmpty()) {
            if (iA <= 0 || iA < list.size()) {
                setH = tp4.q;
            } else {
                ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((u09) it.next()).b().b());
                }
                setH = ql2.D1(arrayList);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : list) {
            if (setH.contains(((u09) obj3).b().b())) {
                arrayList2.add(obj3);
            } else {
                arrayList3.add(obj3);
            }
        }
        int size = arrayList2.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj4 = arrayList2.get(i5);
            i5++;
            u09 u09Var = (u09) obj4;
            rmg rmgVarL = u09Var.b().l();
            long jG = u09Var.b().g();
            String strB = u09Var.b().b();
            StringBuilder sb = new StringBuilder();
            sb.append(rmgVarL);
            sb.append(" id=");
            sb.append(jG);
            sb.append(" backendId=");
            leg.X0(this.l.a, null, tb2.q(sb, strB, ": not found, rejected"), false);
        }
        if (arrayList2.isEmpty()) {
            list2 = list;
            i = iA;
            list3 = arrayList3;
            list4 = arrayList2;
            ut5Var2 = ut5Var;
            if (list3.isEmpty()) {
                int i6 = i;
                list7 = list4;
                c29Var.v = null;
                c29Var.w = null;
                c29Var.x = list7;
                c29Var.y = list3;
                c29Var.z = i6;
                c29Var.C = 3;
                if (c(list2, c29Var) != obj2) {
                    list8 = list3;
                    return new v09(list8.size(), 0, list7.size(), 10);
                }
            } else {
                c29Var.v = list2;
                c29Var.w = null;
                c29Var.x = list4;
                c29Var.y = list3;
                c29Var.z = i;
                c29Var.C = 2;
                if (ut5Var2.p(list3, c29Var) != obj2) {
                    list6 = list2;
                    list2 = list6;
                    int i7 = i;
                    list7 = list4;
                    c29Var.v = null;
                    c29Var.w = null;
                    c29Var.x = list7;
                    c29Var.y = list3;
                    c29Var.z = i7;
                    c29Var.C = 3;
                    if (c(list2, c29Var) != obj2) {
                        list8 = list3;
                        return new v09(list8.size(), 0, list7.size(), 10);
                    }
                }
            }
        } else {
            wv0 wv0Var = wv0.w;
            ArrayList arrayList4 = new ArrayList(rl2.t0(arrayList2, 10));
            int size2 = arrayList2.size();
            int i8 = 0;
            while (i8 < size2) {
                Object obj5 = arrayList2.get(i8);
                i8++;
                arrayList4.add(a4e.a(((u09) obj5).b()));
            }
            c29Var.v = list;
            c29Var.w = ut5Var;
            c29Var.x = arrayList2;
            c29Var.y = arrayList3;
            c29Var.z = iA;
            c29Var.C = 1;
            if (this.j.g(wv0Var, arrayList4, c29Var) != obj2) {
                list2 = list;
                i = iA;
                list3 = arrayList3;
                list5 = arrayList2;
                ut5Var2 = ut5Var;
            }
        }
        return obj2;
        list4 = list5;
        if (list3.isEmpty()) {
            c29Var.v = list2;
            c29Var.w = null;
            c29Var.x = list4;
            c29Var.y = list3;
            c29Var.z = i;
            c29Var.C = 2;
            if (ut5Var2.p(list3, c29Var) != obj2) {
                list6 = list2;
                list2 = list6;
                int i9 = i;
                list7 = list4;
                c29Var.v = null;
                c29Var.w = null;
                c29Var.x = list7;
                c29Var.y = list3;
                c29Var.z = i9;
                c29Var.C = 3;
                if (c(list2, c29Var) != obj2) {
                    list8 = list3;
                    return new v09(list8.size(), 0, list7.size(), 10);
                }
            }
        } else {
            int i10 = i;
            list7 = list4;
            c29Var.v = null;
            c29Var.w = null;
            c29Var.x = list7;
            c29Var.y = list3;
            c29Var.z = i10;
            c29Var.C = 3;
            if (c(list2, c29Var) != obj2) {
                list8 = list3;
                return new v09(list8.size(), 0, list7.size(), 10);
            }
        }
        return obj2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable B(vtg vtgVar, String str, la3 la3Var) {
        d29 d29Var;
        vtg vtgVar2;
        int i;
        int i2;
        if (la3Var instanceof d29) {
            d29Var = (d29) la3Var;
            int i3 = d29Var.A;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                d29Var.A = i3 - Integer.MIN_VALUE;
            } else {
                d29Var = new d29(this, la3Var);
            }
        } else {
            d29Var = new d29(this, la3Var);
        }
        Object obj = d29Var.y;
        int i4 = d29Var.A;
        if (i4 == 0) {
            d26.N(obj);
            if (e77.i(str, "u:movie")) {
                return new k3b("movie", vtgVar.b());
            }
            k3b k3bVarV = ck7.v(str);
            if (k3bVarV == null) {
                return null;
            }
            int iIntValue = ((Number) k3bVarV.q).intValue();
            int iIntValue2 = ((Number) k3bVarV.t).intValue();
            String strB = vtgVar.b();
            d29Var.v = vtgVar;
            d29Var.w = iIntValue;
            d29Var.x = iIntValue2;
            d29Var.A = 1;
            Object objH = this.f.h(iIntValue, iIntValue2, d29Var, strB);
            jc3 jc3Var = jc3.q;
            if (objH == jc3Var) {
                return jc3Var;
            }
            vtgVar2 = vtgVar;
            i = iIntValue2;
            i2 = iIntValue;
            obj = objH;
        } else {
            if (i4 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = d29Var.x;
            i2 = d29Var.w;
            vtgVar2 = d29Var.v;
            d26.N(obj);
        }
        lv4 lv4Var = (lv4) obj;
        Integer num = lv4Var != null ? lv4Var.f : null;
        if (num != null) {
            return new k3b("episode", String.valueOf(num.intValue()));
        }
        leg.X0(this.l.a, null, tb2.q(cg5.s(i2, i, "No TMDB id for S", "E", " of "), vtgVar2.b(), ": its plays cannot be found"), false);
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(List list, la3 la3Var) {
        f19 f19Var;
        List list2;
        Iterator it;
        if (la3Var instanceof f19) {
            f19Var = (f19) la3Var;
            int i = f19Var.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                f19Var.z = i - Integer.MIN_VALUE;
            } else {
                f19Var = new f19(this, la3Var);
            }
        } else {
            f19Var = new f19(this, la3Var);
        }
        Object obj = f19Var.x;
        int i2 = f19Var.z;
        if (i2 == 0) {
            d26.N(obj);
            ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                u09 u09Var = (u09) it2.next();
                arrayList.add(u09Var.b().b() + ":" + u09Var.b().q());
            }
            List listY1 = ql2.y1(ql2.C1(arrayList));
            list2 = listY1;
            it = ql2.D0(listY1, 900).iterator();
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = f19Var.w;
            list2 = f19Var.v;
            d26.N(obj);
        }
        while (it.hasNext()) {
            List list3 = (List) it.next();
            f19Var.v = list2;
            f19Var.w = it;
            f19Var.z = 1;
            Object objK = this.h.k(f19Var, de6.u, list3);
            jc3 jc3Var = jc3.q;
            if (objK == jc3Var) {
                return jc3Var;
            }
        }
        this.i.b(dlc.v, wv0.w, list2);
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(la3 la3Var, de6 de6Var, List list) {
        g19 g19Var;
        List list2;
        de6 de6Var2;
        Iterator it;
        if (la3Var instanceof g19) {
            g19Var = (g19) la3Var;
            int i = g19Var.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                g19Var.A = i - Integer.MIN_VALUE;
            } else {
                g19Var = new g19(this, la3Var);
            }
        } else {
            g19Var = new g19(this, la3Var);
        }
        Object obj = g19Var.y;
        int i2 = g19Var.A;
        if (i2 == 0) {
            d26.N(obj);
            ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add(((u09) it2.next()).b().b());
            }
            List listY1 = ql2.y1(ql2.C1(arrayList));
            Iterator it3 = ql2.D0(listY1, 900).iterator();
            list2 = listY1;
            de6Var2 = de6Var;
            it = it3;
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = g19Var.x;
            list2 = g19Var.w;
            de6 de6Var3 = g19Var.v;
            d26.N(obj);
            de6Var2 = de6Var3;
        }
        while (it.hasNext()) {
            List list3 = (List) it.next();
            wh9 wh9Var = wh9.u;
            g19Var.v = de6Var2;
            g19Var.w = list2;
            g19Var.x = it;
            g19Var.A = 1;
            Object objJ = this.h.j(de6Var2, wh9Var, list3, g19Var);
            jc3 jc3Var = jc3.q;
            if (objJ == jc3Var) {
                return jc3Var;
            }
        }
        this.i.b(dlc.v, wv0.w, list2);
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(List list, ja3 ja3Var) {
        h19 h19Var;
        Iterator it;
        if (ja3Var instanceof h19) {
            h19Var = (h19) ja3Var;
            int i = h19Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                h19Var.y = i - Integer.MIN_VALUE;
            } else {
                h19Var = new h19(this, ja3Var);
            }
        } else {
            h19Var = new h19(this, ja3Var);
        }
        Object obj = h19Var.w;
        int i2 = h19Var.y;
        if (i2 == 0) {
            d26.N(obj);
            ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                bjb.x(((u09) it2.next()).b().g(), arrayList);
            }
            it = ql2.D0(arrayList, 900).iterator();
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = h19Var.v;
            d26.N(obj);
        }
        while (it.hasNext()) {
            List list2 = (List) it.next();
            h19Var.v = it;
            h19Var.y = 1;
            Object objE = this.c.e(list2, h19Var);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(ik5 ik5Var, la3 la3Var) throws Throwable {
        i19 i19Var;
        ik5 ik5Var2;
        v4a v4aVar;
        Throwable th;
        v4a v4aVar2;
        if (la3Var instanceof i19) {
            i19Var = (i19) la3Var;
            int i = i19Var.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                i19Var.z = i - Integer.MIN_VALUE;
            } else {
                i19Var = new i19(this, la3Var);
            }
        } else {
            i19Var = new i19(this, la3Var);
        }
        Object objE = i19Var.x;
        int i2 = i19Var.z;
        Object obj = jc3.q;
        try {
            if (i2 == 0) {
                d26.N(objE);
                i19Var.v = ik5Var;
                v4a v4aVar3 = this.m;
                i19Var.w = v4aVar3;
                i19Var.z = 1;
                if (v4aVar3.c(i19Var) != obj) {
                    ik5Var2 = ik5Var;
                    v4aVar = v4aVar3;
                }
                return obj;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                v4aVar2 = i19Var.w;
                try {
                    d26.N(objE);
                    d19 d19Var = (d19) objE;
                    v4aVar2.g(null);
                    return d19Var;
                } catch (Throwable th2) {
                    th = th2;
                    v4aVar2.g(null);
                    throw th;
                }
            }
            v4aVar = i19Var.w;
            ik5Var2 = i19Var.v;
            d26.N(objE);
            i19Var.v = null;
            i19Var.w = v4aVar;
            i19Var.z = 2;
            objE = e(ik5Var2, i19Var);
            if (objE != obj) {
                v4aVar2 = v4aVar;
                d19 d19Var2 = (d19) objE;
                v4aVar2.g(null);
                return d19Var2;
            }
            return obj;
        } catch (Throwable th3) {
            v4a v4aVar4 = v4aVar;
            th = th3;
            v4aVar2 = v4aVar4;
            v4aVar2.g(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:24:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:27:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:29:0x0104  */
    /* JADX WARN: Code duplicated, block: B:32:0x0119 A[LOOP:0: B:30:0x0113->B:32:0x0119, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:35:0x013b  */
    /* JADX WARN: Code duplicated, block: B:37:0x015c  */
    /* JADX WARN: Code duplicated, block: B:39:0x0161  */
    /* JADX WARN: Code duplicated, block: B:43:0x0173  */
    /* JADX WARN: Code duplicated, block: B:45:0x0183  */
    /* JADX WARN: Code duplicated, block: B:46:0x018a  */
    /* JADX WARN: Code duplicated, block: B:48:0x018e  */
    /* JADX WARN: Code duplicated, block: B:50:0x019a  */
    /* JADX WARN: Code duplicated, block: B:55:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:61:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:64:0x0206  */
    /* JADX WARN: Code duplicated, block: B:70:0x024d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x01d1 -> B:59:0x01dc). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:64:0x0206 -> B:65:0x020e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object e(defpackage.ik5 r27, defpackage.la3 r28) {
        /*
            Method dump skipped, instruction units count: 610
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e29.e(ik5, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:133:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    /* JADX WARN: Code duplicated, block: B:96:0x0289  */
    /* JADX WARN: Code duplicated, block: B:99:0x02a8  */
    public final Object f(List list, pbd pbdVar, String str, p99 p99Var, z99 z99Var, ia9 ia9Var, List list2, ut5 ut5Var, boolean z, la3 la3Var) {
        k19 k19Var;
        Object obj;
        String str2;
        List list3;
        List list4;
        List list5;
        List list6;
        List list7;
        List list8;
        List list9;
        List list10;
        List list11;
        List list12;
        boolean zIsEmpty;
        String strD;
        List list13;
        List list14;
        List list15;
        List list16;
        List list17;
        boolean z2 = z;
        if (la3Var instanceof k19) {
            k19Var = (k19) la3Var;
            int i = k19Var.E;
            if ((i & Integer.MIN_VALUE) != 0) {
                k19Var.E = i - Integer.MIN_VALUE;
            } else {
                k19Var = new k19(this, la3Var);
            }
        } else {
            k19Var = new k19(this, la3Var);
        }
        Object obj2 = k19Var.C;
        int i2 = k19Var.E;
        Object obj3 = jc3.q;
        if (i2 != 0) {
            if (i2 == 1) {
                list5 = k19Var.v;
                d26.N(obj2);
                return new v09(0, list5.size(), 0, 13);
            }
            if (i2 == 2) {
                boolean z3 = k19Var.B;
                list3 = k19Var.A;
                List list18 = k19Var.z;
                List list19 = k19Var.y;
                List list20 = k19Var.x;
                str2 = k19Var.w;
                d26.N(obj2);
                list9 = list19;
                list10 = list20;
                obj = obj3;
                z2 = z3;
                list4 = list18;
                list8 = list4;
                list7 = list10;
                list6 = list9;
            } else {
                if (i2 == 3) {
                    boolean z4 = k19Var.B;
                    list3 = k19Var.A;
                    List list21 = k19Var.z;
                    List list22 = k19Var.x;
                    String str3 = k19Var.w;
                    d26.N(obj2);
                    list11 = list22;
                    str2 = str3;
                    obj = obj3;
                    z2 = z4;
                    list12 = list21;
                    zIsEmpty = list11.isEmpty();
                    list16 = list12;
                    list15 = list11;
                    if (!zIsEmpty) {
                        strD = bjb.D(str2, " reported a transient error");
                        k19Var.v = null;
                        k19Var.w = null;
                        k19Var.x = list11;
                        k19Var.y = null;
                        k19Var.z = list12;
                        k19Var.A = list3;
                        k19Var.B = z2;
                        k19Var.E = 4;
                        if (y(k19Var, strD, list11) == obj) {
                            return obj;
                        }
                        list13 = list3;
                        list14 = list11;
                        list17 = list12;
                    }
                    return new v09(list3.size(), list15.size(), list16.size(), 8);
                }
                if (i2 != 4) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                list13 = k19Var.A;
                List list23 = k19Var.z;
                List list24 = k19Var.x;
                d26.N(obj2);
                list17 = list23;
                list14 = list24;
            }
            list15 = list14;
            list3 = list13;
            list16 = list17;
            return new v09(list3.size(), list15.size(), list16.size(), 8);
        }
        d26.N(obj2);
        boolean zA = pbdVar.a();
        int i3 = pbdVar.a;
        if (!zA && (!z2 || i3 != 404)) {
            String strC = bjb.C(i3, "HTTP ");
            k19Var.v = list;
            k19Var.w = null;
            k19Var.B = z2;
            k19Var.E = 1;
            if (y(k19Var, strC, list) == obj3) {
                return obj3;
            }
            list5 = list;
            return new v09(0, list5.size(), 0, 13);
        }
        ef8 ef8Var = this.l;
        if (z99Var != null) {
            z99Var.b(p99Var, ef8Var, str);
        }
        Set setH = h(ia9Var, list2);
        List list25 = list2 == null ? mp4.q : list2;
        ArrayList arrayList = new ArrayList();
        for (Object obj4 : list25) {
            if (!f29.a((y99) obj4)) {
                arrayList.add(obj4);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj5 = arrayList.get(i4);
            i4++;
            Integer numK0 = xg7.K0((y99) obj5);
            String strValueOf = numK0 != null ? String.valueOf(numK0.intValue()) : null;
            if (strValueOf != null) {
                arrayList2.add(strValueOf);
            }
        }
        Set setL0 = cce.l0(ql2.D1(arrayList2), setH);
        if (list2 != null && !list2.isEmpty() && setH.isEmpty() && setL0.isEmpty()) {
            int size2 = list2.size();
            ArrayList arrayList3 = new ArrayList();
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                String strA = ((y99) it.next()).a();
                if (strA != null) {
                    arrayList3.add(strA);
                }
            }
            ef8Var.b(str + " reported " + size2 + " unattributable errors: " + arrayList3);
        }
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        for (Object obj6 : list) {
            if (setL0.contains(((u09) obj6).b().b())) {
                arrayList4.add(obj6);
            } else {
                arrayList5.add(obj6);
            }
        }
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        int size3 = arrayList5.size();
        int i5 = 0;
        while (i5 < size3) {
            Object obj7 = arrayList5.get(i5);
            i5++;
            if (setH.contains(((u09) obj7).b().b())) {
                arrayList6.add(obj7);
            } else {
                arrayList7.add(obj7);
            }
        }
        int size4 = arrayList6.size();
        int i6 = 0;
        while (i6 < size4) {
            u09 u09Var = (u09) arrayList6.get(i6);
            leg.X0(ef8Var.a, null, str + " rejected " + u09Var.b().l() + " id=" + u09Var.b().g() + " backendId=" + u09Var.b().b() + " permanently", false);
            size4 = size4;
            i6++;
            obj3 = obj3;
        }
        Object obj8 = obj3;
        if (arrayList7.isEmpty() || ut5Var == null) {
            obj = obj8;
            str2 = str;
            list3 = arrayList7;
            list8 = arrayList6;
            list7 = arrayList4;
            list6 = arrayList5;
        } else {
            k19Var.v = null;
            k19Var.w = str;
            k19Var.x = arrayList4;
            k19Var.y = arrayList5;
            k19Var.z = arrayList6;
            k19Var.A = arrayList7;
            k19Var.B = z2;
            k19Var.E = 2;
            obj = obj8;
            if (ut5Var.p(arrayList7, k19Var) == obj) {
                return obj;
            }
            str2 = str;
            list3 = arrayList7;
            list4 = arrayList6;
            list10 = arrayList4;
            list9 = arrayList5;
            list8 = list4;
            list7 = list10;
            list6 = list9;
        }
        k19Var.v = null;
        k19Var.w = str2;
        k19Var.x = list7;
        k19Var.y = null;
        k19Var.z = list8;
        k19Var.A = list3;
        k19Var.B = z2;
        k19Var.E = 3;
        list12 = list8;
        list11 = list7;
        if (c(list6, k19Var) == obj) {
            return obj;
        }
        zIsEmpty = list11.isEmpty();
        list16 = list12;
        list15 = list11;
        if (!zIsEmpty) {
            strD = bjb.D(str2, " reported a transient error");
            k19Var.v = null;
            k19Var.w = null;
            k19Var.x = list11;
            k19Var.y = null;
            k19Var.z = list12;
            k19Var.A = list3;
            k19Var.B = z2;
            k19Var.E = 4;
            if (y(k19Var, strD, list11) == obj) {
                return obj;
            }
            list13 = list3;
            list14 = list11;
            list17 = list12;
            list15 = list14;
            list3 = list13;
            list16 = list17;
        }
        return new v09(list3.size(), list15.size(), list16.size(), 8);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00bb A[Catch: Exception -> 0x00cc, CancellationException -> 0x014c, TryCatch #0 {Exception -> 0x00cc, blocks: (B:41:0x00b3, B:43:0x00bb, B:45:0x00be, B:49:0x00c7, B:37:0x00a2), top: B:81:0x00a2 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00be A[Catch: Exception -> 0x00cc, CancellationException -> 0x014c, TryCatch #0 {Exception -> 0x00cc, blocks: (B:41:0x00b3, B:43:0x00bb, B:45:0x00be, B:49:0x00c7, B:37:0x00a2), top: B:81:0x00a2 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c7 A[Catch: Exception -> 0x00cc, CancellationException -> 0x014c, TRY_LEAVE, TryCatch #0 {Exception -> 0x00cc, blocks: (B:41:0x00b3, B:43:0x00bb, B:45:0x00be, B:49:0x00c7, B:37:0x00a2), top: B:81:0x00a2 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00e8 A[PHI: r12 r13
      0x00e8: PHI (r12v2 u09) = (r12v1 u09), (r12v9 u09) binds: [B:52:0x00cd, B:48:0x00c5] A[DONT_GENERATE, DONT_INLINE]
      0x00e8: PHI (r13v8 java.lang.String) = (r13v7 java.lang.String), (r13v11 java.lang.String) binds: [B:52:0x00cd, B:48:0x00c5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(u09 u09Var, la3 la3Var) {
        l19 l19Var;
        String strX1;
        Integer num;
        String strValueOf;
        k3b k3bVar;
        Object objB;
        mt8 mt8Var;
        pbd pbdVar;
        if (la3Var instanceof l19) {
            l19Var = (l19) la3Var;
            int i = l19Var.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                l19Var.z = i - Integer.MIN_VALUE;
            } else {
                l19Var = new l19(this, la3Var);
            }
        } else {
            l19Var = new l19(this, la3Var);
        }
        Object obj = l19Var.x;
        int i2 = l19Var.z;
        y09 y09Var = y09.a;
        Object obj2 = null;
        try {
            if (i2 == 0) {
                d26.N(obj);
                String strR = u09Var.b().r();
                if (strR != null) {
                    gu3 gu3Var = gu3.a;
                    if (gu3.s(strR) || strR.length() < 16) {
                        strR = null;
                    }
                    if (strR != null) {
                        strX1 = xcg.x1(16, strR);
                        if (u09Var.b().j() == wh9.t) {
                            k3bVar = new k3b("movie", u09Var.b().b());
                        } else {
                            lv4 lv4VarC = u09Var.c();
                            if (lv4VarC != null && (num = lv4VarC.f) != null && (strValueOf = String.valueOf(num.intValue())) != null) {
                                k3bVar = new k3b("episode", strValueOf);
                            }
                        }
                        String str = (String) k3bVar.q;
                        String str2 = (String) k3bVar.t;
                        try {
                            t69 t69Var = this.a;
                            l19Var.v = u09Var;
                            l19Var.w = strX1;
                            l19Var.z = 1;
                            objB = t69.b(t69Var, str, str2, l19Var);
                            jc3 jc3Var = jc3.q;
                            if (objB == jc3Var) {
                                return jc3Var;
                            }
                            pbdVar = (pbd) objB;
                            if (pbdVar.a == 429) {
                                return a19.a;
                            }
                            if (!pbdVar.a()) {
                                pbdVar = null;
                            }
                            if (pbdVar != null) {
                                mt8Var = (mt8) pbdVar.d;
                            } else {
                                mt8Var = null;
                            }
                        } catch (Exception e) {
                            e = e;
                            leg.X0(this.l.a, null, b3.l(u09Var.b().g(), "Play lookup for ", " failed: ", e.getMessage()), false);
                        }
                    }
                }
                return y09Var;
            }
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            String str3 = l19Var.w;
            u09 u09Var2 = l19Var.v;
            try {
                d26.N(obj);
                strX1 = str3;
                u09Var = u09Var2;
                objB = obj;
                pbdVar = (pbd) objB;
                if (pbdVar.a == 429) {
                    return a19.a;
                }
                if (!pbdVar.a()) {
                    pbdVar = null;
                }
                if (pbdVar != null) {
                    mt8Var = (mt8) pbdVar.d;
                } else {
                    mt8Var = null;
                }
            } catch (Exception e2) {
                strX1 = str3;
                u09Var = u09Var2;
                e = e2;
                leg.X0(this.l.a, null, b3.l(u09Var.b().g(), "Play lookup for ", " failed: ", e.getMessage()), false);
            }
            w09 w09Var = w09.a;
            if (mt8Var == null) {
                return w09Var;
            }
            for (Object obj3 : mt8Var.a()) {
                String strB = ((pt8) obj3).b();
                if (e77.i(strB != null ? xcg.x1(16, strB) : null, strX1)) {
                    obj2 = obj3;
                    break;
                }
            }
            pt8 pt8Var = (pt8) obj2;
            gu3 gu3Var2 = gu3.a;
            boolean z = gu3.A() - u09Var.b().d() < 600000;
            if (pt8Var != null) {
                return new x09(String.valueOf(pt8Var.a()));
            }
            if (z) {
                return z09.a;
            }
            return mt8Var.b() ? w09Var : y09Var;
        } catch (CancellationException e3) {
            throw e3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:104:0x01c3 A[Catch: Exception -> 0x0235, CancellationException -> 0x027e, TRY_ENTER, TRY_LEAVE, TryCatch #0 {CancellationException -> 0x027e, blocks: (B:14:0x0045, B:122:0x0218, B:17:0x0050, B:127:0x022f, B:20:0x005b, B:112:0x01ec, B:23:0x0066, B:117:0x0203, B:26:0x0071, B:102:0x01c0, B:29:0x007c, B:107:0x01d7, B:32:0x0087, B:77:0x0151, B:35:0x0092, B:82:0x0167, B:38:0x009d, B:87:0x017d, B:41:0x00a8, B:92:0x0193, B:44:0x00b3, B:97:0x01a9, B:61:0x0107, B:72:0x0122, B:74:0x013e, B:79:0x0154, B:84:0x016a, B:89:0x0180, B:94:0x0196, B:99:0x01ac, B:104:0x01c3, B:109:0x01da, B:114:0x01ef, B:119:0x0206, B:124:0x021b), top: B:144:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:106:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:109:0x01da A[Catch: Exception -> 0x0235, CancellationException -> 0x027e, TRY_ENTER, TRY_LEAVE, TryCatch #0 {CancellationException -> 0x027e, blocks: (B:14:0x0045, B:122:0x0218, B:17:0x0050, B:127:0x022f, B:20:0x005b, B:112:0x01ec, B:23:0x0066, B:117:0x0203, B:26:0x0071, B:102:0x01c0, B:29:0x007c, B:107:0x01d7, B:32:0x0087, B:77:0x0151, B:35:0x0092, B:82:0x0167, B:38:0x009d, B:87:0x017d, B:41:0x00a8, B:92:0x0193, B:44:0x00b3, B:97:0x01a9, B:61:0x0107, B:72:0x0122, B:74:0x013e, B:79:0x0154, B:84:0x016a, B:89:0x0180, B:94:0x0196, B:99:0x01ac, B:104:0x01c3, B:109:0x01da, B:114:0x01ef, B:119:0x0206, B:124:0x021b), top: B:144:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:111:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:114:0x01ef A[Catch: Exception -> 0x0235, CancellationException -> 0x027e, TRY_ENTER, TRY_LEAVE, TryCatch #0 {CancellationException -> 0x027e, blocks: (B:14:0x0045, B:122:0x0218, B:17:0x0050, B:127:0x022f, B:20:0x005b, B:112:0x01ec, B:23:0x0066, B:117:0x0203, B:26:0x0071, B:102:0x01c0, B:29:0x007c, B:107:0x01d7, B:32:0x0087, B:77:0x0151, B:35:0x0092, B:82:0x0167, B:38:0x009d, B:87:0x017d, B:41:0x00a8, B:92:0x0193, B:44:0x00b3, B:97:0x01a9, B:61:0x0107, B:72:0x0122, B:74:0x013e, B:79:0x0154, B:84:0x016a, B:89:0x0180, B:94:0x0196, B:99:0x01ac, B:104:0x01c3, B:109:0x01da, B:114:0x01ef, B:119:0x0206, B:124:0x021b), top: B:144:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:116:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:119:0x0206 A[Catch: Exception -> 0x0235, CancellationException -> 0x027e, TRY_ENTER, TRY_LEAVE, TryCatch #0 {CancellationException -> 0x027e, blocks: (B:14:0x0045, B:122:0x0218, B:17:0x0050, B:127:0x022f, B:20:0x005b, B:112:0x01ec, B:23:0x0066, B:117:0x0203, B:26:0x0071, B:102:0x01c0, B:29:0x007c, B:107:0x01d7, B:32:0x0087, B:77:0x0151, B:35:0x0092, B:82:0x0167, B:38:0x009d, B:87:0x017d, B:41:0x00a8, B:92:0x0193, B:44:0x00b3, B:97:0x01a9, B:61:0x0107, B:72:0x0122, B:74:0x013e, B:79:0x0154, B:84:0x016a, B:89:0x0180, B:94:0x0196, B:99:0x01ac, B:104:0x01c3, B:109:0x01da, B:114:0x01ef, B:119:0x0206, B:124:0x021b), top: B:144:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:121:0x0214  */
    /* JADX WARN: Code duplicated, block: B:124:0x021b A[Catch: Exception -> 0x0235, CancellationException -> 0x027e, TRY_ENTER, TRY_LEAVE, TryCatch #0 {CancellationException -> 0x027e, blocks: (B:14:0x0045, B:122:0x0218, B:17:0x0050, B:127:0x022f, B:20:0x005b, B:112:0x01ec, B:23:0x0066, B:117:0x0203, B:26:0x0071, B:102:0x01c0, B:29:0x007c, B:107:0x01d7, B:32:0x0087, B:77:0x0151, B:35:0x0092, B:82:0x0167, B:38:0x009d, B:87:0x017d, B:41:0x00a8, B:92:0x0193, B:44:0x00b3, B:97:0x01a9, B:61:0x0107, B:72:0x0122, B:74:0x013e, B:79:0x0154, B:84:0x016a, B:89:0x0180, B:94:0x0196, B:99:0x01ac, B:104:0x01c3, B:109:0x01da, B:114:0x01ef, B:119:0x0206, B:124:0x021b), top: B:144:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:126:0x022b  */
    /* JADX WARN: Code duplicated, block: B:145:0x0107 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:64:0x010f  */
    /* JADX WARN: Code duplicated, block: B:66:0x0113  */
    /* JADX WARN: Code duplicated, block: B:68:0x0119  */
    /* JADX WARN: Code duplicated, block: B:70:0x011d  */
    /* JADX WARN: Code duplicated, block: B:72:0x0122 A[Catch: Exception -> 0x0235, CancellationException -> 0x027e, TRY_ENTER, TryCatch #0 {CancellationException -> 0x027e, blocks: (B:14:0x0045, B:122:0x0218, B:17:0x0050, B:127:0x022f, B:20:0x005b, B:112:0x01ec, B:23:0x0066, B:117:0x0203, B:26:0x0071, B:102:0x01c0, B:29:0x007c, B:107:0x01d7, B:32:0x0087, B:77:0x0151, B:35:0x0092, B:82:0x0167, B:38:0x009d, B:87:0x017d, B:41:0x00a8, B:92:0x0193, B:44:0x00b3, B:97:0x01a9, B:61:0x0107, B:72:0x0122, B:74:0x013e, B:79:0x0154, B:84:0x016a, B:89:0x0180, B:94:0x0196, B:99:0x01ac, B:104:0x01c3, B:109:0x01da, B:114:0x01ef, B:119:0x0206, B:124:0x021b), top: B:144:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:74:0x013e A[Catch: Exception -> 0x0235, CancellationException -> 0x027e, TRY_LEAVE, TryCatch #0 {CancellationException -> 0x027e, blocks: (B:14:0x0045, B:122:0x0218, B:17:0x0050, B:127:0x022f, B:20:0x005b, B:112:0x01ec, B:23:0x0066, B:117:0x0203, B:26:0x0071, B:102:0x01c0, B:29:0x007c, B:107:0x01d7, B:32:0x0087, B:77:0x0151, B:35:0x0092, B:82:0x0167, B:38:0x009d, B:87:0x017d, B:41:0x00a8, B:92:0x0193, B:44:0x00b3, B:97:0x01a9, B:61:0x0107, B:72:0x0122, B:74:0x013e, B:79:0x0154, B:84:0x016a, B:89:0x0180, B:94:0x0196, B:99:0x01ac, B:104:0x01c3, B:109:0x01da, B:114:0x01ef, B:119:0x0206, B:124:0x021b), top: B:144:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:76:0x014d  */
    /* JADX WARN: Code duplicated, block: B:79:0x0154 A[Catch: Exception -> 0x0235, CancellationException -> 0x027e, TRY_ENTER, TRY_LEAVE, TryCatch #0 {CancellationException -> 0x027e, blocks: (B:14:0x0045, B:122:0x0218, B:17:0x0050, B:127:0x022f, B:20:0x005b, B:112:0x01ec, B:23:0x0066, B:117:0x0203, B:26:0x0071, B:102:0x01c0, B:29:0x007c, B:107:0x01d7, B:32:0x0087, B:77:0x0151, B:35:0x0092, B:82:0x0167, B:38:0x009d, B:87:0x017d, B:41:0x00a8, B:92:0x0193, B:44:0x00b3, B:97:0x01a9, B:61:0x0107, B:72:0x0122, B:74:0x013e, B:79:0x0154, B:84:0x016a, B:89:0x0180, B:94:0x0196, B:99:0x01ac, B:104:0x01c3, B:109:0x01da, B:114:0x01ef, B:119:0x0206, B:124:0x021b), top: B:144:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    /* JADX WARN: Code duplicated, block: B:81:0x0163  */
    /* JADX WARN: Code duplicated, block: B:84:0x016a A[Catch: Exception -> 0x0235, CancellationException -> 0x027e, TRY_ENTER, TRY_LEAVE, TryCatch #0 {CancellationException -> 0x027e, blocks: (B:14:0x0045, B:122:0x0218, B:17:0x0050, B:127:0x022f, B:20:0x005b, B:112:0x01ec, B:23:0x0066, B:117:0x0203, B:26:0x0071, B:102:0x01c0, B:29:0x007c, B:107:0x01d7, B:32:0x0087, B:77:0x0151, B:35:0x0092, B:82:0x0167, B:38:0x009d, B:87:0x017d, B:41:0x00a8, B:92:0x0193, B:44:0x00b3, B:97:0x01a9, B:61:0x0107, B:72:0x0122, B:74:0x013e, B:79:0x0154, B:84:0x016a, B:89:0x0180, B:94:0x0196, B:99:0x01ac, B:104:0x01c3, B:109:0x01da, B:114:0x01ef, B:119:0x0206, B:124:0x021b), top: B:144:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:86:0x0179  */
    /* JADX WARN: Code duplicated, block: B:89:0x0180 A[Catch: Exception -> 0x0235, CancellationException -> 0x027e, TRY_ENTER, TRY_LEAVE, TryCatch #0 {CancellationException -> 0x027e, blocks: (B:14:0x0045, B:122:0x0218, B:17:0x0050, B:127:0x022f, B:20:0x005b, B:112:0x01ec, B:23:0x0066, B:117:0x0203, B:26:0x0071, B:102:0x01c0, B:29:0x007c, B:107:0x01d7, B:32:0x0087, B:77:0x0151, B:35:0x0092, B:82:0x0167, B:38:0x009d, B:87:0x017d, B:41:0x00a8, B:92:0x0193, B:44:0x00b3, B:97:0x01a9, B:61:0x0107, B:72:0x0122, B:74:0x013e, B:79:0x0154, B:84:0x016a, B:89:0x0180, B:94:0x0196, B:99:0x01ac, B:104:0x01c3, B:109:0x01da, B:114:0x01ef, B:119:0x0206, B:124:0x021b), top: B:144:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:91:0x018f  */
    /* JADX WARN: Code duplicated, block: B:94:0x0196 A[Catch: Exception -> 0x0235, CancellationException -> 0x027e, TRY_ENTER, TRY_LEAVE, TryCatch #0 {CancellationException -> 0x027e, blocks: (B:14:0x0045, B:122:0x0218, B:17:0x0050, B:127:0x022f, B:20:0x005b, B:112:0x01ec, B:23:0x0066, B:117:0x0203, B:26:0x0071, B:102:0x01c0, B:29:0x007c, B:107:0x01d7, B:32:0x0087, B:77:0x0151, B:35:0x0092, B:82:0x0167, B:38:0x009d, B:87:0x017d, B:41:0x00a8, B:92:0x0193, B:44:0x00b3, B:97:0x01a9, B:61:0x0107, B:72:0x0122, B:74:0x013e, B:79:0x0154, B:84:0x016a, B:89:0x0180, B:94:0x0196, B:99:0x01ac, B:104:0x01c3, B:109:0x01da, B:114:0x01ef, B:119:0x0206, B:124:0x021b), top: B:144:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:96:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:99:0x01ac A[Catch: Exception -> 0x0235, CancellationException -> 0x027e, TRY_ENTER, TRY_LEAVE, TryCatch #0 {CancellationException -> 0x027e, blocks: (B:14:0x0045, B:122:0x0218, B:17:0x0050, B:127:0x022f, B:20:0x005b, B:112:0x01ec, B:23:0x0066, B:117:0x0203, B:26:0x0071, B:102:0x01c0, B:29:0x007c, B:107:0x01d7, B:32:0x0087, B:77:0x0151, B:35:0x0092, B:82:0x0167, B:38:0x009d, B:87:0x017d, B:41:0x00a8, B:92:0x0193, B:44:0x00b3, B:97:0x01a9, B:61:0x0107, B:72:0x0122, B:74:0x013e, B:79:0x0154, B:84:0x016a, B:89:0x0180, B:94:0x0196, B:99:0x01ac, B:104:0x01c3, B:109:0x01da, B:114:0x01ef, B:119:0x0206, B:124:0x021b), top: B:144:0x002f }] */
    /* JADX WARN: Instruction removed from duplicated block: B:72:0x0122, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v41 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r16v0, types: [e29] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v43 */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v34 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r9v3 */
    public final Object k(List list, la3 la3Var) {
        m19 m19Var;
        ?? r2;
        ?? r6;
        ?? r0;
        rmg rmgVar;
        List list2;
        List list3;
        int iOrdinal;
        Object objL;
        Object objL2;
        dlc dlcVar;
        Object objN;
        Object objN2;
        dlc dlcVar2;
        Object objN3;
        Object objN4;
        Object objS;
        Object objT;
        Object objO;
        Object objP;
        Object objQ;
        String str = this.l.a;
        if (la3Var instanceof m19) {
            m19Var = (m19) la3Var;
            int i = m19Var.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                m19Var.A = i - Integer.MIN_VALUE;
            } else {
                m19Var = new m19(this, la3Var);
            }
        } else {
            m19Var = new m19(this, la3Var);
        }
        Object obj = m19Var.y;
        int i2 = m19Var.A;
        ?? r9 = 1;
        jc3 jc3Var = jc3.q;
        try {
            try {
                switch (i2) {
                    case 0:
                        d26.N(obj);
                        rmg rmgVarL = ((vtg) ql2.K0(list)).l();
                        if (rmgVarL == rmg.d0) {
                            m19Var.v = null;
                            m19Var.w = null;
                            m19Var.A = 1;
                            Object objR = r(list, m19Var);
                            if (objR != jc3Var) {
                                return objR;
                            }
                        } else {
                            m19Var.v = list;
                            m19Var.w = rmgVarL;
                            m19Var.A = 2;
                            Object objX = x(list, m19Var);
                            if (objX != jc3Var) {
                                rmgVar = rmgVarL;
                                obj = objX;
                                list2 = list;
                                list3 = (List) obj;
                                if (list3.isEmpty()) {
                                    return new v09(0, 0, list2.size(), 11);
                                }
                                try {
                                    iOrdinal = rmgVar.ordinal();
                                    if (iOrdinal != 17) {
                                        m19Var.v = list2;
                                        m19Var.w = rmgVar;
                                        m19Var.x = list3;
                                        m19Var.A = 12;
                                        objL = l(list3, true, m19Var);
                                        if (objL != jc3Var) {
                                            obj = objL;
                                            return (v09) obj;
                                        }
                                    } else if (iOrdinal != 18) {
                                        dlcVar = dlc.u;
                                        if (iOrdinal != 26) {
                                            m19Var.v = list2;
                                            m19Var.w = rmgVar;
                                            m19Var.x = list3;
                                            m19Var.A = 10;
                                            objN = n(list3, dlcVar, true, m19Var);
                                            if (objN != jc3Var) {
                                                obj = objN;
                                                return (v09) obj;
                                            }
                                        } else if (iOrdinal != 27) {
                                            dlcVar2 = dlc.q;
                                            switch (iOrdinal) {
                                                case 0:
                                                    m19Var.v = list2;
                                                    m19Var.w = rmgVar;
                                                    m19Var.x = list3;
                                                    m19Var.A = 8;
                                                    objN3 = n(list3, dlcVar2, true, m19Var);
                                                    if (objN3 != jc3Var) {
                                                        obj = objN3;
                                                        return (v09) obj;
                                                    }
                                                    break;
                                                case 1:
                                                    m19Var.v = list2;
                                                    m19Var.w = rmgVar;
                                                    m19Var.x = list3;
                                                    m19Var.A = 9;
                                                    objN4 = n(list3, dlcVar2, false, m19Var);
                                                    if (objN4 != jc3Var) {
                                                        obj = objN4;
                                                        return (v09) obj;
                                                    }
                                                    break;
                                                case 2:
                                                    m19Var.v = list2;
                                                    m19Var.w = rmgVar;
                                                    m19Var.x = list3;
                                                    m19Var.A = 3;
                                                    objS = s(list3, m19Var);
                                                    if (objS != jc3Var) {
                                                        obj = objS;
                                                        return (v09) obj;
                                                    }
                                                    break;
                                                case 3:
                                                    m19Var.v = list2;
                                                    m19Var.w = rmgVar;
                                                    m19Var.x = list3;
                                                    m19Var.A = 4;
                                                    objT = t(list3, m19Var);
                                                    if (objT != jc3Var) {
                                                        obj = objT;
                                                        return (v09) obj;
                                                    }
                                                    break;
                                                case 4:
                                                    m19Var.v = list2;
                                                    m19Var.w = rmgVar;
                                                    m19Var.x = list3;
                                                    m19Var.A = 5;
                                                    objO = o(list3, m19Var);
                                                    if (objO != jc3Var) {
                                                        obj = objO;
                                                        return (v09) obj;
                                                    }
                                                    break;
                                                case 5:
                                                    m19Var.v = list2;
                                                    m19Var.w = rmgVar;
                                                    m19Var.x = list3;
                                                    m19Var.A = 6;
                                                    objP = p(list3, m19Var);
                                                    if (objP != jc3Var) {
                                                        obj = objP;
                                                        return (v09) obj;
                                                    }
                                                    break;
                                                case 6:
                                                    m19Var.v = list2;
                                                    m19Var.w = rmgVar;
                                                    m19Var.x = list3;
                                                    m19Var.A = 7;
                                                    objQ = q(list3, m19Var);
                                                    if (objQ != jc3Var) {
                                                        obj = objQ;
                                                        return (v09) obj;
                                                    }
                                                    break;
                                                default:
                                                    leg.X0(str, null, "Unexpected op " + rmgVar + " reached the MDBList drain — leaving it queued", false);
                                                    return new v09(0, 0, 0, 15);
                                            }
                                        } else {
                                            m19Var.v = list2;
                                            m19Var.w = rmgVar;
                                            m19Var.x = list3;
                                            m19Var.A = 11;
                                            objN2 = n(list3, dlcVar, false, m19Var);
                                            if (objN2 != jc3Var) {
                                                obj = objN2;
                                                return (v09) obj;
                                            }
                                        }
                                    } else {
                                        m19Var.v = list2;
                                        m19Var.w = rmgVar;
                                        m19Var.x = list3;
                                        m19Var.A = 13;
                                        objL2 = l(list3, false, m19Var);
                                        if (objL2 != jc3Var) {
                                            obj = objL2;
                                            return (v09) obj;
                                        }
                                    }
                                } catch (Exception e) {
                                    e = e;
                                    r9 = list2;
                                    r6 = rmgVar;
                                    r2 = list3;
                                    leg.g0(str, "MDBList push batch failed (op=" + r6 + ", size=" + r9.size() + ")", e);
                                    String message = e.getMessage();
                                    if (message == null) {
                                        message = "";
                                    }
                                    m19Var.v = null;
                                    m19Var.w = null;
                                    m19Var.x = r2;
                                    m19Var.A = 14;
                                    if (y(m19Var, message, r2) != jc3Var) {
                                        r0 = r2;
                                        return new v09(0, r0.size(), 0, 13);
                                    }
                                }
                            }
                        }
                        return jc3Var;
                    case 1:
                        d26.N(obj);
                        return obj;
                    case 2:
                        rmg rmgVar2 = m19Var.w;
                        list2 = m19Var.v;
                        d26.N(obj);
                        rmgVar = rmgVar2;
                        list3 = (List) obj;
                        if (list3.isEmpty()) {
                            return new v09(0, 0, list2.size(), 11);
                        }
                        iOrdinal = rmgVar.ordinal();
                        if (iOrdinal != 17) {
                            m19Var.v = list2;
                            m19Var.w = rmgVar;
                            m19Var.x = list3;
                            m19Var.A = 12;
                            objL = l(list3, true, m19Var);
                            if (objL != jc3Var) {
                                obj = objL;
                                return (v09) obj;
                            }
                        } else if (iOrdinal != 18) {
                            dlcVar = dlc.u;
                            if (iOrdinal != 26) {
                                m19Var.v = list2;
                                m19Var.w = rmgVar;
                                m19Var.x = list3;
                                m19Var.A = 10;
                                objN = n(list3, dlcVar, true, m19Var);
                                if (objN != jc3Var) {
                                    obj = objN;
                                    return (v09) obj;
                                }
                            } else if (iOrdinal != 27) {
                                dlcVar2 = dlc.q;
                                switch (iOrdinal) {
                                    case 0:
                                        m19Var.v = list2;
                                        m19Var.w = rmgVar;
                                        m19Var.x = list3;
                                        m19Var.A = 8;
                                        objN3 = n(list3, dlcVar2, true, m19Var);
                                        if (objN3 != jc3Var) {
                                            obj = objN3;
                                            return (v09) obj;
                                        }
                                        break;
                                    case 1:
                                        m19Var.v = list2;
                                        m19Var.w = rmgVar;
                                        m19Var.x = list3;
                                        m19Var.A = 9;
                                        objN4 = n(list3, dlcVar2, false, m19Var);
                                        if (objN4 != jc3Var) {
                                            obj = objN4;
                                            return (v09) obj;
                                        }
                                        break;
                                    case 2:
                                        m19Var.v = list2;
                                        m19Var.w = rmgVar;
                                        m19Var.x = list3;
                                        m19Var.A = 3;
                                        objS = s(list3, m19Var);
                                        if (objS != jc3Var) {
                                            obj = objS;
                                            return (v09) obj;
                                        }
                                        break;
                                    case 3:
                                        m19Var.v = list2;
                                        m19Var.w = rmgVar;
                                        m19Var.x = list3;
                                        m19Var.A = 4;
                                        objT = t(list3, m19Var);
                                        if (objT != jc3Var) {
                                            obj = objT;
                                            return (v09) obj;
                                        }
                                        break;
                                    case 4:
                                        m19Var.v = list2;
                                        m19Var.w = rmgVar;
                                        m19Var.x = list3;
                                        m19Var.A = 5;
                                        objO = o(list3, m19Var);
                                        if (objO != jc3Var) {
                                            obj = objO;
                                            return (v09) obj;
                                        }
                                        break;
                                    case 5:
                                        m19Var.v = list2;
                                        m19Var.w = rmgVar;
                                        m19Var.x = list3;
                                        m19Var.A = 6;
                                        objP = p(list3, m19Var);
                                        if (objP != jc3Var) {
                                            obj = objP;
                                            return (v09) obj;
                                        }
                                        break;
                                    case 6:
                                        m19Var.v = list2;
                                        m19Var.w = rmgVar;
                                        m19Var.x = list3;
                                        m19Var.A = 7;
                                        objQ = q(list3, m19Var);
                                        if (objQ != jc3Var) {
                                            obj = objQ;
                                            return (v09) obj;
                                        }
                                        break;
                                    default:
                                        leg.X0(str, null, "Unexpected op " + rmgVar + " reached the MDBList drain — leaving it queued", false);
                                        return new v09(0, 0, 0, 15);
                                }
                            } else {
                                m19Var.v = list2;
                                m19Var.w = rmgVar;
                                m19Var.x = list3;
                                m19Var.A = 11;
                                objN2 = n(list3, dlcVar, false, m19Var);
                                if (objN2 != jc3Var) {
                                    obj = objN2;
                                    return (v09) obj;
                                }
                            }
                        } else {
                            m19Var.v = list2;
                            m19Var.w = rmgVar;
                            m19Var.x = list3;
                            m19Var.A = 13;
                            objL2 = l(list3, false, m19Var);
                            if (objL2 != jc3Var) {
                                obj = objL2;
                                return (v09) obj;
                            }
                        }
                        return jc3Var;
                    case 3:
                        List list4 = m19Var.x;
                        rmg rmgVar3 = m19Var.w;
                        List list5 = m19Var.v;
                        d26.N(obj);
                        return (v09) obj;
                    case 4:
                        List list6 = m19Var.x;
                        rmg rmgVar4 = m19Var.w;
                        List list7 = m19Var.v;
                        d26.N(obj);
                        return (v09) obj;
                    case 5:
                        List list8 = m19Var.x;
                        rmg rmgVar5 = m19Var.w;
                        List list9 = m19Var.v;
                        d26.N(obj);
                        return (v09) obj;
                    case 6:
                        List list10 = m19Var.x;
                        rmg rmgVar6 = m19Var.w;
                        List list11 = m19Var.v;
                        d26.N(obj);
                        return (v09) obj;
                    case 7:
                        List list12 = m19Var.x;
                        rmg rmgVar7 = m19Var.w;
                        List list13 = m19Var.v;
                        d26.N(obj);
                        return (v09) obj;
                    case 8:
                        List list14 = m19Var.x;
                        rmg rmgVar8 = m19Var.w;
                        List list15 = m19Var.v;
                        d26.N(obj);
                        return (v09) obj;
                    case 9:
                        List list16 = m19Var.x;
                        rmg rmgVar9 = m19Var.w;
                        List list17 = m19Var.v;
                        d26.N(obj);
                        return (v09) obj;
                    case 10:
                        List list18 = m19Var.x;
                        rmg rmgVar10 = m19Var.w;
                        List list19 = m19Var.v;
                        d26.N(obj);
                        return (v09) obj;
                    case 11:
                        List list20 = m19Var.x;
                        rmg rmgVar11 = m19Var.w;
                        List list21 = m19Var.v;
                        d26.N(obj);
                        return (v09) obj;
                    case 12:
                        List list22 = m19Var.x;
                        rmg rmgVar12 = m19Var.w;
                        List list23 = m19Var.v;
                        d26.N(obj);
                        return (v09) obj;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        List list24 = m19Var.x;
                        rmg rmgVar13 = m19Var.w;
                        List list25 = m19Var.v;
                        d26.N(obj);
                        return (v09) obj;
                    case 14:
                        List list26 = m19Var.x;
                        d26.N(obj);
                        r0 = list26;
                        return new v09(0, r0.size(), 0, 13);
                    default:
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                }
            } catch (CancellationException e2) {
                throw e2;
            }
        } catch (Exception e3) {
            e = e3;
            r2 = "Unexpected op ";
            r6 = i2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:62:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:64:0x0227  */
    /* JADX WARN: Code duplicated, block: B:67:0x0234  */
    /* JADX WARN: Code duplicated, block: B:68:0x0238  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v6, types: [de6, java.util.ArrayList, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:64:0x0227 -> B:65:0x022c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:83:0x02df -> B:84:0x02e6). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object l(java.util.List r18, boolean r19, defpackage.la3 r20) {
        /*
            Method dump skipped, instruction units count: 1038
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e29.l(java.util.List, boolean, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:26:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:28:0x0107  */
    /* JADX WARN: Code duplicated, block: B:42:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:44:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:46:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:56:0x024e  */
    /* JADX WARN: Code duplicated, block: B:58:0x0254 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:67:0x0298  */
    /* JADX WARN: Code duplicated, block: B:70:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:72:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:75:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:77:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:79:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:92:0x012d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x030f A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:64:0x0275 -> B:22:0x00d0). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:83:0x030d -> B:85:0x0310). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object n(java.util.List r20, defpackage.dlc r21, boolean r22, defpackage.la3 r23) {
        /*
            Method dump skipped, instruction units count: 844
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e29.n(java.util.List, dlc, boolean, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:36:0x010f  */
    /* JADX WARN: Code duplicated, block: B:39:0x011d  */
    /* JADX WARN: Code duplicated, block: B:40:0x0136  */
    /* JADX WARN: Code duplicated, block: B:42:0x013e  */
    /* JADX WARN: Code duplicated, block: B:44:0x0146  */
    /* JADX WARN: Code duplicated, block: B:45:0x0172  */
    /* JADX WARN: Code duplicated, block: B:47:0x017a  */
    /* JADX WARN: Code duplicated, block: B:48:0x017e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0186  */
    /* JADX WARN: Code duplicated, block: B:52:0x018b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x010f -> B:37:0x0117). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object o(java.util.List r18, defpackage.la3 r19) {
        /*
            Method dump skipped, instruction units count: 674
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e29.o(java.util.List, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:21:0x007d  */
    /* JADX WARN: Code duplicated, block: B:23:0x0097  */
    /* JADX WARN: Code duplicated, block: B:25:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:30:0x0101  */
    /* JADX WARN: Code duplicated, block: B:35:0x011b  */
    /* JADX WARN: Code duplicated, block: B:37:0x011f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0124  */
    /* JADX WARN: Code duplicated, block: B:41:0x012b  */
    /* JADX WARN: Code duplicated, block: B:42:0x0130  */
    /* JADX WARN: Code duplicated, block: B:46:0x015d  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x00fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [e29] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r11v0, types: [j49, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [ja3, java.util.List, m99, v09] */
    /* JADX WARN: Type inference failed for: r4v2, types: [p99] */
    /* JADX WARN: Type inference failed for: r4v3, types: [e29, m99, v09] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x015d -> B:47:0x0163). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object p(java.util.List r23, defpackage.la3 r24) {
        /*
            Method dump skipped, instruction units count: 374
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e29.p(java.util.List, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:22:0x007b  */
    /* JADX WARN: Code duplicated, block: B:24:0x0096  */
    /* JADX WARN: Code duplicated, block: B:26:0x00a8 A[LOOP:0: B:20:0x0075->B:26:0x00a8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:35:0x010c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0112  */
    /* JADX WARN: Code duplicated, block: B:38:0x0117  */
    /* JADX WARN: Code duplicated, block: B:42:0x0140  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x00f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [e29] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v2, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r12v0, types: [j49, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r19v3 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List, v09] */
    /* JADX WARN: Type inference failed for: r4v3, types: [e29, v09] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x0140 -> B:43:0x0147). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object q(java.util.List r23, defpackage.la3 r24) {
        /*
            Method dump skipped, instruction units count: 345
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e29.q(java.util.List, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:114:0x0159 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:0x00df A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x018e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:35:0x00dd A[LOOP:0: B:29:0x00a1->B:35:0x00dd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:41:0x010f  */
    /* JADX WARN: Code duplicated, block: B:52:0x0135  */
    /* JADX WARN: Code duplicated, block: B:54:0x013b  */
    /* JADX WARN: Code duplicated, block: B:56:0x0146  */
    /* JADX WARN: Code duplicated, block: B:58:0x014c  */
    /* JADX WARN: Code duplicated, block: B:63:0x0156  */
    /* JADX WARN: Code duplicated, block: B:71:0x0191  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:84:0x01be  */
    /* JADX WARN: Code duplicated, block: B:86:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:89:0x01f2  */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [n49, vtg] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v8, types: [java.lang.Throwable, n49, vtg] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:90:0x01f6 -> B:29:0x00a1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:98:0x022c -> B:16:0x004b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object r(java.util.List r25, defpackage.la3 r26) {
        /*
            Method dump skipped, instruction units count: 578
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e29.r(java.util.List, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:21:0x007a  */
    /* JADX WARN: Code duplicated, block: B:23:0x0094  */
    /* JADX WARN: Code duplicated, block: B:25:0x00c3 A[LOOP:0: B:19:0x0074->B:25:0x00c3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:34:0x0115  */
    /* JADX WARN: Code duplicated, block: B:36:0x0119  */
    /* JADX WARN: Code duplicated, block: B:37:0x011e  */
    /* JADX WARN: Code duplicated, block: B:40:0x0125  */
    /* JADX WARN: Code duplicated, block: B:41:0x012e  */
    /* JADX WARN: Code duplicated, block: B:45:0x015d  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x00f9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [e29, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r11v0, types: [j49, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3, types: [boolean, byte, int] */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [ja3, java.util.List, m99, v09] */
    /* JADX WARN: Type inference failed for: r4v2, types: [p99] */
    /* JADX WARN: Type inference failed for: r4v3, types: [e29, java.util.List, m99, v09] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r6v1, types: [ia9] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x015d -> B:46:0x0161). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object s(java.util.List r23, defpackage.la3 r24) {
        /*
            Method dump skipped, instruction units count: 374
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e29.s(java.util.List, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:68:0x022c  */
    /* JADX WARN: Code duplicated, block: B:70:0x024d  */
    /* JADX WARN: Code duplicated, block: B:73:0x025c  */
    /* JADX WARN: Code duplicated, block: B:74:0x025e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x0260  */
    /* JADX WARN: Code duplicated, block: B:77:0x0263  */
    /* JADX WARN: Code duplicated, block: B:79:0x026c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:81:0x0270  */
    /* JADX WARN: Code duplicated, block: B:82:0x0274  */
    /* JADX WARN: Code duplicated, block: B:84:0x027b  */
    /* JADX WARN: Code duplicated, block: B:86:0x0281  */
    /* JADX WARN: Code duplicated, block: B:88:0x029a  */
    /* JADX WARN: Code duplicated, block: B:90:0x02b8 A[PHI: r1 r2 r3 r13 r14 r15
      0x02b8: PHI (r1v13 java.util.ArrayList) = (r1v20 java.util.ArrayList), (r1v25 java.util.ArrayList) binds: [B:89:0x029b, B:85:0x027f] A[DONT_GENERATE, DONT_INLINE]
      0x02b8: PHI (r2v6 w19) = (r2v7 w19), (r2v9 w19) binds: [B:89:0x029b, B:85:0x027f] A[DONT_GENERATE, DONT_INLINE]
      0x02b8: PHI (r3v17 java.util.ArrayList) = (r3v24 java.util.ArrayList), (r3v27 java.util.ArrayList) binds: [B:89:0x029b, B:85:0x027f] A[DONT_GENERATE, DONT_INLINE]
      0x02b8: PHI (r13v6 java.util.List) = (r13v8 java.util.List), (r13v11 java.util.List) binds: [B:89:0x029b, B:85:0x027f] A[DONT_GENERATE, DONT_INLINE]
      0x02b8: PHI (r14v2 java.util.Iterator) = (r14v3 java.util.Iterator), (r14v5 java.util.Iterator) binds: [B:89:0x029b, B:85:0x027f] A[DONT_GENERATE, DONT_INLINE]
      0x02b8: PHI (r15v2 v09) = (r15v5 v09), (r15v7 v09) binds: [B:89:0x029b, B:85:0x027f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:92:0x02e6  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x010c -> B:23:0x00bd). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:83:0x0277 -> B:66:0x0224). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:94:0x02fd -> B:13:0x003c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object t(java.util.List r24, defpackage.la3 r25) {
        /*
            Method dump skipped, instruction units count: 822
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e29.t(java.util.List, la3):java.lang.Object");
    }

    public final v09 u() {
        leg.X0(this.l.a, null, "MDBList rate limited (429) — leaving the batch queued and ending the drain", false);
        return new v09(0, 0, 0, 7);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:30:0x00cc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:37:0x00de  */
    /* JADX WARN: Code duplicated, block: B:43:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:44:0x0103  */
    /* JADX WARN: Code duplicated, block: B:46:0x0106  */
    /* JADX WARN: Code duplicated, block: B:49:0x010e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x00ca -> B:31:0x00cd). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Enum v(java.util.ArrayList r14, defpackage.la3 r15) {
        /*
            Method dump skipped, instruction units count: 275
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e29.v(java.util.ArrayList, la3):java.lang.Enum");
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:36:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:40:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:43:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:46:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:48:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:51:0x0106  */
    /* JADX WARN: Code duplicated, block: B:53:0x010a  */
    /* JADX WARN: Code duplicated, block: B:56:0x011f A[LOOP:0: B:54:0x0119->B:56:0x011f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0092 -> B:24:0x0097). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00dd -> B:37:0x00e0). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Enum w(defpackage.vtg r20, defpackage.la3 r21) {
        /*
            Method dump skipped, instruction units count: 389
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e29.w(vtg, la3):java.lang.Enum");
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:55:0x01db  */
    /* JADX WARN: Code duplicated, block: B:57:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:60:0x0204  */
    /* JADX WARN: Code duplicated, block: B:63:0x0229  */
    /* JADX WARN: Code duplicated, block: B:67:0x023c  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x00fa -> B:30:0x00fc). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:64:0x022b -> B:65:0x0238). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object x(java.util.List r25, defpackage.la3 r26) {
        /*
            Method dump skipped, instruction units count: 602
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e29.x(java.util.List, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object y(la3 la3Var, String str, List list) {
        a29 a29Var;
        Iterator it;
        String str2;
        if (la3Var instanceof a29) {
            a29Var = (a29) la3Var;
            int i = a29Var.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                a29Var.z = i - Integer.MIN_VALUE;
            } else {
                a29Var = new a29(this, la3Var);
            }
        } else {
            a29Var = new a29(this, la3Var);
        }
        Object obj = a29Var.x;
        int i2 = a29Var.z;
        if (i2 == 0) {
            d26.N(obj);
            ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                bjb.x(((u09) it2.next()).b().g(), arrayList);
            }
            it = ql2.D0(arrayList, 900).iterator();
            str2 = str;
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = a29Var.w;
            String str3 = a29Var.v;
            d26.N(obj);
            str2 = str3;
        }
        while (it.hasNext()) {
            List list2 = (List) it.next();
            a29Var.v = str2;
            a29Var.w = it;
            a29Var.z = 1;
            Object objW = this.c.w(a29Var, str2, list2);
            jc3 jc3Var = jc3.q;
            if (objW == jc3Var) {
                return jc3Var;
            }
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:24:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:26:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:83:0x02a9 -> B:85:0x02ac). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object z(java.util.ArrayList r20, defpackage.ut5 r21, defpackage.ut5 r22, defpackage.la3 r23) {
        /*
            Method dump skipped, instruction units count: 736
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e29.z(java.util.ArrayList, ut5, ut5, la3):java.lang.Object");
    }
}
