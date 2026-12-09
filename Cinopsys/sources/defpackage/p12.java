package defpackage;

import android.content.Context;
import android.os.Build;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public final class p12 extends ojg implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ byte w;
    public int x;
    public boolean y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p12(int i, v2 v2Var, qx3 qx3Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 3;
        this.x = i;
        this.z = v2Var;
        this.A = qx3Var;
    }

    private final Object A(Object obj) {
        Object value;
        Object value2;
        Object objT;
        Object value3;
        bze bzeVar = (bze) this.z;
        n5g n5gVar = bzeVar.W;
        boolean z = this.y;
        try {
            if (!z) {
                d26.N(obj);
                do {
                    value2 = n5gVar.getValue();
                } while (!n5gVar.i(value2, nxe.a((nxe) value2, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, true, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -131073, -1, 67108863)));
                obi obiVar = bzeVar.f;
                int i = this.x;
                nx4 nx4Var = (nx4) this.A;
                int i2 = nx4Var.e;
                int i3 = nx4Var.a;
                this.y = true;
                objT = i53.T(obiVar.f, new ezd(obiVar, i, i2, i3, null, (byte) 1), this);
                jc3 jc3Var = jc3.q;
                if (objT == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (!z) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                objT = obj;
            }
            zfh zfhVar = (zfh) objT;
            do {
                value3 = n5gVar.getValue();
            } while (!n5gVar.i(value3, nxe.a((nxe) value3, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, zfhVar, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -196609, -1, 67108863)));
        } catch (Exception unused) {
            do {
                value = n5gVar.getValue();
            } while (!n5gVar.i(value, nxe.a((nxe) value, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -131073, -1, 67108863)));
        }
        return woi.a;
    }

    private final Object z(Object obj) {
        Object value;
        p2e p2eVar;
        bre breVar;
        boolean z;
        int i;
        boolean z2;
        tyb tybVar;
        Object objD;
        List list;
        p12 p12Var = this;
        int i2 = p12Var.x;
        pl2 pl2Var = (pl2) p12Var.A;
        z3e z3eVar = (z3e) p12Var.z;
        c1e c1eVar = z3eVar.u;
        n5g n5gVar = z3eVar.J;
        boolean z3 = p12Var.y;
        woi woiVar = woi.a;
        int i3 = 0;
        int i4 = 1;
        try {
            if (!z3) {
                d26.N(obj);
                while (true) {
                    Object value2 = n5gVar.getValue();
                    p2e p2eVar2 = (p2e) value2;
                    bre breVar2 = (bre) p2eVar2.j.get(pl2Var);
                    if (breVar2 == null) {
                        breVar2 = new bre(0, 7, false);
                    }
                    if (n5gVar.i(value2, p2e.a(p2eVar2, false, false, null, null, null, null, null, null, null, p2eVar2.j.i(pl2Var, bre.a(breVar2, false, true, 3)), null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, 0, false, null, null, false, false, null, false, null, null, false, null, null, null, -1025, 16383))) {
                        break;
                    }
                    p12Var = this;
                }
                ixb ixbVar = z3eVar.e;
                String str = z3eVar.v;
                c1eVar.getClass();
                if (dbb.S(c1eVar)) {
                    tybVar = tyb.q;
                } else {
                    tybVar = dbb.T(c1eVar) ? tyb.t : tyb.u;
                }
                boolean z4 = pl2Var == pl2.u;
                int i5 = p12Var.x;
                p12Var.y = true;
                objD = ixbVar.f().d(str, tybVar, z4, i5, 100, p12Var);
                jc3 jc3Var = jc3.q;
                if (objD == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (!z3) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                objD = obj;
            }
            are areVar = (are) objD;
            while (true) {
                Object value3 = n5gVar.getValue();
                p2e p2eVar3 = (p2e) value3;
                List list2 = mp4.q;
                if (i2 != i4 && (list = (List) p2eVar3.i.get(pl2Var)) != null) {
                    list2 = list;
                }
                tdb tdbVar = p2eVar3.i;
                ArrayList arrayListF1 = ql2.f1(list2, areVar.a);
                HashSet hashSet = new HashSet();
                ArrayList arrayList = new ArrayList();
                int size = arrayListF1.size();
                int i6 = i3;
                while (i6 < size) {
                    Object obj2 = arrayListF1.get(i6);
                    i6++;
                    if (hashSet.add(((rvb) obj2).a)) {
                        arrayList.add(obj2);
                    }
                }
                if (n5gVar.i(value3, p2e.a(p2eVar3, false, false, null, null, null, null, null, null, tdbVar.i(pl2Var, ayc.h0(arrayList)), p2eVar3.j.i(pl2Var, new bre(i2, 4, areVar.b)), null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, 0, false, null, null, false, false, null, false, null, null, false, null, null, null, -1546, 16383))) {
                    z3eVar.i(pl2Var);
                    return woiVar;
                }
                i3 = 0;
                i4 = 1;
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            leg.g0(z3eVar.t.a, "Failed to load page " + i2 + " of " + c1eVar + " for " + z3eVar.v, e2);
            do {
                value = n5gVar.getValue();
                p2eVar = (p2e) value;
                breVar = (bre) p2eVar.j.get(pl2Var);
                if (breVar == null) {
                    z = false;
                    breVar = new bre(0, 7, false);
                } else {
                    z = false;
                }
                if (breVar.b) {
                    i = 1;
                    if (i2 == 1) {
                        z2 = true;
                    }
                } else {
                    i = 1;
                }
                z2 = z;
            } while (!n5gVar.i(value, p2e.a(p2eVar, false, false, gk7.L(e2), null, null, null, null, null, null, p2eVar.j.i(pl2Var, bre.a(breVar, z2, z, i)), null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, 0, false, null, null, false, false, null, false, null, null, false, null, null, null, -1034, 16383)));
            return woiVar;
        }
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((p12) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 1:
                return ((p12) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 2:
                return ((p12) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 3:
                return ((p12) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 4:
                return ((p12) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 5:
                return ((p12) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 6:
                return ((p12) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 7:
                return ((p12) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 8:
                return ((p12) v((ja3) obj2, Integer.valueOf(((Number) obj).intValue()))).x(woiVar);
            case 9:
                return ((p12) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 10:
                return ((p12) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 11:
                return ((p12) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 12:
                return ((p12) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return ((p12) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 14:
                return ((p12) v((ja3) obj2, (hc3) obj)).x(woiVar);
            default:
                return ((p12) v((ja3) obj2, (hc3) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.A;
        switch (b) {
            case 0:
                return new p12(this.z, obj2, this.x, ja3Var, (byte) 0);
            case 1:
                return new p12((byte) 1, ja3Var, this.z, obj2);
            case 2:
                return new p12(this.z, obj2, this.x, ja3Var, (byte) 2);
            case 3:
                return new p12(this.x, (v2) this.z, (qx3) obj2, ja3Var);
            case 4:
                return new p12(this.z, obj2, this.x, ja3Var, (byte) 4);
            case 5:
                return new p12(this.z, obj2, this.x, ja3Var, (byte) 5);
            case 6:
                return new p12(this.z, obj2, this.x, ja3Var, (byte) 6);
            case 7:
                return new p12(this.z, obj2, this.x, ja3Var, (byte) 7);
            case 8:
                p12 p12Var = new p12((byte) 8, ja3Var, this.z, obj2);
                p12Var.x = ((Number) obj).intValue();
                return p12Var;
            case 9:
                return new p12(this.z, this.x, obj2, ja3Var, (byte) 9);
            case 10:
                return new p12(this.z, this.x, obj2, ja3Var, (byte) 10);
            case 11:
                return new p12(this.z, obj2, this.x, ja3Var, (byte) 11);
            case 12:
                return new p12(this.z, obj2, this.x, ja3Var, (byte) 12);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return new p12(this.z, this.x, obj2, ja3Var, (byte) 13);
            case 14:
                return new p12(this.z, this.x, obj2, ja3Var, (byte) 14);
            default:
                p12 p12Var2 = new p12((p8g) obj2, this.x, ja3Var);
                p12Var2.z = obj;
                return p12Var2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v14, types: [mp4] */
    /* JADX WARN: Type inference failed for: r5v15, types: [java.lang.Iterable, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r5v18 */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object value;
        Object value2;
        Object objR;
        int i;
        Object value3;
        nu2 nu2Var;
        ArrayList arrayList;
        Object value4;
        Object objB;
        Object value5;
        zw5 zw5Var;
        v2 v2Var;
        ArrayList arrayList2;
        Object value6;
        Object value7;
        Object value8;
        Object objH;
        Object objM0;
        Object acdVar;
        lk8 lk8Var;
        byte b = this.w;
        byte b2 = 0;
        woi woiVar = woi.a;
        Object obj2 = this.A;
        jc3 jc3Var = jc3.q;
        ja3 ja3Var = null;
        switch (b) {
            case 0:
                boolean z = this.y;
                if (z) {
                    if (z) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ml7 ml7Var = (ml7) this.z;
                int iIntValue = ((Number) ((List) obj2).get(this.x)).intValue();
                this.y = true;
                return ml7.k(ml7Var, iIntValue, this) == jc3Var ? jc3Var : woiVar;
            case 1:
                cv2 cv2Var = (cv2) this.z;
                boolean z2 = this.y;
                try {
                    if (!z2) {
                        d26.N(obj);
                        n5g n5gVar = cv2Var.n;
                        do {
                            value2 = n5gVar.getValue();
                        } while (!n5gVar.i(value2, nu2.a((nu2) value2, null, false, true, false, null, null, false, false, null, null, null, null, false, 0, false, null, false, null, null, null, null, null, null, null, null, null, false, null, null, false, false, false, null, null, false, false, null, null, false, false, false, null, 0, -13, 2047)));
                        int i2 = ((nu2) obj2).n + 1;
                        this.x = i2;
                        this.y = true;
                        xq2 xq2VarK = cv2Var.k();
                        mr2 mr2Var = cv2Var.m;
                        n5g n5gVar2 = cv2Var.n;
                        objR = ((w1) xq2VarK).r(mr2Var, ((nu2) n5gVar2.getValue()).e.q, i2, ((nu2) n5gVar2.getValue()).f, this);
                        if (objR == jc3Var) {
                            return jc3Var;
                        }
                        i = i2;
                    } else {
                        if (!z2) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        int i3 = this.x;
                        d26.N(obj);
                        i = i3;
                        objR = obj;
                    }
                    dq2 dq2Var = (dq2) objR;
                    n5g n5gVar3 = cv2Var.n;
                    do {
                        value3 = n5gVar3.getValue();
                        nu2Var = (nu2) value3;
                        v2 v2Var2 = nu2Var.a;
                        LinkedHashSet linkedHashSet = new LinkedHashSet();
                        Iterator it = v2Var2.iterator();
                        while (it.hasNext()) {
                            linkedHashSet.add(new Long(((yth) it.next()).a));
                        }
                        List list = dq2Var.a;
                        arrayList = new ArrayList();
                        for (Object obj3 : list) {
                            if (!linkedHashSet.contains(new Long(((yth) obj3).a))) {
                                arrayList.add(obj3);
                            }
                        }
                    } while (!n5gVar3.i(value3, nu2.a(nu2Var, ayc.k0(ql2.f1(nu2Var.a, arrayList)), false, false, false, null, null, false, false, null, null, null, null, false, i, dq2Var.b && !arrayList.isEmpty(), null, false, null, null, null, null, null, null, null, null, null, false, null, null, false, false, false, null, null, false, false, null, null, false, false, false, null, 0, -24582, 2047)));
                    return woiVar;
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception unused) {
                    n5g n5gVar4 = cv2Var.n;
                    do {
                        value = n5gVar4.getValue();
                    } while (!n5gVar4.i(value, nu2.a((nu2) value, null, false, false, true, null, null, false, false, null, null, null, null, false, 0, false, null, false, null, null, null, null, null, null, null, null, null, false, null, null, false, false, false, null, null, false, false, null, null, false, false, false, null, 0, -13, 2047)));
                    return woiVar;
                }
            case 2:
                w44 w44Var = (w44) this.z;
                boolean z3 = this.y;
                if (z3) {
                    if (z3) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                w44Var.getClass();
                k3b k3bVarL = w44.l((y9h) obj2);
                String str = (String) k3bVarL.q;
                String str2 = (String) k3bVarL.t;
                w1j w1jVar = w44Var.h;
                int i4 = this.x;
                this.y = true;
                Object objM1 = leg.M0(this, new p1j(str, str2, i4, null, (byte) 24), w1jVar.a, true, false);
                return objM1 == jc3Var ? jc3Var : objM1;
            case 3:
                qx3 qx3Var = (qx3) obj2;
                boolean z4 = this.y;
                if (z4) {
                    if (z4) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                int i5 = this.x;
                int iB = ((v2) this.z).b() - 1;
                if (iB < 0) {
                    iB = 0;
                }
                int iU = zsk.u(i5, 0, iB);
                if (((c4b) qx3Var.e.u).h() == iU) {
                    return woiVar;
                }
                this.y = true;
                return u2b.u(qx3Var, iU, this) == jc3Var ? jc3Var : woiVar;
            case 4:
                fx4 fx4Var = (fx4) this.z;
                boolean z5 = this.y;
                if (!z5) {
                    d26.N(obj);
                    lxc lxcVar = fx4Var.d;
                    hx4 hx4Var = (hx4) obj2;
                    String str3 = hx4Var.a;
                    int i6 = hx4Var.c;
                    int i7 = this.x;
                    this.y = true;
                    if (lxcVar.y(str3, i6, i7, true, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z5) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                fx4Var.w(new ss(this.x, (byte) 15));
                return woiVar;
            case 5:
                int i8 = this.x;
                cx5 cx5Var = (cx5) this.z;
                n5g n5gVar5 = cx5Var.c;
                boolean z6 = this.y;
                try {
                    if (!z6) {
                        d26.N(obj);
                        this.y = true;
                        objB = cx5Var.b.b(i8, this, (String) obj2);
                        if (objB == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z6) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                        objB = obj;
                    }
                    vw5 vw5Var = (vw5) objB;
                    cx5Var.h = i8;
                    do {
                        value5 = n5gVar5.getValue();
                        zw5Var = (zw5) value5;
                        v2 v2Var3 = zw5Var.b;
                        HashSet hashSet = new HashSet();
                        Iterator it2 = v2Var3.iterator();
                        while (it2.hasNext()) {
                            hashSet.add(new Long(((uw5) it2.next()).a));
                        }
                        v2Var = zw5Var.b;
                        ArrayList arrayList3 = vw5Var.a;
                        arrayList2 = new ArrayList();
                        int size = arrayList3.size();
                        int i9 = 0;
                        while (i9 < size) {
                            Object obj4 = arrayList3.get(i9);
                            i9++;
                            if (!hashSet.contains(new Long(((uw5) obj4).a))) {
                                arrayList2.add(obj4);
                            }
                        }
                        v2Var.getClass();
                    } while (!n5gVar5.i(value5, zw5.a(zw5Var, null, v2Var.d(arrayList2), false, false, vw5Var.b, false, null, 101)));
                    return woiVar;
                } catch (CancellationException e2) {
                    throw e2;
                } catch (Exception unused2) {
                    do {
                        value4 = n5gVar5.getValue();
                    } while (!n5gVar5.i(value4, zw5.a((zw5) value4, null, null, false, false, false, true, null, 87)));
                    return woiVar;
                }
            case 6:
                boolean z7 = this.y;
                if (z7) {
                    if (z7) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                p4 p4Var = ((ag2) this.z).b;
                Context context = (Context) obj2;
                int i10 = this.x;
                this.y = true;
                p4Var.getClass();
                AtomicBoolean atomicBoolean = erh.a;
                if (Build.VERSION.SDK_INT >= 29 && erh.a.get()) {
                    ry.a();
                }
                Object objI = p4Var.i(context, new hc0(i10), null, new lx5(4, null, b2), this);
                if (objI != jc3Var) {
                    objI = woiVar;
                }
                return objI == jc3Var ? jc3Var : woiVar;
            case 7:
                w86 w86Var = (w86) obj2;
                boolean z8 = this.y;
                if (!z8) {
                    d26.N(obj);
                    this.y = true;
                    if (s06.x0(this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z8) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                h16 h16Var = (h16) this.z;
                if (!h16Var.s || h16Var.u != w86Var || h16Var.a0 != this.x) {
                    return woiVar;
                }
                h16Var.P = null;
                h16Var.p0 = false;
                w86Var.a.J1();
                w86Var.b();
                return woiVar;
            case 8:
                do7 do7Var = (do7) this.z;
                e4a e4aVar = (e4a) obj2;
                int i11 = this.x;
                boolean z9 = this.y;
                try {
                    if (!z9) {
                        d26.N(obj);
                        if (do7Var.i.a()) {
                            return woiVar;
                        }
                        e4aVar.setValue(Boolean.TRUE);
                        this.x = i11;
                        this.y = true;
                        if (do7Var.f(i11, 0, this) == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z9) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    e4aVar.setValue(Boolean.FALSE);
                    return woiVar;
                } catch (Throwable th) {
                    e4aVar.setValue(Boolean.FALSE);
                    throw th;
                }
            case 9:
                qx3 qx3Var2 = (qx3) this.z;
                e4a e4aVar2 = (e4a) obj2;
                boolean z10 = this.y;
                if (z10) {
                    if (z10) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                x3g x3gVar = mbc.a;
                int iH = ((Boolean) e4aVar2.getValue()).booleanValue() ? ((c4b) qx3Var2.e.u).h() : this.x;
                e4aVar2.setValue(Boolean.FALSE);
                this.y = true;
                return qx3Var2.f(iH, ayc.e0(0.0f, 0.0f, null, 7), this) == jc3Var ? jc3Var : woiVar;
            case 10:
                wzd wzdVar = (wzd) this.z;
                n5g n5gVar6 = wzdVar.z;
                boolean z11 = this.y;
                if (!z11) {
                    d26.N(obj);
                    do {
                        value6 = n5gVar6.getValue();
                    } while (!n5gVar6.i(value6, tyd.a((tyd) value6, false, 0, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, 0, 0, null, null, null, null, null, 0, null, false, 0, null, false, false, false, false, false, false, false, null, false, null, null, null, false, false, false, null, false, null, null, false, false, false, null, false, null, true, false, null, false, null, null, false, false, false, null, null, false, null, null, null, false, false, 0, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, null, null, false, -1, -33554433, 536870911)));
                    kfa kfaVar = wzdVar.m;
                    String str4 = wzdVar.v;
                    this.y = true;
                    List list2 = kfa.r;
                    if (kfaVar.x(wzdVar.m(), this.x, this, str4, (String) obj2, true) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z11) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                do {
                    value7 = n5gVar6.getValue();
                } while (!n5gVar6.i(value7, tyd.a((tyd) value7, false, 0, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, 0, 0, null, null, null, null, null, 0, null, false, 0, null, false, false, false, false, false, false, false, null, false, null, null, null, false, false, false, null, false, null, null, false, false, false, null, false, null, false, false, null, false, null, null, false, false, false, null, null, false, null, null, null, false, false, 0, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, null, null, false, -1, -58720257, 536870911)));
                return woiVar;
            case 11:
                int i12 = this.x;
                pe6 pe6Var = (pe6) obj2;
                z3e z3eVar = (z3e) this.z;
                n5g n5gVar7 = z3eVar.J;
                boolean z12 = this.y;
                try {
                    if (!z12) {
                        d26.N(obj);
                        z3e.p(z3eVar, pe6Var, true);
                        this.y = true;
                        objH = z3eVar.h(pe6Var, i12, this);
                        if (objH == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z12) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                        objH = obj;
                    }
                    xe6 xe6Var = (xe6) objH;
                    int i13 = this.x;
                    while (true) {
                        Object value9 = n5gVar7.getValue();
                        p2e p2eVar = (p2e) value9;
                        ?? r5 = mp4.q;
                        if (i13 != 1) {
                            ef6 ef6Var = (ef6) p2eVar.u.get(pe6Var);
                            Object obj5 = ef6Var != null ? ef6Var.a : ja3Var;
                            if (obj5 != null) {
                                r5 = obj5;
                            }
                        }
                        HashSet hashSet2 = new HashSet();
                        Iterator it3 = r5.iterator();
                        while (it3.hasNext()) {
                            hashSet2.add(new Long(((mui) it3.next()).a));
                        }
                        List list3 = xe6Var.a;
                        ArrayList arrayList4 = new ArrayList();
                        for (Object obj6 : list3) {
                            pe6 pe6Var2 = pe6Var;
                            if (!hashSet2.contains(new Long(((mui) obj6).a))) {
                                arrayList4.add(obj6);
                            }
                            pe6Var = pe6Var2;
                        }
                        mx6 mx6VarH0 = ayc.h0(ql2.f1(r5, arrayList4));
                        pe6Var = pe6Var;
                        if (n5gVar7.i(value9, p2e.a(p2eVar, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, p2eVar.u.i(pe6Var, new ef6(mx6VarH0, z3eVar.e(mx6VarH0, null, pe6Var, new h1e((byte) 10)), i13, xe6Var.b, 16)), null, null, null, null, null, null, null, null, false, null, 0, false, null, null, false, false, null, false, null, null, false, null, null, null, -2097166, 16383))) {
                            return woiVar;
                        }
                        ja3Var = null;
                    }
                } catch (CancellationException e3) {
                    throw e3;
                } catch (Exception e4) {
                    leg.g0(z3eVar.t.a, "Failed to load page " + i12 + " of " + pe6Var + " history for " + z3eVar.v, e4);
                    z3e.p(z3eVar, pe6Var, false);
                    do {
                        value8 = n5gVar7.getValue();
                    } while (!n5gVar7.i(value8, p2e.a((p2e) value8, false, false, gk7.L(e4), null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, 0, false, null, null, false, false, null, false, null, null, false, null, null, null, -10, 16383)));
                    return woiVar;
                }
                break;
            case 12:
                return z(obj);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                boolean z13 = this.y;
                if (z13) {
                    if (z13) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                yz yzVar = (yz) this.z;
                Integer num = new Integer(this.x);
                b30 b30Var = ((w5e) obj2).b;
                this.y = true;
                return yz.a(yzVar, num, b30Var, null, null, this, 12) == jc3Var ? jc3Var : woiVar;
            case 14:
                return A(obj);
            default:
                hc3 hc3Var = (hc3) this.z;
                boolean z14 = this.y;
                if (!z14) {
                    d26.N(obj);
                    w1j w1jVar2 = ((p8g) obj2).d;
                    int i14 = this.x;
                    this.z = hc3Var;
                    this.y = true;
                    objM0 = leg.M0(this, new a7(i14, ja3Var, (byte) 28), w1jVar2.a, true, false);
                    if (objM0 == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z14) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objM0 = obj;
                }
                ArrayList arrayList5 = new ArrayList();
                for (mk8 mk8Var : (Iterable) objM0) {
                    try {
                        acdVar = ca8.b(ea8.Companion, mk8Var.e);
                    } catch (Throwable th2) {
                        acdVar = new acd(th2);
                    }
                    if (acdVar instanceof acd) {
                        acdVar = null;
                    }
                    ea8 ea8Var = (ea8) acdVar;
                    if (ea8Var != null) {
                        String str5 = mk8Var.a;
                        Integer num2 = mk8Var.d;
                        String str6 = mk8Var.b;
                        if (str6 == null) {
                            str6 = "";
                        }
                        lk8Var = new lk8(str5, num2, str6, mk8Var.c, ea8Var, mk8Var.f);
                    } else {
                        lk8Var = null;
                    }
                    if (lk8Var != null) {
                        arrayList5.add(lk8Var);
                    }
                    break;
                }
                return arrayList5;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p12(byte b, ja3 ja3Var, Object obj, Object obj2) {
        super(2, ja3Var);
        this.w = b;
        this.z = obj;
        this.A = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p12(p8g p8gVar, int i, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 15;
        this.A = p8gVar;
        this.x = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p12(Object obj, int i, Object obj2, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = obj;
        this.x = i;
        this.A = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p12(Object obj, Object obj2, int i, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = obj;
        this.A = obj2;
        this.x = i;
    }
}
