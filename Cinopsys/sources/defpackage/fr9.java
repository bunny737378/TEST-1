package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class fr9 {
    public static final er9 Companion = new er9();
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final cr9 g;
    public final ir9 h;

    public /* synthetic */ fr9(int i, String str, String str2, String str3, String str4, String str5, String str6, cr9 cr9Var, ir9 ir9Var) {
        if (15 != (i & 15)) {
            n7b.c0(i, 15, dr9.a.e());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str5;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str6;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = cr9Var;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = ir9Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fr9)) {
            return false;
        }
        fr9 fr9Var = (fr9) obj;
        return e77.i(this.a, fr9Var.a) && e77.i(this.b, fr9Var.b) && e77.i(this.c, fr9Var.c) && e77.i(this.d, fr9Var.d) && e77.i(this.e, fr9Var.e) && e77.i(this.f, fr9Var.f) && e77.i(this.g, fr9Var.g) && e77.i(this.h, fr9Var.h);
    }

    public final int hashCode() {
        int iE = bjb.e(bjb.e(bjb.e(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
        String str = this.e;
        int iHashCode = (iE + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        cr9 cr9Var = this.g;
        int iHashCode3 = (iHashCode2 + (cr9Var == null ? 0 : cr9Var.hashCode())) * 31;
        ir9 ir9Var = this.h;
        return iHashCode3 + (ir9Var != null ? ir9Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("ModerationReportBody(kind=", this.a, ", service=", this.b, ", platform=");
        tb2.A(sbT, this.c, ", appVersion=", this.d, ", osVersion=");
        tb2.A(sbT, this.e, ", region=", this.f, ", commentBy=");
        sbT.append(this.g);
        sbT.append(", comment=");
        sbT.append(this.h);
        sbT.append(")");
        return sbT.toString();
    }

    public fr9(String str, String str2, String str3, String str4, cr9 cr9Var, ir9 ir9Var) {
        this.a = str;
        this.b = str2;
        this.c = "android";
        this.d = "2.2.114";
        this.e = str3;
        this.f = str4;
        this.g = cr9Var;
        this.h = ir9Var;
    }
}
