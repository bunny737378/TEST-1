package defpackage;

import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class da5 extends ojg implements wt5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public /* synthetic */ Object y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public da5(ia5 ia5Var, ja3 ja3Var) {
        super(4, ja3Var);
        this.w = (byte) 0;
        this.z = ia5Var;
    }

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.w;
        int i = 4;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((Number) obj).intValue();
                da5 da5Var = new da5((ia5) this.z, (ja3) obj4);
                da5Var.x = (String) obj2;
                da5Var.y = (kb0) obj3;
                return da5Var.x(woiVar);
            case 1:
                da5 da5Var2 = new da5(i, (ja3) obj4, (byte) 1);
                da5Var2.x = (List) obj;
                da5Var2.y = (tdb) obj2;
                da5Var2.z = (tdb) obj3;
                return da5Var2.x(woiVar);
            case 2:
                da5 da5Var3 = new da5(i, (ja3) obj4, (byte) 2);
                da5Var3.y = (k3b) obj;
                da5Var3.x = (String) obj2;
                da5Var3.z = (String) obj3;
                return da5Var3.x(woiVar);
            default:
                da5 da5Var4 = new da5(i, (ja3) obj4, (byte) 3);
                da5Var4.y = (List) obj;
                da5Var4.z = (Map) obj2;
                da5Var4.x = (String) obj3;
                return da5Var4.x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        switch (this.w) {
            case 0:
                String str = (String) this.x;
                kb0 kb0Var = (kb0) this.y;
                d26.N(obj);
                return ((ia5) this.z).g(str, kb0Var);
            case 1:
                List list = (List) this.x;
                tdb tdbVar = (tdb) this.y;
                tdb tdbVar2 = (tdb) this.z;
                d26.N(obj);
                list.getClass();
                tdbVar.getClass();
                tdbVar2.getClass();
                HashMap map = new HashMap();
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap(kk8.Q(map.size()));
                        for (Map.Entry entry : map.entrySet()) {
                            Object key = entry.getKey();
                            qne qneVar = (qne) entry.getValue();
                            boolean z = qneVar.d > 0 && !qneVar.e;
                            int i = qneVar.a;
                            int i2 = qneVar.b;
                            Integer numValueOf = Integer.valueOf(qneVar.c);
                            if (!z) {
                                numValueOf = null;
                            }
                            linkedHashMap.put(key, new d78(i, i2, numValueOf, z && qneVar.f));
                        }
                        return linkedHashMap;
                    }
                    s48 s48Var = (s48) it.next();
                    String str2 = s48Var.a;
                    Object qneVar2 = map.get(str2);
                    if (qneVar2 == null) {
                        qneVar2 = new qne();
                        map.put(str2, qneVar2);
                    }
                    qne qneVar3 = (qne) qneVar2;
                    qneVar3.b++;
                    boolean z2 = s48Var.b == wh9.t;
                    String str3 = s48Var.c;
                    if (((jsh) (z2 ? tdbVar.get(str3) : tdbVar2.get(str3))) == jsh.v) {
                        qneVar3.a++;
                    } else if (z2) {
                        qneVar3.d++;
                        Integer num = s48Var.d;
                        if (num != null) {
                            if (num.intValue() <= 0) {
                                num = null;
                            }
                            if (num != null) {
                                qneVar3.c += num.intValue();
                            }
                        }
                        qneVar3.e = true;
                    } else {
                        qneVar3.f = true;
                    }
                }
                break;
            case 2:
                k3b k3bVar = (k3b) this.y;
                String str4 = (String) this.x;
                String str5 = (String) this.z;
                d26.N(obj);
                String str6 = (String) k3bVar.q;
                String str7 = (String) k3bVar.t;
                String strI = str6 != null ? ck7.I(str6) : null;
                List list2 = bu0.h;
                return new oxa(strI, ae0.h(str7), str4, str5);
            default:
                List list3 = (List) this.y;
                Map map2 = (Map) this.z;
                String str8 = (String) this.x;
                d26.N(obj);
                return new iji(list3, map2, str8);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ da5(int i, ja3 ja3Var, byte b) {
        super(i, ja3Var);
        this.w = b;
    }
}
