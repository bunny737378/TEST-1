package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class jr2 implements mr2 {
    public final String a;
    public final int b;

    public jr2(String str, int i) {
        str.getClass();
        this.a = str;
        this.b = i;
    }

    public static jr2 a(jr2 jr2Var, String str) {
        int i = jr2Var.b;
        jr2Var.getClass();
        str.getClass();
        return new jr2(str, i);
    }

    public final int b() {
        return this.b;
    }

    public final String c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jr2)) {
            return false;
        }
        jr2 jr2Var = (jr2) obj;
        return e77.i(this.a, jr2Var.a) && this.b == jr2Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return tb2.n("Season(showBackendId=", this.a, ", seasonNumber=", this.b, ")");
    }
}
