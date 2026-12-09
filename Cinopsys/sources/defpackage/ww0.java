package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ww0 {
    public final wv0 a;
    public final String b;
    public final String c;
    public final String d;
    public final long e;
    public final long f;
    public final String g;
    public final String h;

    public ww0(wv0 wv0Var, String str, String str2, String str3, long j, long j2, String str4, String str5) {
        this.a = wv0Var;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = j;
        this.f = j2;
        this.g = str4;
        this.h = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ww0)) {
            return false;
        }
        ww0 ww0Var = (ww0) obj;
        return this.a == ww0Var.a && this.b.equals(ww0Var.b) && this.c.equals(ww0Var.c) && this.d.equals(ww0Var.d) && this.e == ww0Var.e && this.f == ww0Var.f && this.g.equals(ww0Var.g) && this.h.equals(ww0Var.h);
    }

    public final int hashCode() {
        return this.h.hashCode() + bjb.e(bjb.d(bjb.d(bjb.e(bjb.e(bjb.e(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BackendDescriptor(backend=");
        sb.append(this.a);
        sb.append(", brandName=");
        sb.append(this.b);
        sb.append(", prefKeyPrefix=");
        tb2.A(sb, this.c, ", dbFileName=", this.d, ", accentArgb=");
        sb.append(this.e);
        bjb.B(sb, ", brandArgb=", this.f, ", shareBaseUrl=");
        return cg5.r(sb, this.g, ", oauthRedirectUri=", this.h, ")");
    }
}
