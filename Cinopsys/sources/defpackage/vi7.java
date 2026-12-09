package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class vi7 extends pv5 {
    public static final int ACTIONKEY_FIELD_NUMBER = 3;
    public static final int APP_WIDGET_ID_FIELD_NUMBER = 2;
    private static final vi7 DEFAULT_INSTANCE;
    private static volatile r4b PARSER = null;
    public static final int RECEIVER_FIELD_NUMBER = 1;
    private int appWidgetId_;
    private String receiver_ = "";
    private String actionKey_ = "";

    static {
        vi7 vi7Var = new vi7();
        DEFAULT_INSTANCE = vi7Var;
        pv5.j(vi7.class, vi7Var);
    }

    public static vi7 o() {
        return DEFAULT_INSTANCE;
    }

    public static ui7 q() {
        return (ui7) DEFAULT_INSTANCE.b();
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
                return new uxc(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\u0004\u0003Ȉ", new Object[]{"receiver_", "appWidgetId_", "actionKey_"});
            case 3:
                return new vi7();
            case 4:
                return new ui7(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                r4b r4bVar = PARSER;
                if (r4bVar != null) {
                    return r4bVar;
                }
                synchronized (vi7.class) {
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

    public final String m() {
        return this.actionKey_;
    }

    public final int n() {
        return this.appWidgetId_;
    }

    public final String p() {
        return this.receiver_;
    }

    public final void r(String str) {
        this.actionKey_ = str;
    }

    public final void s(int i) {
        this.appWidgetId_ = i;
    }

    public final void t(String str) {
        str.getClass();
        this.receiver_ = str;
    }
}
