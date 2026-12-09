package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class exd implements uc2 {
    public static final dxd Companion = new dxd();
    public final String a;
    public final int b;
    public final Integer c;
    public final Integer d;

    public /* synthetic */ exd(int i, String str, int i2, Integer num, Integer num2) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, cxd.a.e());
            throw null;
        }
        this.a = str;
        this.b = i2;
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
        if (!(obj instanceof exd)) {
            return false;
        }
        exd exdVar = (exd) obj;
        return e77.i(this.a, exdVar.a) && this.b == exdVar.b && e77.i(this.c, exdVar.c) && e77.i(this.d, exdVar.d);
    }

    public final int hashCode() {
        int iB = bjb.b(this.b, this.a.hashCode() * 31, 31);
        Integer num = this.c;
        int iHashCode = (iB + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.d;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        return fk2.o(b3.n("SeasonDetailKey(showBackendId=", this.b, this.a, ", seasonNumber=", ", showTmdbId="), this.c, ", scrollToEpisode=", this.d, ")");
    }

    public exd(int i, Integer num, Integer num2, String str) {
        str.getClass();
        this.a = str;
        this.b = i;
        this.c = num;
        this.d = num2;
    }

    public /* synthetic */ exd(String str, int i, Integer num, Integer num2, int i2) {
        this(i, (i2 & 4) != 0 ? null : num, (i2 & 8) != 0 ? null : num2, str);
    }
}
