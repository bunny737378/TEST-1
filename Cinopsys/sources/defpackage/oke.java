package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class oke {
    public final String a;
    public final mx6 b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final mx6 i;
    public final String j;

    public oke(String str, mx6 mx6Var, String str2, String str3, String str4, String str5, String str6, String str7, mx6 mx6Var2, String str8) {
        mx6Var.getClass();
        mx6Var2.getClass();
        this.a = str;
        this.b = mx6Var;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = str6;
        this.h = str7;
        this.i = mx6Var2;
        this.j = str8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oke)) {
            return false;
        }
        oke okeVar = (oke) obj;
        return this.a.equals(okeVar.a) && e77.i(this.b, okeVar.b) && this.c.equals(okeVar.c) && this.d.equals(okeVar.d) && this.e.equals(okeVar.e) && this.f.equals(okeVar.f) && this.g.equals(okeVar.g) && this.h.equals(okeVar.h) && e77.i(this.i, okeVar.i) && e77.i(this.j, okeVar.j);
    }

    public final int hashCode() {
        int iD = fk2.d(this.i, bjb.e(bjb.e(bjb.e(bjb.e(bjb.e(bjb.e(fk2.d(this.b, this.a.hashCode() * 31, 31), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g), 31, this.h), 31);
        String str = this.j;
        return iD + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Receipt(header=");
        sb.append(this.a);
        sb.append(", rows=");
        sb.append(this.b);
        sb.append(", totalLabel=");
        tb2.A(sb, this.c, ", total=", this.d, ", thanks=");
        tb2.A(sb, this.e, ", till=", this.f, ", time=");
        tb2.A(sb, this.g, ", order=", this.h, ", items=");
        sb.append(this.i);
        sb.append(", more=");
        sb.append(this.j);
        sb.append(")");
        return sb.toString();
    }
}
