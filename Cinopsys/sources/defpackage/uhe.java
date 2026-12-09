package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class uhe extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ kie y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uhe(byte b, ja3 ja3Var, kie kieVar) {
        super(2, ja3Var);
        this.w = b;
        this.y = kieVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        kie kieVar = this.y;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((uhe) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 1:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                uhe uheVar = new uhe((byte) 1, (ja3) obj2, kieVar);
                uheVar.x = zBooleanValue;
                uheVar.x(woiVar);
                return woiVar;
            case 2:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                uhe uheVar2 = new uhe((byte) 2, (ja3) obj2, kieVar);
                uheVar2.x = zBooleanValue2;
                uheVar2.x(woiVar);
                return woiVar;
            case 3:
                return ((uhe) v((ja3) obj2, (hc3) obj)).x(woiVar);
            default:
                return ((uhe) v((ja3) obj2, (hc3) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        kie kieVar = this.y;
        switch (b) {
            case 0:
                return new uhe((byte) 0, ja3Var, kieVar);
            case 1:
                uhe uheVar = new uhe((byte) 1, ja3Var, kieVar);
                uheVar.x = ((Boolean) obj).booleanValue();
                return uheVar;
            case 2:
                uhe uheVar2 = new uhe((byte) 2, ja3Var, kieVar);
                uheVar2.x = ((Boolean) obj).booleanValue();
                return uheVar2;
            case 3:
                return new uhe((byte) 3, ja3Var, kieVar);
            default:
                return new uhe((byte) 4, ja3Var, kieVar);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object objM0;
        Object value;
        byte b = this.w;
        jc3 jc3Var = jc3.q;
        ja3 ja3Var = null;
        woi woiVar = woi.a;
        kie kieVar = this.y;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    if (!((Boolean) kieVar.A.s.q.getValue()).booleanValue()) {
                        v8e v8eVar = kieVar.y;
                        this.x = true;
                        objM0 = leg.M0(this, new pse(2, ja3Var, (byte) 27), v8eVar.a.a, true, false);
                        if (objM0 == jc3Var) {
                            return jc3Var;
                        }
                    }
                    return woiVar;
                }
                if (!z) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                objM0 = obj;
                if (((Number) objM0).intValue() != 0) {
                    nck.b(kieVar.a0, 31);
                }
                return woiVar;
            case 1:
                boolean z2 = this.x;
                d26.N(obj);
                n5g n5gVar = kieVar.h0;
                while (true) {
                    Object value2 = n5gVar.getValue();
                    boolean z3 = z2;
                    if (n5gVar.i(value2, lhe.a((lhe) value2, false, false, false, false, false, null, false, null, null, null, false, null, null, null, null, false, null, null, z3, false, null, null, null, null, null, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, null, 0, false, null, 0, null, false, false, null, false, false, false, false, false, false, false, null, null, 0L, 0L, false, false, false, false, false, false, false, false, false, false, null, null, null, null, false, null, false, false, false, false, false, null, null, null, false, 0L, 0L, false, false, false, false, null, null, false, false, false, null, false, null, null, false, false, -524289, -1, -1, 16777215))) {
                        return woiVar;
                    }
                    z2 = z3;
                }
                break;
            case 2:
                boolean z4 = this.x;
                d26.N(obj);
                n5g n5gVar2 = kieVar.h0;
                while (true) {
                    Object value3 = n5gVar2.getValue();
                    boolean z5 = z4;
                    if (n5gVar2.i(value3, lhe.a((lhe) value3, false, false, false, false, false, null, false, null, null, null, false, null, null, null, null, false, null, null, false, z5, null, null, null, null, null, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, null, 0, false, null, 0, null, false, false, null, false, false, false, false, false, false, false, null, null, 0L, 0L, false, false, false, false, false, false, false, false, false, false, null, null, null, null, false, null, false, false, false, false, false, null, null, null, false, 0L, 0L, false, false, false, false, null, null, false, false, false, null, false, null, null, false, false, -1048577, -1, -1, 16777215))) {
                        return woiVar;
                    }
                    z4 = z5;
                }
                break;
            case 3:
                boolean z6 = this.x;
                if (!z6) {
                    d26.N(obj);
                    l7h l7hVar = kieVar.f;
                    this.x = true;
                    if (l7hVar.a(this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z6) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                kieVar.c0.a();
                return woiVar;
            default:
                boolean z7 = this.x;
                if (!z7) {
                    d26.N(obj);
                    this.x = true;
                    if (bf3.p(2000L, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z7) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                n5g n5gVar3 = kieVar.h0;
                do {
                    value = n5gVar3.getValue();
                } while (!n5gVar3.i(value, lhe.a((lhe) value, false, false, false, false, false, null, false, null, null, null, false, null, null, null, null, false, null, null, false, false, null, null, null, null, null, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, null, 0, false, null, 0, null, false, false, null, false, false, false, false, false, false, false, null, null, 0L, 0L, false, false, false, false, false, false, false, false, false, false, null, null, null, null, false, null, false, false, false, false, false, null, null, null, false, 0L, 0L, false, false, false, false, null, null, false, false, false, null, false, null, null, false, false, -1, -1, -4194305, 16777215)));
                return woiVar;
        }
    }
}
