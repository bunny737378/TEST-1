package defpackage;

import android.content.Context;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final class vf2 extends ojg implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ int y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vf2(int i, ja3 ja3Var, o54 o54Var, xs9 xs9Var, y9h y9hVar, z9h z9hVar) {
        super(2, ja3Var);
        this.w = (byte) 1;
        this.z = o54Var;
        this.A = xs9Var;
        this.B = y9hVar;
        this.C = z9hVar;
        this.y = i;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((vf2) v((ja3) obj2, (usb) obj)).x(woiVar);
                return jc3.q;
            case 1:
                return ((vf2) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 2:
                return ((vf2) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 3:
                return ((vf2) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 4:
                return ((vf2) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 5:
                return ((vf2) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 6:
                return ((vf2) v((ja3) obj2, (hc3) obj)).x(woiVar);
            default:
                ((vf2) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.C;
        Object obj3 = this.B;
        Object obj4 = this.A;
        switch (b) {
            case 0:
                vf2 vf2Var = new vf2((p4) obj4, (m1d) obj3, (Context) obj2, this.y, ja3Var);
                vf2Var.z = obj;
                return vf2Var;
            case 1:
                return new vf2(this.y, ja3Var, (o54) this.z, (xs9) obj4, (y9h) obj3, (z9h) obj2);
            case 2:
                vf2 vf2Var2 = new vf2((String) obj4, (List) obj3, this.y, (String) obj2, this.x, ja3Var);
                vf2Var2.z = obj;
                return vf2Var2;
            case 3:
                vf2 vf2Var3 = new vf2((ag2) obj4, (Context) obj2, this.y, obj3, ja3Var, (byte) 3);
                vf2Var3.z = obj;
                return vf2Var3;
            case 4:
                vf2 vf2Var4 = new vf2((ag2) obj4, (Context) obj2, this.y, obj3, ja3Var, (byte) 4);
                vf2Var4.z = obj;
                return vf2Var4;
            case 5:
                return new vf2((w73) this.z, (String) obj4, this.y, (gx4) obj3, (l8a) obj2, ja3Var, (byte) 5);
            case 6:
                return new vf2((yec) this.z, (l1f) obj4, this.y, (Integer) obj3, (oba) obj2, ja3Var, (byte) 6);
            default:
                vf2 vf2Var5 = new vf2(this.x, (String) obj4, (String) obj3, (String) obj2, this.y, ja3Var);
                vf2Var5.z = obj;
                return vf2Var5;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        Object value;
        c8a c8aVarA;
        Integer num;
        Object objW;
        Object value2;
        lcc lccVar;
        Object value3;
        lcc lccVar2;
        byte b = this.w;
        int i = this.y;
        jc3 jc3Var = jc3.q;
        woi woiVar = woi.a;
        Object obj2 = this.C;
        Object obj3 = this.B;
        Object obj4 = this.A;
        List list = null;
        switch (b) {
            case 0:
                usb usbVar = (usb) this.z;
                boolean z = this.x;
                if (z) {
                    if (z) {
                        throw lra.f(obj);
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                p4 p4Var = (p4) obj4;
                n5g n5gVar = (n5g) p4Var.a;
                uf2 uf2Var = new uf2((m1d) obj3, usbVar, p4Var, (Context) obj2, this.y);
                this.z = null;
                this.x = true;
                n5gVar.a(uf2Var, this);
                return jc3Var;
            case 1:
                y9h y9hVar = (y9h) obj3;
                xs9 xs9Var = (xs9) obj4;
                boolean z2 = this.x;
                try {
                    try {
                        if (!z2) {
                            d26.N(obj);
                            l54 l54Var = new l54(this.y, null, (o54) this.z, xs9Var, y9hVar, (z9h) obj2);
                            try {
                                this.x = true;
                                if (bv3.q(this, l54Var) == jc3Var) {
                                    return jc3Var;
                                }
                            } catch (Exception e) {
                                e = e;
                                leg.g0(((o54) this.z).q.a, "reloadMostWatchedPeople failed sort=" + xs9Var + " period=" + y9hVar, e);
                            }
                        } else {
                            if (!z2) {
                                ds.r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            d26.N(obj);
                        }
                        break;
                    } catch (CancellationException unused) {
                    }
                } catch (Exception e2) {
                    e = e2;
                }
                return woiVar;
            case 2:
                bjd bjdVar = (bjd) this.z;
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0((String) obj4);
                try {
                    Iterator it = ((List) obj3).iterator();
                    int i2 = 1;
                    while (it.hasNext()) {
                        jjdVarF0.A(i2, (String) it.next());
                        i2++;
                    }
                    jjdVarF0.A(i + 1, (String) obj2);
                    jjdVarF0.e(i + 2, this.x ? 1L : 0L);
                    ArrayList arrayList = new ArrayList();
                    while (jjdVarF0.Z()) {
                        arrayList.add(new fze(jjdVarF0.L(0), jjdVarF0.isNull(1) ? null : jjdVarF0.L(1)));
                        break;
                    }
                    return arrayList;
                } finally {
                    jjdVarF0.close();
                }
            case 3:
                boolean z3 = this.x;
                if (!z3) {
                    d26.N(obj);
                    hc3 hc3Var = (hc3) this.z;
                    this.x = true;
                    if (((ag2) obj4).c(hc3Var, (Context) obj2, this.y, (Bundle) obj3, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z3) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
            case 4:
                boolean z4 = this.x;
                if (!z4) {
                    d26.N(obj);
                    hc3 hc3Var2 = (hc3) this.z;
                    this.x = true;
                    if (((ag2) obj4).b(hc3Var2, (Context) obj2, this.y, (String) obj3, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z4) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
            case 5:
                boolean z5 = this.x;
                try {
                    if (!z5) {
                        d26.N(obj);
                        Integer num2 = new Integer(((gx4) obj3).a.b);
                        this.x = true;
                        objW = ((w73) this.z).w(i, this, num2, (String) obj4);
                        if (objW == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z5) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                        objW = obj;
                    }
                    list = (List) objW;
                } catch (CancellationException e3) {
                    throw e3;
                } catch (Exception unused2) {
                }
                n5g n5gVar2 = ((l8a) obj2).h;
                do {
                    value = n5gVar2.getValue();
                    c8aVarA = (c8a) value;
                    gx4 gx4Var = c8aVarA.e;
                    if (gx4Var != null && (num = gx4Var.c) != null && num.intValue() == i) {
                        c8aVarA = c8a.a(c8aVarA, null, null, null, null, gx4.a(c8aVarA.e, null, null, ayc.h0(list == null ? mp4.q : list), false, list == null, 7), null, 0, 0, 239);
                    }
                } while (!n5gVar2.i(value, c8aVarA));
                return woiVar;
            case 6:
                l1f l1fVar = (l1f) obj4;
                yec yecVar = (yec) this.z;
                n5g n5gVar3 = yecVar.R;
                boolean z6 = this.x;
                try {
                    if (!z6) {
                        d26.N(obj);
                        do {
                            value3 = n5gVar3.getValue();
                            lccVar2 = (lcc) value3;
                        } while (!n5gVar3.i(value3, lcc.b(lccVar2, false, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, false, false, false, null, null, null, false, null, null, false, null, null, null, null, false, null, null, lccVar2.f0.d(l1fVar.a), null, false, null, 0, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, false, false, false, false, false, false, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, false, null, null, 0, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, -536870913, -1, -1, 7)));
                        fx4 fx4Var = yecVar.x;
                        hx4 hx4VarN = yec.N(l1fVar, i);
                        Integer num3 = (Integer) obj3;
                        Integer num4 = new Integer(num3 != null ? num3.intValue() : ((oba) obj2).b);
                        this.x = true;
                        if (fx4Var.o(hx4VarN, num4, 0, this) == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z6) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                } catch (Exception unused3) {
                }
                do {
                    value2 = n5gVar3.getValue();
                    lccVar = (lcc) value2;
                } while (!n5gVar3.i(value2, lcc.b(lccVar, false, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, false, false, false, null, null, null, false, null, null, false, null, null, null, null, false, null, null, lccVar.f0.l(l1fVar.a), null, false, null, 0, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, false, false, false, false, false, false, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, false, null, null, 0, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, -536870913, -1, -1, 7)));
                return woiVar;
            default:
                bjd bjdVar2 = (bjd) this.z;
                d26.N(obj);
                jjd jjdVarF1 = bjdVar2.f0("\n        UPDATE seasons SET\n            is_in_watchlist = ?,\n            watchlisted_at = ?,\n            last_watched_at = ?\n        WHERE show_backend_id = ? AND season_number = ?\n        ");
                try {
                    jjdVarF1.e(1, this.x ? 1L : 0L);
                    String str = (String) obj4;
                    if (str == null) {
                        jjdVarF1.j(2);
                    } else {
                        jjdVarF1.A(2, str);
                    }
                    String str2 = (String) obj3;
                    if (str2 == null) {
                        jjdVarF1.j(3);
                    } else {
                        jjdVarF1.A(3, str2);
                    }
                    jjdVarF1.A(4, (String) obj2);
                    jjdVarF1.e(5, i);
                    jjdVarF1.Z();
                    return woiVar;
                } finally {
                    jjdVarF1.close();
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vf2(p4 p4Var, m1d m1dVar, Context context, int i, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 0;
        this.A = p4Var;
        this.B = m1dVar;
        this.C = context;
        this.y = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vf2(ag2 ag2Var, Context context, int i, Object obj, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.A = ag2Var;
        this.C = context;
        this.y = i;
        this.B = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vf2(Object obj, Object obj2, int i, Object obj3, Object obj4, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = obj;
        this.A = obj2;
        this.y = i;
        this.B = obj3;
        this.C = obj4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vf2(String str, List list, int i, String str2, boolean z, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 2;
        this.A = str;
        this.B = list;
        this.y = i;
        this.C = str2;
        this.x = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vf2(boolean z, String str, String str2, String str3, int i, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 7;
        this.x = z;
        this.A = str;
        this.B = str2;
        this.C = str3;
        this.y = i;
    }
}
