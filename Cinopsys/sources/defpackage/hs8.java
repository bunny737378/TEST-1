package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class hs8 implements xl5 {
    public final /* synthetic */ byte a = 0;
    public final ef8 b;
    public final rji c;
    public final n5g d;
    public final oyc e;
    public final Object f;

    public hs8(ao8 ao8Var) {
        ao8Var.getClass();
        this.f = ao8Var;
        this.b = new ef8("MdblistFollowedActivity");
        this.c = new rji(1, 300000L);
        n5g n5gVarA = o5g.a(new fs5());
        this.d = n5gVarA;
        this.e = rn3.s(n5gVarA);
    }

    @Override // defpackage.xl5
    public final oyc a() {
        byte b = this.a;
        return this.e;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0095  */
    /* JADX WARN: Code duplicated, block: B:9:0x0029  */
    @Override // defpackage.xl5
    public final Object b(ja3 ja3Var) {
        gs8 gs8Var;
        fs5 fs5VarA;
        Object value;
        fs5 fs5Var;
        zjj zjjVar;
        fs5 fs5VarA2;
        Object value2;
        fs5 fs5Var2;
        byte b = this.a;
        ef8 ef8Var = this.b;
        rji rjiVar = this.c;
        jc3 jc3Var = jc3.q;
        n5g n5gVar = this.d;
        woi woiVar = woi.a;
        ja3 ja3Var2 = null;
        switch (b) {
            case 0:
                if (ja3Var instanceof gs8) {
                    gs8Var = (gs8) ja3Var;
                    int i = gs8Var.x;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        gs8Var.x = i - Integer.MIN_VALUE;
                    } else {
                        gs8Var = new gs8(this, ja3Var);
                    }
                } else {
                    gs8Var = new gs8(this, ja3Var);
                }
                Object objB = gs8Var.v;
                int i2 = gs8Var.x;
                try {
                    if (i2 == 0) {
                        d26.N(objB);
                        do {
                            value = n5gVar.getValue();
                            fs5Var = (fs5) value;
                        } while (!n5gVar.i(value, fs5.a(fs5Var, ((k0) fs5Var.a).isEmpty())));
                        d31 d31Var = new d31(this, ja3Var2, (byte) 4);
                        gs8Var.x = 1;
                        objB = rjiVar.b(woiVar, false, d31Var, gs8Var);
                        if (objB == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (i2 != 1) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(objB);
                    }
                    fs5VarA = (fs5) objB;
                    break;
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception e2) {
                    leg.g0(ef8Var.a, "rail refresh failed", e2);
                    fs5VarA = fs5.a((fs5) n5gVar.getValue(), false);
                }
                n5gVar.j(fs5VarA);
                return woiVar;
            default:
                if (ja3Var instanceof zjj) {
                    zjjVar = (zjj) ja3Var;
                    int i3 = zjjVar.x;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        zjjVar.x = i3 - Integer.MIN_VALUE;
                    } else {
                        zjjVar = new zjj(this, ja3Var);
                    }
                } else {
                    zjjVar = new zjj(this, ja3Var);
                }
                Object objB2 = zjjVar.v;
                int i4 = zjjVar.x;
                try {
                    if (i4 == 0) {
                        d26.N(objB2);
                        do {
                            value2 = n5gVar.getValue();
                            fs5Var2 = (fs5) value2;
                        } while (!n5gVar.i(value2, fs5.a(fs5Var2, ((k0) fs5Var2.a).isEmpty())));
                        d31 d31Var2 = new d31(this, ja3Var2, (byte) 11);
                        zjjVar.x = 1;
                        objB2 = rjiVar.b(woiVar, false, d31Var2, zjjVar);
                        if (objB2 == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (i4 != 1) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(objB2);
                    }
                    fs5VarA2 = (fs5) objB2;
                    break;
                } catch (CancellationException e3) {
                    throw e3;
                } catch (Exception e4) {
                    leg.g0(ef8Var.a, "rail refresh failed", e4);
                    fs5VarA2 = fs5.a((fs5) n5gVar.getValue(), false);
                }
                n5gVar.j(fs5VarA2);
                return woiVar;
        }
    }

    @Override // defpackage.xl5
    public final Object c(ja3 ja3Var) {
        byte b = this.a;
        woi woiVar = woi.a;
        rji rjiVar = this.c;
        n5g n5gVar = this.d;
        switch (b) {
            case 0:
                n5gVar.n(null, new fs5());
                AtomicReference atomicReference = rjiVar.c;
                vdb vdbVar = vdb.v;
                vdbVar.getClass();
                atomicReference.set(vdbVar);
                break;
            default:
                n5gVar.n(null, new fs5());
                AtomicReference atomicReference2 = rjiVar.c;
                vdb vdbVar2 = vdb.v;
                vdbVar2.getClass();
                atomicReference2.set(vdbVar2);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.xl5
    public final Object d(lg0 lg0Var) {
        byte b = this.a;
        ef8 ef8Var = this.b;
        Object obj = this.f;
        switch (b) {
            case 0:
                return new vl5(new yl8((ao8) obj, ef8Var));
            default:
                return new vl5(new xbh((tzj) obj, ef8Var));
        }
    }

    @Override // defpackage.xl5
    public final Object e(lg0 lg0Var) {
        byte b = this.a;
        n5g n5gVar = this.d;
        switch (b) {
            case 0:
                break;
        }
        return ((fs5) n5gVar.getValue()).a;
    }

    public hs8(tzj tzjVar) {
        tzjVar.getClass();
        this.f = tzjVar;
        this.b = new ef8("WetrakrFollowedActivity");
        this.c = new rji(1, 300000L);
        n5g n5gVarA = o5g.a(new fs5());
        this.d = n5gVarA;
        this.e = rn3.s(n5gVarA);
    }
}
