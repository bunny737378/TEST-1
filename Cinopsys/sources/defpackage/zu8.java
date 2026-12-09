package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zu8 {
    public static final yu8 Companion = new yu8();
    public final Long a;
    public final Long b;
    public final String c;
    public final zs8 d;
    public final String e;
    public final Integer f;
    public final String g;
    public final String h;

    public /* synthetic */ zu8(int i, Long l, Long l2, String str, zs8 zs8Var, String str2, Integer num, String str3, String str4) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = l;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = l2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = zs8Var;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str2;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = num;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = str3;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = str4;
        }
    }

    public static zu8 a(zu8 zu8Var, String str) {
        return new zu8(zu8Var.a, zu8Var.b, str, zu8Var.d, zu8Var.e, zu8Var.f, zu8Var.g, zu8Var.h);
    }

    public final zs8 b() {
        return this.d;
    }

    public final String c() {
        return this.c;
    }

    public final String d() {
        return this.h;
    }

    public final Long e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zu8)) {
            return false;
        }
        zu8 zu8Var = (zu8) obj;
        return e77.i(this.a, zu8Var.a) && e77.i(this.b, zu8Var.b) && e77.i(this.c, zu8Var.c) && e77.i(this.d, zu8Var.d) && e77.i(this.e, zu8Var.e) && e77.i(this.f, zu8Var.f) && e77.i(this.g, zu8Var.g) && e77.i(this.h, zu8Var.h);
    }

    public final Integer f() {
        return this.f;
    }

    public final String g() {
        return this.e;
    }

    public final Integer h() {
        Integer num;
        zs8 zs8Var = this.d;
        if (zs8Var != null && (num = zs8Var.b) != null) {
            return num;
        }
        Long l = this.a;
        if (l != null) {
            return Integer.valueOf((int) l.longValue());
        }
        return null;
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.b;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str = this.c;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        zs8 zs8Var = this.d;
        int iHashCode4 = (iHashCode3 + (zs8Var == null ? 0 : zs8Var.hashCode())) * 31;
        String str2 = this.e;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.f;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.g;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.h;
        return iHashCode7 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MdblistListItem(id=");
        sb.append(this.a);
        sb.append(", rank=");
        sb.append(this.b);
        sb.append(", mediatype=");
        sb.append(this.c);
        sb.append(", ids=");
        sb.append(this.d);
        sb.append(", title=");
        b3.v(this.f, this.e, ", releaseYear=", ", releaseDate=", sb);
        return cg5.r(sb, this.g, ", poster=", this.h, ")");
    }

    public zu8(Long l, Long l2, String str, zs8 zs8Var, String str2, Integer num, String str3, String str4) {
        this.a = l;
        this.b = l2;
        this.c = str;
        this.d = zs8Var;
        this.e = str2;
        this.f = num;
        this.g = str3;
        this.h = str4;
    }
}
