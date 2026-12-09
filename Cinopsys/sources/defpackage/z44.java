package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class z44 {
    public final zbb a;
    public final p4g b;

    public z44(zbb zbbVar, p4g p4gVar) {
        this.a = zbbVar;
        this.b = p4gVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z44)) {
            return false;
        }
        z44 z44Var = (z44) obj;
        return this.a.equals(z44Var.a) && this.b.equals(z44Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Load(key=" + this.a + ", job=" + this.b + ")";
    }
}
