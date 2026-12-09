package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class um9 {
    public final de6 a;
    public final boolean b;
    public final String c;
    public final boolean d;

    public um9(de6 de6Var, boolean z, String str, boolean z2) {
        de6Var.getClass();
        str.getClass();
        this.a = de6Var;
        this.b = z;
        this.c = str;
        this.d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof um9)) {
            return false;
        }
        um9 um9Var = (um9) obj;
        return this.a == um9Var.a && this.b == um9Var.b && e77.i(this.c, um9Var.c) && this.d == um9Var.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + bjb.e(tb2.d(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        return "MirrorHiddenRow(section=" + this.a + ", isMovie=" + this.b + ", backendId=" + this.c + ", confirmed=" + this.d + ")";
    }
}
