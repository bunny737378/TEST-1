package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class cck {
    public final long a;
    public final long b;

    public cck(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && cck.class.equals(obj.getClass())) {
            cck cckVar = (cck) obj;
            if (cckVar.a == this.a && cckVar.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return cg5.q(bjb.u(this.a, "PeriodicityInfo{repeatIntervalMillis=", ", flexIntervalMillis="), this.b, "}");
    }
}
