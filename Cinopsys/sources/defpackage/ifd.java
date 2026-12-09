package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ifd {
    public static final ifd e = new ifd();
    public final ut5 a;
    public final wt5 b;
    public final ut5 c;
    public final wt5 d;

    public ifd(ut5 ut5Var, wt5 wt5Var, ut5 ut5Var2, wt5 wt5Var2) {
        ut5Var.getClass();
        wt5Var.getClass();
        ut5Var2.getClass();
        wt5Var2.getClass();
        this.a = ut5Var;
        this.b = wt5Var;
        this.c = ut5Var2;
        this.d = wt5Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ifd)) {
            return false;
        }
        ifd ifdVar = (ifd) obj;
        return e77.i(this.a, ifdVar.a) && e77.i(this.b, ifdVar.b) && e77.i(this.c, ifdVar.c) && e77.i(this.d, ifdVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "RichTextThemeConfiguration(textStyleProvider=" + this.a + ", textStyleBackProvider=" + this.b + ", contentColorProvider=" + this.c + ", contentColorBackProvider=" + this.d + ")";
    }

    public ifd() {
        this(new adb((byte) 21), tz2.a, av6.M, tz2.b);
    }
}
