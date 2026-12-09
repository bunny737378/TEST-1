package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class gc2 {
    public static final fc2 Companion = new fc2();
    public static final zj7[] v;
    public final int a;
    public final String b;
    public final String c;
    public final String d;
    public final List e;
    public final List f;
    public final List g;
    public final List h;
    public final List i;
    public final List j;
    public final List k;
    public final List l;
    public final List m;
    public final List n;
    public final List o;
    public final List p;
    public final List q;
    public final List r;
    public final String s;
    public final List t;
    public final Long u;

    static {
        rq1 rq1Var = new rq1((byte) 20);
        ip7 ip7Var = ip7.t;
        v = new zj7[]{null, null, null, null, e77.H(ip7Var, rq1Var), e77.H(ip7Var, new rq1((byte) 26)), e77.H(ip7Var, new rq1((byte) 27)), e77.H(ip7Var, new rq1((byte) 13)), e77.H(ip7Var, new rq1((byte) 14)), e77.H(ip7Var, new rq1((byte) 15)), e77.H(ip7Var, new rq1((byte) 16)), e77.H(ip7Var, new rq1((byte) 17)), e77.H(ip7Var, new rq1((byte) 18)), e77.H(ip7Var, new rq1((byte) 19)), e77.H(ip7Var, new rq1((byte) 21)), e77.H(ip7Var, new rq1((byte) 22)), e77.H(ip7Var, new rq1((byte) 23)), e77.H(ip7Var, new rq1((byte) 24)), null, e77.H(ip7Var, new rq1((byte) 25)), null};
    }

    public /* synthetic */ gc2(int i, int i2, String str, String str2, String str3, List list, List list2, List list3, List list4, List list5, List list6, List list7, List list8, List list9, List list10, List list11, List list12, List list13, List list14, String str4, List list15, Long l) {
        if (12 != (i & 12)) {
            n7b.c0(i, 12, ec2.a.e());
            throw null;
        }
        this.a = (i & 1) == 0 ? 4 : i2;
        if ((i & 2) == 0) {
            this.b = "android";
        } else {
            this.b = str;
        }
        this.c = str2;
        this.d = str3;
        int i3 = i & 16;
        mp4 mp4Var = mp4.q;
        if (i3 == 0) {
            this.e = mp4Var;
        } else {
            this.e = list;
        }
        if ((i & 32) == 0) {
            this.f = mp4Var;
        } else {
            this.f = list2;
        }
        if ((i & 64) == 0) {
            this.g = mp4Var;
        } else {
            this.g = list3;
        }
        if ((i & 128) == 0) {
            this.h = mp4Var;
        } else {
            this.h = list4;
        }
        if ((i & 256) == 0) {
            this.i = mp4Var;
        } else {
            this.i = list5;
        }
        if ((i & 512) == 0) {
            this.j = mp4Var;
        } else {
            this.j = list6;
        }
        if ((i & 1024) == 0) {
            this.k = mp4Var;
        } else {
            this.k = list7;
        }
        if ((i & 2048) == 0) {
            this.l = mp4Var;
        } else {
            this.l = list8;
        }
        if ((i & 4096) == 0) {
            this.m = mp4Var;
        } else {
            this.m = list9;
        }
        if ((i & 8192) == 0) {
            this.n = mp4Var;
        } else {
            this.n = list10;
        }
        if ((i & 16384) == 0) {
            this.o = mp4Var;
        } else {
            this.o = list11;
        }
        if ((32768 & i) == 0) {
            this.p = mp4Var;
        } else {
            this.p = list12;
        }
        if ((65536 & i) == 0) {
            this.q = mp4Var;
        } else {
            this.q = list13;
        }
        if ((131072 & i) == 0) {
            this.r = mp4Var;
        } else {
            this.r = list14;
        }
        if ((262144 & i) == 0) {
            this.s = null;
        } else {
            this.s = str4;
        }
        if ((524288 & i) == 0) {
            this.t = mp4Var;
        } else {
            this.t = list15;
        }
        if ((i & 1048576) == 0) {
            this.u = null;
        } else {
            this.u = l;
        }
    }

    public final List a() {
        return this.m;
    }

    public final List b() {
        return this.j;
    }

    public final List c() {
        return this.i;
    }

    public final List d() {
        return this.q;
    }

    public final List e() {
        return this.h;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gc2)) {
            return false;
        }
        gc2 gc2Var = (gc2) obj;
        return this.a == gc2Var.a && e77.i(this.b, gc2Var.b) && e77.i(this.c, gc2Var.c) && e77.i(this.d, gc2Var.d) && e77.i(this.e, gc2Var.e) && e77.i(this.f, gc2Var.f) && e77.i(this.g, gc2Var.g) && e77.i(this.h, gc2Var.h) && e77.i(this.i, gc2Var.i) && e77.i(this.j, gc2Var.j) && e77.i(this.k, gc2Var.k) && e77.i(this.l, gc2Var.l) && e77.i(this.m, gc2Var.m) && e77.i(this.n, gc2Var.n) && e77.i(this.o, gc2Var.o) && e77.i(this.p, gc2Var.p) && e77.i(this.q, gc2Var.q) && e77.i(this.r, gc2Var.r) && e77.i(this.s, gc2Var.s) && e77.i(this.t, gc2Var.t) && e77.i(this.u, gc2Var.u);
    }

    public final List f() {
        return this.n;
    }

    public final List g() {
        return this.l;
    }

    public final List h() {
        return this.o;
    }

    public final int hashCode() {
        int iF = bjb.f(bjb.f(bjb.f(bjb.f(bjb.f(bjb.f(bjb.f(bjb.f(bjb.f(bjb.f(bjb.f(bjb.f(bjb.f(bjb.f(bjb.e(bjb.e(bjb.e(Integer.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g), 31, this.h), 31, this.i), 31, this.j), 31, this.k), 31, this.l), 31, this.m), 31, this.n), 31, this.o), 31, this.p), 31, this.q), 31, this.r);
        String str = this.s;
        int iF2 = bjb.f((iF + (str == null ? 0 : str.hashCode())) * 31, 31, this.t);
        Long l = this.u;
        return iF2 + (l != null ? l.hashCode() : 0);
    }

    public final List i() {
        return this.e;
    }

    public final List j() {
        return this.k;
    }

    public final String k() {
        return this.s;
    }

    public final List l() {
        return this.g;
    }

    public final List m() {
        return this.f;
    }

    public final int n() {
        return this.r.size() + this.q.size() + this.p.size() + this.o.size() + this.n.size() + this.m.size() + this.l.size() + this.k.size() + this.j.size() + this.i.size() + this.h.size() + this.g.size() + this.f.size() + this.e.size();
    }

    public final List o() {
        return this.r;
    }

    public final int p() {
        return this.a;
    }

    public final List q() {
        return this.p;
    }

    public final String toString() {
        StringBuilder sbS = tb2.s("CinopsysBackup(version=", this.a, ", platform=", this.b, ", appVersion=");
        tb2.A(sbS, this.c, ", createdAt=", this.d, ", movies=");
        b3.y(sbS, this.e, ", shows=", this.f, ", seasons=");
        b3.y(sbS, this.g, ", episodes=", this.h, ", customLists=");
        b3.y(sbS, this.i, ", customListItems=", this.j, ", notes=");
        b3.y(sbS, this.k, ", hiddenItems=", this.l, ", collectedItems=");
        b3.y(sbS, this.m, ", favouriteItems=", this.n, ", likedLists=");
        b3.y(sbS, this.o, ", watchHistory=", this.p, ", customMediaImages=");
        b3.y(sbS, this.q, ", userComments=", this.r, ", ownerSlug=");
        b3.x(sbS, this.s, ", syncQueue=", this.t, ", dbRecreatedAt=");
        sbS.append(this.u);
        sbS.append(")");
        return sbS.toString();
    }

    public gc2(String str, String str2, String str3, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, ArrayList arrayList5, ArrayList arrayList6, ArrayList arrayList7, ArrayList arrayList8, ArrayList arrayList9, ArrayList arrayList10, ArrayList arrayList11, ArrayList arrayList12, ArrayList arrayList13, ArrayList arrayList14, String str4, ArrayList arrayList15, Long l) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        arrayList.getClass();
        arrayList2.getClass();
        arrayList3.getClass();
        arrayList4.getClass();
        arrayList5.getClass();
        arrayList6.getClass();
        arrayList7.getClass();
        arrayList8.getClass();
        arrayList9.getClass();
        arrayList10.getClass();
        arrayList11.getClass();
        arrayList12.getClass();
        arrayList13.getClass();
        arrayList14.getClass();
        arrayList15.getClass();
        this.a = 4;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = arrayList;
        this.f = arrayList2;
        this.g = arrayList3;
        this.h = arrayList4;
        this.i = arrayList5;
        this.j = arrayList6;
        this.k = arrayList7;
        this.l = arrayList8;
        this.m = arrayList9;
        this.n = arrayList10;
        this.o = arrayList11;
        this.p = arrayList12;
        this.q = arrayList13;
        this.r = arrayList14;
        this.s = str4;
        this.t = arrayList15;
        this.u = l;
    }
}
