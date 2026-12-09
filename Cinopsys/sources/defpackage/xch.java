package defpackage;

import java.util.LinkedHashMap;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class xch {
    public final Set a;
    public final long b;
    public final long c;
    public final LinkedHashMap d;

    public xch(Set set, long j, long j2, LinkedHashMap linkedHashMap) {
        this.a = set;
        this.b = j;
        this.c = j2;
        this.d = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xch)) {
            return false;
        }
        xch xchVar = (xch) obj;
        return this.a.equals(xchVar.a) && this.b == xchVar.b && this.c == xchVar.c && this.d.equals(xchVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + bjb.d(bjb.d(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TipState(retired=");
        sb.append(this.a);
        sb.append(", lastShownAt=");
        sb.append(this.b);
        bjb.B(sb, ", firstOpenAt=", this.c, ", counters=");
        sb.append(this.d);
        sb.append(")");
        return sb.toString();
    }
}
