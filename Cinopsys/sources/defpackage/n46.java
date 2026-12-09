package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class n46 extends p46 {
    public final String a;
    public final jtb b;

    public n46(String str, jtb jtbVar) {
        str.getClass();
        this.a = str;
        this.b = jtbVar;
    }

    @Override // defpackage.blc
    public final String a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n46)) {
            return false;
        }
        n46 n46Var = (n46) obj;
        return e77.i(this.a, n46Var.a) && this.b.equals(n46Var.b);
    }

    public final int hashCode() {
        return this.b.a.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "InAppProduct(productId=" + this.a + ", productDetails=" + this.b + ')';
    }
}
