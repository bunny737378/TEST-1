package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class dd3 {
    public final Map a;
    public final List b;

    public dd3(List list, Map map) {
        map.getClass();
        this.a = map;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dd3)) {
            return false;
        }
        dd3 dd3Var = (dd3) obj;
        return e77.i(this.a, dd3Var.a) && e77.i(this.b, dd3Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        List list = this.b;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        return "Counted(values=" + this.a + ", longHauls=" + this.b + ")";
    }
}
