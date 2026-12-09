package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class x13 {
    public static final zk4 a = new zk4(new np2(7), 1);
    public static final l6g b = new l6g(new rt(22));
    public static final l6g c;
    public static final l6g d;
    public static final l6g e;
    public static final l6g f;
    public static final l6g g;
    public static final l6g h;
    public static final l6g i;
    public static final l6g j;
    public static final l6g k;
    public static final z13 l;
    public static final l6g m;
    public static final l6g n;
    public static final l6g o;
    public static final l6g p;
    public static final l6g q;
    public static final l6g r;
    public static final l6g s;
    public static final zk4 t;
    public static final l6g u;
    public static final zk4 v;

    static {
        new l6g(new rt((byte) 23));
        new l6g(new rt((byte) 13));
        new l6g(new rt((byte) 24));
        new l6g(new rt((byte) 14));
        c = new l6g(new rt((byte) 15));
        d = new l6g(new rt((byte) 16));
        e = new l6g(new rt((byte) 17));
        f = new l6g(new rt((byte) 18));
        new l6g(new rt((byte) 19));
        g = new l6g(new rt((byte) 20));
        h = new l6g(new rt((byte) 21));
        i = new l6g(new rt((byte) 6));
        j = new l6g(new rt((byte) 7));
        k = new l6g(new rt((byte) 8));
        l = new z13(new xd2((byte) 9));
        new l6g(new rt((byte) 25));
        m = new l6g(new rt((byte) 26));
        n = new l6g(new rt((byte) 9));
        o = new l6g(new xd2((byte) 10));
        p = new l6g(new rt((byte) 10));
        q = new l6g(new rt((byte) 11));
        new l6g(new rt((byte) 12));
        r = new l6g(new xd2((byte) 11));
        s = new l6g(new rt((byte) 27));
        t = new zk4(new za7((byte) 17), (byte) 0);
        u = new l6g(new rt((byte) 28));
        v = new zk4(new np2((byte) 18), (byte) 1);
    }

    public static final void a(t0b t0bVar, cz2 cz2Var, uu5 uu5Var, int i2) {
        uu5Var.k0(915119540);
        int i3 = (uu5Var.i(t0bVar) ? 4 : 2) | i2 | (uu5Var.i(cz2Var) ? 32 : 16);
        if (uu5Var.Y(i3 & 1, (i3 & 19) != 18)) {
            uu5Var.i0(-2126002848);
            ggc ggcVarA = a.a(t0bVar);
            gt gtVar = (gt) t0bVar;
            ggc ggcVarA2 = xc8.a.a(gtVar.getRetainedValuesStore());
            ggc ggcVarA3 = e.a(gtVar.getDensity());
            ggc ggcVarA4 = j.a(gtVar.getLayoutDirection());
            ggc ggcVarA5 = f.a(gtVar.getFocusOwner());
            ggc ggcVarA6 = q.a(gtVar.getWindowInfo());
            ggc ggcVarA7 = p.a(gtVar.getViewConfiguration());
            ggc ggcVarA8 = g.a(gtVar.getFontFamilyResolver());
            ggcVarA8.g = false;
            ick.d(new ggc[]{ggcVarA, ggcVarA2, ggcVarA3, ggcVarA4, ggcVarA5, ggcVarA6, ggcVarA7, ggcVarA8, d.a(gtVar.getGraphicsContext()), c.a(gtVar.getClipboard()), k.a(gtVar.getLocaleList())}, cz2Var, uu5Var, i3 & 112);
            uu5Var.r(false);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new bd2(t0bVar, cz2Var, i2, (byte) 20);
        }
    }
}
