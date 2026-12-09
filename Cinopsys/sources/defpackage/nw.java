package defpackage;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class nw implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ nnb t;

    public /* synthetic */ nw(nnb nnbVar, byte b) {
        this.q = b;
        this.t = nnbVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        nnb nnbVar = this.t;
        switch (b) {
            case 0:
                nnbVar.m21setPopupContentSizefhxjrPA((a57) obj);
                nnbVar.r();
                break;
            case 1:
                dh7 dh7VarP = ((dh7) obj).P();
                dh7VarP.getClass();
                nnbVar.q(dh7VarP);
                break;
            case 2:
                nnbVar.T = (zna) obj;
                break;
            default:
                et5 et5Var = (et5) obj;
                Handler handler = nnbVar.getHandler();
                if ((handler != null ? handler.getLooper() : null) != Looper.myLooper()) {
                    Handler handler2 = nnbVar.getHandler();
                    if (handler2 != null) {
                        handler2.post(new yx(et5Var, (byte) 1));
                    }
                } else {
                    et5Var.b();
                }
                break;
        }
        return woiVar;
    }
}
