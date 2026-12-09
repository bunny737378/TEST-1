package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class ru9 extends ojg implements gt5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ mv9 y;
    public final /* synthetic */ List z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ru9(mv9 mv9Var, List list, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.y = mv9Var;
        this.z = list;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        ja3 ja3Var = (ja3) obj;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return ((ru9) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        byte b = this.w;
        List list = this.z;
        mv9 mv9Var = this.y;
        switch (b) {
            case 0:
                return new ru9(mv9Var, list, ja3Var, (byte) 0);
            case 1:
                return new ru9(mv9Var, list, ja3Var, (byte) 1);
            case 2:
                return new ru9(mv9Var, list, ja3Var, (byte) 2);
            default:
                return new ru9(mv9Var, list, ja3Var, (byte) 3);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        List list = this.z;
        mv9 mv9Var = this.y;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    this.x = true;
                    return mv9.a(mv9Var, list, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    this.x = true;
                    return mv9.u(mv9Var, list, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z2) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 2:
                boolean z3 = this.x;
                if (!z3) {
                    d26.N(obj);
                    this.x = true;
                    return mv9.y(mv9Var, list, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z3) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z4 = this.x;
                if (!z4) {
                    d26.N(obj);
                    this.x = true;
                    return mv9.A(mv9Var, list, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z4) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
