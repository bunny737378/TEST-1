package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class px0 extends fy0 {
    public static final ox0 Companion = new ox0();
    public static final zj7[] n;
    public final String b;
    public final int c;
    public final ml3 d;
    public final String e;
    public final String f;
    public final long g;
    public final boolean h;
    public final String i;
    public final kl3 j;
    public final il3 k;
    public final String l;
    public final String m;

    static {
        wg wgVar = new wg((byte) 8);
        ip7 ip7Var = ip7.t;
        n = new zj7[]{null, null, e77.H(ip7Var, wgVar), null, null, null, null, null, e77.H(ip7Var, new wg((byte) 9)), e77.H(ip7Var, new wg((byte) 10)), null, null};
    }

    public /* synthetic */ px0(int i, String str, int i2, ml3 ml3Var, String str2, String str3, long j, boolean z, String str4, kl3 kl3Var, il3 il3Var, String str5, String str6) {
        if (4095 != (i & 4095)) {
            n7b.c0(i, 4095, nx0.a.e());
            throw null;
        }
        this.b = str;
        this.c = i2;
        this.d = ml3Var;
        this.e = str2;
        this.f = str3;
        this.g = j;
        this.h = z;
        this.i = str4;
        this.j = kl3Var;
        this.k = il3Var;
        this.l = str5;
        this.m = str6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof px0)) {
            return false;
        }
        px0 px0Var = (px0) obj;
        return e77.i(this.b, px0Var.b) && this.c == px0Var.c && this.d == px0Var.d && e77.i(this.e, px0Var.e) && e77.i(this.f, px0Var.f) && this.g == px0Var.g && this.h == px0Var.h && e77.i(this.i, px0Var.i) && this.j == px0Var.j && this.k == px0Var.k && e77.i(this.l, px0Var.l) && e77.i(this.m, px0Var.m);
    }

    public final int hashCode() {
        int iHashCode = (this.j.hashCode() + bjb.e(tb2.d(bjb.d(bjb.e(bjb.e((this.d.hashCode() + bjb.b(this.c, this.b.hashCode() * 31, 31)) * 31, 31, this.e), 31, this.f), 31, this.g), 31, this.h), 31, this.i)) * 31;
        il3 il3Var = this.k;
        int iHashCode2 = (iHashCode + (il3Var == null ? 0 : il3Var.hashCode())) * 31;
        String str = this.l;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.m;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // defpackage.xy4
    public final String toString() {
        StringBuilder sb = new StringBuilder("CustomerCenter(id=");
        sb.append(this.b);
        sb.append(", revisionID=");
        sb.append(this.c);
        sb.append(", type=");
        sb.append(this.d);
        sb.append(", appUserID=");
        sb.append(this.e);
        sb.append(", appSessionID=");
        sb.append(this.f);
        sb.append(", timestamp=");
        sb.append(this.g);
        sb.append(", darkMode=");
        sb.append(this.h);
        sb.append(", locale=");
        sb.append(this.i);
        sb.append(", displayMode=");
        sb.append(this.j);
        sb.append(", path=");
        sb.append(this.k);
        sb.append(", url=");
        sb.append(this.l);
        sb.append(", surveyOptionID=");
        return tb2.p(sb, this.m, ')');
    }
}
