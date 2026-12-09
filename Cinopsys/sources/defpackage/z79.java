package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class z79 {
    public static final y79 Companion = new y79();
    public final String a;
    public final String b;
    public final String c;
    public final Boolean d;
    public final Boolean e;
    public final Integer f;
    public final Integer g;
    public final String h;
    public final String i;

    public /* synthetic */ z79(int i, String str, String str2, String str3, Boolean bool, Boolean bool2, Integer num, Integer num2, String str4, String str5) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str3;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = bool;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = bool2;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = num;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = num2;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = str4;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = str5;
        }
    }

    public final String a() {
        return this.c;
    }

    public final String b() {
        return this.h;
    }

    public final String c() {
        String str = this.b;
        if (str != null) {
            if (str.length() <= 0) {
                str = null;
            }
            if (str != null) {
                return str;
            }
        }
        return this.a;
    }

    public final Integer d() {
        return this.f;
    }

    public final Integer e() {
        return this.g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z79)) {
            return false;
        }
        z79 z79Var = (z79) obj;
        return e77.i(this.a, z79Var.a) && e77.i(this.b, z79Var.b) && e77.i(this.c, z79Var.c) && e77.i(this.d, z79Var.d) && e77.i(this.e, z79Var.e) && e77.i(this.f, z79Var.f) && e77.i(this.g, z79Var.g) && e77.i(this.h, z79Var.h) && e77.i(this.i, z79Var.i);
    }

    public final Boolean f() {
        return this.e;
    }

    public final String g() {
        return this.i;
    }

    public final String h() {
        return this.a;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.d;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.e;
        int iHashCode5 = (iHashCode4 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Integer num = this.f;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.g;
        int iHashCode7 = (iHashCode6 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str4 = this.h;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.i;
        return iHashCode8 + (str5 != null ? str5.hashCode() : 0);
    }

    public final Boolean i() {
        return this.d;
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("MdblistUserProfileUser(username=", this.a, ", name=", this.b, ", avatarUrl=");
        sbT.append(this.c);
        sbT.append(", isPrivate=");
        sbT.append(this.d);
        sbT.append(", followsYou=");
        sbT.append(this.e);
        sbT.append(", followersCount=");
        sbT.append(this.f);
        sbT.append(", followingCount=");
        fk2.v(this.g, ", dateJoined=", this.h, ", lastActive=", sbT);
        return tb2.q(sbT, this.i, ")");
    }
}
