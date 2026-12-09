package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class oh3 implements qh3 {
    public final String a;
    public final int b;

    public oh3(String str, int i) {
        str.getClass();
        this.a = str;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oh3)) {
            return false;
        }
        oh3 oh3Var = (oh3) obj;
        return e77.i(this.a, oh3Var.a) && this.b == oh3Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return tb2.n("Season(show=", this.a, ", number=", this.b, ")");
    }
}
