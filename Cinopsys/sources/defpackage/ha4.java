package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ha4 {
    public final String a;
    public final String b;

    public ha4(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
    }

    public static ha4 a(ha4 ha4Var, String str) {
        String str2 = ha4Var.a;
        str2.getClass();
        return new ha4(str2, str);
    }

    public final String b() {
        return this.b;
    }

    public final String c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ha4)) {
            return false;
        }
        ha4 ha4Var = (ha4) obj;
        return e77.i(this.a, ha4Var.a) && e77.i(this.b, ha4Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return bjb.q("DiscoverGenre(slug=", this.a, ", displayName=", this.b, ")");
    }
}
