package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class d28 extends pzi {
    public final ArrayList A;
    public p4g B;
    public p4g C;
    public iji D;
    public final wv0 b;
    public final g38 c;
    public final w6j d;
    public final qwf e;
    public final ph9 f;
    public final er4 g;
    public final gw0 h;
    public final cd9 i;
    public final hhi j;
    public final m62 k;
    public final fx4 l;
    public final bch m;
    public final cpe n;
    public final String o;
    public final String p;
    public final String q;
    public String r;
    public final n5g s;
    public final oyc t;
    public boolean u;
    public final LinkedHashMap v;
    public final LinkedHashMap w;
    public p4g x;
    public p4g y;
    public final LinkedHashSet z;

    /* JADX WARN: Code duplicated, block: B:11:0x005f  */
    public d28(wv0 wv0Var, sz7 sz7Var, g38 g38Var, w6j w6jVar, qwf qwfVar, ph9 ph9Var, er4 er4Var, zj zjVar, gw0 gw0Var, rpf rpfVar, cd9 cd9Var, hhi hhiVar, m62 m62Var, fx4 fx4Var, bch bchVar, jw7 jw7Var, cpe cpeVar) {
        String strP;
        Object value;
        this.b = wv0Var;
        this.c = g38Var;
        this.d = w6jVar;
        this.e = qwfVar;
        this.f = ph9Var;
        this.g = er4Var;
        this.h = gw0Var;
        this.i = cd9Var;
        this.j = hhiVar;
        this.k = m62Var;
        this.l = fx4Var;
        this.m = bchVar;
        this.n = cpeVar;
        String str = sz7Var.a;
        this.o = str;
        String str2 = sz7Var.b;
        this.p = str2;
        String str3 = sz7Var.c;
        this.q = str3;
        ja3 ja3Var = null;
        if (str != null) {
            strP = null;
        } else if (str3 != null && !xcg.X0(str3) && str2 != null) {
            strP = lra.p(str3, "/", str2);
        } else if (str2 != null) {
            strP = str2;
        } else {
            strP = null;
        }
        this.r = strP;
        deb debVar = deb.v;
        z68 z68Var = z68.q;
        v2 v2VarW = ayc.W(z68Var);
        vdb vdbVar = vdb.v;
        vdbVar.getClass();
        n5g n5gVarA = o5g.a(new d18(null, null, debVar, null, null, v2VarW, vdbVar, debVar, debVar, 0, 0, 0, 0, 0, z68Var, debVar, false, c18.q, b18.q, ayc.h0(wj7.t(true)), false, true, false, false, null, 1, true, null, false, false, false, null, debVar, debVar, debVar, false, debVar, false, null, false, null, null, null, false, false, false, 0, 0, false, false, null, wv0.u, true, true, false, false, false, false, false, true, true, true, false, 500, false, new h38(false, false, false, false, dvf.t), null));
        this.s = n5gVarA;
        oyc oycVarS = rn3.s(n5gVarA);
        this.t = oycVarS;
        this.v = new LinkedHashMap();
        this.w = new LinkedHashMap();
        ual.Q(new kh5(g38Var.p, new o18(this, ja3Var, (byte) 4), (byte) 2), e9e.r(this));
        ual.Q(new kh5(g38Var.r, new o18(this, ja3Var, (byte) 2), (byte) 2), e9e.r(this));
        ual.Q(new kh5(zjVar.b, new k18(this, ja3Var, (byte) 2), (byte) 2), e9e.r(this));
        ual.Q(new kh5(new c83(new ba0(wv0Var, (byte) 7), rpfVar.p, new p18(3, ja3Var, (byte) 0), (byte) 1), new o18(this, ja3Var, (byte) 1), (byte) 2), e9e.r(this));
        String str4 = str == null ? str2 : null;
        if (str != null || str4 != null) {
            ual.Q(new kh5(new k81(jw7Var.b, str, str4, (byte) 2), new o18(this, ja3Var, (byte) 0), (byte) 2), e9e.r(this));
        }
        byte b = 8;
        if (str2 != null && str == null) {
            i53.A(e9e.r(this), null, null, new k18(this, ja3Var, (byte) 3), 3);
            ual.Q(new kh5(leg.a0(new k81(cpeVar.g, this, str2, (byte) 3)), new o18(this, ja3Var, (byte) 7), (byte) 2), e9e.r(this));
            ual.Q(new kh5(new my0(cpeVar.i, str2, b), new r18(this, ja3Var, (byte) 1), (byte) 2), e9e.r(this));
        }
        ual.Q(new kh5(leg.a0(di5.b(leg.a0(new f9(oycVarS, (byte) 2)), new yq(ja3Var, (Object) this, (byte) 5))), new o18(this, ja3Var, b), (byte) 2), e9e.r(this));
        ual.Q(new kh5(qwfVar.b, new o18(this, ja3Var, (byte) 3), (byte) 2), e9e.r(this));
        ual.Q(new kh5(qwfVar.c, new k18(this, ja3Var, (byte) 1), (byte) 2), e9e.r(this));
        ual.Q(new kh5(new g87((rg5[]) ql2.y1(bn1.O(ph9Var.a, ph9Var.b, ph9Var.e, ph9Var.f, ph9Var.g, ph9Var.h)).toArray(new rg5[0]), (byte) 1), new r18(this, ja3Var, (byte) 0), (byte) 2), e9e.r(this));
        String str5 = this.r;
        if (str != null) {
            i53.A(e9e.r(this), null, null, new k18(this, ja3Var, (byte) 0), 3);
        } else if (str5 != null) {
            i53.A(e9e.r(this), null, null, new j18(this, str5, ja3Var, (byte) 1), 3);
        } else {
            do {
                value = n5gVarA.getValue();
            } while (!n5gVarA.i(value, d18.a((d18) value, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, false, null, null, null, false, false, false, false, null, 0, false, "Invalid list parameters", false, false, false, null, null, null, null, false, null, false, null, false, null, null, null, false, false, false, 0, 0, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -136314881, -1, 7)));
        }
        this.l.b(e9e.r(this), null);
        this.z = new LinkedHashSet();
        this.A = new ArrayList();
    }

    public static String A(b18 b18Var) {
        int iOrdinal = b18Var.ordinal();
        if (iOrdinal == 0) {
            return "asc";
        }
        if (iOrdinal == 1) {
            return "desc";
        }
        qp3.c();
        return null;
    }

    public static String B(z68 z68Var) {
        int iOrdinal = z68Var.ordinal();
        if (iOrdinal == 0) {
            return "movie,show,season,episode,person";
        }
        if (iOrdinal == 1) {
            return "movie";
        }
        if (iOrdinal == 2 || iOrdinal == 3) {
            return "show";
        }
        if (iOrdinal == 4) {
            return "season";
        }
        if (iOrdinal == 5) {
            return "episode";
        }
        qp3.c();
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static c18 C(String str) {
        int iHashCode = str.hashCode();
        c18 c18Var = c18.q;
        switch (iHashCode) {
            case -2023617739:
                if (str.equals("popularity")) {
                    return c18.z;
                }
                return c18Var;
            case -1541986416:
                if (str.equals("my_rating")) {
                    return c18.x;
                }
                return c18Var;
            case -921832806:
                if (str.equals("percentage")) {
                    return c18.u;
                }
                return c18Var;
            case -551298755:
                if (str.equals("released")) {
                    return c18.v;
                }
                return c18Var;
            case 3492908:
                str.equals("rank");
                return c18Var;
            case 92659968:
                if (str.equals("added")) {
                    return c18.w;
                }
                return c18Var;
            case 110371416:
                if (str.equals("title")) {
                    return c18.t;
                }
                return c18Var;
            case 112397001:
                if (str.equals("votes")) {
                    return c18.A;
                }
                return c18Var;
            case 1125964206:
                if (str.equals("watched")) {
                    return c18.B;
                }
                return c18Var;
            case 1550962648:
                if (str.equals("runtime")) {
                    return c18.y;
                }
                return c18Var;
            case 1883491145:
                if (str.equals("collected")) {
                    return c18.C;
                }
                return c18Var;
            default:
                return c18Var;
        }
    }

    public static String z(c18 c18Var) {
        switch (c18Var.ordinal()) {
            case 0:
                return "rank";
            case 1:
                return "title";
            case 2:
                return "percentage";
            case 3:
                return "released";
            case 4:
                return "added";
            case 5:
                return "my_rating";
            case 6:
                return "runtime";
            case 7:
                return "popularity";
            case 8:
                return "votes";
            case 9:
                return "watched";
            case 10:
                return "collected";
            default:
                qp3.c();
                return null;
        }
    }

    public final void D() {
        e28 e28Var;
        String str;
        d18 d18Var = (d18) this.s.getValue();
        if (!d18Var.X || (e28Var = d18Var.a) == null || (str = e28Var.b) == null) {
            return;
        }
        i53.A(e9e.r(this), null, null, new ii(d18Var, this, str, e28Var, null, (byte) 8), 3);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0032  */
    public final void E() {
        String str;
        String str2;
        String str3;
        d18 d18Var = (d18) this.s.getValue();
        e28 e28Var = d18Var.a;
        if (e28Var == null || d18Var.T || (str = e28Var.b) == null) {
            return;
        }
        if (e28Var.i) {
            str2 = "me";
        } else {
            if (!e28Var.j) {
                str2 = this.q;
                if (str2 == null) {
                    str2 = e28Var.k;
                    if (str2 != null || xcg.X0(str2)) {
                        str3 = null;
                    }
                } else {
                    if (xcg.X0(str2)) {
                        str2 = null;
                    }
                    if (str2 == null) {
                        str2 = e28Var.k;
                        if (str2 != null) {
                        }
                        str3 = null;
                    }
                }
                if (d18Var.S && str3 == null) {
                    return;
                }
                i53.A(e9e.r(this), null, null, new lg0(this, d18Var, str, str3, e28Var, null, (byte) 6), 3);
            }
            str2 = "";
        }
        str3 = str2;
        if (d18Var.S) {
        }
        i53.A(e9e.r(this), null, null, new lg0(this, d18Var, str, str3, e28Var, null, (byte) 6), 3);
    }

    public final void F() {
        String str;
        e28 e28Var = ((d18) this.s.getValue()).a;
        if (e28Var == null || (str = e28Var.a) == null) {
            return;
        }
        boolean z = e28Var.y;
        boolean z2 = !z;
        if (!z) {
            this.m.d(g85.I);
        }
        i53.A(e9e.r(this), null, null, new sj2((pzi) this, (Object) str, z2, (ja3) null, (byte) 4), 3);
    }

    public final void G(v9g v9gVar) {
        i53.A(e9e.r(this), null, null, new lb1((Object) v9gVar, (Object) this, !((d18) this.s.getValue()).p.contains(v9gVar), (ja3) null, (byte) 4), 3);
    }

    public final void H(gt5 gt5Var) {
        n5g n5gVar;
        Object value;
        d18 d18Var;
        do {
            n5gVar = this.s;
            value = n5gVar.getValue();
            d18Var = (d18) value;
        } while (!n5gVar.i(value, d18.a(d18Var, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, false, null, null, null, false, false, false, false, null, 0, false, null, false, false, false, null, null, null, null, false, null, false, null, false, null, null, null, false, false, false, 0, 0, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, (h38) gt5Var.j(d18Var.n0), null, -1, -1, 5)));
    }

    /* JADX WARN: Code duplicated, block: B:149:0x02fc A[PHI: r12
      0x02fc: PHI (r12v10 int) = (r12v9 int), (r12v12 int) binds: [B:148:0x02fa, B:145:0x02ef] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:157:0x0316  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r75v0, types: [d28] */
    /* JADX WARN: Type inference failed for: r9v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v8, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v9, types: [java.util.List] */
    public final void I() {
        n5g n5gVar;
        Object value;
        d18 d18VarA;
        List list;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        List listN;
        int i6;
        z68 z68Var;
        List list2;
        z68 z68Var2;
        LinkedHashMap linkedHashMap;
        ?? arrayList;
        d18 d18Var;
        z68 z68Var3;
        mx6 mx6Var;
        mx6 mx6Var2;
        n58 n58Var;
        g18 g18Var;
        do {
            n5gVar = this.s;
            value = n5gVar.getValue();
            d18VarA = (d18) value;
            mx6 mx6Var3 = d18VarA.b;
            b18 b18Var = d18VarA.s;
            c18 c18Var = d18VarA.r;
            z68 z68Var4 = d18VarA.o;
            if (mx6Var3 != null) {
                e28 e28Var = d18VarA.a;
                boolean z = e28Var != null && e28Var.i;
                ph9 ph9Var = this.f;
                LinkedHashMap linkedHashMapW = jk8.W((Map) ph9Var.r.q.getValue(), (Map) ph9Var.s.q.getValue());
                boolean z2 = d18VarA.u;
                er4 er4Var = this.g;
                er4Var.getClass();
                List<pz7> listL = er4.l(mx6Var3, z68Var4, c18Var, b18Var, z, z2, linkedHashMapW);
                z68 z68Var5 = z68.q;
                LinkedHashMap linkedHashMap2 = this.v;
                if (z || (g18Var = (g18) linkedHashMap2.get(z68Var5)) == null || (list = g18Var.a) == null) {
                    list = mx6Var3;
                }
                if (list.isEmpty()) {
                    i = 0;
                } else {
                    Iterator it = list.iterator();
                    i = 0;
                    while (it.hasNext()) {
                        mx6 mx6Var4 = mx6Var3;
                        z68 z68Var6 = z68Var4;
                        if (((pz7) it.next()).b == wh9.t && (i = i + 1) < 0) {
                            bn1.a0();
                            throw null;
                        }
                        z68Var4 = z68Var6;
                        mx6Var3 = mx6Var4;
                    }
                }
                mx6 mx6Var5 = mx6Var3;
                z68 z68Var7 = z68Var4;
                if (list.isEmpty()) {
                    i2 = 0;
                } else {
                    Iterator it2 = list.iterator();
                    int i7 = 0;
                    while (it2.hasNext()) {
                        Iterator it3 = it2;
                        pz7 pz7Var = (pz7) it2.next();
                        int i8 = i7;
                        c18 c18Var2 = c18Var;
                        if (pz7Var.b != wh9.u || pz7Var.c) {
                            i7 = i8;
                        } else {
                            i7 = i8 + 1;
                            if (i7 < 0) {
                                bn1.a0();
                                throw null;
                            }
                        }
                        it2 = it3;
                        c18Var = c18Var2;
                    }
                    i2 = i7;
                }
                c18 c18Var3 = c18Var;
                if (list.isEmpty()) {
                    i3 = 0;
                } else {
                    Iterator it4 = list.iterator();
                    int i9 = 0;
                    while (it4.hasNext()) {
                        if (((pz7) it4.next()).c && (i9 = i9 + 1) < 0) {
                            bn1.a0();
                            throw null;
                        }
                    }
                    i3 = i9;
                }
                if (list.isEmpty()) {
                    i4 = 0;
                } else {
                    Iterator it5 = list.iterator();
                    int i10 = 0;
                    while (it5.hasNext()) {
                        Iterator it6 = it5;
                        if (((pz7) it5.next()).b == wh9.v && (i10 = i10 + 1) < 0) {
                            bn1.a0();
                            throw null;
                        }
                        it5 = it6;
                    }
                    i4 = i10;
                }
                if (list.isEmpty()) {
                    i5 = 0;
                } else {
                    Iterator it7 = list.iterator();
                    int i11 = 0;
                    while (it7.hasNext()) {
                        if (((pz7) it7.next()).b == wh9.w && (i11 = i11 + 1) < 0) {
                            bn1.a0();
                            throw null;
                        }
                    }
                    i5 = i11;
                }
                z68 z68Var8 = z68.v;
                if (z || linkedHashMap2.get(z68Var5) != null) {
                    pw7 pw7VarW = bn1.w();
                    pw7VarW.add(z68Var5);
                    if (i > 0) {
                        pw7VarW.add(z68.t);
                    }
                    if (i2 > 0) {
                        pw7VarW.add(z68.u);
                    }
                    if (i3 > 0) {
                        pw7VarW.add(z68Var8);
                    }
                    if (i4 > 0) {
                        pw7VarW.add(z68.w);
                    }
                    if (i5 > 0) {
                        pw7VarW.add(z68.x);
                    }
                    listN = bn1.n(pw7VarW);
                } else {
                    listN = d18VarA.f;
                }
                if (z) {
                    int iQ = kk8.Q(rl2.t0(listN, 10));
                    if (iQ < 16) {
                        iQ = 16;
                    }
                    linkedHashMap = new LinkedHashMap(iQ);
                    for (Object obj : listN) {
                        List list3 = listN;
                        z68 z68Var9 = (z68) obj;
                        z68 z68Var10 = z68Var5;
                        boolean z3 = d18VarA.u;
                        er4Var.getClass();
                        mx6 mx6Var6 = mx6Var5;
                        c18 c18Var4 = c18Var3;
                        linkedHashMap.put(obj, ayc.h0(e(er4.l(mx6Var6, z68Var9, c18Var4, b18Var, true, z3, linkedHashMapW), d18VarA)));
                        z68Var7 = z68Var7;
                        i5 = i5;
                        listN = list3;
                        er4Var = er4Var;
                        z68Var5 = z68Var10;
                        mx6Var5 = mx6Var6;
                        c18Var3 = c18Var4;
                    }
                    z68 z68Var11 = z68Var7;
                    i6 = i5;
                    z68Var = z68Var11;
                    list2 = listN;
                    z68Var2 = z68Var5;
                } else {
                    i6 = i5;
                    z68Var = z68Var7;
                    list2 = listN;
                    z68Var2 = z68Var5;
                    LinkedHashMap linkedHashMap3 = new LinkedHashMap(kk8.Q(linkedHashMap2.size()));
                    for (Map.Entry entry : linkedHashMap2.entrySet()) {
                        Object key = entry.getKey();
                        z68 z68Var12 = (z68) entry.getKey();
                        g18 g18Var2 = (g18) entry.getValue();
                        if (z68Var12 == z68Var8) {
                            List list4 = g18Var2.a;
                            arrayList = new ArrayList();
                            for (Object obj2 : list4) {
                                if (((pz7) obj2).c) {
                                    arrayList.add(obj2);
                                }
                            }
                        } else {
                            arrayList = g18Var2.a;
                        }
                        linkedHashMap3.put(key, ayc.h0(e(arrayList, d18VarA)));
                    }
                    linkedHashMap = linkedHashMap3;
                }
                mx6 mx6VarH0 = ayc.h0(listL);
                mx6 mx6VarH1 = ayc.h0(e(listL, d18VarA));
                mx6 mx6VarH2 = ayc.h0(list2);
                z68 z68Var13 = list2.contains(z68Var) ? z68Var : null;
                if (z68Var13 == null) {
                    z68Var13 = z68Var2;
                }
                tdb tdbVarL0 = ayc.l0(linkedHashMap);
                if (d18VarA.n()) {
                    Map map = (Map) ph9Var.a.q.getValue();
                    Map map2 = (Map) ph9Var.b.q.getValue();
                    map.getClass();
                    map2.getClass();
                    int i12 = 0;
                    int i13 = 0;
                    boolean z4 = false;
                    int i14 = 0;
                    int iIntValue = 0;
                    boolean z5 = false;
                    for (pz7 pz7Var2 : listL) {
                        d18 d18Var2 = d18VarA;
                        wh9 wh9Var = pz7Var2.b;
                        String str = pz7Var2.a;
                        z68 z68Var14 = z68Var13;
                        int iOrdinal = wh9Var.ordinal();
                        mx6 mx6Var7 = mx6VarH0;
                        jsh jshVar = jsh.v;
                        mx6 mx6Var8 = mx6VarH1;
                        if (iOrdinal == 0) {
                            i12++;
                            if (map.get(str) == jshVar) {
                                i14++;
                            } else {
                                i13++;
                                Integer num = pz7Var2.m;
                                if (num == null) {
                                    z4 = true;
                                } else {
                                    if (num.intValue() <= 0) {
                                        num = null;
                                    }
                                    if (num != null) {
                                        iIntValue = num.intValue() + iIntValue;
                                    } else {
                                        z4 = true;
                                    }
                                }
                            }
                        } else if (iOrdinal == 1) {
                            i12++;
                            if (map2.get(str) != jshVar) {
                                z5 = true;
                            } else {
                                i14++;
                            }
                        }
                        d18VarA = d18Var2;
                        mx6VarH0 = mx6Var7;
                        z68Var13 = z68Var14;
                        mx6VarH1 = mx6Var8;
                    }
                    d18Var = d18VarA;
                    z68Var3 = z68Var13;
                    mx6Var = mx6VarH0;
                    mx6Var2 = mx6VarH1;
                    if (i12 != 0) {
                        boolean z6 = i13 > 0 && !z4;
                        Integer numValueOf = Integer.valueOf(iIntValue);
                        if (!z6) {
                            numValueOf = null;
                        }
                        n58Var = new n58(i14, i12, numValueOf, z6 && z5);
                    }
                    d18VarA = d18.a(d18Var, null, null, null, mx6Var, mx6Var2, mx6VarH2, tdbVarL0, null, null, i, i2, i3, i4, i6, z68Var3, null, false, null, null, null, false, false, false, false, null, 0, false, null, false, false, false, n58Var, null, null, null, false, null, false, null, false, null, null, null, false, false, false, 0, 0, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, 2147451271, -1, 7);
                } else {
                    d18Var = d18VarA;
                    z68Var3 = z68Var13;
                    mx6Var = mx6VarH0;
                    mx6Var2 = mx6VarH1;
                }
                n58Var = null;
                d18VarA = d18.a(d18Var, null, null, null, mx6Var, mx6Var2, mx6VarH2, tdbVarL0, null, null, i, i2, i3, i4, i6, z68Var3, null, false, null, null, null, false, false, false, false, null, 0, false, null, false, false, false, n58Var, null, null, null, false, null, false, null, false, null, null, null, false, false, false, 0, 0, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, 2147451271, -1, 7);
            }
        } while (!n5gVar.i(value, d18VarA));
    }

    public final List e(List list, d18 d18Var) {
        Object obj;
        jsh jshVar;
        boolean zContains;
        boolean zContains2;
        deb debVar = d18Var.p;
        if (debVar.isEmpty()) {
            return list;
        }
        ph9 ph9Var = this.f;
        tdb tdbVar = (tdb) ph9Var.a.q.getValue();
        tdb tdbVar2 = (tdb) ph9Var.b.q.getValue();
        deb debVar2 = (deb) ph9Var.e.q.getValue();
        deb debVar3 = (deb) ph9Var.f.q.getValue();
        deb debVar4 = (deb) ph9Var.g.q.getValue();
        deb debVar5 = (deb) ph9Var.h.q.getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            pz7 pz7Var = (pz7) obj2;
            wh9 wh9Var = pz7Var.b;
            boolean z = false;
            boolean zI = true;
            if (wh9Var == wh9.v || wh9Var == wh9.w) {
                String strH = wj7.H(pz7Var);
                ArrayList arrayList2 = (ArrayList) ze0.M0(new jsh[]{d18Var.G.contains(strH) ? jsh.v : null, d18Var.H.contains(strH) ? jsh.u : null, d18Var.I.contains(strH) ? jsh.t : null});
                if (arrayList2.isEmpty()) {
                    z = true;
                    break;
                }
                int size = arrayList2.size();
                int i = 0;
                do {
                    if (i >= size) {
                        z = true;
                        break;
                    }
                    obj = arrayList2.get(i);
                    i++;
                } while (!q6e.I(debVar, (jsh) obj, false, false));
                zI = z;
            } else {
                if (wh9Var == wh9.t) {
                    z = true;
                } else if (wh9Var == wh9.u) {
                }
                String str = pz7Var.a;
                if (z) {
                    jshVar = (jsh) tdbVar.get(str);
                    zContains = debVar2.contains(str);
                    zContains2 = debVar4.contains(str);
                } else {
                    jshVar = (jsh) tdbVar2.get(str);
                    zContains = debVar3.contains(str);
                    zContains2 = debVar5.contains(str);
                }
                zI = true ^ q6e.I(debVar, jshVar, zContains, zContains2);
            }
            if (zI) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }

    public final void f() {
        n5g n5gVar;
        Object value;
        d18 d18Var;
        iji ijiVar = this.D;
        this.D = null;
        do {
            n5gVar = this.s;
            value = n5gVar.getValue();
            d18Var = (d18) value;
        } while (!n5gVar.i(value, ijiVar == null ? d18.a(d18Var, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, false, null, null, null, false, false, false, false, null, 0, false, null, false, false, false, null, null, null, null, false, null, false, null, false, null, null, null, false, false, false, 0, 0, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -536870913, -1, 7) : d18.a(d18Var, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, (z68) ijiVar.q, null, false, (c18) ijiVar.t, (b18) ijiVar.u, null, false, false, false, false, null, 0, false, null, false, false, false, null, null, null, null, false, null, false, null, false, null, null, null, false, false, false, 0, 0, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -537280513, -1, 7)));
        I();
    }

    public final void g() {
        String str = this.o;
        if (str != null) {
            ArrayList arrayListX = x();
            if (arrayListX.isEmpty()) {
                return;
            }
            i53.A(e9e.r(this), null, null, new i18(this, arrayListX, str, (ja3) null), 3);
        }
    }

    public final void h() {
        if (((d18) this.s.getValue()).n0.d) {
            H(new rw7((byte) 6));
            return;
        }
        p4g p4gVar = this.y;
        if (p4gVar != null) {
            p4gVar.l(null);
        }
        H(new rw7((byte) 5));
    }

    public final void i() {
        n5g n5gVar = this.s;
        d18 d18Var = (d18) n5gVar.getValue();
        z68 z68Var = d18Var.o;
        b18 b18Var = d18Var.s;
        c18 c18Var = d18Var.r;
        b18 b18Var2 = b18.q;
        c18 c18Var2 = c18.q;
        z68 z68Var2 = z68.q;
        boolean z = (z68Var == z68Var2 && c18Var == c18Var2 && b18Var == b18Var2) ? false : true;
        this.D = z ? new iji(z68Var, c18Var, b18Var) : null;
        while (true) {
            Object value = n5gVar.getValue();
            b18 b18Var3 = b18Var2;
            d18 d18Var2 = (d18) value;
            c18 c18Var3 = c18Var2;
            z68 z68Var3 = z68Var2;
            if (n5gVar.i(value, d18.a(d18Var2, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, z68Var3, null, false, c18Var3, b18Var3, null, false, false, false, false, null, 0, false, null, false, true, false, null, null, null, null, false, z ? deb.v : d18Var2.K, false, null, false, null, null, null, false, false, false, 0, 0, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -805715969, -17, 7))) {
                break;
            }
            z68Var2 = z68Var3;
            c18Var2 = c18Var3;
            b18Var2 = b18Var3;
        }
        if (z) {
            I();
        }
    }

    public final void j() {
        String strK = ((d18) this.s.getValue()).k();
        if (strK == null) {
            return;
        }
        p4g p4gVar = this.y;
        ja3 ja3Var = null;
        if (p4gVar != null) {
            p4gVar.l(null);
        }
        H(new rw7((byte) 8));
        this.y = i53.A(e9e.r(this), null, null, new j18(this, strK, ja3Var, (byte) 0), 3);
    }

    public final void k(String str) {
        d18 d18Var = (d18) this.s.getValue();
        z68 z68Var = d18Var.o;
        g18 g18Var = (g18) this.v.get(z68Var);
        if (g18Var == null || d18Var.x || !g18Var.c) {
            return;
        }
        i53.A(e9e.r(this), null, null, new ha(this, str, g18Var, z68Var, d18Var, null, (byte) 11), 3);
    }

    public final void l(String str, boolean z) {
        p4g p4gVar = this.C;
        if (p4gVar != null) {
            p4gVar.l(null);
        }
        this.C = i53.A(e9e.r(this), null, null, new l18(z, this, str, (ja3) null), 3);
    }

    public final void m(z68 z68Var) {
        d28 d28Var = this;
        String str = d28Var.r;
        if (str == null) {
            return;
        }
        n5g n5gVar = d28Var.s;
        if (((d18) n5gVar.getValue()).Y != null) {
            return;
        }
        LinkedHashMap linkedHashMap = d28Var.w;
        u97 u97Var = (u97) linkedHashMap.get(z68Var);
        ja3 ja3Var = null;
        if (u97Var != null) {
            u97Var.l(null);
        }
        while (true) {
            Object value = n5gVar.getValue();
            d18 d18Var = (d18) value;
            if (n5gVar.i(value, d18.a(d18Var, null, null, null, null, null, null, null, d18Var.h.d(z68Var), d18Var.i.l(z68Var), 0, 0, 0, 0, 0, null, null, false, null, null, null, false, false, false, false, null, 0, false, null, false, false, false, null, null, null, null, false, null, false, null, false, null, null, null, false, false, false, 0, 0, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -385, -1, 7))) {
                linkedHashMap.put(z68Var, i53.A(e9e.r(d28Var), null, null, new it7(d28Var, str, z68Var, ja3Var, (byte) 5), 3));
                return;
            }
            d28Var = this;
        }
    }

    public final void n(z68 z68Var) {
        Object value;
        d18 d18Var;
        mx6 mx6VarH0;
        ArrayList arrayList;
        g18 g18Var = (g18) this.v.get(z68Var);
        if (g18Var != null) {
            List<pz7> list = g18Var.a;
            n5g n5gVar = this.s;
            if (((d18) n5gVar.getValue()).o == z68Var) {
                do {
                    value = n5gVar.getValue();
                    d18Var = (d18) value;
                    mx6VarH0 = ayc.h0(list);
                    arrayList = new ArrayList(rl2.t0(list, 10));
                    for (pz7 pz7Var : list) {
                        arrayList.add(new k3b(pz7Var.b, pz7Var.a));
                    }
                } while (!n5gVar.i(value, d18.a(d18Var, null, mx6VarH0, ayc.m0(arrayList), null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, false, null, null, null, false, false, false, false, null, g18Var.b, g18Var.c, null, false, false, false, null, null, null, null, false, null, false, null, false, null, null, null, false, false, false, 0, 0, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -100663303, -1, 7)));
            }
        }
        I();
    }

    public final void o(int i, int i2) {
        n5g n5gVar;
        Object value;
        d18 d18VarA;
        do {
            n5gVar = this.s;
            value = n5gVar.getValue();
            d18VarA = (d18) value;
            mx6 mx6Var = d18VarA.d;
            if (mx6Var != null) {
                ArrayList arrayList = new ArrayList(mx6Var);
                if (i >= 0 && i < arrayList.size() && i2 >= 0 && i2 < arrayList.size()) {
                    arrayList.add(i2, (pz7) arrayList.remove(i));
                    d18VarA = d18.a(d18VarA, null, null, null, ayc.h0(arrayList), null, null, null, null, null, 0, 0, 0, 0, 0, null, null, false, null, null, null, false, false, false, false, null, 0, false, null, false, false, false, null, null, null, null, false, null, false, null, false, null, null, null, false, false, false, 0, 0, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -9, -1, 7);
                }
            }
        } while (!n5gVar.i(value, d18VarA));
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0045  */
    public final void p(String str) {
        String str2;
        Object next;
        String str3 = this.o;
        if (str3 == null || e77.i(str, str3)) {
            return;
        }
        ArrayList arrayListX = x();
        if (arrayListX.isEmpty()) {
            return;
        }
        mx6 mx6Var = ((d18) this.s.getValue()).M;
        if (mx6Var != null) {
            Iterator<E> it = mx6Var.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!e77.i(((za8) next).b, str));
            za8 za8Var = (za8) next;
            if (za8Var != null) {
                str2 = za8Var.e;
            } else {
                str2 = null;
            }
        } else {
            str2 = null;
        }
        i53.A(e9e.r(this), null, null, new ha(this, str3, str, arrayListX, str2, null, (byte) 13), 3);
    }

    public final void q(gz7 gz7Var) {
        Object value;
        Object value2;
        Object value3;
        Object value4;
        Object value5;
        d18 d18Var;
        ArrayList arrayList;
        Object value6;
        d18 d18Var2;
        String strH;
        boolean zContains;
        deb debVar;
        Object value7;
        Object value8;
        Object value9;
        Object value10;
        Object value11;
        Object value12;
        Object value13;
        d18 d18Var3;
        Object value14;
        Object value15;
        Object value16;
        d18 d18Var4;
        b18 b18Var;
        z68 z68Var;
        gz7Var.getClass();
        boolean z = gz7Var instanceof oy7;
        n5g n5gVar = this.s;
        if (z) {
            z68 z68Var2 = ((d18) n5gVar.getValue()).o;
            z68 z68Var3 = ((oy7) gz7Var).a;
            if (z68Var2 != z68Var3) {
                while (true) {
                    Object value17 = n5gVar.getValue();
                    z68Var = z68Var3;
                    if (n5gVar.i(value17, d18.a((d18) value17, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, z68Var, null, false, null, null, null, false, false, false, false, null, 0, false, null, false, false, false, null, null, null, null, false, deb.v, false, null, false, null, null, null, false, false, false, 0, 0, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -16385, -17, 7))) {
                        break;
                    } else {
                        z68Var3 = z68Var;
                    }
                }
                if (this.r == null) {
                    I();
                    return;
                } else if (this.v.get(z68Var) != null) {
                    n(z68Var);
                    return;
                } else {
                    m(z68Var);
                    return;
                }
            }
            return;
        }
        if (gz7Var instanceof hy7) {
            if (this.r != null) {
                m(((hy7) gz7Var).a);
                return;
            }
            return;
        }
        if (gz7Var instanceof ny7) {
            c18 c18Var = ((d18) n5gVar.getValue()).r;
            c18 c18Var2 = ((ny7) gz7Var).a;
            if (c18Var != c18Var2) {
                while (true) {
                    Object value18 = n5gVar.getValue();
                    c18 c18Var3 = c18Var2;
                    if (n5gVar.i(value18, d18.a((d18) value18, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, false, c18Var3, null, null, false, false, false, false, null, 0, false, null, false, false, false, null, null, null, null, false, null, false, null, false, null, null, null, false, false, false, 0, 0, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -131073, -1, 7))) {
                        break;
                    } else {
                        c18Var2 = c18Var3;
                    }
                }
                if (this.r != null) {
                    u();
                    return;
                } else {
                    I();
                    return;
                }
            }
            return;
        }
        if (e77.i(gz7Var, dz7.a)) {
            do {
                value16 = n5gVar.getValue();
                d18Var4 = (d18) value16;
                b18 b18Var2 = d18Var4.s;
                b18Var = b18.q;
                if (b18Var2 == b18Var) {
                    b18Var = b18.t;
                }
            } while (!n5gVar.i(value16, d18.a(d18Var4, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, false, null, b18Var, null, false, false, false, false, null, 0, false, null, false, false, false, null, null, null, null, false, null, false, null, false, null, null, null, false, false, false, 0, 0, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -262145, -1, 7)));
            if (this.r != null) {
                u();
                return;
            } else {
                I();
                return;
            }
        }
        if (gz7Var instanceof cy7) {
            r(((cy7) gz7Var).a);
            return;
        }
        byte b = 1;
        ja3 ja3Var = null;
        if (e77.i(gz7Var, ey7.a)) {
            String str = this.r;
            if (str != null) {
                do {
                    value15 = n5gVar.getValue();
                } while (!n5gVar.i(value15, d18.a((d18) value15, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, false, null, null, null, false, false, true, false, null, 0, false, null, false, false, false, null, null, null, null, false, null, false, null, false, null, null, null, false, false, false, 0, 0, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -4194305, -1, 7)));
                l(str, true);
                return;
            } else {
                if (this.o != null) {
                    do {
                        value14 = n5gVar.getValue();
                    } while (!n5gVar.i(value14, d18.a((d18) value14, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, false, null, null, null, false, false, true, false, null, 0, false, null, false, false, false, null, null, null, null, false, null, false, null, false, null, null, null, false, false, false, 0, 0, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -4194305, -1, 7)));
                    i53.A(e9e.r(this), null, null, new k18(this, ja3Var, (byte) 5), 3);
                    return;
                }
                return;
            }
        }
        if (e77.i(gz7Var, xx7.a)) {
            String str2 = this.r;
            if (str2 != null) {
                k(str2);
                return;
            }
            return;
        }
        if (e77.i(gz7Var, xy7.a)) {
            do {
                value13 = n5gVar.getValue();
                d18Var3 = (d18) value13;
            } while (!n5gVar.i(value13, d18.a(d18Var3, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, false, null, null, null, false, false, false, false, null, 0, false, null, !d18Var3.C, false, false, null, null, null, null, false, null, false, null, false, null, null, null, false, false, false, 0, 0, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -268435457, -1, 7)));
            return;
        }
        if (gz7Var instanceof vy7) {
            pz7 pz7Var = ((vy7) gz7Var).a;
            wh9 wh9Var = pz7Var.b;
            wh9 wh9Var2 = wh9.t;
            ph9 ph9Var = this.f;
            jsh jshVar = (jsh) (wh9Var == wh9Var2 ? (tdb) ph9Var.a.getValue() : (tdb) ph9Var.b.getValue()).get(pz7Var.a);
            if (jshVar == null) {
                jshVar = jsh.q;
            }
            snc sncVarV = ck7.V(pz7Var, jshVar);
            do {
                value12 = n5gVar.getValue();
            } while (!n5gVar.i(value12, d18.a((d18) value12, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, false, null, null, null, false, false, false, false, null, 0, false, null, false, false, false, null, null, null, null, false, null, false, null, false, null, null, sncVarV, false, false, false, 0, 0, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -1, -1025, 7)));
            return;
        }
        if (e77.i(gz7Var, mx7.a)) {
            do {
                value11 = n5gVar.getValue();
            } while (!n5gVar.i(value11, d18.a((d18) value11, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, false, null, null, null, false, false, false, false, null, 0, false, null, false, false, false, null, null, null, null, false, null, false, null, false, null, null, null, false, false, false, 0, 0, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -1, -1025, 7)));
            return;
        }
        if (gz7Var instanceof wy7) {
            do {
                value10 = n5gVar.getValue();
            } while (!n5gVar.i(value10, d18.a((d18) value10, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, false, null, null, null, false, false, false, false, null, 0, false, null, false, false, false, null, null, null, null, false, null, false, null, false, null, ((wy7) gz7Var).a, null, false, false, false, 0, 0, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -1, -513, 7)));
            return;
        }
        if (e77.i(gz7Var, nx7.a)) {
            do {
                value9 = n5gVar.getValue();
            } while (!n5gVar.i(value9, d18.a((d18) value9, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, false, null, null, null, false, false, false, false, null, 0, false, null, false, false, false, null, null, null, null, false, null, false, null, false, null, null, null, false, false, false, 0, 0, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -1, -513, 7)));
            return;
        }
        if (e77.i(gz7Var, fx7.a)) {
            pz7 pz7Var2 = ((d18) n5gVar.getValue()).P;
            if (pz7Var2 != null) {
                v(pz7Var2);
                return;
            }
            return;
        }
        if (e77.i(gz7Var, py7.a)) {
            return;
        }
        if (e77.i(gz7Var, ay7.a)) {
            s();
            return;
        }
        if (e77.i(gz7Var, ix7.a)) {
            h();
            return;
        }
        if (e77.i(gz7Var, gy7.a)) {
            j();
            return;
        }
        if (e77.i(gz7Var, bz7.a)) {
            E();
            return;
        }
        if (e77.i(gz7Var, zy7.a)) {
            D();
            return;
        }
        if (e77.i(gz7Var, ox7.a)) {
            i();
            return;
        }
        if (gz7Var instanceof yx7) {
            yx7 yx7Var = (yx7) gz7Var;
            o(yx7Var.a, yx7Var.b);
            return;
        }
        if (e77.i(gz7Var, ky7.a)) {
            w();
            return;
        }
        if (e77.i(gz7Var, yw7.a)) {
            f();
            return;
        }
        if (e77.i(gz7Var, px7.a)) {
            do {
                value8 = n5gVar.getValue();
            } while (!n5gVar.i(value8, d18.a((d18) value8, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, false, null, null, null, false, false, false, false, null, 0, false, null, false, false, false, null, null, null, null, true, deb.v, false, null, false, null, null, null, false, false, false, 0, 0, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -268435457, -25, 7)));
            return;
        }
        if (e77.i(gz7Var, qx7.a)) {
            do {
                value7 = n5gVar.getValue();
            } while (!n5gVar.i(value7, d18.a((d18) value7, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, false, null, null, null, false, false, false, false, null, 0, false, null, false, false, false, null, null, null, null, false, deb.v, false, null, false, null, null, null, false, false, false, 0, 0, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -1, -121, 7)));
            return;
        }
        if (gz7Var instanceof az7) {
            do {
                value6 = n5gVar.getValue();
                d18Var2 = (d18) value6;
                strH = wj7.H(((az7) gz7Var).a);
                zContains = d18Var2.K.contains(strH);
                debVar = d18Var2.K;
            } while (!n5gVar.i(value6, d18.a(d18Var2, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, false, null, null, null, false, false, false, false, null, 0, false, null, false, false, false, null, null, null, null, false, zContains ? debVar.l(strH) : debVar.d(strH), false, null, false, null, null, null, false, false, false, 0, 0, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -1, -17, 7)));
            return;
        }
        if (e77.i(gz7Var, ly7.a)) {
            do {
                value5 = n5gVar.getValue();
                d18Var = (d18) value5;
                Iterable iterable = d18Var.e;
                if (iterable == null) {
                    iterable = mp4.q;
                }
                arrayList = new ArrayList(rl2.t0(iterable, 10));
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(wj7.H((pz7) it.next()));
                }
            } while (!n5gVar.i(value5, d18.a(d18Var, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, false, null, null, null, false, false, false, false, null, 0, false, null, false, false, false, null, null, null, null, false, d18Var.K.f(arrayList), false, null, false, null, null, null, false, false, false, 0, 0, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -1, -17, 7)));
            return;
        }
        if (gz7Var instanceof ez7) {
            G(((ez7) gz7Var).a);
            return;
        }
        if (e77.i(gz7Var, cz7.a)) {
            F();
            return;
        }
        if (e77.i(gz7Var, bx7.a)) {
            i53.A(e9e.r(this), null, null, new k18(this, ja3Var, (byte) 4), 3);
            return;
        }
        if (gz7Var instanceof my7) {
            i53.A(e9e.r(this), null, null, new z18(this, gz7Var, ja3Var, (byte) 0), 3);
            return;
        }
        if (e77.i(gz7Var, qy7.a)) {
            if (((d18) n5gVar.getValue()).K.isEmpty()) {
                return;
            }
            do {
                value4 = n5gVar.getValue();
            } while (!n5gVar.i(value4, d18.a((d18) value4, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, false, null, null, null, false, false, false, false, null, 0, false, null, false, false, false, null, null, null, null, false, null, true, null, false, null, null, null, false, false, false, 0, 0, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -1, -33, 7)));
            return;
        }
        if (e77.i(gz7Var, hx7.a)) {
            do {
                value3 = n5gVar.getValue();
            } while (!n5gVar.i(value3, d18.a((d18) value3, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, false, null, null, null, false, false, false, false, null, 0, false, null, false, false, false, null, null, null, null, false, null, false, null, false, null, null, null, false, false, false, 0, 0, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -1, -33, 7)));
            return;
        }
        if (e77.i(gz7Var, cx7.a)) {
            g();
            return;
        }
        if (e77.i(gz7Var, uy7.a)) {
            y();
            return;
        }
        if (e77.i(gz7Var, lx7.a)) {
            do {
                value2 = n5gVar.getValue();
            } while (!n5gVar.i(value2, d18.a((d18) value2, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, false, null, null, null, false, false, false, false, null, 0, false, null, false, false, false, null, null, null, null, false, null, false, null, false, null, null, null, false, false, false, 0, 0, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -1, -65, 7)));
            return;
        }
        if (gz7Var instanceof zx7) {
            p(((zx7) gz7Var).a);
            return;
        }
        if (e77.i(gz7Var, ax7.a)) {
            do {
                value = n5gVar.getValue();
            } while (!n5gVar.i(value, d18.a((d18) value, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, false, null, null, null, false, false, false, false, null, 0, false, null, false, false, false, null, null, null, null, false, null, false, null, false, null, null, null, false, false, false, 0, 0, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -1, -257, 7)));
            return;
        }
        if (gz7Var instanceof by7) {
            i53.A(e9e.r(this), null, null, new z18(this, gz7Var, ja3Var, b), 3);
            return;
        }
        boolean zI = e77.i(gz7Var, kx7.a);
        fx4 fx4Var = this.l;
        if (zI) {
            fx4Var.g();
            return;
        }
        if (gz7Var instanceof yy7) {
            fx4Var.v(((yy7) gz7Var).a);
            return;
        }
        if (e77.i(gz7Var, vx7.a)) {
            fx4Var.i();
            return;
        }
        if (e77.i(gz7Var, dx7.a)) {
            fx4Var.c();
            return;
        }
        if (e77.i(gz7Var, ex7.a)) {
            fx4Var.d();
            return;
        }
        if (gz7Var instanceof dy7) {
            dy7 dy7Var = (dy7) gz7Var;
            fx4Var.p(dy7Var.b, dy7Var.a);
            return;
        }
        if (gz7Var instanceof fy7) {
            fx4Var.q(((fy7) gz7Var).a);
            return;
        }
        if (gz7Var instanceof sy7) {
            fx4Var.t(((sy7) gz7Var).a);
            return;
        }
        if (e77.i(gz7Var, ux7.a)) {
            fx4Var.k();
            return;
        }
        if (gz7Var instanceof jy7) {
            jy7 jy7Var = (jy7) gz7Var;
            fx4Var.s(jy7Var.a, jy7Var.b);
            return;
        }
        if (gz7Var instanceof gx7) {
            fx4Var.f(((gx7) gz7Var).a);
            return;
        }
        if (gz7Var instanceof ty7) {
            fx4Var.u(((ty7) gz7Var).a);
            return;
        }
        if (e77.i(gz7Var, jx7.a)) {
            fx4Var.h();
            return;
        }
        if (gz7Var instanceof iy7) {
            iy7 iy7Var = (iy7) gz7Var;
            fx4Var.r(iy7Var.a, iy7Var.b);
            return;
        }
        if (gz7Var instanceof wx7) {
            fx4Var.m(((wx7) gz7Var).a);
            return;
        }
        if (gz7Var instanceof ry7) {
            fx4Var.l(((ry7) gz7Var).a);
            return;
        }
        boolean zI2 = e77.i(gz7Var, tx7.a);
        m62 m62Var = this.k;
        if (zI2) {
            m62Var.a(o52.a, e9e.r(this));
            return;
        }
        if (gz7Var instanceof fz7) {
            m62Var.a(new t52(((fz7) gz7Var).a), e9e.r(this));
            return;
        }
        if (e77.i(gz7Var, zw7.a)) {
            m62Var.a(s52.a, e9e.r(this));
            return;
        }
        if (e77.i(gz7Var, ww7.a)) {
            m62Var.a(k52.a, e9e.r(this));
            return;
        }
        if (e77.i(gz7Var, sx7.a)) {
            m62Var.a(p52.a, e9e.r(this));
            return;
        }
        if (e77.i(gz7Var, rx7.a)) {
            m62Var.a(n52.a, e9e.r(this));
        } else if (e77.i(gz7Var, xw7.a)) {
            m62Var.a(l52.a, e9e.r(this));
        } else {
            qp3.c();
        }
    }

    public final void r(pz7 pz7Var) {
        wh9 wh9Var = pz7Var.b;
        if (this.r == null) {
            String str = pz7Var.a;
            if (wh9Var == wh9.t || wh9Var == wh9.u) {
                if (this.z.add(wh9Var + ":" + str)) {
                    this.A.add(new l58(wh9Var, pz7Var.p, str));
                    p4g p4gVar = this.B;
                    if (p4gVar == null || !p4gVar.c()) {
                        this.B = i53.A(e9e.r(this), null, null, new k62(this, null, (byte) 5), 3);
                    }
                }
            }
        }
    }

    public final void s() {
        n5g n5gVar = this.s;
        if (((d18) n5gVar.getValue()).k() != null) {
            H(new rw7((byte) 7));
            if (((d18) n5gVar.getValue()).n0.d) {
                return;
            }
            j();
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0082 A[LOOP:0: B:32:0x0082->B:34:0x011c, LOOP_START, PHI: r1
      0x0082: PHI (r1v7 java.lang.String) = (r1v6 java.lang.String), (r1v10 java.lang.String) binds: [B:31:0x0080, B:34:0x011c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:34:0x011c A[LOOP:0: B:32:0x0082->B:34:0x011c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:36:0x0120 A[EDGE_INSN: B:36:0x0120->B:35:0x0120 BREAK  A[LOOP:0: B:32:0x0082->B:34:0x011c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object t(la3 la3Var) {
        a28 a28Var;
        String str;
        bm5 bm5Var;
        String str2;
        n5g n5gVar;
        Object value;
        String str3;
        if (la3Var instanceof a28) {
            a28Var = (a28) la3Var;
            int i = a28Var.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                a28Var.z = i - Integer.MIN_VALUE;
            } else {
                a28Var = new a28(this, la3Var);
            }
        } else {
            a28Var = new a28(this, la3Var);
        }
        Object objM0 = a28Var.x;
        int i2 = a28Var.z;
        g38 g38Var = this.c;
        ja3 ja3Var = null;
        woi woiVar = woi.a;
        byte b = 1;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(objM0);
            str = this.p;
            if (str != null) {
                a28Var.v = str;
                a28Var.z = 1;
                am5 am5Var = g38Var.g;
                objM0 = leg.M0(a28Var, new iw1((byte) 7, ja3Var, (Object) str, (Object) am5Var), am5Var.a, true, false);
                if (objM0 != jc3Var) {
                }
                return jc3Var;
            }
            return woiVar;
        }
        if (i2 == 1) {
            str = a28Var.v;
            d26.N(objM0);
        } else {
            if (i2 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            bm5Var = a28Var.w;
            d26.N(objM0);
        }
        str2 = bm5Var.l;
        if (str2 != null) {
            while (true) {
                n5gVar = this.s;
                value = n5gVar.getValue();
                str3 = str2;
                if (!n5gVar.i(value, d18.a((d18) value, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, false, null, null, null, false, false, false, false, null, 0, false, null, false, false, false, null, null, null, null, false, null, false, null, false, null, null, null, false, false, false, 0, 0, false, false, str3, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -1, -262145, 7))) {
                    break;
                }
                str2 = str3;
            }
        }
        return woiVar;
        bm5 bm5Var2 = (bm5) objM0;
        if (bm5Var2 != null) {
            a28Var.v = null;
            a28Var.w = bm5Var2;
            a28Var.z = 2;
            Object objM1 = leg.M0(a28Var, new pu4(str, ja3Var, b), g38Var.g.a, false, true);
            if (objM1 != jc3Var) {
                objM1 = woiVar;
            }
            if (objM1 != jc3Var) {
                objM1 = woiVar;
            }
            if (objM1 != jc3Var) {
                bm5Var = bm5Var2;
                str2 = bm5Var.l;
                if (str2 != null) {
                    while (true) {
                        n5gVar = this.s;
                        value = n5gVar.getValue();
                        str3 = str2;
                        if (!n5gVar.i(value, d18.a((d18) value, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, false, null, null, null, false, false, false, false, null, 0, false, null, false, false, false, null, null, null, null, false, null, false, null, false, null, null, null, false, false, false, 0, 0, false, false, str3, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -1, -262145, 7))) {
                            break;
                            break;
                        }
                        str2 = str3;
                    }
                }
            }
            return jc3Var;
        }
        return woiVar;
    }

    public final void u() {
        n5g n5gVar;
        Object value;
        deb debVar;
        LinkedHashMap linkedHashMap = this.w;
        Iterator it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            ((u97) it.next()).l(null);
        }
        linkedHashMap.clear();
        this.v.clear();
        do {
            n5gVar = this.s;
            value = n5gVar.getValue();
            debVar = deb.v;
        } while (!n5gVar.i(value, d18.a((d18) value, null, null, null, null, null, null, null, debVar, debVar, 0, 0, 0, 0, 0, null, null, false, null, null, null, false, false, false, false, null, 0, false, null, false, false, false, null, null, null, null, false, null, false, null, false, null, null, null, false, false, false, 0, 0, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -385, -1, 7)));
        I();
        m(((d18) n5gVar.getValue()).o);
    }

    public final void v(pz7 pz7Var) {
        Object value;
        ja3 ja3Var = null;
        String str = this.o;
        if (str != null) {
            i53.A(e9e.r(this), null, null, new b28(this, str, pz7Var, ja3Var, (byte) 0), 3);
            return;
        }
        String str2 = this.p;
        if (str2 != null) {
            n5g n5gVar = this.s;
            coe coeVar = ((d18) n5gVar.getValue()).o0;
            if (coeVar != null && coeVar.b) {
                i53.A(e9e.r(this), null, null, new b28(this, str2, pz7Var, ja3Var, (byte) 1), 3);
            } else {
                do {
                    value = n5gVar.getValue();
                } while (!n5gVar.i(value, d18.a((d18) value, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, false, null, null, null, false, false, false, false, null, 0, false, null, false, false, false, null, null, null, null, false, null, false, null, false, null, null, null, false, false, false, 0, 0, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -1, -513, 7)));
            }
        }
    }

    public final void w() {
        mx6 mx6Var;
        String str = this.o;
        if (str == null || (mx6Var = ((d18) this.s.getValue()).d) == null) {
            return;
        }
        i53.A(e9e.r(this), null, null, new it7(this, str, mx6Var, null, (byte) 6), 3);
    }

    public final ArrayList x() {
        d18 d18Var = (d18) this.s.getValue();
        Iterable iterable = d18Var.b;
        if (iterable == null) {
            iterable = mp4.q;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (d18Var.K.contains(wj7.H((pz7) obj))) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final void y() {
        if (((d18) this.s.getValue()).K.isEmpty()) {
            return;
        }
        i53.A(e9e.r(this), null, null, new k18(this, null, (byte) 6), 3);
    }
}
