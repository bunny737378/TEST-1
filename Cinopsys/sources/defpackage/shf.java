package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class shf {
    public final String a;
    public final String b;
    public final String c;

    public shf(String str, String str2, String str3) {
        str.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final String a() {
        return this.c;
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
        if (!(obj instanceof shf)) {
            return false;
        }
        shf shfVar = (shf) obj;
        return e77.i(this.a, shfVar.a) && e77.i(this.b, shfVar.b) && e77.i(this.c, shfVar.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return tb2.q(tb2.t("SimklPullPlanItem(type=", this.a, ", remoteTs=", this.b, ", localTs="), this.c, ")");
    }
}
