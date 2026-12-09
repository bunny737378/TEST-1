package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class iu4 extends ojg implements ut5 {
    public final /* synthetic */ List A;
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ Object y;
    public final /* synthetic */ wu4 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ iu4(wu4 wu4Var, List list, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = wu4Var;
        this.A = list;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        bjd bjdVar = (bjd) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((iu4) v(ja3Var, bjdVar)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        List list = this.A;
        wu4 wu4Var = this.z;
        switch (b) {
            case 0:
                iu4 iu4Var = new iu4(wu4Var, list, ja3Var, (byte) 0);
                iu4Var.y = obj;
                return iu4Var;
            default:
                iu4 iu4Var2 = new iu4(wu4Var, list, ja3Var, (byte) 1);
                iu4Var2.y = obj;
                return iu4Var2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        List list = this.A;
        wu4 wu4Var = this.z;
        jc3 jc3Var = jc3.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                bjd bjdVar = (bjd) this.y;
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    ts0 ts0Var = wu4Var.b;
                    this.y = null;
                    this.x = true;
                    ts0Var.U(bjdVar, list);
                    if (woiVar == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
            default:
                bjd bjdVar2 = (bjd) this.y;
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    jk2 jk2Var = wu4Var.c;
                    this.y = null;
                    this.x = true;
                    jk2Var.F(bjdVar2, list);
                    if (woiVar == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
        }
    }
}
