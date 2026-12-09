package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class c35 {
    public final String a;
    public final String b;
    public final String c;
    public final et5 d;

    public c35(String str, String str2, String str3, et5 et5Var) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = et5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c35)) {
            return false;
        }
        c35 c35Var = (c35) obj;
        return e77.i(this.a, c35Var.a) && e77.i(this.b, c35Var.b) && e77.i(this.c, c35Var.c) && e77.i(this.d, c35Var.d);
    }

    public final int hashCode() {
        int iE = bjb.e(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iE + (str == null ? 0 : str.hashCode())) * 31;
        et5 et5Var = this.d;
        return iHashCode + (et5Var != null ? et5Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("Fact(label=", this.a, ", value=", this.b, ", note=");
        sbT.append(this.c);
        sbT.append(", onClick=");
        sbT.append(this.d);
        sbT.append(")");
        return sbT.toString();
    }

    public /* synthetic */ c35(String str, String str2, String str3, int i) {
        this(str, str2, (i & 4) != 0 ? null : str3, (et5) null);
    }
}
