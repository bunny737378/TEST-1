package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final class au7 extends ojg implements ut5 {
    public final /* synthetic */ pzi A;
    public final /* synthetic */ byte w;
    public boolean x;
    public int y;
    public final /* synthetic */ boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public au7(int i, ja3 ja3Var, wzd wzdVar, boolean z) {
        super(2, ja3Var);
        this.w = (byte) 3;
        this.A = wzdVar;
        this.z = z;
        this.y = i;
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
        return ((au7) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        boolean z = this.z;
        pzi pziVar = this.A;
        switch (b) {
            case 0:
                return new au7(z, (bu7) pziVar, ja3Var);
            case 1:
                return new au7((igb) pziVar, this.y, this.z, ja3Var, (byte) 1);
            case 2:
                return new au7((vgb) pziVar, this.y, this.z, ja3Var, (byte) 2);
            default:
                return new au7(this.y, ja3Var, (wzd) pziVar, z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v9, types: [int] */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object value;
        xt7 xt7Var;
        Object value2;
        Object value3;
        Object objQ;
        Object value4;
        Object value5;
        xt7 xt7Var2;
        mx6 mx6Var;
        ArrayList arrayList;
        Object objV;
        String strB;
        ea8 ea8Var;
        Object value6;
        byte b = this.w;
        boolean z = this.z;
        woi woiVar = woi.a;
        int i = "call to 'resume' before 'invoke' with coroutine";
        jc3 jc3Var = jc3.q;
        pzi pziVar = this.A;
        switch (b) {
            case 0:
                bu7 bu7Var = (bu7) pziVar;
                String str = bu7Var.c;
                n5g n5gVar = bu7Var.e;
                boolean z2 = this.x;
                try {
                    if (!z2) {
                        d26.N(obj);
                        if (z) {
                            bu7Var.g = 1;
                            do {
                                value4 = n5gVar.getValue();
                            } while (!n5gVar.i(value4, xt7.a((xt7) value4, dvf.t, true, false, true, false, false, false, 4)));
                        } else {
                            do {
                                value3 = n5gVar.getValue();
                            } while (!n5gVar.i(value3, xt7.a((xt7) value3, null, false, true, false, false, false, false, 59)));
                        }
                        int i2 = bu7Var.g;
                        ixb ixbVar = bu7Var.b;
                        this.y = i2;
                        this.x = true;
                        objQ = ixbVar.f().q(i2, 30, this, str);
                        i = i2;
                        if (objQ == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z2) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        int i3 = this.y;
                        d26.N(obj);
                        objQ = obj;
                        i = i3;
                    }
                    z2b z2bVar = (z2b) objQ;
                    do {
                        value5 = n5gVar.getValue();
                        xt7Var2 = (xt7) value5;
                        mx6 mx6Var2 = xt7Var2.a;
                        HashSet hashSet = new HashSet();
                        Iterator<E> it = mx6Var2.iterator();
                        while (it.hasNext()) {
                            hashSet.add(((ka4) it.next()).a);
                        }
                        mx6Var = xt7Var2.a;
                        Iterable iterable = (Iterable) z2bVar.a;
                        arrayList = new ArrayList();
                        for (Object obj2 : iterable) {
                            if (!hashSet.contains(((ka4) obj2).a)) {
                                arrayList.add(obj2);
                            }
                        }
                    } while (!n5gVar.i(value5, xt7.a(xt7Var2, ayc.h0(ql2.f1(mx6Var, arrayList)), false, false, z2bVar.b.b(), false, false, false, 112)));
                    bu7Var.g = i + 1;
                    return woiVar;
                } catch (dyb unused) {
                    do {
                        value2 = n5gVar.getValue();
                    } while (!n5gVar.i(value2, xt7.a((xt7) value2, null, false, false, false, true, false, false, 97)));
                    return woiVar;
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception e2) {
                    leg.g0(bu7Var.d.a, tb2.n("Failed to load liked lists for ", str, " (page ", i, ")"), e2);
                    do {
                        value = n5gVar.getValue();
                        xt7Var = (xt7) value;
                    } while (!n5gVar.i(value, z ? xt7.a(xt7Var, null, false, false, false, false, true, false, 93) : xt7.a(xt7Var, null, false, false, false, false, false, true, 59)));
                    return woiVar;
                }
            case 1:
                boolean z3 = this.x;
                if (z3) {
                    if (z3) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                yia yiaVar = ((igb) pziVar).g;
                int i4 = this.y;
                gu3 gu3Var = gu3.a;
                long jA = gu3.A();
                this.x = true;
                return yiaVar.i(i4, this.z, jA, this) == jc3Var ? jc3Var : woiVar;
            case 2:
                boolean z4 = this.x;
                if (z4) {
                    if (z4) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                yia yiaVar2 = ((vgb) pziVar).g;
                int i5 = this.y;
                gu3 gu3Var2 = gu3.a;
                long jA2 = gu3.A();
                this.x = true;
                return yiaVar2.i(i5, this.z, jA2, this) == jc3Var ? jc3Var : woiVar;
            default:
                int i6 = this.y;
                wzd wzdVar = (wzd) pziVar;
                n5g n5gVar2 = wzdVar.z;
                boolean z5 = this.x;
                if (z5) {
                    if (z5) {
                        d26.N(obj);
                        objV = obj;
                    } else {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                d26.N(obj);
                xrb xrbVar = wzdVar.q.c;
                this.x = true;
                objV = bf3.v(xrbVar, this);
                if (objV == jc3Var) {
                    return jc3Var;
                }
                sud sudVar = ((tyd) n5gVar2.getValue()).g;
                int iOrdinal = ((ws3) objV).ordinal();
                if (iOrdinal == 0) {
                    if (z) {
                        gu3 gu3Var3 = gu3.a;
                        wzdVar.y(i6, gu3.B(), false);
                        return woiVar;
                    }
                    gu3 gu3Var4 = gu3.a;
                    wzdVar.g(i6, gu3.B(), false);
                    return woiVar;
                }
                if (iOrdinal != 1) {
                    if (iOrdinal != 2) {
                        qp3.c();
                        return null;
                    }
                    do {
                        value6 = n5gVar2.getValue();
                    } while (!n5gVar2.i(value6, tyd.a((tyd) value6, false, 0, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, 0, 0, null, null, null, null, null, 0, null, false, 0, null, false, false, true, false, this.z, false, false, null, false, null, null, null, false, false, false, null, false, null, null, false, false, false, null, false, null, false, false, null, false, null, null, false, false, false, null, null, false, null, null, null, false, false, 0, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, null, null, false, -1, -21, 536870911)));
                    return woiVar;
                }
                if (sudVar == null || (ea8Var = sudVar.i) == null) {
                    gu3 gu3Var5 = gu3.a;
                    strB = gu3.B();
                } else {
                    strB = ea8Var.toString();
                }
                if (z) {
                    wzdVar.y(i6, strB, true);
                    return woiVar;
                }
                wzdVar.g(i6, strB, true);
                return woiVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ au7(pzi pziVar, int i, boolean z, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.A = pziVar;
        this.y = i;
        this.z = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public au7(boolean z, bu7 bu7Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 0;
        this.z = z;
        this.A = bu7Var;
    }
}
