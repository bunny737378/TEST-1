package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class wb1 {
    public static final vb1 Companion = new vb1();
    public static final zj7[] j;
    public final boolean a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final float f;
    public final Map g;
    public final Map h;
    public final boolean i;

    static {
        wg wgVar = new wg((byte) 13);
        ip7 ip7Var = ip7.t;
        j = new zj7[]{null, null, null, null, null, null, e77.H(ip7Var, wgVar), e77.H(ip7Var, new wg((byte) 14)), null};
    }

    public /* synthetic */ wb1(int i, boolean z, String str, String str2, String str3, String str4, float f, Map map, Map map2, boolean z2) {
        this.a = (i & 1) == 0 ? true : z;
        if ((i & 2) == 0) {
            this.b = "kofi_support_30012026";
        } else {
            this.b = str;
        }
        if ((i & 4) == 0) {
            this.c = "https://ko-fi.com/cinopsys";
        } else {
            this.c = str2;
        }
        if ((i & 8) == 0) {
            this.d = "☕";
        } else {
            this.d = str3;
        }
        if ((i & 16) == 0) {
            this.e = "#29ABE0";
        } else {
            this.e = str4;
        }
        if ((i & 32) == 0) {
            this.f = 0.15f;
        } else {
            this.f = f;
        }
        int i2 = i & 64;
        np4 np4Var = np4.q;
        if (i2 == 0) {
            this.g = np4Var;
        } else {
            this.g = map;
        }
        if ((i & 128) == 0) {
            this.h = np4Var;
        } else {
            this.h = map2;
        }
        if ((i & 256) == 0) {
            this.i = false;
        } else {
            this.i = z2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wb1)) {
            return false;
        }
        wb1 wb1Var = (wb1) obj;
        return this.a == wb1Var.a && e77.i(this.b, wb1Var.b) && e77.i(this.c, wb1Var.c) && e77.i(this.d, wb1Var.d) && e77.i(this.e, wb1Var.e) && Float.compare(this.f, wb1Var.f) == 0 && e77.i(this.g, wb1Var.g) && e77.i(this.h, wb1Var.h) && this.i == wb1Var.i;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.i) + bvc.f(bvc.f(fk2.b(this.f, bjb.e(bjb.e(bjb.e(bjb.e(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31), 31, this.g), 31, this.h);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BannerConfig(enabled=");
        sb.append(this.a);
        sb.append(", id=");
        sb.append(this.b);
        sb.append(", url=");
        tb2.A(sb, this.c, ", icon=", this.d, ", backgroundColor=");
        sb.append(this.e);
        sb.append(", backgroundAlpha=");
        sb.append(this.f);
        sb.append(", title=");
        sb.append(this.g);
        sb.append(", subtitle=");
        sb.append(this.h);
        sb.append(", dismissible=");
        return lra.r(sb, this.i, ")");
    }

    public wb1() {
        this.a = true;
        this.b = "kofi_support_30012026";
        this.c = "https://ko-fi.com/cinopsys";
        this.d = "☕";
        this.e = "#29ABE0";
        this.f = 0.15f;
        np4 np4Var = np4.q;
        this.g = np4Var;
        this.h = np4Var;
        this.i = false;
    }
}
