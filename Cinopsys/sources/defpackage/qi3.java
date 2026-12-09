package defpackage;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qi3 extends hh implements vt5 {
    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        wh9 wh9Var;
        List<rk3> list = (List) obj;
        Set set = (Set) obj2;
        ((ri3) this.q).getClass();
        ri3 ri3Var = ri3.a;
        list.getClass();
        set.getClass();
        int iQ = kk8.Q(rl2.t0(list, 10));
        if (iQ < 16) {
            iQ = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iQ);
        for (rk3 rk3Var : list) {
            linkedHashMap.put(ri3.a(rk3Var.f(), rk3Var.e(), rk3Var.c()), new mi3(rk3Var.b(), rk3Var.a()));
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
        for (rk3 rk3Var2 : list) {
            if (set.contains(Integer.valueOf(rk3Var2.f()))) {
                int iOrdinal = rk3Var2.e().ordinal();
                if (iOrdinal == 0) {
                    wh9Var = wh9.u;
                } else if (iOrdinal == 1) {
                    wh9Var = wh9.t;
                }
                String strA = ri3.a(rk3Var2.f(), wh9Var, rk3Var2.c());
                if (!linkedHashMap2.containsKey(strA)) {
                    linkedHashMap2.put(strA, new mi3(rk3Var2.b(), rk3Var2.a()));
                }
            }
        }
        return linkedHashMap2;
    }
}
