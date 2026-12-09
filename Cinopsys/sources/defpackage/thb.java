package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class thb {
    public final String a;
    public final String b;
    public final String c;

    public thb(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final String a() {
        return this.b;
    }

    public final String b() {
        return this.a;
    }

    public final String c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof thb)) {
            return false;
        }
        thb thbVar = (thb) obj;
        return e77.i(this.a, thbVar.a) && e77.i(this.b, thbVar.b) && e77.i(this.c, thbVar.c);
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
        return tb2.q(tb2.t("PersonTranslation(name=", this.a, ", biography=", this.b, ", placeOfBirth="), this.c, ")");
    }
}
