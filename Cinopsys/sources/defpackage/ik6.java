package defpackage;

import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class ik6 implements sg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ rk6 t;

    public /* synthetic */ ik6(rk6 rk6Var, byte b) {
        this.q = b;
        this.t = rk6Var;
    }

    @Override // defpackage.sg5
    public final Object m(Object obj, ja3 ja3Var) {
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                Map mapB0 = jk8.b0((List) obj);
                Set set = rk6.D;
                sp5 sp5Var = new sp5((byte) 22);
                sp5 sp5Var2 = new sp5((byte) 23);
                qj3 qj3Var = new qj3((byte) 12);
                qj3 qj3Var2 = new qj3((byte) 13);
                rk6 rk6Var = this.t;
                rk6Var.f(mapB0, sp5Var, sp5Var2, qj3Var, qj3Var2);
                rk6Var.J();
                break;
            case 1:
                Map mapB1 = jk8.b0((List) obj);
                Set set2 = rk6.D;
                sp5 sp5Var3 = new sp5((byte) 20);
                sp5 sp5Var4 = new sp5((byte) 21);
                qj3 qj3Var3 = new qj3((byte) 10);
                qj3 qj3Var4 = new qj3((byte) 11);
                rk6 rk6Var2 = this.t;
                rk6Var2.f(mapB1, sp5Var3, sp5Var4, qj3Var3, qj3Var4);
                rk6Var2.K();
                break;
            case 2:
                Map mapB2 = jk8.b0((List) obj);
                Set set3 = rk6.D;
                sp5 sp5Var5 = new sp5((byte) 22);
                sp5 sp5Var6 = new sp5((byte) 23);
                qj3 qj3Var5 = new qj3((byte) 12);
                qj3 qj3Var6 = new qj3((byte) 13);
                rk6 rk6Var3 = this.t;
                rk6Var3.f(mapB2, sp5Var5, sp5Var6, qj3Var5, qj3Var6);
                rk6Var3.J();
                break;
            default:
                Map mapB3 = jk8.b0((List) obj);
                Set set4 = rk6.D;
                sp5 sp5Var7 = new sp5((byte) 20);
                sp5 sp5Var8 = new sp5((byte) 21);
                qj3 qj3Var7 = new qj3((byte) 10);
                qj3 qj3Var8 = new qj3((byte) 11);
                rk6 rk6Var4 = this.t;
                rk6Var4.f(mapB3, sp5Var7, sp5Var8, qj3Var7, qj3Var8);
                rk6Var4.K();
                break;
        }
        return woiVar;
    }
}
