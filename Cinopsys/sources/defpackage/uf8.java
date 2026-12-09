package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class uf8 {
    public final String a;
    public final int b;
    public final int c;

    public uf8(int i, int i2, String str) {
        str.getClass();
        this.a = str;
        this.b = i;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uf8)) {
            return false;
        }
        uf8 uf8Var = (uf8) obj;
        return e77.i(this.a, uf8Var.a) && this.b == uf8Var.b && this.c == uf8Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + bjb.b(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return bjb.r(b3.n("LongHaulRow(showBackendId=", this.b, this.a, ", episodes=", ", days="), this.c, ")");
    }
}
