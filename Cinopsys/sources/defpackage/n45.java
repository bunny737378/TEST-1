package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class n45 {
    public final String a;
    public final wh9 b;
    public final String c;
    public final String d;
    public final int e;
    public final Long f;
    public final boolean g;

    public n45(String str, wh9 wh9Var, String str2, String str3, int i, Long l, boolean z) {
        str.getClass();
        wh9Var.getClass();
        str2.getClass();
        this.a = str;
        this.b = wh9Var;
        this.c = str2;
        this.d = str3;
        this.e = i;
        this.f = l;
        this.g = z;
    }

    public final String a() {
        return this.a;
    }

    public final wh9 b() {
        return this.b;
    }

    public final Long c() {
        return this.f;
    }

    public final String d() {
        return this.c;
    }

    public final String e() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n45)) {
            return false;
        }
        n45 n45Var = (n45) obj;
        return e77.i(this.a, n45Var.a) && this.b == n45Var.b && e77.i(this.c, n45Var.c) && e77.i(this.d, n45Var.d) && this.e == n45Var.e && e77.i(this.f, n45Var.f) && this.g == n45Var.g;
    }

    public final int f() {
        return this.e;
    }

    public final boolean g() {
        return this.g;
    }

    public final int hashCode() {
        int iE = bjb.e(fk2.e(this.b, this.a.hashCode() * 31, 31), 31, this.c);
        String str = this.d;
        int iB = bjb.b(this.e, (iE + (str == null ? 0 : str.hashCode())) * 31, 31);
        Long l = this.f;
        return Boolean.hashCode(this.g) + ((iB + (l != null ? l.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FavouriteItemEntity(backendId=");
        sb.append(this.a);
        sb.append(", itemMediaType=");
        sb.append(this.b);
        sb.append(", listedAt=");
        tb2.A(sb, this.c, ", notes=", this.d, ", rank=");
        sb.append(this.e);
        sb.append(", listItemId=");
        sb.append(this.f);
        sb.append(", remoteConfirmed=");
        return lra.r(sb, this.g, ")");
    }

    public /* synthetic */ n45(String str, wh9 wh9Var, String str2, int i) {
        this(str, wh9Var, str2, null, 0, null, (i & 64) == 0);
    }
}
