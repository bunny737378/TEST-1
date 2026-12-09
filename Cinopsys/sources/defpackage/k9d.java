package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class k9d {
    public final wag a;
    public final l9d b;

    public k9d(wag wagVar, l9d l9dVar) {
        this.a = wagVar;
        this.b = l9dVar;
    }

    public final wag a() {
        return this.a;
    }

    public final l9d b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k9d)) {
            return false;
        }
        k9d k9dVar = (k9d) obj;
        return this.a.equals(k9dVar.a) && e77.i(this.b, k9dVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        l9d l9dVar = this.b;
        return iHashCode + (l9dVar == null ? 0 : l9dVar.hashCode());
    }

    public final String toString() {
        return "ReplaceProductInfo(oldPurchase=" + this.a + ", replacementMode=" + this.b + ')';
    }
}
