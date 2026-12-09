package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class stc {
    public final int a;
    public final Map b;

    public stc(int i, Map map) {
        this.a = i;
        this.b = map;
    }

    public final Map a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof stc)) {
            return false;
        }
        stc stcVar = (stc) obj;
        return this.a == stcVar.a && e77.i(this.b, stcVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "RatingDistribution(total=" + this.a + ", distribution=" + this.b + ")";
    }

    public /* synthetic */ stc() {
        this(0, np4.q);
    }
}
