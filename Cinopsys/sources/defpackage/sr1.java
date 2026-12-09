package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class sr1 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ c3a y;
    public final /* synthetic */ kzf z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sr1(c3a c3aVar, kzf kzfVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = c3aVar;
        this.z = kzfVar;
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
            case 2:
                break;
            case 3:
                break;
        }
        return ((sr1) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new sr1(this.y, this.z, ja3Var, (byte) 0);
            case 1:
                return new sr1(this.y, this.z, ja3Var, (byte) 1);
            case 2:
                return new sr1(this.y, this.z, ja3Var, (byte) 2);
            case 3:
                return new sr1(this.y, this.z, ja3Var, (byte) 3);
            default:
                return new sr1(this.y, this.z, ja3Var, (byte) 4);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Throwable {
        byte b = this.w;
        kzf kzfVar = this.z;
        c3a c3aVar = this.y;
        woi woiVar = woi.a;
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
                roe roeVar = c3aVar.a;
                rr1 rr1Var = new rr1(kzfVar, (byte) 0);
                this.x = true;
                roe.n(roeVar, rr1Var, this);
                return jc3Var;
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
                roe roeVar2 = c3aVar.a;
                rr1 rr1Var2 = new rr1(kzfVar, (byte) 1);
                this.x = true;
                roe.n(roeVar2, rr1Var2, this);
                return jc3Var;
            case 2:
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
                roe roeVar3 = c3aVar.a;
                rr1 rr1Var3 = new rr1(kzfVar, (byte) 2);
                this.x = true;
                roe.n(roeVar3, rr1Var3, this);
                return jc3Var;
            case 3:
                boolean z4 = this.x;
                if (z4) {
                    if (z4) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                roe roeVar4 = c3aVar.a;
                rr1 rr1Var4 = new rr1(kzfVar, (byte) 3);
                this.x = true;
                roeVar4.a(rr1Var4, this);
                return jc3Var;
            default:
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
                roe roeVar5 = c3aVar.a;
                rr1 rr1Var5 = new rr1(kzfVar, (byte) 4);
                this.x = true;
                roe.n(roeVar5, rr1Var5, this);
                return jc3Var;
        }
    }
}
