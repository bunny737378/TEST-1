package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class rq4 {
    public final long a;
    public final int b;
    public final int c;
    public final long d;
    public final String e;
    public final long f;

    static {
        new rq4(0L, 0, 0, 0L, "", 0L);
    }

    public rq4(long j, int i, int i2, long j2, String str, long j3) {
        this.a = j;
        this.b = i;
        this.c = i2;
        this.d = j2;
        this.e = str;
        this.f = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rq4)) {
            return false;
        }
        rq4 rq4Var = (rq4) obj;
        return this.a == rq4Var.a && this.b == rq4Var.b && this.c == rq4Var.c && this.d == rq4Var.d && this.e.equals(rq4Var.e) && this.f == rq4Var.f;
    }

    public final int hashCode() {
        return Long.hashCode(this.f) + bjb.e(bjb.d(bjb.b(this.c, bjb.b(this.b, Long.hashCode(this.a) * 31, 31), 31), 31, this.d), 31, this.e);
    }

    public final String toString() {
        StringBuilder sbP = fk2.p(this.b, this.a, "EngagementData(installTimestamp=", ", sessionCount=");
        sbP.append(", totalActionsCount=");
        sbP.append(this.c);
        sbP.append(", lastReviewPromptTimestamp=");
        sbP.append(this.d);
        sbP.append(", lastReviewPromptVersion=");
        sbP.append(this.e);
        sbP.append(", lastSupportPromptTimestamp=");
        sbP.append(this.f);
        sbP.append(")");
        return sbP.toString();
    }
}
