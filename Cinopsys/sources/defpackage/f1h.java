package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class f1h extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ s3h y;
    public final /* synthetic */ omb z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1h(omb ombVar, s3h s3hVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 3;
        this.z = ombVar;
        this.y = s3hVar;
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
        return ((f1h) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        omb ombVar = this.z;
        s3h s3hVar = this.y;
        switch (b) {
            case 0:
                return new f1h(s3hVar, ombVar, ja3Var, (byte) 0);
            case 1:
                return new f1h(s3hVar, ombVar, ja3Var, (byte) 1);
            case 2:
                return new f1h(s3hVar, ombVar, ja3Var, (byte) 2);
            case 3:
                return new f1h(ombVar, s3hVar, ja3Var);
            default:
                return new f1h(s3hVar, ombVar, ja3Var, (byte) 4);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        omb ombVar = this.z;
        woi woiVar = woi.a;
        s3h s3hVar = this.y;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    this.x = true;
                    return s3hVar.h(ombVar, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    this.x = true;
                    return s3hVar.h(ombVar, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z2) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 2:
                boolean z3 = this.x;
                if (!z3) {
                    d26.N(obj);
                    this.x = true;
                    return s3hVar.f(ombVar, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z3) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 3:
                boolean z4 = this.x;
                if (!z4) {
                    d26.N(obj);
                    df1 df1Var = new df1(s3hVar, (byte) 1);
                    this.x = true;
                    return ayg.d(this.z, null, null, df1Var, this, 7) == jc3Var ? jc3Var : woiVar;
                }
                if (z4) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z5 = this.x;
                if (!z5) {
                    d26.N(obj);
                    this.x = true;
                    return s3hVar.h(ombVar, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z5) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f1h(s3h s3hVar, omb ombVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = s3hVar;
        this.z = ombVar;
    }
}
