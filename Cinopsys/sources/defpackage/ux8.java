package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class ux8 extends ojg implements gt5 {
    public final /* synthetic */ ax8 A;
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ xx8 y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ux8(xx8 xx8Var, String str, ax8 ax8Var, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.y = xx8Var;
        this.z = str;
        this.A = ax8Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        ja3 ja3Var = (ja3) obj;
        switch (b) {
            case 0:
                break;
        }
        return ((ux8) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        switch (this.w) {
            case 0:
                return new ux8(this.y, this.z, this.A, ja3Var, (byte) 0);
            default:
                return new ux8(this.y, this.z, this.A, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        ax8 ax8Var = this.A;
        xx8 xx8Var = this.y;
        jc3 jc3Var = jc3.q;
        String str = this.z;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (z) {
                    if (z) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                mv9 mv9Var = xx8Var.i;
                Set set = rl9.c;
                gu3 gu3Var = gu3.a;
                long jB = rl9.b(gu3.A(), ax8Var.a, str);
                this.x = true;
                return mv9Var.F(str, jB, this) == jc3Var ? jc3Var : woiVar;
            default:
                boolean z2 = this.x;
                if (z2) {
                    if (z2) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ate ateVar = xx8Var.h;
                Set set2 = rl9.c;
                gu3 gu3Var2 = gu3.a;
                long jB2 = rl9.b(gu3.A(), ax8Var.a, str);
                this.x = true;
                return ateVar.Q(jB2, this, str) == jc3Var ? jc3Var : woiVar;
        }
    }
}
