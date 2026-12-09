package defpackage;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class dj7 extends pv5 {
    public static final int APP_WIDGET_IDS_FIELD_NUMBER = 2;
    private static final dj7 DEFAULT_INSTANCE;
    private static volatile r4b PARSER = null;
    public static final int RECEIVER_FIELD_NUMBER = 1;
    private int appWidgetIdsMemoizedSerializedSize = -1;
    private String receiver_ = "";
    private f67 appWidgetIds_ = h47.v;

    static {
        dj7 dj7Var = new dj7();
        DEFAULT_INSTANCE = dj7Var;
        pv5.j(dj7.class, dj7Var);
    }

    public static dj7 o() {
        return DEFAULT_INSTANCE;
    }

    public static cj7 q() {
        return (cj7) DEFAULT_INSTANCE.b();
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
                return new uxc(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001Ȉ\u0002'", new Object[]{"receiver_", "appWidgetIds_"});
            case 3:
                return new dj7();
            case 4:
                return new cj7(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                r4b r4bVar = PARSER;
                if (r4bVar != null) {
                    return r4bVar;
                }
                synchronized (dj7.class) {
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

    public final void m(List list) {
        List list2 = this.appWidgetIds_;
        if (!((z2) list2).q) {
            h47 h47Var = (h47) list2;
            int i = h47Var.u;
            int i2 = i == 0 ? 10 : i << 1;
            if (i2 < i) {
                vbd.q();
                return;
            } else {
                h47 h47Var2 = new h47(Arrays.copyOf(h47Var.t, i2), h47Var.u, true);
                this.appWidgetIds_ = h47Var2;
                list2 = h47Var2;
            }
        }
        jv5.a(list, list2);
    }

    public final f67 n() {
        return this.appWidgetIds_;
    }

    public final String p() {
        return this.receiver_;
    }

    public final void r(String str) {
        str.getClass();
        this.receiver_ = str;
    }
}
