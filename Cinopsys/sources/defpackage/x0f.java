package defpackage;

import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class x0f {
    public final ArrayList a;
    public final ArrayList b;
    public final Map c;

    public x0f(ArrayList arrayList, ArrayList arrayList2, Map map) {
        this.a = arrayList;
        this.b = arrayList2;
        this.c = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x0f)) {
            return false;
        }
        x0f x0fVar = (x0f) obj;
        return this.a.equals(x0fVar.a) && this.b.equals(x0fVar.b) && this.c.equals(x0fVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ee6.g(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "ShowRatingsChart(points=" + this.a + ", bands=" + this.b + ", seasonOrigins=" + this.c + ")";
    }
}
