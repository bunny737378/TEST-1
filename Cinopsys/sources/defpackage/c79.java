package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class c79 {
    public static final b79 Companion = new b79();
    public final Integer a;
    public final String b;
    public final String c;
    public final Integer d;
    public final Integer e;
    public final String f;

    public /* synthetic */ c79(int i, String str, String str2, Integer num, Integer num2, Integer num3, String str3) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = num;
        }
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
            this.d = num2;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = num3;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str3;
        }
    }

    public final String a() {
        return this.c;
    }

    public final Integer b() {
        return this.d;
    }

    public final Integer c() {
        return this.e;
    }

    public final Integer d() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c79)) {
            return false;
        }
        c79 c79Var = (c79) obj;
        return e77.i(this.a, c79Var.a) && e77.i(this.b, c79Var.b) && e77.i(this.c, c79Var.c) && e77.i(this.d, c79Var.d) && e77.i(this.e, c79Var.e) && e77.i(this.f, c79Var.f);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.d;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.e;
        int iHashCode5 = (iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str3 = this.f;
        return iHashCode5 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MdblistTmdbSeason(tmdbid=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", airDate=");
        b3.v(this.d, this.c, ", episodeCount=", ", seasonNumber=", sb);
        sb.append(this.e);
        sb.append(", posterPath=");
        sb.append(this.f);
        sb.append(")");
        return sb.toString();
    }
}
