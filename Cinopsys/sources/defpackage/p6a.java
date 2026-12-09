package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class p6a extends q6a {
    public final b6a a;
    public final int b;

    public p6a(b6a b6aVar, int i) {
        b6aVar.getClass();
        this.a = b6aVar;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || p6a.class != obj.getClass()) {
            return false;
        }
        p6a p6aVar = (p6a) obj;
        return this.b == p6aVar.b && e77.i(this.a, p6aVar.a);
    }

    public final int hashCode() {
        return this.a.hashCode() + (this.b * 31);
    }

    public final String toString() {
        return "InProgress(latestEvent=" + this.a + ", direction=" + this.b + ")";
    }
}
