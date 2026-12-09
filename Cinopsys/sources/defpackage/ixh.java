package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ixh {
    public static final hxh Companion = new hxh();
    public final int a;
    public final int b;
    public final String c;
    public final fxh d;
    public final String e;
    public final Integer f;
    public final Double g;
    public final bzh h;

    public /* synthetic */ ixh(int i, int i2, int i3, String str, fxh fxhVar, String str2, Integer num, Double d, bzh bzhVar) {
        if (11 != (i & 11)) {
            n7b.c0(i, 11, gxh.a.e());
            throw null;
        }
        this.a = i2;
        this.b = i3;
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str;
        }
        this.d = fxhVar;
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str2;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = num;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = d;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = bzhVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ixh)) {
            return false;
        }
        ixh ixhVar = (ixh) obj;
        return this.a == ixhVar.a && this.b == ixhVar.b && e77.i(this.c, ixhVar.c) && e77.i(this.d, ixhVar.d) && e77.i(this.e, ixhVar.e) && e77.i(this.f, ixhVar.f) && e77.i(this.g, ixhVar.g) && e77.i(this.h, ixhVar.h);
    }

    public final int hashCode() {
        int iB = bjb.b(this.b, Integer.hashCode(this.a) * 31, 31);
        String str = this.c;
        int iHashCode = (this.d.hashCode() + ((iB + (str == null ? 0 : str.hashCode())) * 31)) * 31;
        String str2 = this.e;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.f;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Double d = this.g;
        int iHashCode4 = (iHashCode3 + (d == null ? 0 : d.hashCode())) * 31;
        bzh bzhVar = this.h;
        return iHashCode4 + (bzhVar != null ? bzhVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbS = cg5.s(this.a, this.b, "TraktEpisodeMinimal(season=", ", number=", ", title=");
        sbS.append(this.c);
        sbS.append(", ids=");
        sbS.append(this.d);
        sbS.append(", firstAired=");
        b3.v(this.f, this.e, ", runtime=", ", rating=", sbS);
        sbS.append(this.g);
        sbS.append(", images=");
        sbS.append(this.h);
        sbS.append(")");
        return sbS.toString();
    }

    public ixh(int i, int i2, String str, fxh fxhVar, bzh bzhVar) {
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = fxhVar;
        this.e = null;
        this.f = null;
        this.g = null;
        this.h = bzhVar;
    }
}
