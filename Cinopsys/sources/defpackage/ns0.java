package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ns0 {
    public final int a;
    public final String b;
    public final int c;
    public final String d;
    public final String e;

    public ns0(int i, int i2, String str, String str2, String str3) {
        bjb.z(str, str2, str3);
        this.a = i;
        this.b = str;
        this.c = i2;
        this.d = str2;
        this.e = str3;
    }

    public final String a() {
        return this.b;
    }

    public final int b() {
        return this.c;
    }

    public final String c() {
        return this.d;
    }

    public final String d() {
        return this.e;
    }

    public final int e() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ns0)) {
            return false;
        }
        ns0 ns0Var = (ns0) obj;
        return this.a == ns0Var.a && e77.i(this.b, ns0Var.b) && this.c == ns0Var.c && e77.i(this.d, ns0Var.d) && e77.i(this.e, ns0Var.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + bjb.e(bjb.b(this.c, bjb.e(Integer.hashCode(this.a) * 31, 31, this.b), 31), 31, this.d);
    }

    public final String toString() {
        StringBuilder sbS = tb2.s("AvailabilityDbRow(tmdbId=", this.a, ", mediaType=", this.b, ", providerId=");
        fk2.u(this.c, ", providerName=", this.d, ", providerType=", sbS);
        return tb2.q(sbS, this.e, ")");
    }
}
