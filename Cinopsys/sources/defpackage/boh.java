package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class boh {
    public static final aoh Companion = new aoh();
    public static final zj7[] c = {null, e77.H(ip7.t, new sjh(29))};
    public final Integer a;
    public final Map b;

    public /* synthetic */ boh(int i, Integer num, Map map) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = num;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = map;
        }
    }

    public final c3j a(String str) {
        boolean z;
        str.getClass();
        Map map = this.b;
        qfh qfhVar = map != null ? (qfh) map.get(str) : null;
        if (qfhVar == null) {
            return new c3j();
        }
        List<ynh> list = qfhVar.c;
        ArrayList arrayList = new ArrayList();
        List list2 = qfhVar.b;
        if (list2 != null) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(new b3j((ynh) it.next(), a3j.q));
            }
        }
        List list3 = qfhVar.e;
        if (list3 != null) {
            Iterator it2 = list3.iterator();
            while (it2.hasNext()) {
                arrayList.add(new b3j((ynh) it2.next(), a3j.t));
            }
        }
        List list4 = qfhVar.f;
        if (list4 != null) {
            Iterator it3 = list4.iterator();
            while (it3.hasNext()) {
                arrayList.add(new b3j((ynh) it3.next(), a3j.u));
            }
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        List<ynh> list5 = qfhVar.d;
        int i = 0;
        if (list5 != null) {
            for (ynh ynhVar : list5) {
                Integer num = ynhVar.b;
                if (!ql2.E0(linkedHashSet, num)) {
                    linkedHashSet.add(Integer.valueOf(num != null ? num.intValue() : 0));
                    if (list != null && !list.isEmpty()) {
                        Iterator it4 = list.iterator();
                        while (true) {
                            if (!it4.hasNext()) {
                                z = false;
                                break;
                            }
                            if (e77.i(((ynh) it4.next()).b, num)) {
                                z = true;
                                break;
                            }
                        }
                    } else {
                        z = false;
                        break;
                    }
                    arrayList.add(new b3j(ynhVar, z ? a3j.x : a3j.v));
                }
            }
        }
        if (list != null) {
            for (ynh ynhVar2 : list) {
                if (!ql2.E0(linkedHashSet, ynhVar2.b)) {
                    Integer num2 = ynhVar2.b;
                    linkedHashSet.add(Integer.valueOf(num2 != null ? num2.intValue() : 0));
                    arrayList.add(new b3j(ynhVar2, a3j.w));
                }
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (hashSet.add(((b3j) obj).a.b)) {
                arrayList2.add(obj);
            }
        }
        return new c3j(arrayList2, qfhVar.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof boh)) {
            return false;
        }
        boh bohVar = (boh) obj;
        return e77.i(this.a, bohVar.a) && e77.i(this.b, bohVar.b);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Map map = this.b;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "TmdbWatchProvidersResponse(id=" + this.a + ", results=" + this.b + ")";
    }
}
