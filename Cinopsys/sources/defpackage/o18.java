package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class o18 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ d28 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o18(d28 d28Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = d28Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((o18) v((ja3) obj2, (iw7) obj)).x(woiVar);
                break;
            case 1:
                ((o18) v((ja3) obj2, (k3b) obj)).x(woiVar);
                break;
            case 2:
                ((o18) v((ja3) obj2, (Set) obj)).x(woiVar);
                break;
            case 3:
                ((o18) v((ja3) obj2, (swf) obj)).x(woiVar);
                break;
            case 4:
                ((o18) v((ja3) obj2, (Set) obj)).x(woiVar);
                break;
            case 5:
                ((o18) v((ja3) obj2, (e28) obj)).x(woiVar);
                break;
            case 6:
                ((o18) v((ja3) obj2, (List) obj)).x(woiVar);
                break;
            case 7:
                ((o18) v((ja3) obj2, (coe) obj)).x(woiVar);
                break;
            default:
                ((o18) v((ja3) obj2, (h18) obj)).x(woiVar);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        d28 d28Var = this.y;
        switch (b) {
            case 0:
                o18 o18Var = new o18(d28Var, ja3Var, (byte) 0);
                o18Var.x = obj;
                return o18Var;
            case 1:
                o18 o18Var2 = new o18(d28Var, ja3Var, (byte) 1);
                o18Var2.x = obj;
                return o18Var2;
            case 2:
                o18 o18Var3 = new o18(d28Var, ja3Var, (byte) 2);
                o18Var3.x = obj;
                return o18Var3;
            case 3:
                o18 o18Var4 = new o18(d28Var, ja3Var, (byte) 3);
                o18Var4.x = obj;
                return o18Var4;
            case 4:
                o18 o18Var5 = new o18(d28Var, ja3Var, (byte) 4);
                o18Var5.x = obj;
                return o18Var5;
            case 5:
                o18 o18Var6 = new o18(d28Var, ja3Var, (byte) 5);
                o18Var6.x = obj;
                return o18Var6;
            case 6:
                o18 o18Var7 = new o18(d28Var, ja3Var, (byte) 6);
                o18Var7.x = obj;
                return o18Var7;
            case 7:
                o18 o18Var8 = new o18(d28Var, ja3Var, (byte) 7);
                o18Var8.x = obj;
                return o18Var8;
            default:
                o18 o18Var9 = new o18(d28Var, ja3Var, (byte) 8);
                o18Var9.x = obj;
                return o18Var9;
        }
    }

    /* JADX WARN: Code duplicated, block: B:131:0x06d3  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object value;
        d18 d18Var;
        int i;
        e28 e28Var;
        boolean z;
        Object obj2;
        Object value2;
        Object value3;
        Object value4;
        Object value5;
        Object value6;
        Object value7;
        Integer num;
        Object value8;
        Object value9;
        byte b = this.w;
        Object obj3 = null;
        d28 d28Var = this.y;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                iw7 iw7Var = (iw7) this.x;
                d26.N(obj);
                n5g n5gVar = d28Var.s;
                do {
                    value = n5gVar.getValue();
                    d18Var = (d18) value;
                    i = iw7Var.b;
                    e28Var = d18Var.a;
                } while (!n5gVar.i(value, d18.a(d18Var, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, false, null, null, null, false, false, false, false, null, 0, false, null, false, false, false, null, null, null, null, false, null, false, null, false, new eq1(dq1.u, i, e28Var != null ? e28Var.d : null, iw7Var.c), null, null, false, false, false, 0, 0, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -1, -257, 7)));
                break;
            case 1:
                k3b k3bVar = (k3b) this.x;
                d26.N(obj);
                wv0 wv0Var = (wv0) k3bVar.q;
                boolean zBooleanValue = ((Boolean) k3bVar.t).booleanValue();
                gw0 gw0Var = d28Var.h;
                n5g n5gVar2 = d28Var.s;
                while (true) {
                    Object value10 = n5gVar2.getValue();
                    d18 d18Var2 = (d18) value10;
                    boolean zG = gw0Var.g(wv0Var, zBooleanValue);
                    boolean zB = gw0Var.b(wv0Var, ty1.u, null);
                    boolean zB2 = gw0Var.b(wv0Var, ty1.E, null);
                    wh9 wh9Var = wh9.t;
                    ty1 ty1Var = ty1.H;
                    boolean z2 = gw0Var.b(wv0Var, ty1Var, wh9Var) || gw0Var.b(wv0Var, ty1Var, wh9.u);
                    g38 g38Var = d28Var.c;
                    wv0 wv0Var2 = g38Var.a;
                    if (g38Var.m()) {
                        z = true;
                    } else {
                        bug bugVar = g38Var.j;
                        bugVar.getClass();
                        wv0Var2.getClass();
                        if (!bugVar.c.b(wv0Var2) || wv0Var2 == wv0.w) {
                            z = true;
                        } else {
                            z = false;
                        }
                    }
                    boolean zB3 = gw0Var.b(wv0Var, ty1.K, null);
                    boolean zB4 = gw0Var.b(wv0Var, ty1.b0, null);
                    boolean zB5 = gw0Var.b(wv0Var, ty1.y0, null);
                    List list = kfa.r;
                    int iG0 = v7h.g0(wv0Var);
                    wh9 wh9Var2 = wh9.w;
                    boolean zB6 = gw0Var.b(wv0Var, ty1.Y, wh9Var2);
                    boolean zB7 = gw0Var.b(wv0Var, ty1.B, wh9Var2);
                    boolean zB8 = gw0Var.b(wv0Var, ty1.l0, wh9Var2);
                    n5g n5gVar3 = n5gVar2;
                    gw0 gw0Var2 = gw0Var;
                    wv0 wv0Var3 = wv0Var;
                    if (!n5gVar3.i(value10, d18.a(d18Var2, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, false, null, null, null, false, false, false, false, null, 0, false, null, false, false, false, null, null, null, null, false, null, false, null, false, null, null, null, false, false, false, 0, 0, false, false, null, wv0Var3, zG, zB, zB6, zB7, zB8, zB2, z2, z, zB3, zB4, false, iG0, zB5, null, null, -1, 1074266111, 6))) {
                        n5gVar2 = n5gVar3;
                        wv0Var = wv0Var3;
                        gw0Var = gw0Var2;
                    }
                    break;
                }
                break;
            case 2:
                Set set = (Set) this.x;
                d26.N(obj);
                n5g n5gVar4 = d28Var.s;
                String str = d28Var.p;
                if (str == null) {
                    e28 e28Var2 = ((d18) n5gVar4.getValue()).a;
                    obj3 = e28Var2 != null ? e28Var2.b : null;
                    if (obj3 != null) {
                        obj2 = obj3;
                    }
                } else {
                    obj2 = str;
                }
                do {
                    value2 = n5gVar4.getValue();
                } while (!n5gVar4.i(value2, d18.a((d18) value2, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, false, null, null, null, false, false, false, false, null, 0, false, null, false, false, false, null, null, null, null, false, null, false, null, false, null, null, null, false, false, false, 0, 0, set.contains(obj2), false, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -1, -65537, 7)));
                break;
            case 3:
                swf swfVar = (swf) this.x;
                d26.N(obj);
                n5g n5gVar5 = d28Var.s;
                do {
                    value3 = n5gVar5.getValue();
                } while (!n5gVar5.i(value3, d18.a((d18) value3, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, q6e.U(swfVar), false, null, null, null, false, false, false, false, null, 0, false, null, false, false, false, null, null, null, null, false, null, false, null, false, null, null, null, false, false, false, 0, 0, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -32769, -1, 7)));
                d28Var.I();
                break;
            case 4:
                Set set2 = (Set) this.x;
                d26.N(obj);
                n5g n5gVar6 = d28Var.s;
                String str2 = d28Var.p;
                if (str2 == null) {
                    e28 e28Var3 = ((d18) n5gVar6.getValue()).a;
                    if (e28Var3 != null) {
                        obj3 = e28Var3.b;
                    }
                } else {
                    obj3 = str2;
                }
                if (obj3 != null) {
                    do {
                        value4 = n5gVar6.getValue();
                    } while (!n5gVar6.i(value4, d18.a((d18) value4, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, false, null, null, null, false, false, false, false, null, 0, false, null, false, false, false, null, null, null, null, false, null, false, null, false, null, null, null, false, set2.contains(obj3), false, 0, 0, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -1, -4097, 7)));
                }
                break;
            case 5:
                e28 e28Var4 = (e28) this.x;
                d26.N(obj);
                n5g n5gVar7 = d28Var.s;
                do {
                    value5 = n5gVar7.getValue();
                } while (!n5gVar7.i(value5, d18.a((d18) value5, e28Var4, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, false, null, null, null, false, false, false, false, null, 0, false, null, false, false, false, null, null, null, null, false, null, false, null, false, null, null, null, false, false, false, 0, 0, false, false, null, null, false, false, false, false, false, false, false, false, false, false, e28Var4 != null && e28Var4.w, 0, false, null, null, -2, -1073741825, 7)));
                if (!d28Var.u && e28Var4 != null) {
                    d28Var.u = true;
                    String str3 = e28Var4.u;
                    if (str3 == null) {
                        str3 = "rank";
                    }
                    c18 c18VarC = d28.C(str3);
                    obj3 = wj7.t(true).contains(c18VarC) ? c18VarC : null;
                    if (obj3 == null) {
                        obj3 = c18.q;
                    }
                    c18 c18Var = obj3;
                    String str4 = e28Var4.v;
                    if (str4 == null) {
                        str4 = "asc";
                    }
                    b18 b18Var = e77.i(str4, "asc") ? b18.q : b18.t;
                    do {
                        value6 = n5gVar7.getValue();
                    } while (!n5gVar7.i(value6, d18.a((d18) value6, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, false, c18Var, b18Var, ayc.h0(wj7.t(true)), false, false, false, false, null, 0, false, null, false, false, false, null, null, null, null, false, null, false, null, false, null, null, null, false, false, false, 0, 0, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -917505, -1, 7)));
                }
                d28Var.I();
                break;
            case 6:
                List<pz7> list2 = (List) this.x;
                d26.N(obj);
                d28 d28Var2 = this.y;
                n5g n5gVar8 = d28Var2.s;
                do {
                    value7 = n5gVar8.getValue();
                } while (!n5gVar8.i(value7, d18.a((d18) value7, null, ayc.h0(list2), null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, false, null, null, null, false, false, false, false, null, 0, false, null, false, false, false, null, null, null, null, false, null, false, null, false, null, null, null, false, false, false, 0, 0, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -6291459, -1, 7)));
                d28Var2.I();
                if (d28Var2.j.i()) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj4 : list2) {
                        if (((pz7) obj4).b == wh9.t) {
                            arrayList.add(obj4);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList();
                    int size = arrayList.size();
                    int i2 = 0;
                    while (true) {
                        Object[] objArr = 0;
                        if (i2 >= size) {
                            Map mapB0 = jk8.b0(arrayList2);
                            zi8 zi8Var = new zi8();
                            for (pz7 pz7Var : list2) {
                                int iOrdinal = pz7Var.b.ordinal();
                                if (iOrdinal == 1) {
                                    Integer num2 = pz7Var.p;
                                    if (num2 != null) {
                                        zi8Var.put(pz7Var.a, Integer.valueOf(num2.intValue()));
                                    }
                                } else if (iOrdinal == 2 || iOrdinal == 3) {
                                    String str5 = pz7Var.u;
                                    if (str5 != null && (num = pz7Var.v) != null) {
                                        zi8Var.put(str5, Integer.valueOf(num.intValue()));
                                    }
                                }
                            }
                            zi8 zi8VarB = zi8Var.b();
                            if (!mapB0.isEmpty() || !zi8VarB.isEmpty()) {
                                p4g p4gVar = d28Var2.x;
                                if (p4gVar != null) {
                                    p4gVar.l(null);
                                }
                                d28Var2.x = i53.A(e9e.r(d28Var2), null, null, new xh((Object) mapB0, (Object) zi8VarB, (Object) d28Var2, (ja3) (objArr == true ? 1 : 0), (byte) 16), 3);
                            }
                            break;
                        } else {
                            Object obj5 = arrayList.get(i2);
                            i2++;
                            pz7 pz7Var2 = (pz7) obj5;
                            Integer num3 = pz7Var2.p;
                            k3b k3bVar2 = num3 != null ? new k3b(pz7Var2.a, Integer.valueOf(num3.intValue())) : null;
                            if (k3bVar2 != null) {
                                arrayList2.add(k3bVar2);
                            }
                        }
                    }
                }
                break;
            case 7:
                coe coeVar = (coe) this.x;
                d26.N(obj);
                n5g n5gVar9 = d28Var.s;
                do {
                    value8 = n5gVar9.getValue();
                } while (!n5gVar9.i(value8, d18.a((d18) value8, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, false, null, null, null, false, false, false, false, null, 0, false, null, false, false, false, null, null, null, null, false, null, false, null, false, null, null, null, false, false, false, 0, 0, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, coeVar, -1, -1, 3)));
                break;
            default:
                h18 h18Var = (h18) this.x;
                d26.N(obj);
                n5g n5gVar10 = d28Var.s;
                do {
                    value9 = n5gVar10.getValue();
                } while (!n5gVar10.i(value9, d18.a((d18) value9, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, false, null, null, null, false, false, false, false, null, 0, false, null, false, false, false, null, h18Var.a, h18Var.b, h18Var.c, false, null, false, null, false, null, null, null, false, false, false, 0, 0, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -1, -8, 7)));
                if (!((d18) n5gVar10.getValue()).p.isEmpty()) {
                    d28Var.I();
                }
                break;
        }
        return woiVar;
    }
}
