package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class p1g {
    public final long a;
    public final boolean b;

    public p1g(long j, boolean z) {
        this.a = j;
        this.b = z;
    }

    public final long a() {
        return this.a;
    }

    public final boolean b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p1g)) {
            return false;
        }
        p1g p1gVar = (p1g) obj;
        return this.a == p1gVar.a && this.b == p1gVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CachedResult(timestampMs=");
        sb.append(this.a);
        sb.append(", isHealthy=");
        return bvc.l(sb, this.b, ')');
    }
}
