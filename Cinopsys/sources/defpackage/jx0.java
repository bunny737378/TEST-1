package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class jx0 extends fy0 {
    public static final ix0 Companion = new ix0();
    public final String b;
    public final int c;
    public final String d;
    public final String e;
    public final String f;
    public final long g;
    public final String h;
    public final String i;
    public final mx0 j;

    public /* synthetic */ jx0(int i, String str, int i2, String str2, String str3, String str4, long j, String str5, String str6, mx0 mx0Var) {
        if (47 != (i & 47)) {
            n7b.c0(i, 47, hx0.a.e());
            throw null;
        }
        this.b = str;
        this.c = i2;
        this.d = str2;
        this.e = str3;
        if ((i & 16) == 0) {
            this.f = null;
        } else {
            this.f = str4;
        }
        this.g = j;
        if ((i & 64) == 0) {
            this.h = null;
        } else {
            this.h = str5;
        }
        if ((i & 128) == 0) {
            this.i = null;
        } else {
            this.i = str6;
        }
        if ((i & 256) == 0) {
            this.j = null;
        } else {
            this.j = mx0Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jx0)) {
            return false;
        }
        jx0 jx0Var = (jx0) obj;
        return e77.i(this.b, jx0Var.b) && this.c == jx0Var.c && e77.i(this.d, jx0Var.d) && e77.i(this.e, jx0Var.e) && e77.i(this.f, jx0Var.f) && this.g == jx0Var.g && e77.i(this.h, jx0Var.h) && e77.i(this.i, jx0Var.i) && e77.i(this.j, jx0Var.j);
    }

    public final int hashCode() {
        int iE = bjb.e(bjb.e(bjb.b(this.c, this.b.hashCode() * 31, 31), 31, this.d), 31, this.e);
        String str = this.f;
        int iD = bjb.d((iE + (str == null ? 0 : str.hashCode())) * 31, 31, this.g);
        String str2 = this.h;
        int iHashCode = (iD + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.i;
        int iHashCode2 = (iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31;
        mx0 mx0Var = this.j;
        return iHashCode2 + (mx0Var != null ? mx0Var.hashCode() : 0);
    }

    @Override // defpackage.xy4
    public final String toString() {
        return "CustomPaywall(id=" + this.b + ", version=" + this.c + ", type=" + this.d + ", appUserID=" + this.e + ", appSessionID=" + this.f + ", timestamp=" + this.g + ", paywallID=" + this.h + ", offeringID=" + this.i + ", presentedOfferingContext=" + this.j + ')';
    }
}
