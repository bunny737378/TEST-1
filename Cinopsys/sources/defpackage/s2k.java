package defpackage;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class s2k {
    public final LinkedHashMap a;
    public final LinkedHashSet b;

    public s2k(LinkedHashMap linkedHashMap, LinkedHashSet linkedHashSet) {
        linkedHashMap.getClass();
        linkedHashSet.getClass();
        this.a = linkedHashMap;
        this.b = linkedHashSet;
    }

    public final Map a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s2k)) {
            return false;
        }
        s2k s2kVar = (s2k) obj;
        return this.a.equals(s2kVar.a) && this.b.equals(s2kVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Resolution(resolved=" + this.a + ", unresolvable=" + this.b + ")";
    }
}
