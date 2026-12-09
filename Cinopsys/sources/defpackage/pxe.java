package defpackage;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final class pxe extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ bze y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pxe(bze bzeVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = bzeVar;
    }

    private final Object A(Object obj) {
        boolean z = this.x;
        ja3 ja3Var = null;
        woi woiVar = woi.a;
        if (!z) {
            d26.N(obj);
            this.x = true;
            Object objQ = bv3.q(this, new sec(this.y, ja3Var, (byte) 8));
            jc3 jc3Var = jc3.q;
            if (objQ != jc3Var) {
                objQ = woiVar;
            }
            if (objQ == jc3Var) {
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
    }

    private final Object B(Object obj) {
        boolean z = this.x;
        d26.N(obj);
        n5g n5gVar = this.y.W;
        while (true) {
            Object value = n5gVar.getValue();
            boolean z2 = z;
            if (n5gVar.i(value, nxe.a((nxe) value, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, z2, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -1, -1, 67108855))) {
                return woi.a;
            }
            z = z2;
        }
    }

    private final Object C(Object obj) {
        boolean z = this.x;
        d26.N(obj);
        n5g n5gVar = this.y.W;
        while (true) {
            Object value = n5gVar.getValue();
            boolean z2 = z;
            if (n5gVar.i(value, nxe.a((nxe) value, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, z2, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -1, -1, 67108799))) {
                return woi.a;
            }
            z = z2;
        }
    }

    private final Object E(Object obj) {
        boolean z = this.x;
        d26.N(obj);
        n5g n5gVar = this.y.W;
        while (true) {
            Object value = n5gVar.getValue();
            boolean z2 = z;
            if (n5gVar.i(value, nxe.a((nxe) value, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, z2, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -1, -16777217, 67108863))) {
                return woi.a;
            }
            z = z2;
        }
    }

    private final Object F(Object obj) {
        boolean z = this.x;
        d26.N(obj);
        n5g n5gVar = this.y.W;
        while (true) {
            Object value = n5gVar.getValue();
            boolean z2 = z;
            if (n5gVar.i(value, nxe.a((nxe) value, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, z2, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -1, -33554433, 67108863))) {
                return woi.a;
            }
            z = z2;
        }
    }

    private final Object G(Object obj) {
        boolean z = this.x;
        d26.N(obj);
        n5g n5gVar = this.y.W;
        while (true) {
            Object value = n5gVar.getValue();
            boolean z2 = z;
            if (n5gVar.i(value, nxe.a((nxe) value, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, z2, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -1, -1048577, 67108863))) {
                return woi.a;
            }
            z = z2;
        }
    }

    private final Object H(Object obj) {
        boolean z = this.x;
        d26.N(obj);
        n5g n5gVar = this.y.W;
        while (true) {
            Object value = n5gVar.getValue();
            boolean z2 = z;
            if (n5gVar.i(value, nxe.a((nxe) value, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, z2, false, false, false, null, -1, -1, -1, 65011711))) {
                return woi.a;
            }
            z = z2;
        }
    }

    private final Object I(Object obj) {
        boolean z = this.x;
        d26.N(obj);
        n5g n5gVar = this.y.W;
        while (true) {
            Object value = n5gVar.getValue();
            boolean z2 = z;
            if (n5gVar.i(value, nxe.a((nxe) value, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, z2, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -1073741825, -1, 67108863))) {
                return woi.a;
            }
            z = z2;
        }
    }

    private final Object J(Object obj) {
        boolean z = this.x;
        d26.N(obj);
        n5g n5gVar = this.y.W;
        while (true) {
            Object value = n5gVar.getValue();
            boolean z2 = z;
            if (n5gVar.i(value, nxe.a((nxe) value, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, z2, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -1, -2097153, 67108863))) {
                return woi.a;
            }
            z = z2;
        }
    }

    private final Object K(Object obj) {
        boolean z = this.x;
        ja3 ja3Var = null;
        if (!z) {
            d26.N(obj);
            this.x = true;
            Object objQ = bv3.q(this, new oxe(this.y, ja3Var, (byte) 8));
            jc3 jc3Var = jc3.q;
            if (objQ == jc3Var) {
                return jc3Var;
            }
        } else {
            if (!z) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    private final Object L(Object obj) {
        boolean z = this.x;
        if (!z) {
            d26.N(obj);
            bze bzeVar = this.y;
            x7j x7jVar = bzeVar.h;
            String str = bzeVar.F;
            this.x = true;
            Object objH = x7jVar.h(this, str, true);
            jc3 jc3Var = jc3.q;
            if (objH == jc3Var) {
                return jc3Var;
            }
        } else {
            if (!z) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    private final Object M(Object obj) {
        boolean z = this.x;
        if (!z) {
            d26.N(obj);
            bze bzeVar = this.y;
            lxc lxcVar = bzeVar.k;
            String str = bzeVar.F;
            this.x = true;
            Object objC = lxcVar.C(this, str, true);
            jc3 jc3Var = jc3.q;
            if (objC == jc3Var) {
                return jc3Var;
            }
        } else {
            if (!z) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    private final Object N(Object obj) {
        Object value;
        boolean z = this.x;
        ja3 ja3Var = null;
        bze bzeVar = this.y;
        if (!z) {
            d26.N(obj);
            k62 k62Var = new k62(bzeVar, ja3Var, (byte) 14);
            this.x = true;
            Object objW = bv3.W(4000L, k62Var, this);
            jc3 jc3Var = jc3.q;
            if (objW == jc3Var) {
                return jc3Var;
            }
        } else {
            if (!z) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        n5g n5gVar = bzeVar.W;
        do {
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, nxe.a((nxe) value, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -2049, -1, -1, 67108863)));
        return woi.a;
    }

    private final Object z(Object obj) {
        Object value;
        Object objX;
        Object value2;
        bze bzeVar = this.y;
        n5g n5gVar = bzeVar.W;
        boolean z = this.x;
        if (!z) {
            d26.N(obj);
            do {
                value = n5gVar.getValue();
            } while (!n5gVar.i(value, nxe.a((nxe) value, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, true, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -4194305, -1, -1, 67108863)));
            obi obiVar = bzeVar.f;
            String str = bzeVar.F;
            this.x = true;
            objX = obiVar.x(str, this);
            jc3 jc3Var = jc3.q;
            if (objX == jc3Var) {
                return jc3Var;
            }
        } else {
            if (!z) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
            objX = obj;
        }
        mf9 mf9Var = (mf9) objX;
        do {
            value2 = n5gVar.getValue();
        } while (!n5gVar.i(value2, nxe.a((nxe) value2, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, mf9Var, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -6291457, -1, -1, 67108863)));
        return woi.a;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        bze bzeVar = this.y;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                pxe pxeVar = new pxe(bzeVar, (ja3) obj2, (byte) 0);
                pxeVar.x = zBooleanValue;
                pxeVar.x(woiVar);
                return woiVar;
            case 1:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                pxe pxeVar2 = new pxe(bzeVar, (ja3) obj2, (byte) 1);
                pxeVar2.x = zBooleanValue2;
                pxeVar2.x(woiVar);
                return woiVar;
            case 2:
                boolean zBooleanValue3 = ((Boolean) obj).booleanValue();
                pxe pxeVar3 = new pxe(bzeVar, (ja3) obj2, (byte) 2);
                pxeVar3.x = zBooleanValue3;
                pxeVar3.x(woiVar);
                return woiVar;
            case 3:
                return ((pxe) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 4:
                return ((pxe) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 5:
                return ((pxe) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 6:
                return ((pxe) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 7:
                return ((pxe) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 8:
                return ((pxe) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 9:
                return ((pxe) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 10:
                return ((pxe) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 11:
                return ((pxe) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 12:
                return ((pxe) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return ((pxe) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 14:
                return ((pxe) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 15:
                return ((pxe) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 16:
                return ((pxe) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 17:
                boolean zBooleanValue4 = ((Boolean) obj).booleanValue();
                pxe pxeVar4 = new pxe(bzeVar, (ja3) obj2, (byte) 17);
                pxeVar4.x = zBooleanValue4;
                pxeVar4.x(woiVar);
                return woiVar;
            case 18:
                boolean zBooleanValue5 = ((Boolean) obj).booleanValue();
                pxe pxeVar5 = new pxe(bzeVar, (ja3) obj2, (byte) 18);
                pxeVar5.x = zBooleanValue5;
                pxeVar5.x(woiVar);
                return woiVar;
            case 19:
                boolean zBooleanValue6 = ((Boolean) obj).booleanValue();
                pxe pxeVar6 = new pxe(bzeVar, (ja3) obj2, (byte) 19);
                pxeVar6.x = zBooleanValue6;
                pxeVar6.x(woiVar);
                return woiVar;
            case 20:
                boolean zBooleanValue7 = ((Boolean) obj).booleanValue();
                pxe pxeVar7 = new pxe(bzeVar, (ja3) obj2, (byte) 20);
                pxeVar7.x = zBooleanValue7;
                pxeVar7.x(woiVar);
                return woiVar;
            case 21:
                boolean zBooleanValue8 = ((Boolean) obj).booleanValue();
                pxe pxeVar8 = new pxe(bzeVar, (ja3) obj2, (byte) 21);
                pxeVar8.x = zBooleanValue8;
                pxeVar8.x(woiVar);
                return woiVar;
            case 22:
                boolean zBooleanValue9 = ((Boolean) obj).booleanValue();
                pxe pxeVar9 = new pxe(bzeVar, (ja3) obj2, (byte) 22);
                pxeVar9.x = zBooleanValue9;
                pxeVar9.x(woiVar);
                return woiVar;
            case 23:
                boolean zBooleanValue10 = ((Boolean) obj).booleanValue();
                pxe pxeVar10 = new pxe(bzeVar, (ja3) obj2, (byte) 23);
                pxeVar10.x = zBooleanValue10;
                pxeVar10.x(woiVar);
                return woiVar;
            case 24:
                boolean zBooleanValue11 = ((Boolean) obj).booleanValue();
                pxe pxeVar11 = new pxe(bzeVar, (ja3) obj2, (byte) 24);
                pxeVar11.x = zBooleanValue11;
                pxeVar11.x(woiVar);
                return woiVar;
            case 25:
                return ((pxe) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 26:
                return ((pxe) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 27:
                return ((pxe) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 28:
                return ((pxe) v((ja3) obj2, (hc3) obj)).x(woiVar);
            default:
                return ((pxe) v((ja3) obj2, (hc3) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        bze bzeVar = this.y;
        switch (b) {
            case 0:
                pxe pxeVar = new pxe(bzeVar, ja3Var, (byte) 0);
                pxeVar.x = ((Boolean) obj).booleanValue();
                return pxeVar;
            case 1:
                pxe pxeVar2 = new pxe(bzeVar, ja3Var, (byte) 1);
                pxeVar2.x = ((Boolean) obj).booleanValue();
                return pxeVar2;
            case 2:
                pxe pxeVar3 = new pxe(bzeVar, ja3Var, (byte) 2);
                pxeVar3.x = ((Boolean) obj).booleanValue();
                return pxeVar3;
            case 3:
                return new pxe(bzeVar, ja3Var, (byte) 3);
            case 4:
                return new pxe(bzeVar, ja3Var, (byte) 4);
            case 5:
                return new pxe(bzeVar, ja3Var, (byte) 5);
            case 6:
                return new pxe(bzeVar, ja3Var, (byte) 6);
            case 7:
                return new pxe(bzeVar, ja3Var, (byte) 7);
            case 8:
                return new pxe(bzeVar, ja3Var, (byte) 8);
            case 9:
                return new pxe(bzeVar, ja3Var, (byte) 9);
            case 10:
                return new pxe(bzeVar, ja3Var, (byte) 10);
            case 11:
                return new pxe(bzeVar, ja3Var, (byte) 11);
            case 12:
                return new pxe(bzeVar, ja3Var, (byte) 12);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return new pxe(bzeVar, ja3Var, (byte) 13);
            case 14:
                return new pxe(bzeVar, ja3Var, (byte) 14);
            case 15:
                return new pxe(bzeVar, ja3Var, (byte) 15);
            case 16:
                return new pxe(bzeVar, ja3Var, (byte) 16);
            case 17:
                pxe pxeVar4 = new pxe(bzeVar, ja3Var, (byte) 17);
                pxeVar4.x = ((Boolean) obj).booleanValue();
                return pxeVar4;
            case 18:
                pxe pxeVar5 = new pxe(bzeVar, ja3Var, (byte) 18);
                pxeVar5.x = ((Boolean) obj).booleanValue();
                return pxeVar5;
            case 19:
                pxe pxeVar6 = new pxe(bzeVar, ja3Var, (byte) 19);
                pxeVar6.x = ((Boolean) obj).booleanValue();
                return pxeVar6;
            case 20:
                pxe pxeVar7 = new pxe(bzeVar, ja3Var, (byte) 20);
                pxeVar7.x = ((Boolean) obj).booleanValue();
                return pxeVar7;
            case 21:
                pxe pxeVar8 = new pxe(bzeVar, ja3Var, (byte) 21);
                pxeVar8.x = ((Boolean) obj).booleanValue();
                return pxeVar8;
            case 22:
                pxe pxeVar9 = new pxe(bzeVar, ja3Var, (byte) 22);
                pxeVar9.x = ((Boolean) obj).booleanValue();
                return pxeVar9;
            case 23:
                pxe pxeVar10 = new pxe(bzeVar, ja3Var, (byte) 23);
                pxeVar10.x = ((Boolean) obj).booleanValue();
                return pxeVar10;
            case 24:
                pxe pxeVar11 = new pxe(bzeVar, ja3Var, (byte) 24);
                pxeVar11.x = ((Boolean) obj).booleanValue();
                return pxeVar11;
            case 25:
                return new pxe(bzeVar, ja3Var, (byte) 25);
            case 26:
                return new pxe(bzeVar, ja3Var, (byte) 26);
            case 27:
                return new pxe(bzeVar, ja3Var, (byte) 27);
            case 28:
                return new pxe(bzeVar, ja3Var, (byte) 28);
            default:
                return new pxe(bzeVar, ja3Var, (byte) 29);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object objL;
        String str;
        Object value;
        nxe nxeVarA;
        Object objL2;
        Object value2;
        nxe nxeVarA2;
        Object objG;
        Object value3;
        Object objG2;
        Object value4;
        Object objV;
        Object value5;
        byte b = this.w;
        jc3 jc3Var = jc3.q;
        woi woiVar = woi.a;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        bze bzeVar = this.y;
        switch (b) {
            case 0:
                boolean z = this.x;
                d26.N(obj);
                n5g n5gVar = bzeVar.W;
                while (true) {
                    Object value6 = n5gVar.getValue();
                    boolean z2 = z;
                    if (n5gVar.i(value6, nxe.a((nxe) value6, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, z2, false, false, null, -1, -1, -1, 62914559))) {
                        return woiVar;
                    }
                    z = z2;
                }
                break;
            case 1:
                boolean z3 = this.x;
                d26.N(obj);
                n5g n5gVar2 = bzeVar.W;
                while (true) {
                    Object value7 = n5gVar2.getValue();
                    boolean z4 = z3;
                    if (n5gVar2.i(value7, nxe.a((nxe) value7, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, z4, false, null, -1, -1, -1, 58720255))) {
                        return woiVar;
                    }
                    z3 = z4;
                }
                break;
            case 2:
                boolean z5 = this.x;
                d26.N(obj);
                n5g n5gVar3 = bzeVar.W;
                while (true) {
                    Object value8 = n5gVar3.getValue();
                    boolean z6 = z5;
                    if (n5gVar3.i(value8, nxe.a((nxe) value8, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, z6, null, -1, -1, -1, 50331647))) {
                        return woiVar;
                    }
                    z5 = z6;
                }
                break;
            case 3:
                String str2 = bzeVar.F;
                boolean z7 = this.x;
                try {
                    if (!z7) {
                        d26.N(obj);
                        cd9 cd9Var = bzeVar.n;
                        List listN = bn1.N(str2);
                        this.x = true;
                        objL = cd9Var.l(listN, this);
                        if (objL == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z7) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                        objL = obj;
                    }
                    rb9 rb9Var = (rb9) ((Map) objL).get(str2);
                    if (rb9Var != null && (str = rb9Var.n) != null) {
                        n5g n5gVar4 = bzeVar.W;
                        do {
                            value = n5gVar4.getValue();
                            nxeVarA = (nxe) value;
                            cte cteVar = nxeVarA.d;
                            if (cteVar != null) {
                                nxeVarA = (cteVar.f == null && cteVar.g.isEmpty()) ? nxe.a(nxeVarA, false, false, null, cte.a(cteVar, null, null, null, null, str, bn1.N(str), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -97, 31), null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -9, -1, -1, 67108863) : nxeVarA;
                            }
                        } while (!n5gVar4.i(value, nxeVarA));
                    }
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception unused) {
                }
                return woiVar;
            case 4:
                boolean z8 = this.x;
                if (!z8) {
                    d26.N(obj);
                    this.x = true;
                    if (bzeVar.J(this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z8) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
            case 5:
                boolean z9 = this.x;
                if (!z9) {
                    d26.N(obj);
                    this.x = true;
                    if (bzeVar.F(this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z9) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
            case 6:
                boolean z10 = this.x;
                if (!z10) {
                    d26.N(obj);
                    this.x = true;
                    Object objQ = bv3.q(this, new sec(bzeVar, objArr == true ? 1 : 0, (byte) 8));
                    if (objQ != jc3Var) {
                        objQ = woiVar;
                    }
                    if (objQ == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z10) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
            case 7:
                boolean z11 = this.x;
                if (!z11) {
                    d26.N(obj);
                    this.x = true;
                    if (bzeVar.P(this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z11) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
            case 8:
                String str3 = bzeVar.F;
                boolean z12 = this.x;
                try {
                    if (!z12) {
                        d26.N(obj);
                        cd9 cd9Var2 = bzeVar.n;
                        List listN2 = bn1.N(str3);
                        this.x = true;
                        objL2 = cd9Var2.l(listN2, this);
                        if (objL2 == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z12) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                        objL2 = obj;
                    }
                    rb9 rb9Var2 = (rb9) ((Map) objL2).get(str3);
                    if (rb9Var2 != null) {
                        Boolean bool = bzeVar.G;
                        qh9 qh9VarE0 = uh7.e0(rb9Var2, bool != null ? bool.booleanValue() : false, true);
                        if (qh9VarE0 != null) {
                            cte cteVarC0 = h6e.C0(qh9VarE0);
                            n5g n5gVar5 = bzeVar.W;
                            do {
                                value2 = n5gVar5.getValue();
                                nxeVarA2 = (nxe) value2;
                                if (nxeVarA2.d == null) {
                                    nxeVarA2 = nxe.a(nxeVarA2, false, false, null, cteVarC0, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -11, -1, -1, 67108863);
                                }
                            } while (!n5gVar5.i(value2, nxeVarA2));
                        }
                    }
                } catch (CancellationException e2) {
                    throw e2;
                } catch (Exception unused2) {
                }
                return woiVar;
            case 9:
                boolean z13 = this.x;
                if (!z13) {
                    d26.N(obj);
                    w73 w73VarE = bzeVar.e();
                    String str4 = bzeVar.F;
                    wh9 wh9Var = wh9.u;
                    this.x = true;
                    objG = w73VarE.g(str4, wh9Var, this);
                    if (objG == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z13) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objG = obj;
                }
                id9 id9Var = (id9) objG;
                n5g n5gVar6 = bzeVar.W;
                do {
                    value3 = n5gVar6.getValue();
                } while (!n5gVar6.i(value3, nxe.a((nxe) value3, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, id9Var, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -1, -1, 67102719)));
                return woiVar;
            case 10:
                n5g n5gVar7 = bzeVar.W;
                boolean z14 = this.x;
                if (!z14) {
                    d26.N(obj);
                    w73 w73VarE2 = bzeVar.e();
                    cte cteVar2 = ((nxe) n5gVar7.getValue()).d;
                    Integer numW = cteVar2 != null ? h7e.W(cteVar2) : null;
                    String str5 = bzeVar.F;
                    this.x = true;
                    objG2 = w73VarE2.G(str5, numW, this);
                    if (objG2 == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z14) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objG2 = obj;
                }
                nx4 nx4Var = (nx4) objG2;
                do {
                    value4 = n5gVar7.getValue();
                } while (!n5gVar7.i(value4, nxe.a((nxe) value4, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, nx4Var, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -32769, -33, -1, 67108863)));
                return woiVar;
            case 11:
                boolean z15 = this.x;
                if (!z15) {
                    d26.N(obj);
                    sv2 sv2Var = bzeVar.U;
                    this.x = true;
                    if (sv2Var.C(this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z15) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
            case 12:
                return z(obj);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                boolean z16 = this.x;
                if (!z16) {
                    d26.N(obj);
                    this.x = true;
                    if (bzeVar.P(this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z16) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
            case 14:
                boolean z17 = this.x;
                if (!z17) {
                    d26.N(obj);
                    this.x = true;
                    if (bzeVar.J(this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z17) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
            case 15:
                boolean z18 = this.x;
                if (!z18) {
                    d26.N(obj);
                    this.x = true;
                    if (bzeVar.F(this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z18) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
            case 16:
                return A(obj);
            case 17:
                return B(obj);
            case 18:
                return C(obj);
            case 19:
                return E(obj);
            case 20:
                return F(obj);
            case 21:
                return G(obj);
            case 22:
                return H(obj);
            case 23:
                return I(obj);
            case 24:
                return J(obj);
            case 25:
                return K(obj);
            case 26:
                return L(obj);
            case 27:
                return M(obj);
            case 28:
                return N(obj);
            default:
                boolean z19 = this.x;
                if (!z19) {
                    d26.N(obj);
                    xrb xrbVar = bzeVar.w.b;
                    this.x = true;
                    objV = bf3.v(xrbVar, this);
                    if (objV == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z19) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objV = obj;
                }
                if (((Boolean) objV).booleanValue()) {
                    n5g n5gVar8 = bzeVar.W;
                    do {
                        value5 = n5gVar8.getValue();
                    } while (!n5gVar8.i(value5, nxe.a((nxe) value5, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, true, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -1, -1, 67108847)));
                } else {
                    i53.A(e9e.r(bzeVar), null, null, new wxe(bzeVar, objArr2 == true ? 1 : 0, (byte) 2), 3);
                }
                return woiVar;
        }
    }
}
