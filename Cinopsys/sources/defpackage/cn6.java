package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class cn6 extends ojg implements vt5 {
    public /* synthetic */ Throwable A;
    public final /* synthetic */ List B;
    public final /* synthetic */ byte w;
    public Throwable x;
    public boolean y;
    public /* synthetic */ fp6 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cn6(List list, ja3 ja3Var, byte b) {
        super(3, ja3Var);
        this.w = b;
        this.B = list;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.w;
        woi woiVar = woi.a;
        List list = this.B;
        fp6 fp6Var = (fp6) obj;
        Throwable th = (Throwable) obj2;
        ja3 ja3Var = (ja3) obj3;
        switch (b) {
            case 0:
                cn6 cn6Var = new cn6(list, ja3Var, (byte) 0);
                cn6Var.z = fp6Var;
                cn6Var.A = th;
                return cn6Var.x(woiVar);
            default:
                cn6 cn6Var2 = new cn6(list, ja3Var, (byte) 1);
                cn6Var2.z = fp6Var;
                cn6Var2.A = th;
                return cn6Var2.x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        List list = this.B;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                fp6 fp6Var = this.z;
                Throwable th = this.A;
                boolean z = this.y;
                if (z) {
                    if (!z) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Throwable th2 = this.x;
                    d26.N(obj);
                    return th2;
                }
                d26.N(obj);
                Throwable thP = lt4.P(th);
                this.z = null;
                this.A = null;
                this.x = thP;
                this.y = true;
                gn6.a(list, thP, fp6Var, this);
                return woiVar != jc3Var ? thP : jc3Var;
            default:
                fp6 fp6Var2 = this.z;
                Throwable th3 = this.A;
                boolean z2 = this.y;
                if (z2) {
                    if (!z2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Throwable th4 = this.x;
                    d26.N(obj);
                    return th4;
                }
                d26.N(obj);
                Throwable thP2 = lt4.P(th3);
                this.z = null;
                this.A = null;
                this.x = thP2;
                this.y = true;
                gn6.a(list, thP2, fp6Var2, this);
                return woiVar != jc3Var ? thP2 : jc3Var;
        }
    }
}
