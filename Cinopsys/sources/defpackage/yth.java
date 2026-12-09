package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class yth {
    public static final xth Companion = new xth();
    public final long a;
    public final String b;
    public final boolean c;
    public final boolean d;
    public final long e;
    public final String f;
    public final String g;
    public final int h;
    public final int i;
    public final Integer j;
    public final String k;
    public final gvh l;
    public final oei m;
    public final euh n;
    public final boolean o;
    public final String p;

    public /* synthetic */ yth(int i, long j, String str, boolean z, boolean z2, long j2, String str2, String str3, int i2, int i3, Integer num, String str4, gvh gvhVar, oei oeiVar, euh euhVar, boolean z3, String str5) {
        if ((i & 1) == 0) {
            this.a = 0L;
        } else {
            this.a = j;
        }
        if ((i & 2) == 0) {
            this.b = "";
        } else {
            this.b = str;
        }
        if ((i & 4) == 0) {
            this.c = false;
        } else {
            this.c = z;
        }
        if ((i & 8) == 0) {
            this.d = false;
        } else {
            this.d = z2;
        }
        if ((i & 16) == 0) {
            this.e = 0L;
        } else {
            this.e = j2;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str2;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = str3;
        }
        if ((i & 128) == 0) {
            this.h = 0;
        } else {
            this.h = i2;
        }
        if ((i & 256) == 0) {
            this.i = 0;
        } else {
            this.i = i3;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = num;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = str4;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = gvhVar;
        }
        if ((i & 4096) == 0) {
            this.m = null;
        } else {
            this.m = oeiVar;
        }
        if ((i & 8192) == 0) {
            this.n = null;
        } else {
            this.n = euhVar;
        }
        if ((i & 16384) == 0) {
            this.o = false;
        } else {
            this.o = z3;
        }
        if ((i & 32768) == 0) {
            this.p = null;
        } else {
            this.p = str5;
        }
    }

    public static yth a(yth ythVar, String str, boolean z, int i, int i2, oei oeiVar, euh euhVar, int i3) {
        long j = ythVar.a;
        String str2 = (i3 & 2) != 0 ? ythVar.b : str;
        boolean z2 = (i3 & 4) != 0 ? ythVar.c : z;
        boolean z3 = ythVar.d;
        String str3 = str2;
        boolean z4 = z2;
        long j2 = ythVar.e;
        String str4 = ythVar.f;
        String str5 = ythVar.g;
        int i4 = (i3 & 128) != 0 ? ythVar.h : i;
        int i5 = (i3 & 256) != 0 ? ythVar.i : i2;
        Integer num = ythVar.j;
        int i6 = i5;
        String str6 = ythVar.k;
        gvh gvhVar = ythVar.l;
        oei oeiVar2 = (i3 & 4096) != 0 ? ythVar.m : oeiVar;
        euh euhVar2 = (i3 & 8192) != 0 ? ythVar.n : euhVar;
        boolean z5 = ythVar.o;
        String str7 = ythVar.p;
        ythVar.getClass();
        str3.getClass();
        return new yth(j, str3, z4, z3, j2, str4, str5, i4, i6, num, str6, gvhVar, oeiVar2, euhVar2, z5, str7);
    }

    public final String b() {
        return this.f;
    }

    public final euh c() {
        return this.n;
    }

    public final long d() {
        return this.a;
    }

    public final String e() {
        return this.k;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yth)) {
            return false;
        }
        yth ythVar = (yth) obj;
        return this.a == ythVar.a && e77.i(this.b, ythVar.b) && this.c == ythVar.c && this.d == ythVar.d && this.e == ythVar.e && e77.i(this.f, ythVar.f) && e77.i(this.g, ythVar.g) && this.h == ythVar.h && this.i == ythVar.i && e77.i(this.j, ythVar.j) && e77.i(this.k, ythVar.k) && e77.i(this.l, ythVar.l) && e77.i(this.m, ythVar.m) && e77.i(this.n, ythVar.n) && this.o == ythVar.o && e77.i(this.p, ythVar.p);
    }

    public final long f() {
        return this.e;
    }

    public final oei g() {
        return this.m;
    }

    public final int hashCode() {
        int iD = bjb.d(tb2.d(tb2.d(bjb.e(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e);
        String str = this.f;
        int iHashCode = (iD + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.g;
        int iB = bjb.b(this.i, bjb.b(this.h, (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31), 31);
        Integer num = this.j;
        int iHashCode2 = (iB + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.k;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        gvh gvhVar = this.l;
        int iHashCode4 = (iHashCode3 + (gvhVar == null ? 0 : gvhVar.hashCode())) * 31;
        oei oeiVar = this.m;
        int iHashCode5 = (iHashCode4 + (oeiVar == null ? 0 : oeiVar.hashCode())) * 31;
        euh euhVar = this.n;
        int iD2 = tb2.d((iHashCode5 + (euhVar == null ? 0 : euhVar.hashCode())) * 31, 31, this.o);
        String str4 = this.p;
        return iD2 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbJ = ee6.j(this.a, "TraktComment(id=", ", comment=", this.b);
        sbJ.append(", spoiler=");
        sbJ.append(this.c);
        sbJ.append(", review=");
        sbJ.append(this.d);
        bjb.B(sbJ, ", parentId=", this.e, ", createdAt=");
        tb2.A(sbJ, this.f, ", updatedAt=", this.g, ", replies=");
        lra.B(sbJ, this.h, ", likes=", this.i, ", userRating=");
        fk2.v(this.j, ", language=", this.k, ", userStats=", sbJ);
        sbJ.append(this.l);
        sbJ.append(", user=");
        sbJ.append(this.m);
        sbJ.append(", gif=");
        sbJ.append(this.n);
        sbJ.append(", hidden=");
        sbJ.append(this.o);
        sbJ.append(", source=");
        return tb2.q(sbJ, this.p, ")");
    }

    public yth(long j, String str, boolean z, boolean z2, long j2, String str2, String str3, int i, int i2, Integer num, String str4, gvh gvhVar, oei oeiVar, euh euhVar, boolean z3, String str5) {
        str.getClass();
        this.a = j;
        this.b = str;
        this.c = z;
        this.d = z2;
        this.e = j2;
        this.f = str2;
        this.g = str3;
        this.h = i;
        this.i = i2;
        this.j = num;
        this.k = str4;
        this.l = gvhVar;
        this.m = oeiVar;
        this.n = euhVar;
        this.o = z3;
        this.p = str5;
    }

    public /* synthetic */ yth(long j, String str, boolean z, boolean z2, long j2, String str2, String str3, int i, int i2, Integer num, String str4, oei oeiVar, euh euhVar, boolean z3, String str5, int i3) {
        this(j, str, (i3 & 4) != 0 ? false : z, (i3 & 8) != 0 ? false : z2, (i3 & 16) != 0 ? 0L : j2, (i3 & 32) != 0 ? null : str2, (i3 & 64) != 0 ? null : str3, (i3 & 128) != 0 ? 0 : i, (i3 & 256) != 0 ? 0 : i2, (i3 & 512) != 0 ? null : num, (i3 & 1024) != 0 ? null : str4, (gvh) null, (i3 & 4096) != 0 ? null : oeiVar, (i3 & 8192) != 0 ? null : euhVar, (i3 & 16384) != 0 ? false : z3, (i3 & 32768) != 0 ? null : str5);
    }
}
