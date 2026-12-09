package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ww6 {
    public static final ww6 g = new ww6(false, 0, true, 1, 1, pd8.u);
    public final boolean a;
    public final int b;
    public final boolean c;
    public final int d;
    public final int e;
    public final pd8 f;

    public ww6(boolean z, int i, boolean z2, int i2, int i3, pd8 pd8Var) {
        this.a = z;
        this.b = i;
        this.c = z2;
        this.d = i2;
        this.e = i3;
        this.f = pd8Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ww6)) {
            return false;
        }
        ww6 ww6Var = (ww6) obj;
        return this.a == ww6Var.a && this.b == ww6Var.b && this.c == ww6Var.c && this.d == ww6Var.d && this.e == ww6Var.e && e77.i(this.f, ww6Var.f);
    }

    public final int hashCode() {
        return this.f.q.hashCode() + bjb.b(this.e, bjb.b(this.d, tb2.d(bjb.b(this.b, Boolean.hashCode(this.a) * 31, 31), 31, this.c), 31), 961);
    }

    public final String toString() {
        String strA = wd7.a(this.b);
        String strA2 = yd7.a(this.d);
        String strA3 = qw6.a(this.e);
        StringBuilder sb = new StringBuilder("ImeOptions(singleLine=");
        sb.append(this.a);
        sb.append(", capitalization=");
        sb.append(strA);
        sb.append(", autoCorrect=");
        bjb.A(", keyboardType=", strA2, ", imeAction=", sb, this.c);
        sb.append(strA3);
        sb.append(", platformImeOptions=null, hintLocales=");
        sb.append(this.f);
        sb.append(")");
        return sb.toString();
    }
}
