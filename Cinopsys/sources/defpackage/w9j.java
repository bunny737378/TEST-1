package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class w9j {
    public static final v9j Companion = new v9j();
    public static final zj7[] g = {null, null, null, null, null, e77.H(ip7.t, new avi(13))};
    public final Long a;
    public final p9j b;
    public final m9j c;
    public final s9j d;
    public final String e;
    public final Map f;

    public /* synthetic */ w9j(int i, Long l, p9j p9jVar, m9j m9jVar, s9j s9jVar, String str, Map map) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = l;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = p9jVar;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = m9jVar;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = s9jVar;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = map;
        }
    }

    public final String a() {
        Long l = this.a;
        if (l != null) {
            return String.valueOf(l.longValue());
        }
        return null;
    }

    public final String b() {
        String str;
        m9j m9jVar = this.c;
        if (m9jVar != null && (str = m9jVar.a) != null) {
            if (xcg.X0(str)) {
                str = null;
            }
            if (str != null) {
                return "https://api.wetrakr.com/uploads/avatars/".concat(str);
            }
        }
        return null;
    }

    public final String c() {
        String str;
        String str2;
        p9j p9jVar = this.b;
        if (p9jVar != null && (str2 = p9jVar.b) != null) {
            if (xcg.X0(str2)) {
                str2 = null;
            }
            if (str2 != null) {
                return str2;
            }
        }
        if (p9jVar == null || (str = p9jVar.a) == null || xcg.X0(str)) {
            return null;
        }
        return str;
    }

    public final p9j d() {
        return this.b;
    }

    public final String e() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w9j)) {
            return false;
        }
        w9j w9jVar = (w9j) obj;
        return e77.i(this.a, w9jVar.a) && e77.i(this.b, w9jVar.b) && e77.i(this.c, w9jVar.c) && e77.i(this.d, w9jVar.d) && e77.i(this.e, w9jVar.e) && e77.i(this.f, w9jVar.f);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        p9j p9jVar = this.b;
        int iHashCode2 = (iHashCode + (p9jVar == null ? 0 : p9jVar.hashCode())) * 31;
        m9j m9jVar = this.c;
        int iHashCode3 = (iHashCode2 + (m9jVar == null ? 0 : m9jVar.hashCode())) * 31;
        s9j s9jVar = this.d;
        int iHashCode4 = (iHashCode3 + (s9jVar == null ? 0 : s9jVar.hashCode())) * 31;
        String str = this.e;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        Map map = this.f;
        return iHashCode5 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "WetrakrAccountSettings(id=" + this.a + ", info=" + this.b + ", images=" + this.c + ", location=" + this.d + ", plan=" + this.e + ", privacy=" + this.f + ")";
    }
}
