package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class o93 extends ojg implements vt5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ List x;
    public /* synthetic */ Set y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o93() {
        super(3, null);
        this.w = (byte) 4;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.w;
        woi woiVar = woi.a;
        byte b2 = 3;
        switch (b) {
            case 0:
                o93 o93Var = new o93(b2, (ja3) obj3, (byte) 0);
                o93Var.x = (List) obj;
                o93Var.y = (Set) obj2;
                return o93Var.x(woiVar);
            case 1:
                o93 o93Var2 = new o93(b2, (ja3) obj3, (byte) 1);
                o93Var2.x = (List) obj;
                o93Var2.y = (Set) obj2;
                return o93Var2.x(woiVar);
            case 2:
                o93 o93Var3 = new o93(b2, (ja3) obj3, (byte) 2);
                o93Var3.x = (List) obj;
                o93Var3.y = (Set) obj2;
                return o93Var3.x(woiVar);
            case 3:
                o93 o93Var4 = new o93(b2, (ja3) obj3, b2);
                o93Var4.x = (List) obj;
                o93Var4.y = (Set) obj2;
                return o93Var4.x(woiVar);
            default:
                o93 o93Var5 = new o93(b2, (ja3) obj3, (byte) 4);
                o93Var5.y = (Set) obj;
                o93Var5.x = (List) obj2;
                return o93Var5.x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        switch (this.w) {
            case 0:
                List list = this.x;
                Set set = this.y;
                d26.N(obj);
                return new k3b(list, set);
            case 1:
                List list2 = this.x;
                Set set2 = this.y;
                ArrayList arrayListV = tb2.v(obj);
                for (Object obj2 : list2) {
                    if (!set2.contains((uc) obj2)) {
                        arrayListV.add(obj2);
                    }
                }
                return arrayListV;
            case 2:
                List list3 = this.x;
                Set set3 = this.y;
                d26.N(obj);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj3 : list3) {
                    Integer num = new Integer(((sgc) obj3).a);
                    Object objV = linkedHashMap.get(num);
                    if (objV == null) {
                        objV = cg5.v(linkedHashMap, num);
                    }
                    ((List) objV).add(obj3);
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(kk8.Q(linkedHashMap.size()));
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    Object key = entry.getKey();
                    int i = 0;
                    List listN1 = ql2.n1((List) entry.getValue(), v76.y(new uw(set3, (byte) 8), tw.L));
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj4 : listN1) {
                        if (hashSet.add(new Integer(((sgc) obj4).b))) {
                            arrayList.add(obj4);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj5 = arrayList.get(i);
                        i++;
                        arrayList2.add("https://image.tmdb.org/t/p/w92" + ((sgc) obj5).c);
                    }
                    linkedHashMap2.put(key, ayc.h0(arrayList2));
                }
                return ayc.l0(linkedHashMap2);
            case 3:
                List list4 = this.x;
                Set set4 = this.y;
                ArrayList arrayListV2 = tb2.v(obj);
                for (Object obj6 : list4) {
                    if (!set4.contains((uc) obj6)) {
                        arrayListV2.add(obj6);
                    }
                }
                return arrayListV2;
            default:
                Set set5 = this.y;
                List list5 = this.x;
                d26.N(obj);
                return new k3b(set5, list5);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o93(int i, ja3 ja3Var, byte b) {
        super(i, ja3Var);
        this.w = b;
    }
}
