package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class bih {
    public static final aih Companion = new aih();
    public final int a;
    public final String b;
    public final Integer c;
    public final Integer d;

    public /* synthetic */ bih(int i, String str, int i2, Integer num, Integer num2) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, zhh.a.e());
            throw null;
        }
        this.a = i2;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = num;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = num2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bih)) {
            return false;
        }
        bih bihVar = (bih) obj;
        return this.a == bihVar.a && e77.i(this.b, bihVar.b) && e77.i(this.c, bihVar.c) && e77.i(this.d, bihVar.d);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.c;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.d;
        return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        return fk2.o(tb2.s("TmdbFindTvSeasonResult(id=", this.a, ", name=", this.b, ", seasonNumber="), this.c, ", showId=", this.d, ")");
    }
}
