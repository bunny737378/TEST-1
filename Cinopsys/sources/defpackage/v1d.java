package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class v1d {
    public final int a;
    public final int b;
    public final int c;
    public final boolean d;

    public v1d(int i, int i2, int i3, boolean z) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v1d)) {
            return false;
        }
        v1d v1dVar = (v1d) obj;
        return this.a == v1dVar.a && this.b == v1dVar.b && this.c == v1dVar.c && this.d == v1dVar.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + bjb.b(this.c, bjb.b(this.b, Integer.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbS = cg5.s(this.a, this.b, "RefreshResult(refreshed=", ", skipped=", ", failed=");
        sbS.append(this.c);
        sbS.append(", needsRetry=");
        sbS.append(this.d);
        sbS.append(")");
        return sbS.toString();
    }
}
