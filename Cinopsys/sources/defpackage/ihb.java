package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ihb {
    public final int a;
    public final String b;
    public final Integer c;

    public ihb(int i, String str, Integer num) {
        this.a = i;
        this.b = str;
        this.c = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ihb)) {
            return false;
        }
        ihb ihbVar = (ihb) obj;
        return this.a == ihbVar.a && e77.i(this.b, ihbVar.b) && e77.i(this.c, ihbVar.c);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.c;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        return fk2.n(tb2.s("SeasonInfo(number=", this.a, ", airDate=", this.b, ", episodeCount="), this.c, ")");
    }
}
