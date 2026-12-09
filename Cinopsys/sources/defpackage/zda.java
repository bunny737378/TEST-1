package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class zda extends ojg implements ut5 {
    public final /* synthetic */ ArrayList A;
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ Object y;
    public final /* synthetic */ aea z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zda(aea aeaVar, ArrayList arrayList, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = aeaVar;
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
        return ((zda) v(ja3Var, bjdVar)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        ArrayList arrayList = this.A;
        aea aeaVar = this.z;
        switch (b) {
            case 0:
                zda zdaVar = new zda(aeaVar, arrayList, ja3Var, (byte) 0);
                zdaVar.y = obj;
                return zdaVar;
            default:
                zda zdaVar2 = new zda(aeaVar, arrayList, ja3Var, (byte) 1);
                zdaVar2.y = obj;
                return zdaVar2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        ArrayList arrayList = this.A;
        aea aeaVar = this.z;
        jc3 jc3Var = jc3.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                bjd bjdVar = (bjd) this.y;
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    ts0 ts0Var = aeaVar.d;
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
                    ts0 ts0Var2 = aeaVar.b;
                    this.y = null;
                    this.x = true;
                    ts0Var2.U(bjdVar2, arrayList);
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
