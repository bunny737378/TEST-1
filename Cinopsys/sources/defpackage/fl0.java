package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final class fl0 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public int y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fl0(int i, boolean z, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 16;
        this.y = i;
        this.x = z;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((fl0) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 1:
                return ((fl0) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 2:
                return ((fl0) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 3:
                return ((fl0) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 4:
                return ((fl0) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 5:
                return ((fl0) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 6:
                return ((fl0) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 7:
                return ((fl0) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 8:
                return ((fl0) v((ja3) obj2, (hqd) obj)).x(woiVar);
            case 9:
                return ((fl0) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 10:
                return ((fl0) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 11:
                return ((fl0) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 12:
                return ((fl0) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return ((fl0) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 14:
                return ((fl0) v((ja3) obj2, Integer.valueOf(((Number) obj).intValue()))).x(woiVar);
            case 15:
                return ((fl0) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 16:
                return ((fl0) v((ja3) obj2, (bjd) obj)).x(woiVar);
            default:
                return ((fl0) v((ja3) obj2, (hc3) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new fl0((il0) this.z, this.y, ja3Var, (byte) 0);
            case 1:
                return new fl0((r92) this.z, this.y, ja3Var, (byte) 1);
            case 2:
                return new fl0((fx4) this.z, this.y, ja3Var, (byte) 2);
            case 3:
                return new fl0((ArrayList) this.z, this.y, ja3Var, (byte) 3);
            case 4:
                return new fl0((rk6) this.z, this.y, ja3Var, (byte) 4);
            case 5:
                return new fl0((z37) this.z, this.y, ja3Var, (byte) 5);
            case 6:
                return new fl0((vf7) this.z, this.y, ja3Var, (byte) 6);
            case 7:
                return new fl0((hn7) this.z, this.y, ja3Var, (byte) 7);
            case 8:
                return new fl0((u2b) this.z, this.y, ja3Var, (byte) 8);
            case 9:
                return new fl0(this.z, ja3Var, (byte) 9);
            case 10:
                return new fl0((trd) this.z, this.y, ja3Var, (byte) 10);
            case 11:
                return new fl0(this.z, ja3Var, (byte) 11);
            case 12:
                return new fl0((p8g) this.z, this.y, ja3Var, (byte) 12);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return new fl0((r92) this.z, this.y, ja3Var, (byte) 13);
            case 14:
                fl0 fl0Var = new fl0(this.z, ja3Var, (byte) 14);
                fl0Var.y = ((Number) obj).intValue();
                return fl0Var;
            case 15:
                return new fl0((zmi) this.z, this.y, ja3Var, (byte) 15);
            case 16:
                fl0 fl0Var2 = new fl0(this.y, this.x, ja3Var);
                fl0Var2.z = obj;
                return fl0Var2;
            default:
                return new fl0((mfk) this.z, this.y, ja3Var, (byte) 17);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        Object objV;
        Object value;
        v4a v4aVar;
        Object obj2;
        Object objA;
        NetworkCapabilities networkCapabilities;
        Object value2;
        Object value3;
        int i;
        Object objT;
        Object value4;
        ald aldVar;
        ArrayList arrayList;
        Object value5;
        Object value6;
        Object value7;
        int i2;
        Object objT2;
        Object value8;
        bwf bwfVar;
        ArrayList arrayList2;
        Object value9;
        bi3 bi3Var;
        byte b = this.w;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (z) {
                    if (z) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                il0 il0Var = (il0) this.z;
                int i3 = this.y;
                this.x = true;
                return il0Var.c(i3, this) == jc3Var ? jc3Var : woiVar;
            case 1:
                boolean z2 = this.x;
                if (z2) {
                    if (z2) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                r92 r92Var = (r92) this.z;
                int i4 = this.y;
                this.x = true;
                return r92Var.e(i4, this) == jc3Var ? jc3Var : woiVar;
            case 2:
                fx4 fx4Var = (fx4) this.z;
                boolean z3 = this.x;
                if (z3) {
                    if (z3) {
                        d26.N(obj);
                        objV = obj;
                    } else {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                d26.N(obj);
                xrb xrbVar = fx4Var.g.c;
                this.x = true;
                objV = bf3.v(xrbVar, this);
                if (objV == jc3Var) {
                    return jc3Var;
                }
                int i5 = this.y;
                int iOrdinal = ((ws3) objV).ordinal();
                if (iOrdinal == 0 || iOrdinal == 1) {
                    gu3 gu3Var = gu3.a;
                    String strB = gu3.B();
                    fx4Var.r(i5, strB);
                    return woiVar;
                }
                if (iOrdinal != 2) {
                    qp3.c();
                    return null;
                }
                n5g n5gVar = fx4Var.k;
                do {
                    value = n5gVar.getValue();
                } while (!n5gVar.i(value, ix4.a((ix4) value, null, null, null, false, null, false, false, true, new Integer(i5), false, null, false, null, 7807)));
                return woiVar;
            case 3:
                boolean z4 = this.x;
                if (!z4) {
                    d26.N(obj);
                    ml7 ml7Var = (ml7) ((ArrayList) this.z).get(this.y);
                    this.x = true;
                    return ml7.f(ml7Var, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z4) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 4:
                boolean z5 = this.x;
                if (z5) {
                    if (z5) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                yh6 yh6Var = ((rk6) this.z).g;
                int i6 = this.y;
                this.x = true;
                return yh6Var.d(i6, this) == jc3Var ? jc3Var : woiVar;
            case 5:
                boolean zHasCapability = false;
                z37 z37Var = (z37) this.z;
                boolean z6 = this.x;
                try {
                    try {
                        if (!z6) {
                            d26.N(obj);
                            Object systemService = ((Context) z37Var.b.q).getSystemService("connectivity");
                            systemService.getClass();
                            ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
                            Network activeNetwork = connectivityManager.getActiveNetwork();
                            if (activeNetwork != null && (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) != null) {
                                zHasCapability = networkCapabilities.hasCapability(12);
                            }
                            if (!zHasCapability || !z37Var.i.f()) {
                                return woiVar;
                            }
                            this.x = true;
                            objA = z37Var.a(this);
                            if (objA == jc3Var) {
                                return jc3Var;
                            }
                        } else {
                            if (!z6) {
                                ds.r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            d26.N(obj);
                            objA = obj;
                        }
                        if (((elc) objA) != null) {
                            obj2 = null;
                            ef8 ef8Var = z37Var.h;
                            v4aVar = z37Var.i;
                        } else {
                            v4aVar = z37Var.i;
                            obj2 = null;
                        }
                    } catch (Throwable th) {
                        z37Var.i.g(null);
                        throw th;
                    }
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception e2) {
                    leg.g0(z37Var.h.a, "Instant push failed", e2);
                }
                v4aVar.g(obj2);
                return woiVar;
            case 6:
                vf7 vf7Var = (vf7) this.z;
                boolean z7 = this.x;
                if (!z7) {
                    d26.N(obj);
                    uf7 uf7Var = new uf7(vf7Var, null, (byte) 0);
                    this.x = true;
                    if (bv3.W(30000L, uf7Var, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z7) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                if (vf7Var.n != this.y) {
                    return woiVar;
                }
                vf7Var.i.n(null, Boolean.FALSE);
                return woiVar;
            case 7:
                boolean z8 = this.x;
                if (z8) {
                    if (z8) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                bn7 bn7Var = ((hn7) this.z).H;
                int i7 = this.y;
                this.x = true;
                return bn7Var.b(i7, this) == jc3Var ? jc3Var : woiVar;
            case 8:
                u2b u2bVar = (u2b) this.z;
                boolean z9 = this.x;
                if (!z9) {
                    d26.N(obj);
                    this.x = true;
                    if (u2bVar.i(this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z9) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                u2bVar.v(0.0f, u2bVar.j(this.y), true);
                return woiVar;
            case 9:
                jld jldVar = (jld) this.z;
                boolean z10 = this.x;
                try {
                    if (!z10) {
                        d26.N(obj);
                        i = jldVar.j;
                        mmd mmdVar = jldVar.c;
                        yld yldVar = jldVar.h;
                        if (yldVar == null) {
                            return woiVar;
                        }
                        int i8 = jldVar.i;
                        this.y = i;
                        this.x = true;
                        objT = i53.T(mmdVar.d, new ts3(yldVar, mmdVar, i8, 30, null, (byte) 1), this);
                        if (objT == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z10) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        i = this.y;
                        d26.N(obj);
                        objT = obj;
                    }
                    hmd hmdVar = (hmd) objT;
                    int i9 = jldVar.j;
                    n5g n5gVar2 = jldVar.f;
                    if (i != i9) {
                        do {
                            value5 = n5gVar2.getValue();
                        } while (!n5gVar2.i(value5, ald.a((ald) value5, null, null, null, null, false, null, false, false, false, false, 0, false, false, false, null, 32639)));
                        return woiVar;
                    }
                    jldVar.i = hmdVar.b + 1;
                    do {
                        value4 = n5gVar2.getValue();
                        aldVar = (ald) value4;
                        ArrayList arrayListF1 = ql2.f1(aldVar.f, hmdVar.a);
                        HashSet hashSet = new HashSet();
                        arrayList = new ArrayList();
                        int size = arrayListF1.size();
                        int i10 = 0;
                        while (i10 < size) {
                            Object obj3 = arrayListF1.get(i10);
                            i10++;
                            if (hashSet.add(((cmd) obj3).a())) {
                                arrayList.add(obj3);
                            }
                        }
                    } while (!n5gVar2.i(value4, ald.a(aldVar, null, null, null, null, false, ayc.h0(arrayList), false, false, false, hmdVar.c, 0, false, false, false, null, 32095)));
                    return woiVar;
                } catch (CancellationException e3) {
                    throw e3;
                } catch (Exception e4) {
                    leg.X0(jldVar.e.a, null, bjb.p("loadMore failed: ", e4.getMessage()), false);
                    int i11 = jldVar.j;
                    n5g n5gVar3 = jldVar.f;
                    if (1 != i11) {
                        do {
                            value3 = n5gVar3.getValue();
                        } while (!n5gVar3.i(value3, ald.a((ald) value3, null, null, null, null, false, null, false, false, false, false, 0, false, false, false, null, 32639)));
                        return woiVar;
                    }
                    do {
                        value2 = n5gVar3.getValue();
                    } while (!n5gVar3.i(value2, ald.a((ald) value2, null, null, null, null, false, null, false, false, false, false, 0, false, false, false, null, 32127)));
                    return woiVar;
                }
            case 10:
                boolean z11 = this.x;
                if (z11) {
                    if (z11) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                trd trdVar = (trd) this.z;
                int i12 = this.y;
                this.x = true;
                return trdVar.g(i12, this) == jc3Var ? jc3Var : woiVar;
            case 11:
                hwf hwfVar = (hwf) this.z;
                boolean z12 = this.x;
                try {
                    if (!z12) {
                        d26.N(obj);
                        i2 = hwfVar.j;
                        qxf qxfVar = hwfVar.c;
                        jwf jwfVar = hwfVar.h;
                        if (jwfVar == null) {
                            return woiVar;
                        }
                        int i13 = hwfVar.i;
                        this.y = i2;
                        this.x = true;
                        objT2 = i53.T(qxfVar.e, new ts3(jwfVar, qxfVar, i13, 30, null, (byte) 4), this);
                        if (objT2 == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z12) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        i2 = this.y;
                        d26.N(obj);
                        objT2 = obj;
                    }
                    nxf nxfVar = (nxf) objT2;
                    int i14 = hwfVar.j;
                    n5g n5gVar4 = hwfVar.f;
                    if (i2 != i14) {
                        do {
                            value9 = n5gVar4.getValue();
                        } while (!n5gVar4.i(value9, bwf.a((bwf) value9, null, null, false, null, null, 0, null, null, false, false, false, false, 0, false, false, false, null, 130559)));
                        return woiVar;
                    }
                    hwfVar.i = nxfVar.b + 1;
                    do {
                        value8 = n5gVar4.getValue();
                        bwfVar = (bwf) value8;
                        ArrayList arrayListF2 = ql2.f1(bwfVar.h, nxfVar.a);
                        HashSet hashSet2 = new HashSet();
                        arrayList2 = new ArrayList();
                        int size2 = arrayListF2.size();
                        int i15 = 0;
                        while (i15 < size2) {
                            Object obj4 = arrayListF2.get(i15);
                            i15++;
                            if (hashSet2.add(((vwf) obj4).a())) {
                                arrayList2.add(obj4);
                            }
                        }
                    } while (!n5gVar4.i(value8, bwf.a(bwfVar, null, null, false, null, null, 0, null, ayc.h0(arrayList2), false, false, false, nxfVar.c, 0, false, false, false, null, 128383)));
                    return woiVar;
                } catch (Exception e5) {
                    leg.X0(hwfVar.e.a, null, bjb.p("loadMore failed: ", e5.getMessage()), false);
                    int i16 = hwfVar.j;
                    n5g n5gVar5 = hwfVar.f;
                    if (1 != i16) {
                        do {
                            value7 = n5gVar5.getValue();
                        } while (!n5gVar5.i(value7, bwf.a((bwf) value7, null, null, false, null, null, 0, null, null, false, false, false, false, 0, false, false, false, null, 130559)));
                        return woiVar;
                    }
                    do {
                        value6 = n5gVar5.getValue();
                    } while (!n5gVar5.i(value6, bwf.a((bwf) value6, null, null, false, null, null, 0, null, null, false, false, false, false, 0, false, false, false, null, 128511)));
                    return woiVar;
                }
            case 12:
                boolean z13 = this.x;
                if (z13) {
                    if (z13) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                c83 c83VarA = ((p8g) this.z).d.A(this.y);
                this.x = true;
                Object objV2 = bf3.v(c83VarA, this);
                return objV2 == jc3Var ? jc3Var : objV2;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                boolean z14 = this.x;
                if (z14) {
                    if (z14) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                r92 r92Var2 = (r92) this.z;
                int i17 = this.y;
                this.x = true;
                return r92Var2.e(i17, this) == jc3Var ? jc3Var : woiVar;
            case 14:
                int i18 = this.y;
                boolean z15 = this.x;
                if (z15) {
                    if (z15) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                if (Math.abs(i18) != 1 || (bi3Var = ((w0h) this.z).T) == null) {
                    return woiVar;
                }
                this.y = i18;
                this.x = true;
                return bi3Var.a(this) == jc3Var ? jc3Var : woiVar;
            case 15:
                boolean z16 = this.x;
                if (z16) {
                    if (z16) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                zmi zmiVar = (zmi) this.z;
                int i19 = this.y;
                this.x = true;
                return zmiVar.g(i19, this) == jc3Var ? jc3Var : woiVar;
            case 16:
                bjd bjdVar = (bjd) this.z;
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("SELECT * FROM unsynced_item WHERE tmdb_id = ? AND is_movie = ?");
                try {
                    jjdVarF0.e(1, this.y);
                    jjdVarF0.e(2, this.x ? 1L : 0L);
                    int iP = dtk.p(jjdVarF0, "item_key");
                    int iP2 = dtk.p(jjdVarF0, "kind");
                    int iP3 = dtk.p(jjdVarF0, "reason");
                    int iP4 = dtk.p(jjdVarF0, "source");
                    int iP5 = dtk.p(jjdVarF0, "is_movie");
                    int iP6 = dtk.p(jjdVarF0, "tmdb_id");
                    int iP7 = dtk.p(jjdVarF0, "title");
                    int iP8 = dtk.p(jjdVarF0, "year");
                    int iP9 = dtk.p(jjdVarF0, "poster_url");
                    int iP10 = dtk.p(jjdVarF0, "intent_json");
                    int iP11 = dtk.p(jjdVarF0, "override_backend_id");
                    int iP12 = dtk.p(jjdVarF0, "override_is_anime");
                    int iP13 = dtk.p(jjdVarF0, "attempts");
                    int iP14 = dtk.p(jjdVarF0, "first_failed_at");
                    int iP15 = dtk.p(jjdVarF0, "last_failed_at");
                    int iP16 = dtk.p(jjdVarF0, "override_season");
                    int iP17 = dtk.p(jjdVarF0, "override_episode");
                    int iP18 = dtk.p(jjdVarF0, "held_because");
                    ArrayList arrayList3 = new ArrayList();
                    while (jjdVarF0.Z()) {
                        String strL = jjdVarF0.L(iP);
                        String strL2 = jjdVarF0.L(iP2);
                        String strL3 = jjdVarF0.L(iP3);
                        String strL4 = jjdVarF0.L(iP4);
                        int i20 = iP2;
                        int i21 = iP3;
                        boolean z17 = ((int) jjdVarF0.getLong(iP5)) != 0;
                        int i22 = (int) jjdVarF0.getLong(iP6);
                        String strL5 = jjdVarF0.L(iP7);
                        Integer num = jjdVarF0.isNull(iP8) ? null : new Integer((int) jjdVarF0.getLong(iP8));
                        String strL6 = jjdVarF0.isNull(iP9) ? null : jjdVarF0.L(iP9);
                        String strL7 = jjdVarF0.L(iP10);
                        String strL8 = jjdVarF0.isNull(iP11) ? null : jjdVarF0.L(iP11);
                        boolean z18 = ((int) jjdVarF0.getLong(iP12)) != 0;
                        int i23 = (int) jjdVarF0.getLong(iP13);
                        long j = jjdVarF0.getLong(iP14);
                        int i24 = iP15;
                        long j2 = jjdVarF0.getLong(i24);
                        int i25 = iP;
                        int i26 = iP16;
                        int i27 = iP17;
                        int i28 = iP18;
                        arrayList3.add(new oqi(strL, strL2, strL3, strL4, z17, i22, strL5, num, strL6, strL7, strL8, z18, i23, j, j2, jjdVarF0.isNull(i26) ? null : new Integer((int) jjdVarF0.getLong(i26)), jjdVarF0.isNull(i27) ? null : new Integer((int) jjdVarF0.getLong(i27)), jjdVarF0.isNull(i28) ? null : jjdVarF0.L(i28)));
                        iP = i25;
                        iP15 = i24;
                        iP16 = i26;
                        iP18 = i28;
                        iP13 = iP13;
                        iP3 = i21;
                        iP17 = i27;
                        iP2 = i20;
                        break;
                    }
                    return arrayList3;
                } finally {
                    jjdVarF0.close();
                }
            default:
                boolean z19 = this.x;
                if (z19) {
                    if (z19) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                mfk mfkVar = (mfk) this.z;
                int i29 = this.y;
                this.x = true;
                return mfkVar.h(i29, this) == jc3Var ? jc3Var : woiVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fl0(Object obj, int i, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = obj;
        this.y = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fl0(Object obj, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = obj;
    }
}
