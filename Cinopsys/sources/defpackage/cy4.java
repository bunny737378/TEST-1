package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class cy4 {
    public final jw6 a;
    public final long b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final boolean g;
    public final String h;

    public cy4(jw6 jw6Var, long j, String str, String str2, String str3, String str4, boolean z, String str5) {
        jw6Var.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.a = jw6Var;
        this.b = j;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = str4;
        this.g = z;
        this.h = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cy4)) {
            return false;
        }
        cy4 cy4Var = (cy4) obj;
        return e77.i(this.a, cy4Var.a) && ili.a(this.b, cy4Var.b) && e77.i(this.c, cy4Var.c) && e77.i(this.d, cy4Var.d) && e77.i(this.e, cy4Var.e) && e77.i(this.f, cy4Var.f) && this.g == cy4Var.g && e77.i(this.h, cy4Var.h);
    }

    public final int hashCode() {
        return this.h.hashCode() + tb2.d(bjb.e(bjb.e(bjb.e(bjb.e(bjb.d(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g);
    }

    public final String toString() {
        String strI = wl2.i(this.b);
        StringBuilder sb = new StringBuilder("ErrorScreenConfig(icon=");
        sb.append(this.a);
        sb.append(", iconTint=");
        sb.append(strI);
        sb.append(", title=");
        tb2.A(sb, this.c, ", description=", this.d, ", suggestion=");
        tb2.A(sb, this.e, ", primaryActionText=", this.f, ", showSecondaryAction=");
        sb.append(this.g);
        sb.append(", secondaryActionText=");
        sb.append(this.h);
        sb.append(")");
        return sb.toString();
    }
}
