package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class dui extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ fui y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dui(fui fuiVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = fuiVar;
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
        }
        return ((dui) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        fui fuiVar = this.y;
        switch (b) {
            case 0:
                return new dui(fuiVar, ja3Var, (byte) 0);
            default:
                return new dui(fuiVar, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        fui fuiVar = this.y;
        byte b2 = 1;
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
                rg5 rg5VarX = ((xq2) fuiVar.d.b().t).x();
                cui cuiVar = new cui(fuiVar, (byte) 0);
                this.x = true;
                return rg5VarX.a(cuiVar, this) == jc3Var ? jc3Var : woiVar;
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
                rg5 rg5VarQ = ((xq2) fuiVar.d.b().t).Q();
                cui cuiVar2 = new cui(fuiVar, b2);
                this.x = true;
                return rg5VarQ.a(cuiVar2, this) == jc3Var ? jc3Var : woiVar;
        }
    }
}
