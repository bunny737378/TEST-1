package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class z3e extends pzi {
    public final String A;
    public final String B;
    public final String C;
    public final Integer D;
    public final Integer E;
    public final boolean F;
    public final boolean G;
    public final boolean H;
    public final boolean I;
    public final n5g J;
    public final oyc K;
    public p4g L;
    public p4g M;
    public Map N;
    public final LinkedHashMap O;
    public p4g P;
    public p4g Q;
    public final List R;
    public final LinkedHashMap S;
    public final LinkedHashMap T;
    public k3b U;
    public final wv0 b;
    public final nma c;
    public final cd9 d;
    public final ixb e;
    public final v2j f;
    public final w6j g;
    public final gw0 h;
    public final lxc i;
    public final c78 j;
    public final mv9 k;
    public final ate l;
    public final rud m;
    public final w1j n;
    public final a6a o;
    public final l0f p;
    public final q6c q;
    public final zj r;
    public final jwb s;
    public final ef8 t = new ef8("SeeAllVM");
    public final c1e u;
    public final String v;
    public final boolean w;
    public final do3 x;
    public final String y;
    public final wh9 z;

    /* JADX WARN: Code duplicated, block: B:108:0x0368  */
    /* JADX WARN: Code duplicated, block: B:109:0x036a  */
    /* JADX WARN: Code duplicated, block: B:63:0x025c  */
    /* JADX WARN: Code duplicated, block: B:76:0x028f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v15, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v16, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v46, types: [java.util.List] */
    public z3e(wv0 wv0Var, oyb oybVar, nma nmaVar, cd9 cd9Var, ixb ixbVar, d1e d1eVar, e1e e1eVar, v2j v2jVar, w6j w6jVar, gw0 gw0Var, lxc lxcVar, c78 c78Var) {
        ?? U;
        List listN;
        boolean zS;
        Object value;
        boolean z;
        Object value2;
        p2e p2eVar;
        mx6 mx6VarH0;
        pl2 pl2Var;
        this.b = wv0Var;
        this.c = nmaVar;
        this.d = cd9Var;
        this.e = ixbVar;
        this.f = v2jVar;
        this.g = w6jVar;
        this.h = gw0Var;
        this.i = lxcVar;
        this.j = c78Var;
        this.k = d1eVar.a;
        this.l = d1eVar.b;
        this.m = d1eVar.c;
        this.n = d1eVar.d;
        this.o = e1eVar.a;
        this.p = e1eVar.b;
        this.q = e1eVar.c;
        this.r = e1eVar.d;
        this.s = e1eVar.e;
        c1e c1eVar = oybVar.a;
        this.u = c1eVar;
        String str = oybVar.b;
        this.v = str == null ? "me" : str;
        byte b = 0;
        byte b2 = 1;
        boolean z2 = str == null;
        this.w = z2;
        do3 do3Var = do3.t;
        do3 do3Var2 = z2 ? do3.q : do3Var;
        this.x = do3Var2;
        String str2 = oybVar.c;
        this.y = str2;
        this.z = oybVar.d;
        this.A = oybVar.e;
        String str3 = oybVar.f;
        this.B = str3;
        String str4 = oybVar.g;
        this.C = str4;
        this.D = oybVar.h;
        this.E = oybVar.i;
        this.F = (str2 == null && str3 == null && str4 == null) ? false : true;
        this.G = z2;
        this.H = dbb.R(c1eVar) && do3Var2 == do3Var;
        this.I = z2 && (dbb.R(c1eVar) || c1eVar == c1e.y);
        vdb vdbVar = vdb.v;
        vdbVar.getClass();
        vdbVar.getClass();
        vdbVar.getClass();
        vdbVar.getClass();
        vdbVar.getClass();
        vdbVar.getClass();
        vdbVar.getClass();
        vdbVar.getClass();
        deb debVar = deb.v;
        wv0.Companion.getClass();
        wv0 wv0Var2 = wv0.q;
        dvf dvfVar = dvf.t;
        pl2 pl2Var2 = pl2.q;
        ol2 ol2Var = ol2.t;
        i1g i1gVar = i1g.t;
        pe6 pe6Var = pe6.q;
        n5g n5gVarA = o5g.a(new p2e(true, false, null, dvfVar, dvfVar, dvfVar, dvfVar, dvfVar, vdbVar, vdbVar, dvfVar, dvfVar, vdbVar, pl2Var2, ol2Var, i1gVar, false, vdbVar, "", false, vdbVar, dvfVar, dvfVar, dvfVar, vdbVar, vdbVar, dvfVar, vdbVar, pe6Var, false, debVar, 1, true, s4c.q, v30.u, false, false, null, false, ue6.q, e5d.q, false, debVar, debVar, wv0Var2));
        this.J = n5gVarA;
        this.K = rn3.s(n5gVarA);
        this.N = np4.q;
        this.O = new LinkedHashMap();
        boolean z3 = this.F;
        ws4 ws4Var = pe6.z;
        if (z3) {
            U = bn1.N(pe6Var);
        } else {
            U = tb2.u(ws4Var);
            g2 g2Var = new g2(ws4Var);
            while (g2Var.hasNext()) {
                Object next = g2Var.next();
                pe6 pe6Var2 = (pe6) next;
                if (this.G || !pe6Var2.c()) {
                    U.add(next);
                }
            }
        }
        this.R = U;
        int iQ = kk8.Q(rl2.t0(ws4Var, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iQ < 16 ? 16 : iQ);
        g2 g2Var2 = new g2(ws4Var);
        while (g2Var2.hasNext()) {
            Object next2 = g2Var2.next();
            linkedHashMap.put(next2, o5g.a(1000));
        }
        this.S = linkedHashMap;
        this.T = new LinkedHashMap();
        byte b3 = 2;
        ja3 ja3Var = null;
        if (this.u == c1e.y && this.w) {
            ual.Q(new kh5(this.j.a, new r2e(this, ja3Var, b), (byte) 2), e9e.r(this));
        }
        ual.Q(new kh5(new ca4(this.q.b, (byte) 5), new r2e(this, ja3Var, b2), (byte) 2), e9e.r(this));
        ual.Q(new kh5(this.p.j, new r2e(this, ja3Var, b3), (byte) 2), e9e.r(this));
        ual.Q(new kh5(new ba0(this.b, (byte) 7), new r2e(this, ja3Var, (byte) 3), (byte) 2), e9e.r(this));
        ual.Q(new kh5(this.r.b, new d3e(this, ja3Var, b3), (byte) 2), e9e.r(this));
        if (dbb.R(this.u)) {
            c1e c1eVar2 = this.u;
            if (c1eVar2 != c1e.x) {
                gw0 gw0Var2 = this.h;
                wv0 wv0Var3 = this.b;
                Set set = gw0.b;
                if (gw0Var2.b(wv0Var3, ty1.u0, null)) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            pw7 pw7VarE0 = dbb.e0(z, this.H);
            n5g n5gVar = this.J;
            do {
                value2 = n5gVar.getValue();
                p2eVar = (p2e) value2;
                mx6VarH0 = ayc.h0(pw7VarE0);
                c1eVar2.getClass();
                int iOrdinal = c1eVar2.ordinal();
                if (iOrdinal == 0) {
                    pl2Var = pl2.u;
                } else if (iOrdinal == 1 || iOrdinal == 2) {
                    pl2Var = pl2.t;
                } else if (iOrdinal != 3) {
                    pl2Var = (iOrdinal == 9 || iOrdinal == 10) ? pl2.v : pl2Var2;
                } else {
                    pl2Var = pl2.u;
                }
                pl2Var = pw7VarE0.contains(pl2Var) ? pl2Var : null;
            } while (!n5gVar.i(value2, p2e.a(p2eVar, false, false, null, null, null, null, null, null, null, null, mx6VarH0, null, null, pl2Var == null ? (pl2) ql2.K0(pw7VarE0) : pl2Var, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, 0, false, null, null, false, false, null, false, null, null, false, null, null, null, -18433, 16383)));
        }
        if (this.I) {
            c1e c1eVar3 = this.u;
            boolean z4 = this.w;
            c1eVar3.getClass();
            if (c1eVar3 == c1e.y) {
                pw7 pw7VarW = bn1.w();
                pw7VarW.add(ol2.v);
                pw7VarW.add(ol2.u);
                pw7VarW.add(ol2.w);
                if (z4) {
                    pw7VarW.add(ol2.x);
                }
                listN = bn1.n(pw7VarW);
            } else {
                ArrayList arrayList = new ArrayList();
                for (Object obj : ol2.z) {
                    int iOrdinal2 = ((ol2) obj).ordinal();
                    if (iOrdinal2 != 3) {
                        if (iOrdinal2 == 4) {
                            zS = dbb.S(c1eVar3);
                        } else if (iOrdinal2 == 5 || iOrdinal2 == 6 || iOrdinal2 == 7) {
                            zS = false;
                        } else {
                            zS = true;
                        }
                    } else if (z4 || c1eVar3 != c1e.x) {
                        zS = true;
                    } else {
                        zS = false;
                    }
                    if (zS) {
                        arrayList.add(obj);
                    }
                }
                listN = arrayList;
            }
            n5g n5gVar2 = this.J;
            do {
                value = n5gVar2.getValue();
            } while (!n5gVar2.i(value, p2e.a((p2e) value, false, false, null, null, null, null, null, null, null, null, null, ayc.h0(listN), null, null, (ol2) ql2.K0(listN), ((ol2) ql2.K0(listN)).q, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, 0, false, null, null, false, false, null, false, null, null, false, null, null, null, -102401, 16383)));
            i53.A(e9e.r(this), null, null, new lbc((byte) 25, ja3Var, (Object) this, (Object) listN), 3);
        }
        j();
    }

    public static List B(List list, boolean z, gt5 gt5Var) {
        return z ? ql2.n1(list, new w3e(new rv2(k5a.q), gt5Var, (byte) 0)) : ql2.n1(list, new w3e(new rv2(pdd.q), gt5Var, (byte) 1));
    }

    public static final void p(z3e z3eVar, pe6 pe6Var, boolean z) {
        Object value;
        p2e p2eVar;
        ef6 ef6Var;
        n5g n5gVar = z3eVar.J;
        do {
            value = n5gVar.getValue();
            p2eVar = (p2e) value;
            ef6Var = (ef6) p2eVar.u.get(pe6Var);
            if (ef6Var == null) {
                ef6Var = new ef6((mx6) null, (mx6) null, 0, false, 31);
            }
        } while (!n5gVar.i(value, p2e.a(p2eVar, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, p2eVar.u.i(pe6Var, ef6.a(ef6Var, z)), null, null, null, null, null, null, null, null, false, null, 0, false, null, null, false, false, null, false, null, null, false, null, null, null, -2097153, 16383)));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable A(la3 la3Var) {
        v3e v3eVar;
        Integer num;
        if (la3Var instanceof v3e) {
            v3eVar = (v3e) la3Var;
            int i = v3eVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                v3eVar.x = i - Integer.MIN_VALUE;
            } else {
                v3eVar = new v3e(this, la3Var);
            }
        } else {
            v3eVar = new v3e(this, la3Var);
        }
        Object objM0 = v3eVar.v;
        int i2 = v3eVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(objM0);
            String str = this.C;
            if (str != null && (num = this.D) != null) {
                return new k3b(str, num);
            }
            String str2 = this.B;
            if (str2 != null) {
                k3b k3bVar = this.U;
                if (k3bVar != null) {
                    return k3bVar;
                }
                v3eVar.x = 1;
                objM0 = leg.M0(v3eVar, new rbc(str2, ja3Var, (byte) 17), this.m.a, true, false);
                jc3 jc3Var = jc3.q;
                if (objM0 == jc3Var) {
                    return jc3Var;
                }
            }
            return null;
        }
        if (i2 != 1) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(objM0);
        xzd xzdVar = (xzd) objM0;
        if (xzdVar != null) {
            k3b k3bVar2 = new k3b(xzdVar.b, new Integer(xzdVar.c));
            this.U = k3bVar2;
            return k3bVar2;
        }
        return null;
    }

    public final void C() {
        Object value;
        p2e p2eVar;
        n5g n5gVar = this.J;
        boolean z = ((p2e) n5gVar.getValue()).t;
        do {
            value = n5gVar.getValue();
            p2eVar = (p2e) value;
        } while (!n5gVar.i(value, p2e.a(p2eVar, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, z ? "" : p2eVar.s, !z, null, null, null, null, null, null, null, null, null, false, null, 0, false, null, null, false, false, null, false, null, null, false, null, null, null, -1572865, 16383)));
        if (z) {
            D();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:73:0x0220  */
    /* JADX WARN: Code duplicated, block: B:77:0x022e A[LOOP:4: B:75:0x0228->B:77:0x022e, LOOP_END] */
    public final void D() {
        n5g n5gVar;
        Object value;
        boolean zContains;
        LinkedHashMap linkedHashMap;
        int iQ;
        p2e p2eVarA;
        Iterable iterableN1;
        if (this.I) {
            do {
                n5gVar = this.J;
                value = n5gVar.getValue();
                p2e p2eVar = (p2e) value;
                c1e c1eVar = this.u;
                c1e c1eVar2 = c1e.y;
                byte b = 7;
                i1g i1gVar = i1g.q;
                byte b2 = 0;
                byte b3 = 1;
                if (c1eVar != c1eVar2) {
                    List listB = p2eVar.h;
                    mx6 mx6Var = p2eVar.k;
                    boolean z = p2eVar.p == i1gVar;
                    String lowerCase = xcg.y1(p2eVar.s).toString().toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                    if (lowerCase.length() != 0) {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : listB) {
                            String lowerCase2 = ((rvb) obj).b.toLowerCase(Locale.ROOT);
                            lowerCase2.getClass();
                            if (xcg.K0(lowerCase2, lowerCase, false)) {
                                arrayList.add(obj);
                            }
                        }
                        listB = arrayList;
                    }
                    switch (p2eVar.o.ordinal()) {
                        case 0:
                            listB = B(listB, z, new q2e(p2eVar, (byte) 0));
                            zContains = mx6Var.contains(pl2.v);
                            iQ = kk8.Q(rl2.t0(mx6Var, 10));
                            if (iQ < 16) {
                                iQ = 16;
                            }
                            linkedHashMap = new LinkedHashMap(iQ);
                            for (Object obj2 : mx6Var) {
                                linkedHashMap.put(obj2, ayc.h0(dbb.Z(listB, (pl2) obj2, zContains)));
                            }
                            p2eVarA = p2e.a(p2eVar, false, false, null, null, null, null, null, null, ayc.l0(linkedHashMap), null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, 0, false, null, null, false, false, null, false, null, null, false, null, null, null, -513, 16383);
                            break;
                        case 1:
                            listB = z ? ql2.n1(listB, new u2e(p2eVar, b2)) : ql2.n1(listB, new u2e(p2eVar, b3));
                            zContains = mx6Var.contains(pl2.v);
                            iQ = kk8.Q(rl2.t0(mx6Var, 10));
                            if (iQ < 16) {
                                iQ = 16;
                            }
                            linkedHashMap = new LinkedHashMap(iQ);
                            while (r5.hasNext()) {
                                linkedHashMap.put(obj2, ayc.h0(dbb.Z(listB, (pl2) obj2, zContains)));
                            }
                            p2eVarA = p2e.a(p2eVar, false, false, null, null, null, null, null, null, ayc.l0(linkedHashMap), null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, 0, false, null, null, false, false, null, false, null, null, false, null, null, null, -513, 16383);
                            break;
                        case 2:
                            listB = B(listB, z, new h1e(b));
                            zContains = mx6Var.contains(pl2.v);
                            iQ = kk8.Q(rl2.t0(mx6Var, 10));
                            if (iQ < 16) {
                                iQ = 16;
                            }
                            linkedHashMap = new LinkedHashMap(iQ);
                            while (r5.hasNext()) {
                                linkedHashMap.put(obj2, ayc.h0(dbb.Z(listB, (pl2) obj2, zContains)));
                            }
                            p2eVarA = p2e.a(p2eVar, false, false, null, null, null, null, null, null, ayc.l0(linkedHashMap), null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, 0, false, null, null, false, false, null, false, null, null, false, null, null, null, -513, 16383);
                            break;
                        case 3:
                            listB = B(listB, z, new h1e((byte) 8));
                            zContains = mx6Var.contains(pl2.v);
                            iQ = kk8.Q(rl2.t0(mx6Var, 10));
                            if (iQ < 16) {
                                iQ = 16;
                            }
                            linkedHashMap = new LinkedHashMap(iQ);
                            while (r5.hasNext()) {
                                linkedHashMap.put(obj2, ayc.h0(dbb.Z(listB, (pl2) obj2, zContains)));
                            }
                            p2eVarA = p2e.a(p2eVar, false, false, null, null, null, null, null, null, ayc.l0(linkedHashMap), null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, 0, false, null, null, false, false, null, false, null, null, false, null, null, null, -513, 16383);
                            break;
                        case 4:
                            listB = B(listB, z, new q2e(p2eVar, (byte) 1));
                            zContains = mx6Var.contains(pl2.v);
                            iQ = kk8.Q(rl2.t0(mx6Var, 10));
                            if (iQ < 16) {
                                iQ = 16;
                            }
                            linkedHashMap = new LinkedHashMap(iQ);
                            while (r5.hasNext()) {
                                linkedHashMap.put(obj2, ayc.h0(dbb.Z(listB, (pl2) obj2, zContains)));
                            }
                            p2eVarA = p2e.a(p2eVar, false, false, null, null, null, null, null, null, ayc.l0(linkedHashMap), null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, 0, false, null, null, false, false, null, false, null, null, false, null, null, null, -513, 16383);
                            break;
                        case 5:
                        case 6:
                        case 7:
                            zContains = mx6Var.contains(pl2.v);
                            iQ = kk8.Q(rl2.t0(mx6Var, 10));
                            if (iQ < 16) {
                                iQ = 16;
                            }
                            linkedHashMap = new LinkedHashMap(iQ);
                            while (r5.hasNext()) {
                                linkedHashMap.put(obj2, ayc.h0(dbb.Z(listB, (pl2) obj2, zContains)));
                            }
                            p2eVarA = p2e.a(p2eVar, false, false, null, null, null, null, null, null, ayc.l0(linkedHashMap), null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, 0, false, null, null, false, false, null, false, null, null, false, null, null, null, -513, 16383);
                            break;
                        default:
                            qp3.c();
                            break;
                    }
                    return;
                }
                String lowerCase3 = xcg.y1(p2eVar.s).toString().toLowerCase(Locale.ROOT);
                lowerCase3.getClass();
                int length = lowerCase3.length();
                List list = p2eVar.w;
                if (length != 0) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj3 : list) {
                        String lowerCase4 = ((za8) obj3).e.toLowerCase(Locale.ROOT);
                        lowerCase4.getClass();
                        if (xcg.K0(lowerCase4, lowerCase3, false)) {
                            arrayList2.add(obj3);
                        }
                    }
                    list = arrayList2;
                }
                boolean z2 = p2eVar.p == i1gVar;
                int iOrdinal = p2eVar.o.ordinal();
                if (iOrdinal == 1) {
                    q2e q2eVar = new q2e(p2eVar, (byte) 2);
                    iterableN1 = z2 ? ql2.n1(list, new v2e(q2eVar, b2)) : ql2.n1(list, new v2e(q2eVar, b3));
                } else if (iOrdinal == 6) {
                    iterableN1 = z2 ? ql2.n1(list, new fvc((byte) 20)) : ql2.n1(list, new fvc((byte) 22));
                } else if (iOrdinal != 7) {
                    iterableN1 = z2 ? ql2.n1(list, new fvc((byte) 21)) : ql2.n1(list, new fvc((byte) 23));
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    for (Object obj4 : list) {
                        if (p2eVar.y.get(((za8) obj4).b) != null) {
                            arrayList3.add(obj4);
                        } else {
                            arrayList4.add(obj4);
                        }
                    }
                    q2e q2eVar2 = new q2e(p2eVar, (byte) 3);
                    iterableN1 = ql2.f1(z2 ? ql2.n1(arrayList3, new w2e(q2eVar2, (byte) 0)) : ql2.n1(arrayList3, new w2e(q2eVar2, (byte) 1)), arrayList4);
                }
                p2eVarA = p2e.a(p2eVar, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, ayc.h0(iterableN1), null, null, null, null, null, false, null, 0, false, null, null, false, false, null, false, null, null, false, null, null, null, -16777217, 16383);
            } while (!n5gVar.i(value, p2eVarA));
        }
    }

    /* JADX WARN: Code duplicated, block: B:55:0x014a  */
    public final mx6 e(List list, Map map, pe6 pe6Var, gt5 gt5Var) {
        Object next;
        String str;
        int iIntValue;
        int size;
        int i;
        Object ie6Var;
        list.getClass();
        gu3 gu3Var = gu3.a;
        ea8 ea8VarN = gu3.N();
        int i2 = 0;
        ea8 ea8VarA = tl8.A(ea8VarN, new zq3(i2, i2, 1, 3));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = list.iterator();
        while (true) {
            ea8 ea8VarA2 = null;
            if (!it.hasNext()) {
                break;
            }
            mui muiVar = (mui) it.next();
            String str2 = muiVar.b;
            try {
                gu3 gu3Var2 = gu3.a;
                if (gu3.s(str2)) {
                    ie6Var = ke6.a;
                } else {
                    if (gu3.p(str2)) {
                        ea8VarA2 = ca8.b(ea8.Companion, str2);
                    } else {
                        o37 o37VarE = gu3.E(str2);
                        if (o37VarE != null) {
                            ea8VarA2 = rn3.b0(o37VarE, gu3.J()).a();
                        }
                    }
                    if (e77.i(ea8VarA2, ea8VarN)) {
                        ie6Var = je6.a;
                    } else if (e77.i(ea8VarA2, ea8VarA)) {
                        ie6Var = le6.a;
                    } else {
                        ie6Var = ea8VarA2 == null ? new ie6(xcg.u1(str2, "T")) : new ie6(gu3.h(ea8VarA2, gu3.v()));
                    }
                }
            } catch (Exception unused) {
                ie6Var = new ie6(xcg.u1(str2, "T"));
            }
            Object arrayList = linkedHashMap.get(ie6Var);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(ie6Var, arrayList);
            }
            ((List) arrayList).add(muiVar);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            linkedHashMap2.put((me6) entry.getKey(), ql2.y1((List) entry.getValue()));
        }
        ArrayList arrayList2 = new ArrayList(linkedHashMap2.size());
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            me6 me6Var = (me6) entry2.getKey();
            List list2 = (List) entry2.getValue();
            Iterator it2 = list2.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                gu3 gu3Var3 = gu3.a;
            } while (gu3.s(((mui) next).b));
            mui muiVar2 = (mui) next;
            if (muiVar2 != null) {
                String string = muiVar2.b;
                string.getClass();
                try {
                    gu3 gu3Var4 = gu3.a;
                    if (gu3.s(string)) {
                        string = null;
                    } else if (!gu3.p(string)) {
                        o37 o37VarE2 = gu3.E(string);
                        if (o37VarE2 != null) {
                            string = rn3.b0(o37VarE2, gu3.J()).a().toString();
                        } else {
                            string = null;
                        }
                    }
                } catch (Exception unused2) {
                }
                str = string;
            } else {
                str = null;
            }
            gn3 gn3Var = (str == null || !this.G || this.F || map == null) ? null : (gn3) map.get(str);
            if (gn3Var != null) {
                int i3 = gn3Var.c;
                iIntValue = gn3Var.b;
                int iOrdinal = pe6Var.a().ordinal();
                if (iOrdinal != 1) {
                    if (iOrdinal != 2) {
                        i3 += iIntValue;
                    }
                    iIntValue = i3;
                }
            } else {
                Iterator it3 = list2.iterator();
                iIntValue = 0;
                while (it3.hasNext()) {
                    iIntValue += ((Number) gt5Var.j((mui) it3.next())).intValue();
                }
            }
            if (gn3Var != null) {
                size = gn3Var.e;
                int i4 = gn3Var.d;
                int iOrdinal2 = pe6Var.a().ordinal();
                if (iOrdinal2 == 1) {
                    i = i4;
                } else if (iOrdinal2 != 2) {
                    size += i4;
                }
                arrayList2.add(new he6(me6Var, str, iIntValue, i, ayc.h0(list2)));
            } else {
                size = list2.size();
            }
            i = size;
            arrayList2.add(new he6(me6Var, str, iIntValue, i, ayc.h0(list2)));
        }
        return ayc.h0(arrayList2);
    }

    public final void f() {
        n5g n5gVar;
        Object value;
        do {
            n5gVar = this.J;
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, p2e.a((p2e) value, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, "", false, null, null, null, null, null, null, null, null, null, false, null, 0, false, null, null, false, false, null, false, null, null, false, null, null, null, -524289, 16383)));
        D();
    }

    public final void g(boolean z) {
        mui muiVar;
        n5g n5gVar = this.J;
        if (((p2e) n5gVar.getValue()).N != ue6.q || (muiVar = ((p2e) n5gVar.getValue()).L) == null) {
            return;
        }
        i53.A(e9e.r(this), null, null, new sj2((pzi) this, (Object) muiVar, z, (ja3) null, (byte) 10), 3);
    }

    public final Object h(pe6 pe6Var, int i, p12 p12Var) {
        wh9 wh9Var;
        String str = null;
        String str2 = this.w ? null : this.v;
        ixb ixbVar = this.e;
        String str3 = this.B;
        if (str3 != null) {
            return ixbVar.f().m(i, str2, str3, 100, p12Var);
        }
        if (this.y == null || (wh9Var = this.z) == null) {
            int iOrdinal = pe6Var.a().ordinal();
            if (iOrdinal == 1) {
                str = "movies";
            } else if (iOrdinal == 2) {
                str = "episodes";
            }
            return ixbVar.f().k(i, 100, p12Var, str2, str);
        }
        int iOrdinal2 = wh9Var.ordinal();
        if (iOrdinal2 == 0) {
            return ixbVar.f().t(i, str2, this.y, 100, p12Var);
        }
        if (iOrdinal2 == 1) {
            return ixbVar.f().g(i, str2, this.y, 100, p12Var);
        }
        if (iOrdinal2 == 3) {
            return ixbVar.f().f(i, str2, this.y, 100, p12Var);
        }
        int iOrdinal3 = pe6Var.a().ordinal();
        if (iOrdinal3 == 1) {
            str = "movies";
        } else if (iOrdinal3 == 2) {
            str = "episodes";
        }
        return ixbVar.f().k(i, 100, p12Var, str2, str);
    }

    public final void i(pl2 pl2Var) {
        Iterable iterable = (List) ((p2e) this.J.getValue()).i.get(pl2Var);
        if (iterable == null) {
            iterable = mp4.q;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (((rvb) obj).d == null) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        ri2 ri2VarR = e9e.r(this);
        ay3 ay3Var = xc4.a;
        i53.A(ri2VarR, gx3.u, null, new lg0((Object) arrayList, (Object) this, (Object) pl2Var, (ja3) null, (byte) 14), 2);
    }

    public final void j() {
        Object value;
        Object value2;
        Object value3;
        boolean z = this.H;
        n5g n5gVar = this.J;
        byte b = 1;
        if (z) {
            q(((p2e) n5gVar.getValue()).n, 1);
            return;
        }
        c1e c1eVar = this.u;
        byte b2 = 3;
        ja3 ja3Var = null;
        if (dbb.S(c1eVar)) {
            i53.A(e9e.r(this), null, null, new y7a(this, null), 3);
            return;
        }
        if (dbb.T(c1eVar)) {
            p4g p4gVar = this.L;
            if (p4gVar != null) {
                p4gVar.l(null);
            }
            do {
                value3 = n5gVar.getValue();
            } while (!n5gVar.i(value3, p2e.a((p2e) value3, true, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, 0, false, null, null, false, false, null, false, null, null, false, null, null, null, -2, 16381)));
            this.L = i53.A(e9e.r(this), null, null, new g3e(this, ja3Var, b), 3);
            return;
        }
        byte b3 = 0;
        if (c1eVar == c1e.x) {
            do {
                value2 = n5gVar.getValue();
            } while (!n5gVar.i(value2, p2e.a((p2e) value2, true, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, 0, false, null, null, false, false, null, false, null, null, false, null, null, null, -2, 16383)));
            p4g p4gVar2 = this.Q;
            if (p4gVar2 != null) {
                p4gVar2.l(null);
            }
            this.Q = i53.A(e9e.r(this), null, null, new g3e(this, ja3Var, b3), 3);
            return;
        }
        if (c1eVar == c1e.y) {
            p4g p4gVar3 = this.M;
            if (p4gVar3 != null) {
                p4gVar3.l(null);
            }
            this.M = i53.A(e9e.r(this), null, null, new sec(this, null), 3);
            return;
        }
        if (c1eVar == c1e.z) {
            if (!this.G) {
                o(((p2e) n5gVar.getValue()).C, 1);
                return;
            }
            if (this.P == null) {
                if (((l2) ((p2e) n5gVar.getValue()).u).isEmpty()) {
                    do {
                        value = n5gVar.getValue();
                    } while (!n5gVar.i(value, p2e.a((p2e) value, true, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, 0, false, null, null, false, false, null, false, null, null, false, null, null, null, -2, 16383)));
                }
                rg5 rg5VarA0 = leg.a0(new yj(n5gVar, (byte) 25));
                List<pe6> list = this.R;
                ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
                for (pe6 pe6Var : list) {
                    arrayList.add(di5.b(new c83((rg5) jk8.R(pe6Var, this.S), rg5VarA0, new t3e(3, null), (byte) 1), new o3e(null, this, pe6Var)));
                }
                byte b4 = 4;
                ph5 ph5VarP = bv3.p(new g87((rg5[]) ql2.y1(arrayList).toArray(new rg5[0]), (byte) 3), new p28(jn4.D(this.n.a, new String[]{"shows", "watch_history"}, new mqi(2, ja3Var, (byte) 15)), (byte) 13), qt.q(leg.a0(new yj(n5gVar, (byte) 26)), new h1e((byte) 9)), new da5(b4, ja3Var, b2));
                ay3 ay3Var = xc4.a;
                this.P = ual.Q(new ih5(qgl.K(new kh5(qgl.K(ph5VarP, gx3.u), new r2e(this, ja3Var, b4), (byte) 2), xc4.a), new b9((Object) this, ja3Var, (byte) 6), (byte) 1), e9e.r(this));
            }
        }
    }

    public final void k() {
        Object value;
        Object value2;
        p2e p2eVar;
        Object value3;
        int i;
        n5g n5gVar = this.J;
        p2e p2eVar2 = (p2e) n5gVar.getValue();
        if (this.H) {
            pl2 pl2Var = p2eVar2.n;
            bre breVar = (bre) p2eVar2.j.get(pl2Var);
            if (breVar == null || (i = breVar.a) == 0 || breVar.c || !breVar.b) {
                return;
            }
            q(pl2Var, i + 1);
            return;
        }
        c1e c1eVar = c1e.z;
        c1e c1eVar2 = this.u;
        if (c1eVar2 != c1eVar) {
            if (!p2eVar2.b && p2eVar2.G && c1eVar2 == c1e.y && this.x == do3.t) {
                do {
                    value = n5gVar.getValue();
                } while (!n5gVar.i(value, p2e.a((p2e) value, false, true, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, 0, false, null, null, false, false, null, false, null, null, false, null, null, null, -3, 16383)));
                i53.A(e9e.r(this), null, null, new z2e(this, p2eVar2, null, (byte) 0), 3);
                return;
            }
            return;
        }
        pe6 pe6Var = ((p2e) n5gVar.getValue()).C;
        ef6 ef6Var = (ef6) ((p2e) n5gVar.getValue()).u.get(pe6Var);
        if (ef6Var == null || ef6Var.e || !ef6Var.d) {
            return;
        }
        if (!this.G) {
            o(pe6Var, ef6Var.c + 1);
            return;
        }
        do {
            value2 = n5gVar.getValue();
            p2eVar = (p2e) value2;
        } while (!n5gVar.i(value2, p2e.a(p2eVar, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, p2eVar.u.i(pe6Var, ef6.a(ef6Var, true)), null, null, null, null, null, null, null, null, false, null, 0, false, null, null, false, false, null, false, null, null, false, null, null, null, -2097153, 16383)));
        n5g n5gVar2 = (n5g) jk8.R(pe6Var, this.S);
        do {
            value3 = n5gVar2.getValue();
        } while (!n5gVar2.i(value3, Integer.valueOf(((Number) value3).intValue() + 1000)));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:85:0x0293  */
    /* JADX WARN: Code duplicated, block: B:86:0x0298  */
    public final Object l(int i, la3 la3Var) {
        a3e a3eVar;
        boolean z;
        int i2;
        Object value;
        p2e p2eVar;
        mx6 mx6VarH0;
        LinkedHashMap linkedHashMap;
        Object value2;
        p2e p2eVar2;
        boolean z2;
        Object value3;
        p2e p2eVar3;
        mx6 mx6VarH1;
        if (la3Var instanceof a3e) {
            a3eVar = (a3e) la3Var;
            int i3 = a3eVar.z;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                a3eVar.z = i3 - Integer.MIN_VALUE;
            } else {
                a3eVar = new a3e(this, la3Var);
            }
        } else {
            a3eVar = new a3e(this, la3Var);
        }
        Object obj = a3eVar.x;
        int i4 = a3eVar.z;
        n5g n5gVar = this.J;
        if (i4 == 0) {
            d26.N(obj);
            if (this.x != do3.t) {
                ds.r("Remote loader must not run for own profile");
                return null;
            }
            boolean z3 = i == 1;
            String str = this.v;
            if (z3) {
                a6a a6aVar = this.o;
                List list = (List) a6aVar.c.u(str == null ? "me" : str);
                Map map = (Map) a6aVar.d.u(str != null ? str : "me");
                if (list != null && map != null) {
                    do {
                        value = n5gVar.getValue();
                        p2eVar = (p2e) value;
                        mx6VarH0 = ayc.h0(list);
                        linkedHashMap = new LinkedHashMap(kk8.Q(map.size()));
                        for (Map.Entry entry : map.entrySet()) {
                            linkedHashMap.put(entry.getKey(), ayc.h0((List) entry.getValue()));
                        }
                    } while (!n5gVar.i(value, p2e.a(p2eVar, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, mx6VarH0, ayc.l0(linkedHashMap), null, false, null, 0, false, null, null, false, false, null, false, null, null, false, null, null, null, -402653185, 16383)));
                }
            }
            try {
                ixb ixbVar = this.e;
                a3eVar.v = i;
                a3eVar.w = z3;
                a3eVar.z = 1;
                Object objB = ixbVar.f().b(i, 50, a3eVar, str);
                jc3 jc3Var = jc3.q;
                if (objB == jc3Var) {
                    return jc3Var;
                }
                i2 = i;
                z = z3;
                obj = objB;
            } catch (Exception e) {
                e = e;
                z = z3;
                do {
                    value2 = n5gVar.getValue();
                    p2eVar2 = (p2e) value2;
                    if (z) {
                        z2 = p2eVar2.G;
                    } else {
                        z2 = false;
                    }
                } while (!n5gVar.i(value2, p2e.a(p2eVar2, false, false, gk7.L(e), null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, 0, z2, null, null, false, false, null, false, null, null, false, null, null, null, -12, 16381)));
            }
        } else {
            if (i4 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = a3eVar.w;
            int i5 = a3eVar.v;
            try {
                d26.N(obj);
                i2 = i5;
            } catch (Exception e2) {
                e = e2;
                do {
                    value2 = n5gVar.getValue();
                    p2eVar2 = (p2e) value2;
                    if (z) {
                        z2 = p2eVar2.G;
                    } else {
                        z2 = false;
                    }
                } while (!n5gVar.i(value2, p2e.a(p2eVar2, false, false, gk7.L(e), null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, 0, z2, null, null, false, false, null, false, null, null, false, null, null, null, -12, 16381)));
            }
        }
        z2b z2bVar = (z2b) obj;
        List<ka4> list2 = (List) z2bVar.a;
        boolean zB = z2bVar.b.b();
        int iQ = kk8.Q(rl2.t0(list2, 10));
        if (iQ < 16) {
            iQ = 16;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iQ);
        for (ka4 ka4Var : list2) {
            List list3 = ka4Var.j;
            ArrayList arrayList = new ArrayList(rl2.t0(list3, 10));
            Iterator it = list3.iterator();
            while (it.hasNext()) {
                arrayList.add(new rqb(null, null, (String) it.next(), null));
            }
            linkedHashMap2.put(ka4Var.a, ayc.h0(arrayList));
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            if (!((Collection) entry2.getValue()).isEmpty()) {
                linkedHashMap3.put(entry2.getKey(), entry2.getValue());
            }
        }
        do {
            value3 = n5gVar.getValue();
            p2eVar3 = (p2e) value3;
            if (z) {
                mx6VarH1 = ayc.h0(list2);
            } else {
                mx6 mx6Var = p2eVar3.A;
                ArrayList arrayList2 = new ArrayList(rl2.t0(mx6Var, 10));
                Iterator<E> it2 = mx6Var.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((ka4) it2.next()).a);
                }
                Set setD1 = ql2.D1(arrayList2);
                mx6 mx6Var2 = p2eVar3.A;
                ArrayList arrayList3 = new ArrayList();
                for (Object obj2 : list2) {
                    if (!setD1.contains(((ka4) obj2).a)) {
                        arrayList3.add(obj2);
                    }
                }
                mx6VarH1 = ayc.h0(ql2.f1(mx6Var2, arrayList3));
            }
        } while (!n5gVar.i(value3, p2e.a(p2eVar3, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, mx6VarH1, p2eVar3.B.k(ayc.l0(linkedHashMap3)), null, false, null, i2, zB, null, null, false, false, null, false, null, null, false, null, null, null, -402653188, 16380)));
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x009a  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:40:0x00da  */
    /* JADX WARN: Code duplicated, block: B:43:0x00df  */
    /* JADX WARN: Code duplicated, block: B:46:0x0106  */
    /* JADX WARN: Code duplicated, block: B:47:0x010b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Serializable m(la3 la3Var) {
        b3e b3eVar;
        List<n0a> list;
        Map map;
        ArrayList arrayList;
        String str;
        rb9 rb9Var;
        String str2;
        String str3;
        String str4;
        String str5;
        Integer num;
        int iIntValue;
        if (la3Var instanceof b3e) {
            b3eVar = (b3e) la3Var;
            int i = b3eVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                b3eVar.y = i - Integer.MIN_VALUE;
            } else {
                b3eVar = new b3e(this, la3Var);
            }
        } else {
            b3eVar = new b3e(this, la3Var);
        }
        Object objM0 = b3eVar.w;
        int i2 = b3eVar.y;
        byte b = 2;
        ja3 ja3Var = null;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(objM0);
            b3eVar.y = 1;
            mv9 mv9Var = this.k;
            objM0 = leg.M0(b3eVar, new wu9(mv9Var, ja3Var, b), mv9Var.a, true, false);
            if (objM0 != jc3Var) {
            }
            return jc3Var;
        }
        if (i2 == 1) {
            d26.N(objM0);
        } else {
            if (i2 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            list = b3eVar.v;
            d26.N(objM0);
        }
        map = (Map) objM0;
        arrayList = new ArrayList(rl2.t0(list, 10));
        for (n0a n0aVar : list) {
            String str6 = n0aVar.b;
            str = n0aVar.f;
            rb9Var = (rb9) map.get(str6);
            String str7 = n0aVar.b;
            Integer num2 = n0aVar.g;
            Integer num3 = n0aVar.o;
            Double d = n0aVar.p;
            Integer num4 = n0aVar.c;
            String str8 = n0aVar.d;
            String str9 = n0aVar.q;
            str7.getClass();
            str.getClass();
            if (rb9Var != null || (str2 = rb9Var.g) == null) {
                str2 = str;
            }
            byte b2 = b;
            if (rb9Var != null) {
                str4 = rb9Var.m;
                str5 = rb9Var.n;
                str3 = rb9Var.i;
            } else {
                str3 = null;
                str4 = null;
                str5 = null;
            }
            if ((65477 & 2) == 0) {
                str = str2;
            }
            if ((65477 & 32) != 0) {
                str3 = null;
            }
            str.getClass();
            String str10 = str;
            rvb rvbVar = new rvb(str7, str10, num2, str4, str5, str3, num3, d, num4, str8, null, false, false, false, str9, mp4.q);
            num = n0aVar.o;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            int i3 = n0aVar.s;
            arrayList.add(new r3j(rvbVar, iIntValue * i3, i3, n0aVar.k));
            b = b2;
        }
        return arrayList;
        List list2 = (List) objM0;
        ArrayList arrayList2 = new ArrayList(rl2.t0(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList2.add(((n0a) it.next()).b);
        }
        b3eVar.v = list2;
        b3eVar.y = 2;
        Serializable serializableK = this.d.k(arrayList2, b3eVar);
        if (serializableK != jc3Var) {
            objM0 = serializableK;
            list = list2;
            map = (Map) objM0;
            arrayList = new ArrayList(rl2.t0(list, 10));
            while (r0.hasNext()) {
                String str11 = n0aVar.b;
                str = n0aVar.f;
                rb9Var = (rb9) map.get(str11);
                String str12 = n0aVar.b;
                Integer num5 = n0aVar.g;
                Integer num6 = n0aVar.o;
                Double d2 = n0aVar.p;
                Integer num7 = n0aVar.c;
                String str13 = n0aVar.d;
                String str14 = n0aVar.q;
                str12.getClass();
                str.getClass();
                if (rb9Var != null) {
                    str2 = str;
                } else {
                    str2 = str;
                }
                byte b3 = b;
                if (rb9Var != null) {
                    str4 = rb9Var.m;
                    str5 = rb9Var.n;
                    str3 = rb9Var.i;
                } else {
                    str3 = null;
                    str4 = null;
                    str5 = null;
                }
                if ((65477 & 2) == 0) {
                    str = str2;
                }
                if ((65477 & 32) != 0) {
                    str3 = null;
                }
                str.getClass();
                String str15 = str;
                rvb rvbVar2 = new rvb(str12, str15, num5, str4, str5, str3, num6, d2, num7, str13, null, false, false, false, str14, mp4.q);
                num = n0aVar.o;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                int i4 = n0aVar.s;
                arrayList.add(new r3j(rvbVar2, iIntValue * i4, i4, n0aVar.k));
                b = b3;
            }
            return arrayList;
        }
        return jc3Var;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x009e  */
    /* JADX WARN: Code duplicated, block: B:31:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:32:0x00da  */
    /* JADX WARN: Code duplicated, block: B:35:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:36:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:45:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:47:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:48:0x0104  */
    /* JADX WARN: Code duplicated, block: B:51:0x010e  */
    /* JADX WARN: Code duplicated, block: B:54:0x0113  */
    /* JADX WARN: Code duplicated, block: B:55:0x0116  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Serializable n(la3 la3Var) {
        c3e c3eVar;
        List list;
        Map map;
        ArrayList arrayList;
        Iterator it;
        String str;
        rb9 rb9Var;
        Integer num;
        boolean z;
        boolean zJ0;
        Integer num2;
        boolean z2;
        boolean z3;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        if (la3Var instanceof c3e) {
            c3eVar = (c3e) la3Var;
            int i = c3eVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                c3eVar.y = i - Integer.MIN_VALUE;
            } else {
                c3eVar = new c3e(this, la3Var);
            }
        } else {
            c3eVar = new c3e(this, la3Var);
        }
        Object objM0 = c3eVar.w;
        int i2 = c3eVar.y;
        int i3 = 2;
        ja3 ja3Var = null;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(objM0);
            c3eVar.y = 1;
            objM0 = leg.M0(c3eVar, new pse(i3, ja3Var, (byte) 8), this.l.a, true, false);
            if (objM0 != jc3Var) {
            }
            return jc3Var;
        }
        if (i2 == 1) {
            d26.N(objM0);
        } else {
            if (i2 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            list = c3eVar.v;
            d26.N(objM0);
        }
        map = (Map) objM0;
        arrayList = new ArrayList(rl2.t0(list, 10));
        it = list.iterator();
        while (it.hasNext()) {
            fse fseVar = (fse) it.next();
            cze czeVar = fseVar.a;
            str = czeVar.g;
            rb9Var = (rb9) map.get(czeVar.b);
            String str7 = czeVar.b;
            Integer num3 = czeVar.i;
            Integer num4 = czeVar.A;
            Double d = czeVar.B;
            Integer num5 = czeVar.c;
            String str8 = czeVar.d;
            num = czeVar.r;
            int i4 = i3;
            z = czeVar.o;
            zJ0 = o7g.j0(num, czeVar.E);
            Iterator it2 = it;
            String str9 = czeVar.j;
            Map map2 = map;
            if ((32784 & 1024) != 0) {
                num2 = null;
            } else {
                num2 = num;
            }
            if ((32784 & 4096) != 0) {
                z2 = false;
            } else {
                z2 = z;
            }
            if ((32784 & 8192) != 0) {
                z3 = false;
            } else {
                z3 = zJ0;
            }
            str7.getClass();
            str.getClass();
            if (rb9Var != null || (str2 = rb9Var.g) == null) {
                str2 = str;
            }
            if (rb9Var != null) {
                str3 = rb9Var.m;
                str4 = rb9Var.n;
                str5 = rb9Var.i;
            } else {
                str3 = null;
                str4 = null;
                str5 = null;
            }
            if ((65477 & 2) == 0) {
                str = str2;
            }
            if ((65477 & 32) != 0) {
                str6 = null;
            } else {
                str6 = str5;
            }
            str.getClass();
            arrayList.add(new b4j(new rvb(str7, str, num3, str3, str4, str6, num4, d, num5, str8, num2, true, z2, z3, str9, mp4.q), fseVar.b, czeVar.u));
            it = it2;
            i3 = i4;
            map = map2;
        }
        return arrayList;
        List list2 = (List) objM0;
        ArrayList arrayList2 = new ArrayList(rl2.t0(list2, 10));
        Iterator it3 = list2.iterator();
        while (it3.hasNext()) {
            arrayList2.add(((fse) it3.next()).a.b);
        }
        c3eVar.v = list2;
        c3eVar.y = 2;
        Serializable serializableL = this.d.l(arrayList2, c3eVar);
        if (serializableL != jc3Var) {
            objM0 = serializableL;
            list = list2;
            map = (Map) objM0;
            arrayList = new ArrayList(rl2.t0(list, 10));
            it = list.iterator();
            while (it.hasNext()) {
                fse fseVar2 = (fse) it.next();
                cze czeVar2 = fseVar2.a;
                str = czeVar2.g;
                rb9Var = (rb9) map.get(czeVar2.b);
                String str10 = czeVar2.b;
                Integer num6 = czeVar2.i;
                Integer num7 = czeVar2.A;
                Double d2 = czeVar2.B;
                Integer num8 = czeVar2.c;
                String str11 = czeVar2.d;
                num = czeVar2.r;
                int i5 = i3;
                z = czeVar2.o;
                zJ0 = o7g.j0(num, czeVar2.E);
                Iterator it4 = it;
                String str12 = czeVar2.j;
                Map map3 = map;
                if ((32784 & 1024) != 0) {
                    num2 = null;
                } else {
                    num2 = num;
                }
                if ((32784 & 4096) != 0) {
                    z2 = false;
                } else {
                    z2 = z;
                }
                if ((32784 & 8192) != 0) {
                    z3 = false;
                } else {
                    z3 = zJ0;
                }
                str10.getClass();
                str.getClass();
                if (rb9Var != null) {
                    str2 = str;
                } else {
                    str2 = str;
                }
                if (rb9Var != null) {
                    str3 = rb9Var.m;
                    str4 = rb9Var.n;
                    str5 = rb9Var.i;
                } else {
                    str3 = null;
                    str4 = null;
                    str5 = null;
                }
                if ((65477 & 2) == 0) {
                    str = str2;
                }
                if ((65477 & 32) != 0) {
                    str6 = null;
                } else {
                    str6 = str5;
                }
                str.getClass();
                arrayList.add(new b4j(new rvb(str10, str, num6, str3, str4, str6, num7, d2, num8, str11, num2, true, z2, z3, str12, mp4.q), fseVar2.b, czeVar2.u));
                it = it4;
                i3 = i5;
                map = map3;
            }
            return arrayList;
        }
        return jc3Var;
    }

    public final void o(pe6 pe6Var, int i) {
        LinkedHashMap linkedHashMap = this.T;
        u97 u97Var = (u97) linkedHashMap.get(pe6Var);
        ja3 ja3Var = null;
        if (u97Var != null) {
            u97Var.l(null);
        }
        linkedHashMap.put(pe6Var, i53.A(e9e.r(this), null, null, new p12((Object) this, (Object) pe6Var, i, ja3Var, (byte) 11), 3));
    }

    public final void q(pl2 pl2Var, int i) {
        LinkedHashMap linkedHashMap = this.O;
        u97 u97Var = (u97) linkedHashMap.get(pl2Var);
        ja3 ja3Var = null;
        if (u97Var != null) {
            u97Var.l(null);
        }
        linkedHashMap.put(pl2Var, i53.A(e9e.r(this), null, null, new p12((Object) this, (Object) pl2Var, i, ja3Var, (byte) 12), 3));
    }

    public final ArrayList r() {
        Collection collectionD = ((l2) ((p2e) this.J.getValue()).u).d();
        ArrayList arrayList = new ArrayList();
        Iterator it = collectionD.iterator();
        while (it.hasNext()) {
            vl2.x0(arrayList, ((ef6) it.next()).a);
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (hashSet.add(((mui) obj).h)) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object s(pe6 pe6Var, int i, la3 la3Var) {
        e3e e3eVar;
        int i2;
        Integer num;
        Integer num2;
        if (la3Var instanceof e3e) {
            e3eVar = (e3e) la3Var;
            int i3 = e3eVar.y;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                e3eVar.y = i3 - Integer.MIN_VALUE;
            } else {
                e3eVar = new e3e(this, la3Var);
            }
        } else {
            e3eVar = new e3e(this, la3Var);
        }
        Object obj = e3eVar.w;
        int i4 = e3eVar.y;
        mp4 mp4Var = mp4.q;
        byte b = 1;
        ja3 ja3Var = null;
        v2j v2jVar = this.f;
        if (i4 == 0) {
            d26.N(obj);
            wh9 wh9Var = wh9.w;
            String str = this.C;
            wh9 wh9Var2 = this.z;
            if (wh9Var2 == wh9Var && str != null && (num = this.D) != null && (num2 = this.E) != null) {
                int iIntValue = num.intValue();
                int iIntValue2 = num2.intValue();
                v2jVar.getClass();
                w1j w1jVar = v2jVar.c;
                w1jVar.getClass();
                return jn4.D(w1jVar.a, new String[]{"watch_history", "shows", "media_cache", "episodes"}, new ou4(str, iIntValue, iIntValue2, i, (ja3) null, (byte) 5));
            }
            if (this.B == null && str == null) {
                String str2 = this.y;
                if (str2 == null || wh9Var2 == null) {
                    int iOrdinal = pe6Var.ordinal();
                    if (iOrdinal == 0) {
                        return jn4.D(v2jVar.c.a, new String[]{"watch_history", "movies", "shows", "media_cache", "episodes"}, new v1j(i, ja3Var, (byte) 0));
                    }
                    if (iOrdinal == 1) {
                        return v2jVar.r(i, "movie");
                    }
                    if (iOrdinal == 2) {
                        return v2jVar.r(i, "episode");
                    }
                    if (iOrdinal == 3) {
                        return jn4.D(v2jVar.c.a, new String[]{"watch_history", "movies", "shows", "media_cache", "episodes"}, new v1j(i, ja3Var, b));
                    }
                    if (iOrdinal == 4) {
                        return v2jVar.t(i, "movie");
                    }
                    if (iOrdinal == 5) {
                        return v2jVar.t(i, "episode");
                    }
                    qp3.c();
                    return null;
                }
                int iOrdinal2 = wh9Var2.ordinal();
                if (iOrdinal2 == 0) {
                    v2jVar.getClass();
                    w1j w1jVar2 = v2jVar.c;
                    w1jVar2.getClass();
                    return jn4.D(w1jVar2.a, new String[]{"watch_history", "movies", "shows", "media_cache"}, new nud(str2, i, ja3Var, (byte) 24));
                }
                if (iOrdinal2 == 1) {
                    v2jVar.getClass();
                    w1j w1jVar3 = v2jVar.c;
                    w1jVar3.getClass();
                    return jn4.D(w1jVar3.a, new String[]{"watch_history", "shows", "media_cache", "episodes"}, new nud(str2, i, ja3Var, (byte) 25));
                }
                if (iOrdinal2 != 3) {
                    return new ba0(mp4Var, (byte) 7);
                }
                v2jVar.getClass();
                w1j w1jVar4 = v2jVar.c;
                w1jVar4.getClass();
                return jn4.D(w1jVar4.a, new String[]{"watch_history", "shows", "media_cache", "episodes"}, new nud(str2, i, ja3Var, (byte) 23));
            }
            e3eVar.v = i;
            e3eVar.y = 1;
            Serializable serializableA = A(e3eVar);
            Serializable serializable = jc3.q;
            if (serializableA == serializable) {
                return serializable;
            }
            obj = serializableA;
            i2 = i;
        } else {
            if (i4 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = e3eVar.v;
            d26.N(obj);
        }
        k3b k3bVar = (k3b) obj;
        if (k3bVar == null) {
            return new ba0(mp4Var, (byte) 7);
        }
        String str3 = (String) k3bVar.q;
        int iIntValue3 = ((Number) k3bVar.t).intValue();
        v2jVar.getClass();
        str3.getClass();
        w1j w1jVar5 = v2jVar.c;
        w1jVar5.getClass();
        return jn4.D(w1jVar5.a, new String[]{"watch_history", "shows", "media_cache", "episodes"}, new du4(str3, iIntValue3, i2, ja3Var, (byte) 24));
    }

    public final void t() {
        n5g n5gVar;
        Object value;
        deb debVar;
        do {
            n5gVar = this.J;
            value = n5gVar.getValue();
            debVar = deb.v;
        } while (!n5gVar.i(value, p2e.a((p2e) value, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, 0, false, null, null, false, false, null, false, null, null, false, debVar, debVar, null, -1, 9215)));
    }

    public final void u() {
        n5g n5gVar;
        Object value;
        do {
            n5gVar = this.J;
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, p2e.a((p2e) value, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, 0, false, null, null, false, false, null, false, ue6.q, e5d.q, false, null, null, null, -1, 15519)));
    }

    public final void v(String str) {
        n5g n5gVar;
        Object value;
        do {
            n5gVar = this.J;
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, p2e.a((p2e) value, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, str, false, null, null, null, null, null, null, null, null, null, false, null, 0, false, null, null, false, false, null, false, null, null, false, null, null, null, -524289, 16383)));
        D();
    }

    public final void w(ArrayList arrayList, Map map, Map map2) {
        n5g n5gVar;
        Object value;
        do {
            n5gVar = this.J;
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, p2e.a((p2e) value, false, false, null, null, null, null, null, ayc.h0(arrayList), null, null, null, null, ayc.l0(map2), null, null, null, false, ayc.l0(map), null, false, null, null, null, null, null, null, null, null, null, false, null, 0, false, null, null, false, false, null, false, null, null, false, null, null, null, -270593, 16383)));
        D();
    }

    public final void x() {
        p2e p2eVar = (p2e) this.J.getValue();
        zi8 zi8Var = new zi8();
        mx6<b4j> mx6Var = p2eVar.d;
        mx6<r3j> mx6Var2 = p2eVar.e;
        Iterator<E> it = mx6Var.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            b4j b4jVar = (b4j) it.next();
            String str = b4jVar.c;
            if (str != null) {
                gu3 gu3Var = gu3.a;
                String str2 = gu3.s(str) ? null : str;
                if (str2 != null) {
                    zi8Var.put(dbb.J(b4jVar.a), str2);
                }
            }
        }
        for (r3j r3jVar : mx6Var2) {
            String str3 = r3jVar.d;
            if (str3 != null) {
                gu3 gu3Var2 = gu3.a;
                if (gu3.s(str3)) {
                    str3 = null;
                }
                if (str3 != null) {
                    zi8Var.put(dbb.J(r3jVar.a), str3);
                }
            }
        }
        zi8 zi8VarB = zi8Var.b();
        zi8 zi8Var2 = new zi8();
        for (b4j b4jVar2 : mx6Var) {
            zi8Var2.put(dbb.J(b4jVar2.a), Integer.valueOf(b4jVar2.b));
        }
        for (r3j r3jVar2 : mx6Var2) {
            zi8Var2.put(dbb.J(r3jVar2.a), Integer.valueOf(r3jVar2.c));
        }
        zi8 zi8VarB2 = zi8Var2.b();
        ArrayList arrayList = new ArrayList(rl2.t0(mx6Var, 10));
        Iterator<E> it2 = mx6Var.iterator();
        while (it2.hasNext()) {
            arrayList.add(((b4j) it2.next()).a);
        }
        ArrayList arrayList2 = new ArrayList(rl2.t0(mx6Var2, 10));
        Iterator<E> it3 = mx6Var2.iterator();
        while (it3.hasNext()) {
            arrayList2.add(((r3j) it3.next()).a);
        }
        w(ql2.f1(arrayList, arrayList2), zi8VarB, zi8VarB2);
    }

    public final void y() {
        p2e p2eVar = (p2e) this.J.getValue();
        w(ql2.f1(p2eVar.f, p2eVar.g), this.N, np4.q);
    }

    public final iqh z(mui muiVar) {
        Object next;
        String str;
        fxh fxhVar;
        Integer num;
        String strValueOf;
        l1i l1iVar;
        yyh yyhVar;
        String str2;
        yyh yyhVar2;
        Integer numValueOf;
        Integer numValueOf2;
        String str3;
        Iterator<E> it = ((p2e) this.J.getValue()).v.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!e77.i(((ne6) next).a, muiVar.h));
        ne6 ne6Var = (ne6) next;
        String str4 = muiVar.h;
        ixh ixhVar = muiVar.f;
        if (ne6Var == null || (str = ne6Var.d) == null) {
            str = muiVar.d;
        }
        String str5 = str;
        String str6 = ((ne6Var == null || (strValueOf = ne6Var.e) == null) && (!muiVar.g() ? !(ixhVar == null || (fxhVar = ixhVar.d) == null || (num = fxhVar.a) == null || (strValueOf = String.valueOf(num.intValue())) == null) : !((l1iVar = muiVar.e) == null || (yyhVar = l1iVar.c) == null || (strValueOf = String.valueOf(yyhVar.a)) == null))) ? "0" : strValueOf;
        if (ne6Var == null || (strValueOf = ne6Var.i) == null) {
            hai haiVar = muiVar.g;
            if (haiVar == null || (yyhVar2 = haiVar.c) == null) {
                str2 = null;
            } else {
                String strValueOf2 = String.valueOf(yyhVar2.a);
                str2 = strValueOf2;
            }
        } else {
            str2 = strValueOf2;
        }
        if (ne6Var == null || (numValueOf = ne6Var.m) == null) {
            numValueOf = ixhVar != null ? Integer.valueOf(ixhVar.a) : null;
        }
        if (ne6Var == null || (numValueOf2 = ne6Var.n) == null) {
            numValueOf2 = ixhVar != null ? Integer.valueOf(ixhVar.b) : null;
        }
        if (ne6Var == null || (str3 = ne6Var.b) == null) {
            str3 = muiVar.b;
        }
        return new iqh(numValueOf, numValueOf2, str4, str5, str6, str2, str3);
    }
}
