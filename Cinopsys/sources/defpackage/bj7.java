package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class bj7 extends pv5 {
    public static final int ACTION_PARAMETERS_FIELD_NUMBER = 3;
    public static final int APP_WIDGET_ID_FIELD_NUMBER = 2;
    public static final int CLASS_NAME_FIELD_NUMBER = 1;
    private static final bj7 DEFAULT_INSTANCE;
    private static volatile r4b PARSER;
    private int appWidgetId_;
    private String className_ = "";
    private yt1 actionParameters_ = yt1.t;

    static {
        bj7 bj7Var = new bj7();
        DEFAULT_INSTANCE = bj7Var;
        pv5.j(bj7.class, bj7Var);
    }

    public static bj7 p() {
        return DEFAULT_INSTANCE;
    }

    public static aj7 q() {
        return (aj7) DEFAULT_INSTANCE.b();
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
                return new uxc(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\u0004\u0003\n", new Object[]{"className_", "appWidgetId_", "actionParameters_"});
            case 3:
                return new bj7();
            case 4:
                return new aj7(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                r4b r4bVar = PARSER;
                if (r4bVar != null) {
                    return r4bVar;
                }
                synchronized (bj7.class) {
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

    public final yt1 m() {
        return this.actionParameters_;
    }

    public final int n() {
        return this.appWidgetId_;
    }

    public final String o() {
        return this.className_;
    }

    public final void r(tt1 tt1Var) {
        this.actionParameters_ = tt1Var;
    }

    public final void s(int i) {
        this.appWidgetId_ = i;
    }

    public final void t(String str) {
        this.className_ = str;
    }
}
