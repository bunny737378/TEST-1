package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class tke {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final mx6 g;
    public final mx6 h;

    public tke(String str, String str2, String str3, String str4, String str5, String str6, mx6 mx6Var, mx6 mx6Var2) {
        mx6Var.getClass();
        mx6Var2.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = mx6Var;
        this.h = mx6Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tke)) {
            return false;
        }
        tke tkeVar = (tke) obj;
        return this.a.equals(tkeVar.a) && this.b.equals(tkeVar.b) && this.c.equals(tkeVar.c) && this.d.equals(tkeVar.d) && e77.i(this.e, tkeVar.e) && e77.i(this.f, tkeVar.f) && e77.i(this.g, tkeVar.g) && e77.i(this.h, tkeVar.h);
    }

    public final int hashCode() {
        int iE = bjb.e(bjb.e(bjb.e(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
        String str = this.e;
        int iHashCode = (iE + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f;
        return this.h.hashCode() + fk2.d(this.g, (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("Week(title=", this.a, ", range=", this.b, ", hero=");
        tb2.A(sbT, this.c, ", note=", this.d, ", movies=");
        tb2.A(sbT, this.e, ", episodes=", this.f, ", days=");
        sbT.append(this.g);
        sbT.append(", posterUrls=");
        sbT.append(this.h);
        sbT.append(")");
        return sbT.toString();
    }
}
