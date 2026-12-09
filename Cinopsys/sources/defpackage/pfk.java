package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class pfk extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ qfk y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pfk(qfk qfkVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = qfkVar;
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
        return ((pfk) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        qfk qfkVar = this.y;
        switch (b) {
            case 0:
                return new pfk(qfkVar, ja3Var, (byte) 0);
            default:
                return new pfk(qfkVar, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Throwable {
        byte b = this.w;
        qfk qfkVar = this.y;
        jc3 jc3Var = jc3.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    gt gtVar = qfkVar.q;
                    this.x = true;
                    Object objH = gtVar.Q.h(this);
                    if (objH != jc3Var) {
                        objH = woiVar;
                    }
                    if (objH == jc3Var) {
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
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    gt gtVar2 = qfkVar.q;
                    this.x = true;
                    Object objA = gtVar2.R.a(this);
                    if (objA != jc3Var) {
                        objA = woiVar;
                    }
                    if (objA == jc3Var) {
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
