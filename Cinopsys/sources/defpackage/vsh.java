package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class vsh {
    public static final ush Companion = new ush();
    public final String a;
    public final String b;
    public final boolean c;
    public final String d;

    public /* synthetic */ vsh(int i, String str, String str2, String str3, boolean z) {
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
            this.c = false;
        } else {
            this.c = z;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vsh)) {
            return false;
        }
        vsh vshVar = (vsh) obj;
        return e77.i(this.a, vshVar.a) && e77.i(this.b, vshVar.b) && this.c == vshVar.c && e77.i(this.d, vshVar.d);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iD = tb2.d((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.c);
        String str3 = this.d;
        return iD + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("TraktAccount(timezone=", this.a, ", dateFormat=", this.b, ", time24hr=");
        sbT.append(this.c);
        sbT.append(", coverImage=");
        sbT.append(this.d);
        sbT.append(")");
        return sbT.toString();
    }
}
