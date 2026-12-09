package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zi7 extends pv5 {
    public static final int APP_WIDGET_ID_FIELD_NUMBER = 2;
    public static final int BUNDLE_FIELD_NUMBER = 3;
    private static final zi7 DEFAULT_INSTANCE;
    private static volatile r4b PARSER = null;
    public static final int RECEIVER_FIELD_NUMBER = 1;
    private int appWidgetId_;
    private String receiver_ = "";
    private yt1 bundle_ = yt1.t;

    static {
        zi7 zi7Var = new zi7();
        DEFAULT_INSTANCE = zi7Var;
        pv5.j(zi7.class, zi7Var);
    }

    public static zi7 o() {
        return DEFAULT_INSTANCE;
    }

    public static yi7 q() {
        return (yi7) DEFAULT_INSTANCE.b();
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
                return new uxc(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\u0004\u0003\n", new Object[]{"receiver_", "appWidgetId_", "bundle_"});
            case 3:
                return new zi7();
            case 4:
                return new yi7(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                r4b r4bVar = PARSER;
                if (r4bVar != null) {
                    return r4bVar;
                }
                synchronized (zi7.class) {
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

    public final int m() {
        return this.appWidgetId_;
    }

    public final yt1 n() {
        return this.bundle_;
    }

    public final String p() {
        return this.receiver_;
    }

    public final void r(int i) {
        this.appWidgetId_ = i;
    }

    public final void s(tt1 tt1Var) {
        this.bundle_ = tt1Var;
    }

    public final void t(String str) {
        str.getClass();
        this.receiver_ = str;
    }
}
