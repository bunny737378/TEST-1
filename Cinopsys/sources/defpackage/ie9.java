package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class ie9 extends ojg implements wt5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public /* synthetic */ Object y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ie9(int i, ja3 ja3Var, byte b) {
        super(i, ja3Var);
        this.w = b;
    }

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.w;
        woi woiVar = woi.a;
        int i = 4;
        switch (b) {
            case 0:
                ie9 ie9Var = new ie9(i, (ja3) obj4, (byte) 0);
                ie9Var.x = (List) obj;
                ie9Var.y = (List) obj2;
                ie9Var.z = (List) obj3;
                return ie9Var.x(woiVar);
            default:
                ie9 ie9Var2 = new ie9(i, (ja3) obj4, (byte) 1);
                ie9Var2.x = (fn3) obj;
                ie9Var2.y = (fn3) obj2;
                ie9Var2.z = (fn3) obj3;
                return ie9Var2.x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        int i;
        int i2;
        switch (this.w) {
            case 0:
                List list = (List) this.x;
                List list2 = (List) this.y;
                List<st4> list3 = (List) this.z;
                d26.N(obj);
                int iQ = kk8.Q(rl2.t0(list2, 10));
                if (iQ < 16) {
                    iQ = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iQ);
                for (Object obj2 : list2) {
                    linkedHashMap.put(((tt4) obj2).a, obj2);
                }
                int iQ2 = kk8.Q(rl2.t0(list3, 10));
                if (iQ2 < 16) {
                    iQ2 = 16;
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(iQ2);
                for (st4 st4Var : list3) {
                    linkedHashMap2.put(st4Var.a, new Integer(st4Var.b));
                }
                int iQ3 = kk8.Q(rl2.t0(list, 10));
                if (iQ3 < 16) {
                    iQ3 = 16;
                }
                LinkedHashMap linkedHashMap3 = new LinkedHashMap(iQ3);
                for (Object obj3 : list) {
                    linkedHashMap3.put(((xre) obj3).a, obj3);
                }
                LinkedHashSet linkedHashSetN0 = cce.n0(linkedHashMap3.keySet(), linkedHashMap.keySet());
                int iQ4 = kk8.Q(rl2.t0(linkedHashSetN0, 10));
                LinkedHashMap linkedHashMap4 = new LinkedHashMap(iQ4 >= 16 ? iQ4 : 16);
                Iterator it = linkedHashSetN0.iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    jsh jshVar = jsh.q;
                    if (!zHasNext) {
                        LinkedHashMap linkedHashMap5 = new LinkedHashMap();
                        for (Map.Entry entry : linkedHashMap4.entrySet()) {
                            if (((jsh) entry.getValue()) != jshVar) {
                                linkedHashMap5.put(entry.getKey(), entry.getValue());
                            }
                        }
                        return linkedHashMap5;
                    }
                    Object next = it.next();
                    String str = (String) next;
                    xre xreVar = (xre) linkedHashMap3.get(str);
                    tt4 tt4Var = (tt4) linkedHashMap.get(str);
                    Integer num = (Integer) linkedHashMap2.get(str);
                    boolean z = false;
                    int iIntValue = num != null ? num.intValue() : 0;
                    if (tt4Var != null) {
                        i2 = tt4Var.b;
                        i = tt4Var.c;
                    } else {
                        i = 0;
                        i2 = 0;
                    }
                    boolean z2 = xreVar != null && xreVar.b;
                    if (xreVar != null) {
                        boolean z3 = xreVar.c;
                    }
                    boolean z4 = i2 > 0;
                    if (iIntValue > 0 && i >= iIntValue) {
                        z = true;
                    }
                    if (z4 && !z) {
                        jshVar = jsh.u;
                    } else if (z) {
                        jshVar = jsh.v;
                    } else if (z2) {
                        jshVar = jsh.t;
                    }
                    linkedHashMap4.put(next, jshVar);
                }
                break;
            default:
                fn3 fn3Var = (fn3) this.x;
                fn3 fn3Var2 = (fn3) this.y;
                fn3 fn3Var3 = (fn3) this.z;
                d26.N(obj);
                if (fn3Var == null) {
                    return fn3Var2 == null ? fn3Var3 : fn3Var2;
                }
                return fn3Var;
        }
    }
}
