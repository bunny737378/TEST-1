package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.view.ActionMode;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class wx implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ fy t;

    public /* synthetic */ wx(fy fyVar, byte b) {
        this.q = b;
        this.t = fyVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        fy fyVar = this.t;
        switch (b) {
            case 0:
                et5 et5Var = (et5) obj;
                View view = fyVar.a;
                Handler handler = view.getHandler();
                if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
                    et5Var.b();
                } else {
                    Handler handler2 = view.getHandler();
                    if (handler2 != null) {
                        handler2.post(new yx(et5Var, (byte) 0));
                    }
                }
                return woiVar;
            case 1:
                ActionMode actionMode = fyVar.h;
                if (actionMode != null) {
                    actionMode.invalidate();
                }
                return woiVar;
            case 2:
                ActionMode actionMode2 = fyVar.h;
                if (actionMode2 != null) {
                    actionMode2.invalidateContentRect();
                }
                return woiVar;
            default:
                fyVar.e.e();
                return new mu(fyVar, (byte) 2);
        }
    }
}
