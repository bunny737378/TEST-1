package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class t4g implements b30 {
    public final id5 a;
    public final long b;

    public t4g(id5 id5Var, long j) {
        this.a = id5Var;
        this.b = j;
    }

    @Override // defpackage.b30
    public final dxi a(zji zjiVar) {
        return new u4g(this.a.a(zjiVar), this.b);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof t4g)) {
            return false;
        }
        t4g t4gVar = (t4g) obj;
        return t4gVar.b == this.b && e77.i(t4gVar.a, this.a);
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }
}
