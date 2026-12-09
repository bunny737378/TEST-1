package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class i85 {
    public final String a;
    public final String b;
    public final String c;

    public i85(String str, String str2, String str3) {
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
        if (!(obj instanceof i85)) {
            return false;
        }
        i85 i85Var = (i85) obj;
        return e77.i(this.a, i85Var.a) && e77.i(this.b, i85Var.b) && e77.i(this.c, i85Var.c);
    }

    public final int hashCode() {
        int iE = bjb.e(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        return iE + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return tb2.q(tb2.t("FeaturedPerson(backendId=", this.a, ", name=", this.b, ", headshotUrl="), this.c, ")");
    }
}
