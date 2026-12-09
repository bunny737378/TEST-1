package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class zrf implements blc {
    public final String a;
    public final ntb b;
    public final uyg c;

    public zrf(String str, ntb ntbVar, uyg uygVar) {
        str.getClass();
        ntbVar.getClass();
        this.a = str;
        this.b = ntbVar;
        this.c = uygVar;
    }

    @Override // defpackage.blc
    public final String a() {
        return this.a;
    }

    @Override // defpackage.blc
    public final ntb b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zrf)) {
            return false;
        }
        zrf zrfVar = (zrf) obj;
        return e77.i(this.a, zrfVar.a) && this.b == zrfVar.b && this.c.equals(zrfVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SimulatedStorePurchasingData(productId=" + this.a + ", productType=" + this.b + ", storeProduct=" + this.c + ')';
    }
}
