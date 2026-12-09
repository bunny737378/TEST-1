package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class b2h {
    public static final okb h = new okb((byte) 19);
    public final ab9 a;
    public final eh7 b;
    public final fn5 c;
    public final pd8 d;
    public final long e;
    public final float f;
    public final float g;

    public b2h(ab9 ab9Var, eh7 eh7Var, fn5 fn5Var, pd8 pd8Var, long j) {
        this.a = ab9Var;
        this.b = eh7Var;
        this.c = fn5Var;
        this.d = pd8Var;
        this.e = j;
        this.f = ab9Var.b();
        this.g = ab9Var.r0();
    }

    public final String toString() {
        String strL = g63.l(this.e);
        StringBuilder sb = new StringBuilder("MeasureInputs(density=");
        sb.append(this.a);
        sb.append(", densityValue=");
        sb.append(this.f);
        sb.append(", fontScale=");
        sb.append(this.g);
        sb.append(", layoutDirection=");
        sb.append(this.b);
        sb.append(", fontFamilyResolver=");
        sb.append(this.c);
        sb.append(", defaultLocaleList=");
        sb.append(this.d);
        sb.append(", constraints=");
        return tb2.q(sb, strL, ")");
    }
}
