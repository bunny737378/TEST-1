package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class naj {
    public static final maj Companion = new maj();
    public final String a;
    public final String b;
    public final String c;
    public final Integer d;
    public final Integer e;
    public final String f;
    public final String g;
    public final String h;

    public /* synthetic */ naj(int i, Integer num, Integer num2, String str, String str2, String str3, String str4, String str5, String str6) {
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
            this.d = num;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = num2;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str4;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = str5;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = str6;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof naj)) {
            return false;
        }
        naj najVar = (naj) obj;
        return e77.i(this.a, najVar.a) && e77.i(this.b, najVar.b) && e77.i(this.c, najVar.c) && e77.i(this.d, najVar.d) && e77.i(this.e, najVar.e) && e77.i(this.f, najVar.f) && e77.i(this.g, najVar.g) && e77.i(this.h, najVar.h);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.d;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.e;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str4 = this.f;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.g;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.h;
        return iHashCode7 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("WetrakrAttachment(type=", this.a, ", url=", this.b, ", previewUrl=");
        b3.v(this.d, this.c, ", width=", ", height=", sbT);
        fk2.v(this.e, ", provider=", this.f, ", providerId=", sbT);
        return cg5.r(sbT, this.g, ", status=", this.h, ")");
    }

    public naj(Integer num, Integer num2, String str) {
        this.a = "gif";
        this.b = str;
        this.c = null;
        this.d = num;
        this.e = num2;
        this.f = null;
        this.g = null;
        this.h = null;
    }
}
