package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class lj7 extends pv5 {
    private static final lj7 DEFAULT_INSTANCE;
    public static final int LAYOUT_FIELD_NUMBER = 1;
    public static final int LAYOUT_INDEX_FIELD_NUMBER = 2;
    private static volatile r4b PARSER;
    private int bitField0_;
    private int layoutIndex_;
    private nj7 layout_;

    static {
        lj7 lj7Var = new lj7();
        DEFAULT_INSTANCE = lj7Var;
        pv5.j(lj7.class, lj7Var);
    }

    public static kj7 o() {
        return (kj7) DEFAULT_INSTANCE.b();
    }

    @Override // defpackage.pv5
    public final Object c(int i) {
        r4b mv5Var;
        switch (lra.E(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new uxc(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002\u0004", new Object[]{"bitField0_", "layout_", "layoutIndex_"});
            case 3:
                return new lj7();
            case 4:
                return new kj7(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                r4b r4bVar = PARSER;
                if (r4bVar != null) {
                    return r4bVar;
                }
                synchronized (lj7.class) {
                    mv5Var = PARSER;
                    if (mv5Var == null) {
                        mv5Var = new mv5();
                        PARSER = mv5Var;
                    }
                    break;
                }
                return mv5Var;
            default:
                vbd.i();
                return null;
        }
    }

    public final nj7 m() {
        nj7 nj7Var = this.layout_;
        return nj7Var == null ? nj7.n() : nj7Var;
    }

    public final int n() {
        return this.layoutIndex_;
    }

    public final void p(nj7 nj7Var) {
        nj7Var.getClass();
        this.layout_ = nj7Var;
        this.bitField0_ |= 1;
    }

    public final void q(int i) {
        this.layoutIndex_ = i;
    }
}
