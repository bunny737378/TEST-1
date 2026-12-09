package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class o9b {
    public static final n9b Companion = new n9b();
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;

    public /* synthetic */ o9b(int i, String str, String str2, String str3, String str4, String str5) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, m9b.a.e());
            throw null;
        }
        this.a = str;
        this.b = str2;
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str3;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str4;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str5;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o9b)) {
            return false;
        }
        o9b o9bVar = (o9b) obj;
        return e77.i(this.a, o9bVar.a) && e77.i(this.b, o9bVar.b) && e77.i(this.c, o9bVar.c) && e77.i(this.d, o9bVar.d) && e77.i(this.e, o9bVar.e);
    }

    public final int hashCode() {
        int iE = bjb.e(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iE + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OfferOverride(offerName=");
        sb.append(this.a);
        sb.append(", offerDetails=");
        sb.append(this.b);
        sb.append(", offerDetailsWithIntroOffer=");
        sb.append(this.c);
        sb.append(", offerDetailsWithMultipleIntroOffers=");
        sb.append(this.d);
        sb.append(", offerBadge=");
        return tb2.p(sb, this.e, ')');
    }
}
