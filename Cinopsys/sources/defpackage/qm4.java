package defpackage;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class qm4 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ ut5 t;
    public final /* synthetic */ e4a u;

    public /* synthetic */ qm4(ut5 ut5Var, e4a e4aVar, byte b) {
        this.q = b;
        this.t = ut5Var;
        this.u = e4aVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        e4a e4aVar = this.u;
        ut5 ut5Var = this.t;
        switch (b) {
            case 0:
                bu0 bu0Var = (bu0) obj;
                Bitmap bitmap = (Bitmap) obj2;
                bu0Var.getClass();
                bitmap.getClass();
                e4aVar.setValue(Boolean.FALSE);
                ut5Var.p(bu0Var, bitmap);
                break;
            default:
                Integer num = (Integer) obj;
                num.getClass();
                Integer num2 = (Integer) obj2;
                num2.getClass();
                e4aVar.setValue(Boolean.FALSE);
                ut5Var.p(num, num2);
                break;
        }
        return woiVar;
    }
}
