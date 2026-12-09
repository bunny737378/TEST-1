package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class rmh {
    public static final qmh Companion = new qmh();
    public static final zj7[] f = {null, null, null, null, e77.H(ip7.t, new sjh(16))};
    public final int a;
    public final String b;
    public final String c;
    public final int d;
    public final List e;

    public /* synthetic */ rmh(int i, int i2, String str, String str2, int i3, List list) {
        if (9 != (i & 9)) {
            n7b.c0(i, 9, pmh.a.e());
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
        this.d = i3;
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = list;
        }
    }

    public final List a() {
        return this.e;
    }

    public final int b() {
        return this.a;
    }

    public final String c() {
        return this.b;
    }

    public final String d() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rmh)) {
            return false;
        }
        rmh rmhVar = (rmh) obj;
        return this.a == rmhVar.a && e77.i(this.b, rmhVar.b) && e77.i(this.c, rmhVar.c) && this.d == rmhVar.d && e77.i(this.e, rmhVar.e);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iB = bjb.b(this.d, (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31);
        List list = this.e;
        return iB + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbS = tb2.s("TmdbSeasonDetails(id=", this.a, ", name=", this.b, ", overview=");
        cg5.w(this.d, this.c, ", seasonNumber=", ", episodes=", sbS);
        return ee6.i(")", sbS, this.e);
    }
}
