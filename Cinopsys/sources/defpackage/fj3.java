package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class fj3 extends pzi {
    public final wv0 b;
    public final nma c;
    public final ew0 d;
    public final gw0 e;
    public final x58 f;
    public final fy6 g;
    public final bch h;
    public final n5g i;
    public final oyc j;
    public List k;
    public String l;
    public ArrayList m;

    public fj3(wv0 wv0Var, nma nmaVar, ew0 ew0Var, gw0 gw0Var, x58 x58Var, fy6 fy6Var, bch bchVar) {
        this.b = wv0Var;
        this.c = nmaVar;
        this.d = ew0Var;
        this.e = gw0Var;
        this.f = x58Var;
        this.g = fy6Var;
        this.h = bchVar;
        vdb vdbVar = vdb.v;
        vdbVar.getClass();
        deb debVar = deb.v;
        x68 x68Var = x68.t;
        m58 m58Var = m58.t;
        mp4 mp4Var = mp4.q;
        n5g n5gVarA = o5g.a(new yj3(false, null, mp4Var, vdbVar, debVar, false, false, false, false, null, null, null, null, false, true, true, true, true, false, false, false, x68Var, m58Var, null));
        this.i = n5gVarA;
        this.j = rn3.s(n5gVarA);
        this.k = mp4Var;
        ja3 ja3Var = null;
        i53.A(e9e.r(this), null, null, new ej3(this, ja3Var, (byte) 0), 3);
        i53.A(e9e.r(this), null, null, new ej3(this, ja3Var, (byte) 1), 3);
        i53.A(e9e.r(this), null, null, new ej3(this, ja3Var, (byte) 2), 3);
        i53.A(e9e.r(this), null, null, new ej3(this, ja3Var, (byte) 3), 3);
    }

    public final void e(String str) {
        str.getClass();
        nj3 nj3Var = ((yj3) this.i.getValue()).b;
        if (nj3Var == null) {
            return;
        }
        i53.A(e9e.r(this), null, null, new aj3(nj3Var, this, str, null, (byte) 0), 3);
    }

    public final void f() {
        n5g n5gVar;
        Object value;
        g();
        do {
            n5gVar = this.i;
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, yj3.a((yj3) value, false, null, null, null, null, false, false, false, false, null, null, null, null, false, false, false, false, false, false, false, false, null, null, null, 33551869)));
    }

    public final void g() {
        n5g n5gVar;
        Object value;
        if (this.l == null) {
            return;
        }
        ja3 ja3Var = null;
        this.l = null;
        do {
            n5gVar = this.i;
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, yj3.a((yj3) value, false, null, null, null, null, false, false, false, false, null, null, null, null, false, false, false, false, false, false, false, false, x68.t, null, null, 29360127)));
        i53.A(e9e.r(this), null, null, new k6((Object) this, ja3Var, (byte) 18), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object h(List list, ja3 ja3Var) {
        cj3 cj3Var;
        n5g n5gVar;
        Object value;
        if (ja3Var instanceof cj3) {
            cj3Var = (cj3) ja3Var;
            int i = cj3Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                cj3Var.x = i - Integer.MIN_VALUE;
            } else {
                cj3Var = new cj3(this, ja3Var);
            }
        } else {
            cj3Var = new cj3(this, ja3Var);
        }
        Object objH = cj3Var.v;
        int i2 = cj3Var.x;
        if (i2 == 0) {
            d26.N(objH);
            ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                za8 za8Var = (za8) it.next();
                arrayList.add(new iji(za8Var.b, new Integer(za8Var.m), za8Var.o));
            }
            if (!arrayList.equals(this.m)) {
                this.m = arrayList;
                ArrayList arrayList2 = new ArrayList(rl2.t0(list, 10));
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((za8) it2.next()).b);
                }
                cj3Var.x = 1;
                objH = this.c.h(arrayList2, 4, cj3Var);
                jc3 jc3Var = jc3.q;
                if (objH == jc3Var) {
                    return jc3Var;
                }
            }
            return woi.a;
        }
        if (i2 != 1) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(objH);
        Map map = (Map) objH;
        LinkedHashMap linkedHashMap = new LinkedHashMap(kk8.Q(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            List<pb8> list2 = (List) entry.getValue();
            ArrayList arrayList3 = new ArrayList(rl2.t0(list2, 10));
            for (pb8 pb8Var : list2) {
                arrayList3.add(new rqb(pb8Var.c, pb8Var.r, pb8Var.f, pb8Var.d));
            }
            linkedHashMap.put(key, ayc.h0(arrayList3));
        }
        tdb tdbVarL0 = ayc.l0(linkedHashMap);
        do {
            n5gVar = this.i;
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, yj3.a((yj3) value, false, null, null, tdbVarL0, null, false, false, false, false, null, null, null, null, false, false, false, false, false, false, false, false, null, null, null, 33554423)));
        return woi.a;
    }

    public final void i(nj3 nj3Var) {
        n5g n5gVar;
        Object value;
        nj3Var.getClass();
        do {
            n5gVar = this.i;
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, yj3.a((yj3) value, false, nj3Var, null, null, deb.v, false, false, false, false, null, null, null, null, false, false, false, false, false, false, false, false, null, null, null, 33539565)));
        i53.A(e9e.r(this), null, null, new ii((byte) 3, null, nj3Var, this), 3);
    }

    public final Object j(ja3 ja3Var) {
        List list;
        n5g n5gVar;
        Object value;
        String str = this.l;
        List list2 = this.k;
        if (str == null) {
            list = list2;
        } else {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list2) {
                String str2 = ((za8) obj).s;
                if (str2 == null || str2.equals(str)) {
                    arrayList.add(obj);
                }
            }
            list = arrayList;
        }
        do {
            n5gVar = this.i;
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, yj3.a((yj3) value, false, null, list, null, null, false, false, false, false, null, null, null, null, false, false, false, false, false, false, false, false, null, null, null, 33554395)));
        Object objH = h(list, ja3Var);
        return objH == jc3.q ? objH : woi.a;
    }

    public final void k(String str, boolean z) {
        str.getClass();
        if (z) {
            this.h.d(g85.I);
        }
        i53.A(e9e.r(this), null, null, new sj2((pzi) this, (Object) str, z, (ja3) null, (byte) 1), 3);
    }

    public final void l() {
        n5g n5gVar;
        Object value;
        do {
            n5gVar = this.i;
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, yj3.a((yj3) value, false, null, null, null, null, false, false, false, true, null, null, null, null, false, false, false, false, false, false, false, false, null, null, null, 33553919)));
    }

    public final void m(za8 za8Var) {
        n5g n5gVar;
        Object value;
        do {
            n5gVar = this.i;
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, yj3.a((yj3) value, false, null, null, null, null, false, false, false, false, null, za8Var, null, null, false, false, false, false, false, false, false, false, null, null, null, 33552383)));
    }

    public final void n(za8 za8Var) {
        n5g n5gVar;
        Object value;
        do {
            n5gVar = this.i;
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, yj3.a((yj3) value, false, null, null, null, null, false, false, false, false, za8Var, null, null, null, false, false, false, false, false, false, false, false, null, null, null, 33553407)));
    }

    public final void o(nj3 nj3Var) {
        n5g n5gVar;
        Object value;
        nj3Var.getClass();
        do {
            n5gVar = this.i;
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, yj3.a((yj3) value, true, nj3Var, null, null, deb.v, false, false, false, false, null, null, null, null, false, false, false, false, false, false, false, false, null, null, null, 33539564)));
        i53.A(e9e.r(this), null, null, new ii((byte) 3, null, nj3Var, this), 3);
    }

    public final void p(String str) {
        str.getClass();
        n5g n5gVar = this.i;
        if (!((yj3) n5gVar.getValue()).e.contains(str)) {
            e(str);
            return;
        }
        nj3 nj3Var = ((yj3) n5gVar.getValue()).b;
        if (nj3Var == null) {
            return;
        }
        i53.A(e9e.r(this), null, null, new aj3(nj3Var, this, str, null, (byte) 1), 3);
    }
}
