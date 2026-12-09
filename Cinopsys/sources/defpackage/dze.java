package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class dze {
    public final Integer a;
    public final Integer b;
    public final String c;

    public dze(Integer num, Integer num2, String str) {
        this.a = num;
        this.b = num2;
        this.c = str;
    }

    public final String a() {
        return this.c;
    }

    public final Integer b() {
        return this.a;
    }

    public final Integer c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dze)) {
            return false;
        }
        dze dzeVar = (dze) obj;
        return e77.i(this.a, dzeVar.a) && e77.i(this.b, dzeVar.b) && e77.i(this.c, dzeVar.c);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.b;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.c;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return tb2.q(bvc.m("ShowExternalIds(tmdbId=", this.a, ", tvdbId=", this.b, ", imdbId="), this.c, ")");
    }
}
