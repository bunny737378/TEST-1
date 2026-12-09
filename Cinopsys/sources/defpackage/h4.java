package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class h4 {
    public final i4 a;
    public final long b;
    public final long c;

    public h4(i4 i4Var, long j, long j2) {
        this.a = i4Var;
        this.b = j;
        this.c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h4)) {
            return false;
        }
        h4 h4Var = (h4) obj;
        return this.a == h4Var.a && this.b == h4Var.b && this.c == h4Var.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + bjb.d(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return "AccentSwatch(theme=" + this.a + ", light=" + this.b + ", dark=" + this.c + ")";
    }
}
