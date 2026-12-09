package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class ndc implements sg5 {
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ yec t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ Object v;

    public ndc(sg5 sg5Var, yec yecVar, boolean z) {
        this.v = sg5Var;
        this.t = yecVar;
        this.u = z;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x015d  */
    /* JADX WARN: Code duplicated, block: B:9:0x0026  */
    @Override // defpackage.sg5
    public final Object m(Object obj, ja3 ja3Var) {
        ArrayList arrayList;
        Object value;
        Map linkedHashMap;
        bec becVar;
        byte b = this.q;
        woi woiVar = woi.a;
        boolean z = this.u;
        Object obj2 = this.v;
        yec yecVar = this.t;
        switch (b) {
            case 0:
                List list = (List) obj;
                l0f l0fVar = yecVar.g;
                n5g n5gVar = yecVar.R;
                hhi hhiVar = yecVar.p;
                v30 v30Var = (v30) l0fVar.j.q.getValue();
                ArrayList arrayList2 = new ArrayList(rl2.t0(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList2.add(vbb.X0((jv1) it.next(), v30Var));
                }
                if (hhiVar.i()) {
                    v2 v2Var = ((lcc) n5gVar.getValue()).y;
                    if (v2Var != null) {
                        ArrayList arrayList3 = new ArrayList();
                        Iterator<E> it2 = v2Var.iterator();
                        while (it2.hasNext()) {
                            vl2.x0(arrayList3, ((xw1) it2.next()).b);
                        }
                        int iQ = kk8.Q(rl2.t0(arrayList3, 10));
                        if (iQ < 16) {
                            iQ = 16;
                        }
                        linkedHashMap = new LinkedHashMap(iQ);
                        int size = arrayList3.size();
                        int i = 0;
                        while (i < size) {
                            Object obj3 = arrayList3.get(i);
                            i++;
                            ev1 ev1Var = (ev1) obj3;
                            linkedHashMap.put(lra.n(ev1Var.i, ev1Var.j, ev1Var.a, "-", "-"), ev1Var.k);
                        }
                    } else {
                        linkedHashMap = np4.q;
                    }
                    if (linkedHashMap.isEmpty()) {
                        arrayList = arrayList2;
                    } else {
                        arrayList = new ArrayList(rl2.t0(arrayList2, 10));
                        int size2 = arrayList2.size();
                        int i2 = 0;
                        while (i2 < size2) {
                            Object obj4 = arrayList2.get(i2);
                            i2++;
                            ev1 ev1VarA = (ev1) obj4;
                            String str = (String) linkedHashMap.get(lra.n(ev1VarA.i, ev1VarA.j, ev1VarA.a, "-", "-"));
                            if (str != null) {
                                ev1VarA = ev1.a(ev1VarA, null, str, 16776191);
                            }
                            arrayList.add(ev1VarA);
                        }
                    }
                } else {
                    arrayList = arrayList2;
                }
                ArrayList arrayListT = yec.t(arrayList, z);
                do {
                    value = n5gVar.getValue();
                } while (!n5gVar.i(value, lcc.b((lcc) value, false, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, false, ayc.k0(arrayListT), null, null, new fw1(3, null, null, false, false), null, false, null, null, null, null, null, null, null, null, null, false, false, false, null, null, null, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, 0, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, false, false, false, false, false, false, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, false, null, null, 0, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, -150994945, -1, -1, -1, 7)));
                if (hhiVar.i()) {
                    ArrayList arrayList4 = new ArrayList();
                    int size3 = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size3) {
                        Object obj5 = arrayList2.get(i3);
                        i3++;
                        if (((ev1) obj5).b != null) {
                            arrayList4.add(obj5);
                        }
                    }
                    if (!arrayList4.isEmpty()) {
                        i53.A((hc3) obj2, null, null, new ycc(yecVar, arrayList4, null, (byte) 2), 3);
                    }
                }
                return woiVar;
            default:
                if (ja3Var instanceof bec) {
                    becVar = (bec) ja3Var;
                    int i4 = becVar.w;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        becVar.w = i4 - Integer.MIN_VALUE;
                    } else {
                        becVar = new bec(this, ja3Var);
                    }
                } else {
                    becVar = new bec(this, ja3Var);
                }
                Object obj6 = becVar.v;
                int i5 = becVar.w;
                if (i5 != 0) {
                    if (i5 == 1) {
                        d26.N(obj6);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj6);
                sg5 sg5Var = (sg5) obj2;
                List list2 = (List) obj;
                v30 v30Var2 = (v30) yecVar.g.j.q.getValue();
                ArrayList arrayList5 = new ArrayList(rl2.t0(list2, 10));
                Iterator it3 = list2.iterator();
                while (it3.hasNext()) {
                    arrayList5.add(vbb.X0((jv1) it3.next(), v30Var2));
                }
                tcc tccVar = new tcc(arrayList5, yec.t(arrayList5, z));
                becVar.w = 1;
                Object objM = sg5Var.m(tccVar, becVar);
                jc3 jc3Var = jc3.q;
                return objM == jc3Var ? jc3Var : woiVar;
        }
    }

    public ndc(yec yecVar, boolean z, hc3 hc3Var) {
        this.t = yecVar;
        this.u = z;
        this.v = hc3Var;
    }
}
