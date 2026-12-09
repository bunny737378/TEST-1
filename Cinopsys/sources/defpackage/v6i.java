package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class v6i {
    public final String a;
    public final String b;
    public final Integer c;
    public final String d;
    public final Integer e;
    public final Double f;
    public final int g;
    public final int h;
    public final String i;
    public final String j;
    public final int k;

    public v6i(String str, String str2, Integer num, String str3, Integer num2, Double d, int i, int i2, String str4, String str5, int i3) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = num;
        this.d = str3;
        this.e = num2;
        this.f = d;
        this.g = i;
        this.h = i2;
        this.i = str4;
        this.j = str5;
        this.k = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v6i)) {
            return false;
        }
        v6i v6iVar = (v6i) obj;
        return e77.i(this.a, v6iVar.a) && e77.i(this.b, v6iVar.b) && e77.i(this.c, v6iVar.c) && e77.i(this.d, v6iVar.d) && e77.i(this.e, v6iVar.e) && e77.i(this.f, v6iVar.f) && this.g == v6iVar.g && this.h == v6iVar.h && e77.i(this.i, v6iVar.i) && e77.i(this.j, v6iVar.j) && this.k == v6iVar.k;
    }

    public final int hashCode() {
        int iE = bjb.e(this.a.hashCode() * 31, 31, this.b);
        Integer num = this.c;
        int iHashCode = (iE + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.d;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.e;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Double d = this.f;
        int iB = bjb.b(this.h, bjb.b(this.g, (iHashCode3 + (d == null ? 0 : d.hashCode())) * 31, 31), 31);
        String str2 = this.i;
        int iHashCode4 = (iB + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.j;
        return Integer.hashCode(this.k) + ((iHashCode4 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("ShowUpdate(backendId=", this.a, ", title=", this.b, ", year=");
        fk2.v(this.c, ", firstAired=", this.d, ", runtime=", sbT);
        fk2.x(sbT, this.e, ", rating=", this.f, ", completedEpisodes=");
        lra.B(sbT, this.g, ", specialsCompleted=", this.h, ", lastWatchedAt=");
        tb2.A(sbT, this.i, ", backendLastUpdatedAt=", this.j, ", plays=");
        return bjb.r(sbT, this.k, ")");
    }
}
