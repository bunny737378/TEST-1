package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ws0 {
    public final int a;
    public final String b;
    public final String c;
    public final int d;
    public final String e;
    public final String f;

    public ws0(int i, int i2, String str, String str2, String str3, String str4) {
        str.getClass();
        str2.getClass();
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = i2;
        this.e = str3;
        this.f = str4;
    }

    public final String a() {
        return this.e;
    }

    public final String b() {
        return this.b;
    }

    public final String c() {
        return this.c;
    }

    public final int d() {
        return this.d;
    }

    public final String e() {
        return this.f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ws0)) {
            return false;
        }
        ws0 ws0Var = (ws0) obj;
        return this.a == ws0Var.a && e77.i(this.b, ws0Var.b) && e77.i(this.c, ws0Var.c) && this.d == ws0Var.d && this.e.equals(ws0Var.e) && this.f.equals(ws0Var.f);
    }

    public final int f() {
        return this.a;
    }

    public final int hashCode() {
        return this.f.hashCode() + bjb.e(bjb.b(this.d, bjb.e(bjb.e(Integer.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31), 31, this.e);
    }

    public final String toString() {
        StringBuilder sbS = tb2.s("AvailabilityNotificationEntity(id=0, tmdbId=", this.a, ", mediaType=", this.b, ", monetization=");
        cg5.w(this.d, this.c, ", providerId=", ", countryCode=", sbS);
        return cg5.r(sbS, this.e, ", shownAt=", this.f, ")");
    }
}
