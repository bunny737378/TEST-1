package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class y8k {
    public final int a;
    public long b;
    public long c;

    public y8k(int i) {
        this.a = i;
    }

    public static void b(y8k y8kVar, long j, long j2, int i) {
        if ((i & 1) != 0) {
            j = 0;
        }
        if ((i & 2) != 0) {
            j2 = 0;
        }
        synchronized (y8kVar) {
            try {
                if (j < 0) {
                    throw new IllegalStateException("Check failed.");
                }
                if (j2 < 0) {
                    throw new IllegalStateException("Check failed.");
                }
                long j3 = y8kVar.b + j;
                y8kVar.b = j3;
                long j4 = y8kVar.c + j2;
                y8kVar.c = j4;
                if (j4 > j3) {
                    throw new IllegalStateException("Check failed.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized long a() {
        return this.b - this.c;
    }

    public final String toString() {
        return "WindowCounter(streamId=" + this.a + ", total=" + this.b + ", acknowledged=" + this.c + ", unacknowledged=" + a() + ')';
    }
}
