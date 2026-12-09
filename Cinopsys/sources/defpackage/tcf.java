package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class tcf {
    public final String a;
    public final String b;
    public final String c;

    public tcf(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tcf)) {
            return false;
        }
        tcf tcfVar = (tcf) obj;
        return e77.i(this.a, tcfVar.a) && e77.i(this.b, tcfVar.b) && e77.i(this.c, tcfVar.c);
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
        return tb2.q(tb2.t("SimklListOwner(id=", this.a, ", name=", this.b, ", avatarUrl="), this.c, ")");
    }
}
