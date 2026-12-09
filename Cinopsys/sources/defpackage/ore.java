package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ore {
    public final String a;
    public final String b;
    public final String c;

    public ore(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final String a() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ore)) {
            return false;
        }
        ore oreVar = (ore) obj;
        return e77.i(this.a, oreVar.a) && e77.i(this.b, oreVar.b) && e77.i(this.c, oreVar.c);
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
        return tb2.q(tb2.t("ShowAirs(day=", this.a, ", time=", this.b, ", timezone="), this.c, ")");
    }
}
