package defpackage;

import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes2.dex */
public final class zzg implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;

    public /* synthetic */ zzg(Object obj, byte b) {
        this.q = b;
        this.t = obj;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj4 = this.t;
        switch (b) {
            case 0:
                long j = ((wl2) obj).a;
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Number) obj3).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    uu5Var.b0();
                } else {
                    kjb.b.c((Drawable) obj4, uu5Var, 48);
                }
                break;
            case 1:
                long j2 = ((wl2) obj).a;
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    uu5Var2.b0();
                } else {
                    kjb.b.c((Drawable) obj4, uu5Var2, 48);
                }
                break;
            default:
                long j3 = ((wl2) obj).a;
                uu5 uu5Var3 = (uu5) obj2;
                int iIntValue3 = ((Number) obj3).intValue();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= uu5Var3.f(j3) ? 4 : 2;
                }
                if (!uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                    uu5Var3.b0();
                } else {
                    oy3.b(((a0h) obj4).c, (iIntValue3 << 3) & 112, j3, uu5Var3);
                }
                break;
        }
        return woiVar;
    }
}
