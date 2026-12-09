package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class mje {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final Boolean e;
    public final Boolean f;
    public final Boolean g;
    public final Boolean h;

    public /* synthetic */ mje(String str, String str2, String str3, String str4, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, int i) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : bool, (i & 32) != 0 ? null : bool2, (i & 64) != 0 ? null : bool3, (i & 128) != 0 ? null : bool4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mje)) {
            return false;
        }
        mje mjeVar = (mje) obj;
        return e77.i(this.a, mjeVar.a) && e77.i(this.b, mjeVar.b) && e77.i(this.c, mjeVar.c) && e77.i(this.d, mjeVar.d) && e77.i(this.e, mjeVar.e) && e77.i(this.f, mjeVar.f) && e77.i(this.g, mjeVar.g) && e77.i(this.h, mjeVar.h);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.e;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.f;
        int iHashCode6 = (iHashCode5 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.g;
        int iHashCode7 = (iHashCode6 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.h;
        return iHashCode7 + (bool4 != null ? bool4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("ShareCardChoice(design=", this.a, ", format=", this.b, ", theme=");
        tb2.A(sbT, this.c, ", textOnCard=", this.d, ", showRating=");
        sbT.append(this.e);
        sbT.append(", otherRatings=");
        sbT.append(this.f);
        sbT.append(", watchedDate=");
        sbT.append(this.g);
        sbT.append(", backdrop=");
        sbT.append(this.h);
        sbT.append(")");
        return sbT.toString();
    }

    public mje(String str, String str2, String str3, String str4, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = bool;
        this.f = bool2;
        this.g = bool3;
        this.h = bool4;
    }
}
