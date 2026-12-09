package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class a60 extends ojg implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a60(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = obj;
        this.z = obj2;
        this.A = obj3;
        this.B = obj4;
        this.C = obj5;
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
        return ((a60) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.C;
        Object obj3 = this.B;
        Object obj4 = this.A;
        Object obj5 = this.z;
        switch (b) {
            case 0:
                return new a60((bm2) this.y, (qo6) obj5, (String) obj4, (kad) obj3, (ut5) obj2, ja3Var, (byte) 0);
            case 1:
                a60 a60Var = new a60((ooe) obj5, (e4a) obj4, (e4a) obj3, (yj2) obj2, ja3Var);
                a60Var.y = obj;
                return a60Var;
            default:
                return new a60((kv6) this.y, (bzc) obj5, (wsf) obj4, (pp6) obj3, (qt6) obj2, ja3Var, (byte) 2);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Throwable {
        byte b = this.w;
        Object obj2 = this.C;
        Object obj3 = this.B;
        Object obj4 = this.A;
        Object obj5 = this.z;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    this.x = true;
                    Object objF = ((bm2) this.y).f((qo6) obj5, (String) obj4, (kad) obj3, (ut5) obj2, this);
                    return objF == jc3Var ? jc3Var : objF;
                }
                if (z) {
                    d26.N(obj);
                    return obj;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                hc3 hc3Var = (hc3) this.y;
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
                ooe ooeVar = (ooe) obj5;
                if (ooeVar == null) {
                    return woi.a;
                }
                e42 e42Var = new e42(hc3Var, (e4a) obj4, (e4a) obj3, (yj2) obj2);
                this.y = null;
                this.x = true;
                if (ooeVar.a(e42Var, this) == jc3Var) {
                    return jc3Var;
                }
                qp3.j();
                return null;
            default:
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
                kv6 kv6Var = (kv6) this.y;
                ezc ezcVar = new ezc(kv6Var, ((bzc) obj5).d.a, 0, kv6Var, (wsf) obj4, (pp6) obj3, ((qt6) obj2) != null);
                this.x = true;
                Object objD = ezcVar.d(this);
                return objD == jc3Var ? jc3Var : objD;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a60(ooe ooeVar, e4a e4aVar, e4a e4aVar2, yj2 yj2Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 1;
        this.z = ooeVar;
        this.A = e4aVar;
        this.B = e4aVar2;
        this.C = yj2Var;
    }
}
