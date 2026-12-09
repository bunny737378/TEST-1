package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class mv0 {
    public final String a;
    public final String b;
    public final Integer c;

    public mv0(Integer num, String str, String str2) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mv0)) {
            return false;
        }
        mv0 mv0Var = (mv0) obj;
        return e77.i(this.a, mv0Var.a) && e77.i(this.b, mv0Var.b) && e77.i(this.c, mv0Var.c);
    }

    public final int hashCode() {
        int iE = bjb.e(this.a.hashCode() * 31, 31, this.b);
        Integer num = this.c;
        return iE + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return fk2.n(tb2.t("BackdropPick(key=", this.a, ", backdropUrl=", this.b, ", tmdbId="), this.c, ")");
    }
}
