package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class wr8 {
    public static final vr8 Companion = new vr8();
    public final Integer a;
    public final Integer b;
    public final String c;
    public final String d;
    public final String e;
    public final Integer f;
    public final zs8 g;
    public final v49 h;

    public /* synthetic */ wr8(int i, Integer num, Integer num2, String str, String str2, String str3, Integer num3, zs8 zs8Var, v49 v49Var) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = num;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = num2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str2;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str3;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = num3;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = zs8Var;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = v49Var;
        }
    }

    public final String a() {
        String str = this.c;
        return str == null ? this.d : str;
    }

    public final zs8 b() {
        return this.g;
    }

    public final Integer c() {
        return this.b;
    }

    public final Integer d() {
        return this.f;
    }

    public final Integer e() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wr8)) {
            return false;
        }
        wr8 wr8Var = (wr8) obj;
        return e77.i(this.a, wr8Var.a) && e77.i(this.b, wr8Var.b) && e77.i(this.c, wr8Var.c) && e77.i(this.d, wr8Var.d) && e77.i(this.e, wr8Var.e) && e77.i(this.f, wr8Var.f) && e77.i(this.g, wr8Var.g) && e77.i(this.h, wr8Var.h);
    }

    public final v49 f() {
        return this.h;
    }

    public final String g() {
        return this.e;
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.b;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.c;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num3 = this.f;
        int iHashCode6 = (iHashCode5 + (num3 == null ? 0 : num3.hashCode())) * 31;
        zs8 zs8Var = this.g;
        int iHashCode7 = (iHashCode6 + (zs8Var == null ? 0 : zs8Var.hashCode())) * 31;
        v49 v49Var = this.h;
        return iHashCode7 + (v49Var != null ? v49Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM = bvc.m("MdblistEpisodeRef(season=", this.a, ", number=", this.b, ", name=");
        tb2.A(sbM, this.c, ", title=", this.d, ", still=");
        b3.v(this.f, this.e, ", runtime=", ", ids=", sbM);
        sbM.append(this.g);
        sbM.append(", show=");
        sbM.append(this.h);
        sbM.append(")");
        return sbM.toString();
    }
}
