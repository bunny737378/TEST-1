package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class fg {
    public final String a;
    public final String b;
    public final String c;
    public final String d;

    public fg(String str, String str2, String str3, String str4) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
    }

    public final String a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fg)) {
            return false;
        }
        fg fgVar = (fg) obj;
        return e77.i(this.a, fgVar.a) && e77.i(this.b, fgVar.b) && e77.i(this.c, fgVar.c) && e77.i(this.d, fgVar.d);
    }

    public final int hashCode() {
        int iE = bjb.e(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iE + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return cg5.r(tb2.t("ActivityFeedUser(slug=", this.a, ", username=", this.b, ", displayName="), this.c, ", avatarUrl=", this.d, ")");
    }
}
