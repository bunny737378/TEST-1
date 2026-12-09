package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zme {
    public final String a;
    public final String b;
    public final String c;

    public zme(String str, String str2, String str3) {
        str.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zme)) {
            return false;
        }
        zme zmeVar = (zme) obj;
        return e77.i(this.a, zmeVar.a) && e77.i(this.b, zmeVar.b) && e77.i(this.c, zmeVar.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return tb2.q(tb2.t("ShareIdentity(name=", this.a, ", username=", this.b, ", avatarUrl="), this.c, ")");
    }
}
