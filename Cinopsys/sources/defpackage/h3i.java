package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class h3i {
    public static final g3i Companion = new g3i();
    public final String a;
    public final yyh b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final cci k;
    public final k3i l;

    public /* synthetic */ h3i(int i, String str, yyh yyhVar, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, cci cciVar, k3i k3iVar) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, f3i.a.e());
            throw null;
        }
        this.a = str;
        this.b = yyhVar;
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
            this.f = str5;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = str6;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = str7;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = str8;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = str9;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = cciVar;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = k3iVar;
        }
    }

    public final String a() {
        return this.c;
    }

    public final String b() {
        return this.d;
    }

    public final String c() {
        return this.f;
    }

    public final String d() {
        return this.e;
    }

    public final String e() {
        return this.h;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h3i)) {
            return false;
        }
        h3i h3iVar = (h3i) obj;
        return e77.i(this.a, h3iVar.a) && e77.i(this.b, h3iVar.b) && e77.i(this.c, h3iVar.c) && e77.i(this.d, h3iVar.d) && e77.i(this.e, h3iVar.e) && e77.i(this.f, h3iVar.f) && e77.i(this.g, h3iVar.g) && e77.i(this.h, h3iVar.h) && e77.i(this.i, h3iVar.i) && e77.i(this.j, h3iVar.j) && e77.i(this.k, h3iVar.k) && e77.i(this.l, h3iVar.l);
    }

    public final String f() {
        return this.g;
    }

    public final yyh g() {
        return this.b;
    }

    public final k3i h() {
        return this.l;
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        String str = this.c;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.g;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.h;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.i;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.j;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        cci cciVar = this.k;
        int iHashCode10 = (iHashCode9 + (cciVar == null ? 0 : cciVar.hashCode())) * 31;
        k3i k3iVar = this.l;
        return iHashCode10 + (k3iVar != null ? k3iVar.hashCode() : 0);
    }

    public final String i() {
        return this.i;
    }

    public final String j() {
        return this.a;
    }

    public final cci k() {
        return this.k;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TraktPerson(name=");
        sb.append(this.a);
        sb.append(", ids=");
        sb.append(this.b);
        sb.append(", biography=");
        tb2.A(sb, this.c, ", birthday=", this.d, ", death=");
        tb2.A(sb, this.e, ", birthplace=", this.f, ", homepage=");
        tb2.A(sb, this.g, ", gender=", this.h, ", knownForDepartment=");
        tb2.A(sb, this.i, ", updatedAt=", this.j, ", socialIds=");
        sb.append(this.k);
        sb.append(", images=");
        sb.append(this.l);
        sb.append(")");
        return sb.toString();
    }

    public h3i(String str, yyh yyhVar, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, cci cciVar, k3i k3iVar) {
        yyhVar.getClass();
        this.a = str;
        this.b = yyhVar;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = str6;
        this.h = str7;
        this.i = str8;
        this.j = str9;
        this.k = cciVar;
        this.l = k3iVar;
    }
}
