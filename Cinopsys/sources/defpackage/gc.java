package defpackage;

import android.util.Log;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class gc extends zg1 {
    public final /* synthetic */ byte f;
    public final gt5 g;
    public final Object h;
    public final gt5 i;
    public final gt5 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gc(lw5 lw5Var, u54 u54Var, th1 th1Var, th1 th1Var2, z zVar, eb1 eb1Var) {
        super(lw5Var, th1Var2, eb1Var);
        this.f = (byte) 2;
        this.h = u54Var;
        this.g = th1Var;
        this.i = th1Var2;
        this.j = zVar;
    }

    @Override // defpackage.zg1
    public final void a() {
        byte b = this.f;
        byte b2 = 0;
        gt5 gt5Var = this.j;
        switch (b) {
            case 0:
                ((qh1) gt5Var).j(new bc(this, b2));
                break;
            case 1:
                ((qh1) gt5Var).j(new n63(this, b2));
                break;
            default:
                ((z) gt5Var).j(new or4(this, (byte) 12));
                break;
        }
    }

    @Override // defpackage.zg1
    public final boolean b() {
        byte b = this.f;
        Object obj = this.h;
        switch (b) {
            case 0:
                int i = dc.a[((hc) obj).c.ordinal()];
                if (i != 1 && i != 2) {
                    if (i == 3) {
                        return true;
                    }
                    qp3.c();
                }
                return false;
            case 1:
                int i2 = o63.a[((hc) obj).c.ordinal()];
                if (i2 != 1 && i2 != 2) {
                    if (i2 == 3) {
                        return true;
                    }
                    qp3.c();
                }
                return false;
            default:
                return super.b();
        }
    }

    @Override // defpackage.zg1
    public final String c() {
        switch (this.f) {
            case 0:
                return "Error acknowledging purchase";
            case 1:
                return "Error consuming purchase";
            default:
                return "Error getting billing config";
        }
    }

    @Override // defpackage.zg1
    public final void d(Object obj) {
        switch (this.f) {
            case 0:
                String str = (String) obj;
                str.getClass();
                ((zh1) this.g).j(str);
                return;
            case 1:
                String str2 = (String) obj;
                str2.getClass();
                ((zh1) this.g).j(str2);
                return;
            default:
                bh1 bh1Var = (bh1) obj;
                if (bh1Var == null) {
                    ((th1) this.i).j(new ujc(wjc.StoreProblemError, "Billing config is null even though Google return OK result"));
                    return;
                }
                u54 u54Var = (u54) this.h;
                String str3 = bh1Var.a;
                str3.getClass();
                synchronized (u54Var) {
                    se8 se8Var = se8.VERBOSE;
                    if (m23.a.compareTo(se8Var) <= 0) {
                        Log.v("[Purchases] - " + se8Var.name(), String.format("Setting storefront cache to %s", Arrays.copyOf(new Object[]{str3}, 1)));
                    }
                    u54Var.a.edit().putString((String) u54Var.k.getValue(), str3).apply();
                }
                ((th1) this.g).j(bh1Var);
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ gc(ati atiVar, zh1 zh1Var, gt5 gt5Var, gt5 gt5Var2, fu5 fu5Var, byte b) {
        super(atiVar, gt5Var, fu5Var);
        this.f = b;
        this.h = atiVar;
        this.g = zh1Var;
        this.i = gt5Var;
        this.j = gt5Var2;
    }
}
