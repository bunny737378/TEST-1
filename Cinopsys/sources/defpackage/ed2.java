package defpackage;

import android.content.res.Resources;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ed2 implements xt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;

    public /* synthetic */ ed2(Object obj, Object obj2, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
    }

    @Override // defpackage.xt5
    public final Object q(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj6 = this.u;
        Object obj7 = this.t;
        switch (b) {
            case 0:
                wh9 wh9Var = (wh9) obj2;
                dw6 dw6Var = (dw6) obj3;
                wh9Var.getClass();
                dw6Var.getClass();
                ((m7a) obj7).f(new yt6(((Integer) obj).intValue(), wh9Var, dw6Var, ((Integer) obj4).intValue(), ((tx9) obj6).a, (String) null, (String) obj5, 32));
                break;
            case 1:
                wh9 wh9Var2 = (wh9) obj2;
                dw6 dw6Var2 = (dw6) obj3;
                wh9Var2.getClass();
                dw6Var2.getClass();
                ((m7a) obj7).f(new yt6(((Integer) obj).intValue(), wh9Var2, dw6Var2, ((Integer) obj4).intValue(), ((owe) obj6).a, (String) null, (String) obj5, 32));
                break;
            default:
                String str = (String) obj;
                String str2 = (String) obj2;
                String str3 = (String) obj3;
                Integer num = (Integer) obj4;
                int iIntValue = num.intValue();
                Integer num2 = (Integer) obj5;
                int iIntValue2 = num2.intValue();
                str.getClass();
                str2.getClass();
                str3.getClass();
                ((gt5) obj7).j(new oyb(c1e.z, (String) null, str, wh9.w, ez1.V((Resources) obj6, str3, iIntValue, iIntValue2), (String) null, str2, num, num2, 34));
                break;
        }
        return woiVar;
    }
}
