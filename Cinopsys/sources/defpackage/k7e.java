package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class k7e {
    public final y66 a;
    public final long b;
    public final j7e c;
    public final boolean d;

    public k7e(y66 y66Var, long j, j7e j7eVar, boolean z) {
        this.a = y66Var;
        this.b = j;
        this.c = j7eVar;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k7e)) {
            return false;
        }
        k7e k7eVar = (k7e) obj;
        return this.a == k7eVar.a && rma.c(this.b, k7eVar.b) && this.c == k7eVar.c && this.d == k7eVar.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + ((this.c.hashCode() + bjb.d(this.a.hashCode() * 31, 31, this.b)) * 31);
    }

    public final String toString() {
        return "SelectionHandleInfo(handle=" + this.a + ", position=" + rma.k(this.b) + ", anchor=" + this.c + ", visible=" + this.d + ")";
    }
}
