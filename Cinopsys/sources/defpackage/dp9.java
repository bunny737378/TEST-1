package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class dp9 {
    public static final cp9 Companion = new cp9();
    public static final zj7[] m = {null, null, e77.H(ip7.t, new d79(29)), null, null, null, null, null, null, null, null, null};
    public final String a;
    public final String b;
    public final wv0 c;
    public final long d;
    public final ym9 e;
    public final boolean f;
    public final String g;
    public final boolean h;
    public final Integer i;
    public final Integer j;
    public final int k;
    public final long l;

    public /* synthetic */ dp9(int i, String str, String str2, wv0 wv0Var, long j, ym9 ym9Var, boolean z, String str3, boolean z2, Integer num, Integer num2, int i2, long j2) {
        if (31 != (i & 31)) {
            n7b.c0(i, 31, bp9.a.e());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = wv0Var;
        this.d = j;
        this.e = ym9Var;
        if ((i & 32) == 0) {
            this.f = false;
        } else {
            this.f = z;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = str3;
        }
        if ((i & 128) == 0) {
            this.h = false;
        } else {
            this.h = z2;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = num;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = num2;
        }
        if ((i & 1024) == 0) {
            this.k = 0;
        } else {
            this.k = i2;
        }
        this.l = (i & 2048) == 0 ? 0L : j2;
    }

    public final long a() {
        return this.d;
    }

    public final ym9 b() {
        return this.e;
    }

    public final String c() {
        return this.a;
    }

    public final boolean d() {
        return this.f;
    }

    public final String e() {
        return this.g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dp9)) {
            return false;
        }
        dp9 dp9Var = (dp9) obj;
        return e77.i(this.a, dp9Var.a) && e77.i(this.b, dp9Var.b) && this.c == dp9Var.c && this.d == dp9Var.d && e77.i(this.e, dp9Var.e) && this.f == dp9Var.f && e77.i(this.g, dp9Var.g) && this.h == dp9Var.h && e77.i(this.i, dp9Var.i) && e77.i(this.j, dp9Var.j) && this.k == dp9Var.k && this.l == dp9Var.l;
    }

    public final Integer f() {
        return this.j;
    }

    public final boolean g() {
        return this.h;
    }

    public final Integer h() {
        return this.i;
    }

    public final int hashCode() {
        int iD = tb2.d((this.e.hashCode() + bjb.d((this.c.hashCode() + bjb.e(this.a.hashCode() * 31, 31, this.b)) * 31, 31, this.d)) * 31, 31, this.f);
        String str = this.g;
        int iD2 = tb2.d((iD + (str == null ? 0 : str.hashCode())) * 31, 31, this.h);
        Integer num = this.i;
        int iHashCode = (iD2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.j;
        return Long.hashCode(this.l) + bjb.b(this.k, (iHashCode + (num2 != null ? num2.hashCode() : 0)) * 31, 31);
    }

    public final wv0 i() {
        return this.c;
    }

    public final String j() {
        return this.b;
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("MirrorRow(key=", this.a, ", version=", this.b, ", target=");
        sbT.append(this.c);
        sbT.append(", createdAt=");
        sbT.append(this.d);
        sbT.append(", intent=");
        sbT.append(this.e);
        sbT.append(", manual=");
        sbT.append(this.f);
        sbT.append(", overrideBackendId=");
        sbT.append(this.g);
        sbT.append(", overrideIsAnime=");
        sbT.append(this.h);
        sbT.append(", overrideSeason=");
        sbT.append(this.i);
        sbT.append(", overrideEpisode=");
        sbT.append(this.j);
        sbT.append(", attempts=");
        sbT.append(this.k);
        sbT.append(", retryAtMs=");
        return cg5.q(sbT, this.l, ")");
    }

    public dp9(String str, String str2, wv0 wv0Var, long j, ym9 ym9Var, boolean z, String str3, boolean z2, Integer num, Integer num2) {
        str.getClass();
        wv0Var.getClass();
        ym9Var.getClass();
        this.a = str;
        this.b = str2;
        this.c = wv0Var;
        this.d = j;
        this.e = ym9Var;
        this.f = z;
        this.g = str3;
        this.h = z2;
        this.i = num;
        this.j = num2;
        this.k = 0;
        this.l = 0L;
    }
}
