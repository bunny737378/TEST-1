package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class qza extends pzi {
    public final bjg A;
    public final j6h B;
    public final Map C;
    public final nck D;
    public final ock E;
    public final ca0 F;
    public final ztk G;
    public final c78 H;
    public final ef8 I = new ef8("OwnProfileVM");
    public p4g J;
    public final LinkedHashMap K;
    public final n5g L;
    public final oyc M;
    public final oyc N;
    public final roe O;
    public final myc P;
    public final oyc Q;
    public wxa R;
    public p4g S;
    public p4g T;
    public p4g U;
    public p4g V;
    public p4g W;
    public p4g X;
    public final p4g Y;
    public p4g Z;
    public LinkedHashMap a0;
    public final wv0 b;
    public final ixb c;
    public final nma d;
    public final Map e;
    public final Map f;
    public final w0g g;
    public final utg h;
    public final pti i;
    public final ew0 j;
    public final gw0 k;
    public final m62 l;
    public final lxc m;
    public final gr2 n;
    public final k65 o;
    public final w44 p;
    public final ui9 q;
    public final v2j r;
    public final w6j s;
    public final kfa t;
    public final l0f u;
    public final jwb v;
    public final vc8 w;
    public final d98 x;
    public final pub y;
    public final uw0 z;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v61, types: [da7, p4g] */
    /* JADX WARN: Type inference failed for: r17v1, types: [ja3, lc3] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r4v0, types: [ja3, java.util.concurrent.CancellationException, lc3, yb3] */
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
    public qza(wv0 wv0Var, ixb ixbVar, nma nmaVar, Map map, Map map2, w0g w0gVar, utg utgVar, pti ptiVar, ew0 ew0Var, gw0 gw0Var, m62 m62Var, lxc lxcVar, gr2 gr2Var, k65 k65Var, w44 w44Var, ui9 ui9Var, v2j v2jVar, w6j w6jVar, kfa kfaVar, l0f l0fVar, jwb jwbVar, vc8 vc8Var, d98 d98Var, pub pubVar, uw0 uw0Var, bjg bjgVar, j6h j6hVar, Map map3, nck nckVar, ock ockVar, ca0 ca0Var, ztk ztkVar, c78 c78Var) {
        byte b;
        this.b = wv0Var;
        this.c = ixbVar;
        this.d = nmaVar;
        this.e = map;
        this.f = map2;
        this.g = w0gVar;
        this.h = utgVar;
        this.i = ptiVar;
        this.j = ew0Var;
        this.k = gw0Var;
        this.l = m62Var;
        this.m = lxcVar;
        this.n = gr2Var;
        this.o = k65Var;
        this.p = w44Var;
        this.q = ui9Var;
        this.r = v2jVar;
        this.s = w6jVar;
        this.t = kfaVar;
        this.u = l0fVar;
        this.v = jwbVar;
        this.w = vc8Var;
        this.x = d98Var;
        this.y = pubVar;
        this.z = uw0Var;
        this.A = bjgVar;
        this.B = j6hVar;
        this.C = map3;
        this.D = nckVar;
        this.E = ockVar;
        this.F = ca0Var;
        this.G = ztkVar;
        this.H = c78Var;
        ws4 ws4VarA = rxa.a();
        byte b2 = 10;
        int iQ = kk8.Q(rl2.t0(ws4VarA, 10));
        byte b3 = 16;
        LinkedHashMap linkedHashMap = new LinkedHashMap(iQ < 16 ? 16 : iQ);
        g2 g2Var = new g2(ws4VarA);
        while (g2Var.hasNext()) {
            Object next = g2Var.next();
            linkedHashMap.put(next, o5g.a(new sxa()));
        }
        this.K = linkedHashMap;
        n5g n5gVarA = o5g.a(new pxa());
        this.L = n5gVarA;
        this.M = rn3.s(n5gVarA);
        my0 my0VarA = this.G.A();
        ri2 ri2VarR = e9e.r(this);
        a5g a5gVar = new a5g(5000L);
        cqc cqcVar = cqc.d;
        this.N = rn3.W(my0VarA, ri2VarR, a5gVar, vbb.l0());
        byte b4 = 1;
        ?? r2 = 0;
        roe roeVarA = soe.a(1, 5, null);
        this.O = roeVarA;
        this.P = new myc(roeVarA);
        byte b5 = 7;
        this.Q = rn3.W(di5.b(di5.b(new ba0(this.b, b5), new nya(b5, 0 == true ? 1 : 0, this)), new pza()), e9e.r(this), new a5g(5000L), atg.a);
        Iterator it = linkedHashMap.entrySet().iterator();
        while (true) {
            b = 2;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            rxa rxaVar = (rxa) entry.getKey();
            n5g n5gVar = (n5g) entry.getValue();
            ri2 ri2VarR2 = e9e.r(this);
            ay3 ay3Var = xc4.a;
            ?? r17 = r2;
            i53.A(ri2VarR2, gx3.u, r17, new oza(n5gVar, this, rxaVar, r17, (byte) 0), 2);
            r2 = r17;
        }
        ?? r4 = r2;
        byte b6 = 0;
        i53.A(e9e.r(this), r4, r4, new cya(b6, r4, this), 3);
        i53.A(e9e.r(this), r4, r4, new lya(b6, r4, this), 3);
        i53.A(e9e.r(this), r4, r4, new lya(b4, r4, this), 3);
        i53.A(e9e.r(this), r4, r4, new lya((byte) 13, r4, this), 3);
        i53.A(e9e.r(this), r4, r4, new lya(b, r4, this), 3);
        i53.A(e9e.r(this), r4, r4, new lya((byte) 14, r4, this), 3);
        i53.A(e9e.r(this), r4, r4, new lya((byte) 17, r4, this), 3);
        i53.A(e9e.r(this), r4, r4, new lya((byte) 18, r4, this), 3);
        i53.A(e9e.r(this), r4, r4, new lya((byte) 26, r4, this), 3);
        i53.A(e9e.r(this), r4, r4, new lya((byte) 27, r4, this), 3);
        i53.A(e9e.r(this), r4, r4, new lya((byte) 29, r4, this), 3);
        i53.A(e9e.r(this), r4, r4, new lya((byte) 12, r4, this), 3);
        i53.A(e9e.r(this), r4, r4, new lya(b3, r4, this), 3);
        i53.A(e9e.r(this), r4, r4, new lya((byte) 28, r4, this), 3);
        i53.A(e9e.r(this), r4, r4, new lya((byte) 3, r4, this), 3);
        ?? r10 = this.Y;
        if (r10 != 0) {
            r10.l(r4);
        }
        ri2 ri2VarR3 = e9e.r(this);
        ay3 ay3Var2 = xc4.a;
        this.Y = i53.A(ri2VarR3, gx3.u, r4, new cya(b4, r4, this), 2);
        i53.A(e9e.r(this), r4, r4, new iza(b6, r4, this), 3);
        i53.A(e9e.r(this), r4, r4, new lya((byte) 21, r4, this), 3);
        i53.A(e9e.r(this), r4, r4, new lya((byte) 22, r4, this), 3);
        i53.A(e9e.r(this), r4, r4, new lya((byte) 23, r4, this), 3);
        i53.A(e9e.r(this), r4, r4, new lya((byte) 24, r4, this), 3);
        i53.A(e9e.r(this), r4, r4, new lya((byte) 25, r4, this), 3);
        i53.A(e9e.r(this), r4, r4, new lya((byte) 20, r4, this), 3);
        i53.A(e9e.r(this), r4, r4, new lya((byte) 15, r4, this), 3);
        i53.A(e9e.r(this), r4, r4, new lya((byte) 9, r4, this), 3);
        i53.A(e9e.r(this), r4, r4, new lya(b2, r4, this), 3);
    }

    public static final w35 f(Map map, v35 v35Var, wh9 wh9Var) {
        rb9 rb9Var = (rb9) map.get(v35Var.a());
        String strN = rb9Var != null ? rb9Var.n() : null;
        rb9 rb9Var2 = (rb9) map.get(v35Var.a());
        return as4.a0(v35Var, wh9Var, strN, rb9Var2 != null ? rb9Var2.e() : null);
    }

    public static final rvb j(Map map, Map map2, rvb rvbVar) {
        if (rvbVar.e() == null || rvbVar.c() == null) {
            rb9 rb9Var = (rb9) (rvbVar.f() ? map.get(rvbVar.b()) : map2.get(rvbVar.b()));
            if (rb9Var != null) {
                String strE = rvbVar.e();
                if (strE == null) {
                    strE = rb9Var.n();
                }
                String str = strE;
                String strC = rvbVar.c();
                if (strC == null) {
                    strC = rb9Var.e();
                }
                String str2 = strC;
                String strL = rb9Var.l();
                if (strL == null) {
                    strL = rvbVar.d();
                }
                return rvb.a(rvbVar, null, str, str2, strL, 65479);
            }
        }
        return rvbVar;
    }

    public static final mx6 k(Map map, Map map2, mx6 mx6Var) {
        ArrayList arrayList = new ArrayList(rl2.t0(mx6Var, 10));
        Iterator<E> it = mx6Var.iterator();
        while (it.hasNext()) {
            arrayList.add(j(map, map2, (rvb) it.next()));
        }
        return ayc.h0(arrayList);
    }

    public static pl2 u(String str) {
        Object next;
        ws4 ws4VarA = pl2.a();
        g2 g2VarE = tb2.e(ws4VarA, ws4VarA);
        do {
            if (!g2VarE.hasNext()) {
                next = null;
                break;
            }
            next = g2VarE.next();
        } while (!e77.i(((pl2) next).name(), str));
        pl2 pl2Var = (pl2) next;
        return pl2Var == null ? pl2.q : pl2Var;
    }

    public static nm4 w(Throwable th) {
        if (th instanceof ae3) {
            return km4.a;
        }
        return th instanceof hx5 ? lm4.a : mm4.a;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0292 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:105:0x026d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0151  */
    /* JADX WARN: Code duplicated, block: B:39:0x0165  */
    /* JADX WARN: Code duplicated, block: B:40:0x0178  */
    /* JADX WARN: Code duplicated, block: B:45:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:47:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:48:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:52:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:56:0x01fa A[LOOP:2: B:54:0x01f4->B:56:0x01fa, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:60:0x0227 A[LOOP:3: B:58:0x0221->B:60:0x0227, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:64:0x024c A[LOOP:4: B:62:0x0246->B:64:0x024c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:68:0x0273  */
    /* JADX WARN: Code duplicated, block: B:70:0x027d  */
    /* JADX WARN: Code duplicated, block: B:71:0x028f  */
    /* JADX WARN: Code duplicated, block: B:76:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:80:0x02b9 A[LOOP:6: B:78:0x02b3->B:80:0x02b9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:83:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:84:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:88:0x02f9 A[LOOP:7: B:86:0x02f3->B:88:0x02f9, LOOP_END] */
    public final Object e(qxa qxaVar, ja3 ja3Var) {
        zxa zxaVar;
        List listE;
        List listB;
        List list;
        List list2;
        ArrayList arrayList;
        qxa qxaVar2;
        List<n45> list3;
        List<n0a> list4;
        List list5;
        List list6;
        List<cze> list7;
        Map map;
        qxa qxaVar3;
        Map map2;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int iQ;
        LinkedHashMap linkedHashMap;
        ArrayList arrayList4;
        Iterator it;
        ArrayList arrayList5;
        Iterator it2;
        ArrayList arrayList6;
        ArrayList arrayListF1;
        int iQ2;
        LinkedHashMap linkedHashMap2;
        int iQ3;
        int i;
        LinkedHashMap linkedHashMap3;
        n5g n5gVar;
        Object value;
        String str;
        w35 w35VarB0;
        rb9 rb9Var;
        String str2;
        String str3;
        String strL;
        rb9 rb9Var2;
        String str4;
        String str5;
        String strL2;
        if (ja3Var instanceof zxa) {
            zxaVar = (zxa) ja3Var;
            int i2 = zxaVar.G;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zxaVar.G = i2 - Integer.MIN_VALUE;
            } else {
                zxaVar = new zxa(this, ja3Var);
            }
        } else {
            zxaVar = new zxa(this, ja3Var);
        }
        Object obj = zxaVar.E;
        int i3 = zxaVar.G;
        ixb ixbVar = this.c;
        jc3 jc3Var = jc3.q;
        if (i3 == 0) {
            d26.N(obj);
            List listC = qxaVar.c();
            List listF = qxaVar.f();
            listE = qxaVar.e();
            listB = qxaVar.b();
            List listA = qxaVar.a();
            ArrayList arrayList7 = new ArrayList(rl2.t0(listC, 10));
            Iterator it3 = listC.iterator();
            while (it3.hasNext()) {
                arrayList7.add(((n0a) it3.next()).b);
            }
            ArrayList arrayList8 = new ArrayList(rl2.t0(listF, 10));
            Iterator it4 = listF.iterator();
            while (it4.hasNext()) {
                arrayList8.add(((cze) it4.next()).g());
            }
            ArrayList arrayListF2 = ql2.f1(listE, listB);
            ArrayList arrayList9 = new ArrayList(rl2.t0(arrayListF2, 10));
            int size = arrayListF2.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj2 = arrayListF2.get(i4);
                i4++;
                arrayList9.add(((v35) obj2).a());
            }
            List listY1 = ql2.y1(ql2.C1(ql2.f1(arrayList8, arrayList9)));
            zxaVar.v = qxaVar;
            zxaVar.w = listC;
            zxaVar.x = listF;
            zxaVar.y = listE;
            zxaVar.z = listB;
            zxaVar.A = listA;
            zxaVar.B = arrayList7;
            zxaVar.C = listY1;
            zxaVar.G = 1;
            Serializable serializableK = ixbVar.c.k(arrayList7, zxaVar);
            if (serializableK != jc3Var) {
                list = listF;
                list2 = listY1;
                arrayList = arrayList7;
                qxaVar2 = qxaVar;
                list3 = listA;
                list4 = listC;
                obj = serializableK;
            }
            return jc3Var;
        }
        if (i3 == 1) {
            list2 = zxaVar.C;
            ArrayList arrayList10 = zxaVar.B;
            List list8 = zxaVar.A;
            listB = zxaVar.z;
            List list9 = zxaVar.y;
            list = zxaVar.x;
            List list10 = zxaVar.w;
            qxaVar2 = zxaVar.v;
            d26.N(obj);
            arrayList = arrayList10;
            list3 = list8;
            listE = list9;
            list4 = list10;
        } else {
            if (i3 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            map = zxaVar.D;
            list5 = zxaVar.C;
            arrayList = zxaVar.B;
            list3 = zxaVar.A;
            list6 = zxaVar.z;
            listE = zxaVar.y;
            list7 = zxaVar.x;
            list4 = zxaVar.w;
            qxaVar3 = zxaVar.v;
            d26.N(obj);
        }
        map2 = (Map) obj;
        arrayList2 = new ArrayList(rl2.t0(list4, 10));
        for (n0a n0aVar : list4) {
            rb9Var2 = (rb9) map.get(n0aVar.b);
            rvb rvbVarB0 = aab.b0(n0aVar);
            if (rb9Var2 != null) {
                String strN = rb9Var2.n();
                String strE = rb9Var2.e();
                str4 = strN;
                strL2 = rb9Var2.l();
                str5 = strE;
            } else {
                str4 = null;
                str5 = null;
                strL2 = null;
            }
            arrayList2.add(rvb.a(rvbVarB0, null, str4, str5, strL2, 65479));
        }
        arrayList3 = new ArrayList(rl2.t0(list7, 10));
        for (cze czeVar : list7) {
            rb9Var = (rb9) map2.get(czeVar.g());
            rvb rvbVarC0 = aab.c0(czeVar);
            if (rb9Var != null) {
                String strN2 = rb9Var.n();
                String strE2 = rb9Var.e();
                str2 = strN2;
                strL = rb9Var.l();
                str3 = strE2;
            } else {
                str2 = null;
                str3 = null;
                strL = null;
            }
            arrayList3.add(rvb.a(rvbVarC0, null, str2, str3, strL, 65479));
        }
        iQ = kk8.Q(rl2.t0(list3, 10));
        if (iQ < 16) {
            iQ = 16;
        }
        linkedHashMap = new LinkedHashMap(iQ);
        for (Object obj3 : list3) {
            n45 n45Var = (n45) obj3;
            linkedHashMap.put(new k3b(n45Var.a(), n45Var.b()), obj3);
        }
        arrayList4 = new ArrayList(rl2.t0(listE, 10));
        it = listE.iterator();
        while (it.hasNext()) {
            arrayList4.add(f(map2, (v35) it.next(), wh9.v));
        }
        arrayList5 = new ArrayList(rl2.t0(list6, 10));
        it2 = list6.iterator();
        while (it2.hasNext()) {
            arrayList5.add(f(map2, (v35) it2.next(), wh9.w));
        }
        ArrayList arrayListF3 = ql2.f1(arrayList4, arrayList5);
        List<jgb> listD = qxaVar3.d();
        arrayList6 = new ArrayList();
        for (jgb jgbVar : listD) {
            str = jgbVar.b;
            if (str != null) {
                w35VarB0 = as4.b0(jgbVar, (n45) linkedHashMap.get(new k3b(str, wh9.z)));
            } else {
                w35VarB0 = null;
            }
            if (w35VarB0 != null) {
                arrayList6.add(w35VarB0);
            }
        }
        arrayListF1 = ql2.f1(arrayListF3, arrayList6);
        iQ2 = kk8.Q(rl2.t0(list3, 10));
        if (iQ2 < 16) {
            iQ2 = 16;
        }
        linkedHashMap2 = new LinkedHashMap(iQ2);
        for (n45 n45Var2 : list3) {
            linkedHashMap2.put(new k3b(n45Var2.a(), n45Var2.b()), new Integer(n45Var2.f()));
        }
        iQ3 = kk8.Q(rl2.t0(list3, 10));
        if (iQ3 < 16) {
            i = 16;
        } else {
            i = iQ3;
        }
        linkedHashMap3 = new LinkedHashMap(i);
        for (n45 n45Var3 : list3) {
            linkedHashMap3.put(new k3b(n45Var3.a(), n45Var3.b()), n45Var3.d());
        }
        do {
            n5gVar = this.L;
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, pxa.a((pxa) value, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, null, null, null, null, ayc.h0(dr4.B(ql2.f1(arrayList2, arrayList3), arrayListF1, linkedHashMap2, linkedHashMap3)), null, null, null, null, false, false, null, false, null, null, null, false, null, null, null, false, null, 0, false, null, 0, 0, null, null, null, null, null, null, null, null, false, false, null, false, null, null, null, 0, null, false, null, false, null, false, null, false, null, false, false, null, null, false, false, null, null, false, -536870913, -1, 33554431)));
        v(rxa.u, list5, arrayList);
        return woi.a;
        Map map3 = (Map) obj;
        zxaVar.v = qxaVar2;
        zxaVar.w = list4;
        zxaVar.x = list;
        zxaVar.y = listE;
        zxaVar.z = listB;
        zxaVar.A = list3;
        zxaVar.B = arrayList;
        zxaVar.C = list2;
        zxaVar.D = map3;
        zxaVar.G = 2;
        Serializable serializableL = ixbVar.c.l(list2, zxaVar);
        if (serializableL != jc3Var) {
            list5 = list2;
            list6 = listB;
            list7 = list;
            map = map3;
            obj = serializableL;
            qxaVar3 = qxaVar2;
            map2 = (Map) obj;
            arrayList2 = new ArrayList(rl2.t0(list4, 10));
            while (r8.hasNext()) {
                rb9Var2 = (rb9) map.get(n0aVar.b);
                rvb rvbVarB1 = aab.b0(n0aVar);
                if (rb9Var2 != null) {
                    String strN3 = rb9Var2.n();
                    String strE3 = rb9Var2.e();
                    str4 = strN3;
                    strL2 = rb9Var2.l();
                    str5 = strE3;
                } else {
                    str4 = null;
                    str5 = null;
                    strL2 = null;
                }
                arrayList2.add(rvb.a(rvbVarB1, null, str4, str5, strL2, 65479));
            }
            arrayList3 = new ArrayList(rl2.t0(list7, 10));
            while (r8.hasNext()) {
                rb9Var = (rb9) map2.get(czeVar.g());
                rvb rvbVarC1 = aab.c0(czeVar);
                if (rb9Var != null) {
                    String strN4 = rb9Var.n();
                    String strE4 = rb9Var.e();
                    str2 = strN4;
                    strL = rb9Var.l();
                    str3 = strE4;
                } else {
                    str2 = null;
                    str3 = null;
                    strL = null;
                }
                arrayList3.add(rvb.a(rvbVarC1, null, str2, str3, strL, 65479));
            }
            iQ = kk8.Q(rl2.t0(list3, 10));
            if (iQ < 16) {
                iQ = 16;
            }
            linkedHashMap = new LinkedHashMap(iQ);
            while (r8.hasNext()) {
                n45 n45Var4 = (n45) obj3;
                linkedHashMap.put(new k3b(n45Var4.a(), n45Var4.b()), obj3);
            }
            arrayList4 = new ArrayList(rl2.t0(listE, 10));
            it = listE.iterator();
            while (it.hasNext()) {
                arrayList4.add(f(map2, (v35) it.next(), wh9.v));
            }
            arrayList5 = new ArrayList(rl2.t0(list6, 10));
            it2 = list6.iterator();
            while (it2.hasNext()) {
                arrayList5.add(f(map2, (v35) it2.next(), wh9.w));
            }
            ArrayList arrayListF4 = ql2.f1(arrayList4, arrayList5);
            List<jgb> listD2 = qxaVar3.d();
            arrayList6 = new ArrayList();
            while (r2.hasNext()) {
                str = jgbVar.b;
                if (str != null) {
                    w35VarB0 = as4.b0(jgbVar, (n45) linkedHashMap.get(new k3b(str, wh9.z)));
                } else {
                    w35VarB0 = null;
                }
                if (w35VarB0 != null) {
                    arrayList6.add(w35VarB0);
                }
            }
            arrayListF1 = ql2.f1(arrayListF4, arrayList6);
            iQ2 = kk8.Q(rl2.t0(list3, 10));
            if (iQ2 < 16) {
                iQ2 = 16;
            }
            linkedHashMap2 = new LinkedHashMap(iQ2);
            while (r2.hasNext()) {
                linkedHashMap2.put(new k3b(n45Var2.a(), n45Var2.b()), new Integer(n45Var2.f()));
            }
            iQ3 = kk8.Q(rl2.t0(list3, 10));
            if (iQ3 < 16) {
                i = 16;
            } else {
                i = iQ3;
            }
            linkedHashMap3 = new LinkedHashMap(i);
            while (r6.hasNext()) {
                linkedHashMap3.put(new k3b(n45Var3.a(), n45Var3.b()), n45Var3.d());
            }
            do {
                n5gVar = this.L;
                value = n5gVar.getValue();
            } while (!n5gVar.i(value, pxa.a((pxa) value, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, null, null, null, null, ayc.h0(dr4.B(ql2.f1(arrayList2, arrayList3), arrayListF1, linkedHashMap2, linkedHashMap3)), null, null, null, null, false, false, null, false, null, null, null, false, null, null, null, false, null, 0, false, null, 0, 0, null, null, null, null, null, null, null, null, false, false, null, false, null, null, null, 0, null, false, null, false, null, false, null, false, null, false, false, null, null, false, false, null, null, false, -536870913, -1, 33554431)));
            v(rxa.u, list5, arrayList);
            return woi.a;
        }
        return jc3Var;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0119  */
    /* JADX WARN: Code duplicated, block: B:44:0x0147  */
    /* JADX WARN: Code duplicated, block: B:47:0x0188  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x0188 -> B:16:0x006d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object g(defpackage.wxa r20, java.util.Collection r21, defpackage.la3 r22) {
        /*
            Method dump skipped, instruction units count: 596
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qza.g(wxa, java.util.Collection, la3):java.lang.Object");
    }

    public final void h(boolean z) {
        ne6 ne6VarH;
        n5g n5gVar = this.L;
        if (((pxa) n5gVar.getValue()).g() != ue6.q || (ne6VarH = ((pxa) n5gVar.getValue()).h()) == null) {
            return;
        }
        i53.A(e9e.r(this), null, null, new sj2(z, (Object) this, (Object) ne6VarH, (ja3) null, (byte) 7), 3);
    }

    /* JADX WARN: Code duplicated, block: B:104:0x01a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:105:0x0254 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:106:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:55:0x00db  */
    /* JADX WARN: Code duplicated, block: B:66:0x013d  */
    /* JADX WARN: Code duplicated, block: B:68:0x0147  */
    /* JADX WARN: Code duplicated, block: B:69:0x0157  */
    /* JADX WARN: Code duplicated, block: B:71:0x015b  */
    /* JADX WARN: Code duplicated, block: B:73:0x0169  */
    /* JADX WARN: Code duplicated, block: B:75:0x016f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:81:0x0183  */
    /* JADX WARN: Code duplicated, block: B:84:0x018d  */
    /* JADX WARN: Code duplicated, block: B:94:0x0258  */
    /* JADX WARN: Code duplicated, block: B:97:0x026c A[LOOP:0: B:63:0x0103->B:97:0x026c, LOOP_END] */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x007e, code lost:
    
        if (r0 != r10) goto L27;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v2, types: [j1d] */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [j1d] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [j1d] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object i(defpackage.rxa r98, defpackage.sxa r99, defpackage.la3 r100) {
        /*
            Method dump skipped, instruction units count: 624
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qza.i(rxa, sxa, la3):java.lang.Object");
    }

    public final void l(boolean z) {
        ja3 ja3Var = null;
        i53.A(e9e.r(this), null, null, new f06((pzi) this, z, ja3Var, (byte) 3), 3);
        p4g p4gVar = this.J;
        if (p4gVar != null) {
            p4gVar.l(null);
        }
        this.J = i53.A(e9e.r(this), null, null, new lya((byte) 6, ja3Var, this), 3);
        p4g p4gVar2 = this.V;
        if (p4gVar2 != null) {
            p4gVar2.l(null);
        }
        byte b = 2;
        this.V = i53.A(e9e.r(this), null, null, new cya(b, ja3Var, this), 3);
        p4g p4gVar3 = this.W;
        if (p4gVar3 != null) {
            p4gVar3.l(null);
        }
        ri2 ri2VarR = e9e.r(this);
        ay3 ay3Var = xc4.a;
        gx3 gx3Var = gx3.u;
        this.W = i53.A(ri2VarR, gx3Var, null, new lya((byte) 19, ja3Var, this), 2);
        p4g p4gVar4 = this.X;
        if (p4gVar4 != null) {
            p4gVar4.l(null);
        }
        this.X = i53.A(e9e.r(this), null, null, new lya((byte) 11, ja3Var, this), 3);
        if (z) {
            Set set = gw0.b;
            if (this.k.b(this.b, ty1.f0, null)) {
                i53.A(e9e.r(this), gx3Var, null, new zw4(this, ja3Var, b), 2);
            }
            i53.A(e9e.r(this), gx3Var, null, new iza((byte) 4, ja3Var, this), 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00bf A[LOOP:0: B:30:0x00b9->B:32:0x00bf, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:52:0x01e8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0116, code lost:
    
        if (r1 == r11) goto L51;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x0116 -> B:16:0x0045). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m(defpackage.wxa r101, defpackage.la3 r102) {
        /*
            Method dump skipped, instruction units count: 489
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qza.m(wxa, la3):java.lang.Object");
    }

    public final void n(rwa rwaVar) {
        Object value;
        Object value2;
        Object value3;
        Object value4;
        Object value5;
        if (rwaVar.equals(qwa.a)) {
            nck.b(this.D, 30);
            return;
        }
        boolean z = true;
        if (rwaVar.equals(nwa.a)) {
            l(true);
            return;
        }
        ja3 ja3Var = null;
        if (rwaVar.equals(mwa.a)) {
            i53.A(e9e.r(this), null, null, new f06((pzi) this, z, ja3Var, (byte) 3), 3);
            return;
        }
        boolean zEquals = rwaVar.equals(owa.a);
        n5g n5gVar = this.L;
        if (zEquals) {
            do {
                value5 = n5gVar.getValue();
            } while (!n5gVar.i(value5, pxa.a((pxa) value5, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, null, null, null, null, null, null, null, null, null, false, false, null, false, null, null, null, false, null, null, null, true, null, 0, false, null, 0, 0, null, null, null, null, null, null, null, null, false, false, null, false, null, null, null, 0, null, false, null, false, null, false, null, false, null, false, false, null, null, false, false, null, null, false, -1, -32769, 33554431)));
            return;
        }
        if (rwaVar.equals(kwa.a)) {
            do {
                value4 = n5gVar.getValue();
            } while (!n5gVar.i(value4, pxa.a((pxa) value4, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, null, null, null, null, null, null, null, null, null, false, false, null, false, null, null, null, false, null, null, null, false, null, 0, false, null, 0, 0, null, null, null, null, null, null, null, null, false, false, null, false, null, null, null, 0, null, false, null, false, null, false, null, false, null, false, false, null, null, false, false, null, null, false, -1, -32769, 33554431)));
            return;
        }
        if (rwaVar.equals(jwa.a)) {
            do {
                value3 = n5gVar.getValue();
            } while (!n5gVar.i(value3, pxa.a((pxa) value3, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, null, null, null, null, null, null, null, null, null, false, false, null, false, null, null, null, false, null, null, null, false, null, 0, false, null, 0, 0, null, null, null, null, null, null, null, null, false, false, null, false, null, null, null, 0, null, false, null, false, null, false, null, false, null, false, false, null, null, false, false, null, null, false, -1, -32769, 33554431)));
            this.l.a(l52.a, e9e.r(this));
            return;
        }
        if (!(rwaVar instanceof pwa)) {
            if (!rwaVar.equals(lwa.a)) {
                qp3.c();
                return;
            }
            p4g p4gVar = this.Z;
            if (p4gVar != null) {
                p4gVar.l(null);
            }
            do {
                value = n5gVar.getValue();
            } while (!n5gVar.i(value, pxa.a((pxa) value, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, null, null, null, null, null, null, null, null, null, false, false, null, false, null, null, null, false, null, null, null, false, null, 0, false, null, 0, 0, null, null, null, null, null, null, null, null, false, false, null, false, null, null, null, 0, null, false, null, false, null, false, null, false, null, false, false, null, null, false, false, null, null, false, -1, -12289, 33554431)));
            return;
        }
        int iA = ((pwa) rwaVar).a();
        Integer num = (Integer) ((pxa) n5gVar.getValue()).f().a().get(Integer.valueOf(iA));
        int iIntValue = num != null ? num.intValue() : 0;
        p4g p4gVar2 = this.Z;
        if (p4gVar2 != null) {
            p4gVar2.l(null);
        }
        do {
            value2 = n5gVar.getValue();
        } while (!n5gVar.i(value2, pxa.a((pxa) value2, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, null, null, null, null, null, null, null, null, null, false, false, null, false, null, null, null, false, new ltc(iA, iIntValue, 0, 0, 0, 0, 188), Integer.valueOf(iA), null, false, null, 0, false, null, 0, 0, null, null, null, null, null, null, null, null, false, false, null, false, null, null, null, 0, null, false, null, false, null, false, null, false, null, false, false, null, null, false, false, null, null, false, -1, -12289, 33554431)));
        ri2 ri2VarR = e9e.r(this);
        ay3 ay3Var = xc4.a;
        this.Z = i53.A(ri2VarR, gx3.u, null, new k44((Object) this, iA, iIntValue, ja3Var, (byte) 5), 2);
    }

    public final void o() {
        n5g n5gVar;
        Object value;
        if (this.R == null) {
            return;
        }
        ja3 ja3Var = null;
        this.R = null;
        do {
            n5gVar = this.L;
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, pxa.a((pxa) value, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, null, null, null, null, null, null, null, null, null, false, false, null, false, null, null, null, false, null, null, null, false, null, 0, false, null, 0, 0, null, null, null, null, null, null, null, null, false, false, null, false, null, null, null, 0, null, false, null, false, null, false, null, false, null, false, false, null, null, false, false, null, null, false, -129, -1, 33554431)));
        i53.A(e9e.r(this), null, null, new iza((byte) 1, ja3Var, this), 3);
    }

    public final void p(eub eubVar, String str) {
        i53.A(e9e.r(this), null, null, new lg0(eubVar, str, this, (ja3) null), 3);
    }

    public final void q() {
        n5g n5gVar;
        Object value;
        do {
            n5gVar = this.L;
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, pxa.a((pxa) value, null, false, false, false, true, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, null, null, null, null, null, null, null, null, null, false, false, null, false, null, null, null, false, null, null, null, false, null, 0, false, null, 0, 0, null, null, null, null, null, null, null, null, false, false, null, false, null, null, null, 0, null, false, null, false, null, false, null, false, null, false, false, null, null, false, false, null, null, false, -33, -1, 33554431)));
    }

    public final void r() {
        n5g n5gVar;
        Object value;
        do {
            n5gVar = this.L;
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, pxa.a((pxa) value, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, null, null, null, null, null, null, null, null, null, false, false, null, false, null, null, null, false, null, null, null, false, null, 0, false, null, 0, 0, null, null, null, null, null, null, null, null, false, false, null, false, null, null, null, 0, null, false, null, false, null, false, null, false, null, false, false, null, null, false, false, null, null, false, -33, -1, 33554431)));
        o();
    }

    public final Object s(bea beaVar, ojg ojgVar) {
        boolean zB = this.j.b(this.b);
        int iOrdinal = beaVar.c().ordinal();
        jc3 jc3Var = jc3.q;
        switch (iOrdinal) {
            case 0:
                Object objF = kfa.f(this.t, beaVar.a(), zB, beaVar.g(), beaVar.f(), null, null, ojgVar, 100);
                if (objF == jc3Var) {
                    return objF;
                }
                break;
            case 1:
                Object objM = kfa.m(this.t, beaVar.a(), zB, beaVar.g(), beaVar.f(), null, null, ojgVar, 100);
                if (objM == jc3Var) {
                    return objM;
                }
                break;
            case 2:
                String strA = beaVar.a();
                int iD = beaVar.d();
                List list = kfa.r;
                Object objK = this.t.k(strA, iD, zB, true, ojgVar);
                if (objK == jc3Var) {
                    return objK;
                }
                break;
            case 3:
                String strA2 = beaVar.a();
                int iD2 = beaVar.d();
                int iB = beaVar.b();
                List list2 = kfa.r;
                Object objD = this.t.d(strA2, iD2, iB, zB, true, ojgVar);
                if (objD == jc3Var) {
                    return objD;
                }
                break;
            case 4:
            case 5:
                break;
            case 6:
                Object objJ = this.t.j(ojgVar, beaVar.a(), zB);
                if (objJ == jc3Var) {
                    return objJ;
                }
                break;
            default:
                qp3.c();
                return null;
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:120:0x00b2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:21:0x0096  */
    /* JADX WARN: Code duplicated, block: B:24:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:30:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:34:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:36:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:47:0x0115 A[PHI: r1 r2 r3 r7 r11 r12 r13 r14 r15
      0x0115: PHI (r1v4 java.lang.String) = (r1v10 java.lang.String), (r1v11 java.lang.String), (r1v14 java.lang.String) binds: [B:45:0x0112, B:46:0x0114, B:38:0x00ec] A[DONT_GENERATE, DONT_INLINE]
      0x0115: PHI (r2v4 mza) = (r2v7 mza), (r2v7 mza), (r2v8 mza) binds: [B:45:0x0112, B:46:0x0114, B:38:0x00ec] A[DONT_GENERATE, DONT_INLINE]
      0x0115: PHI (r3v5 java.util.Collection) = (r3v6 java.util.Collection), (r3v6 java.util.Collection), (r3v7 java.util.Collection) binds: [B:45:0x0112, B:46:0x0114, B:38:0x00ec] A[DONT_GENERATE, DONT_INLINE]
      0x0115: PHI (r7v2 java.lang.String) = (r7v6 java.lang.String), (r7v6 java.lang.String), (r7v7 java.lang.String) binds: [B:45:0x0112, B:46:0x0114, B:38:0x00ec] A[DONT_GENERATE, DONT_INLINE]
      0x0115: PHI (r11v0 wv0) = (r11v1 wv0), (r11v1 wv0), (r11v2 wv0) binds: [B:45:0x0112, B:46:0x0114, B:38:0x00ec] A[DONT_GENERATE, DONT_INLINE]
      0x0115: PHI (r12v0 java.util.Iterator) = (r12v1 java.util.Iterator), (r12v1 java.util.Iterator), (r12v2 java.util.Iterator) binds: [B:45:0x0112, B:46:0x0114, B:38:0x00ec] A[DONT_GENERATE, DONT_INLINE]
      0x0115: PHI (r13v1 java.util.ArrayList) = (r13v4 java.util.ArrayList), (r13v4 java.util.ArrayList), (r13v5 java.util.ArrayList) binds: [B:45:0x0112, B:46:0x0114, B:38:0x00ec] A[DONT_GENERATE, DONT_INLINE]
      0x0115: PHI (r14v0 v2) = (r14v1 v2), (r14v1 v2), (r14v2 v2) binds: [B:45:0x0112, B:46:0x0114, B:38:0x00ec] A[DONT_GENERATE, DONT_INLINE]
      0x0115: PHI (r15v0 wxa) = (r15v1 wxa), (r15v1 wxa), (r15v2 wxa) binds: [B:45:0x0112, B:46:0x0114, B:38:0x00ec] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:49:0x0121  */
    /* JADX WARN: Code duplicated, block: B:51:0x0127  */
    /* JADX WARN: Code duplicated, block: B:52:0x012c  */
    /* JADX WARN: Code duplicated, block: B:54:0x0130  */
    /* JADX WARN: Code duplicated, block: B:55:0x0132  */
    /* JADX WARN: Code duplicated, block: B:56:0x013c  */
    /* JADX WARN: Code duplicated, block: B:58:0x0140  */
    /* JADX WARN: Code duplicated, block: B:61:0x015f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:84:0x01ca  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x015f -> B:62:0x0166). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object t(defpackage.wxa r19, java.util.ArrayList r20, defpackage.v2 r21, defpackage.la3 r22) {
        /*
            Method dump skipped, instruction units count: 576
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qza.t(wxa, java.util.ArrayList, v2, la3):java.lang.Object");
    }

    public final void v(rxa rxaVar, List list, List list2) {
        n5g n5gVar = (n5g) jk8.R(rxaVar, this.K);
        sxa sxaVar = new sxa(list, list2);
        n5gVar.getClass();
        n5gVar.n(null, sxaVar);
    }
}
