package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class cgh {
    public static final bgh Companion = new bgh();
    public final int a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final Integer f;
    public final Double g;

    public /* synthetic */ cgh(int i, int i2, String str, String str2, String str3, String str4, Integer num, Double d) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, agh.a.e());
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
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str4;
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
    }

    public final String a() {
        return this.d;
    }

    public final Integer b() {
        return this.f;
    }

    public final int c() {
        return this.a;
    }

    public final String d() {
        return this.c;
    }

    public final String e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cgh)) {
            return false;
        }
        cgh cghVar = (cgh) obj;
        return this.a == cghVar.a && e77.i(this.b, cghVar.b) && e77.i(this.c, cghVar.c) && e77.i(this.d, cghVar.d) && e77.i(this.e, cghVar.e) && e77.i(this.f, cghVar.f) && e77.i(this.g, cghVar.g);
    }

    public final Double f() {
        return this.g;
    }

    public final String g() {
        return this.e;
    }

    public final int hashCode() {
        int iE = bjb.e(Integer.hashCode(this.a) * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iE + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.f;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Double d = this.g;
        return iHashCode4 + (d != null ? d.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbS = tb2.s("TmdbCrewMember(id=", this.a, ", name=", this.b, ", job=");
        tb2.A(sbS, this.c, ", department=", this.d, ", profilePath=");
        b3.v(this.f, this.e, ", gender=", ", popularity=", sbS);
        sbS.append(this.g);
        sbS.append(")");
        return sbS.toString();
    }
}
