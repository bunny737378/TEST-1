package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class nk2 extends ojg implements ut5 {
    public final /* synthetic */ ArrayList A;
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ Object y;
    public final /* synthetic */ ok2 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nk2(ok2 ok2Var, ArrayList arrayList, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = ok2Var;
        this.A = arrayList;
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
        return ((nk2) v(ja3Var, bjdVar)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        ArrayList arrayList = this.A;
        ok2 ok2Var = this.z;
        switch (b) {
            case 0:
                nk2 nk2Var = new nk2(ok2Var, arrayList, ja3Var, (byte) 0);
                nk2Var.y = obj;
                return nk2Var;
            default:
                nk2 nk2Var2 = new nk2(ok2Var, arrayList, ja3Var, (byte) 1);
                nk2Var2.y = obj;
                return nk2Var2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        ArrayList arrayList = this.A;
        ok2 ok2Var = this.z;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                bjd bjdVar = (bjd) this.y;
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
                ts0 ts0Var = ok2Var.b;
                this.y = null;
                this.x = true;
                ts0Var.U(bjdVar, arrayList);
                return woiVar == jc3Var ? jc3Var : woiVar;
            default:
                bjd bjdVar2 = (bjd) this.y;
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
                pe8 pe8Var = ok2Var.d;
                this.y = null;
                this.x = true;
                return pe8Var.J(bjdVar2, arrayList, this) == jc3Var ? jc3Var : woiVar;
        }
    }
}
