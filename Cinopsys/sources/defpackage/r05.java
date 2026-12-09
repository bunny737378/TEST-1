package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class r05 {
    public final long a;
    public final long b;

    public r05(long j, long j2) {
        if (j2 == 0) {
            this.a = 0L;
            this.b = 1L;
        } else {
            this.a = j;
            this.b = j2;
        }
    }

    public final double a() {
        return this.a / this.b;
    }

    public final String toString() {
        return this.a + "/" + this.b;
    }
}
