package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class x0g {
    public final l2d a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final boolean f;
    public final String g;
    public final long h;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ x0g(l2d l2dVar, String str, String str2, String str3, String str4, boolean z, String str5, int i) {
        String str6 = (i & 8) != 0 ? null : str3;
        String str7 = (i & 16) != 0 ? null : str4;
        boolean z2 = (i & 32) != 0 ? false : z;
        gu3 gu3Var = gu3.a;
        this(l2dVar, str, str2, str6, str7, z2, str5, gu3.A());
    }

    public final String a() {
        return this.e;
    }

    public final long b() {
        return this.h;
    }

    public final String c() {
        return this.d;
    }

    public final String d() {
        return this.g;
    }

    public final l2d e() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x0g)) {
            return false;
        }
        x0g x0gVar = (x0g) obj;
        return this.a == x0gVar.a && e77.i(this.b, x0gVar.b) && e77.i(this.c, x0gVar.c) && e77.i(this.d, x0gVar.d) && e77.i(this.e, x0gVar.e) && this.f == x0gVar.f && e77.i(this.g, x0gVar.g) && this.h == x0gVar.h;
    }

    public final String f() {
        return this.b;
    }

    public final String g() {
        return this.c;
    }

    public final boolean h() {
        return this.f;
    }

    public final int hashCode() {
        int iE = bjb.e(bjb.e(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        String str = this.d;
        int iHashCode = (iE + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.e;
        return Long.hashCode(this.h) + bjb.e(tb2.d((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.f), 31, this.g);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SocialRelationshipEntity(relationshipType=");
        sb.append(this.a);
        sb.append(", userSlug=");
        sb.append(this.b);
        sb.append(", username=");
        tb2.A(sb, this.c, ", displayName=", this.d, ", avatarUrl=");
        bvc.x(this.e, ", isVip=", ", relationshipAt=", sb, this.f);
        sb.append(this.g);
        sb.append(", cachedAt=");
        sb.append(this.h);
        sb.append(")");
        return sb.toString();
    }

    public x0g(l2d l2dVar, String str, String str2, String str3, String str4, boolean z, String str5, long j) {
        l2dVar.getClass();
        str.getClass();
        str2.getClass();
        str5.getClass();
        this.a = l2dVar;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = z;
        this.g = str5;
        this.h = j;
    }
}
