package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final class l8a extends pzi {
    public final uqi b;
    public final oua c;
    public final Map d;
    public final zmh e;
    public final nv4 f;
    public final wv0 g;
    public final n5g h;
    public final rp1 i;
    public final t32 j;
    public Map k;
    public List l;
    public p4g m;
    public p4g n;
    public Set o;
    public final LinkedHashSet p;
    public final LinkedHashSet q;
    public final LinkedHashMap r;
    public final q8e s;
    public final oyc t;
    public p4g u;
    public final LinkedHashMap v;

    public l8a(q7a q7aVar, uqi uqiVar, oua ouaVar, Map map, zmh zmhVar, nv4 nv4Var) {
        this.b = uqiVar;
        this.c = ouaVar;
        this.d = map;
        this.e = zmhVar;
        this.f = nv4Var;
        wv0 wv0VarValueOf = wv0.valueOf(q7aVar.a);
        this.g = wv0VarValueOf;
        vdb vdbVar = vdb.v;
        vdbVar.getClass();
        np4 np4Var = np4.q;
        ja3 ja3Var = null;
        n5g n5gVarA = o5g.a(new c8a(np4Var, null, vdbVar, null, null, null, 0, 0));
        this.h = n5gVarA;
        rp1 rp1VarD = rn3.d(-2, 6, null);
        this.i = rp1VarD;
        this.j = nal.F(rp1VarD);
        this.k = np4Var;
        this.l = mp4.q;
        this.o = tp4.q;
        this.p = new LinkedHashSet();
        this.q = new LinkedHashSet();
        this.r = new LinkedHashMap();
        int i = r8e.a;
        byte b = 2;
        this.s = new q8e(2);
        wv0VarValueOf.getClass();
        c83 c83Var = new c83(new kh5(jn4.D(uqiVar.c(wv0VarValueOf).a, new String[]{"unsynced_item"}, new mqi(b, ja3Var, (byte) 0)), new t6a(this, ja3Var, b), (byte) 2), n5gVarA, new ny0(this, ja3Var, (byte) 3), (byte) 1);
        ri2 ri2VarR = e9e.r(this);
        a5g a5gVar = new a5g(5000L);
        vdbVar.getClass();
        this.t = rn3.W(c83Var, ri2VarR, a5gVar, new b8a(wv0VarValueOf, false, dvf.t, vdbVar, null, null, null, null, 0, 0));
        this.v = new LinkedHashMap();
    }

    public final void e(yk0 yk0Var, qh9 qh9Var) {
        i53.A(e9e.r(this), null, null, new l6((Object) this, (Object) yk0Var, (Object) qh9Var, (ja3) null, (byte) 24), 3);
    }

    public final void f() {
        n5g n5gVar;
        Object value;
        c8a c8aVar;
        wib wibVar;
        do {
            n5gVar = this.h;
            value = n5gVar.getValue();
            c8aVar = (c8a) value;
            wibVar = c8aVar.f;
        } while (!n5gVar.i(value, c8a.a(c8aVar, null, null, null, null, null, wibVar != null ? wib.a(wibVar, null, false, null, null, null, null, false, false, null, false, 2031) : null, 0, 0, 223)));
    }

    public final void g() {
        n5g n5gVar;
        Object value;
        p4g p4gVar = this.n;
        if (p4gVar != null) {
            p4gVar.l(null);
        }
        do {
            n5gVar = this.h;
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, c8a.a((c8a) value, null, null, null, null, null, null, 0, 0, 239)));
    }

    public final void h() {
        n5g n5gVar;
        Object value;
        p4g p4gVar = this.u;
        if (p4gVar != null) {
            p4gVar.l(null);
        }
        do {
            n5gVar = this.h;
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, c8a.a((c8a) value, null, null, null, null, null, null, 0, 0, 223)));
    }

    public final ArrayList i() {
        Object next;
        Iterator<E> it = ((b8a) this.t.q.getValue()).c.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((zk0) next).a != un9.u);
        zk0 zk0Var = (zk0) next;
        Iterable iterable = zk0Var != null ? zk0Var.b : null;
        if (iterable == null) {
            iterable = mp4.q;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            yk0 yk0Var = (yk0) obj;
            if (!yk0Var.a() && yk0Var.q == null && !yk0Var.p) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            yk0 yk0Var2 = (yk0) obj2;
            Object obj3 = ((c8a) this.h.getValue()).c.get(yk0Var2.a);
            mfg mfgVar = obj3 instanceof mfg ? (mfg) obj3 : null;
            k3b k3bVar = mfgVar != null ? new k3b(yk0Var2, mfgVar) : null;
            if (k3bVar != null) {
                arrayList2.add(k3bVar);
            }
        }
        return arrayList2;
    }

    public final void j(yk0 yk0Var) {
        w73 w73Var;
        yk0Var.getClass();
        yk0 yk0Var2 = yk0Var;
        String str = yk0Var2.q;
        if (str == null || (w73Var = (w73) this.d.get(this.g)) == null) {
            return;
        }
        while (true) {
            n5g n5gVar = this.h;
            Object value = n5gVar.getValue();
            dvf dvfVar = dvf.t;
            if (n5gVar.i(value, c8a.a((c8a) value, null, null, null, null, new gx4(yk0Var2, dvfVar, null, dvfVar, true, false), null, 0, 0, 239))) {
                break;
            } else {
                yk0Var2 = yk0Var;
            }
        }
        p4g p4gVar = this.n;
        if (p4gVar != null) {
            p4gVar.l(null);
        }
        this.n = i53.A(e9e.r(this), null, null, new lg0(yk0Var, w73Var, (ja3) null, this, str), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object k(gt5 gt5Var, la3 la3Var) {
        g8a g8aVar;
        if (la3Var instanceof g8a) {
            g8aVar = (g8a) la3Var;
            int i = g8aVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                g8aVar.x = i - Integer.MIN_VALUE;
            } else {
                g8aVar = new g8a(this, la3Var);
            }
        } else {
            g8aVar = new g8a(this, la3Var);
        }
        Object objJ = g8aVar.v;
        int i2 = g8aVar.x;
        try {
            if (i2 == 0) {
                d26.N(objJ);
                g8aVar.x = 1;
                objJ = gt5Var.j(g8aVar);
                Object obj = jc3.q;
                if (objJ == obj) {
                    return obj;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objJ);
            }
            return (List) objJ;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            return null;
        }
    }

    public final void l(int i) {
        w73 w73Var;
        Object value;
        n5g n5gVar = this.h;
        gx4 gx4Var = ((c8a) n5gVar.getValue()).e;
        if (gx4Var != null) {
            yk0 yk0Var = gx4Var.a;
            String str = yk0Var.q;
            Integer num = yk0Var.k;
            if (str == null || (w73Var = (w73) this.d.get(this.g)) == null) {
                return;
            }
            do {
                value = n5gVar.getValue();
            } while (!n5gVar.i(value, c8a.a((c8a) value, null, null, null, null, gx4.a(gx4Var, null, Integer.valueOf(i), dvf.t, num != null, false, 3), null, 0, 0, 239)));
            if (num == null) {
                return;
            }
            p4g p4gVar = this.n;
            if (p4gVar != null) {
                p4gVar.l(null);
            }
            this.n = i53.A(e9e.r(this), null, null, new vf2(w73Var, str, i, gx4Var, this, null, (byte) 5), 3);
        }
    }

    public final void m(int i, List list) {
        String str;
        Object value;
        n5g n5gVar = this.h;
        wib wibVar = ((c8a) n5gVar.getValue()).f;
        if (wibVar == null || (str = wibVar.a.q) == null) {
            return;
        }
        do {
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, c8a.a((c8a) value, null, null, null, null, null, wib.a(wibVar, null, false, null, null, Integer.valueOf(i), dvf.t, true, false, ayc.h0(list), false, 2111), 0, 0, 223)));
        p4g p4gVar = this.u;
        if (p4gVar != null) {
            p4gVar.l(null);
        }
        this.u = i53.A(e9e.r(this), null, null, new ps3((Object) this, (Object) str, i, (Object) wibVar, (ja3) null, (byte) 3), 3);
    }

    public final void n(yk0 yk0Var) {
        yk0Var.getClass();
        mx6 mx6Var = yk0Var.o;
        ArrayList arrayList = new ArrayList();
        Iterator<E> it = mx6Var.iterator();
        while (it.hasNext()) {
            oqi oqiVar = (oqi) this.k.get((String) it.next());
            if (oqiVar != null) {
                arrayList.add(oqiVar);
            }
        }
        o(arrayList);
    }

    public final void o(ArrayList arrayList) {
        n5g n5gVar;
        Object value;
        c8a c8aVar;
        Map map;
        ArrayList arrayList2;
        byte b;
        if (arrayList.isEmpty()) {
            return;
        }
        this.l = arrayList;
        do {
            n5gVar = this.h;
            value = n5gVar.getValue();
            c8aVar = (c8a) value;
            map = c8aVar.a;
            arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
            int size = arrayList.size();
            b = 0;
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                arrayList2.add(((oqi) obj).a);
            }
        } while (!n5gVar.i(value, c8a.a(c8aVar, jk8.U(map, ql2.D1(arrayList2)), null, null, null, null, null, 0, 0, 254)));
        i53.A(e9e.r(this), null, null, new h8a(this, arrayList, null, b), 3);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00e5 A[LOOP:0: B:37:0x00df->B:39:0x00e5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object p(List list, la3 la3Var) {
        i8a i8aVar;
        Object value;
        c8a c8aVar;
        Map map;
        LinkedHashMap linkedHashMap;
        ArrayList arrayList;
        Iterator it;
        Set setD1;
        Object value2;
        c8a c8aVar2;
        List<oqi> list2 = list;
        if (la3Var instanceof i8a) {
            i8aVar = (i8a) la3Var;
            int i = i8aVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                i8aVar.y = i - Integer.MIN_VALUE;
            } else {
                i8aVar = new i8a(this, la3Var);
            }
        } else {
            i8aVar = new i8a(this, la3Var);
        }
        Object obj = i8aVar.w;
        int i2 = i8aVar.y;
        ja3 ja3Var = null;
        n5g n5gVar = this.h;
        try {
            if (i2 == 0) {
                d26.N(obj);
                ArrayList arrayList2 = new ArrayList(rl2.t0(list2, 10));
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((oqi) it2.next()).a);
                }
                Set setD2 = ql2.D1(arrayList2);
                do {
                    value = n5gVar.getValue();
                    c8aVar = (c8a) value;
                    map = c8aVar.a;
                    int iQ = kk8.Q(rl2.t0(list2, 10));
                    if (iQ < 16) {
                        iQ = 16;
                    }
                    linkedHashMap = new LinkedHashMap(iQ);
                    for (oqi oqiVar : list2) {
                        linkedHashMap.put(oqiVar.a, Integer.valueOf(oqiVar.m));
                    }
                } while (!n5gVar.i(value, c8a.a(c8aVar, jk8.W(map, linkedHashMap), null, null, null, null, null, 0, 0, 254)));
                i53.A(e9e.r(this), null, null, new nq6((byte) 17, ja3Var, (Object) this, (Object) setD2), 3);
                try {
                    oua ouaVar = this.c;
                    wv0 wv0Var = this.g;
                    i8aVar.v = list2;
                    i8aVar.y = 1;
                    Object objA = ouaVar.a(wv0Var, list2, i8aVar);
                    jc3 jc3Var = jc3.q;
                    if (objA == jc3Var) {
                        return jc3Var;
                    }
                } catch (Exception unused) {
                    arrayList = new ArrayList(rl2.t0(list2, 10));
                    it = list2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((oqi) it.next()).a);
                    }
                    setD1 = ql2.D1(arrayList);
                    do {
                        value2 = n5gVar.getValue();
                        c8aVar2 = (c8a) value2;
                    } while (!n5gVar.i(value2, c8a.a(c8aVar2, jk8.U(c8aVar2.a, setD1), null, null, null, null, null, 0, 0, 254)));
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                List list3 = i8aVar.v;
                try {
                    d26.N(obj);
                } catch (Exception unused2) {
                    list2 = list3;
                    arrayList = new ArrayList(rl2.t0(list2, 10));
                    it = list2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((oqi) it.next()).a);
                    }
                    setD1 = ql2.D1(arrayList);
                    do {
                        value2 = n5gVar.getValue();
                        c8aVar2 = (c8a) value2;
                    } while (!n5gVar.i(value2, c8a.a(c8aVar2, jk8.U(c8aVar2.a, setD1), null, null, null, null, null, 0, 0, 254)));
                }
            }
            return woi.a;
        } catch (CancellationException e) {
            throw e;
        }
    }

    public final void q(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            oqi oqiVar = (oqi) this.k.get((String) it.next());
            if (oqiVar != null) {
                arrayList.add(oqiVar);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        i53.A(e9e.r(this), null, null, new h8a(this, arrayList, null, (byte) 1), 3);
    }

    public final void r(String str) {
        Object value;
        Object value2;
        c8a c8aVar;
        ll8 ll8Var;
        str.getClass();
        n5g n5gVar = this.h;
        ll8 ll8Var2 = ((c8a) n5gVar.getValue()).d;
        if (ll8Var2 != null) {
            p4g p4gVar = this.m;
            ja3 ja3Var = null;
            if (p4gVar != null) {
                p4gVar.l(null);
            }
            do {
                value = n5gVar.getValue();
            } while (!n5gVar.i(value, c8a.a((c8a) value, null, null, null, ll8.a(ll8Var2, str, null, true, false, 5), null, null, 0, 0, 247)));
            if (!xcg.X0(str)) {
                this.m = i53.A(e9e.r(this), null, null, new it7(this, str, ll8Var2, ja3Var, (byte) 22), 3);
                return;
            }
            do {
                value2 = n5gVar.getValue();
                c8aVar = (c8a) value2;
                ll8Var = c8aVar.d;
            } while (!n5gVar.i(value2, c8a.a(c8aVar, null, null, null, ll8Var != null ? ll8.a(ll8Var, null, dvf.t, false, false, 19) : null, null, null, 0, 0, 247)));
        }
    }

    /* JADX WARN: Code duplicated, block: B:114:0x0281 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:0x029c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x0263  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:80:0x0275  */
    /* JADX WARN: Code duplicated, block: B:83:0x0283  */
    /* JADX WARN: Code duplicated, block: B:86:0x0299 A[LOOP:0: B:78:0x026f->B:86:0x0299, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:88:0x029e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:85:0x0289 -> B:94:0x02f4). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:92:0x02d2 -> B:93:0x02e6). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.io.Serializable s(defpackage.la3 r25, java.lang.String r26, boolean r27, boolean r28) {
        /*
            Method dump skipped, instruction units count: 853
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l8a.s(la3, java.lang.String, boolean, boolean):java.io.Serializable");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object t(int i, int i2, la3 la3Var, String str) {
        k8a k8aVar;
        if (la3Var instanceof k8a) {
            k8aVar = (k8a) la3Var;
            int i3 = k8aVar.y;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                k8aVar.y = i3 - Integer.MIN_VALUE;
            } else {
                k8aVar = new k8a(this, la3Var);
            }
        } else {
            k8aVar = new k8a(this, la3Var);
        }
        Object objW = k8aVar.w;
        int i4 = k8aVar.y;
        LinkedHashMap linkedHashMap = this.v;
        try {
            if (i4 == 0) {
                d26.N(objW);
                List list = (List) linkedHashMap.get(new Integer(i));
                if (list != null) {
                    return list;
                }
                w73 w73Var = (w73) this.d.get(this.g);
                if (w73Var != null) {
                    Integer num = new Integer(i2);
                    k8aVar.v = i;
                    k8aVar.y = 1;
                    objW = w73Var.w(i, k8aVar, num, str);
                    jc3 jc3Var = jc3.q;
                    if (objW == jc3Var) {
                        return jc3Var;
                    }
                }
                return null;
            }
            if (i4 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = k8aVar.v;
            d26.N(objW);
            linkedHashMap.put(new Integer(i), (List) objW);
            return (List) objW;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
        }
    }

    public final void u(int i, List list) {
        n5g n5gVar;
        Object value;
        c8a c8aVarA;
        do {
            n5gVar = this.h;
            value = n5gVar.getValue();
            c8aVarA = (c8a) value;
            wib wibVar = c8aVarA.f;
            if (wibVar != null) {
                ArrayList arrayListA1 = ql2.A1(wibVar.b);
                arrayListA1.set(i, uv4.a((uv4) arrayListA1.get(i), null, ayc.h0(list), !list.isEmpty(), 0, null, 115));
                c8aVarA = c8a.a(c8aVarA, null, null, null, null, null, wib.a(wibVar, ayc.h0(arrayListA1), false, null, null, null, null, false, false, null, false, 2029), 0, 0, 223);
            }
        } while (!n5gVar.i(value, c8aVarA));
    }

    public final void v(List list) {
        n5g n5gVar;
        Object value;
        c8a c8aVar;
        LinkedHashMap linkedHashMap;
        Object value2;
        c8a c8aVar2;
        Object value3;
        c8a c8aVar3;
        Object value4;
        c8a c8aVar4;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((yk0) obj).g == un9.u) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(rl2.t0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList2.add(((yk0) it.next()).a);
        }
        this.o = ql2.D1(arrayList2);
        do {
            n5gVar = this.h;
            value = n5gVar.getValue();
            c8aVar = (c8a) value;
            Map map = c8aVar.c;
            linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : ((l2) map).a()) {
                if (this.o.contains((String) entry.getKey())) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
        } while (!n5gVar.i(value, c8a.a(c8aVar, null, null, ayc.l0(linkedHashMap), null, null, null, 0, 0, 251)));
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            int i3 = i + 1;
            ja3 ja3Var = null;
            if (i < 0) {
                bn1.b0();
                throw null;
            }
            yk0 yk0Var = (yk0) obj2;
            String str = yk0Var.d;
            String str2 = yk0Var.a;
            boolean zX0 = xcg.X0(str);
            mp4 mp4Var = mp4.q;
            ofg ofgVar = ofg.a;
            LinkedHashMap linkedHashMap2 = this.r;
            if (zX0) {
                boolean zContains = this.q.contains(new k3b(Integer.valueOf(yk0Var.b), Boolean.valueOf(yk0Var.c)));
                do {
                    value4 = n5gVar.getValue();
                    c8aVar4 = (c8a) value4;
                } while (!n5gVar.i(value4, c8a.a(c8aVar4, null, null, c8aVar4.c.i(str2, !zContains ? ofgVar : new pfg(mp4Var)), null, null, null, 0, 0, 251)));
                linkedHashMap2.put(str2, "");
            } else {
                qfg qfgVar = (qfg) ((c8a) n5gVar.getValue()).c.get(str2);
                if (qfgVar == null || (qfgVar instanceof nfg) || !e77.i(linkedHashMap2.get(str2), str)) {
                    linkedHashMap2.put(str2, str);
                    if (i >= 30) {
                        do {
                            value3 = n5gVar.getValue();
                            c8aVar3 = (c8a) value3;
                        } while (!n5gVar.i(value3, c8a.a(c8aVar3, null, null, c8aVar3.c.i(str2, new pfg(mp4Var)), null, null, null, 0, 0, 251)));
                    } else {
                        do {
                            value2 = n5gVar.getValue();
                            c8aVar2 = (c8a) value2;
                        } while (!n5gVar.i(value2, c8a.a(c8aVar2, null, null, c8aVar2.c.i(str2, ofgVar), null, null, null, 0, 0, 251)));
                        i53.A(e9e.r(this), null, null, new lg0((byte) 8, ja3Var, (Object) this, (Object) yk0Var), 3);
                    }
                }
            }
            i = i3;
        }
    }
}
