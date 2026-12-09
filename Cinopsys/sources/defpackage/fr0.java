package defpackage;

import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class fr0 {
    public final evg a;
    public final HashMap b;

    public fr0(evg evgVar, HashMap map) {
        this.a = evgVar;
        this.b = map;
    }

    public final long a(frb frbVar, long j, int i, boolean z) {
        long jC = j - this.a.c();
        gr0 gr0Var = (gr0) this.b.get(frbVar);
        long j2 = z ? 1L : gr0Var.a;
        int i2 = i - 1;
        return Math.min(Math.max((long) (Math.pow(3.0d, i2) * j2 * Math.max(1.0d, 9.210340371976184d / Math.log((j2 > 1 ? j2 : 2L) * ((long) i2)))), jC), gr0Var.b);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof fr0)) {
            return false;
        }
        fr0 fr0Var = (fr0) obj;
        return this.a.equals(fr0Var.a) && this.b.equals(fr0Var.b);
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode();
    }

    public final String toString() {
        return "SchedulerConfig{clock=" + this.a + ", values=" + this.b + "}";
    }
}
