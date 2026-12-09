package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class kv2 {
    public final int a;
    public final String b;
    public final String c;
    public final int d;

    public kv2(int i, int i2, String str, String str2) {
        str.getClass();
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kv2)) {
            return false;
        }
        kv2 kv2Var = (kv2) obj;
        return this.a == kv2Var.a && e77.i(this.b, kv2Var.b) && e77.i(this.c, kv2Var.c) && this.d == kv2Var.d;
    }

    public final int hashCode() {
        int iE = bjb.e(Integer.hashCode(this.a) * 31, 31, this.b);
        String str = this.c;
        return Integer.hashCode(this.d) + ((iE + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbS = tb2.s("CompanyFrequency(companyId=", this.a, ", companyName=", this.b, ", logoPath=");
        sbS.append(this.c);
        sbS.append(", appearanceCount=");
        sbS.append(this.d);
        sbS.append(")");
        return sbS.toString();
    }
}
