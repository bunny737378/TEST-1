package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class rza {
    public final i23 a = new i23();

    public final Set a(dlc dlcVar, wv0 wv0Var, long j) {
        int i;
        wv0Var.getClass();
        gu3 gu3Var = gu3.a;
        long jA = gu3.A() - j;
        Set setEntrySet = ((Map) this.a.a.get()).entrySet();
        ArrayList arrayList = new ArrayList();
        Iterator it = setEntrySet.iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            Map.Entry entry = (Map.Entry) next;
            if (edg.E0((String) entry.getKey(), dlcVar.name() + ":" + wv0Var.name() + ":", false) && ((Number) entry.getValue()).longValue() >= jA) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            String str = (String) ((Map.Entry) obj).getKey();
            arrayList2.add(xcg.r1(str, dlcVar.name() + ":" + wv0Var.name() + ":", str));
        }
        return ql2.D1(arrayList2);
    }

    public final void b(dlc dlcVar, wv0 wv0Var, List list) {
        dlcVar.getClass();
        list.getClass();
        if (list.isEmpty()) {
            return;
        }
        gu3 gu3Var = gu3.a;
        long jA = gu3.A();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            this.a.g(dlcVar.name() + ":" + wv0Var.name() + ":" + str, Long.valueOf(jA));
        }
    }
}
