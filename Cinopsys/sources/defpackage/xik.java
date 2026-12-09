package defpackage;

import android.content.Context;
import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
public final class xik extends ick {
    public final /* synthetic */ byte r;

    public /* synthetic */ xik(byte b) {
        this.r = b;
    }

    @Override // defpackage.ick
    public final f50 v(Context context, Looper looper, bm2 bm2Var, Object obj, f36 f36Var, g36 g36Var) {
        switch (this.r) {
            case 1:
                return new cal(context, looper, 51, bm2Var, f36Var, g36Var);
            default:
                return super.v(context, looper, bm2Var, obj, f36Var, g36Var);
        }
    }

    @Override // defpackage.ick
    public final f50 w(Context context, Looper looper, bm2 bm2Var, Object obj, xhk xhkVar, xhk xhkVar2) {
        switch (this.r) {
            case 0:
                return new zik(context, looper, bm2Var, (tyg) obj, xhkVar, xhkVar2);
            case 1:
            default:
                return super.w(context, looper, bm2Var, obj, xhkVar, xhkVar2);
            case 2:
                return new azk(context, looper, 258, bm2Var, xhkVar, xhkVar2);
        }
    }
}
