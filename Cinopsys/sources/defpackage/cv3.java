package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class cv3 {
    public final String a;
    public final int b;

    public cv3(String str, int i) {
        this.a = str;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cv3)) {
            return false;
        }
        cv3 cv3Var = (cv3) obj;
        return this.a.equals(cv3Var.a) && this.b == cv3Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return tb2.n("DecadeStat(label=", this.a, ", count=", this.b, ")");
    }
}
