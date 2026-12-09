package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qdj {
    public static final pdj Companion = new pdj();
    public final Long a;
    public final vkj b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final Integer g;
    public final Integer h;
    public final qdj i;

    public /* synthetic */ qdj(int i, Long l, vkj vkjVar, String str, String str2, String str3, String str4, Integer num, Integer num2, qdj qdjVar) {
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
            this.h = num2;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = qdjVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qdj)) {
            return false;
        }
        qdj qdjVar = (qdj) obj;
        return e77.i(this.a, qdjVar.a) && e77.i(this.b, qdjVar.b) && e77.i(this.c, qdjVar.c) && e77.i(this.d, qdjVar.d) && e77.i(this.e, qdjVar.e) && e77.i(this.f, qdjVar.f) && e77.i(this.g, qdjVar.g) && e77.i(this.h, qdjVar.h) && e77.i(this.i, qdjVar.i);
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
        Integer num2 = this.h;
        int iHashCode8 = (iHashCode7 + (num2 == null ? 0 : num2.hashCode())) * 31;
        qdj qdjVar = this.i;
        return iHashCode8 + (qdjVar != null ? qdjVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WetrakrCommentMedia(id=");
        sb.append(this.a);
        sb.append(", ids=");
        sb.append(this.b);
        sb.append(", title=");
        tb2.A(sb, this.c, ", name=", this.d, ", posterPath=");
        tb2.A(sb, this.e, ", releaseDate=", this.f, ", number=");
        fk2.y(sb, this.g, ", seasonNumber=", this.h, ", media=");
        sb.append(this.i);
        sb.append(")");
        return sb.toString();
    }
}
