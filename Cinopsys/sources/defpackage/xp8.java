package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class xp8 {
    public final List a;
    public final List b;
    public final ArrayList c;

    public xp8(List list, List list2) {
        this.a = list;
        this.b = list2;
        ArrayList arrayListF1 = ql2.f1(list, list2);
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        int size = arrayListF1.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListF1.get(i);
            i++;
            if (hashSet.add(((nu8) obj).a)) {
                arrayList.add(obj);
            }
        }
        this.c = arrayList;
    }

    public final ArrayList a() {
        return this.c;
    }

    public final List b() {
        return this.b;
    }

    public final List c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xp8)) {
            return false;
        }
        xp8 xp8Var = (xp8) obj;
        return e77.i(this.a, xp8Var.a) && e77.i(this.b, xp8Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Catalogue(popular=" + this.a + ", curated=" + this.b + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ xp8() {
        mp4 mp4Var = mp4.q;
        this(mp4Var, mp4Var);
    }
}
