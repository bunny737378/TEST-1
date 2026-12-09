package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class nkf {
    public final int a;
    public final int b;

    public nkf(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final int a() {
        return this.b;
    }

    public final int b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nkf)) {
            return false;
        }
        nkf nkfVar = (nkf) obj;
        return this.a == nkfVar.a && this.b == nkfVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return cg5.j(this.a, this.b, "SimklQuotaSnapshot(remaining=", ", limit=", ")");
    }
}
