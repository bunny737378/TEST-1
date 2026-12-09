package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class xei {
    public static final wei Companion = new wei();
    public final String a;
    public final boolean b;
    public final String c;
    public final boolean d;
    public final boolean e;
    public final rei f;
    public final uei g;
    public final String h;
    public final String i;
    public final String j;
    public final Integer k;
    public final String l;

    public /* synthetic */ xei(int i, String str, boolean z, String str2, boolean z2, boolean z3, rei reiVar, uei ueiVar, String str3, String str4, String str5, Integer num, String str6) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, vei.a.e());
            throw null;
        }
        this.a = str;
        if ((i & 2) == 0) {
            this.b = false;
        } else {
            this.b = z;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str2;
        }
        if ((i & 8) == 0) {
            this.d = false;
        } else {
            this.d = z2;
        }
        if ((i & 16) == 0) {
            this.e = false;
        } else {
            this.e = z3;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = reiVar;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = ueiVar;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = str3;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = str4;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = str5;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = num;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = str6;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xei)) {
            return false;
        }
        xei xeiVar = (xei) obj;
        return e77.i(this.a, xeiVar.a) && this.b == xeiVar.b && e77.i(this.c, xeiVar.c) && this.d == xeiVar.d && this.e == xeiVar.e && e77.i(this.f, xeiVar.f) && e77.i(this.g, xeiVar.g) && e77.i(this.h, xeiVar.h) && e77.i(this.i, xeiVar.i) && e77.i(this.j, xeiVar.j) && e77.i(this.k, xeiVar.k) && e77.i(this.l, xeiVar.l);
    }

    public final int hashCode() {
        int iD = tb2.d(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iD2 = tb2.d(tb2.d((iD + (str == null ? 0 : str.hashCode())) * 31, 31, this.d), 31, this.e);
        rei reiVar = this.f;
        int iHashCode = (iD2 + (reiVar == null ? 0 : reiVar.hashCode())) * 31;
        uei ueiVar = this.g;
        int iHashCode2 = (iHashCode + (ueiVar == null ? 0 : ueiVar.hashCode())) * 31;
        String str2 = this.h;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.i;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.j;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.k;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        String str5 = this.l;
        return iHashCode6 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TraktUserProfile(username=");
        sb.append(this.a);
        sb.append(", isPrivate=");
        sb.append(this.b);
        sb.append(", name=");
        bvc.x(this.c, ", vip=", ", vipEp=", sb, this.d);
        sb.append(this.e);
        sb.append(", ids=");
        sb.append(this.f);
        sb.append(", images=");
        sb.append(this.g);
        sb.append(", location=");
        sb.append(this.h);
        sb.append(", about=");
        tb2.A(sb, this.i, ", gender=", this.j, ", age=");
        sb.append(this.k);
        sb.append(", joinedAt=");
        sb.append(this.l);
        sb.append(")");
        return sb.toString();
    }
}
