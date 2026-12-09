package defpackage;

import android.util.Log;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class pz4 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ gy0 t;

    public /* synthetic */ pz4(gy0 gy0Var, byte b) {
        this.q = b;
        this.t = gy0Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        gy0 gy0Var = this.t;
        switch (b) {
            case 0:
                ((Throwable) obj).getClass();
                gy0Var.getClass();
                return woi.a;
            default:
                String str = (String) obj;
                str.getClass();
                gt5 gt5Var = (gt5) gy0Var.w;
                if (gt5Var != null) {
                    try {
                        return (xy4) gt5Var.j(str);
                    } catch (IllegalArgumentException e) {
                        Log.e("[Purchases] - ERROR", "Error parsing event from file: ".concat(str), e);
                    } catch (p9e e2) {
                        Log.e("[Purchases] - ERROR", "Error parsing event from file: ".concat(str), e2);
                    }
                }
                return null;
        }
    }
}
