package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class lb8 extends ojg implements ut5 {
    public final /* synthetic */ ArrayList A;
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ Object y;
    public final /* synthetic */ ob8 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lb8(ob8 ob8Var, ArrayList arrayList, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = ob8Var;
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
        return ((lb8) v(ja3Var, bjdVar)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        ArrayList arrayList = this.A;
        ob8 ob8Var = this.z;
        switch (b) {
            case 0:
                lb8 lb8Var = new lb8(ob8Var, arrayList, ja3Var, (byte) 0);
                lb8Var.y = obj;
                return lb8Var;
            default:
                lb8 lb8Var2 = new lb8(ob8Var, arrayList, ja3Var, (byte) 1);
                lb8Var2.y = obj;
                return lb8Var2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        ArrayList arrayList = this.A;
        ob8 ob8Var = this.z;
        jc3 jc3Var = jc3.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                bjd bjdVar = (bjd) this.y;
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    ts0 ts0Var = ob8Var.d;
                    this.y = null;
                    this.x = true;
                    ts0Var.U(bjdVar, arrayList);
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
                    jk2 jk2Var = ob8Var.e;
                    this.y = null;
                    this.x = true;
                    jk2Var.F(bjdVar2, arrayList);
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
