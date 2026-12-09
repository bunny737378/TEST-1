package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class t4k {
    public static final s4k Companion = new s4k();
    public static final zj7[] k = {null, null, null, null, null, null, null, null, null, e77.H(ip7.t, new o2k((byte) 6))};
    public final Long a;
    public final n4k b;
    public final k4k c;
    public final String d;
    public final e4k e;
    public final z4k f;
    public final q4k g;
    public final String h;
    public final List i;
    public final Map j;

    public /* synthetic */ t4k(int i, Long l, n4k n4kVar, k4k k4kVar, String str, e4k e4kVar, z4k z4kVar, q4k q4kVar, String str2, List list, Map map) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = l;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = n4kVar;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = k4kVar;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = e4kVar;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = z4kVar;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = q4kVar;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = str2;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = list;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = map;
        }
    }

    public final e4k a() {
        return this.e;
    }

    public final Long b() {
        return this.a;
    }

    public final k4k c() {
        return this.c;
    }

    public final n4k d() {
        return this.b;
    }

    public final String e() {
        return this.h;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t4k)) {
            return false;
        }
        t4k t4kVar = (t4k) obj;
        return e77.i(this.a, t4kVar.a) && e77.i(this.b, t4kVar.b) && e77.i(this.c, t4kVar.c) && e77.i(this.d, t4kVar.d) && e77.i(this.e, t4kVar.e) && e77.i(this.f, t4kVar.f) && e77.i(this.g, t4kVar.g) && e77.i(this.h, t4kVar.h) && e77.i(this.i, t4kVar.i) && e77.i(this.j, t4kVar.j);
    }

    public final q4k f() {
        return this.g;
    }

    public final Map g() {
        return this.j;
    }

    public final String h() {
        return this.d;
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        n4k n4kVar = this.b;
        int iHashCode2 = (iHashCode + (n4kVar == null ? 0 : n4kVar.hashCode())) * 31;
        k4k k4kVar = this.c;
        int iHashCode3 = (iHashCode2 + (k4kVar == null ? 0 : k4kVar.hashCode())) * 31;
        String str = this.d;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        e4k e4kVar = this.e;
        int iHashCode5 = (iHashCode4 + (e4kVar == null ? 0 : e4kVar.hashCode())) * 31;
        z4k z4kVar = this.f;
        int iHashCode6 = (iHashCode5 + (z4kVar == null ? 0 : z4kVar.hashCode())) * 31;
        q4k q4kVar = this.g;
        int iHashCode7 = (iHashCode6 + (q4kVar == null ? 0 : q4kVar.hashCode())) * 31;
        String str2 = this.h;
        int iHashCode8 = (iHashCode7 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List list = this.i;
        int iHashCode9 = (iHashCode8 + (list == null ? 0 : list.hashCode())) * 31;
        Map map = this.j;
        return iHashCode9 + (map != null ? map.hashCode() : 0);
    }

    public final z4k i() {
        return this.f;
    }

    public final List j() {
        return this.i;
    }

    public final String toString() {
        return "WetrakrUserProfile(id=" + this.a + ", info=" + this.b + ", images=" + this.c + ", plan=" + this.d + ", activity=" + this.e + ", stats=" + this.f + ", location=" + this.g + ", joinedAt=" + this.h + ", streamingServices=" + this.i + ", networks=" + this.j + ")";
    }
}
