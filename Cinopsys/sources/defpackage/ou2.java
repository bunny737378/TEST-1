package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final class ou2 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ cv2 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ou2(cv2 cv2Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = cv2Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Throwable {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((ou2) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 1:
                return ((ou2) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 2:
                return ((ou2) v((ja3) obj2, (hc3) obj)).x(woiVar);
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                ou2 ou2Var = new ou2(this.y, (ja3) obj2, (byte) 3);
                ou2Var.x = zBooleanValue;
                ou2Var.x(woiVar);
                return woiVar;
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        cv2 cv2Var = this.y;
        switch (b) {
            case 0:
                return new ou2(cv2Var, ja3Var, (byte) 0);
            case 1:
                return new ou2(cv2Var, ja3Var, (byte) 1);
            case 2:
                return new ou2(cv2Var, ja3Var, (byte) 2);
            default:
                ou2 ou2Var = new ou2(cv2Var, ja3Var, (byte) 3);
                ou2Var.x = ((Boolean) obj).booleanValue();
                return ou2Var;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Throwable {
        Object value;
        Object value2;
        Object value3;
        Object objR;
        Object value4;
        nu2 nu2Var;
        ArrayList arrayList;
        byte b = this.w;
        jc3 jc3Var = jc3.q;
        woi woiVar = woi.a;
        cv2 cv2Var = this.y;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    bq2 bq2Var = cv2Var.e;
                    this.x = true;
                    Object objA = bq2Var.c.a(this);
                    if (objA != jc3Var) {
                        objA = woiVar;
                    }
                    if (objA == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
            case 1:
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    bq2 bq2Var2 = cv2Var.e;
                    this.x = true;
                    Object objA2 = bq2Var2.a.a(this);
                    if (objA2 != jc3Var) {
                        objA2 = woiVar;
                    }
                    if (objA2 == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                n5g n5gVar = cv2Var.n;
                do {
                    value = n5gVar.getValue();
                } while (!n5gVar.i(value, nu2.a((nu2) value, null, false, false, false, null, null, false, false, null, null, null, null, false, 0, false, null, false, null, null, null, null, null, null, null, null, null, false, null, null, false, false, false, null, null, false, false, null, null, false, false, true, null, 0, -1, 1791)));
                cv2Var.l();
                return woiVar;
            case 2:
                n5g n5gVar2 = cv2Var.n;
                boolean z3 = this.x;
                try {
                    if (!z3) {
                        d26.N(obj);
                        do {
                            value3 = n5gVar2.getValue();
                        } while (!n5gVar2.i(value3, nu2.a((nu2) value3, null, true, false, false, null, null, false, false, null, null, null, null, false, 0, false, null, false, null, null, null, null, null, null, null, null, null, false, null, null, false, false, false, null, null, false, false, null, null, false, false, false, null, 0, -32783, 2047)));
                        this.x = true;
                        objR = ((w1) cv2Var.k()).r(cv2Var.m, ((nu2) n5gVar2.getValue()).e.q, 1, ((nu2) n5gVar2.getValue()).f, this);
                        if (objR == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z3) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                        objR = obj;
                    }
                    dq2 dq2Var = (dq2) objR;
                    do {
                        value4 = n5gVar2.getValue();
                        nu2Var = (nu2) value4;
                        List list = dq2Var.a;
                        HashSet hashSet = new HashSet();
                        arrayList = new ArrayList();
                        for (Object obj2 : list) {
                            if (hashSet.add(new Long(((yth) obj2).a))) {
                                arrayList.add(obj2);
                            }
                        }
                    } while (!n5gVar2.i(value4, nu2.a(nu2Var, ayc.k0(arrayList), false, false, false, null, null, false, false, null, null, null, null, false, 1, dq2Var.b, null, false, null, null, null, null, null, null, null, null, null, false, null, null, false, false, false, null, null, false, false, null, null, false, false, false, null, 0, -24580, 2047)));
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception e2) {
                    do {
                        value2 = n5gVar2.getValue();
                    } while (!n5gVar2.i(value2, nu2.a((nu2) value2, null, false, false, false, null, null, false, false, null, null, null, null, false, 0, false, e2.getMessage(), false, null, null, null, null, null, null, null, null, null, false, null, null, false, false, false, null, null, false, false, null, null, false, false, false, null, 0, -32771, 2047)));
                }
                return woiVar;
            default:
                boolean z4 = this.x;
                d26.N(obj);
                n5g n5gVar3 = cv2Var.n;
                while (true) {
                    Object value5 = n5gVar3.getValue();
                    boolean z5 = z4;
                    if (n5gVar3.i(value5, nu2.a((nu2) value5, null, false, false, false, null, null, false, false, null, null, null, null, false, 0, false, null, z5, null, null, null, null, null, null, null, null, null, false, null, null, false, false, false, null, null, false, false, null, null, false, false, false, null, 0, -65537, 2047))) {
                        return woiVar;
                    }
                    z4 = z5;
                }
                break;
        }
    }
}
