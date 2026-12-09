package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ygb {
    public final int a;
    public final int b;
    public final String c;
    public final String d;

    public ygb(int i, int i2, String str, String str2) {
        str.getClass();
        str2.getClass();
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = str2;
    }

    public final String a() {
        return this.d;
    }

    public final int b() {
        return this.b;
    }

    public final String c() {
        return this.c;
    }

    public final int d() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ygb)) {
            return false;
        }
        ygb ygbVar = (ygb) obj;
        return this.a == ygbVar.a && this.b == ygbVar.b && e77.i(this.c, ygbVar.c) && e77.i(this.d, ygbVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + bjb.e(bjb.b(this.b, Integer.hashCode(this.a) * 31, 31), 31, this.c);
    }

    public final String toString() {
        return cg5.r(cg5.s(this.a, this.b, "SeasonAnnouncement(showTmdbId=", ", seasonNumber=", ", showTitle="), this.c, ", personName=", this.d, ")");
    }
}
