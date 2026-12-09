package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zw8 {
    public final int a;
    public final Integer b;
    public final Integer c;
    public final String d;

    public zw8(int i, Integer num, Integer num2, String str) {
        this.a = i;
        this.b = num;
        this.c = num2;
        this.d = str;
    }

    public final String a() {
        return this.d;
    }

    public final Integer b() {
        return this.c;
    }

    public final int c() {
        return this.a;
    }

    public final Integer d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zw8)) {
            return false;
        }
        zw8 zw8Var = (zw8) obj;
        return this.a == zw8Var.a && e77.i(this.b, zw8Var.b) && e77.i(this.c, zw8Var.c) && e77.i(this.d, zw8Var.d);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.c;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.d;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "SeasonSpec(number=" + this.a + ", tmdbId=" + this.b + ", episodeCount=" + this.c + ", airDate=" + this.d + ")";
    }
}
