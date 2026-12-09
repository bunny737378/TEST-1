package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class e4j {
    public static final d4j Companion = new d4j();
    public static final zj7[] g = {null, null, null, null, null, e77.H(ip7.t, new avi(9))};
    public final int a;
    public final String b;
    public final String c;
    public final String d;
    public final hai e;
    public final List f;

    public /* synthetic */ e4j(int i, int i2, String str, String str2, String str3, hai haiVar, List list) {
        if (17 != (i & 17)) {
            n7b.c0(i, 17, c4j.a.e());
            throw null;
        }
        this.a = i2;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str2;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str3;
        }
        this.e = haiVar;
        if ((i & 32) == 0) {
            this.f = mp4.q;
        } else {
            this.f = list;
        }
    }

    public final String a() {
        return this.c;
    }

    public final int b() {
        return this.a;
    }

    public final List c() {
        return this.f;
    }

    public final hai d() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e4j)) {
            return false;
        }
        e4j e4jVar = (e4j) obj;
        return this.a == e4jVar.a && e77.i(this.b, e4jVar.b) && e77.i(this.c, e4jVar.c) && e77.i(this.d, e4jVar.d) && e77.i(this.e, e4jVar.e) && e77.i(this.f, e4jVar.f);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        return this.f.hashCode() + ((this.e.hashCode() + ((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbS = tb2.s("WatchedShowItem(plays=", this.a, ", lastWatchedAt=", this.b, ", lastUpdatedAt=");
        tb2.A(sbS, this.c, ", resetAt=", this.d, ", show=");
        sbS.append(this.e);
        sbS.append(", seasons=");
        sbS.append(this.f);
        sbS.append(")");
        return sbS.toString();
    }
}
