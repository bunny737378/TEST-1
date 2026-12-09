package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class ml2 {
    public final List a;
    public final LinkedHashMap b;
    public final ArrayList c;
    public final List d;

    public ml2(List list, LinkedHashMap linkedHashMap, ArrayList arrayList, List list2) {
        arrayList.getClass();
        list2.getClass();
        this.a = list;
        this.b = linkedHashMap;
        this.c = arrayList;
        this.d = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ml2)) {
            return false;
        }
        ml2 ml2Var = (ml2) obj;
        return this.a.equals(ml2Var.a) && this.b.equals(ml2Var.b) && this.c.equals(ml2Var.c) && e77.i(this.d, ml2Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ee6.g(this.c, (this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31);
    }

    public final String toString() {
        return "CollectionResult(items=" + this.a + ", collectedAtMap=" + this.b + ", showBackendIds=" + this.c + ", movieBackendIds=" + this.d + ")";
    }
}
