package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class hi4 {
    public final long a;
    public final String b;
    public final int c;
    public final long d;

    public hi4(int i, long j, long j2, String str) {
        this.a = j;
        this.b = str;
        this.c = i;
        this.d = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hi4)) {
            return false;
        }
        hi4 hi4Var = (hi4) obj;
        return this.a == hi4Var.a && e77.i(this.b, hi4Var.b) && this.c == hi4Var.c && this.d == hi4Var.d;
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        String str = this.b;
        return Long.hashCode(this.d) + bjb.b(this.c, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbJ = ee6.j(this.a, "DriveAttemptStatus(lastAttemptAt=", ", lastResult=", this.b);
        sbJ.append(", consecutiveFailures=");
        sbJ.append(this.c);
        sbJ.append(", lastNotifiedAt=");
        return cg5.q(sbJ, this.d, ")");
    }
}
