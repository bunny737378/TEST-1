package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class af2 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ ooe y;
    public final /* synthetic */ e4a z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ af2(ooe ooeVar, e4a e4aVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = ooeVar;
        this.z = e4aVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                ((af2) v(ja3Var, hc3Var)).x(woiVar);
                return jc3.q;
            default:
                return ((af2) v(ja3Var, hc3Var)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        e4a e4aVar = this.z;
        ooe ooeVar = this.y;
        switch (b) {
            case 0:
                return new af2(ooeVar, e4aVar, ja3Var, (byte) 0);
            default:
                return new af2(ooeVar, e4aVar, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        e4a e4aVar = this.z;
        ooe ooeVar = this.y;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (z) {
                    if (!z) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        d26.N(obj);
                    }
                    return null;
                }
                d26.N(obj);
                ze2 ze2Var = new ze2(e4aVar, (byte) 0);
                this.x = true;
                if (ooeVar.a(ze2Var, this) == jc3Var) {
                    return jc3Var;
                }
                qp3.j();
                return null;
            default:
                boolean z2 = this.x;
                if (z2) {
                    if (!z2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        d26.N(obj);
                    }
                    return null;
                }
                d26.N(obj);
                if (ooeVar == null) {
                    return woi.a;
                }
                ze2 ze2Var2 = new ze2(e4aVar, (byte) 3);
                this.x = true;
                if (ooeVar.a(ze2Var2, this) == jc3Var) {
                    return jc3Var;
                }
                qp3.j();
                return null;
        }
    }
}
