package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class imh {
    public static final hmh Companion = new hmh();
    public final String a;
    public final String b;
    public final lmh c;
    public final String d;
    public final String e;
    public final String f;

    public /* synthetic */ imh(int i, String str, String str2, lmh lmhVar, String str3, String str4, String str5) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, gmh.a.e());
            throw null;
        }
        this.a = str;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = lmhVar;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str3;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str4;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str5;
        }
    }

    public final String a() {
        return this.b;
    }

    public final lmh b() {
        return this.c;
    }

    public final String c() {
        return this.d;
    }

    public final String d() {
        return this.e;
    }

    public final String e() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof imh)) {
            return false;
        }
        imh imhVar = (imh) obj;
        return e77.i(this.a, imhVar.a) && e77.i(this.b, imhVar.b) && e77.i(this.c, imhVar.c) && e77.i(this.d, imhVar.d) && e77.i(this.e, imhVar.e) && e77.i(this.f, imhVar.f);
    }

    public final String f() {
        return this.f;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        lmh lmhVar = this.c;
        int iHashCode3 = (iHashCode2 + (lmhVar == null ? 0 : lmhVar.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("TmdbReview(id=", this.a, ", author=", this.b, ", authorDetails=");
        sbT.append(this.c);
        sbT.append(", content=");
        sbT.append(this.d);
        sbT.append(", createdAt=");
        return cg5.r(sbT, this.e, ", updatedAt=", this.f, ")");
    }
}
