package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class oti extends ojg implements ut5 {
    public final /* synthetic */ ArrayList A;
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ Object y;
    public final /* synthetic */ pti z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ oti(pti ptiVar, ArrayList arrayList, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = ptiVar;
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
        return ((oti) v(ja3Var, bjdVar)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        ArrayList arrayList = this.A;
        pti ptiVar = this.z;
        switch (b) {
            case 0:
                oti otiVar = new oti(ptiVar, arrayList, ja3Var, (byte) 0);
                otiVar.y = obj;
                return otiVar;
            default:
                oti otiVar2 = new oti(ptiVar, arrayList, ja3Var, (byte) 1);
                otiVar2.y = obj;
                return otiVar2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        ArrayList arrayList = this.A;
        pti ptiVar = this.z;
        jc3 jc3Var = jc3.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                bjd bjdVar = (bjd) this.y;
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    lud ludVar = ptiVar.b;
                    this.y = null;
                    this.x = true;
                    ludVar.U(bjdVar, arrayList);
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
                    lud ludVar2 = ptiVar.c;
                    this.y = null;
                    this.x = true;
                    ludVar2.U(bjdVar2, arrayList);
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
