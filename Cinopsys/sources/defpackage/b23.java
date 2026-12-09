package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class b23 implements np5 {
    public final ArrayList a;

    public b23(ArrayList arrayList) {
        this.a = arrayList;
    }

    @Override // defpackage.np5
    public c23 a() {
        ArrayList arrayList = this.a;
        ArrayList arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            arrayList2.add(((pca) obj).a());
        }
        return arrayList2.size() == 1 ? (c23) ql2.k1(arrayList2) : new c23();
    }

    @Override // defpackage.np5
    public v4b b() {
        ArrayList arrayList = this.a;
        ArrayList arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            arrayList2.add(((pca) obj).b());
        }
        return k2a.u(arrayList2);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b23) {
            return this.a.equals(((b23) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return tb2.p(new StringBuilder("ConcatenatedFormatStructure("), ql2.R0(this.a, ", ", null, null, null, 62), ')');
    }
}
