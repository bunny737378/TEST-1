package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class yn implements blc {
    public final zn a;

    public yn(zn znVar) {
        this.a = znVar;
    }

    @Override // defpackage.blc
    public final String a() {
        return this.a.a;
    }

    @Override // defpackage.blc
    public final ntb b() {
        return this.a.b;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof yn) && this.a.equals(((yn) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Product(storeProduct=" + this.a + ')';
    }
}
