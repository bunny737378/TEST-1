package defpackage;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class us implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ gt t;

    public /* synthetic */ us(gt gtVar, byte b) {
        this.q = b;
        this.t = gtVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        gt gtVar = this.t;
        switch (b) {
            case 0:
                et5 et5Var = (et5) obj;
                Handler handler = gtVar.getHandler();
                if ((handler != null ? handler.getLooper() : null) != Looper.myLooper()) {
                    Handler handler2 = gtVar.getHandler();
                    if (handler2 != null) {
                        handler2.post(new qs(et5Var, (byte) 0));
                    }
                } else {
                    et5Var.b();
                }
                break;
            default:
                ((uj5) gtVar.getFocusOwner()).h(((fj5) obj).d(), false);
                break;
        }
        return woiVar;
    }
}
