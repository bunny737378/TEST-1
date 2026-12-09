package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class fx0 extends fy0 {
    public static final ex0 Companion = new ex0();
    public static final zj7[] o;
    public final String b;
    public final int c;
    public final String d;
    public final String e;
    public final p92 f;
    public final String g;
    public final String h;
    public final long i;
    public final f92 j;
    public final String k;
    public final String l;
    public final String m;
    public final String n;

    static {
        wg wgVar = new wg((byte) 6);
        ip7 ip7Var = ip7.t;
        o = new zj7[]{null, null, null, null, e77.H(ip7Var, wgVar), null, null, null, e77.H(ip7Var, new wg((byte) 7)), null, null, null, null};
    }

    public /* synthetic */ fx0(int i, String str, int i2, String str2, String str3, p92 p92Var, String str4, String str5, long j, f92 f92Var, String str6, String str7, String str8, String str9) {
        if (239 != (i & 239)) {
            n7b.c0(i, 239, dx0.a.e());
            throw null;
        }
        this.b = str;
        this.c = i2;
        this.d = str2;
        this.e = str3;
        if ((i & 16) == 0) {
            this.f = null;
        } else {
            this.f = p92Var;
        }
        this.g = str4;
        this.h = str5;
        this.i = j;
        if ((i & 256) == 0) {
            this.j = null;
        } else {
            this.j = f92Var;
        }
        if ((i & 512) == 0) {
            this.k = null;
        } else {
            this.k = str6;
        }
        if ((i & 1024) == 0) {
            this.l = null;
        } else {
            this.l = str7;
        }
        if ((i & 2048) == 0) {
            this.m = null;
        } else {
            this.m = str8;
        }
        if ((i & 4096) == 0) {
            this.n = null;
        } else {
            this.n = str9;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fx0)) {
            return false;
        }
        fx0 fx0Var = (fx0) obj;
        return e77.i(this.b, fx0Var.b) && this.c == fx0Var.c && e77.i(this.d, fx0Var.d) && e77.i(this.e, fx0Var.e) && this.f == fx0Var.f && e77.i(this.g, fx0Var.g) && e77.i(this.h, fx0Var.h) && this.i == fx0Var.i && this.j == fx0Var.j && e77.i(this.k, fx0Var.k) && e77.i(this.l, fx0Var.l) && e77.i(this.m, fx0Var.m) && e77.i(this.n, fx0Var.n);
    }

    public final int hashCode() {
        int iE = bjb.e(bjb.e(bjb.b(this.c, this.b.hashCode() * 31, 31), 31, this.d), 31, this.e);
        p92 p92Var = this.f;
        int iD = bjb.d(bjb.e(bjb.e((iE + (p92Var == null ? 0 : p92Var.hashCode())) * 31, 31, this.g), 31, this.h), 31, this.i);
        f92 f92Var = this.j;
        int iHashCode = (iD + (f92Var == null ? 0 : f92Var.hashCode())) * 31;
        String str = this.k;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.l;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.m;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.n;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    @Override // defpackage.xy4
    public final String toString() {
        StringBuilder sb = new StringBuilder("Checkpoint(id=");
        sb.append(this.b);
        sb.append(", version=");
        sb.append(this.c);
        sb.append(", type=");
        sb.append(this.d);
        sb.append(", identifier=");
        sb.append(this.e);
        sb.append(", checkpointType=");
        sb.append(this.f);
        sb.append(", appUserID=");
        sb.append(this.g);
        sb.append(", appSessionID=");
        sb.append(this.h);
        sb.append(", timestamp=");
        sb.append(this.i);
        sb.append(", result=");
        sb.append(this.j);
        sb.append(", workflowID=");
        sb.append(this.k);
        sb.append(", offeringID=");
        sb.append(this.l);
        sb.append(", checkpointRuleID=");
        sb.append(this.m);
        sb.append(", traceID=");
        return tb2.p(sb, this.n, ')');
    }
}
