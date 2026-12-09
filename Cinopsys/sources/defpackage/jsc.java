package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class jsc extends ojg implements ut5 {
    public final /* synthetic */ boolean A;
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ Object y;
    public final /* synthetic */ msc z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jsc(msc mscVar, boolean z, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = mscVar;
        this.A = z;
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
        return ((jsc) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        boolean z = this.A;
        msc mscVar = this.z;
        switch (b) {
            case 0:
                jsc jscVar = new jsc(mscVar, z, ja3Var, (byte) 0);
                jscVar.y = obj;
                return jscVar;
            case 1:
                jsc jscVar2 = new jsc(mscVar, z, ja3Var, (byte) 1);
                jscVar2.y = obj;
                return jscVar2;
            case 2:
                jsc jscVar3 = new jsc(mscVar, z, ja3Var, (byte) 2);
                jscVar3.y = obj;
                return jscVar3;
            default:
                jsc jscVar4 = new jsc(mscVar, z, ja3Var, (byte) 3);
                jscVar4.y = obj;
                return jscVar4;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object acdVar;
        Object value;
        csc cscVar;
        Object value2;
        csc cscVar2;
        a3b a3bVar;
        boolean z;
        Object acdVar2;
        Object value3;
        csc cscVar3;
        Object value4;
        csc cscVar4;
        a3b a3bVar2;
        boolean z2;
        Object acdVar3;
        Object value5;
        csc cscVar5;
        Object value6;
        csc cscVar6;
        a3b a3bVar3;
        boolean z3;
        Object acdVar4;
        Object value7;
        csc cscVar7;
        Object value8;
        csc cscVar8;
        a3b a3bVar4;
        boolean z4;
        byte b = this.w;
        byte b2 = 3;
        jc3 jc3Var = jc3.q;
        msc mscVar = this.z;
        woi woiVar = woi.a;
        byte b3 = 7;
        byte b4 = 1;
        ja3 ja3Var = null;
        switch (b) {
            case 0:
                n5g n5gVar = mscVar.k;
                boolean z5 = this.x;
                try {
                    if (!z5) {
                        d26.N(obj);
                        do {
                            value2 = n5gVar.getValue();
                            cscVar2 = (csc) value2;
                            a3bVar = cscVar2.g;
                            z = this.A;
                        } while (!n5gVar.i(value2, csc.a(cscVar2, null, null, null, null, null, a3b.a(a3bVar, null, !z, false, z, null, null, 37), null, null, false, null, null, null, null, null, false, null, false, null, 1048511)));
                        lxc lxcVar = mscVar.d;
                        f42 f42VarB = di5.b(new ba0(lxcVar.a, (byte) 7), new hwc(ja3Var, lxcVar, b2));
                        isc iscVar = new isc(mscVar, (byte) 0);
                        this.y = null;
                        this.x = true;
                        if (f42VarB.a(iscVar, this) == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z5) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    acdVar = woiVar;
                    break;
                } catch (Throwable th) {
                    acdVar = new acd(th);
                }
                Throwable thA = dcd.a(acdVar);
                if (thA != null) {
                    do {
                        value = n5gVar.getValue();
                        cscVar = (csc) value;
                    } while (!n5gVar.i(value, csc.a(cscVar, null, null, null, null, null, a3b.a(cscVar.g, null, false, false, false, gk7.L(thA), null, 37), null, null, false, null, null, null, null, null, false, null, false, null, 1048511)));
                }
                return woiVar;
            case 1:
                n5g n5gVar2 = mscVar.k;
                boolean z6 = this.x;
                try {
                    if (!z6) {
                        d26.N(obj);
                        do {
                            value4 = n5gVar2.getValue();
                            cscVar4 = (csc) value4;
                            a3bVar2 = cscVar4.d;
                            z2 = this.A;
                        } while (!n5gVar2.i(value4, csc.a(cscVar4, null, null, a3b.a(a3bVar2, null, !z2, false, z2, null, null, 37), null, null, null, null, null, false, null, null, null, null, null, false, null, false, null, 1048567)));
                        lxc lxcVar2 = mscVar.d;
                        f42 f42VarB2 = di5.b(new ba0(lxcVar2.a, (byte) 7), new hwc(ja3Var, lxcVar2, (byte) 5));
                        isc iscVar2 = new isc(mscVar, b4);
                        this.y = null;
                        this.x = true;
                        if (f42VarB2.a(iscVar2, this) == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z6) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    acdVar2 = woiVar;
                    break;
                } catch (Throwable th2) {
                    acdVar2 = new acd(th2);
                }
                Throwable thA2 = dcd.a(acdVar2);
                if (thA2 != null) {
                    do {
                        value3 = n5gVar2.getValue();
                        cscVar3 = (csc) value3;
                    } while (!n5gVar2.i(value3, csc.a(cscVar3, null, null, a3b.a(cscVar3.d, null, false, false, false, gk7.L(thA2), null, 37), null, null, null, null, null, false, null, null, null, null, null, false, null, false, null, 1048567)));
                }
                return woiVar;
            case 2:
                n5g n5gVar3 = mscVar.k;
                boolean z7 = this.x;
                try {
                    if (!z7) {
                        d26.N(obj);
                        do {
                            value6 = n5gVar3.getValue();
                            cscVar6 = (csc) value6;
                            a3bVar3 = cscVar6.f;
                            z3 = this.A;
                        } while (!n5gVar3.i(value6, csc.a(cscVar6, null, null, null, null, a3b.a(a3bVar3, null, !z3, false, z3, null, null, 37), null, null, null, false, null, null, null, null, null, false, null, false, null, 1048543)));
                        lxc lxcVar3 = mscVar.d;
                        f42 f42VarB3 = di5.b(new ba0(lxcVar3.a, (byte) 7), new hwc(ja3Var, lxcVar3, b3));
                        isc iscVar3 = new isc(mscVar, (byte) 2);
                        this.y = null;
                        this.x = true;
                        if (f42VarB3.a(iscVar3, this) == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z7) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    acdVar3 = woiVar;
                    break;
                } catch (Throwable th3) {
                    acdVar3 = new acd(th3);
                }
                Throwable thA3 = dcd.a(acdVar3);
                if (thA3 != null) {
                    do {
                        value5 = n5gVar3.getValue();
                        cscVar5 = (csc) value5;
                    } while (!n5gVar3.i(value5, csc.a(cscVar5, null, null, null, null, a3b.a(cscVar5.f, null, false, false, false, gk7.L(thA3), null, 37), null, null, null, false, null, null, null, null, null, false, null, false, null, 1048543)));
                }
                return woiVar;
            default:
                n5g n5gVar4 = mscVar.k;
                boolean z8 = this.x;
                try {
                    if (!z8) {
                        d26.N(obj);
                        do {
                            value8 = n5gVar4.getValue();
                            cscVar8 = (csc) value8;
                            a3bVar4 = cscVar8.e;
                            z4 = this.A;
                        } while (!n5gVar4.i(value8, csc.a(cscVar8, null, null, null, a3b.a(a3bVar4, null, !z4, false, z4, null, null, 37), null, null, null, null, false, null, null, null, null, null, false, null, false, null, 1048559)));
                        lxc lxcVar4 = mscVar.d;
                        f42 f42VarB4 = di5.b(new ba0(lxcVar4.a, (byte) 7), new hwc(ja3Var, lxcVar4, (byte) 9));
                        isc iscVar4 = new isc(mscVar, b2);
                        this.y = null;
                        this.x = true;
                        if (f42VarB4.a(iscVar4, this) == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z8) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    acdVar4 = woiVar;
                    break;
                } catch (Throwable th4) {
                    acdVar4 = new acd(th4);
                }
                Throwable thA4 = dcd.a(acdVar4);
                if (thA4 != null) {
                    do {
                        value7 = n5gVar4.getValue();
                        cscVar7 = (csc) value7;
                    } while (!n5gVar4.i(value7, csc.a(cscVar7, null, null, null, a3b.a(cscVar7.e, null, false, false, false, gk7.L(thA4), null, 37), null, null, null, null, false, null, null, null, null, null, false, null, false, null, 1048559)));
                }
                return woiVar;
        }
    }
}
