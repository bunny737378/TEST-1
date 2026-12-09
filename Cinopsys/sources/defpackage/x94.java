package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final class x94 extends ojg implements ut5 {
    public final /* synthetic */ tv1 A;
    public final /* synthetic */ String B;
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ Object y;
    public final /* synthetic */ ea4 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x94(ea4 ea4Var, String str, tv1 tv1Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 0;
        this.z = ea4Var;
        this.B = str;
        this.A = tv1Var;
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
        }
        return ((x94) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                x94 x94Var = new x94(this.z, this.B, this.A, ja3Var);
                x94Var.y = obj;
                return x94Var;
            case 1:
                x94 x94Var2 = new x94(this.z, this.A, this.B, ja3Var, (byte) 1);
                x94Var2.y = obj;
                return x94Var2;
            default:
                x94 x94Var3 = new x94(this.z, this.A, this.B, ja3Var, (byte) 2);
                x94Var3.y = obj;
                return x94Var3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:173:0x017a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:178:0x0335 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0174 A[LOOP:0: B:22:0x0062->B:37:0x0174, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:81:0x032f A[LOOP:2: B:66:0x021b->B:81:0x032f, LOOP_END] */
    @Override // defpackage.bd1
    public final Object x(Object obj) throws Throwable {
        Object acdVar;
        woi woiVar;
        String str;
        u94 u94VarA;
        mx6 mx6VarH0;
        woi woiVar2;
        int i;
        String str2;
        int i2;
        ww1 ww1Var;
        ArrayList arrayList;
        Object objI;
        Object acdVar2;
        Object value;
        u94 u94VarA2;
        mx6 mx6Var;
        Object objG;
        Object acdVar3;
        Object value2;
        u94 u94VarA3;
        mx6 mx6Var2;
        Object objG2;
        byte b = this.w;
        woi woiVar3 = woi.a;
        int i3 = 2;
        jc3 jc3Var = jc3.q;
        int i4 = 1;
        ea4 ea4Var = this.z;
        tv1 tv1Var = this.A;
        switch (b) {
            case 0:
                boolean z = this.x;
                String str3 = this.B;
                try {
                    if (!z) {
                        d26.N(obj);
                        y84 y84VarJ = ea4Var.j();
                        this.y = null;
                        this.x = true;
                        objI = y84VarJ.i(str3, tv1Var, this);
                        if (objI == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                        objI = obj;
                    }
                    acdVar = (String) objI;
                    break;
                } catch (Throwable th) {
                    acdVar = new acd(th);
                }
                if (acdVar instanceof acd) {
                    acdVar = null;
                }
                String str4 = (String) acdVar;
                if (str4 == null || xcg.X0(str4)) {
                    woiVar = woiVar3;
                } else {
                    n5g n5gVar = ea4Var.h;
                    while (true) {
                        Object value3 = n5gVar.getValue();
                        u94 u94Var = (u94) value3;
                        int iOrdinal = tv1Var.ordinal();
                        if (iOrdinal == 0) {
                            woiVar = woiVar3;
                            str = str4;
                            mx6 mx6Var3 = u94Var.e;
                            u94VarA = u94.a(u94Var, null, null, null, null, mx6Var3 != null ? ea4.q(mx6Var3, str3, str) : null, null, null, false, false, null, null, null, null, null, null, null, null, null, null, false, null, null, null, false, null, false, null, null, null, 2147483631);
                        } else if (iOrdinal == i4) {
                            woiVar = woiVar3;
                            str = str4;
                            mx6 mx6Var4 = u94Var.f;
                            u94VarA = u94.a(u94Var, null, null, null, null, null, mx6Var4 != null ? ea4.q(mx6Var4, str3, str) : null, null, false, false, null, null, null, null, null, null, null, null, null, null, false, null, null, null, false, null, false, null, null, null, 2147483615);
                        } else {
                            if (iOrdinal != i3) {
                                qp3.c();
                                return null;
                            }
                            mx6<xw1> mx6Var5 = u94Var.g;
                            if (mx6Var5 != null) {
                                int i5 = 10;
                                ArrayList arrayList2 = new ArrayList(rl2.t0(mx6Var5, 10));
                                for (xw1 xw1Var : mx6Var5) {
                                    mx6 mx6Var6 = xw1Var.b;
                                    if (mx6Var6 != null && mx6Var6.isEmpty()) {
                                        woiVar2 = woiVar3;
                                        i = i5;
                                        str2 = str4;
                                    }
                                    Iterator<E> it = mx6Var6.iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            woiVar2 = woiVar3;
                                            i = i5;
                                            str2 = str4;
                                        }
                                        cw1 cw1Var = (cw1) it.next();
                                        if (e77.i(cw1Var.a, str3) && cw1Var.h == null) {
                                            ww1 ww1Var2 = xw1Var.a;
                                            mx6<cw1> mx6Var7 = xw1Var.b;
                                            ArrayList arrayList3 = new ArrayList(rl2.t0(mx6Var7, i5));
                                            for (cw1 cw1Var2 : mx6Var7) {
                                                if (e77.i(cw1Var2.a, str3) && cw1Var2.h == null) {
                                                    String str5 = cw1Var2.a;
                                                    ww1 ww1Var3 = ww1Var2;
                                                    Integer num = cw1Var2.b;
                                                    ArrayList arrayList4 = arrayList3;
                                                    String str6 = cw1Var2.c;
                                                    Integer num2 = cw1Var2.d;
                                                    String str7 = cw1Var2.e;
                                                    String str8 = cw1Var2.f;
                                                    String str9 = cw1Var2.g;
                                                    String str10 = cw1Var2.i;
                                                    String str11 = cw1Var2.j;
                                                    Double d = cw1Var2.k;
                                                    Integer num3 = cw1Var2.l;
                                                    Integer num4 = cw1Var2.m;
                                                    String str12 = cw1Var2.n;
                                                    List list = cw1Var2.o;
                                                    List list2 = cw1Var2.p;
                                                    str5.getClass();
                                                    str6.getClass();
                                                    str10.getClass();
                                                    str11.getClass();
                                                    list.getClass();
                                                    ww1Var = ww1Var3;
                                                    arrayList = arrayList4;
                                                    i2 = 10;
                                                    cw1Var2 = new cw1(str5, num, str6, num2, str7, str8, str9, str4, str10, str11, d, num3, num4, str12, list, list2);
                                                } else {
                                                    i2 = i5;
                                                    ww1Var = ww1Var2;
                                                    arrayList = arrayList3;
                                                }
                                                arrayList.add(cw1Var2);
                                                ww1Var2 = ww1Var;
                                                arrayList3 = arrayList;
                                                i5 = i2;
                                                str4 = str4;
                                                woiVar3 = woiVar3;
                                            }
                                            woiVar2 = woiVar3;
                                            i = i5;
                                            str2 = str4;
                                            xw1Var = new xw1(ww1Var2, ayc.h0(arrayList3));
                                        }
                                        i5 = i5;
                                        str4 = str4;
                                        woiVar3 = woiVar3;
                                        break;
                                        break;
                                    }
                                    break;
                                    arrayList2.add(xw1Var);
                                    i5 = i;
                                    str4 = str2;
                                    woiVar3 = woiVar2;
                                }
                                woiVar = woiVar3;
                                str = str4;
                                mx6VarH0 = ayc.h0(arrayList2);
                            } else {
                                woiVar = woiVar3;
                                str = str4;
                                mx6VarH0 = null;
                            }
                            u94VarA = u94.a(u94Var, null, null, null, null, null, null, mx6VarH0, false, false, null, null, null, null, null, null, null, null, null, null, false, null, null, null, false, null, false, null, null, null, 2147483583);
                        }
                        if (!n5gVar.i(value3, u94VarA)) {
                            str4 = str;
                            woiVar3 = woiVar;
                            i3 = 2;
                            i4 = 1;
                        }
                    }
                }
                return woiVar;
            case 1:
                n5g n5gVar2 = ea4Var.h;
                boolean z2 = this.x;
                String str13 = this.B;
                try {
                    if (z2) {
                        if (z2) {
                            d26.N(obj);
                            objG = obj;
                        } else {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                        }
                        return null;
                    }
                    d26.N(obj);
                    this.y = null;
                    this.x = true;
                    objG = ea4Var.g(tv1Var, str13, 14, this);
                    if (objG == jc3Var) {
                        return jc3Var;
                    }
                    acdVar2 = (iji) objG;
                    break;
                } catch (Throwable th2) {
                    acdVar2 = new acd(th2);
                }
                if (!(acdVar2 instanceof acd)) {
                    iji ijiVar = (iji) acdVar2;
                    mx6 mx6Var8 = (mx6) ijiVar.q;
                    mx6 mx6Var9 = (mx6) ijiVar.t;
                    String str14 = (String) ijiVar.u;
                    while (true) {
                        Object value4 = n5gVar2.getValue();
                        u94 u94Var2 = (u94) value4;
                        fw1 fw1Var = ea4Var.l() ? new fw1(58, str13, null, ea4Var.f(str13), false) : new fw1(53, null, str14, false, ea4Var.e(str14));
                        int iOrdinal2 = tv1Var.ordinal();
                        if (iOrdinal2 != 0) {
                            if (iOrdinal2 == 1) {
                                mx6Var9 = mx6Var9;
                                mx6Var = mx6Var8;
                                u94VarA2 = u94.a(u94Var2, null, null, null, null, null, mx6Var, null, false, false, null, null, fw1Var, null, null, null, null, null, null, null, false, null, null, null, false, null, false, null, null, null, 2147481439);
                            } else {
                                if (iOrdinal2 != 2) {
                                    qp3.c();
                                    return null;
                                }
                                u94VarA2 = u94.a(u94Var2, null, null, null, null, null, null, mx6Var9, false, false, null, null, null, fw1Var, null, null, null, null, null, null, false, null, null, null, false, null, false, null, null, null, 2147479359);
                            }
                            if (!n5gVar2.i(value4, u94VarA2)) {
                                mx6Var9 = mx6Var9;
                                mx6Var8 = mx6Var;
                            }
                        } else {
                            u94VarA2 = u94.a(u94Var2, null, null, null, null, mx6Var8, null, null, false, false, null, fw1Var, null, null, null, null, null, null, null, null, false, null, null, null, false, null, false, null, null, null, 2147482479);
                        }
                        mx6Var = mx6Var8;
                        if (!n5gVar2.i(value4, u94VarA2)) {
                            mx6Var9 = mx6Var9;
                            mx6Var8 = mx6Var;
                        }
                    }
                }
                Throwable thA = dcd.a(acdVar2);
                if (thA == null) {
                    return woiVar3;
                }
                if (thA instanceof CancellationException) {
                    throw thA;
                }
                do {
                    value = n5gVar2.getValue();
                } while (!n5gVar2.i(value, u94.a((u94) value, null, null, null, null, null, null, null, false, false, gk7.L(thA), null, null, null, null, null, null, null, null, null, false, null, null, null, false, null, false, null, null, null, 2147483007)));
                return woiVar3;
            default:
                boolean z3 = this.x;
                String str15 = this.B;
                try {
                    if (z3) {
                        if (z3) {
                            d26.N(obj);
                            objG2 = obj;
                        } else {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                        }
                        return null;
                    }
                    d26.N(obj);
                    this.y = null;
                    this.x = true;
                    objG2 = ea4Var.g(tv1Var, str15, 14, this);
                    if (objG2 == jc3Var) {
                        return jc3Var;
                    }
                    acdVar3 = (iji) objG2;
                    break;
                } catch (Throwable th3) {
                    acdVar3 = new acd(th3);
                }
                if (!(acdVar3 instanceof acd)) {
                    iji ijiVar2 = (iji) acdVar3;
                    mx6 mx6Var10 = (mx6) ijiVar2.q;
                    mx6 mx6Var11 = (mx6) ijiVar2.t;
                    String str16 = (String) ijiVar2.u;
                    n5g n5gVar3 = ea4Var.h;
                    while (true) {
                        Object value5 = n5gVar3.getValue();
                        u94 u94Var3 = (u94) value5;
                        fw1 fw1Var2 = ea4Var.l() ? new fw1(58, str15, null, ea4Var.f(str15), false) : new fw1(53, null, str16, false, ea4Var.e(str16));
                        int iOrdinal3 = tv1Var.ordinal();
                        if (iOrdinal3 != 0) {
                            if (iOrdinal3 == 1) {
                                mx6Var11 = mx6Var11;
                                mx6Var2 = mx6Var10;
                                u94VarA3 = u94.a(u94Var3, null, null, null, null, null, mx6Var2, null, false, false, null, null, fw1Var2, null, null, null, null, null, null, null, false, null, null, null, false, null, false, null, null, null, 2147481311);
                            } else {
                                if (iOrdinal3 != 2) {
                                    qp3.c();
                                    return null;
                                }
                                u94VarA3 = u94.a(u94Var3, null, null, null, null, null, null, mx6Var11, false, false, null, null, null, fw1Var2, null, null, null, null, null, null, false, null, null, null, false, null, false, null, null, null, 2147479231);
                            }
                            if (!n5gVar3.i(value5, u94VarA3)) {
                                mx6Var11 = mx6Var11;
                                mx6Var10 = mx6Var2;
                            }
                        } else {
                            u94VarA3 = u94.a(u94Var3, null, null, null, null, mx6Var10, null, null, false, false, null, fw1Var2, null, null, null, null, null, null, null, null, false, null, null, null, false, null, false, null, null, null, 2147482351);
                        }
                        mx6Var2 = mx6Var10;
                        if (!n5gVar3.i(value5, u94VarA3)) {
                            mx6Var11 = mx6Var11;
                            mx6Var10 = mx6Var2;
                        }
                    }
                }
                Throwable thA2 = dcd.a(acdVar3);
                if (thA2 == null) {
                    return woiVar3;
                }
                if (thA2 instanceof CancellationException) {
                    throw thA2;
                }
                n5g n5gVar4 = ea4Var.h;
                do {
                    value2 = n5gVar4.getValue();
                } while (!n5gVar4.i(value2, u94.a((u94) value2, null, null, null, null, null, null, null, false, false, gk7.L(thA2), null, null, null, null, null, null, null, null, null, false, null, null, null, false, null, false, null, null, null, 2147482879)));
                return woiVar3;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x94(ea4 ea4Var, tv1 tv1Var, String str, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = ea4Var;
        this.A = tv1Var;
        this.B = str;
    }
}
