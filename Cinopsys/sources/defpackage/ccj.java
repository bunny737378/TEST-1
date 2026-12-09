package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ccj {
    public static final bcj Companion = new bcj();
    public final Long a;
    public final Long b;
    public final String c;
    public final Integer d;
    public final Integer e;
    public final String f;
    public final String g;
    public final szj h;
    public final htj i;

    public /* synthetic */ ccj(int i, Long l, Long l2, String str, Integer num, Integer num2, String str2, String str3, szj szjVar, htj htjVar) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = l;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = l2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = num;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = num2;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str2;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = str3;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = szjVar;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = htjVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ccj)) {
            return false;
        }
        ccj ccjVar = (ccj) obj;
        return e77.i(this.a, ccjVar.a) && e77.i(this.b, ccjVar.b) && e77.i(this.c, ccjVar.c) && e77.i(this.d, ccjVar.d) && e77.i(this.e, ccjVar.e) && e77.i(this.f, ccjVar.f) && e77.i(this.g, ccjVar.g) && e77.i(this.h, ccjVar.h) && e77.i(this.i, ccjVar.i);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.b;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str = this.c;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.d;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.e;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.f;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.g;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        szj szjVar = this.h;
        int iHashCode8 = (iHashCode7 + (szjVar == null ? 0 : szjVar.hashCode())) * 31;
        htj htjVar = this.i;
        return iHashCode8 + (htjVar != null ? htjVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WetrakrCalendarEpisode(id=");
        sb.append(this.a);
        sb.append(", mediaId=");
        sb.append(this.b);
        sb.append(", airDatetime=");
        b3.v(this.d, this.c, ", seasonNumber=", ", number=", sb);
        fk2.v(this.e, ", milestone=", this.f, ", episodeType=", sb);
        sb.append(this.g);
        sb.append(", show=");
        sb.append(this.h);
        sb.append(", network=");
        sb.append(this.i);
        sb.append(")");
        return sb.toString();
    }
}
