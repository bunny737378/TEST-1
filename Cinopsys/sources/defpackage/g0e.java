package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class g0e {
    public final int a;
    public final int b;

    public g0e(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final int a() {
        return this.a;
    }

    public final int b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g0e)) {
            return false;
        }
        g0e g0eVar = (g0e) obj;
        return this.a == g0eVar.a && this.b == g0eVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return cg5.j(this.a, this.b, "SeasonUnwatchedCount(seasonNumber=", ", unwatchedCount=", ")");
    }
}
