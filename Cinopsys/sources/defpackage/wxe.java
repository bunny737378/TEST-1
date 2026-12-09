package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class wxe extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ Object y;
    public final /* synthetic */ bze z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wxe(bze bzeVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = bzeVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((wxe) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 1:
                return ((wxe) v((ja3) obj2, (qxe) obj)).x(woiVar);
            case 2:
                return ((wxe) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 3:
                return ((wxe) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 4:
                return ((wxe) v((ja3) obj2, (tx4) obj)).x(woiVar);
            case 5:
                return ((wxe) v((ja3) obj2, (tx4) obj)).x(woiVar);
            default:
                return ((wxe) v((ja3) obj2, (tx4) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        bze bzeVar = this.z;
        switch (b) {
            case 0:
                wxe wxeVar = new wxe(bzeVar, ja3Var, (byte) 0);
                wxeVar.y = obj;
                return wxeVar;
            case 1:
                wxe wxeVar2 = new wxe(bzeVar, ja3Var, (byte) 1);
                wxeVar2.y = obj;
                return wxeVar2;
            case 2:
                wxe wxeVar3 = new wxe(bzeVar, ja3Var, (byte) 2);
                wxeVar3.y = obj;
                return wxeVar3;
            case 3:
                wxe wxeVar4 = new wxe(bzeVar, ja3Var, (byte) 3);
                wxeVar4.y = obj;
                return wxeVar4;
            case 4:
                wxe wxeVar5 = new wxe(bzeVar, ja3Var, (byte) 4);
                wxeVar5.y = obj;
                return wxeVar5;
            case 5:
                wxe wxeVar6 = new wxe(bzeVar, ja3Var, (byte) 5);
                wxeVar6.y = obj;
                return wxeVar6;
            default:
                wxe wxeVar7 = new wxe(bzeVar, ja3Var, (byte) 6);
                wxeVar7.y = obj;
                return wxeVar7;
        }
    }

    /* JADX WARN: Code duplicated, block: B:127:0x0242 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:147:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x0138  */
    /* JADX WARN: Code duplicated, block: B:74:0x0143 A[LOOP:0: B:74:0x0143->B:76:0x023e, LOOP_START, PHI: r6
      0x0143: PHI (r6v4 boolean) = (r6v3 boolean), (r6v5 boolean) binds: [B:73:0x0141, B:76:0x023e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:76:0x023e A[LOOP:0: B:74:0x0143->B:76:0x023e, LOOP_END] */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object acdVar;
        Object value;
        Object value2;
        Object objA;
        boolean z;
        Object value3;
        boolean z2;
        wxe wxeVar = this;
        byte b = wxeVar.w;
        Object obj2 = woi.a;
        bze bzeVar = wxeVar.z;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                n5g n5gVar = bzeVar.W;
                boolean z3 = wxeVar.x;
                try {
                    if (!z3) {
                        d26.N(obj);
                        while (true) {
                            Object value4 = n5gVar.getValue();
                            if (n5gVar.i(value4, nxe.a((nxe) value4, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, true, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -1, -1, 67108859))) {
                                cte cteVar = ((nxe) n5gVar.getValue()).d;
                                kfa kfaVar = bzeVar.o;
                                String str = bzeVar.F;
                                boolean z4 = ((nxe) n5gVar.getValue()).k0;
                                Integer numW = cteVar != null ? h7e.W(cteVar) : null;
                                String strW0 = cteVar != null ? bzeVar.w0(cteVar) : null;
                                Integer num = cteVar != null ? cteVar.c : null;
                                String strP = cteVar != null ? h7e.P(cteVar) : null;
                                wxeVar.y = null;
                                wxeVar.x = true;
                                if (kfa.m(kfaVar, str, z4, numW, strW0, num, strP, wxeVar, 4) == jc3Var) {
                                    return jc3Var;
                                }
                            } else {
                                wxeVar = this;
                            }
                        }
                    } else {
                        if (!z3) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    acdVar = obj2;
                } catch (Throwable th) {
                    acdVar = new acd(th);
                }
                if (!(acdVar instanceof acd)) {
                    do {
                        value2 = n5gVar.getValue();
                    } while (!n5gVar.i(value2, nxe.a((nxe) value2, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -1, -1, 67108858)));
                }
                if (dcd.a(acdVar) == null) {
                    return obj2;
                }
                do {
                    value = n5gVar.getValue();
                } while (!n5gVar.i(value, nxe.a((nxe) value, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -1, -1, 67108859)));
                return obj2;
            case 1:
                n5g n5gVar2 = bzeVar.W;
                String str2 = bzeVar.F;
                qxe qxeVar = (qxe) wxeVar.y;
                boolean z5 = wxeVar.x;
                if (!z5) {
                    d26.N(obj);
                    int i = qxeVar.f;
                    v4c v4cVar = qxeVar.a;
                    if (i > 0 && v4cVar == v4c.u && qxeVar.c && !qxeVar.d) {
                        z6c z6cVar = bzeVar.y;
                        List listN = bn1.N(str2);
                        boolean z6 = qxeVar.b;
                        wxeVar.y = null;
                        wxeVar.x = true;
                        objA = z6cVar.g.a(z6cVar.d, listN, z6, v4cVar, wxeVar);
                        if (objA == jc3Var) {
                            return jc3Var;
                        }
                    }
                    if (((nxe) n5gVar2.getValue()).p0 != z) {
                        return obj2;
                    }
                    while (true) {
                        value3 = n5gVar2.getValue();
                        z2 = z;
                        if (!n5gVar2.i(value3, nxe.a((nxe) value3, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, z2, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -1, -9, 67108863))) {
                            return obj2;
                        }
                        z = z2;
                    }
                } else {
                    if (!z5) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objA = obj;
                }
                z = ((Map) objA).get(str2) == null;
                if (((nxe) n5gVar2.getValue()).p0 != z) {
                    return obj2;
                }
                while (true) {
                    value3 = n5gVar2.getValue();
                    z2 = z;
                    if (!n5gVar2.i(value3, nxe.a((nxe) value3, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, z2, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -1, -9, 67108863))) {
                        return obj2;
                    }
                    z = z2;
                }
                break;
            case 2:
                boolean z7 = wxeVar.x;
                try {
                    if (!z7) {
                        d26.N(obj);
                        ll2 ll2Var = bzeVar.j;
                        String str3 = bzeVar.F;
                        wxeVar.y = null;
                        wxeVar.x = true;
                        if (ll2Var.g(wxeVar, str3, true) == jc3Var) {
                            obj2 = jc3Var;
                        }
                    } else {
                        if (!z7) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    return obj2;
                } catch (Throwable unused) {
                    return obj2;
                }
            case 3:
                boolean z8 = wxeVar.x;
                try {
                    if (!z8) {
                        d26.N(obj);
                        k65 k65Var = bzeVar.i;
                        String str4 = bzeVar.F;
                        wxeVar.y = null;
                        wxeVar.x = true;
                        if (k65Var.o(wxeVar, str4, true) == jc3Var) {
                            obj2 = jc3Var;
                        }
                    } else {
                        if (!z8) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    return obj2;
                } catch (Throwable unused2) {
                    return obj2;
                }
            case 4:
                tx4 tx4Var = (tx4) wxeVar.y;
                boolean z9 = wxeVar.x;
                if (z9) {
                    if (z9) {
                        d26.N(obj);
                        return obj2;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                w6j w6jVar = bzeVar.l;
                String str5 = tx4Var.a;
                int i2 = tx4Var.b;
                int i3 = tx4Var.c;
                wxeVar.y = null;
                wxeVar.x = true;
                return w6jVar.G(str5, i2, i3, true, wxeVar) == jc3Var ? jc3Var : obj2;
            case 5:
                tx4 tx4Var2 = (tx4) wxeVar.y;
                boolean z10 = wxeVar.x;
                if (z10) {
                    if (z10) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                w6j w6jVar2 = bzeVar.l;
                String str6 = tx4Var2.a;
                int i4 = tx4Var2.b;
                int i5 = tx4Var2.c;
                wxeVar.y = null;
                wxeVar.x = true;
                Enum enumH = w6jVar2.h(i4, i5, wxeVar, str6);
                return enumH == jc3Var ? jc3Var : enumH;
            default:
                tx4 tx4Var3 = (tx4) wxeVar.y;
                boolean z11 = wxeVar.x;
                if (z11) {
                    if (z11) {
                        d26.N(obj);
                        return obj2;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                lxc lxcVar = bzeVar.k;
                String str7 = tx4Var3.a;
                int i6 = tx4Var3.b;
                int i7 = tx4Var3.c;
                wxeVar.y = null;
                wxeVar.x = true;
                return lxcVar.y(str7, i6, i7, true, wxeVar) == jc3Var ? jc3Var : obj2;
        }
    }
}
