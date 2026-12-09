package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class gcj {
    public static final fcj Companion = new fcj();
    public final Long a;
    public final vkj b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final Integer g;
    public final String h;

    public /* synthetic */ gcj(int i, Long l, vkj vkjVar, String str, String str2, String str3, String str4, Integer num, String str5) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = l;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = vkjVar;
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
            this.g = num;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = str5;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gcj)) {
            return false;
        }
        gcj gcjVar = (gcj) obj;
        return e77.i(this.a, gcjVar.a) && e77.i(this.b, gcjVar.b) && e77.i(this.c, gcjVar.c) && e77.i(this.d, gcjVar.d) && e77.i(this.e, gcjVar.e) && e77.i(this.f, gcjVar.f) && e77.i(this.g, gcjVar.g) && e77.i(this.h, gcjVar.h);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        vkj vkjVar = this.b;
        int iHashCode2 = (iHashCode + (vkjVar == null ? 0 : vkjVar.hashCode())) * 31;
        String str = this.c;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.g;
        int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        String str5 = this.h;
        return iHashCode7 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WetrakrCalendarMovie(id=");
        sb.append(this.a);
        sb.append(", ids=");
        sb.append(this.b);
        sb.append(", title=");
        tb2.A(sb, this.c, ", posterPath=", this.d, ", backdropPath=");
        tb2.A(sb, this.e, ", releaseDate=", this.f, ", releaseType=");
        sb.append(this.g);
        sb.append(", certification=");
        sb.append(this.h);
        sb.append(")");
        return sb.toString();
    }
}
