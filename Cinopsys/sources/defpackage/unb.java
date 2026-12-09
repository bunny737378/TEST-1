package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class unb {
    public static final tnb Companion = new tnb();
    public final int a;
    public final Integer b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final Boolean k;

    public /* synthetic */ unb(int i, int i2, Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Boolean bool) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, snb.a.e());
            throw null;
        }
        this.a = i2;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = num;
        }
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
            this.h = str6;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = str7;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = str8;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = bool;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof unb)) {
            return false;
        }
        unb unbVar = (unb) obj;
        return this.a == unbVar.a && e77.i(this.b, unbVar.b) && e77.i(this.c, unbVar.c) && e77.i(this.d, unbVar.d) && e77.i(this.e, unbVar.e) && e77.i(this.f, unbVar.f) && e77.i(this.g, unbVar.g) && e77.i(this.h, unbVar.h) && e77.i(this.i, unbVar.i) && e77.i(this.j, unbVar.j) && e77.i(this.k, unbVar.k);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.c;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.g;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.h;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.i;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.j;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Boolean bool = this.k;
        return iHashCode10 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PostEpisodeItem(number=");
        sb.append(this.a);
        sb.append(", rating=");
        sb.append(this.b);
        sb.append(", ratedAt=");
        tb2.A(sb, this.c, ", watchedAt=", this.d, ", collectedAt=");
        tb2.A(sb, this.e, ", mediaType=", this.f, ", resolution=");
        tb2.A(sb, this.g, ", hdr=", this.h, ", audio=");
        tb2.A(sb, this.i, ", audioChannels=", this.j, ", is3d=");
        sb.append(this.k);
        sb.append(")");
        return sb.toString();
    }

    public unb(int i, Integer num, String str, String str2, String str3) {
        this.a = i;
        this.b = num;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = null;
        this.g = null;
        this.h = null;
        this.i = null;
        this.j = null;
        this.k = null;
    }
}
