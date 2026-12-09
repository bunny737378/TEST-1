package defpackage;

import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class iqj {
    public final Set a;
    public final Map b;

    public iqj(Set set, Map map) {
        set.getClass();
        this.a = set;
        this.b = map;
    }

    public final boolean a(Long l) {
        return this.a.contains(String.valueOf(l)) || ql2.E0(this.b.keySet(), l);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iqj)) {
            return false;
        }
        iqj iqjVar = (iqj) obj;
        return e77.i(this.a, iqjVar.a) && this.b.equals(iqjVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Parents(knownIds=" + this.a + ", resolved=" + this.b + ")";
    }
}
