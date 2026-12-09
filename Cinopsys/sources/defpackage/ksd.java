package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ksd implements u4c {
    public final String a;
    public final Integer b;
    public final String c;
    public final String d;
    public final String e;
    public final Double f;

    public ksd(String str, Integer num, String str2, String str3, String str4, Double d) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = num;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = d;
    }

    @Override // defpackage.u4c
    public final String a() {
        return this.d;
    }

    @Override // defpackage.u4c
    public final String b() {
        return this.e;
    }

    @Override // defpackage.u4c
    public final Double c() {
        return this.f;
    }

    @Override // defpackage.u4c
    public final Integer d() {
        return this.b;
    }

    @Override // defpackage.u4c
    public final String e() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ksd)) {
            return false;
        }
        ksd ksdVar = (ksd) obj;
        return e77.i(this.a, ksdVar.a) && e77.i(this.b, ksdVar.b) && e77.i(this.c, ksdVar.c) && e77.i(this.d, ksdVar.d) && e77.i(this.e, ksdVar.e) && e77.i(this.f, ksdVar.f);
    }

    @Override // defpackage.u4c
    public final String getTitle() {
        return this.c;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Integer num = this.b;
        int iE = bjb.e((iHashCode + (num == null ? 0 : num.hashCode())) * 31, 31, this.c);
        String str = this.d;
        int iHashCode2 = (iE + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.e;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Double d = this.f;
        return (iHashCode3 + (d != null ? d.hashCode() : 0)) * 31;
    }

    public final String toString() {
        StringBuilder sbO = b3.o("SearchMediaItem(backendId=", this.a, ", tmdbId=", this.b, ", title=");
        tb2.A(sbO, this.c, ", posterUrl=", this.d, ", overview=");
        sbO.append(this.e);
        sbO.append(", rating=");
        sbO.append(this.f);
        sbO.append(", userRating=null)");
        return sbO.toString();
    }
}
