package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class awc extends ojg implements ut5 {
    public final /* synthetic */ String A;
    public final /* synthetic */ String B;
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ Object y;
    public final /* synthetic */ lxc z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ awc(lxc lxcVar, String str, String str2, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = lxcVar;
        this.A = str;
        this.B = str2;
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
        }
        return ((awc) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                awc awcVar = new awc(this.z, this.A, this.B, ja3Var, (byte) 0);
                awcVar.y = obj;
                return awcVar;
            case 1:
                awc awcVar2 = new awc(this.z, this.A, this.B, ja3Var, (byte) 1);
                awcVar2.y = obj;
                return awcVar2;
            case 2:
                awc awcVar3 = new awc(this.z, this.A, this.B, ja3Var, (byte) 2);
                awcVar3.y = obj;
                return awcVar3;
            default:
                awc awcVar4 = new awc(this.z, this.A, this.B, ja3Var, (byte) 3);
                awcVar4.y = obj;
                return awcVar4;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object acdVar;
        Object acdVar2;
        Object acdVar3;
        Object acdVar4;
        byte b = this.w;
        lxc lxcVar = this.z;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                boolean z = this.x;
                try {
                    if (!z) {
                        d26.N(obj);
                        String str = this.A;
                        String str2 = this.B;
                        x9i x9iVar = lxcVar.b;
                        this.y = null;
                        this.x = true;
                        obj = x9i.z(1, 1, this, x9iVar, str, str2);
                        if (obj == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    pbd pbdVar = (pbd) obj;
                    acdVar = new Integer(pbdVar.a() ? ayc.z(pbdVar).d : 0);
                    break;
                } catch (Throwable th) {
                    acdVar = new acd(th);
                }
                return acdVar instanceof acd ? new Integer(0) : acdVar;
            case 1:
                boolean z2 = this.x;
                try {
                    if (!z2) {
                        d26.N(obj);
                        String str3 = this.A;
                        String str4 = this.B;
                        x9i x9iVar2 = lxcVar.b;
                        this.y = null;
                        this.x = true;
                        obj = x9i.A(1, 1, this, x9iVar2, str3, str4);
                        if (obj == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z2) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    pbd pbdVar2 = (pbd) obj;
                    acdVar2 = new Integer(pbdVar2.a() ? ayc.z(pbdVar2).d : 0);
                    break;
                } catch (Throwable th2) {
                    acdVar2 = new acd(th2);
                }
                return acdVar2 instanceof acd ? new Integer(0) : acdVar2;
            case 2:
                boolean z3 = this.x;
                try {
                    if (!z3) {
                        d26.N(obj);
                        String str5 = this.A;
                        String str6 = this.B;
                        x9i x9iVar3 = lxcVar.b;
                        this.y = null;
                        this.x = true;
                        obj = x9i.B(1, 1, this, x9iVar3, str5, str6);
                        if (obj == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z3) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    pbd pbdVar3 = (pbd) obj;
                    acdVar3 = new Integer(pbdVar3.a() ? ayc.z(pbdVar3).d : 0);
                    break;
                } catch (Throwable th3) {
                    acdVar3 = new acd(th3);
                }
                return acdVar3 instanceof acd ? new Integer(0) : acdVar3;
            default:
                boolean z4 = this.x;
                try {
                    if (!z4) {
                        d26.N(obj);
                        String str7 = this.A;
                        String str8 = this.B;
                        x9i x9iVar4 = lxcVar.b;
                        this.y = null;
                        this.x = true;
                        obj = x9i.C(1, 1, this, x9iVar4, str7, str8);
                        if (obj == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z4) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    pbd pbdVar4 = (pbd) obj;
                    acdVar4 = new Integer(pbdVar4.a() ? ayc.z(pbdVar4).d : 0);
                    break;
                } catch (Throwable th4) {
                    acdVar4 = new acd(th4);
                }
                return acdVar4 instanceof acd ? new Integer(0) : acdVar4;
        }
    }
}
