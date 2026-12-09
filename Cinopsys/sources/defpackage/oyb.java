package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class oyb implements uc2 {
    public static final nyb Companion = new nyb();
    public static final zj7[] j;
    public final c1e a;
    public final String b;
    public final String c;
    public final wh9 d;
    public final String e;
    public final String f;
    public final String g;
    public final Integer h;
    public final Integer i;

    static {
        ngb ngbVar = new ngb((byte) 24);
        ip7 ip7Var = ip7.t;
        j = new zj7[]{e77.H(ip7Var, ngbVar), null, null, e77.H(ip7Var, new ngb((byte) 25)), null, null, null, null, null};
    }

    public /* synthetic */ oyb(int i, c1e c1eVar, String str, String str2, wh9 wh9Var, String str3, String str4, String str5, Integer num, Integer num2) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, myb.a.e());
            throw null;
        }
        this.a = c1eVar;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str2;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = wh9Var;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str3;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str4;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = str5;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = num;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = num2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oyb)) {
            return false;
        }
        oyb oybVar = (oyb) obj;
        return this.a == oybVar.a && e77.i(this.b, oybVar.b) && e77.i(this.c, oybVar.c) && this.d == oybVar.d && e77.i(this.e, oybVar.e) && e77.i(this.f, oybVar.f) && e77.i(this.g, oybVar.g) && e77.i(this.h, oybVar.h) && e77.i(this.i, oybVar.i);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        wh9 wh9Var = this.d;
        int iHashCode4 = (iHashCode3 + (wh9Var == null ? 0 : wh9Var.hashCode())) * 31;
        String str3 = this.e;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.g;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num = this.h;
        int iHashCode8 = (iHashCode7 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.i;
        return iHashCode8 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ProfileSeeAllKey(contentType=");
        sb.append(this.a);
        sb.append(", userSlug=");
        sb.append(this.b);
        sb.append(", itemBackendId=");
        sb.append(this.c);
        sb.append(", itemMediaType=");
        sb.append(this.d);
        sb.append(", itemTitle=");
        tb2.A(sb, this.e, ", seasonBackendId=", this.f, ", seasonShowBackendId=");
        b3.v(this.h, this.g, ", seasonNumber=", ", episodeNumber=", sb);
        return fk2.n(sb, this.i, ")");
    }

    public oyb(c1e c1eVar, String str, String str2, wh9 wh9Var, String str3, String str4, String str5, Integer num, Integer num2, int i) {
        str = (i & 2) != 0 ? null : str;
        str2 = (i & 4) != 0 ? null : str2;
        wh9Var = (i & 8) != 0 ? null : wh9Var;
        str3 = (i & 16) != 0 ? null : str3;
        str4 = (i & 32) != 0 ? null : str4;
        str5 = (i & 64) != 0 ? null : str5;
        num = (i & 128) != 0 ? null : num;
        num2 = (i & 256) != 0 ? null : num2;
        this.a = c1eVar;
        this.b = str;
        this.c = str2;
        this.d = wh9Var;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.h = num;
        this.i = num2;
    }
}
