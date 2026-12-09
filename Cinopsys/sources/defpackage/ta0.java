package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ta0 {
    public final String a;
    public final int b;
    public final int c;

    public ta0(int i, int i2, String str) {
        this.a = str;
        this.b = i;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ta0)) {
            return false;
        }
        ta0 ta0Var = (ta0) obj;
        return this.a.equals(ta0Var.a) && this.b == ta0Var.b && this.c == ta0Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + bjb.b(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return bjb.r(b3.n("AppIconLook(key=", this.b, this.a, ", background=", ", foreground="), this.c, ")");
    }
}
