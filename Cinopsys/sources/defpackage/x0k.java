package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class x0k {
    public final r2k a;
    public final z0k b;

    public x0k(r2k r2kVar, z0k z0kVar) {
        r2kVar.getClass();
        this.a = r2kVar;
        this.b = z0kVar;
    }

    public final r2k a() {
        return this.a;
    }

    public final z0k b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x0k)) {
            return false;
        }
        x0k x0kVar = (x0k) obj;
        return e77.i(this.a, x0kVar.a) && this.b.equals(x0kVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Bundle(title=" + this.a + ", tree=" + this.b + ")";
    }
}
