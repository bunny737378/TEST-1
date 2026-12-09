package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class erb {
    public final LinkedHashMap a;
    public final List b;
    public final LinkedHashMap c;
    public final List d;
    public final List e;
    public final List f;

    public erb(LinkedHashMap linkedHashMap, List list, LinkedHashMap linkedHashMap2, List list2, List list3, List list4) {
        this.a = linkedHashMap;
        this.b = list;
        this.c = linkedHashMap2;
        this.d = list2;
        this.e = list3;
        this.f = list4;
    }

    public final int a() {
        Iterator it = this.a.values().iterator();
        int size = 0;
        int size2 = 0;
        while (it.hasNext()) {
            size2 += ((List) it.next()).size();
        }
        Iterator it2 = this.b.iterator();
        int size3 = 0;
        while (it2.hasNext()) {
            size3 += ((List) ((k3b) it2.next()).t).size();
        }
        int i = size2 + size3;
        Iterator it3 = this.c.values().iterator();
        while (it3.hasNext()) {
            size += ((List) it3.next()).size();
        }
        return this.f.size() + this.e.size() + this.d.size() + i + size;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof erb)) {
            return false;
        }
        erb erbVar = (erb) obj;
        return this.a.equals(erbVar.a) && this.b.equals(erbVar.b) && this.c.equals(erbVar.c) && this.d.equals(erbVar.d) && this.e.equals(erbVar.e) && this.f.equals(erbVar.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + bjb.f(bjb.f((this.c.hashCode() + bjb.f(this.a.hashCode() * 31, 31, this.b)) * 31, 31, this.d), 31, this.e);
    }

    public final String toString() {
        return "PrioritizedQueue(standardOps=" + this.a + ", historyOps=" + this.b + ", hiddenOps=" + this.c + ", commentOps=" + this.d + ", noteOps=" + this.e + ", scrobbleStopOps=" + this.f + ")";
    }
}
