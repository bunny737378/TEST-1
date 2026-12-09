package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class bzh {
    public static final azh Companion = new azh();
    public static final zj7[] h;
    public final List a;
    public final List b;
    public final List c;
    public final List d;
    public final List e;
    public final List f;
    public final List g;

    static {
        wwh wwhVar = new wwh((byte) 1);
        ip7 ip7Var = ip7.t;
        h = new zj7[]{e77.H(ip7Var, wwhVar), e77.H(ip7Var, new wwh((byte) 2)), e77.H(ip7Var, new wwh((byte) 3)), e77.H(ip7Var, new wwh((byte) 4)), e77.H(ip7Var, new wwh((byte) 5)), e77.H(ip7Var, new wwh((byte) 6)), e77.H(ip7Var, new wwh((byte) 7))};
    }

    public /* synthetic */ bzh(int i, List list, List list2, List list3, List list4, List list5, List list6, List list7) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = list;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = list2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = list3;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = list4;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = list5;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = list6;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = list7;
        }
    }

    public final String a() {
        String str;
        List list = this.a;
        if (list == null || (str = (String) ql2.M0(list)) == null) {
            return null;
        }
        return "https://".concat(str);
    }

    public final String b() {
        String str;
        List list = this.b;
        if (list == null || (str = (String) ql2.M0(list)) == null) {
            return null;
        }
        return "https://".concat(str);
    }

    public final String c() {
        String str;
        List list = this.g;
        if (list == null || (str = (String) ql2.M0(list)) == null) {
            return null;
        }
        return "https://".concat(edg.B0(edg.B0(str, "/screenshots/medium/", "/screenshots/full/", false), "/screenshots/thumb/", "/screenshots/full/", false));
    }

    public final String d() {
        String str;
        List list = this.g;
        if (list == null || (str = (String) ql2.M0(list)) == null) {
            return null;
        }
        return "https://".concat(str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bzh)) {
            return false;
        }
        bzh bzhVar = (bzh) obj;
        return e77.i(this.a, bzhVar.a) && e77.i(this.b, bzhVar.b) && e77.i(this.c, bzhVar.c) && e77.i(this.d, bzhVar.d) && e77.i(this.e, bzhVar.e) && e77.i(this.f, bzhVar.f) && e77.i(this.g, bzhVar.g);
    }

    public final int hashCode() {
        List list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List list2 = this.b;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List list3 = this.c;
        int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List list4 = this.d;
        int iHashCode4 = (iHashCode3 + (list4 == null ? 0 : list4.hashCode())) * 31;
        List list5 = this.e;
        int iHashCode5 = (iHashCode4 + (list5 == null ? 0 : list5.hashCode())) * 31;
        List list6 = this.f;
        int iHashCode6 = (iHashCode5 + (list6 == null ? 0 : list6.hashCode())) * 31;
        List list7 = this.g;
        return iHashCode6 + (list7 != null ? list7.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbK = ee6.k("TraktImages(fanart=", ", poster=", ", logo=", this.a, this.b);
        b3.y(sbK, this.c, ", banner=", this.d, ", thumb=");
        b3.y(sbK, this.e, ", clearart=", this.f, ", screenshot=");
        return ee6.i(")", sbK, this.g);
    }

    public bzh(int i, List list, List list2, List list3) {
        list = (i & 1) != 0 ? null : list;
        list2 = (i & 2) != 0 ? null : list2;
        list3 = (i & 64) != 0 ? null : list3;
        this.a = list;
        this.b = list2;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.g = list3;
    }
}
