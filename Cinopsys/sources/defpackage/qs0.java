package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qs0 {
    public final int a;
    public final String b;
    public final String c;
    public final int d;
    public final String e;

    public qs0(int i, int i2, String str, String str2, String str3) {
        str.getClass();
        str3.getClass();
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = i2;
        this.e = str3;
    }

    public final String a() {
        return this.b;
    }

    public final String b() {
        return this.c;
    }

    public final int c() {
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
        if (!(obj instanceof qs0)) {
            return false;
        }
        qs0 qs0Var = (qs0) obj;
        return this.a == qs0Var.a && e77.i(this.b, qs0Var.b) && this.c.equals(qs0Var.c) && this.d == qs0Var.d && e77.i(this.e, qs0Var.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + bjb.b(this.d, bjb.e(bjb.e(Integer.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31);
    }

    public final String toString() {
        StringBuilder sbS = tb2.s("AvailabilityEvent(tmdbId=", this.a, ", mediaType=", this.b, ", monetization=");
        cg5.w(this.d, this.c, ", providerId=", ", providerName=", sbS);
        return tb2.q(sbS, this.e, ")");
    }
}
