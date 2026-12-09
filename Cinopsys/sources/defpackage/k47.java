package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class k47 {
    public final long a;

    public static long a(int i, int i2) {
        return (((long) i) << 32) | (((long) i2) & 4294967295L);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof k47) {
            return this.a == ((k47) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        long j = this.a;
        return cg5.j((int) (j >> 32), (int) (j & 4294967295L), "(", ", ", ")");
    }
}
