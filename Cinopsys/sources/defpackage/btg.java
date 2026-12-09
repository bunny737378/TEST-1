package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class btg implements dtg {
    public final int a;
    public final int b;
    public final long c;

    public btg(int i, int i2, long j) {
        this.a = i;
        this.b = i2;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof btg)) {
            return false;
        }
        btg btgVar = (btg) obj;
        return this.a == btgVar.a && this.b == btgVar.b && this.c == btgVar.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + bjb.b(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return cg5.q(cg5.s(this.a, this.b, "RefreshFinished(updated=", ", failed=", ", atEpochMs="), this.c, ")");
    }
}
