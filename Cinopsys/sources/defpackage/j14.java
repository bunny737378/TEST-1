package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class j14 {
    public static final j14 c = new j14(0, 0);
    public final long a;
    public final long b;

    public j14(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final long a() {
        return this.b;
    }

    public final long b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof j14) {
            j14 j14Var = (j14) obj;
            return a57.b(this.a, j14Var.a) && this.b == j14Var.b;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }
}
