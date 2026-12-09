package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class y9b {
    public static final s9b Companion = new s9b();
    public static final zj7[] e = {null, null, e77.H(ip7.t, new gq9(27)), null};
    public final v9b a;
    public final x9b b;
    public final cab c;
    public final j8b d;

    public /* synthetic */ y9b(int i, v9b v9bVar, x9b x9bVar, cab cabVar, j8b j8bVar) {
        if (7 != (i & 7)) {
            n7b.c0(i, 7, r9b.a.e());
            throw null;
        }
        this.a = v9bVar;
        this.b = x9bVar;
        this.c = cabVar;
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = j8bVar;
        }
    }

    public final j8b a() {
        return this.d;
    }

    public final v9b b() {
        return this.a;
    }

    public final x9b c() {
        return this.b;
    }

    public final cab d() {
        return this.c;
    }

    public final gab e() {
        x9b x9bVar = this.b;
        String str = x9bVar.a;
        String string = x9bVar.d.toString();
        string.getClass();
        return new gab(str, string, x9bVar.c, x9bVar.e, x9bVar.g, x9bVar.f, x9bVar.b.q, x9bVar.p);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y9b)) {
            return false;
        }
        y9b y9bVar = (y9b) obj;
        return e77.i(this.a, y9bVar.a) && e77.i(this.b, y9bVar.b) && this.c == y9bVar.c && e77.i(this.d, y9bVar.d);
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31;
        j8b j8bVar = this.d;
        return iHashCode + (j8bVar == null ? 0 : j8bVar.hashCode());
    }

    public final String toString() {
        return "PaywallEvent(creationData=" + this.a + ", data=" + this.b + ", type=" + this.c + ", componentInteraction=" + this.d + ')';
    }
}
