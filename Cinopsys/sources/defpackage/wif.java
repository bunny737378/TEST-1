package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class wif extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ Object y;
    public final /* synthetic */ gjf z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wif(gjf gjfVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = gjfVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        List list = (List) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
        }
        return ((wif) v(ja3Var, list)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        gjf gjfVar = this.z;
        switch (b) {
            case 0:
                wif wifVar = new wif(gjfVar, ja3Var, (byte) 0);
                wifVar.y = obj;
                return wifVar;
            case 1:
                wif wifVar2 = new wif(gjfVar, ja3Var, (byte) 1);
                wifVar2.y = obj;
                return wifVar2;
            case 2:
                wif wifVar3 = new wif(gjfVar, ja3Var, (byte) 2);
                wifVar3.y = obj;
                return wifVar3;
            case 3:
                wif wifVar4 = new wif(gjfVar, ja3Var, (byte) 3);
                wifVar4.y = obj;
                return wifVar4;
            case 4:
                wif wifVar5 = new wif(gjfVar, ja3Var, (byte) 4);
                wifVar5.y = obj;
                return wifVar5;
            default:
                wif wifVar6 = new wif(gjfVar, ja3Var, (byte) 5);
                wifVar6.y = obj;
                return wifVar6;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        gjf gjfVar = this.z;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                List list = (List) this.y;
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
                mv9 mv9Var = gjfVar.g;
                this.y = null;
                this.x = true;
                return mv9Var.r(list, this) == jc3Var ? jc3Var : woiVar;
            case 1:
                List list2 = (List) this.y;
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
                mv9 mv9Var2 = gjfVar.g;
                this.y = null;
                this.x = true;
                return mv9Var2.s(list2, this) == jc3Var ? jc3Var : woiVar;
            case 2:
                List list3 = (List) this.y;
                boolean z3 = this.x;
                if (z3) {
                    if (z3) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                w1j w1jVar = gjfVar.k;
                this.y = null;
                this.x = true;
                Object objP = w1jVar.p(list3, this);
                return objP == jc3Var ? jc3Var : objP;
            case 3:
                List list4 = (List) this.y;
                boolean z4 = this.x;
                if (z4) {
                    if (z4) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                w1j w1jVar2 = gjfVar.k;
                this.y = null;
                this.x = true;
                Object objO = w1jVar2.o(list4, this);
                return objO == jc3Var ? jc3Var : objO;
            case 4:
                List list5 = (List) this.y;
                boolean z5 = this.x;
                if (z5) {
                    if (z5) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ate ateVar = gjfVar.d;
                this.y = null;
                this.x = true;
                return ateVar.z(list5, this) == jc3Var ? jc3Var : woiVar;
            default:
                List list6 = (List) this.y;
                boolean z6 = this.x;
                if (z6) {
                    if (z6) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ate ateVar2 = gjfVar.d;
                this.y = null;
                this.x = true;
                return ateVar2.A(list6, this) == jc3Var ? jc3Var : woiVar;
        }
    }
}
