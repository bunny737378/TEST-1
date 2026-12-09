package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ltj {
    public static final ktj Companion = new ktj();
    public final Long a;
    public final Integer b;
    public final Integer c;
    public final String d;
    public final String e;
    public final String f;
    public final Integer g;
    public final vkj h;

    public /* synthetic */ ltj(int i, Long l, Integer num, Integer num2, String str, String str2, String str3, Integer num3, vkj vkjVar) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = l;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = num;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = num2;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str2;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str3;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = num3;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = vkjVar;
        }
    }

    public final String a() {
        return this.e;
    }

    public final Long b() {
        return this.a;
    }

    public final Integer c() {
        return this.c;
    }

    public final Integer d() {
        return this.g;
    }

    public final Integer e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ltj)) {
            return false;
        }
        ltj ltjVar = (ltj) obj;
        return e77.i(this.a, ltjVar.a) && e77.i(this.b, ltjVar.b) && e77.i(this.c, ltjVar.c) && e77.i(this.d, ltjVar.d) && e77.i(this.e, ltjVar.e) && e77.i(this.f, ltjVar.f) && e77.i(this.g, ltjVar.g) && e77.i(this.h, ltjVar.h);
    }

    public final String f() {
        return this.d;
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.c;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.d;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.e;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num3 = this.g;
        int iHashCode7 = (iHashCode6 + (num3 == null ? 0 : num3.hashCode())) * 31;
        vkj vkjVar = this.h;
        return iHashCode7 + (vkjVar != null ? vkjVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WetrakrNextEpisode(id=");
        sb.append(this.a);
        sb.append(", seasonNumber=");
        sb.append(this.b);
        sb.append(", number=");
        fk2.v(this.c, ", title=", this.d, ", airDate=", sb);
        tb2.A(sb, this.e, ", airDatetime=", this.f, ", runtime=");
        sb.append(this.g);
        sb.append(", ids=");
        sb.append(this.h);
        sb.append(")");
        return sb.toString();
    }
}
