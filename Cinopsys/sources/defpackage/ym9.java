package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class ym9 {
    public static final xm9 Companion = new xm9();
    public static final zj7[] x;
    public final bn9 a;
    public final wv0 b;
    public final boolean c;
    public final int d;
    public final String e;
    public final Integer f;
    public final String g;
    public final Integer h;
    public final boolean i;
    public final Double j;
    public final Integer k;
    public final Integer l;
    public final Integer m;
    public final String n;
    public final Long o;
    public final Integer p;
    public final Long q;
    public final boolean r;
    public final List s;
    public final boolean t;
    public final String u;
    public final boolean v;
    public final boolean w;

    static {
        d79 d79Var = new d79((byte) 25);
        ip7 ip7Var = ip7.t;
        x = new zj7[]{e77.H(ip7Var, d79Var), e77.H(ip7Var, new d79((byte) 26)), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, e77.H(ip7Var, new d79((byte) 27)), null, null, null, null};
    }

    public /* synthetic */ ym9(int i, bn9 bn9Var, wv0 wv0Var, boolean z, int i2, String str, Integer num, String str2, Integer num2, boolean z2, Double d, Integer num3, Integer num4, Integer num5, String str3, Long l, Integer num6, Long l2, boolean z3, List list, boolean z4, String str4, boolean z5, boolean z6) {
        if (31 != (i & 31)) {
            n7b.c0(i, 31, wm9.a.e());
            throw null;
        }
        this.a = bn9Var;
        this.b = wv0Var;
        this.c = z;
        this.d = i2;
        this.e = str;
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = num;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = str2;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = num2;
        }
        if ((i & 256) == 0) {
            this.i = true;
        } else {
            this.i = z2;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = d;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = num3;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = num4;
        }
        if ((i & 4096) == 0) {
            this.m = null;
        } else {
            this.m = num5;
        }
        if ((i & 8192) == 0) {
            this.n = null;
        } else {
            this.n = str3;
        }
        if ((i & 16384) == 0) {
            this.o = null;
        } else {
            this.o = l;
        }
        if ((32768 & i) == 0) {
            this.p = null;
        } else {
            this.p = num6;
        }
        if ((65536 & i) == 0) {
            this.q = null;
        } else {
            this.q = l2;
        }
        if ((131072 & i) == 0) {
            this.r = false;
        } else {
            this.r = z3;
        }
        this.s = (262144 & i) == 0 ? mp4.q : list;
        if ((524288 & i) == 0) {
            this.t = false;
        } else {
            this.t = z4;
        }
        if ((1048576 & i) == 0) {
            this.u = null;
        } else {
            this.u = str4;
        }
        if ((2097152 & i) == 0) {
            this.v = false;
        } else {
            this.v = z5;
        }
        if ((i & 4194304) == 0) {
            this.w = false;
        } else {
            this.w = z6;
        }
    }

    public static ym9 b(ym9 ym9Var, bn9 bn9Var, boolean z, Double d, Integer num, Integer num2, Integer num3, String str, Long l, Long l2, boolean z2, List list, boolean z3, String str2, int i) {
        bn9 bn9Var2 = (i & 1) != 0 ? ym9Var.a : bn9Var;
        wv0 wv0Var = ym9Var.b;
        boolean z4 = ym9Var.c;
        int i2 = ym9Var.d;
        String str3 = ym9Var.e;
        Integer num4 = ym9Var.f;
        String str4 = ym9Var.g;
        Integer num5 = ym9Var.h;
        boolean z5 = (i & 256) != 0 ? ym9Var.i : z;
        Double d2 = (i & 512) != 0 ? ym9Var.j : d;
        Integer num6 = (i & 1024) != 0 ? ym9Var.k : num;
        Integer num7 = (i & 2048) != 0 ? ym9Var.l : num2;
        Integer num8 = (i & 4096) != 0 ? ym9Var.m : num3;
        String str5 = (i & 8192) != 0 ? ym9Var.n : str;
        Long l3 = (i & 16384) != 0 ? ym9Var.o : l;
        Integer num9 = ym9Var.p;
        Long l4 = (65536 & i) != 0 ? ym9Var.q : l2;
        boolean z6 = (131072 & i) != 0 ? ym9Var.r : z2;
        List list2 = (262144 & i) != 0 ? ym9Var.s : list;
        boolean z7 = (524288 & i) != 0 ? ym9Var.t : z3;
        String str6 = (i & 1048576) != 0 ? ym9Var.u : str2;
        boolean z8 = ym9Var.v;
        boolean z9 = ym9Var.w;
        ym9Var.getClass();
        bn9Var2.getClass();
        wv0Var.getClass();
        str3.getClass();
        list2.getClass();
        return new ym9(bn9Var2, wv0Var, z4, i2, str3, num4, str4, num5, z5, d2, num6, num7, num8, str5, l3, num9, l4, z6, list2, z7, str6, z8, z9);
    }

    public final String a(wv0 wv0Var) {
        wv0Var.getClass();
        StringBuilder sbT = tb2.t("cinopsys_mirror_chain_", wv0Var.name(), "_", this.c ? "movie" : "show", "_");
        sbT.append(this.d);
        return sbT.toString();
    }

    public final rm9 c() {
        Integer num = this.l;
        if (num == null) {
            return null;
        }
        int iIntValue = num.intValue();
        Integer num2 = this.k;
        if (num2 == null) {
            return null;
        }
        return new rm9(this.m, num2.intValue(), iIntValue, (Long) null, this.n, this.o, 72);
    }

    public final bn9 d() {
        return this.a;
    }

    public final wv0 e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ym9)) {
            return false;
        }
        ym9 ym9Var = (ym9) obj;
        return this.a == ym9Var.a && this.b == ym9Var.b && this.c == ym9Var.c && this.d == ym9Var.d && e77.i(this.e, ym9Var.e) && e77.i(this.f, ym9Var.f) && e77.i(this.g, ym9Var.g) && e77.i(this.h, ym9Var.h) && this.i == ym9Var.i && e77.i(this.j, ym9Var.j) && e77.i(this.k, ym9Var.k) && e77.i(this.l, ym9Var.l) && e77.i(this.m, ym9Var.m) && e77.i(this.n, ym9Var.n) && e77.i(this.o, ym9Var.o) && e77.i(this.p, ym9Var.p) && e77.i(this.q, ym9Var.q) && this.r == ym9Var.r && e77.i(this.s, ym9Var.s) && this.t == ym9Var.t && e77.i(this.u, ym9Var.u) && this.v == ym9Var.v && this.w == ym9Var.w;
    }

    public final String f() {
        return this.e;
    }

    public final int g() {
        return this.d;
    }

    public final Integer h() {
        return this.f;
    }

    public final int hashCode() {
        int iE = bjb.e(bjb.b(this.d, tb2.d((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c), 31), 31, this.e);
        Integer num = this.f;
        int iHashCode = (iE + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.g;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.h;
        int iD = tb2.d((iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31, 31, this.i);
        Double d = this.j;
        int iHashCode3 = (iD + (d == null ? 0 : d.hashCode())) * 31;
        Integer num3 = this.k;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.l;
        int iHashCode5 = (iHashCode4 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.m;
        int iHashCode6 = (iHashCode5 + (num5 == null ? 0 : num5.hashCode())) * 31;
        String str2 = this.n;
        int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.o;
        int iHashCode8 = (iHashCode7 + (l == null ? 0 : l.hashCode())) * 31;
        Integer num6 = this.p;
        int iHashCode9 = (iHashCode8 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Long l2 = this.q;
        int iD2 = tb2.d(bjb.f(tb2.d((iHashCode9 + (l2 == null ? 0 : l2.hashCode())) * 31, 31, this.r), 31, this.s), 31, this.t);
        String str3 = this.u;
        return Boolean.hashCode(this.w) + tb2.d((iD2 + (str3 != null ? str3.hashCode() : 0)) * 31, 31, this.v);
    }

    public final boolean i(ym9 ym9Var) {
        String str;
        ym9Var.getClass();
        bn9 bn9Var = ym9Var.a;
        bn9 bn9Var2 = this.a;
        if (bn9Var2 == bn9Var && this.i && ym9Var.i) {
            int iOrdinal = bn9Var2.ordinal();
            wv0 wv0Var = this.b;
            if (iOrdinal != 2) {
                return iOrdinal == 7 && (str = this.u) != null && zm9.a(wv0Var, ym9Var.u, str);
            }
            Double d = this.j;
            if (d != null && zm9.b(ym9Var.j, d.doubleValue(), wv0Var)) {
                return true;
            }
        }
        return false;
    }

    public final boolean j() {
        return this.c;
    }

    public final List k(wv0 wv0Var, List list) {
        bn9 bn9Var;
        wv0Var.getClass();
        bn9 bn9Var2 = this.a;
        int iOrdinal = bn9Var2.ordinal();
        if (iOrdinal == 0) {
            bn9Var = bn9.u;
        } else {
            if (iOrdinal != 1) {
                return mp4.q;
            }
            bn9Var = bn9.t;
        }
        String strL = b(this, bn9Var, false, null, null, null, null, null, null, null, false, null, false, null, 8388606).l(wv0Var);
        String strN = tb2.n("cinopsys_mirror_", wv0Var.name(), "_WATCH_movie_", this.d, "_");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            String str = (String) obj;
            if (e77.i(str, strL) || (bn9Var2 == bn9.u && this.c && this.t && edg.E0(str, strN, false))) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0018  */
    /* JADX WARN: Code duplicated, block: B:12:0x001c  */
    /* JADX WARN: Code duplicated, block: B:15:0x0021  */
    public final String l(wv0 wv0Var) {
        String strC;
        Object obj;
        Integer num;
        Object obj2;
        wv0Var.getClass();
        bn9 bn9Var = this.a;
        int iOrdinal = bn9Var.ordinal();
        boolean z = this.c;
        if (iOrdinal != 0 && iOrdinal != 1) {
            String str = "t";
            if (iOrdinal != 2) {
                strC = str;
                if (iOrdinal == 7) {
                    obj = this.k;
                    if (obj == null) {
                        obj = "t";
                    }
                    num = this.l;
                    obj2 = str;
                    if (num != null) {
                        obj2 = num;
                    }
                    strC = obj + "." + obj2;
                }
            } else {
                obj = this.k;
                if (obj == null) {
                    obj = "t";
                }
                num = this.l;
                obj2 = str;
                if (num != null) {
                    obj2 = num;
                }
                strC = obj + "." + obj2;
            }
        } else if (z) {
            Object obj3 = this.q;
            if (obj3 == null) {
                obj3 = "all";
            }
            strC = bjb.o("m", obj3);
        } else {
            strC = bjb.C(this.s.hashCode(), "e");
        }
        String strName = wv0Var.name();
        String strName2 = bn9Var.name();
        String str2 = z ? "movie" : "show";
        StringBuilder sbT = tb2.t("cinopsys_mirror_", strName, "_", strName2, "_");
        cg5.w(this.d, str2, "_", "_", sbT);
        sbT.append(strC);
        return sbT.toString();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MirrorIntent(kind=");
        sb.append(this.a);
        sb.append(", source=");
        sb.append(this.b);
        sb.append(", isMovie=");
        sb.append(this.c);
        sb.append(", tmdbId=");
        sb.append(this.d);
        sb.append(", title=");
        b3.v(this.f, this.e, ", year=", ", imdbId=", sb);
        b3.v(this.h, this.g, ", tvdbId=", ", set=", sb);
        sb.append(this.i);
        sb.append(", rating=");
        sb.append(this.j);
        sb.append(", season=");
        fk2.y(sb, this.k, ", episode=", this.l, ", episodeTmdbId=");
        fk2.v(this.m, ", episodeTitle=", this.n, ", episodeAiredAtMs=", sb);
        sb.append(this.o);
        sb.append(", seasonTmdbId=");
        sb.append(this.p);
        sb.append(", watchedAtMs=");
        sb.append(this.q);
        sb.append(", rewatch=");
        sb.append(this.r);
        sb.append(", episodes=");
        sb.append(this.s);
        sb.append(", allPlays=");
        sb.append(this.t);
        sb.append(", note=");
        bvc.x(this.u, ", isAnimeShow=", ", outside=", sb, this.v);
        return lra.r(sb, this.w, ")");
    }

    public ym9(bn9 bn9Var, wv0 wv0Var, boolean z, int i, String str, Integer num, String str2, Integer num2, boolean z2, Double d, Integer num3, Integer num4, Integer num5, String str3, Long l, Integer num6, Long l2, boolean z3, List list, boolean z4, String str4, boolean z5, boolean z6) {
        bn9Var.getClass();
        wv0Var.getClass();
        str.getClass();
        this.a = bn9Var;
        this.b = wv0Var;
        this.c = z;
        this.d = i;
        this.e = str;
        this.f = num;
        this.g = str2;
        this.h = num2;
        this.i = z2;
        this.j = d;
        this.k = num3;
        this.l = num4;
        this.m = num5;
        this.n = str3;
        this.o = l;
        this.p = num6;
        this.q = l2;
        this.r = z3;
        this.s = list;
        this.t = z4;
        this.u = str4;
        this.v = z5;
        this.w = z6;
    }

    public /* synthetic */ ym9(bn9 bn9Var, wv0 wv0Var, boolean z, int i, String str, Integer num, String str2, Integer num2, boolean z2, Double d, Integer num3, Integer num4, Integer num5, String str3, Long l, Integer num6, Long l2, boolean z3, List list, boolean z4, String str4, boolean z5, int i2) {
        this(bn9Var, wv0Var, z, i, str, num, str2, (i2 & 128) != 0 ? null : num2, (i2 & 256) != 0 ? true : z2, (i2 & 512) != 0 ? null : d, (i2 & 1024) != 0 ? null : num3, (i2 & 2048) != 0 ? null : num4, (i2 & 4096) != 0 ? null : num5, (i2 & 8192) != 0 ? null : str3, (i2 & 16384) != 0 ? null : l, (32768 & i2) != 0 ? null : num6, (65536 & i2) != 0 ? null : l2, (131072 & i2) != 0 ? false : z3, (262144 & i2) != 0 ? mp4.q : list, (524288 & i2) != 0 ? false : z4, (1048576 & i2) != 0 ? null : str4, (2097152 & i2) != 0 ? false : z5, (i2 & 4194304) == 0);
    }
}
