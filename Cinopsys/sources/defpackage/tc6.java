package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class tc6 {
    public final de6 a;
    public final wh9 b;
    public final String c;
    public final int d;
    public final String e;
    public final long f;
    public final Double g;
    public final boolean h;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ tc6(de6 de6Var, wh9 wh9Var, String str, int i, String str2, Double d, boolean z, int i2) {
        int i3 = (i2 & 8) != 0 ? -1 : i;
        gu3 gu3Var = gu3.a;
        this(de6Var, wh9Var, str, i3, str2, gu3.A(), (i2 & 64) != 0 ? null : d, (i2 & 128) != 0 ? false : z);
    }

    public final String a() {
        return this.c;
    }

    public final String b() {
        return this.e;
    }

    public final wh9 c() {
        return this.b;
    }

    public final Double d() {
        return this.g;
    }

    public final boolean e() {
        return this.h;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tc6)) {
            return false;
        }
        tc6 tc6Var = (tc6) obj;
        return this.a == tc6Var.a && this.b == tc6Var.b && e77.i(this.c, tc6Var.c) && this.d == tc6Var.d && e77.i(this.e, tc6Var.e) && this.f == tc6Var.f && e77.i(this.g, tc6Var.g) && this.h == tc6Var.h;
    }

    public final int f() {
        return this.d;
    }

    public final de6 g() {
        return this.a;
    }

    public final long h() {
        return this.f;
    }

    public final int hashCode() {
        int iD = bjb.d(bjb.e(bjb.b(this.d, bjb.e(fk2.e(this.b, this.a.hashCode() * 31, 31), 31, this.c), 31), 31, this.e), 31, this.f);
        Double d = this.g;
        return Boolean.hashCode(this.h) + ((iD + (d == null ? 0 : d.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HiddenItemEntity(section=");
        sb.append(this.a);
        sb.append(", mediaType=");
        sb.append(this.b);
        sb.append(", backendId=");
        cg5.w(this.d, this.c, ", seasonNumber=", ", hiddenAt=", sb);
        sb.append(this.e);
        sb.append(", updatedAt=");
        sb.append(this.f);
        sb.append(", rating=");
        sb.append(this.g);
        sb.append(", remoteConfirmed=");
        sb.append(this.h);
        sb.append(")");
        return sb.toString();
    }

    public tc6(de6 de6Var, wh9 wh9Var, String str, int i, String str2, long j, Double d, boolean z) {
        de6Var.getClass();
        wh9Var.getClass();
        str.getClass();
        str2.getClass();
        this.a = de6Var;
        this.b = wh9Var;
        this.c = str;
        this.d = i;
        this.e = str2;
        this.f = j;
        this.g = d;
        this.h = z;
    }
}
