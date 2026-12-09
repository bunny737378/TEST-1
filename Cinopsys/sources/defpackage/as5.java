package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class as5 {
    public final String a;
    public final long b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final boolean g;
    public final String h;
    public final long i;
    public final String j;

    public as5(String str, long j, String str2, String str3, String str4, String str5, boolean z, String str6, long j2, String str7) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str6.getClass();
        str7.getClass();
        this.a = str;
        this.b = j;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = z;
        this.h = str6;
        this.i = j2;
        this.j = str7;
    }

    public final String a() {
        return this.f;
    }

    public final String b() {
        return this.e;
    }

    public final long c() {
        return this.i;
    }

    public final long d() {
        return this.b;
    }

    public final String e() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof as5)) {
            return false;
        }
        as5 as5Var = (as5) obj;
        return e77.i(this.a, as5Var.a) && this.b == as5Var.b && e77.i(this.c, as5Var.c) && e77.i(this.d, as5Var.d) && e77.i(this.e, as5Var.e) && e77.i(this.f, as5Var.f) && this.g == as5Var.g && e77.i(this.h, as5Var.h) && this.i == as5Var.i && e77.i(this.j, as5Var.j);
    }

    public final String f() {
        return this.j;
    }

    public final String g() {
        return this.c;
    }

    public final String h() {
        return this.d;
    }

    public final int hashCode() {
        int iE = bjb.e(bjb.e(bjb.d(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
        String str = this.e;
        int iHashCode = (iE + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f;
        return this.j.hashCode() + bjb.d(bjb.e(tb2.d((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.g), 31, this.h), 31, this.i);
    }

    public final String i() {
        return this.h;
    }

    public final boolean j() {
        return this.g;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FriendActivityEntity(ownerSlug=");
        sb.append(this.a);
        sb.append(", historyId=");
        sb.append(this.b);
        tb2.A(sb, ", userSlug=", this.c, ", username=", this.d);
        tb2.A(sb, ", displayName=", this.e, ", avatarUrl=", this.f);
        sb.append(", isFriend=");
        sb.append(this.g);
        sb.append(", watchedAt=");
        sb.append(this.h);
        bjb.B(sb, ", fetchedAt=", this.i, ", payload=");
        return tb2.q(sb, this.j, ")");
    }
}
