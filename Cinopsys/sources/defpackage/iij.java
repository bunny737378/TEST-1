package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class iij {
    public static final hij Companion = new hij();
    public final String a;
    public final String b;
    public final String c;

    public /* synthetic */ iij(int i, String str, String str2, String str3) {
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
        if (!(obj instanceof iij)) {
            return false;
        }
        iij iijVar = (iij) obj;
        return e77.i(this.a, iijVar.a) && e77.i(this.b, iijVar.b) && e77.i(this.c, iijVar.c);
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
        return tb2.q(tb2.t("WetrakrDynamicSummary(key=", this.a, ", label=", this.b, ", value="), this.c, ")");
    }
}
