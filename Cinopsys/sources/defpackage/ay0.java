package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class ay0 {
    private static final zx0 Companion = new zx0();
    public final String a;
    public final String b;
    public final String c;

    public /* synthetic */ ay0(int i, String str, String str2, String str3) {
        this.a = (i & 1) == 0 ? "android" : str;
        if ((i & 2) == 0) {
            this.b = "11.3.0";
        } else {
            this.b = str2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ay0)) {
            return false;
        }
        ay0 ay0Var = (ay0) obj;
        return e77.i(this.a, ay0Var.a) && e77.i(this.b, ay0Var.b) && e77.i(this.c, ay0Var.c);
    }

    public final int hashCode() {
        int iE = bjb.e(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        return iE + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Context(platform=");
        sb.append(this.a);
        sb.append(", sdkVersion=");
        sb.append(this.b);
        sb.append(", locale=");
        return tb2.p(sb, this.c, ')');
    }

    public ay0() {
        this.a = "android";
        this.b = "11.3.0";
        this.c = null;
    }
}
