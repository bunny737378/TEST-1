package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class cr9 {
    public static final br9 Companion = new br9();
    public final String a;
    public final String b;
    public final String c;
    public final String d;

    public /* synthetic */ cr9(String str, int i, String str2, String str3, String str4) {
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
            this.d = str4;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cr9)) {
            return false;
        }
        cr9 cr9Var = (cr9) obj;
        return e77.i(this.a, cr9Var.a) && e77.i(this.b, cr9Var.b) && e77.i(this.c, cr9Var.c) && e77.i(this.d, cr9Var.d);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.d;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        return cg5.r(tb2.t("ModerationReportAuthor(username=", this.a, ", name=", this.b, ", slug="), this.c, ", profileUrl=", this.d, ")");
    }

    public cr9(String str, String str2, String str3, String str4) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
    }
}
