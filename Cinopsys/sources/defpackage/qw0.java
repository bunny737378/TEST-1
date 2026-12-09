package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class qw0 extends ojg implements vt5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public /* synthetic */ Object y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qw0(int i, ja3 ja3Var, byte b) {
        super(i, ja3Var);
        this.w = b;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.w;
        woi woiVar = woi.a;
        byte b2 = 3;
        switch (b) {
            case 0:
                qw0 qw0Var = new qw0(b2, (ja3) obj3, (byte) 0);
                qw0Var.x = (hw0) obj;
                qw0Var.y = (String) obj2;
                return qw0Var.x(woiVar);
            case 1:
                qw0 qw0Var2 = new qw0(b2, (ja3) obj3, (byte) 1);
                qw0Var2.x = (hw0) obj;
                qw0Var2.y = (k3b) obj2;
                return qw0Var2.x(woiVar);
            case 2:
                qw0 qw0Var3 = new qw0(b2, (ja3) obj3, (byte) 2);
                qw0Var3.y = (String) obj;
                qw0Var3.x = (String) obj2;
                return qw0Var3.x(woiVar);
            case 3:
                qw0 qw0Var4 = new qw0(b2, (ja3) obj3, b2);
                qw0Var4.x = (v2) obj;
                qw0Var4.y = (k3b) obj2;
                return qw0Var4.x(woiVar);
            case 4:
                qw0 qw0Var5 = new qw0(b2, (ja3) obj3, (byte) 4);
                qw0Var5.x = (v2) obj;
                qw0Var5.y = (List) obj2;
                return qw0Var5.x(woiVar);
            case 5:
                qw0 qw0Var6 = new qw0(b2, (ja3) obj3, (byte) 5);
                qw0Var6.x = (List) obj;
                qw0Var6.y = (gs5) obj2;
                return qw0Var6.x(woiVar);
            case 6:
                qw0 qw0Var7 = new qw0(b2, (ja3) obj3, (byte) 6);
                qw0Var7.x = (dtg) obj;
                qw0Var7.y = (nqc) obj2;
                return qw0Var7.x(woiVar);
            case 7:
                qw0 qw0Var8 = new qw0(b2, (ja3) obj3, (byte) 7);
                qw0Var8.x = (ki8) obj;
                qw0Var8.y = (List) obj2;
                return qw0Var8.x(woiVar);
            case 8:
                qw0 qw0Var9 = new qw0(b2, (ja3) obj3, (byte) 8);
                qw0Var9.x = (ki8) obj;
                qw0Var9.y = (iji) obj2;
                return qw0Var9.x(woiVar);
            case 9:
                qw0 qw0Var10 = new qw0(b2, (ja3) obj3, (byte) 9);
                qw0Var10.x = (List) obj;
                qw0Var10.y = (List) obj2;
                return qw0Var10.x(woiVar);
            default:
                qw0 qw0Var11 = new qw0(b2, (ja3) obj3, (byte) 10);
                qw0Var11.x = (qpe) obj;
                qw0Var11.y = (t3a) obj2;
                return qw0Var11.x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        boolean z = false;
        switch (this.w) {
            case 0:
                hw0 hw0Var = (hw0) this.x;
                String str = (String) this.y;
                d26.N(obj);
                return hw0.a(hw0Var, false, 0L, null, 0, (str == null || !hw0Var.b || xcg.X0(str)) ? null : str, null, 0, 0, 7679);
            case 1:
                hw0 hw0Var2 = (hw0) this.x;
                k3b k3bVar = (k3b) this.y;
                d26.N(obj);
                return hw0.a(hw0Var2, false, 0L, null, 0, null, null, hw0Var2.b() ? ((Number) k3bVar.q).intValue() : 0, hw0Var2.b() ? ((Number) k3bVar.t).intValue() : 0, 2047);
            case 2:
                String str2 = (String) this.y;
                String str3 = (String) this.x;
                d26.N(obj);
                return new k3b(str2, str3);
            case 3:
                v2<hw0> v2Var = (v2) this.x;
                k3b k3bVar2 = (k3b) this.y;
                d26.N(obj);
                String str4 = (String) k3bVar2.q;
                String str5 = (String) k3bVar2.t;
                ArrayList arrayList = new ArrayList(rl2.t0(v2Var, 10));
                for (hw0 hw0VarA : v2Var) {
                    if (!hw0VarA.b()) {
                        hw0VarA = hw0.a(hw0VarA, false, 0L, null, 0, str5 != null ? "file://".concat(str5) : hw0VarA.j, str4, 0, 0, 6655);
                    }
                    arrayList.add(hw0VarA);
                }
                return ayc.k0(arrayList);
            case 4:
                v2<hw0> v2Var2 = (v2) this.x;
                List list = (List) this.y;
                d26.N(obj);
                ArrayList arrayList2 = new ArrayList(rl2.t0(v2Var2, 10));
                for (hw0 hw0VarA2 : v2Var2) {
                    String str6 = (String) list.get(hw0VarA2.a.ordinal());
                    if (str6 == null || !hw0VarA2.b()) {
                        str6 = null;
                    }
                    if (str6 != null) {
                        hw0VarA2 = hw0.a(hw0VarA2, false, 0L, null, 0, ck7.I(str6), null, 0, 0, 7679);
                    }
                    arrayList2.add(hw0VarA2);
                }
                return ayc.k0(arrayList2);
            case 5:
                List list2 = (List) this.x;
                gs5 gs5Var = (gs5) this.y;
                d26.N(obj);
                List listQ1 = ql2.q1(list2, 15);
                ArrayList arrayList3 = new ArrayList();
                Iterator it = listQ1.iterator();
                while (it.hasNext()) {
                    eg egVarD = dq4.D((bs5) it.next());
                    if (egVarD != null) {
                        arrayList3.add(egVarD);
                    }
                }
                mx6 mx6VarH0 = ayc.h0(arrayList3);
                if (gs5Var.a && list2.isEmpty()) {
                    z = true;
                }
                return new fs5(mx6VarH0, z, gs5Var.b);
            case 6:
                dtg dtgVar = (dtg) this.x;
                nqc nqcVar = (nqc) this.y;
                d26.N(obj);
                if (!(nqcVar instanceof lqc) || !(dtgVar instanceof ctg)) {
                    return dtgVar;
                }
                lqc lqcVar = (lqc) nqcVar;
                return ctg.a((ctg) dtgVar, new kqc(lqcVar.a, lqcVar.b));
            case 7:
                ki8 ki8Var = (ki8) this.x;
                List list3 = (List) this.y;
                d26.N(obj);
                return ki8.a(ki8Var, ayc.h0(list3), false, null, null, false, 1983);
            case 8:
                ki8 ki8Var2 = (ki8) this.x;
                iji ijiVar = (iji) this.y;
                d26.N(obj);
                return ki8.a(ki8Var2, null, ((Boolean) ijiVar.q).booleanValue(), (String) ijiVar.t, (String) ijiVar.u, false, 1151);
            case 9:
                List list4 = (List) this.x;
                List list5 = (List) this.y;
                d26.N(obj);
                return ayc.m0(ql2.f1(list4, list5));
            default:
                qpe qpeVar = (qpe) this.x;
                t3a t3aVar = (t3a) this.y;
                d26.N(obj);
                Set setKeySet = t3aVar.a().keySet();
                ArrayList arrayList4 = new ArrayList(rl2.t0(setKeySet, 10));
                Iterator it2 = setKeySet.iterator();
                while (it2.hasNext()) {
                    arrayList4.add(((qpb) it2.next()).a);
                }
                LinkedHashMap linkedHashMapA = qpeVar.a();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : linkedHashMapA.entrySet()) {
                    if (!arrayList4.contains((String) entry.getKey())) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                t3a t3aVarG = t3aVar.g();
                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                    String str7 = (String) entry2.getKey();
                    Object value = entry2.getValue();
                    if (value instanceof Boolean) {
                        str7.getClass();
                        t3aVarG.f(new qpb(str7), value);
                    } else if (value instanceof Float) {
                        str7.getClass();
                        t3aVarG.f(new qpb(str7), value);
                    } else if (value instanceof Integer) {
                        str7.getClass();
                        t3aVarG.f(new qpb(str7), value);
                    } else if (value instanceof Long) {
                        str7.getClass();
                        t3aVarG.f(new qpb(str7), value);
                    } else if (value instanceof String) {
                        t3aVarG.f(bv3.Q(str7), value);
                    } else if (value instanceof Set) {
                        str7.getClass();
                        t3aVarG.f(new qpb(str7), (Set) value);
                    }
                }
                return t3aVarG.h();
        }
    }
}
