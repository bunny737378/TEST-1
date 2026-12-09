package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class bk3 {
    public static final ak3 Companion = new ak3();
    public static final zj7[] g = {e77.H(ip7.t, new k23(12)), null, null, null, null, null};
    public final wh9 a;
    public final int b;
    public final String c;
    public final String d;
    public final long e;
    public final String f;

    public /* synthetic */ bk3(int i, wh9 wh9Var, int i2, String str, String str2, long j, String str3) {
        if (19 != (i & 19)) {
            n7b.c0(i, 19, zj3.a.e());
            throw null;
        }
        this.a = wh9Var;
        this.b = i2;
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str2;
        }
        this.e = j;
        if ((i & 32) == 0) {
            this.f = "";
        } else {
            this.f = str3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bk3)) {
            return false;
        }
        bk3 bk3Var = (bk3) obj;
        return this.a == bk3Var.a && this.b == bk3Var.b && e77.i(this.c, bk3Var.c) && e77.i(this.d, bk3Var.d) && this.e == bk3Var.e && e77.i(this.f, bk3Var.f);
    }

    public final int hashCode() {
        int iB = bjb.b(this.b, this.a.hashCode() * 31, 31);
        String str = this.c;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        return this.f.hashCode() + bjb.d((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CustomMediaImageBackup(mediaType=");
        sb.append(this.a);
        sb.append(", tmdbId=");
        sb.append(this.b);
        sb.append(", customPosterUrl=");
        tb2.A(sb, this.c, ", customBackdropUrl=", this.d, ", updatedAt=");
        sb.append(this.e);
        sb.append(", entityBackendId=");
        sb.append(this.f);
        sb.append(")");
        return sb.toString();
    }

    public bk3(int i, long j, wh9 wh9Var, String str, String str2, String str3) {
        wh9Var.getClass();
        str3.getClass();
        this.a = wh9Var;
        this.b = i;
        this.c = str;
        this.d = str2;
        this.e = j;
        this.f = str3;
    }
}
