package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class t0c implements z2c {
    public final String a;
    public final Integer b;
    public final Integer c;

    public t0c(Integer num, Integer num2, String str) {
        str.getClass();
        this.a = str;
        this.b = num;
        this.c = num2;
    }

    public final Integer a() {
        return this.c;
    }

    public final Integer b() {
        return this.b;
    }

    public final String c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t0c)) {
            return false;
        }
        t0c t0cVar = (t0c) obj;
        return e77.i(this.a, t0cVar.a) && e77.i(this.b, t0cVar.b) && e77.i(this.c, t0cVar.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.c;
        return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        return fk2.n(b3.o("ExpandEpisode(showBackendId=", this.a, ", seasonNumber=", this.b, ", episodeNumber="), this.c, ")");
    }
}
