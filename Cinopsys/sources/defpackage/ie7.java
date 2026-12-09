package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ie7 {
    public static final he7 Companion = new he7();
    public final String a;
    public final String b;
    public final String c;

    public /* synthetic */ ie7(int i, String str, String str2, String str3) {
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
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ie7)) {
            return false;
        }
        ie7 ie7Var = (ie7) obj;
        return e77.i(this.a, ie7Var.a) && e77.i(this.b, ie7Var.b) && e77.i(this.c, ie7Var.c);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        return tb2.q(tb2.t("KlipyCategory(category=", this.a, ", query=", this.b, ", previewUrl="), this.c, ")");
    }
}
