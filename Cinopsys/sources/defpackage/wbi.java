package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class wbi {
    public static final vbi Companion = new vbi();
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final zbi e;
    public final String f;
    public final String g;
    public final pb7 h;

    public /* synthetic */ wbi(int i, String str, String str2, String str3, String str4, zbi zbiVar, String str5, String str6, pb7 pb7Var) {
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
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str4;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = zbiVar;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str5;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = str6;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = pb7Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wbi)) {
            return false;
        }
        wbi wbiVar = (wbi) obj;
        return e77.i(this.a, wbiVar.a) && e77.i(this.b, wbiVar.b) && e77.i(this.c, wbiVar.c) && e77.i(this.d, wbiVar.d) && e77.i(this.e, wbiVar.e) && e77.i(this.f, wbiVar.f) && e77.i(this.g, wbiVar.g) && e77.i(this.h, wbiVar.h);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        zbi zbiVar = this.e;
        int iHashCode5 = (iHashCode4 + (zbiVar == null ? 0 : zbiVar.hashCode())) * 31;
        String str5 = this.f;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.g;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        pb7 pb7Var = this.h;
        return iHashCode7 + (pb7Var != null ? pb7Var.q.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("TraktSmartList(name=", this.a, ", privacy=", this.b, ", createdAt=");
        tb2.A(sbT, this.c, ", updatedAt=", this.d, ", ids=");
        sbT.append(this.e);
        sbT.append(", source=");
        sbT.append(this.f);
        sbT.append(", mediaType=");
        sbT.append(this.g);
        sbT.append(", filters=");
        sbT.append(this.h);
        sbT.append(")");
        return sbT.toString();
    }
}
