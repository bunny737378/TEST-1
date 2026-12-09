package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class y7d extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ b8d y;
    public final /* synthetic */ ArrayList z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y7d(b8d b8dVar, ArrayList arrayList, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = b8dVar;
        this.z = arrayList;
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
        return ((y7d) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        ArrayList arrayList = this.z;
        b8d b8dVar = this.y;
        switch (b) {
            case 0:
                return new y7d(b8dVar, arrayList, ja3Var, (byte) 0);
            case 1:
                return new y7d(b8dVar, arrayList, ja3Var, (byte) 1);
            default:
                return new y7d(b8dVar, arrayList, ja3Var, (byte) 2);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        byte b2 = 12;
        woi woiVar = woi.a;
        b8d b8dVar = this.y;
        jc3 jc3Var = jc3.q;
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
                jcc jccVar = b8dVar.b;
                List list = ncc.a;
                String strR0 = ql2.R0(this.z, ",", null, null, new jac((byte) 11), 30);
                this.x = true;
                return jccVar.m(strR0, this) == jc3Var ? jc3Var : woiVar;
            case 1:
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
                jcc jccVar2 = b8dVar.b;
                List list2 = ncc.a;
                String strR1 = ql2.R0(this.z, ",", null, null, new jac(b2), 30);
                this.x = true;
                return jccVar2.o(strR1, this) == jc3Var ? jc3Var : woiVar;
            default:
                boolean z3 = this.x;
                if (z3) {
                    if (z3) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                jcc jccVar3 = b8dVar.b;
                List list3 = ncc.a;
                String strR2 = ql2.R0(this.z, ",", null, null, new jac(b2), 30);
                this.x = true;
                return jccVar3.k(strR2, this) == jc3Var ? jc3Var : woiVar;
        }
    }
}
