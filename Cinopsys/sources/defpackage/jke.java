package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class jke {
    public final String a;
    public final String b;
    public final String c;
    public final mx6 d;
    public final int e;
    public final mx6 f;
    public final mx6 g;

    public jke(String str, String str2, String str3, mx6 mx6Var, int i, mx6 mx6Var2, mx6 mx6Var3) {
        str2.getClass();
        mx6Var.getClass();
        mx6Var2.getClass();
        mx6Var3.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = mx6Var;
        this.e = i;
        this.f = mx6Var2;
        this.g = mx6Var3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jke)) {
            return false;
        }
        jke jkeVar = (jke) obj;
        return this.a.equals(jkeVar.a) && e77.i(this.b, jkeVar.b) && this.c.equals(jkeVar.c) && e77.i(this.d, jkeVar.d) && this.e == jkeVar.e && e77.i(this.f, jkeVar.f) && e77.i(this.g, jkeVar.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + fk2.d(this.f, bjb.b(this.e, fk2.d(this.d, bjb.e(bjb.e(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("Month(title=", this.a, ", year=", this.b, ", subtitle=");
        sbT.append(this.c);
        sbT.append(", weekdays=");
        sbT.append(this.d);
        sbT.append(", lead=");
        sbT.append(this.e);
        sbT.append(", days=");
        sbT.append(this.f);
        sbT.append(", posterUrls=");
        sbT.append(this.g);
        sbT.append(")");
        return sbT.toString();
    }
}
