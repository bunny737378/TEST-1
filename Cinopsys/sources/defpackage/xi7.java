package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class xi7 extends pv5 {
    private static final xi7 DEFAULT_INSTANCE;
    private static volatile r4b PARSER;

    static {
        xi7 xi7Var = new xi7();
        DEFAULT_INSTANCE = xi7Var;
        pv5.j(xi7.class, xi7Var);
    }

    public static wi7 m() {
        return (wi7) DEFAULT_INSTANCE.b();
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
                return new uxc(DEFAULT_INSTANCE, "\u0000\u0000", null);
            case 3:
                return new xi7();
            case 4:
                return new wi7(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                r4b r4bVar = PARSER;
                if (r4bVar != null) {
                    return r4bVar;
                }
                synchronized (xi7.class) {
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
}
