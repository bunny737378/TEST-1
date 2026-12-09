package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ha5 extends ojg implements gt5 {
    public final /* synthetic */ byte w;
    public byte x;
    public final /* synthetic */ Object y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ha5(Object obj, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.y = obj;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        ja3 ja3Var = (ja3) obj;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((ha5) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        byte b = this.w;
        Object obj = this.y;
        switch (b) {
            case 0:
                return new ha5((ia5) obj, ja3Var, (byte) 0);
            case 1:
                return new ha5((w0h) obj, ja3Var, (byte) 1);
            default:
                return new ha5((z2h) obj, ja3Var, (byte) 2);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        jc3 jc3Var = jc3.q;
        Object obj2 = this.y;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ia5 ia5Var = (ia5) obj2;
                byte b2 = this.x;
                if (b2 == 0) {
                    d26.N(obj);
                    this.x = (byte) 1;
                    obj = ia5Var.a(this);
                    if (obj == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (b2 != 1) {
                        if (b2 == 2) {
                            d26.N(obj);
                            return woiVar;
                        }
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                String str = (String) obj;
                if (str != null) {
                    l7h l7hVar = ia5Var.b;
                    this.x = (byte) 2;
                    if (l7hVar.e(str, this) == jc3Var) {
                        return jc3Var;
                    }
                    return woiVar;
                }
                return null;
            case 1:
                w0h w0hVar = (w0h) obj2;
                byte b3 = this.x;
                if (b3 != 0) {
                    if (b3 == 1) {
                        d26.N(obj);
                    } else {
                        if (b3 != 2) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    w0hVar.M.t.setValue(Boolean.TRUE);
                    return woiVar;
                }
                d26.N(obj);
                s3h s3hVar = w0hVar.M;
                this.x = (byte) 1;
                s3hVar.B();
                if (woiVar == jc3Var) {
                    return jc3Var;
                }
                tjb tjbVar = w0hVar.S;
                if (tjbVar != null) {
                    CharSequence charSequence = w0hVar.M.a.f().u;
                    long j = w0hVar.M.a.f().v;
                    this.x = (byte) 2;
                    Object objE = ((bkb) tjbVar).e(charSequence, j, this);
                    if (objE != jc3Var) {
                        objE = woiVar;
                    }
                    if (objE == jc3Var) {
                        return jc3Var;
                    }
                }
                w0hVar.M.t.setValue(Boolean.TRUE);
                return woiVar;
            default:
                z2h z2hVar = (z2h) obj2;
                byte b4 = this.x;
                if (b4 != 0) {
                    if (b4 == 1) {
                        d26.N(obj);
                    } else {
                        if (b4 != 2) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    z2hVar.A = true;
                    return woiVar;
                }
                d26.N(obj);
                this.x = (byte) 1;
                if (z2hVar.t(this) == jc3Var) {
                    return jc3Var;
                }
                k3b k3bVarF = z2hVar.f();
                if (k3bVarF != null) {
                    String str2 = (String) k3bVarF.q;
                    long j2 = ((h5h) k3bVarF.t).a;
                    tjb tjbVar2 = z2hVar.i;
                    if (tjbVar2 != null) {
                        this.x = (byte) 2;
                        Object objE2 = ((bkb) tjbVar2).e(str2, j2, this);
                        if (objE2 != jc3Var) {
                            objE2 = woiVar;
                        }
                        if (objE2 == jc3Var) {
                            return jc3Var;
                        }
                    }
                }
                z2hVar.A = true;
                return woiVar;
        }
    }
}
