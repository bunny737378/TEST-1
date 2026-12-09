package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class wef {
    public static final vef Companion = new vef();
    public final String a;
    public final String b;
    public final String c;
    public final fbf d;
    public final Boolean e;

    public /* synthetic */ wef(int i, String str, String str2, String str3, fbf fbfVar, Boolean bool) {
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
            this.d = fbfVar;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = bool;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wef)) {
            return false;
        }
        wef wefVar = (wef) obj;
        return e77.i(this.a, wefVar.a) && e77.i(this.b, wefVar.b) && e77.i(this.c, wefVar.c) && e77.i(this.d, wefVar.d) && e77.i(this.e, wefVar.e);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        fbf fbfVar = this.d;
        int iHashCode4 = (iHashCode3 + (fbfVar == null ? 0 : fbfVar.hashCode())) * 31;
        Boolean bool = this.e;
        return iHashCode4 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("SimklListWriteRequest(name=", this.a, ", mediaType=", this.b, ", privacy=");
        sbT.append(this.c);
        sbT.append(", description=");
        sbT.append(this.d);
        sbT.append(", displayNumber=");
        sbT.append(this.e);
        sbT.append(")");
        return sbT.toString();
    }

    public wef(String str, String str2, String str3, fbf fbfVar, Boolean bool) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = fbfVar;
        this.e = bool;
    }

    public /* synthetic */ wef(String str, String str2, fbf fbfVar, Boolean bool) {
        this(str, null, str2, fbfVar, bool);
    }
}
