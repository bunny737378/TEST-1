package defpackage;

import android.util.Log;
import java.lang.ref.WeakReference;
import java.net.SocketTimeoutException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class sz implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;

    public /* synthetic */ sz(m1d m1dVar, wp1 wp1Var, wfk wfkVar, ty2 ty2Var, yb3 yb3Var) {
        this.q = (byte) 8;
        this.t = m1dVar;
        this.u = wp1Var;
        this.v = ty2Var;
        this.w = yb3Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        Object acdVar;
        byte b = this.q;
        byte b2 = 2;
        boolean z = false;
        final byte b3 = 1;
        woi woiVar = woi.a;
        Object obj2 = this.w;
        Object obj3 = this.v;
        Object obj4 = this.u;
        Object obj5 = this.t;
        switch (b) {
            case 0:
                yz yzVar = (yz) obj5;
                c30 c30Var = (c30) obj4;
                gt5 gt5Var = (gt5) obj3;
                j1d j1dVar = (j1d) obj2;
                a30 a30Var = (a30) obj;
                c30 c30Var2 = yzVar.d;
                v76.h0(a30Var, c30Var2);
                f4b f4bVar = a30Var.e;
                Object objB = yzVar.b(f4bVar.getValue());
                if (!e77.i(objB, f4bVar.getValue())) {
                    c30Var2.t.setValue(objB);
                    c30Var.t.setValue(objB);
                    if (gt5Var != null) {
                        gt5Var.j(yzVar);
                    }
                    a30Var.a();
                    j1dVar.q = true;
                } else if (gt5Var != null) {
                    gt5Var.j(yzVar);
                }
                return woiVar;
            case 1:
                ki1 ki1Var = (ki1) obj5;
                WeakReference weakReference = (WeakReference) obj4;
                wx6 wx6Var = (wx6) obj3;
                qs7 qs7Var = (qs7) obj2;
                ujc ujcVar = (ujc) obj;
                if (ujcVar != null) {
                    Log.e("[Purchases] - ERROR", String.format("Error connecting to billing client to display in-app messages: %s", Arrays.copyOf(new Object[]{ujcVar}, 1)));
                } else {
                    ki1Var.D(new ta1((byte) 5), new f5((Object) weakReference, (Object) wx6Var, (Object) qs7Var, (byte) 18));
                }
                return woiVar;
            case 2:
                Set set = (Set) obj5;
                set.add(obj4);
                return new pv3(set, obj4, (Set) obj3, (e4a) obj2);
            case 3:
                ipe ipeVar = (ipe) obj5;
                igi igiVar = (igi) obj4;
                igi igiVar2 = (igi) obj3;
                igi igiVar3 = (igi) obj2;
                xcd xcdVar = (xcd) obj;
                float fFloatValue = igiVar != null ? ((Number) igiVar.getValue()).floatValue() : 1.0f;
                z23 z23Var = ipeVar.c;
                zj7 zj7Var = ipeVar.y;
                zj7 zj7Var2 = ipeVar.v;
                zj7 zj7Var3 = ipeVar.u;
                b4b b4bVar = (b4b) z23Var.b;
                b4b b4bVar2 = (b4b) z23Var.d;
                ipeVar.l = fFloatValue;
                boolean z2 = ipeVar.c() && z23Var.h();
                n4a n4aVar = n4a.v;
                n4a n4aVar2 = n4a.u;
                if (z2 && ipeVar.a() == n4aVar2 && ((yz) zj7Var3.getValue()).e()) {
                    fFloatValue = (b4bVar.h() - ipeVar.q) + ((Number) ((yz) zj7Var3.getValue()).d()).floatValue();
                } else if (z2 && (ipeVar.a() == n4aVar2 || ipeVar.a() == n4aVar)) {
                    fFloatValue = b4bVar.h();
                }
                if (ipeVar.c()) {
                    ipeVar.g = fFloatValue;
                }
                xcdVar.c(fFloatValue);
                float fFloatValue2 = igiVar2 != null ? ((Number) igiVar2.getValue()).floatValue() : 1.0f;
                ipeVar.m = fFloatValue2;
                boolean z3 = ipeVar.c() && z23Var.i();
                if (z3 && ipeVar.a() == n4aVar2 && ((yz) zj7Var2.getValue()).e()) {
                    fFloatValue2 = ((Number) ((yz) zj7Var2.getValue()).d()).floatValue() + (b4bVar2.h() - ipeVar.r);
                } else if (z3 && (ipeVar.a() == n4aVar2 || ipeVar.a() == n4aVar)) {
                    fFloatValue2 = b4bVar2.h();
                }
                if (ipeVar.c()) {
                    ipeVar.h = fFloatValue2;
                    ipeVar.k = z3 ? b4bVar2.h() : 1.0f;
                    if (z3) {
                        txi txiVar = ipeVar.z;
                        if (txiVar == null) {
                            txiVar = new txi();
                            ipeVar.z = txiVar;
                        }
                        txiVar.a(uk4.d(tah.a(ipeVar.d)), ((long) Float.floatToRawIntBits(fFloatValue2)) << 32);
                    }
                }
                xcdVar.o(fFloatValue2);
                xcdVar.p(fFloatValue2);
                long jI = igiVar3 != null ? ((yfi) igiVar3.getValue()).a : v7h.I(0.5f, 0.5f);
                ipeVar.p = jI;
                boolean z4 = ipeVar.c() && ((Boolean) ((f4b) z23Var.e).getValue()).booleanValue();
                if (z4 && ipeVar.a() == n4aVar2 && ((yz) zj7Var.getValue()).e()) {
                    jI = ((yfi) ((yz) zj7Var.getValue()).d()).a;
                } else if (z4 && (ipeVar.a() == n4aVar2 || ipeVar.a() == n4aVar)) {
                    jI = ((yfi) ((f4b) z23Var.f).getValue()).a;
                }
                if (ipeVar.c()) {
                    ipeVar.i = jI;
                }
                xcdVar.v(jI);
                return woiVar;
            case 4:
                o07 o07Var = (o07) obj4;
                l1d l1dVar = (l1d) obj3;
                hc3 hc3Var = (hc3) obj2;
                long jLongValue = ((Long) obj).longValue();
                d5g d5gVar = (d5g) ((e4a) obj5).getValue();
                long jLongValue2 = d5gVar != null ? ((Number) d5gVar.getValue()).longValue() : jLongValue;
                long j = o07Var.c;
                h4a h4aVar = o07Var.a;
                if (j == Long.MIN_VALUE || l1dVar.q != v76.H(hc3Var.i())) {
                    o07Var.c = jLongValue;
                    Object[] objArr = h4aVar.q;
                    int i = h4aVar.u;
                    for (int i2 = 0; i2 < i; i2++) {
                        ((m07) objArr[i2]).y = true;
                    }
                    l1dVar.q = v76.H(hc3Var.i());
                }
                float f = l1dVar.q;
                if (f == 0.0f) {
                    Object[] objArr2 = h4aVar.q;
                    int i3 = h4aVar.u;
                    for (int i4 = 0; i4 < i3; i4++) {
                        m07 m07Var = (m07) objArr2[i4];
                        m07Var.v.setValue(m07Var.w.c);
                        m07Var.y = true;
                    }
                } else {
                    long j2 = (long) ((jLongValue2 - o07Var.c) / f);
                    Object[] objArr3 = h4aVar.q;
                    int i5 = h4aVar.u;
                    boolean z5 = true;
                    for (int i6 = 0; i6 < i5; i6++) {
                        m07 m07Var2 = (m07) objArr3[i6];
                        boolean zF = m07Var2.x;
                        if (!zF) {
                            m07Var2.A.b.setValue(Boolean.FALSE);
                            if (m07Var2.y) {
                                m07Var2.y = false;
                                m07Var2.z = j2;
                            }
                            long j3 = j2 - m07Var2.z;
                            m07Var2.v.setValue(m07Var2.w.g(j3));
                            zF = m07Var2.w.f(j3);
                            m07Var2.x = zF;
                        }
                        if (!zF) {
                            z5 = false;
                        }
                    }
                    o07Var.d.setValue(Boolean.valueOf(!z5));
                }
                return woiVar;
            case 5:
                ym7 ym7Var = (ym7) obj5;
                bc4 bc4Var = new bc4();
                bc4Var.c = (km7) obj4;
                bc4Var.b = (wdg) obj3;
                bc4Var.d = (cqb) obj2;
                bc4Var.a = true;
                ym7Var.c = bc4Var;
                return new ch(ym7Var, b2);
            case 6:
                ryh ryhVar = (ryh) obj4;
                nn6 nn6Var = (nn6) obj;
                nn6Var.getClass();
                final jp7 jp7Var = new jp7((ne4) obj5);
                nn6Var.a(v4i.b, new y9a((oqc) obj3, ryhVar, b2));
                ai2 ai2Var = v4i.a;
                final boolean z6 = z ? 1 : 0;
                nn6Var.a(ai2Var, new gt5() { // from class: o4i
                    @Override // defpackage.gt5
                    public final Object j(Object obj6) {
                        byte b4 = z6;
                        woi woiVar2 = woi.a;
                        switch (b4) {
                            case 0:
                                syh syhVar = (syh) obj6;
                                syhVar.getClass();
                                syhVar.a = "63e1b6124746c9cb7510327722ea48579f667417641b37802b217ab7b142896e";
                                syhVar.b = jp7Var;
                                break;
                            default:
                                hg1 hg1Var = (hg1) obj6;
                                hg1Var.getClass();
                                hg1Var.a = new hi1(2, jp7Var, kph.class, "refreshAfterRejection", "refreshAfterRejection(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 6);
                                break;
                        }
                        return woiVar2;
                    }
                });
                nn6Var.a(v4i.c, new i2b(ryhVar, (k60) obj2, (byte) 13));
                nn6Var.a(lg1.b, new gt5() { // from class: o4i
                    @Override // defpackage.gt5
                    public final Object j(Object obj6) {
                        byte b4 = b3;
                        woi woiVar2 = woi.a;
                        switch (b4) {
                            case 0:
                                syh syhVar = (syh) obj6;
                                syhVar.getClass();
                                syhVar.a = "63e1b6124746c9cb7510327722ea48579f667417641b37802b217ab7b142896e";
                                syhVar.b = jp7Var;
                                break;
                            default:
                                hg1 hg1Var = (hg1) obj6;
                                hg1Var.getClass();
                                hg1Var.a = new hi1(2, jp7Var, kph.class, "refreshAfterRejection", "refreshAfterRejection(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 6);
                                break;
                        }
                        return woiVar2;
                    }
                });
                return woiVar;
            case 7:
                final gy0 gy0Var = (gy0) obj5;
                final LinkedHashSet linkedHashSet = (LinkedHashSet) obj4;
                final ah ahVar = (ah) obj3;
                final pn6 pn6Var = (pn6) obj2;
                final List list = (List) obj;
                list.getClass();
                ((sc4) gy0Var.t).a(new Runnable() { // from class: rla
                    @Override // java.lang.Runnable
                    public final void run() {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (Object obj6 : list) {
                            String strA = ((oag) obj6).b().a();
                            Object objU = linkedHashMap.get(strA);
                            if (objU == null) {
                                objU = cg5.u(strA, linkedHashMap);
                            }
                            ((List) objU).add(obj6);
                        }
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
                        Set setL0 = cce.l0(linkedHashSet, linkedHashMap2.keySet());
                        boolean zIsEmpty = setL0.isEmpty();
                        ah ahVar2 = ahVar;
                        if (zIsEmpty) {
                            ahVar2.j(linkedHashMap2);
                        } else {
                            gy0 gy0Var2 = gy0Var;
                            ((vg1) gy0Var2.v).o(ntb.INAPP, setL0, new sm4(gy0Var2, linkedHashMap2, ahVar2, (byte) 22), new o69(pn6Var, (byte) 8));
                        }
                    }
                }, lz3.NONE);
                return woiVar;
            default:
                ty2 ty2Var = (ty2) obj3;
                yb3 yb3Var = (yb3) obj2;
                try {
                    ((m1d) obj5).q = ((wp1) obj4).read((ByteBuffer) obj);
                    return woiVar;
                } catch (Throwable th) {
                    Object obj6 = th;
                    try {
                        acdVar = ick.X(yb3Var).z();
                        break;
                    } catch (Throwable th2) {
                        acdVar = new acd(th2);
                    }
                    if (!(acdVar instanceof acd)) {
                        obj6 = acdVar;
                    }
                    Throwable th3 = (Throwable) obj6;
                    if (th3 instanceof SocketTimeoutException) {
                        throw xq6.b(ty2Var, th3);
                    }
                    throw th3;
                }
        }
    }

    public /* synthetic */ sz(ne4 ne4Var, i9a i9aVar, ryh ryhVar, oqc oqcVar, k60 k60Var) {
        this.q = (byte) 6;
        this.t = ne4Var;
        this.u = ryhVar;
        this.v = oqcVar;
        this.w = k60Var;
    }

    public /* synthetic */ sz(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
        this.v = obj3;
        this.w = obj4;
    }
}
