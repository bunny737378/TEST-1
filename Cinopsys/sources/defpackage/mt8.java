package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class mt8 {
    public static final lt8 Companion = new lt8();
    public static final zj7[] g = {null, null, null, null, null, e77.H(ip7.t, new cl8(13))};
    public final String a;
    public final String b;
    public final String c;
    public final int d;
    public final boolean e;
    public final List f;

    public /* synthetic */ mt8(int i, String str, String str2, String str3, int i2, boolean z, List list) {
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
            this.d = 0;
        } else {
            this.d = i2;
        }
        if ((i & 16) == 0) {
            this.e = false;
        } else {
            this.e = z;
        }
        if ((i & 32) == 0) {
            this.f = mp4.q;
        } else {
            this.f = list;
        }
    }

    public final List a() {
        return this.f;
    }

    public final boolean b() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mt8)) {
            return false;
        }
        mt8 mt8Var = (mt8) obj;
        return e77.i(this.a, mt8Var.a) && e77.i(this.b, mt8Var.b) && e77.i(this.c, mt8Var.c) && this.d == mt8Var.d && this.e == mt8Var.e && e77.i(this.f, mt8Var.f);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        return this.f.hashCode() + tb2.d(bjb.b(this.d, (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31, 31), 31, this.e);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("MdblistItemHistory(type=", this.a, ", provider=", this.b, ", id=");
        cg5.w(this.d, this.c, ", playCount=", ", truncated=", sbT);
        sbT.append(this.e);
        sbT.append(", plays=");
        sbT.append(this.f);
        sbT.append(")");
        return sbT.toString();
    }
}
