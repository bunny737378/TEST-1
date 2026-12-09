package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class j18 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ d28 y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j18(d28 d28Var, String str, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = d28Var;
        this.z = str;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((j18) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        String str = this.z;
        d28 d28Var = this.y;
        switch (b) {
            case 0:
                return new j18(d28Var, str, ja3Var, (byte) 0);
            case 1:
                return new j18(d28Var, str, ja3Var, (byte) 1);
            default:
                return new j18(d28Var, str, ja3Var, (byte) 2);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object objD;
        Object objE;
        byte b = this.w;
        woi woiVar = woi.a;
        String str = this.z;
        d28 d28Var = this.y;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    g38 g38Var = d28Var.c;
                    this.x = true;
                    objD = g38Var.d(str, this);
                    if (objD == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objD = ((dcd) obj).q;
                }
                if (dcd.a(objD) == null) {
                    d28Var.H(new wt0((List) objD, (byte) 2));
                    return woiVar;
                }
                d28Var.H(new rw7((byte) 9));
                return woiVar;
            case 1:
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    this.x = true;
                    if (d28Var.t(this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                d28Var.l(str, false);
                return woiVar;
            default:
                boolean z3 = this.x;
                if (!z3) {
                    d26.N(obj);
                    g38 g38Var2 = d28Var.c;
                    this.x = true;
                    objE = g38Var2.e(str, this);
                    if (objE == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z3) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objE = ((dcd) obj).q;
                }
                return new dcd(objE);
        }
    }
}
