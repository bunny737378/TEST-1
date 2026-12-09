package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class eyb {
    public static final List a;
    public static final List b;

    static {
        cyb cybVar = cyb.J;
        cyb cybVar2 = cyb.K;
        cyb cybVar3 = cyb.u;
        cyb cybVar4 = cyb.v;
        cyb cybVar5 = cyb.w;
        cyb cybVar6 = cyb.x;
        cyb cybVar7 = cyb.F;
        cyb cybVar8 = cyb.D;
        a = bn1.O(cybVar3, cybVar4, cybVar5, cybVar6, cybVar7, cybVar8, cyb.y, cyb.z, cyb.A, cyb.B, cyb.C, cyb.E, cyb.G, cyb.I, cybVar, cybVar2);
        b = bn1.O(cybVar3, cybVar4, cybVar5, cybVar6, cybVar7, cybVar8);
    }

    public static final Set a(String str) {
        Object next;
        if (str == null || xcg.X0(str)) {
            return tp4.q;
        }
        List<String> listM1 = xcg.m1(str, new String[]{","}, 6);
        ArrayList arrayList = new ArrayList();
        for (String str2 : listM1) {
            Iterator it = a.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!((cyb) next).q.equals(xcg.y1(str2).toString()));
            cyb cybVar = (cyb) next;
            if (cybVar != null) {
                arrayList.add(cybVar);
            }
        }
        return ql2.D1(arrayList);
    }

    public static final List b(String str) {
        Object next;
        List list = a;
        if (str == null || xcg.X0(str)) {
            return list;
        }
        List listM1 = xcg.m1(str, new String[]{","}, 6);
        ArrayList arrayList = new ArrayList();
        Iterator it = listM1.iterator();
        while (true) {
            Object obj = null;
            if (!it.hasNext()) {
                break;
            }
            String str2 = (String) it.next();
            for (Object obj2 : list) {
                if (((cyb) obj2).q.equals(xcg.y1(str2).toString())) {
                    obj = obj2;
                    break;
                }
            }
            cyb cybVar = (cyb) obj;
            if (cybVar != null) {
                arrayList.add(cybVar);
            }
        }
        ArrayList arrayList2 = new ArrayList(ql2.y1(ql2.C1(arrayList)));
        boolean zIsEmpty = arrayList2.isEmpty();
        List list2 = b;
        int i = 0;
        if (zIsEmpty) {
            arrayList2.removeAll(list2);
            arrayList2.addAll(0, list2);
            break;
        }
        int size = arrayList2.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                arrayList2.removeAll(list2);
                arrayList2.addAll(0, list2);
                break;
            }
            Object obj3 = arrayList2.get(i2);
            i2++;
            cyb cybVar2 = (cyb) obj3;
            if (list2.contains(cybVar2) && cybVar2 != cyb.F) {
                break;
            }
        }
        for (Object obj4 : list) {
            int i3 = i + 1;
            if (i < 0) {
                bn1.b0();
                throw null;
            }
            cyb cybVar3 = (cyb) obj4;
            if (!arrayList2.contains(cybVar3)) {
                Iterator it2 = ql2.G0(list, i3).iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!arrayList2.contains((cyb) next));
                cyb cybVar4 = (cyb) next;
                arrayList2.add(cybVar4 == null ? arrayList2.size() : arrayList2.indexOf(cybVar4), cybVar3);
            }
            i = i3;
        }
        return arrayList2;
    }
}
