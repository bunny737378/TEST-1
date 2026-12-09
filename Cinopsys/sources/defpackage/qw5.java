package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qw5 {
    public final String a;
    public final String b;
    public final String c;

    public qw5(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qw5)) {
            return false;
        }
        qw5 qw5Var = (qw5) obj;
        return this.a.equals(qw5Var.a) && this.b.equals(qw5Var.b) && this.c.equals(qw5Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + bjb.e(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return tb2.q(tb2.t("GifCategory(name=", this.a, ", query=", this.b, ", previewUrl="), this.c, ")");
    }
}
