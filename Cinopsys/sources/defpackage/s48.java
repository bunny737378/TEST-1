package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class s48 {
    public final String a;
    public final wh9 b;
    public final String c;
    public final Integer d;

    public s48(wh9 wh9Var, Integer num, String str, String str2) {
        str.getClass();
        wh9Var.getClass();
        str2.getClass();
        this.a = str;
        this.b = wh9Var;
        this.c = str2;
        this.d = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s48)) {
            return false;
        }
        s48 s48Var = (s48) obj;
        return e77.i(this.a, s48Var.a) && this.b == s48Var.b && e77.i(this.c, s48Var.c) && e77.i(this.d, s48Var.d);
    }

    public final int hashCode() {
        int iE = bjb.e(fk2.e(this.b, this.a.hashCode() * 31, 31), 31, this.c);
        Integer num = this.d;
        return iE + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "ListMemberRef(listLocalId=" + this.a + ", mediaType=" + this.b + ", backendId=" + this.c + ", runtime=" + this.d + ")";
    }
}
