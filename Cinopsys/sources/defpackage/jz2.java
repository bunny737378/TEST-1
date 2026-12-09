package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class jz2 implements xt5 {
    public final /* synthetic */ byte q;

    public /* synthetic */ jz2(byte b) {
        this.q = b;
    }

    @Override // defpackage.xt5
    public final Object q(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                f0h f0hVar = (f0h) obj;
                qzg qzgVar = (qzg) obj2;
                et5 et5Var = (et5) obj3;
                uu5 uu5Var = (uu5) obj4;
                int iIntValue = ((Integer) obj5).intValue();
                int i = (iIntValue & 6) == 0 ? ((iIntValue & 8) == 0 ? uu5Var.g(f0hVar) : uu5Var.i(f0hVar) ? 4 : 2) | iIntValue : iIntValue;
                if ((iIntValue & 48) == 0) {
                    i |= (iIntValue & 64) == 0 ? uu5Var.g(qzgVar) : uu5Var.i(qzgVar) ? 32 : 16;
                }
                if ((iIntValue & 384) == 0) {
                    i |= uu5Var.i(et5Var) ? 256 : 128;
                }
                if (!uu5Var.Y(i & 1, (i & 1171) != 1170)) {
                    uu5Var.b0();
                } else {
                    oy3.c(f0hVar, qzgVar, et5Var, uu5Var, i & 1022);
                }
                break;
            case 1:
                f0h f0hVar2 = (f0h) obj;
                qzg qzgVar2 = (qzg) obj2;
                et5 et5Var2 = (et5) obj3;
                uu5 uu5Var2 = (uu5) obj4;
                int iIntValue2 = ((Integer) obj5).intValue();
                int i2 = (iIntValue2 & 6) == 0 ? ((iIntValue2 & 8) == 0 ? uu5Var2.g(f0hVar2) : uu5Var2.i(f0hVar2) ? 4 : 2) | iIntValue2 : iIntValue2;
                if ((iIntValue2 & 48) == 0) {
                    i2 |= (iIntValue2 & 64) == 0 ? uu5Var2.g(qzgVar2) : uu5Var2.i(qzgVar2) ? 32 : 16;
                }
                if ((iIntValue2 & 384) == 0) {
                    i2 |= uu5Var2.i(et5Var2) ? 256 : 128;
                }
                if (!uu5Var2.Y(i2 & 1, (i2 & 1171) != 1170)) {
                    uu5Var2.b0();
                } else {
                    oy3.c(f0hVar2, qzgVar2, et5Var2, uu5Var2, i2 & 1022);
                }
                break;
            default:
                boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                h5h h5hVar = (h5h) obj5;
                String string = ((CharSequence) obj4).subSequence(h5h.g(h5hVar.a), h5h.f(h5hVar.a)).toString();
                Intent intentPutExtra = new Intent().setAction("android.intent.action.PROCESS_TEXT").setType("text/plain").putExtra("android.intent.extra.PROCESS_TEXT_READONLY", zBooleanValue);
                ActivityInfo activityInfo = ((ResolveInfo) obj2).activityInfo;
                Intent className = intentPutExtra.setClassName(activityInfo.packageName, activityInfo.name);
                className.putExtra("android.intent.extra.PROCESS_TEXT", string);
                ((Context) obj).startActivity(className);
                break;
        }
        return woiVar;
    }
}
