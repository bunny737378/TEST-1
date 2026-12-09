package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ff0 {
    public final String a;
    public final String b;
    public final String c;

    public ff0(String str, String str2, String str3) {
        str2.getClass();
        str3.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ff0)) {
            return false;
        }
        ff0 ff0Var = (ff0) obj;
        return e77.i(this.a, ff0Var.a) && e77.i(this.b, ff0Var.b) && e77.i(this.c, ff0Var.c);
    }

    public final int hashCode() {
        String str = this.a;
        return ((this.c.hashCode() + bjb.e((str == null ? 0 : str.hashCode()) * 31, 31, this.b)) * 31) + 1059760811;
    }

    public final String toString() {
        return tb2.q(tb2.t("ArtContent(imageUrl=", this.a, ", title=", this.b, ", description="), this.c, ", ratio=0.6666667)");
    }
}
