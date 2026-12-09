package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zre {
    public final String a;
    public final Integer b;
    public final boolean c;

    public zre(String str, Integer num, boolean z) {
        str.getClass();
        this.a = str;
        this.b = num;
        this.c = z;
    }

    public final String a() {
        return this.a;
    }

    public final Integer b() {
        return this.b;
    }

    public final boolean c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zre)) {
            return false;
        }
        zre zreVar = (zre) obj;
        return e77.i(this.a, zreVar.a) && e77.i(this.b, zreVar.b) && this.c == zreVar.c;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Integer num = this.b;
        return Boolean.hashCode(this.c) + ((iHashCode + (num == null ? 0 : num.hashCode())) * 31);
    }

    public final String toString() {
        return lra.r(b3.o("ShowIdAnimeMapping(backendId=", this.a, ", tmdbId=", this.b, ", isAnime="), this.c, ")");
    }
}
