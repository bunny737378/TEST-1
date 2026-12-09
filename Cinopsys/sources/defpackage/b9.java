package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class b9 extends ojg implements vt5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public /* synthetic */ Object y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b9(Object obj, ja3 ja3Var, byte b) {
        super(3, ja3Var);
        this.w = b;
        this.y = obj;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.w;
        byte b2 = 3;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                b9 b9Var = new b9((int) b2, (ja3) obj3, (byte) 0);
                b9Var.x = (cqc) obj;
                b9Var.y = (cqc) obj2;
                return b9Var.x(woiVar);
            case 1:
                b9 b9Var2 = new b9((int) b2, (ja3) obj3, (byte) 1);
                b9Var2.x = (cre) obj;
                b9Var2.y = (cre) obj2;
                return b9Var2.x(woiVar);
            case 2:
                b9 b9Var3 = new b9((int) b2, (ja3) obj3, (byte) 2);
                b9Var3.x = (y95) obj;
                b9Var3.y = (m7h) obj2;
                return b9Var3.x(woiVar);
            case 3:
                b9 b9Var4 = new b9((qza) this.y, (ja3) obj3, b2);
                b9Var4.x = (Throwable) obj2;
                b9Var4.x(woiVar);
                return woiVar;
            case 4:
                b9 b9Var5 = new b9((int) b2, (ja3) obj3, (byte) 4);
                b9Var5.x = (Set) obj;
                b9Var5.y = (Set) obj2;
                return b9Var5.x(woiVar);
            case 5:
                b9 b9Var6 = new b9((int) b2, (ja3) obj3, (byte) 5);
                b9Var6.x = (v2) obj;
                b9Var6.y = (List) obj2;
                return b9Var6.x(woiVar);
            case 6:
                b9 b9Var7 = new b9(this.y, (ja3) obj3, (byte) 6);
                b9Var7.x = (Throwable) obj2;
                b9Var7.x(woiVar);
                return woiVar;
            case 7:
                b9 b9Var8 = new b9(this.y, (ja3) obj3, (byte) 7);
                b9Var8.x = (Throwable) obj2;
                b9Var8.x(woiVar);
                return woiVar;
            case 8:
                b9 b9Var9 = new b9((int) b2, (ja3) obj3, (byte) 8);
                b9Var9.x = (Map) obj;
                b9Var9.y = (List) obj2;
                return b9Var9.x(woiVar);
            case 9:
                b9 b9Var10 = new b9((int) b2, (ja3) obj3, (byte) 9);
                b9Var10.x = (nxe) obj;
                b9Var10.y = (v30) obj2;
                return b9Var10.x(woiVar);
            case 10:
                b9 b9Var11 = new b9((int) b2, (ja3) obj3, (byte) 10);
                b9Var11.x = (dtg) obj;
                b9Var11.y = (nqc) obj2;
                return b9Var11.x(woiVar);
            case 11:
                b9 b9Var12 = new b9((int) b2, (ja3) obj3, (byte) 11);
                b9Var12.x = (ls9) obj;
                b9Var12.y = (Integer) obj2;
                return b9Var12.x(woiVar);
            default:
                b9 b9Var13 = new b9(this.y, (ja3) obj3, (byte) 12);
                b9Var13.x = (List) obj;
                b9Var13.x(woiVar);
                return woiVar;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object value;
        byte b = this.w;
        byte b2 = 2;
        int i = 0;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                cqc cqcVar = (cqc) this.x;
                cqc cqcVar2 = (cqc) this.y;
                d26.N(obj);
                int i2 = g9.a;
                cqcVar2.getClass();
                cqcVar.getClass();
                if (!cqcVar.c) {
                    return cqcVar2;
                }
                v2 v2Var = cqcVar2.b;
                v2 v2Var2 = cqcVar.b;
                ArrayList arrayList = new ArrayList(rl2.t0(v2Var2, 10));
                Iterator<E> it = v2Var2.iterator();
                while (it.hasNext()) {
                    arrayList.add(((qb1) it.next()).a);
                }
                v2 v2VarK0 = ayc.k0(ql2.n1(v2Var, new s7(arrayList, b2)));
                int i3 = cqcVar2.a;
                boolean z = cqcVar2.c;
                v2VarK0.getClass();
                return new cqc(i3, v2VarK0, z);
            case 1:
                cre creVar = (cre) this.x;
                cre creVar2 = (cre) this.y;
                d26.N(obj);
                int i4 = g9.a;
                creVar2.getClass();
                creVar.getClass();
                if (!creVar.e) {
                    return creVar2;
                }
                ArrayList arrayListF1 = ql2.f1(creVar.c, creVar.d);
                ArrayList arrayList2 = new ArrayList(rl2.t0(arrayListF1, 10));
                int size = arrayListF1.size();
                while (i < size) {
                    Object obj2 = arrayListF1.get(i);
                    i++;
                    arrayList2.add(((qb1) obj2).a);
                }
                v2 v2VarK1 = ayc.k0(ql2.n1(creVar2.c, new s7(arrayList2, b2)));
                v2 v2VarK2 = ayc.k0(ql2.n1(creVar2.d, new s7(arrayList2, b2)));
                int i5 = creVar2.a;
                int i6 = creVar2.b;
                boolean z2 = creVar2.e;
                v2VarK1.getClass();
                v2VarK2.getClass();
                return new cre(i5, i6, v2VarK1, v2VarK2, z2);
            case 2:
                y95 y95Var = (y95) this.x;
                m7h m7hVar = (m7h) this.y;
                d26.N(obj);
                if (m7hVar.g && m7hVar.f) {
                    return y95Var;
                }
                return null;
            case 3:
                Throwable th = (Throwable) this.x;
                d26.N(obj);
                leg.g0(((qza) this.y).I.a, "Collection observer failed; keeping the last shelf", th);
                return woiVar;
            case 4:
                Set set = (Set) this.x;
                Set set2 = (Set) this.y;
                d26.N(obj);
                return new k3b(ayc.m0(set), ayc.m0(set2));
            case 5:
                v2 v2Var3 = (v2) this.x;
                List list = (List) this.y;
                d26.N(obj);
                v2Var3.getClass();
                list.getClass();
                HashSet hashSet = new HashSet();
                for (Object obj3 : list) {
                    if (!xcg.X0((String) obj3)) {
                        hashSet.add(obj3);
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                for (Object obj4 : v2Var3) {
                    nx4 nx4Var = (nx4) obj4;
                    if (!xcg.X0(nx4Var.f) && hashSet.contains(nx4Var.f)) {
                        arrayList3.add(obj4);
                    }
                }
                HashSet hashSet2 = new HashSet();
                int size2 = arrayList3.size();
                while (i < size2) {
                    Object obj5 = arrayList3.get(i);
                    i++;
                    hashSet2.add(Integer.valueOf(((nx4) obj5).a));
                }
                return hashSet2;
            case 6:
                Throwable th2 = (Throwable) this.x;
                d26.N(obj);
                z3e z3eVar = (z3e) this.y;
                leg.g0(z3eVar.t.a, bjb.p("Local history stream failed for ", z3eVar.v), th2);
                z3eVar.P = null;
                n5g n5gVar = z3eVar.J;
                do {
                    value = n5gVar.getValue();
                } while (!n5gVar.i(value, p2e.a((p2e) value, false, false, gk7.L(th2), null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, 0, false, null, null, false, false, null, false, null, null, false, null, null, null, -10, 16383)));
                return woiVar;
            case 7:
                Throwable th3 = (Throwable) this.x;
                d26.N(obj);
                bze bzeVar = (bze) this.y;
                leg.X0(bzeVar.Y.a, null, cg5.n("observeIsCaughtUp failed for backendId=", bzeVar.F, ": ", th3.getMessage()), false);
                return woiVar;
            case 8:
                Map map = (Map) this.x;
                List list2 = (List) this.y;
                d26.N(obj);
                LinkedHashMap linkedHashMap = new LinkedHashMap(kk8.Q(map.size()));
                for (Map.Entry entry : map.entrySet()) {
                    Object key = entry.getKey();
                    int iIntValue = ((Number) entry.getKey()).intValue();
                    h0e h0eVar = (h0e) entry.getValue();
                    linkedHashMap.put(key, new h0e(h0eVar.a, h0eVar.b, h0eVar.c, list2.contains(new Integer(iIntValue)), h0eVar.e, h0eVar.f, h0eVar.g, h0eVar.h, h0eVar.i));
                }
                return linkedHashMap;
            case 9:
                nxe nxeVar = (nxe) this.x;
                v30 v30Var = (v30) this.y;
                d26.N(obj);
                cte cteVar = nxeVar.d;
                return (cteVar == null || !cteVar.q) ? nxeVar : nxe.a(nxeVar, false, false, null, cte.a(cteVar, null, q6e.R(v30Var, cteVar.b, cteVar.C), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -3, 31), null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -9, -1, -1, 67108863);
            case 10:
                dtg dtgVar = (dtg) this.x;
                nqc nqcVar = (nqc) this.y;
                d26.N(obj);
                if (!(nqcVar instanceof lqc) || !(dtgVar instanceof ctg)) {
                    return dtgVar;
                }
                lqc lqcVar = (lqc) nqcVar;
                return ctg.a((ctg) dtgVar, new kqc(lqcVar.a, lqcVar.b));
            case 11:
                ls9 ls9Var = (ls9) this.x;
                Integer num = (Integer) this.y;
                d26.N(obj);
                return new jbg(ls9Var, num);
            default:
                List list3 = (List) this.x;
                d26.N(obj);
                vl2.x0((ArrayList) this.y, list3);
                return woiVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b9(int i, ja3 ja3Var, byte b) {
        super(i, ja3Var);
        this.w = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b9(byte b) {
        super(3, null);
        this.w = b;
    }
}
