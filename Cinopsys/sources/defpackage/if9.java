package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class if9 {
    public static final hf9 Companion = new hf9();
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final Integer f;

    public /* synthetic */ if9(int i, String str, String str2, String str3, String str4, String str5, Integer num) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, gf9.a.e());
            throw null;
        }
        this.a = str;
        this.b = str2;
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
            this.e = str5;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = num;
        }
    }

    public static if9 a(if9 if9Var, String str, String str2, int i) {
        String str3 = if9Var.a;
        String str4 = if9Var.b;
        if ((i & 4) != 0) {
            str = if9Var.c;
        }
        String str5 = str;
        String str6 = if9Var.d;
        if ((i & 16) != 0) {
            str2 = if9Var.e;
        }
        Integer num = if9Var.f;
        str3.getClass();
        str4.getClass();
        return new if9(num, str3, str4, str5, str6, str2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof if9)) {
            return false;
        }
        if9 if9Var = (if9) obj;
        return e77.i(this.a, if9Var.a) && e77.i(this.b, if9Var.b) && e77.i(this.c, if9Var.c) && e77.i(this.d, if9Var.d) && e77.i(this.e, if9Var.e) && e77.i(this.f, if9Var.f);
    }

    public final int hashCode() {
        int iE = bjb.e(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iE + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.f;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("MediaPerson(id=", this.a, ", name=", this.b, ", character=");
        tb2.A(sbT, this.c, ", avatarUrl=", this.d, ", job=");
        sbT.append(this.e);
        sbT.append(", tmdbId=");
        sbT.append(this.f);
        sbT.append(")");
        return sbT.toString();
    }

    public if9(Integer num, String str, String str2, String str3, String str4, String str5) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = num;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ if9(String str, String str2, String str3, String str4, String str5, Integer num, int i) {
        Integer num2;
        String str6;
        str3 = (i & 4) != 0 ? null : str3;
        str5 = (i & 16) != 0 ? null : str5;
        if ((i & 32) != 0) {
            str6 = str2;
            num2 = null;
        } else {
            num2 = num;
            str6 = str2;
        }
        this(num2, str, str6, str3, str4, str5);
    }
}
