package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class hob {
    public final id8 a;
    public final y9b b;
    public final boolean c;

    public hob(id8 id8Var, y9b y9bVar, boolean z) {
        this.a = id8Var;
        this.b = y9bVar;
        this.c = z;
    }

    public final id8 a() {
        return this.a;
    }

    public final y9b b() {
        return this.b;
    }

    public final boolean c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hob)) {
            return false;
        }
        hob hobVar = (hob) obj;
        return e77.i(this.a, hobVar.a) && e77.i(this.b, hobVar.b) && this.c == hobVar.c;
    }

    public final int hashCode() {
        id8 id8Var = this.a;
        int iHashCode = (id8Var == null ? 0 : id8Var.hashCode()) * 31;
        y9b y9bVar = this.b;
        return Boolean.hashCode(this.c) + ((iHashCode + (y9bVar != null ? y9bVar.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CachedDataToPost(localTransactionMetadata=");
        sb.append(this.a);
        sb.append(", paywallEvent=");
        sb.append(this.b);
        sb.append(", didCacheData=");
        return bvc.l(sb, this.c, ')');
    }
}
