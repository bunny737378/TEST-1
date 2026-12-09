package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class i33 {
    /* JADX WARN: Multi-variable type inference failed */
    public static wa7 a(wa7 wa7Var) {
        if (!(wa7Var instanceof pb7)) {
            if (!(wa7Var instanceof ja7)) {
                return wa7Var;
            }
            Iterable<wa7> iterable = (Iterable) wa7Var;
            ArrayList arrayList = new ArrayList(rl2.t0(iterable, 10));
            for (wa7 wa7Var2 : iterable) {
                j33.Companion.getClass();
                arrayList.add(a(wa7Var2));
            }
            return new ja7(arrayList);
        }
        List<Map.Entry> listN1 = ql2.n1(((pb7) wa7Var).q.entrySet(), new uoa((byte) 4));
        int iQ = kk8.Q(rl2.t0(listN1, 10));
        if (iQ < 16) {
            iQ = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iQ);
        for (Map.Entry entry : listN1) {
            Object key = entry.getKey();
            i33 i33Var = j33.Companion;
            wa7 wa7Var3 = (wa7) entry.getValue();
            i33Var.getClass();
            linkedHashMap.put(key, a(wa7Var3));
        }
        return new pb7(linkedHashMap);
    }

    public final id7 serializer() {
        return k33.a;
    }
}
