package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class weh {
    public static final veh Companion = new veh();
    public final int a;
    public final String b;
    public final String c;
    public final Integer d;
    public final String e;
    public final String f;
    public final Integer g;
    public final Double h;

    public /* synthetic */ weh(int i, int i2, Double d, Integer num, Integer num2, String str, String str2, String str3, String str4) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, ueh.a.e());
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
            this.d = num;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str3;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str4;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = num2;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = d;
        }
    }

    public final String a() {
        return this.c;
    }

    public final Integer b() {
        return this.g;
    }

    public final int c() {
        return this.a;
    }

    public final String d() {
        return this.b;
    }

    public final Integer e() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof weh)) {
            return false;
        }
        weh wehVar = (weh) obj;
        return this.a == wehVar.a && e77.i(this.b, wehVar.b) && e77.i(this.c, wehVar.c) && e77.i(this.d, wehVar.d) && e77.i(this.e, wehVar.e) && e77.i(this.f, wehVar.f) && e77.i(this.g, wehVar.g) && e77.i(this.h, wehVar.h);
    }

    public final Double f() {
        return this.h;
    }

    public final String g() {
        return this.e;
    }

    public final int hashCode() {
        int iE = bjb.e(Integer.hashCode(this.a) * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iE + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.d;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.e;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num2 = this.g;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Double d = this.h;
        return iHashCode5 + (d != null ? d.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbS = tb2.s("TmdbCastMember(id=", this.a, ", name=", this.b, ", character=");
        b3.v(this.d, this.c, ", order=", ", profilePath=", sbS);
        tb2.A(sbS, this.e, ", knownForDepartment=", this.f, ", gender=");
        sbS.append(this.g);
        sbS.append(", popularity=");
        sbS.append(this.h);
        sbS.append(")");
        return sbS.toString();
    }
}
