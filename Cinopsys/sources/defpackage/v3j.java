package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class v3j {
    public final List a;
    public final List b;

    public v3j(List list, List list2) {
        this.a = list;
        this.b = list2;
    }

    public final List a() {
        return this.a;
    }

    public final List b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v3j)) {
            return false;
        }
        v3j v3jVar = (v3j) obj;
        return this.a.equals(v3jVar.a) && this.b.equals(v3jVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "WatchedOrphanClassification(fullClearIds=" + this.a + ", mixedIds=" + this.b + ")";
    }
}
