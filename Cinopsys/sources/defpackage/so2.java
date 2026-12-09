package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class so2 {
    public final String a;
    public final int b;
    public final int c;

    public so2(int i, int i2, String str) {
        str.getClass();
        this.a = str;
        this.b = i;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof so2)) {
            return false;
        }
        so2 so2Var = (so2) obj;
        return e77.i(this.a, so2Var.a) && this.b == so2Var.b && this.c == so2Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + bjb.b(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return bjb.r(b3.n("CommentEdit(text=", this.b, this.a, ", start=", ", end="), this.c, ")");
    }
}
