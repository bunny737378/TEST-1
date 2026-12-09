package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class klh {
    public static final jlh Companion = new jlh();
    public final int a;
    public final String b;
    public final String c;
    public final String d;

    public /* synthetic */ klh(int i, int i2, String str, String str2, String str3) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, ilh.a.e());
            throw null;
        }
        this.a = i2;
        this.b = str;
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str2;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str3;
        }
    }

    public final int a() {
        return this.a;
    }

    public final String b() {
        return this.c;
    }

    public final String c() {
        return this.b;
    }

    public final String d() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof klh)) {
            return false;
        }
        klh klhVar = (klh) obj;
        return this.a == klhVar.a && e77.i(this.b, klhVar.b) && e77.i(this.c, klhVar.c) && e77.i(this.d, klhVar.d);
    }

    public final int hashCode() {
        int iE = bjb.e(Integer.hashCode(this.a) * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iE + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return cg5.r(tb2.s("TmdbProductionCompany(id=", this.a, ", name=", this.b, ", logoPath="), this.c, ", originCountry=", this.d, ")");
    }
}
