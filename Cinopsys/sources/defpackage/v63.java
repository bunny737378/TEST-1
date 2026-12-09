package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class v63 {
    public final int a;
    public final long b;
    public final w63 c;
    public final z8a d;

    public v63(int i, long j, w63 w63Var, z8a z8aVar) {
        this.a = i;
        this.b = j;
        this.c = w63Var;
        this.d = z8aVar;
    }

    public final int a() {
        return this.a;
    }

    public final z8a b() {
        return this.d;
    }

    public final w63 c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v63)) {
            return false;
        }
        v63 v63Var = (v63) obj;
        return this.a == v63Var.a && this.b == v63Var.b && this.c == v63Var.c && e77.i(this.d, v63Var.d);
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + bjb.d(Integer.hashCode(this.a) * 31, 31, this.b)) * 31;
        z8a z8aVar = this.d;
        return iHashCode + (z8aVar == null ? 0 : z8aVar.hashCode());
    }

    public final String toString() {
        return "ContentCaptureEvent(id=" + this.a + ", timestamp=" + this.b + ", type=" + this.c + ", structureCompat=" + this.d + ")";
    }
}
