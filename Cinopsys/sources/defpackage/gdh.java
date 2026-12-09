package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class gdh {
    public final int a;
    public final String b;
    public final String c;

    public gdh(int i, String str, String str2) {
        str.getClass();
        str2.getClass();
        this.a = i;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gdh)) {
            return false;
        }
        gdh gdhVar = (gdh) obj;
        return this.a == gdhVar.a && e77.i(this.b, gdhVar.b) && e77.i(this.c, gdhVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + bjb.e(Integer.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        return tb2.q(tb2.s("TitleCountryEntity(tmdbId=", this.a, ", mediaType=", this.b, ", country="), this.c, ")");
    }
}
