package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ho3 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ mp3 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ho3(mp3 mp3Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = mp3Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return ((ho3) v((ja3) obj2, bool)).x(woiVar);
            case 1:
                return ((ho3) v((ja3) obj2, (sg5) obj)).x(woiVar);
            case 2:
                return ((ho3) v((ja3) obj2, (hc3) obj)).x(woiVar);
            default:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                return ((ho3) v((ja3) obj2, bool2)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        mp3 mp3Var = this.y;
        switch (b) {
            case 0:
                return new ho3(mp3Var, ja3Var, (byte) 0);
            case 1:
                return new ho3(mp3Var, ja3Var, (byte) 1);
            case 2:
                return new ho3(mp3Var, (mfc) null, ja3Var);
            default:
                return new ho3(mp3Var, ja3Var, (byte) 3);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        mp3 mp3Var = this.y;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (z) {
                    if (z) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                r57 r57VarD = mp3Var.d();
                this.x = true;
                Object objB = r57VarD.b(this);
                return objB == jc3Var ? jc3Var : objB;
            case 1:
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    this.x = true;
                    if (mp3Var.f(this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woi.a;
            case 2:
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
                wo3 wo3Var = new wo3(mp3Var, null, (byte) 0);
                this.x = true;
                Object objH = dtk.H(this, wo3Var);
                return objH == jc3Var ? jc3Var : objH;
            default:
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
                r57 r57VarD2 = mp3Var.d();
                this.x = true;
                Object objB2 = r57VarD2.b(this);
                return objB2 == jc3Var ? jc3Var : objB2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ho3(mp3 mp3Var, mfc mfcVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 2;
        this.y = mp3Var;
    }
}
