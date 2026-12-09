package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class r1e implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ z3e t;

    public /* synthetic */ r1e(z3e z3eVar, byte b) {
        this.q = b;
        this.t = z3eVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        Object value;
        p2e p2eVar;
        i1g i1gVar;
        Object value2;
        Object value3;
        p2e p2eVarA;
        s4c s4cVar;
        s4c s4cVar2;
        Object value4;
        Object value5;
        byte b = this.q;
        byte b2 = 1;
        ja3 ja3Var = null;
        woi woiVar = woi.a;
        z3e z3eVar = this.t;
        switch (b) {
            case 0:
                n5g n5gVar = z3eVar.J;
                do {
                    value = n5gVar.getValue();
                    p2eVar = (p2e) value;
                    i1g i1gVar2 = p2eVar.p;
                    i1gVar = i1g.q;
                    if (i1gVar2 == i1gVar) {
                        i1gVar = i1g.t;
                    }
                } while (!n5gVar.i(value, p2e.a(p2eVar, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, i1gVar, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, 0, false, null, null, false, false, null, false, null, null, false, null, null, null, -65537, 16383)));
                i53.A(e9e.r(z3eVar), null, null, new z2e(z3eVar, (p2e) n5gVar.getValue(), ja3Var, b2), 3);
                z3eVar.D();
                return woiVar;
            case 1:
                z3eVar.g(true);
                return woiVar;
            case 2:
                z3eVar.t();
                return woiVar;
            case 3:
                p4g p4gVar = z3eVar.Q;
                if (p4gVar != null) {
                    p4gVar.l(null);
                }
                z3eVar.Q = null;
                p4g p4gVar2 = z3eVar.P;
                if (p4gVar2 != null) {
                    p4gVar2.l(null);
                }
                z3eVar.P = null;
                n5g n5gVar2 = z3eVar.J;
                do {
                    value2 = n5gVar2.getValue();
                } while (!n5gVar2.i(value2, p2e.a((p2e) value2, true, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, 0, false, null, null, false, false, null, false, null, null, false, null, null, null, -10, 16383)));
                z3eVar.j();
                return woiVar;
            case 4:
                z3eVar.g(false);
                return woiVar;
            case 5:
                z3eVar.k();
                return woiVar;
            case 6:
                z3eVar.k();
                return woiVar;
            case 7:
                z3eVar.u();
                return woiVar;
            case 8:
                z3eVar.t();
                return woiVar;
            case 9:
                z3eVar.C();
                return woiVar;
            case 10:
                z3eVar.f();
                return woiVar;
            case 11:
                z3eVar.g(true);
                return woiVar;
            case 12:
                z3eVar.C();
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                n5g n5gVar3 = z3eVar.J;
                do {
                    value3 = n5gVar3.getValue();
                    p2eVarA = (p2e) value3;
                    boolean z = p2eVarA.P;
                    deb debVarD = p2eVarA.Q;
                    if (z) {
                        ef6 ef6Var = (ef6) p2eVarA.u.get(p2eVarA.C);
                        Iterable iterable = ef6Var != null ? ef6Var.a : null;
                        if (iterable == null) {
                            iterable = mp4.q;
                        }
                        ArrayList arrayList = new ArrayList(rl2.t0(iterable, 10));
                        Iterator it = iterable.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((mui) it.next()).h);
                        }
                        ArrayList arrayList2 = new ArrayList();
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            if (!p2eVarA.R.contains((String) obj)) {
                                arrayList2.add(obj);
                            }
                        }
                        if (!arrayList2.isEmpty()) {
                            if (debVarD.containsAll(arrayList2)) {
                                if (!arrayList2.isEmpty()) {
                                    feb febVar = new feb(debVarD);
                                    febVar.removeAll(arrayList2);
                                    debVarD = febVar.d();
                                }
                                p2eVarA = p2e.a(p2eVarA, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, 0, false, null, null, false, false, null, false, null, null, false, debVarD, null, null, -1, 14335);
                            } else {
                                p2eVarA = p2e.a(p2eVarA, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, 0, false, null, null, false, false, null, false, null, null, false, debVarD.f(arrayList2), null, null, -1, 14335);
                            }
                        }
                    }
                } while (!n5gVar3.i(value3, p2eVarA));
                return woiVar;
            case 14:
                z3eVar.f();
                return woiVar;
            case 15:
                z3eVar.C();
                return woiVar;
            case 16:
                z3eVar.g(false);
                return woiVar;
            case 17:
                z3eVar.f();
                return woiVar;
            case 18:
                z3eVar.u();
                return woiVar;
            case 19:
                z3eVar.k();
                return woiVar;
            case 20:
                n5g n5gVar4 = z3eVar.J;
                int iOrdinal = ((p2e) n5gVar4.getValue()).H.ordinal();
                if (iOrdinal != 0) {
                    s4cVar = s4c.q;
                    if (iOrdinal != 1 && iOrdinal != 2) {
                        qp3.c();
                        return null;
                    }
                } else {
                    s4cVar = s4c.t;
                }
                do {
                    s4cVar2 = s4cVar;
                    value4 = n5gVar4.getValue();
                    s4cVar = s4cVar2;
                } while (!n5gVar4.i(value4, p2e.a((p2e) value4, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, 0, false, s4cVar2, null, false, false, null, false, null, null, false, null, null, null, -1, 16379)));
                i53.A(e9e.r(z3eVar), null, null, new lbc((byte) 27, ja3Var, (Object) z3eVar, (Object) s4cVar), 3);
                return woiVar;
            case 21:
                z3eVar.C();
                return woiVar;
            case 22:
                n5g n5gVar5 = z3eVar.J;
                do {
                    value5 = n5gVar5.getValue();
                } while (!n5gVar5.i(value5, p2e.a((p2e) value5, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, 0, false, null, null, false, false, null, false, null, null, true, deb.v, null, null, -1, 13311)));
                i53.A(e9e.r(z3eVar), null, null, new ha(z3eVar, null), 3);
                return woiVar;
            default:
                z3eVar.k();
                return woiVar;
        }
    }
}
