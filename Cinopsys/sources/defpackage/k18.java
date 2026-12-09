package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class k18 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ d28 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k18(d28 d28Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = d28Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        d28 d28Var = this.y;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((k18) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 1:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                k18 k18Var = new k18(d28Var, (ja3) obj2, (byte) 1);
                k18Var.x = zBooleanValue;
                k18Var.x(woiVar);
                return woiVar;
            case 2:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                k18 k18Var2 = new k18(d28Var, (ja3) obj2, (byte) 2);
                k18Var2.x = zBooleanValue2;
                k18Var2.x(woiVar);
                return woiVar;
            case 3:
                return ((k18) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 4:
                return ((k18) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 5:
                return ((k18) v((ja3) obj2, (hc3) obj)).x(woiVar);
            default:
                return ((k18) v((ja3) obj2, (hc3) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        d28 d28Var = this.y;
        switch (b) {
            case 0:
                return new k18(d28Var, ja3Var, (byte) 0);
            case 1:
                k18 k18Var = new k18(d28Var, ja3Var, (byte) 1);
                k18Var.x = ((Boolean) obj).booleanValue();
                return k18Var;
            case 2:
                k18 k18Var2 = new k18(d28Var, ja3Var, (byte) 2);
                k18Var2.x = ((Boolean) obj).booleanValue();
                return k18Var2;
            case 3:
                return new k18(d28Var, ja3Var, (byte) 3);
            case 4:
                return new k18(d28Var, ja3Var, (byte) 4);
            case 5:
                return new k18(d28Var, ja3Var, (byte) 5);
            default:
                return new k18(d28Var, ja3Var, (byte) 6);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object objK;
        Object value;
        Object objB;
        Object value2;
        byte b = this.w;
        byte b2 = 2;
        jc3 jc3Var = jc3.q;
        woi woiVar = woi.a;
        ja3 ja3Var = null;
        d28 d28Var = this.y;
        switch (b) {
            case 0:
                String str = d28Var.o;
                g38 g38Var = d28Var.c;
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    this.x = true;
                    objK = g38Var.k(str, this);
                    if (objK == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objK = obj;
                }
                String str2 = (String) objK;
                if (str2 != null) {
                    d28Var.r = str2;
                    d28Var.l(str2, false);
                } else {
                    g38Var.getClass();
                    nma nmaVar = g38Var.b;
                    str.getClass();
                    ual.Q(new kh5(new my0(nmaVar.j(str), g38Var, (byte) 9), new o18(d28Var, ja3Var, (byte) 5), (byte) 2), e9e.r(d28Var));
                    ob8 ob8Var = nmaVar.d;
                    ob8Var.getClass();
                    byte b3 = 6;
                    ual.Q(new kh5(di5.b(new p28(jn4.D(ob8Var.a, new String[]{"local_list_items"}, new gb8(str, ob8Var, ja3Var, b2)), (byte) 1), new yq(ja3Var, g38Var, b3)), new o18(d28Var, ja3Var, b3), (byte) 2), e9e.r(d28Var));
                }
                return woiVar;
            case 1:
                boolean z2 = this.x;
                d26.N(obj);
                n5g n5gVar = d28Var.s;
                while (true) {
                    Object value3 = n5gVar.getValue();
                    boolean z3 = z2;
                    if (n5gVar.i(value3, d18.a((d18) value3, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, z3, null, null, null, false, false, false, false, null, 0, false, null, false, false, false, null, null, null, null, false, null, false, null, false, null, null, null, false, false, false, 0, 0, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -65537, -1, 7))) {
                        return woiVar;
                    }
                    z2 = z3;
                }
                break;
            case 2:
                boolean z4 = this.x;
                d26.N(obj);
                n5g n5gVar2 = d28Var.s;
                if (((d18) n5gVar2.getValue()).u != z4) {
                    while (true) {
                        Object value4 = n5gVar2.getValue();
                        boolean z5 = z4;
                        if (n5gVar2.i(value4, d18.a((d18) value4, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, false, null, null, null, z5, false, false, false, null, 0, false, null, false, false, false, null, null, null, null, false, null, false, null, false, null, null, null, false, false, false, 0, 0, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -1048577, -1, 7))) {
                            d28Var.I();
                        } else {
                            z4 = z5;
                        }
                    }
                }
                return woiVar;
            case 3:
                boolean z6 = this.x;
                if (!z6) {
                    d26.N(obj);
                    cpe cpeVar = d28Var.n;
                    this.x = true;
                    if (cpeVar.i(1800000L, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z6) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
            case 4:
                boolean z7 = this.x;
                if (!z7) {
                    d26.N(obj);
                    qwf qwfVar = d28Var.e;
                    this.x = true;
                    if (jn4.E(qwfVar.a, new pse(b2, ja3Var, (byte) 19), this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z7) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
            case 5:
                boolean z8 = this.x;
                if (!z8) {
                    d26.N(obj);
                    this.x = true;
                    if (bf3.p(500L, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z8) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                n5g n5gVar3 = d28Var.s;
                do {
                    value = n5gVar3.getValue();
                } while (!n5gVar3.i(value, d18.a((d18) value, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, false, null, null, null, false, false, false, false, null, 0, false, null, false, false, false, null, null, null, null, false, null, false, null, false, null, null, null, false, false, false, 0, 0, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -4194305, -1, 7)));
                return woiVar;
            default:
                boolean z9 = this.x;
                if (!z9) {
                    d26.N(obj);
                    g38 g38Var2 = d28Var.c;
                    this.x = true;
                    objB = g38Var2.d.b(this);
                    if (objB == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z9) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objB = obj;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : (Iterable) objB) {
                    if (!e77.i(((za8) obj2).b, d28Var.o)) {
                        arrayList.add(obj2);
                    }
                }
                n5g n5gVar4 = d28Var.s;
                do {
                    value2 = n5gVar4.getValue();
                } while (!n5gVar4.i(value2, d18.a((d18) value2, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, false, null, null, null, false, false, false, false, null, 0, false, null, false, false, false, null, null, null, null, false, null, false, ayc.h0(arrayList), false, null, null, null, false, false, false, 0, 0, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -1, -65, 7)));
                return woiVar;
        }
    }
}
