package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class wj0 {
    public final String a;
    public final int b;

    public wj0(String str, int i) {
        str.getClass();
        this.a = str;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wj0)) {
            return false;
        }
        wj0 wj0Var = (wj0) obj;
        return e77.i(this.a, wj0Var.a) && this.b == wj0Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return tb2.n("AtlasCountry(code=", this.a, ", titles=", this.b, ")");
    }
}
