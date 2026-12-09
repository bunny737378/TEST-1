package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class lmh {
    public static final kmh Companion = new kmh();
    public final String a;
    public final String b;
    public final String c;
    public final Double d;

    public /* synthetic */ lmh(int i, String str, String str2, String str3, Double d) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str3;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = d;
        }
    }

    public final String a() {
        return this.c;
    }

    public final String b() {
        return this.a;
    }

    public final Double c() {
        return this.d;
    }

    public final String d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lmh)) {
            return false;
        }
        lmh lmhVar = (lmh) obj;
        return e77.i(this.a, lmhVar.a) && e77.i(this.b, lmhVar.b) && e77.i(this.c, lmhVar.c) && e77.i(this.d, lmhVar.d);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Double d = this.d;
        return iHashCode3 + (d != null ? d.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("TmdbReviewAuthor(name=", this.a, ", username=", this.b, ", avatarPath=");
        sbT.append(this.c);
        sbT.append(", rating=");
        sbT.append(this.d);
        sbT.append(")");
        return sbT.toString();
    }
}
