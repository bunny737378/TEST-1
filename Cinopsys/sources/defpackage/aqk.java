package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class aqk implements cu5 {
    public static final /* synthetic */ aqk b = new aqk(0);
    public static final /* synthetic */ aqk c = new aqk(1);
    public final /* synthetic */ byte a;

    public /* synthetic */ aqk(byte b2) {
        this.a = b2;
    }

    @Override // defpackage.cu5
    public final Object apply(Object obj) {
        switch (this.a) {
            case 0:
                Context context = (Context) obj;
                String strB = bqk.b;
                if (strB == null) {
                    synchronized (bqk.class) {
                        strB = bqk.b;
                        if (strB == null) {
                            strB = val.b(context, "com.google.android.gms.measurement");
                            bqk.b = strB;
                        }
                        break;
                    }
                }
                return strB;
            default:
                n14 n14Var = xdl.h;
                return "";
        }
    }
}
