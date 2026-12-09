package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class bch {
    public final rch a;
    public final z23 b;
    public final kfc c;
    public final ce5 d;
    public final hc3 e;
    public final n5g f;
    public final oyc g;
    public final v4a h;
    public final LinkedHashSet i;
    public volatile List j;
    public volatile ybh k;
    public volatile Map l;
    public p4g m;

    public bch(rch rchVar, z23 z23Var, kfc kfcVar, ce5 ce5Var, hc3 hc3Var) {
        rchVar.getClass();
        kfcVar.getClass();
        ce5Var.getClass();
        hc3Var.getClass();
        this.a = rchVar;
        this.b = z23Var;
        this.c = kfcVar;
        this.d = ce5Var;
        this.e = hc3Var;
        n5g n5gVarA = o5g.a(null);
        this.f = n5gVarA;
        this.g = rn3.s(n5gVarA);
        this.h = new v4a();
        this.i = new LinkedHashSet();
        this.j = mp4.q;
        this.l = np4.q;
    }

    public final void a(ech echVar, Set set, Object obj) {
        Map mapSingletonMap;
        set.getClass();
        obj.getClass();
        Object obj2 = (Set) this.l.get(obj);
        if (obj2 == null) {
            obj2 = tp4.q;
        }
        if (obj2.equals(set)) {
            return;
        }
        boolean zIsEmpty = set.isEmpty();
        Map map = this.l;
        if (zIsEmpty) {
            mapSingletonMap = jk8.T(obj, map);
        } else if (map.isEmpty()) {
            mapSingletonMap = Collections.singletonMap(obj, set);
            mapSingletonMap.getClass();
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap(map);
            linkedHashMap.put(obj, set);
            mapSingletonMap = linkedHashMap;
        }
        this.l = mapSingletonMap;
        if (e77.i(ql2.T0(this.j), new k3b(echVar, obj))) {
            c();
        }
    }

    public final void b(ech echVar, Object obj) {
        echVar.getClass();
        obj.getClass();
        List list = this.j;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (!e77.i((k3b) obj2, new k3b(echVar, obj))) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayListG1 = ql2.g1(arrayList, new k3b(echVar, obj));
        boolean zI = e77.i(ql2.T0(arrayListG1), ql2.T0(this.j));
        this.j = arrayListG1;
        if (zI) {
            return;
        }
        c();
    }

    public final void c() {
        p4g p4gVar = this.m;
        if (p4gVar != null) {
            p4gVar.l(null);
        }
        k3b k3bVar = (k3b) ql2.T0(this.j);
        ech echVar = k3bVar != null ? (ech) k3bVar.q : null;
        k3b k3bVar2 = (k3b) ql2.T0(this.j);
        Set set = k3bVar2 != null ? (Set) this.l.get(k3bVar2.t) : null;
        if (set == null) {
            set = tp4.q;
        }
        ybh ybhVar = (ybh) this.f.getValue();
        if (ybhVar != null && (ybhVar.b() != echVar || !set.contains(ybhVar.c()))) {
            this.f.j(null);
        }
        if (echVar == null || set.isEmpty() || this.f.getValue() != null) {
            return;
        }
        ybh ybhVar2 = this.k;
        if (ybhVar2 != null && ybhVar2.b() == echVar && set.contains(ybhVar2.c())) {
            this.f.n(null, ybhVar2);
        } else {
            this.m = i53.A(this.e, null, null, new ach(this, echVar, set, null), 3);
        }
    }

    public final void d(g85 g85Var) {
        ybh ybhVar = (ybh) this.f.getValue();
        ja3 ja3Var = null;
        if ((ybhVar != null ? ybhVar.a() : null) == g85Var) {
            this.f.j(null);
        }
        ybh ybhVar2 = this.k;
        if ((ybhVar2 != null ? ybhVar2.a() : null) == g85Var) {
            this.k = null;
        }
        i53.A(this.e, null, null, new sbe((byte) 25, ja3Var, (Object) this, (Object) g85Var), 3);
    }
}
