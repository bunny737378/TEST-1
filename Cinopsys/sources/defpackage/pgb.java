package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class pgb {
    public final String a;
    public final String b;
    public final String c;
    public final Integer d;

    public pgb(String str, String str2, String str3, Integer num) {
        str.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = num;
    }

    public final String a() {
        return this.c;
    }

    public final Integer b() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pgb)) {
            return false;
        }
        pgb pgbVar = (pgb) obj;
        return e77.i(this.a, pgbVar.a) && e77.i(this.b, pgbVar.b) && e77.i(this.c, pgbVar.c) && e77.i(this.d, pgbVar.d);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.d;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("PersonQuickMenuTarget(name=", this.a, ", headshotUrl=", this.b, ", backendId=");
        sbT.append(this.c);
        sbT.append(", tmdbPersonId=");
        sbT.append(this.d);
        sbT.append(")");
        return sbT.toString();
    }
}
