package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class oa4 {
    public final int a;
    public final String b;
    public final String c;

    public oa4(int i, String str, String str2) {
        str.getClass();
        this.a = i;
        this.b = str;
        this.c = str2;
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
        if (!(obj instanceof oa4)) {
            return false;
        }
        oa4 oa4Var = (oa4) obj;
        return this.a == oa4Var.a && e77.i(this.b, oa4Var.b) && e77.i(this.c, oa4Var.c);
    }

    public final int hashCode() {
        int iE = bjb.e(Integer.hashCode(this.a) * 31, 31, this.b);
        String str = this.c;
        return iE + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return tb2.q(tb2.s("DiscoverNetwork(id=", this.a, ", name=", this.b, ", country="), this.c, ")");
    }
}
