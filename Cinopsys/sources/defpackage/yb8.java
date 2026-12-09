package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class yb8 {
    public static final xb8 Companion = new xb8();
    public static final zj7[] h = {null, null, null, null, null, null, e77.H(ip7.t, new n08(24))};
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final List g;

    public /* synthetic */ yb8(int i, String str, String str2, String str3, String str4, String str5, String str6, List list) {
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
            this.e = str5;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str6;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = list;
        }
    }

    public final String a() {
        return this.b;
    }

    public final String b() {
        return this.c;
    }

    public final String c() {
        return this.f;
    }

    public final String d() {
        return this.e;
    }

    public final String e() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yb8)) {
            return false;
        }
        yb8 yb8Var = (yb8) obj;
        return e77.i(this.a, yb8Var.a) && e77.i(this.b, yb8Var.b) && e77.i(this.c, yb8Var.c) && e77.i(this.d, yb8Var.d) && e77.i(this.e, yb8Var.e) && e77.i(this.f, yb8Var.f) && e77.i(this.g, yb8Var.g);
    }

    public final List f() {
        return this.g;
    }

    public final String g() {
        return this.d;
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
        String str5 = this.e;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        List list = this.g;
        return iHashCode6 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("LocalProfileBackup(name=", this.a, ", avatarBase64=", this.b, ", avatarExtension=");
        tb2.A(sbT, this.c, ", username=", this.d, ", bio=");
        tb2.A(sbT, this.e, ", avatarRecipe=", this.f, ", serviceAvatars=");
        return ee6.i(")", sbT, this.g);
    }

    public yb8(String str, String str2, String str3, String str4, String str5, String str6, List list) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = list;
    }
}
