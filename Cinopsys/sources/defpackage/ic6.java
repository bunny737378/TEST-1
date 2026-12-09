package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ic6 {
    public static final hc6 Companion = new hc6();
    public static final zj7[] i;
    public final de6 a;
    public final wh9 b;
    public final String c;
    public final Integer d;
    public final int e;
    public final String f;
    public final Double g;
    public final boolean h;

    static {
        rm5 rm5Var = new rm5((byte) 4);
        ip7 ip7Var = ip7.t;
        i = new zj7[]{e77.H(ip7Var, rm5Var), e77.H(ip7Var, new rm5((byte) 5)), null, null, null, null, null, null};
    }

    public /* synthetic */ ic6(int i2, de6 de6Var, wh9 wh9Var, String str, Integer num, int i3, String str2, Double d, boolean z) {
        if (35 != (i2 & 35)) {
            n7b.c0(i2, 35, gc6.a.e());
            throw null;
        }
        this.a = de6Var;
        this.b = wh9Var;
        if ((i2 & 4) == 0) {
            this.c = null;
        } else {
            this.c = str;
        }
        if ((i2 & 8) == 0) {
            this.d = null;
        } else {
            this.d = num;
        }
        if ((i2 & 16) == 0) {
            this.e = -1;
        } else {
            this.e = i3;
        }
        this.f = str2;
        if ((i2 & 64) == 0) {
            this.g = null;
        } else {
            this.g = d;
        }
        if ((i2 & 128) == 0) {
            this.h = false;
        } else {
            this.h = z;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ic6)) {
            return false;
        }
        ic6 ic6Var = (ic6) obj;
        return this.a == ic6Var.a && this.b == ic6Var.b && e77.i(this.c, ic6Var.c) && e77.i(this.d, ic6Var.d) && this.e == ic6Var.e && e77.i(this.f, ic6Var.f) && e77.i(this.g, ic6Var.g) && this.h == ic6Var.h;
    }

    public final int hashCode() {
        int iE = fk2.e(this.b, this.a.hashCode() * 31, 31);
        String str = this.c;
        int iHashCode = (iE + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.d;
        int iE2 = bjb.e(bjb.b(this.e, (iHashCode + (num == null ? 0 : num.hashCode())) * 31, 31), 31, this.f);
        Double d = this.g;
        return Boolean.hashCode(this.h) + ((iE2 + (d != null ? d.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HiddenItemBackup(section=");
        sb.append(this.a);
        sb.append(", mediaType=");
        sb.append(this.b);
        sb.append(", backendId=");
        b3.v(this.d, this.c, ", traktId=", ", seasonNumber=", sb);
        fk2.u(this.e, ", hiddenAt=", this.f, ", rating=", sb);
        sb.append(this.g);
        sb.append(", remoteConfirmed=");
        sb.append(this.h);
        sb.append(")");
        return sb.toString();
    }

    public ic6(de6 de6Var, wh9 wh9Var, String str, int i2, String str2, Double d, boolean z) {
        de6Var.getClass();
        wh9Var.getClass();
        str2.getClass();
        this.a = de6Var;
        this.b = wh9Var;
        this.c = str;
        this.d = null;
        this.e = i2;
        this.f = str2;
        this.g = d;
        this.h = z;
    }
}
