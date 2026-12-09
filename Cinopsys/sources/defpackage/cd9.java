package defpackage;

import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class cd9 {
    public final wv0 a;
    public final qb9 b;
    public final mv9 c;
    public final ate d;
    public final zmh e;
    public final ydi f;
    public final hg7 g;
    public final nd3 h;
    public final ld8 i;
    public final zsg j;
    public final bsh k;
    public final gw0 l;
    public final ac3 m;
    public final ef8 n;
    public final AtomicInteger o;
    public final LinkedHashMap p;
    public final v4a q;
    public final v4a r;
    public final HashSet s;
    public final HashSet t;
    public final i23 u;
    public final i23 v;
    public final i23 w;
    public final i23 x;

    public cd9(wv0 wv0Var, qb9 qb9Var, mv9 mv9Var, ate ateVar, zmh zmhVar, ydi ydiVar, hg7 hg7Var, nd3 nd3Var, ld8 ld8Var, zsg zsgVar, bsh bshVar, gw0 gw0Var, ac3 ac3Var) {
        wv0Var.getClass();
        qb9Var.getClass();
        mv9Var.getClass();
        ateVar.getClass();
        zmhVar.getClass();
        ydiVar.getClass();
        hg7Var.getClass();
        nd3Var.getClass();
        ld8Var.getClass();
        zsgVar.getClass();
        bshVar.getClass();
        gw0Var.getClass();
        ac3Var.getClass();
        this.a = wv0Var;
        this.b = qb9Var;
        this.c = mv9Var;
        this.d = ateVar;
        this.e = zmhVar;
        this.f = ydiVar;
        this.g = hg7Var;
        this.h = nd3Var;
        this.i = ld8Var;
        this.j = zsgVar;
        this.k = bshVar;
        this.l = gw0Var;
        this.m = ac3Var;
        this.n = new ef8("MediaCacheRepository");
        this.o = new AtomicInteger(0);
        this.p = new LinkedHashMap();
        this.q = new v4a();
        this.r = new v4a();
        this.s = new HashSet();
        this.t = new HashSet();
        this.u = new i23();
        this.v = new i23();
        this.w = new i23();
        this.x = new i23();
    }

    public static ba0 e(int i, cd9 cd9Var, List list, Map map) {
        cd9Var.getClass();
        return new ba0(new dc9(i, 8, null, tb9.q, cd9Var, list, map), (byte) 11);
    }

    public static ba0 f(int i, cd9 cd9Var, List list, Map map) {
        cd9Var.getClass();
        return new ba0(new ec9(i, 8, null, tb9.q, cd9Var, list, map), (byte) 11);
    }

    public static ArrayList j(i23 i23Var, List list) {
        gu3 gu3Var = gu3.a;
        long jA = gu3.A() - 300000;
        if (((l2) ((tdb) i23Var.a.get())).c() > 2000) {
            i23Var.f(new e11(jA, (byte) 4));
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            Long l = (Long) i23Var.c((String) obj);
            if ((l != null ? l.longValue() : 0L) < jA) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static boolean n(Throwable th) {
        if (th instanceof IOException) {
            return true;
        }
        if (!(th instanceof bo6)) {
            return false;
        }
        int i = ((bo6) th).q.a;
        if (i != 429) {
            return 500 <= i && i < 600;
        }
        return true;
    }

    public static void o(i23 i23Var, List list) {
        if (list.isEmpty()) {
            return;
        }
        gu3 gu3Var = gu3.a;
        long jA = gu3.A();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            i23Var.g((String) it.next(), Long.valueOf(jA));
        }
    }

    public static ba0 r(int i, cd9 cd9Var, List list, Map map) {
        if ((i & 2) != 0) {
            map = null;
        }
        Map map2 = map;
        byte b = 1;
        boolean z = (i & 4) == 0;
        cd9Var.getClass();
        list.getClass();
        return new ba0(new rc9(list, cd9Var, wh9.t, new sb9(z, cd9Var, b), map2, null), (byte) 11);
    }

    public static ba0 s(int i, cd9 cd9Var, List list, Map map) {
        if ((i & 2) != 0) {
            map = null;
        }
        Map map2 = map;
        byte b = 0;
        boolean z = (i & 4) == 0;
        cd9Var.getClass();
        list.getClass();
        return new ba0(new rc9(list, cd9Var, wh9.u, new sb9(z, cd9Var, b), map2, null), (byte) 11);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object a(rb9 rb9Var, la3 la3Var) {
        ub9 ub9Var;
        boolean z;
        String strG;
        rb9 rb9Var2 = rb9Var;
        if (la3Var instanceof ub9) {
            ub9Var = (ub9) la3Var;
            int i = ub9Var.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                ub9Var.z = i - Integer.MIN_VALUE;
            } else {
                ub9Var = new ub9(this, la3Var);
            }
        } else {
            ub9Var = new ub9(this, la3Var);
        }
        Object obj = ub9Var.x;
        int i2 = ub9Var.z;
        woi woiVar = woi.a;
        qb9 qb9Var = this.b;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(obj);
            String strL = rb9Var2.l();
            z = (strL == null || xcg.X0(strL) || (strG = rb9Var2.g()) == null || xcg.X0(strG) || rb9Var2.p() == null) ? false : true;
            rb9 rb9VarA = z ? rb9Var2 : rb9.a(rb9Var2, null, 786431);
            ub9Var.v = rb9Var2;
            ub9Var.w = z;
            ub9Var.z = 1;
            if (qb9Var.d(rb9VarA, ub9Var) == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                if (i2 == 2) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            boolean z2 = ub9Var.w;
            rb9 rb9Var3 = ub9Var.v;
            d26.N(obj);
            z = z2;
            rb9Var2 = rb9Var3;
        }
        String strB = rb9Var2.b();
        wh9 wh9VarJ = rb9Var2.j();
        Integer numR = rb9Var2.r();
        String strI = rb9Var2.i();
        Integer numU = rb9Var2.u();
        String strL2 = rb9Var2.l();
        String strK = rb9Var2.k();
        String strO = rb9Var2.o();
        String strF = rb9Var2.f();
        String strN = rb9Var2.n();
        String strE = rb9Var2.e();
        Integer numP = rb9Var2.p();
        String strG2 = rb9Var2.g();
        String strD = rb9Var2.d();
        String strM = rb9Var2.m();
        ub9Var.v = null;
        ub9Var.w = z;
        ub9Var.z = 2;
        Object objM0 = leg.M0(ub9Var, new lb9(numR, strI, numU, strL2, strK, strO, strF, strN, strE, numP, strG2, strD, strM, strB, qb9Var, wh9VarJ, null), qb9Var.a, false, true);
        if (objM0 != jc3Var) {
            objM0 = woiVar;
        }
        return objM0 == jc3Var ? jc3Var : woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable b(HashSet hashSet, List list, la3 la3Var) {
        vb9 vb9Var;
        v4a v4aVar;
        if (la3Var instanceof vb9) {
            vb9Var = (vb9) la3Var;
            int i = vb9Var.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                vb9Var.A = i - Integer.MIN_VALUE;
            } else {
                vb9Var = new vb9(this, la3Var);
            }
        } else {
            vb9Var = new vb9(this, la3Var);
        }
        Object obj = vb9Var.y;
        int i2 = vb9Var.A;
        if (i2 == 0) {
            d26.N(obj);
            vb9Var.v = hashSet;
            vb9Var.w = list;
            v4aVar = this.r;
            vb9Var.x = v4aVar;
            vb9Var.A = 1;
            Object objC = v4aVar.c(vb9Var);
            jc3 jc3Var = jc3.q;
            if (objC == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            v4aVar = vb9Var.x;
            list = vb9Var.w;
            hashSet = vb9Var.v;
            d26.N(obj);
        }
        try {
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (!hashSet.contains((String) obj2)) {
                    arrayList.add(obj2);
                }
            }
            hashSet.addAll(arrayList);
            return arrayList;
        } finally {
            v4aVar.g(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(la3 la3Var) {
        wb9 wb9Var;
        v4a v4aVar;
        if (la3Var instanceof wb9) {
            wb9Var = (wb9) la3Var;
            int i = wb9Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                wb9Var.y = i - Integer.MIN_VALUE;
            } else {
                wb9Var = new wb9(this, la3Var);
            }
        } else {
            wb9Var = new wb9(this, la3Var);
        }
        Object obj = wb9Var.w;
        int i2 = wb9Var.y;
        woi woiVar = woi.a;
        ja3 ja3Var = null;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(obj);
            wb9Var.y = 1;
            Object objM0 = leg.M0(wb9Var, new va8(ja3Var, (byte) 13), this.b.a, false, true);
            if (objM0 != jc3Var) {
                objM0 = woiVar;
            }
            if (objM0 != jc3Var) {
            }
            return jc3Var;
        }
        if (i2 == 1) {
            d26.N(obj);
        } else {
            if (i2 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            v4aVar = wb9Var.v;
            d26.N(obj);
        }
        try {
            this.p.clear();
            return woiVar;
        } finally {
            v4aVar.g(null);
        }
        this.w.a();
        this.x.a();
        v4a v4aVar2 = this.q;
        wb9Var.v = v4aVar2;
        wb9Var.y = 2;
        if (v4aVar2.c(wb9Var) != jc3Var) {
            v4aVar = v4aVar2;
            this.p.clear();
            return woiVar;
        }
        return jc3Var;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public final Object d(List list, int i, vt5 vt5Var, gt5 gt5Var, String str, la3 la3Var) {
        xb9 xb9Var;
        String str2;
        int i2;
        if (la3Var instanceof xb9) {
            xb9Var = (xb9) la3Var;
            int i3 = xb9Var.z;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                xb9Var.z = i3 - Integer.MIN_VALUE;
            } else {
                xb9Var = new xb9(this, la3Var);
            }
        } else {
            xb9Var = new xb9(this, la3Var);
        }
        xb9 xb9Var2 = xb9Var;
        Object objH0 = xb9Var2.x;
        int i4 = xb9Var2.z;
        if (i4 == 0) {
            d26.N(objH0);
            int size = list.size();
            ba0 ba0Var = new ba0(new yc9(list, this, i, str, vt5Var, gt5Var, null), (byte) 11);
            xb9Var2.v = str;
            xb9Var2.w = size;
            xb9Var2.z = 1;
            objH0 = cs4.h0(ba0Var, xb9Var2);
            jc3 jc3Var = jc3.q;
            if (objH0 == jc3Var) {
                return jc3Var;
            }
            str2 = str;
            i2 = size;
        } else {
            if (i4 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = xb9Var2.w;
            str2 = xb9Var2.v;
            d26.N(objH0);
        }
        Map mapB0 = jk8.b0((Iterable) objH0);
        if (mapB0.size() < i2) {
            leg.X0(this.n.a, null, bjb.r(b3.n("Trakt ", mapB0.size(), str2, " batch: fetched ", "/"), i2, " items"), false);
        }
        return mapB0;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0166  */
    /* JADX WARN: Code duplicated, block: B:55:0x017f  */
    /* JADX WARN: Code duplicated, block: B:58:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:67:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:71:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.List, java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v3, types: [ja3, java.util.LinkedHashMap, java.util.List, java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v4, types: [ja3, java.util.List, java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    public final Serializable g(List list, Map map, la3 la3Var) {
        fc9 fc9Var;
        int iIntValue;
        Serializable serializable;
        long jA;
        List list2;
        Map map2;
        Object obj;
        Map map3;
        int i;
        LinkedHashMap linkedHashMap;
        ?? r4;
        Object obj2;
        List list3;
        List list4;
        Object objH0;
        int i2;
        long j;
        LinkedHashMap linkedHashMap2;
        ?? r5;
        oca ocaVar;
        hc9 hc9Var;
        ?? r6;
        Object obj3;
        Map mapB0;
        oca ocaVar2;
        hc9 hc9Var2;
        Map map4;
        List list5 = list;
        if (la3Var instanceof fc9) {
            fc9Var = (fc9) la3Var;
            int i3 = fc9Var.E;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                fc9Var.E = i3 - Integer.MIN_VALUE;
            } else {
                fc9Var = new fc9(this, la3Var);
            }
        } else {
            fc9Var = new fc9(this, la3Var);
        }
        fc9 fc9Var2 = fc9Var;
        yb3 yb3Var = fc9Var2.t;
        Object obj4 = fc9Var2.C;
        int i4 = fc9Var2.E;
        hg7 hg7Var = this.g;
        i23 i23Var = this.x;
        Serializable serializable2 = jc3.q;
        if (i4 == 0) {
            d26.N(obj4);
            if (list5.isEmpty()) {
                return np4.q;
            }
            list5.size();
            iIntValue = ((Number) hg7Var.d.q.getValue()).intValue();
            gu3 gu3Var = gu3.a;
            serializable = serializable2;
            jA = gu3.A() - 2592000000L;
            list2 = null;
            gc9 gc9Var = new gc9(this, jA, false ? 1 : 0, (byte) 0);
            fc9Var2.v = list5;
            map2 = map;
            fc9Var2.w = map2;
            fc9Var2.A = iIntValue;
            fc9Var2.B = jA;
            fc9Var2.E = 1;
            Object objO = ul8.o(list5, 900, gc9Var, fc9Var2);
            obj = objO;
            if (objO != serializable) {
            }
            return serializable;
        }
        if (i4 != 1) {
            if (i4 == 2) {
                jA = fc9Var2.B;
                i = fc9Var2.A;
                linkedHashMap = fc9Var2.x;
                map3 = fc9Var2.w;
                d26.N(obj4);
                serializable = serializable2;
                r4 = 0;
                obj2 = obj4;
                list3 = (List) obj2;
                try {
                    ba0 ba0VarE = e(i, this, list3, map3);
                    fc9Var2.v = r4;
                    fc9Var2.w = r4;
                    fc9Var2.x = linkedHashMap;
                    fc9Var2.y = list3;
                    fc9Var2.A = i;
                    fc9Var2.B = jA;
                    fc9Var2.E = 3;
                    objH0 = cs4.h0(ba0VarE, fc9Var2);
                    if (objH0 != serializable) {
                        LinkedHashMap linkedHashMap3 = linkedHashMap;
                        list4 = list3;
                        i2 = i;
                        j = jA;
                        linkedHashMap2 = linkedHashMap3;
                        obj3 = objH0;
                        r6 = r4;
                        mapB0 = jk8.b0((Iterable) obj3);
                        yb3Var.getClass();
                        if (ick.f0(yb3Var)) {
                            o(i23Var, list4);
                        }
                        ocaVar2 = oca.t;
                        hc9Var2 = new hc9(this, list4, r6, (byte) 0);
                        fc9Var2.v = r6;
                        fc9Var2.w = r6;
                        fc9Var2.x = linkedHashMap2;
                        fc9Var2.y = r6;
                        fc9Var2.z = mapB0;
                        fc9Var2.A = i2;
                        fc9Var2.B = j;
                        fc9Var2.E = 4;
                        if (i53.T(ocaVar2, hc9Var2, fc9Var2) != serializable) {
                            map4 = mapB0;
                            return jk8.W(linkedHashMap2, map4);
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    list4 = list3;
                    r5 = r4;
                    yb3Var.getClass();
                    if (ick.f0(yb3Var)) {
                        o(i23Var, list4);
                    }
                    ocaVar = oca.t;
                    hc9Var = new hc9(this, list4, r5, (byte) 0);
                    fc9Var2.v = r5;
                    fc9Var2.w = r5;
                    fc9Var2.x = r5;
                    fc9Var2.y = r5;
                    fc9Var2.z = th;
                    fc9Var2.A = i;
                    fc9Var2.B = jA;
                    fc9Var2.E = 5;
                    if (i53.T(ocaVar, hc9Var, fc9Var2) != serializable) {
                        throw th;
                    }
                    return serializable;
                }
                return serializable;
            }
            if (i4 == 3) {
                jA = fc9Var2.B;
                i = fc9Var2.A;
                list4 = fc9Var2.y;
                LinkedHashMap linkedHashMap4 = fc9Var2.x;
                try {
                    d26.N(obj4);
                    serializable = serializable2;
                    r6 = 0;
                    i2 = i;
                    j = jA;
                    linkedHashMap2 = linkedHashMap4;
                    obj3 = obj4;
                    try {
                        mapB0 = jk8.b0((Iterable) obj3);
                        yb3Var.getClass();
                        if (ick.f0(yb3Var)) {
                            o(i23Var, list4);
                        }
                        ocaVar2 = oca.t;
                        hc9Var2 = new hc9(this, list4, r6, (byte) 0);
                        fc9Var2.v = r6;
                        fc9Var2.w = r6;
                        fc9Var2.x = linkedHashMap2;
                        fc9Var2.y = r6;
                        fc9Var2.z = mapB0;
                        fc9Var2.A = i2;
                        fc9Var2.B = j;
                        fc9Var2.E = 4;
                        if (i53.T(ocaVar2, hc9Var2, fc9Var2) != serializable) {
                            map4 = mapB0;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        i = i2;
                        jA = j;
                        r5 = r6;
                        yb3Var.getClass();
                        if (ick.f0(yb3Var)) {
                            o(i23Var, list4);
                        }
                        ocaVar = oca.t;
                        hc9Var = new hc9(this, list4, r5, (byte) 0);
                        fc9Var2.v = r5;
                        fc9Var2.w = r5;
                        fc9Var2.x = r5;
                        fc9Var2.y = r5;
                        fc9Var2.z = th;
                        fc9Var2.A = i;
                        fc9Var2.B = jA;
                        fc9Var2.E = 5;
                        if (i53.T(ocaVar, hc9Var, fc9Var2) != serializable) {
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    serializable = serializable2;
                    r5 = 0;
                    yb3Var.getClass();
                    if (ick.f0(yb3Var)) {
                        o(i23Var, list4);
                    }
                    ocaVar = oca.t;
                    hc9Var = new hc9(this, list4, r5, (byte) 0);
                    fc9Var2.v = r5;
                    fc9Var2.w = r5;
                    fc9Var2.x = r5;
                    fc9Var2.y = r5;
                    fc9Var2.z = th;
                    fc9Var2.A = i;
                    fc9Var2.B = jA;
                    fc9Var2.E = 5;
                    if (i53.T(ocaVar, hc9Var, fc9Var2) != serializable) {
                        throw th;
                    }
                    return serializable;
                }
                return serializable;
            }
            if (i4 != 4) {
                if (i4 != 5) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                Throwable th4 = (Throwable) fc9Var2.z;
                d26.N(obj4);
                throw th4;
            }
            map4 = (Map) fc9Var2.z;
            linkedHashMap2 = fc9Var2.x;
            d26.N(obj4);
            return jk8.W(linkedHashMap2, map4);
        }
        jA = fc9Var2.B;
        int i5 = fc9Var2.A;
        Map map5 = fc9Var2.w;
        List list6 = fc9Var2.v;
        d26.N(obj4);
        iIntValue = i5;
        list5 = list6;
        serializable = serializable2;
        map2 = map5;
        list2 = null;
        obj = obj4;
        List list7 = (List) obj;
        int iQ = kk8.Q(rl2.t0(list7, 10));
        if (iQ < 16) {
            iQ = 16;
        }
        LinkedHashMap linkedHashMap5 = new LinkedHashMap(iQ);
        for (Object obj5 : list7) {
            linkedHashMap5.put(((rb9) obj5).b(), obj5);
        }
        ArrayList arrayListJ = j(i23Var, ql2.e1(list5, linkedHashMap5.keySet()));
        if (arrayListJ.isEmpty() || ((Number) hg7Var.d.q.getValue()).intValue() != iIntValue) {
            return linkedHashMap5;
        }
        fc9Var2.v = list2;
        fc9Var2.w = map2;
        fc9Var2.x = linkedHashMap5;
        fc9Var2.A = iIntValue;
        fc9Var2.B = jA;
        fc9Var2.E = 2;
        Serializable serializableB = b(this.t, arrayListJ, fc9Var2);
        if (serializableB != serializable) {
            map3 = map2;
            i = iIntValue;
            linkedHashMap = linkedHashMap5;
            obj2 = serializableB;
            r4 = list2;
            list3 = (List) obj2;
            ba0 ba0VarE2 = e(i, this, list3, map3);
            fc9Var2.v = r4;
            fc9Var2.w = r4;
            fc9Var2.x = linkedHashMap;
            fc9Var2.y = list3;
            fc9Var2.A = i;
            fc9Var2.B = jA;
            fc9Var2.E = 3;
            objH0 = cs4.h0(ba0VarE2, fc9Var2);
            if (objH0 != serializable) {
                LinkedHashMap linkedHashMap6 = linkedHashMap;
                list4 = list3;
                i2 = i;
                j = jA;
                linkedHashMap2 = linkedHashMap6;
                obj3 = objH0;
                r6 = r4;
                mapB0 = jk8.b0((Iterable) obj3);
                yb3Var.getClass();
                if (ick.f0(yb3Var)) {
                    o(i23Var, list4);
                }
                ocaVar2 = oca.t;
                hc9Var2 = new hc9(this, list4, r6, (byte) 0);
                fc9Var2.v = r6;
                fc9Var2.w = r6;
                fc9Var2.x = linkedHashMap2;
                fc9Var2.y = r6;
                fc9Var2.z = mapB0;
                fc9Var2.A = i2;
                fc9Var2.B = j;
                fc9Var2.E = 4;
                if (i53.T(ocaVar2, hc9Var2, fc9Var2) != serializable) {
                    map4 = mapB0;
                    return jk8.W(linkedHashMap2, map4);
                }
            }
        }
        return serializable;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x0167  */
    /* JADX WARN: Code duplicated, block: B:56:0x017c  */
    /* JADX WARN: Code duplicated, block: B:59:0x019e  */
    /* JADX WARN: Code duplicated, block: B:68:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:72:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.util.List, java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v6, types: [ja3, java.util.LinkedHashMap, java.util.List, java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v7, types: [ja3, java.util.List, java.util.Map] */
    public final Serializable h(List list, Map map, la3 la3Var) {
        ic9 ic9Var;
        Serializable serializable;
        List list2;
        Map map2;
        long j;
        int i;
        Object obj;
        Map map3;
        long j2;
        LinkedHashMap linkedHashMap;
        ?? r4;
        Object obj2;
        List list3;
        List list4;
        Object objH0;
        int i2;
        LinkedHashMap linkedHashMap2;
        ?? r5;
        oca ocaVar;
        hc9 hc9Var;
        ?? r6;
        Object obj3;
        Map mapB0;
        oca ocaVar2;
        hc9 hc9Var2;
        Map map4;
        List list5 = list;
        if (la3Var instanceof ic9) {
            ic9Var = (ic9) la3Var;
            int i3 = ic9Var.E;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                ic9Var.E = i3 - Integer.MIN_VALUE;
            } else {
                ic9Var = new ic9(this, la3Var);
            }
        } else {
            ic9Var = new ic9(this, la3Var);
        }
        ic9 ic9Var2 = ic9Var;
        yb3 yb3Var = ic9Var2.t;
        Object obj4 = ic9Var2.C;
        int i4 = ic9Var2.E;
        hg7 hg7Var = this.g;
        i23 i23Var = this.w;
        Serializable serializable2 = jc3.q;
        if (i4 == 0) {
            d26.N(obj4);
            if (list5.isEmpty()) {
                return np4.q;
            }
            list5.size();
            int iIntValue = ((Number) hg7Var.d.q.getValue()).intValue();
            gu3 gu3Var = gu3.a;
            long jA = gu3.A() - 2592000000L;
            serializable = serializable2;
            list2 = null;
            gc9 gc9Var = new gc9(this, jA, false ? 1 : 0, (byte) 1);
            ic9Var2.v = list5;
            map2 = map;
            ic9Var2.w = map2;
            ic9Var2.A = iIntValue;
            ic9Var2.B = jA;
            ic9Var2.E = 1;
            Object objO = ul8.o(list5, 900, gc9Var, ic9Var2);
            if (objO != serializable) {
                j = jA;
                i = iIntValue;
                obj = objO;
            }
            return serializable;
        }
        if (i4 != 1) {
            if (i4 == 2) {
                j2 = ic9Var2.B;
                i = ic9Var2.A;
                linkedHashMap = ic9Var2.x;
                map3 = ic9Var2.w;
                d26.N(obj4);
                serializable = serializable2;
                r4 = 0;
                obj2 = obj4;
                list3 = (List) obj2;
                try {
                    ba0 ba0VarF = f(i, this, list3, map3);
                    ic9Var2.v = r4;
                    ic9Var2.w = r4;
                    ic9Var2.x = linkedHashMap;
                    ic9Var2.y = list3;
                    ic9Var2.A = i;
                    ic9Var2.B = j2;
                    ic9Var2.E = 3;
                    objH0 = cs4.h0(ba0VarF, ic9Var2);
                    if (objH0 != serializable) {
                        i2 = i;
                        linkedHashMap2 = linkedHashMap;
                        list4 = list3;
                        obj3 = objH0;
                        r6 = r4;
                        mapB0 = jk8.b0((Iterable) obj3);
                        yb3Var.getClass();
                        if (ick.f0(yb3Var)) {
                            o(i23Var, list4);
                        }
                        ocaVar2 = oca.t;
                        hc9Var2 = new hc9(this, list4, r6, (byte) 1);
                        ic9Var2.v = r6;
                        ic9Var2.w = r6;
                        ic9Var2.x = linkedHashMap2;
                        ic9Var2.y = r6;
                        ic9Var2.z = mapB0;
                        ic9Var2.A = i2;
                        ic9Var2.B = j2;
                        ic9Var2.E = 4;
                        if (i53.T(ocaVar2, hc9Var2, ic9Var2) != serializable) {
                            map4 = mapB0;
                            return jk8.W(linkedHashMap2, map4);
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    list4 = list3;
                    r5 = r4;
                    yb3Var.getClass();
                    if (ick.f0(yb3Var)) {
                        o(i23Var, list4);
                    }
                    ocaVar = oca.t;
                    hc9Var = new hc9(this, list4, r5, (byte) 1);
                    ic9Var2.v = r5;
                    ic9Var2.w = r5;
                    ic9Var2.x = r5;
                    ic9Var2.y = r5;
                    ic9Var2.z = th;
                    ic9Var2.A = i;
                    ic9Var2.B = j2;
                    ic9Var2.E = 5;
                    if (i53.T(ocaVar, hc9Var, ic9Var2) != serializable) {
                        throw th;
                    }
                    return serializable;
                }
                return serializable;
            }
            if (i4 == 3) {
                j2 = ic9Var2.B;
                i = ic9Var2.A;
                list4 = ic9Var2.y;
                LinkedHashMap linkedHashMap3 = ic9Var2.x;
                try {
                    d26.N(obj4);
                    serializable = serializable2;
                    r6 = 0;
                    i2 = i;
                    linkedHashMap2 = linkedHashMap3;
                    obj3 = obj4;
                    try {
                        mapB0 = jk8.b0((Iterable) obj3);
                        yb3Var.getClass();
                        if (ick.f0(yb3Var)) {
                            o(i23Var, list4);
                        }
                        ocaVar2 = oca.t;
                        hc9Var2 = new hc9(this, list4, r6, (byte) 1);
                        ic9Var2.v = r6;
                        ic9Var2.w = r6;
                        ic9Var2.x = linkedHashMap2;
                        ic9Var2.y = r6;
                        ic9Var2.z = mapB0;
                        ic9Var2.A = i2;
                        ic9Var2.B = j2;
                        ic9Var2.E = 4;
                        if (i53.T(ocaVar2, hc9Var2, ic9Var2) != serializable) {
                            map4 = mapB0;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        i = i2;
                        r5 = r6;
                        yb3Var.getClass();
                        if (ick.f0(yb3Var)) {
                            o(i23Var, list4);
                        }
                        ocaVar = oca.t;
                        hc9Var = new hc9(this, list4, r5, (byte) 1);
                        ic9Var2.v = r5;
                        ic9Var2.w = r5;
                        ic9Var2.x = r5;
                        ic9Var2.y = r5;
                        ic9Var2.z = th;
                        ic9Var2.A = i;
                        ic9Var2.B = j2;
                        ic9Var2.E = 5;
                        if (i53.T(ocaVar, hc9Var, ic9Var2) != serializable) {
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    serializable = serializable2;
                    r5 = 0;
                    yb3Var.getClass();
                    if (ick.f0(yb3Var)) {
                        o(i23Var, list4);
                    }
                    ocaVar = oca.t;
                    hc9Var = new hc9(this, list4, r5, (byte) 1);
                    ic9Var2.v = r5;
                    ic9Var2.w = r5;
                    ic9Var2.x = r5;
                    ic9Var2.y = r5;
                    ic9Var2.z = th;
                    ic9Var2.A = i;
                    ic9Var2.B = j2;
                    ic9Var2.E = 5;
                    if (i53.T(ocaVar, hc9Var, ic9Var2) != serializable) {
                        throw th;
                    }
                    return serializable;
                }
                return serializable;
            }
            if (i4 != 4) {
                if (i4 != 5) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                Throwable th4 = (Throwable) ic9Var2.z;
                d26.N(obj4);
                throw th4;
            }
            map4 = (Map) ic9Var2.z;
            linkedHashMap2 = ic9Var2.x;
            d26.N(obj4);
            return jk8.W(linkedHashMap2, map4);
        }
        long j3 = ic9Var2.B;
        i = ic9Var2.A;
        Map map5 = ic9Var2.w;
        List list6 = ic9Var2.v;
        d26.N(obj4);
        serializable = serializable2;
        j = j3;
        list5 = list6;
        map2 = map5;
        list2 = null;
        obj = obj4;
        List list7 = (List) obj;
        int iQ = kk8.Q(rl2.t0(list7, 10));
        if (iQ < 16) {
            iQ = 16;
        }
        LinkedHashMap linkedHashMap4 = new LinkedHashMap(iQ);
        for (Object obj5 : list7) {
            linkedHashMap4.put(((rb9) obj5).b(), obj5);
        }
        ArrayList arrayListJ = j(i23Var, ql2.e1(list5, linkedHashMap4.keySet()));
        if (arrayListJ.isEmpty() || ((Number) hg7Var.d.q.getValue()).intValue() != i) {
            return linkedHashMap4;
        }
        ic9Var2.v = list2;
        ic9Var2.w = map2;
        ic9Var2.x = linkedHashMap4;
        ic9Var2.A = i;
        ic9Var2.B = j;
        ic9Var2.E = 2;
        Serializable serializableB = b(this.s, arrayListJ, ic9Var2);
        if (serializableB != serializable) {
            map3 = map2;
            j2 = j;
            linkedHashMap = linkedHashMap4;
            obj2 = serializableB;
            r4 = list2;
            list3 = (List) obj2;
            ba0 ba0VarF2 = f(i, this, list3, map3);
            ic9Var2.v = r4;
            ic9Var2.w = r4;
            ic9Var2.x = linkedHashMap;
            ic9Var2.y = list3;
            ic9Var2.A = i;
            ic9Var2.B = j2;
            ic9Var2.E = 3;
            objH0 = cs4.h0(ba0VarF2, ic9Var2);
            if (objH0 != serializable) {
                i2 = i;
                linkedHashMap2 = linkedHashMap;
                list4 = list3;
                obj3 = objH0;
                r6 = r4;
                mapB0 = jk8.b0((Iterable) obj3);
                yb3Var.getClass();
                if (ick.f0(yb3Var)) {
                    o(i23Var, list4);
                }
                ocaVar2 = oca.t;
                hc9Var2 = new hc9(this, list4, r6, (byte) 1);
                ic9Var2.v = r6;
                ic9Var2.w = r6;
                ic9Var2.x = linkedHashMap2;
                ic9Var2.y = r6;
                ic9Var2.z = mapB0;
                ic9Var2.A = i2;
                ic9Var2.B = j2;
                ic9Var2.E = 4;
                if (i53.T(ocaVar2, hc9Var2, ic9Var2) != serializable) {
                    map4 = mapB0;
                    return jk8.W(linkedHashMap2, map4);
                }
            }
        }
        return serializable;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:39:0x00fd A[Catch: all -> 0x01ba, TRY_LEAVE, TryCatch #2 {all -> 0x01ba, blocks: (B:37:0x00f7, B:39:0x00fd), top: B:76:0x00f7 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x010a  */
    /* JADX WARN: Code duplicated, block: B:45:0x013c  */
    /* JADX WARN: Code duplicated, block: B:48:0x0149 A[Catch: Exception -> 0x019e, TryCatch #0 {Exception -> 0x019e, blocks: (B:16:0x0043, B:62:0x0195, B:65:0x019a, B:66:0x019d, B:21:0x005c, B:46:0x0141, B:48:0x0149, B:50:0x014f, B:52:0x0155, B:55:0x015c, B:43:0x010d, B:59:0x0177, B:61:0x0185), top: B:73:0x002f, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x015b  */
    /* JADX WARN: Code duplicated, block: B:58:0x0176  */
    /* JADX WARN: Code duplicated, block: B:61:0x0185 A[Catch: all -> 0x0199, TRY_LEAVE, TryCatch #1 {all -> 0x0199, blocks: (B:59:0x0177, B:61:0x0185), top: B:74:0x0177, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00b7, code lost:
    
        if (r5 != r13) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object i(int r19, int r20, int r21, boolean r22, defpackage.la3 r23) {
        /*
            Method dump skipped, instruction units count: 447
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cd9.i(int, int, int, boolean, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable k(List list, ja3 ja3Var) {
        mc9 mc9Var;
        if (ja3Var instanceof mc9) {
            mc9Var = (mc9) ja3Var;
            int i = mc9Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                mc9Var.x = i - Integer.MIN_VALUE;
            } else {
                mc9Var = new mc9(this, ja3Var);
            }
        } else {
            mc9Var = new mc9(this, ja3Var);
        }
        Object objO = mc9Var.v;
        int i2 = mc9Var.x;
        if (i2 == 0) {
            d26.N(objO);
            if (list.isEmpty()) {
                return np4.q;
            }
            gu3 gu3Var = gu3.a;
            gc9 gc9Var = new gc9(this, gu3.A() - 2592000000L, null, (byte) 2);
            mc9Var.x = 1;
            objO = ul8.o(list, 900, gc9Var, mc9Var);
            jc3 jc3Var = jc3.q;
            if (objO == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objO);
        }
        Iterable iterable = (Iterable) objO;
        int iQ = kk8.Q(rl2.t0(iterable, 10));
        if (iQ < 16) {
            iQ = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iQ);
        for (Object obj : iterable) {
            linkedHashMap.put(((rb9) obj).b(), obj);
        }
        return linkedHashMap;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable l(List list, ja3 ja3Var) {
        nc9 nc9Var;
        if (ja3Var instanceof nc9) {
            nc9Var = (nc9) ja3Var;
            int i = nc9Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                nc9Var.x = i - Integer.MIN_VALUE;
            } else {
                nc9Var = new nc9(this, ja3Var);
            }
        } else {
            nc9Var = new nc9(this, ja3Var);
        }
        Object objO = nc9Var.v;
        int i2 = nc9Var.x;
        if (i2 == 0) {
            d26.N(objO);
            if (list.isEmpty()) {
                return np4.q;
            }
            gu3 gu3Var = gu3.a;
            gc9 gc9Var = new gc9(this, gu3.A() - 2592000000L, null, (byte) 3);
            nc9Var.x = 1;
            objO = ul8.o(list, 900, gc9Var, nc9Var);
            jc3 jc3Var = jc3.q;
            if (objO == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objO);
        }
        Iterable iterable = (Iterable) objO;
        int iQ = kk8.Q(rl2.t0(iterable, 10));
        if (iQ < 16) {
            iQ = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iQ);
        for (Object obj : iterable) {
            linkedHashMap.put(((rb9) obj).b(), obj);
        }
        return linkedHashMap;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0099  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object m(la3 la3Var) {
        oc9 oc9Var;
        v4a v4aVar;
        v4a v4aVar2;
        if (la3Var instanceof oc9) {
            oc9Var = (oc9) la3Var;
            int i = oc9Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                oc9Var.y = i - Integer.MIN_VALUE;
            } else {
                oc9Var = new oc9(this, la3Var);
            }
        } else {
            oc9Var = new oc9(this, la3Var);
        }
        Object objValueOf = oc9Var.w;
        int i2 = oc9Var.y;
        woi woiVar = woi.a;
        ja3 ja3Var = null;
        Object obj = jc3.q;
        if (i2 == 0) {
            d26.N(objValueOf);
            this.w.a();
            this.x.a();
            oc9Var.y = 1;
            Set set = gw0.b;
            objValueOf = Boolean.valueOf(this.l.b(this.a, ty1.u0, null));
            if (objValueOf != obj) {
            }
            return obj;
        }
        if (i2 == 1) {
            d26.N(objValueOf);
        } else {
            if (i2 == 2 || i2 == 3) {
                d26.N(objValueOf);
                v4aVar = this.q;
                oc9Var.v = v4aVar;
                oc9Var.y = 4;
                if (v4aVar.c(oc9Var) != obj) {
                    v4aVar2 = v4aVar;
                }
                return obj;
            }
            if (i2 != 4) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            v4aVar2 = oc9Var.v;
            d26.N(objValueOf);
        }
        try {
            this.p.clear();
            return woiVar;
        } finally {
            v4aVar2.g(null);
        }
        boolean zBooleanValue = ((Boolean) objValueOf).booleanValue();
        qb9 qb9Var = this.b;
        if (zBooleanValue) {
            oc9Var.y = 2;
            Object objM0 = leg.M0(oc9Var, new va8(ja3Var, (byte) 12), qb9Var.a, false, true);
            if (objM0 != obj) {
                objM0 = woiVar;
            }
            if (objM0 != obj) {
                v4aVar = this.q;
                oc9Var.v = v4aVar;
                oc9Var.y = 4;
                if (v4aVar.c(oc9Var) != obj) {
                    v4aVar2 = v4aVar;
                    this.p.clear();
                    return woiVar;
                }
            }
        } else {
            oc9Var.y = 3;
            Object objM1 = leg.M0(oc9Var, new va8(ja3Var, (byte) 11), qb9Var.a, false, true);
            if (objM1 != obj) {
                objM1 = woiVar;
            }
            if (objM1 != obj) {
                v4aVar = this.q;
                oc9Var.v = v4aVar;
                oc9Var.y = 4;
                if (v4aVar.c(oc9Var) != obj) {
                    v4aVar2 = v4aVar;
                    this.p.clear();
                    return woiVar;
                }
            }
        }
        return obj;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object p(Set set, Collection collection, la3 la3Var) {
        pc9 pc9Var;
        v4a v4aVar;
        if (la3Var instanceof pc9) {
            pc9Var = (pc9) la3Var;
            int i = pc9Var.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                pc9Var.A = i - Integer.MIN_VALUE;
            } else {
                pc9Var = new pc9(this, la3Var);
            }
        } else {
            pc9Var = new pc9(this, la3Var);
        }
        Object obj = pc9Var.y;
        int i2 = pc9Var.A;
        woi woiVar = woi.a;
        if (i2 == 0) {
            d26.N(obj);
            if (collection.isEmpty()) {
                return woiVar;
            }
            pc9Var.v = set;
            pc9Var.w = collection;
            v4aVar = this.r;
            pc9Var.x = v4aVar;
            pc9Var.A = 1;
            Object objC = v4aVar.c(pc9Var);
            jc3 jc3Var = jc3.q;
            if (objC == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            v4aVar = pc9Var.x;
            collection = pc9Var.w;
            set = pc9Var.v;
            d26.N(obj);
        }
        try {
            set.removeAll(ql2.D1(collection));
            return woiVar;
        } finally {
            v4aVar.g(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object q(String str, wh9 wh9Var, String str2, Integer num, String str3, la3 la3Var) {
        qc9 qc9Var;
        String str4;
        qc9 qc9Var2;
        Integer num2;
        boolean z;
        qb9 qb9Var;
        jc3 jc3Var;
        String str5;
        wh9 wh9Var2;
        String str6;
        if (la3Var instanceof qc9) {
            qc9Var = (qc9) la3Var;
            int i = qc9Var.C;
            if ((i & Integer.MIN_VALUE) != 0) {
                qc9Var.C = i - Integer.MIN_VALUE;
            } else {
                qc9Var = new qc9(this, la3Var);
            }
        } else {
            qc9Var = new qc9(this, la3Var);
        }
        qc9 qc9Var3 = qc9Var;
        Object obj = qc9Var3.A;
        int i2 = qc9Var3.C;
        woi woiVar = woi.a;
        qb9 qb9Var2 = this.b;
        String str7 = null;
        jc3 jc3Var2 = jc3.q;
        if (i2 == 0) {
            d26.N(obj);
            if (str2 != null && !xcg.X0(str2) && !xcg.X0(str)) {
                if (str3 != null && !xcg.X0(str3)) {
                    str7 = str3;
                }
                str4 = str2;
                rb9 rb9Var = new rb9(str, num, null, null, wh9Var, str7, null, null, null, null, null, str4, null, null, null, null, null, 0L, 782233);
                qc9Var2 = qc9Var3;
                qc9Var2.v = str;
                qc9Var2.w = wh9Var;
                qc9Var2.x = str4;
                num2 = num;
                qc9Var2.y = num2;
                qc9Var2.z = str3;
                z = true;
                qc9Var2.C = 1;
                qb9Var = qb9Var2;
                jc3Var = jc3Var2;
                if (qb9Var.d(rb9Var, qc9Var2) == jc3Var) {
                    return jc3Var;
                }
                str5 = str;
                wh9Var2 = wh9Var;
                str6 = str3;
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                d26.N(obj);
                return woiVar;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        String str8 = qc9Var3.z;
        Integer num3 = qc9Var3.y;
        String str9 = qc9Var3.x;
        wh9 wh9Var3 = qc9Var3.w;
        String str10 = qc9Var3.v;
        d26.N(obj);
        qc9Var2 = qc9Var3;
        z = true;
        str4 = str9;
        wh9Var2 = wh9Var3;
        str5 = str10;
        str6 = str8;
        num2 = num3;
        jc3Var = jc3Var2;
        qb9Var = qb9Var2;
        gu3 gu3Var = gu3.a;
        long jA = gu3.A();
        qc9Var2.v = null;
        qc9Var2.w = null;
        qc9Var2.x = null;
        qc9Var2.y = null;
        qc9Var2.z = null;
        qc9Var2.C = 2;
        jc3 jc3Var3 = jc3Var;
        Object objM0 = leg.M0(qc9Var2, new pb9(str6, null, num2, null, null, null, null, str4, null, jA, str5, qb9Var, wh9Var2, null), qb9Var.a, false, z);
        if (objM0 != jc3Var3) {
            objM0 = woiVar;
        }
        return objM0 == jc3Var3 ? jc3Var3 : woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0048  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object t(la3 la3Var) {
        zc9 zc9Var;
        if (la3Var instanceof zc9) {
            zc9Var = (zc9) la3Var;
            int i = zc9Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                zc9Var.x = i - Integer.MIN_VALUE;
            } else {
                zc9Var = new zc9(this, la3Var);
            }
        } else {
            zc9Var = new zc9(this, la3Var);
        }
        Object objV = zc9Var.v;
        int i2 = zc9Var.x;
        if (i2 == 0) {
            d26.N(objV);
            if (u()) {
                xrb xrbVar = this.j.d;
                zc9Var.x = 1;
                objV = bf3.v(xrbVar, zc9Var);
                jc3 jc3Var = jc3.q;
                if (objV == jc3Var) {
                    return jc3Var;
                }
            }
            return Boolean.valueOf(z);
        }
        if (i2 != 1) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(objV);
        boolean z = objV == tl9.v;
        return Boolean.valueOf(z);
    }

    public final boolean u() {
        int iOrdinal = this.a.ordinal();
        if (iOrdinal == 0) {
            return true;
        }
        if (iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3) {
            return false;
        }
        qp3.c();
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0064, code lost:
    
        if (r12 == r8) goto L27;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object v(defpackage.tb9 r10, defpackage.gt5 r11, defpackage.la3 r12) {
        /*
            r9 = this;
            boolean r0 = r12 instanceof defpackage.ad9
            if (r0 == 0) goto L13
            r0 = r12
            ad9 r0 = (defpackage.ad9) r0
            int r1 = r0.z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.z = r1
            goto L18
        L13:
            ad9 r0 = new ad9
            r0.<init>(r9, r12)
        L18:
            java.lang.Object r12 = r0.x
            int r1 = r0.z
            r2 = 0
            r3 = -1
            tb9 r4 = defpackage.tb9.q
            r5 = 2
            r6 = 1
            java.util.concurrent.atomic.AtomicInteger r7 = r9.o
            jc3 r8 = defpackage.jc3.q
            if (r1 == 0) goto L43
            if (r1 == r6) goto L38
            if (r1 != r5) goto L32
            tb9 r10 = r0.v
            defpackage.d26.N(r12)     // Catch: java.lang.Throwable -> L6d
            goto L67
        L32:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r9)
            return r2
        L38:
            ojg r9 = r0.w
            r11 = r9
            gt5 r11 = (defpackage.gt5) r11
            tb9 r10 = r0.v
            defpackage.d26.N(r12)     // Catch: java.lang.Throwable -> L6d
            goto L5a
        L43:
            defpackage.d26.N(r12)
            if (r10 != r4) goto L4b
            r7.addAndGet(r6)
        L4b:
            r0.v = r10     // Catch: java.lang.Throwable -> L6d
            r12 = r11
            ojg r12 = (defpackage.ojg) r12     // Catch: java.lang.Throwable -> L6d
            r0.w = r12     // Catch: java.lang.Throwable -> L6d
            r0.z = r6     // Catch: java.lang.Throwable -> L6d
            java.lang.Object r9 = r9.w(r10, r0)     // Catch: java.lang.Throwable -> L6d
            if (r9 == r8) goto L66
        L5a:
            r0.v = r10     // Catch: java.lang.Throwable -> L6d
            r0.w = r2     // Catch: java.lang.Throwable -> L6d
            r0.z = r5     // Catch: java.lang.Throwable -> L6d
            java.lang.Object r12 = r11.j(r0)     // Catch: java.lang.Throwable -> L6d
            if (r12 != r8) goto L67
        L66:
            return r8
        L67:
            if (r10 != r4) goto L6c
            r7.addAndGet(r3)
        L6c:
            return r12
        L6d:
            r9 = move-exception
            if (r10 != r4) goto L73
            r7.addAndGet(r3)
        L73:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cd9.v(tb9, gt5, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object w(tb9 tb9Var, la3 la3Var) {
        bd9 bd9Var;
        long jA;
        if (la3Var instanceof bd9) {
            bd9Var = (bd9) la3Var;
            int i = bd9Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                bd9Var.y = i - Integer.MIN_VALUE;
            } else {
                bd9Var = new bd9(this, la3Var);
            }
        } else {
            bd9Var = new bd9(this, la3Var);
        }
        Object obj = bd9Var.w;
        int i2 = bd9Var.y;
        if (i2 == 0) {
            d26.N(obj);
            if (tb9Var == tb9.t) {
                gu3 gu3Var = gu3.a;
                jA = gu3.A() + 3000;
            }
            return woi.a;
        }
        if (i2 != 1) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        jA = bd9Var.v;
        d26.N(obj);
        while (this.o.get() > 0) {
            gu3 gu3Var2 = gu3.a;
            if (gu3.A() >= jA) {
                break;
            }
            bd9Var.v = jA;
            bd9Var.y = 1;
            Object objP = bf3.p(100L, bd9Var);
            jc3 jc3Var = jc3.q;
            if (objP == jc3Var) {
                return jc3Var;
            }
        }
        return woi.a;
    }
}
