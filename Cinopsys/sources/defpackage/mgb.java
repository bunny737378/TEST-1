package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class mgb {
    public final int a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final Integer g;

    public mgb(int i, String str, String str2, String str3, String str4, String str5, Integer num) {
        bjb.z(str, str2, str4);
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mgb)) {
            return false;
        }
        mgb mgbVar = (mgb) obj;
        return this.a == mgbVar.a && e77.i(this.b, mgbVar.b) && e77.i(this.c, mgbVar.c) && e77.i(this.d, mgbVar.d) && e77.i(this.e, mgbVar.e) && e77.i(this.f, mgbVar.f) && e77.i(this.g, mgbVar.g);
    }

    public final int hashCode() {
        int iE = bjb.e(bjb.e(Integer.hashCode(this.a) * 31, 31, this.b), 31, this.c);
        String str = this.d;
        int iE2 = bjb.e((iE + (str == null ? 0 : str.hashCode())) * 31, 31, this.e);
        String str2 = this.f;
        int iHashCode = (iE2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.g;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbS = tb2.s("PersonMediaTitle(tmdbId=", this.a, ", mediaType=", this.b, ", title=");
        tb2.A(sbS, this.c, ", posterUrl=", this.d, ", backendId=");
        tb2.A(sbS, this.e, ", animeType=", this.f, ", airedEpisodes=");
        return fk2.n(sbS, this.g, ")");
    }
}
