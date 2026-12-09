package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class zkc {
    public ykc a;

    public zkc(ykc ykcVar) {
        this.a = ykcVar;
    }

    public final synchronized ykc a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof zkc) && this.a.equals(((zkc) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "PurchasesStateCache(purchasesState=" + this.a + ')';
    }
}
