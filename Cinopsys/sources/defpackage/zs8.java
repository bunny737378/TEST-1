package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zs8 {
    public static final ys8 Companion = new ys8();
    public final String a;
    public final Integer b;
    public final Integer c;
    public final Integer d;
    public final String e;

    public /* synthetic */ zs8(int i, String str, Integer num, Integer num2, Integer num3, String str2) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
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
            this.d = num3;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str2;
        }
    }

    public final String a() {
        return this.a;
    }

    public final String b() {
        return this.e;
    }

    public final Integer c() {
        return this.b;
    }

    public final Integer d() {
        return this.d;
    }

    public final Integer e() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zs8)) {
            return false;
        }
        zs8 zs8Var = (zs8) obj;
        return e77.i(this.a, zs8Var.a) && e77.i(this.b, zs8Var.b) && e77.i(this.c, zs8Var.c) && e77.i(this.d, zs8Var.d) && e77.i(this.e, zs8Var.e);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.c;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.d;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str2 = this.e;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = b3.o("MdblistIds(imdb=", this.a, ", tmdb=", this.b, ", tvdb=");
        fk2.y(sbO, this.c, ", trakt=", this.d, ", mdblist=");
        return tb2.q(sbO, this.e, ")");
    }
}
