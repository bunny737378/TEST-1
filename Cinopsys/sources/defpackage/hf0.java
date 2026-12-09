package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class hf0 {
    public final String a;
    public final String b;
    public final String c;

    public hf0(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hf0)) {
            return false;
        }
        hf0 hf0Var = (hf0) obj;
        return e77.i(this.a, hf0Var.a) && e77.i(this.b, hf0Var.b) && e77.i(this.c, hf0Var.c);
    }

    public final int hashCode() {
        int iE = bjb.e(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        return iE + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return tb2.q(tb2.t("ArtworkChoice(thumbUrl=", this.a, ", fullUrl=", this.b, ", language="), this.c, ")");
    }
}
