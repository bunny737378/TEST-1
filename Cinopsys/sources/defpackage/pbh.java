package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class pbh {
    public final long a;
    public final long b;
    public final long c;

    public pbh() {
        xw2 xw2Var = uk4.t;
        yk4 yk4Var = yk4.SECONDS;
        long jD0 = bki.d0(45, yk4Var);
        long jD1 = bki.d0(5, yk4Var);
        long jD2 = bki.d0(5, yk4Var);
        this.a = jD0;
        this.b = jD1;
        this.c = jD2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pbh)) {
            return false;
        }
        pbh pbhVar = (pbh) obj;
        long j = pbhVar.a;
        xw2 xw2Var = uk4.t;
        return this.a == j && this.b == pbhVar.b && this.c == pbhVar.c;
    }

    public final int hashCode() {
        xw2 xw2Var = uk4.t;
        return bgd.L.hashCode() + bjb.d(bjb.d(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        return "TimeoutOptions(initialTimeout=" + ((Object) uk4.j(this.a)) + ", additionalTime=" + ((Object) uk4.j(this.b)) + ", idleTimeout=" + ((Object) uk4.j(this.c)) + ", timeSource=" + bgd.L + ')';
    }
}
