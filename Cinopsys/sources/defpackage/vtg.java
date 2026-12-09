package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class vtg {
    public final long a;
    public final rmg b;
    public final wh9 c;
    public final String d;
    public final Integer e;
    public final Integer f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final long k;
    public final int l;
    public final String m;
    public final String n;
    public final String o;
    public final String p;
    public final String q;
    public final boolean r;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ vtg(rmg rmgVar, wh9 wh9Var, String str, Integer num, Integer num2, String str2, String str3, String str4, String str5, long j, String str6, String str7, String str8, String str9, boolean z, int i) {
        long jA;
        Integer num3 = (i & 16) != 0 ? null : num;
        Integer num4 = (i & 32) != 0 ? null : num2;
        String str10 = (i & 64) != 0 ? null : str2;
        String str11 = (i & 128) != 0 ? null : str3;
        String str12 = (i & 256) != 0 ? null : str4;
        String str13 = (i & 512) != 0 ? null : str5;
        if ((i & 1024) != 0) {
            gu3 gu3Var = gu3.a;
            jA = gu3.A();
        } else {
            jA = j;
        }
        this(0L, rmgVar, wh9Var, str, num3, num4, str10, str11, str12, str13, jA, 0, null, (i & 8192) != 0 ? null : str6, (i & 16384) != 0 ? null : str7, (32768 & i) != 0 ? null : str8, (65536 & i) != 0 ? null : str9, (i & 131072) != 0 ? false : z);
    }

    public static vtg a(vtg vtgVar, String str, String str2, int i) {
        long j = vtgVar.a;
        rmg rmgVar = vtgVar.b;
        wh9 wh9Var = vtgVar.c;
        String str3 = vtgVar.d;
        Integer num = vtgVar.e;
        Integer num2 = vtgVar.f;
        String str4 = (i & 64) != 0 ? vtgVar.g : str;
        String str5 = vtgVar.h;
        String str6 = vtgVar.i;
        String str7 = (i & 512) != 0 ? vtgVar.j : str2;
        long j2 = vtgVar.k;
        String str8 = str7;
        String str9 = str4;
        int i2 = vtgVar.l;
        String str10 = vtgVar.m;
        String str11 = vtgVar.n;
        String str12 = vtgVar.o;
        String str13 = vtgVar.p;
        String str14 = vtgVar.q;
        boolean z = vtgVar.r;
        vtgVar.getClass();
        rmgVar.getClass();
        wh9Var.getClass();
        str3.getClass();
        return new vtg(j, rmgVar, wh9Var, str3, num, num2, str9, str5, str6, str8, j2, i2, str10, str11, str12, str13, str14, z);
    }

    public final String b() {
        return this.d;
    }

    public final String c() {
        return this.p;
    }

    public final long d() {
        return this.k;
    }

    public final Integer e() {
        return this.f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vtg)) {
            return false;
        }
        vtg vtgVar = (vtg) obj;
        return this.a == vtgVar.a && this.b == vtgVar.b && this.c == vtgVar.c && e77.i(this.d, vtgVar.d) && e77.i(this.e, vtgVar.e) && e77.i(this.f, vtgVar.f) && e77.i(this.g, vtgVar.g) && e77.i(this.h, vtgVar.h) && e77.i(this.i, vtgVar.i) && e77.i(this.j, vtgVar.j) && this.k == vtgVar.k && this.l == vtgVar.l && e77.i(this.m, vtgVar.m) && e77.i(this.n, vtgVar.n) && e77.i(this.o, vtgVar.o) && e77.i(this.p, vtgVar.p) && e77.i(this.q, vtgVar.q) && this.r == vtgVar.r;
    }

    public final String f() {
        return this.n;
    }

    public final long g() {
        return this.a;
    }

    public final String h() {
        return this.m;
    }

    public final int hashCode() {
        int iE = bjb.e(fk2.e(this.c, (this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31, 31), 31, this.d);
        Integer num = this.e;
        int iHashCode = (iE + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.g;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.h;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.i;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.j;
        int iB = bjb.b(this.l, bjb.d((iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31, 31, this.k), 31);
        String str5 = this.m;
        int iHashCode6 = (iB + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.n;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.o;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.p;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.q;
        return Boolean.hashCode(this.r) + ((iHashCode9 + (str9 != null ? str9.hashCode() : 0)) * 31);
    }

    public final String i() {
        return this.i;
    }

    public final wh9 j() {
        return this.c;
    }

    public final String k() {
        return this.o;
    }

    public final rmg l() {
        return this.b;
    }

    public final String m() {
        return this.q;
    }

    public final String n() {
        return this.g;
    }

    public final String o() {
        return this.h;
    }

    public final int p() {
        return this.l;
    }

    public final Integer q() {
        return this.e;
    }

    public final String r() {
        return this.j;
    }

    public final boolean s() {
        return this.r;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SyncQueueEntity(id=");
        sb.append(this.a);
        sb.append(", operationType=");
        sb.append(this.b);
        sb.append(", mediaType=");
        sb.append(this.c);
        sb.append(", backendId=");
        sb.append(this.d);
        sb.append(", seasonNumber=");
        sb.append(this.e);
        sb.append(", episodeNumber=");
        sb.append(this.f);
        tb2.A(sb, ", payload=", this.g, ", ratedAt=", this.h);
        tb2.A(sb, ", listedAt=", this.i, ", watchedAt=", this.j);
        bjb.B(sb, ", createdAt=", this.k, ", retryCount=");
        fk2.u(this.l, ", lastError=", this.m, ", hiddenSection=", sb);
        tb2.A(sb, this.n, ", noteText=", this.o, ", backendNoteId=");
        tb2.A(sb, this.p, ", ownerSlug=", this.q, ", isRewatch=");
        return lra.r(sb, this.r, ")");
    }

    public vtg(long j, rmg rmgVar, wh9 wh9Var, String str, Integer num, Integer num2, String str2, String str3, String str4, String str5, long j2, int i, String str6, String str7, String str8, String str9, String str10, boolean z) {
        rmgVar.getClass();
        wh9Var.getClass();
        str.getClass();
        this.a = j;
        this.b = rmgVar;
        this.c = wh9Var;
        this.d = str;
        this.e = num;
        this.f = num2;
        this.g = str2;
        this.h = str3;
        this.i = str4;
        this.j = str5;
        this.k = j2;
        this.l = i;
        this.m = str6;
        this.n = str7;
        this.o = str8;
        this.p = str9;
        this.q = str10;
        this.r = z;
    }
}
