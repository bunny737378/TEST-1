package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class txf {
    public final uxf a;
    public final i1g b;

    public txf(uxf uxfVar, i1g i1gVar) {
        uxfVar.getClass();
        i1gVar.getClass();
        this.a = uxfVar;
        this.b = i1gVar;
    }

    public static txf a(txf txfVar, uxf uxfVar, i1g i1gVar, int i) {
        if ((i & 1) != 0) {
            uxfVar = txfVar.a;
        }
        if ((i & 2) != 0) {
            i1gVar = txfVar.b;
        }
        txfVar.getClass();
        uxfVar.getClass();
        i1gVar.getClass();
        return new txf(uxfVar, i1gVar);
    }

    public final i1g b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof txf)) {
            return false;
        }
        txf txfVar = (txf) obj;
        return this.a == txfVar.a && this.b == txfVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "SmartListsFilterState(sortOption=" + this.a + ", sortDirection=" + this.b + ")";
    }
}
