package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class r4d {
    public static final o4d Companion = new o4d();
    public static final zj7[] i;
    public final String a;
    public final List b;
    public final String c;
    public final String d;
    public final List e;
    public final List f;
    public final Map g;
    public final String h;

    static {
        noc nocVar = new noc((byte) 12);
        ip7 ip7Var = ip7.t;
        i = new zj7[]{null, e77.H(ip7Var, nocVar), null, null, e77.H(ip7Var, new noc((byte) 13)), e77.H(ip7Var, new noc((byte) 14)), e77.H(ip7Var, new noc((byte) 15)), null};
    }

    public /* synthetic */ r4d(int i2, String str, List list, String str2, String str3, List list2, List list3, Map map, String str4) {
        if (9 != (i2 & 9)) {
            n7b.c0(i2, 9, n4d.a.e());
            throw null;
        }
        this.a = str;
        int i3 = i2 & 2;
        mp4 mp4Var = mp4.q;
        if (i3 == 0) {
            this.b = mp4Var;
        } else {
            this.b = list;
        }
        if ((i2 & 4) == 0) {
            this.c = null;
        } else {
            this.c = str2;
        }
        this.d = str3;
        if ((i2 & 16) == 0) {
            this.e = mp4Var;
        } else {
            this.e = list2;
        }
        if ((i2 & 32) == 0) {
            this.f = mp4Var;
        } else {
            this.f = list3;
        }
        if ((i2 & 64) == 0) {
            this.g = np4.q;
        } else {
            this.g = map;
        }
        if ((i2 & 128) == 0) {
            this.h = null;
        } else {
            this.h = str4;
        }
    }

    public final List a() {
        return this.e;
    }

    public final String b() {
        return this.a;
    }

    public final String c() {
        return this.d;
    }

    public final List d() {
        return this.f;
    }

    public final Map e() {
        return this.g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r4d)) {
            return false;
        }
        r4d r4dVar = (r4d) obj;
        return e77.i(this.a, r4dVar.a) && e77.i(this.b, r4dVar.b) && e77.i(this.c, r4dVar.c) && e77.i(this.d, r4dVar.d) && e77.i(this.e, r4dVar.e) && e77.i(this.f, r4dVar.f) && e77.i(this.g, r4dVar.g) && e77.i(this.h, r4dVar.h);
    }

    public final int hashCode() {
        int iF = bjb.f(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iF2 = bvc.f(bjb.f(bjb.f(bjb.e((iF + (str == null ? 0 : str.hashCode())) * 31, 31, this.d), 31, this.e), 31, this.f), 31, this.g);
        String str2 = this.h;
        return iF2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RemoteConfiguration(domain=");
        sb.append(this.a);
        sb.append(", subdomains=");
        sb.append(this.b);
        sb.append(", appUuid=");
        sb.append(this.c);
        sb.append(", manifest=");
        sb.append(this.d);
        sb.append(", activeTopics=");
        sb.append(this.e);
        sb.append(", prefetchBlobs=");
        sb.append(this.f);
        sb.append(", topics=");
        sb.append(this.g);
        sb.append(", stateHash=");
        return tb2.p(sb, this.h, ')');
    }
}
