package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class tu2 extends ojg implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tu2(cv2 cv2Var, yth ythVar, long j, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 1;
        this.y = cv2Var;
        this.A = ythVar;
        this.z = j;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
        }
        return ((tu2) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.A;
        Object obj3 = this.y;
        switch (b) {
            case 0:
                return new tu2((byte) 0, this.z, ja3Var, (cv2) obj3, (iyc) obj2);
            case 1:
                return new tu2((cv2) obj3, (yth) obj2, this.z, ja3Var);
            case 2:
                return new tu2(this.z, (qi8) obj3, (ze) obj2, ja3Var);
            case 3:
                return new tu2((byte) 3, this.z, ja3Var, (btf) obj3, (ctf) obj2);
            default:
                return new tu2((byte) 4, this.z, ja3Var, (wgj) obj3, (String) obj2);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object objZ;
        Object value;
        Object objB0;
        Object value2;
        boolean z;
        Long l;
        String str;
        boolean z2;
        euh euhVar;
        boolean z3;
        Object objA;
        byte b = this.w;
        woi woiVar = woi.a;
        Object obj2 = this.A;
        long j = this.z;
        Object obj3 = this.y;
        jc3 jc3Var = jc3.q;
        boolean z4 = true;
        switch (b) {
            case 0:
                cv2 cv2Var = (cv2) obj3;
                boolean z5 = this.x;
                if (!z5) {
                    d26.N(obj);
                    cv2Var.f(j);
                    xq2 xq2VarK = cv2Var.k();
                    mr2 mr2Var = cv2Var.m;
                    this.x = true;
                    objZ = ((xq2) ((w1) xq2VarK).t).Z(mr2Var, j, this);
                    if (objZ == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z5) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objZ = obj;
                }
                iyc iycVar = (iyc) obj2;
                cv2Var.j(j, iycVar, ((Boolean) objZ).booleanValue() ? null : iycVar);
                return woiVar;
            case 1:
                cv2 cv2Var2 = (cv2) obj3;
                n5g n5gVar = cv2Var2.n;
                boolean z6 = this.x;
                if (!z6) {
                    d26.N(obj);
                    do {
                        value = n5gVar.getValue();
                    } while (!n5gVar.i(value, nu2.a((nu2) value, null, false, false, false, null, null, false, false, null, null, null, null, false, 0, false, null, false, null, null, null, null, null, null, null, null, null, false, null, null, false, false, false, null, null, true, false, null, null, false, false, false, null, 0, -1, 2043)));
                    xq2 xq2VarK2 = cv2Var2.k();
                    this.x = true;
                    objB0 = ((xq2) ((w1) xq2VarK2).t).b0((yth) obj2, this);
                    if (objB0 == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z6) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objB0 = obj;
                }
                oq2 oq2Var = (oq2) objB0;
                if (!(oq2Var instanceof nq2)) {
                    if (!(oq2Var instanceof mq2)) {
                        qp3.c();
                        return null;
                    }
                    do {
                        value2 = n5gVar.getValue();
                    } while (!n5gVar.i(value2, nu2.a((nu2) value2, null, false, false, false, null, null, false, false, null, null, null, null, false, 0, false, null, false, null, null, null, null, null, null, null, null, null, false, null, null, false, false, false, ((mq2) oq2Var).a, null, false, false, null, null, false, false, false, null, 0, -1, 2040)));
                    return woiVar;
                }
                while (true) {
                    Object value3 = n5gVar.getValue();
                    nu2 nu2Var = (nu2) value3;
                    v2 v2Var = nu2Var.a;
                    Map map = nu2Var.u;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj4 : v2Var) {
                        if (((yth) obj4).a != j) {
                            arrayList.add(obj4);
                        }
                    }
                    v2<yth> v2VarK0 = ayc.k0(arrayList);
                    l2 l2Var = (l2) map;
                    Iterator it = l2Var.a().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            long jLongValue = ((Number) entry.getKey()).longValue();
                            v2 v2Var2 = (v2) entry.getValue();
                            if (v2Var2 == null || !v2Var2.isEmpty()) {
                                Iterator<E> it2 = v2Var2.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        z = z4;
                                        if (((yth) it2.next()).a == j) {
                                            l = new Long(jLongValue);
                                        } else {
                                            z4 = z;
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                            }
                            z4 = z4;
                        } else {
                            z = z4;
                            l = null;
                        }
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(kk8.Q(l2Var.c()));
                    for (Map.Entry entry2 : l2Var.a()) {
                        Object key = entry2.getKey();
                        v2 v2Var3 = (v2) entry2.getValue();
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj5 : v2Var3) {
                            if (((yth) obj5).a != j) {
                                arrayList2.add(obj5);
                            }
                        }
                        linkedHashMap.put(key, ayc.k0(arrayList2));
                    }
                    vdb vdbVar = vdb.v;
                    vdbVar.getClass();
                    tdb tdbVarF = vdbVar.f(linkedHashMap);
                    if (l != null) {
                        ArrayList arrayList3 = new ArrayList(rl2.t0(v2VarK0, 10));
                        for (yth ythVarA : v2VarK0) {
                            if (ythVarA.a == l.longValue()) {
                                int i = ythVarA.h - 1;
                                ythVarA = yth.a(ythVarA, null, false, i < 0 ? 0 : i, 0, null, null, 65407);
                            }
                            arrayList3.add(ythVarA);
                        }
                        v2VarK0 = ayc.k0(arrayList3);
                    }
                    v2 v2Var4 = v2VarK0;
                    ry1 ry1Var = nu2Var.y;
                    gp2 gp2Var = ry1Var instanceof gp2 ? (gp2) ry1Var : null;
                    if (gp2Var == null || gp2Var.i.a != j) {
                        str = nu2Var.z;
                        z2 = nu2Var.A;
                        euhVar = nu2Var.C;
                        z3 = nu2Var.J;
                    } else {
                        ry1Var = hp2.i;
                        str = "";
                        z2 = false;
                        z3 = false;
                        euhVar = null;
                    }
                    if (n5gVar.i(value3, nu2.a(nu2Var, v2Var4, false, false, false, null, null, false, false, null, null, null, null, false, 0, false, null, false, null, null, null, tdbVarF, null, null, null, ry1Var, str, z2, null, euhVar, false, false, false, null, null, false, z3, null, null, false, false, false, null, 0, -386924546, 2033))) {
                        return woiVar;
                    }
                    z4 = z;
                }
                break;
            case 2:
                boolean z7 = this.x;
                if (!z7) {
                    d26.N(obj);
                    this.x = true;
                    if (bf3.p(j, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z7) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                qi8 qi8Var = (qi8) obj3;
                i53.A(e9e.r(qi8Var), null, null, new oi8((ze) obj2, qi8Var, null), 3);
                return woiVar;
            case 3:
                ctf ctfVar = (ctf) obj2;
                btf btfVar = (btf) obj3;
                boolean z8 = this.x;
                if (!z8) {
                    d26.N(obj);
                    yz yzVar = btfVar.a;
                    a57 a57Var = new a57(j);
                    b30 b30Var = ctfVar.G;
                    this.x = true;
                    objA = yz.a(yzVar, a57Var, b30Var, null, null, this, 12);
                    if (objA == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z8) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objA = obj;
                }
                x20 x20Var = ((z20) objA).b;
                return woiVar;
            default:
                boolean z9 = this.x;
                if (!z9) {
                    d26.N(obj);
                    this.x = true;
                    Object objU = ((wgj) obj3).U(j, this, (String) obj2);
                    return objU == jc3Var ? jc3Var : objU;
                }
                if (z9) {
                    d26.N(obj);
                    return obj;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tu2(long j, qi8 qi8Var, ze zeVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 2;
        this.z = j;
        this.y = qi8Var;
        this.A = zeVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tu2(byte b, long j, ja3 ja3Var, Object obj, Object obj2) {
        super(2, ja3Var);
        this.w = b;
        this.y = obj;
        this.z = j;
        this.A = obj2;
    }
}
