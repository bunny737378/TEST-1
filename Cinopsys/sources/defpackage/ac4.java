package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ac4 {
    public final int a;
    public final String b;
    public final String c;
    public final int d;

    public ac4(int i, int i2, String str, String str2) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = i2;
    }

    public final int a() {
        return this.a;
    }

    public final String b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ac4)) {
            return false;
        }
        ac4 ac4Var = (ac4) obj;
        return this.a == ac4Var.a && this.b.equals(ac4Var.b) && e77.i(this.c, ac4Var.c) && this.d == ac4Var.d;
    }

    public final int hashCode() {
        int iE = bjb.e(Integer.hashCode(this.a) * 31, 31, this.b);
        String str = this.c;
        return Integer.hashCode(this.d) + ((iE + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbS = tb2.s("DiscoverWatchProvider(id=", this.a, ", name=", this.b, ", logoUrl=");
        sbS.append(this.c);
        sbS.append(", displayPriority=");
        sbS.append(this.d);
        sbS.append(")");
        return sbS.toString();
    }
}
