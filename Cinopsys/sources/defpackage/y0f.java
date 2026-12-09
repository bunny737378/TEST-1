package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class y0f {
    public final String a;
    public final Integer b;
    public final String c;

    public y0f(Integer num, String str, String str2) {
        str.getClass();
        this.a = str;
        this.b = num;
        this.c = str2;
    }

    public final String a() {
        return this.a;
    }

    public final String b() {
        return this.c;
    }

    public final Integer c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y0f)) {
            return false;
        }
        y0f y0fVar = (y0f) obj;
        return e77.i(this.a, y0fVar.a) && e77.i(this.b, y0fVar.b) && e77.i(this.c, y0fVar.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.c;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return tb2.q(b3.o("ShowResolveCandidate(backendId=", this.a, ", tvdbId=", this.b, ", imdbId="), this.c, ")");
    }
}
