package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class le7 {
    public static final ke7 Companion = new ke7();
    public final Long a;
    public final String b;
    public final String c;
    public final String d;
    public final oe7 e;
    public final String f;

    public /* synthetic */ le7(int i, Long l, String str, String str2, String str3, oe7 oe7Var, String str4) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = l;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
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
            this.e = oe7Var;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str4;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof le7)) {
            return false;
        }
        le7 le7Var = (le7) obj;
        return e77.i(this.a, le7Var.a) && e77.i(this.b, le7Var.b) && e77.i(this.c, le7Var.c) && e77.i(this.d, le7Var.d) && e77.i(this.e, le7Var.e) && e77.i(this.f, le7Var.f);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        oe7 oe7Var = this.e;
        int iHashCode5 = (iHashCode4 + (oe7Var == null ? 0 : oe7Var.hashCode())) * 31;
        String str4 = this.f;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbN = bvc.n("KlipyGif(id=", this.a, ", slug=", this.b, ", title=");
        tb2.A(sbN, this.c, ", type=", this.d, ", file=");
        sbN.append(this.e);
        sbN.append(", blurPreview=");
        sbN.append(this.f);
        sbN.append(")");
        return sbN.toString();
    }
}
