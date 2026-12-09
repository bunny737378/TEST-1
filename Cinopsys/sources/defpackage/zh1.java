package defpackage;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class zh1 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;

    public /* synthetic */ zh1(Object obj, Object obj2, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.gt5
    public final Object j(Object obj) {
        long jG;
        byte b = this.q;
        byte b2 = 2;
        byte b3 = 4;
        byte b4 = 3;
        b1d b1dVarG = null;
        b1dVarG = null;
        boolean z = false;
        z = false;
        woi woiVar = woi.a;
        Object obj2 = this.u;
        Object obj3 = this.t;
        switch (b) {
            case 0:
                ntb ntbVar = (ntb) obj;
                ntbVar.getClass();
                ((f5) obj3).j(h6e.D0((yhc) obj2, ntbVar, null, null, null, null));
                return woiVar;
            case 1:
                gt5 gt5Var = (gt5) obj3;
                String str = (String) obj2;
                Map map = (Map) obj;
                map.getClass();
                Collection collectionValues = map.values();
                if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
                    Iterator it = collectionValues.iterator();
                    while (it.hasNext()) {
                        if (e77.i(((wag) it.next()).w, str)) {
                            z = true;
                        }
                    }
                }
                gt5Var.j(Boolean.valueOf(z));
                return woiVar;
            case 2:
                gt5 gt5Var2 = (gt5) obj;
                gt5Var2.getClass();
                ((ki1) obj3).D((vh1) obj2, gt5Var2);
                return woiVar;
            case 3:
                String str2 = (String) obj;
                str2.getClass();
                ((ki1) obj3).x.a(str2, ((wag) obj2).y);
                return woiVar;
            case 4:
                in1 in1Var = (in1) obj3;
                lib libVar = (lib) obj2;
                kib kibVar = (kib) obj;
                mn1 mn1Var = in1Var.J;
                b1d b1dVar = mn1Var.a() ? null : (b1d) mn1Var.g.getValue();
                vg8 vg8Var = in1Var.G;
                dh7 dh7VarC = kibVar.c();
                rma rmaVar = dh7VarC != null ? new rma(vg8Var.d(kibVar).c0(dh7VarC, 0L, false)) : null;
                if (b1dVar != null) {
                    long jG2 = b1dVar.g();
                    long jF = b1dVar.f();
                    mn1Var.e = jG2;
                    mn1Var.f = jF;
                    jG = b1dVar.g();
                } else {
                    long j = mn1Var.f;
                    long j2 = mn1Var.e;
                    if ((9223372034707292159L & j2) != 9205357640488583168L && j != 9205357640488583168L) {
                        b1dVarG = qgl.g(j2, j);
                    }
                    jG = b1dVarG != null ? b1dVarG.g() : 0L;
                }
                long jH = rmaVar != null ? rma.h(jG, rmaVar.a) : 0L;
                kibVar.g(libVar, Math.round(Float.intBitsToFloat((int) (jH >> 32))), Math.round(Float.intBitsToFloat((int) (jH & 4294967295L))), 0.0f);
                return woiVar;
            case 5:
                ((h4a) ((vgl) obj3).t).l((c73) obj2);
                return woiVar;
            case 6:
                hod hodVar = (hod) obj3;
                float[] fArr = (float[]) obj2;
                god godVar = (god) obj;
                godVar.getClass();
                for (int i = 0; i < 3; i++) {
                    hodVar.r();
                    hodVar.n(fArr[i], 31.0f, 85.0f);
                    godVar.f(31.0f, 78.4f, 5.6f, 2.2f);
                    hod.o(godVar, 28.2f, 54.4f, 5.6f, 3.2f, 1.4f);
                    hodVar.m();
                }
                return woiVar;
            case 7:
                m7a m7aVar = (m7a) obj3;
                String str3 = (String) obj;
                str3.getClass();
                nv9 nv9Var = ((nz9) ((l0a) obj2).L.q.getValue()).d;
                m7aVar.f(new bu9(str3, nv9Var != null ? nv9Var.b : null));
                return woiVar;
            case 8:
                m7a m7aVar2 = (m7a) obj3;
                String str4 = (String) obj;
                str4.getClass();
                cte cteVar = ((nxe) ((bze) obj2).X.q.getValue()).d;
                m7aVar2.f(new vre(str4, cteVar != null ? cteVar.b : null));
                return woiVar;
            case 9:
                bch bchVar = (bch) obj3;
                gt5 gt5Var3 = (gt5) obj2;
                long jLongValue = ((Long) obj).longValue();
                if (bchVar != null) {
                    bchVar.d(g85.g0);
                }
                gt5Var3.j(new ss2(jLongValue));
                return woiVar;
            case 10:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                ((ut5) obj3).p((wv0) obj2, bool);
                return woiVar;
            case 11:
                eq7 eq7Var = (eq7) obj3;
                xo1 xo1Var = (xo1) obj2;
                ei7 ei7Var = (ei7) obj;
                ei7Var.a();
                if (((Boolean) eq7Var.s.getValue()).booleanValue() || ((Boolean) eq7Var.t.getValue()).booleanValue()) {
                    ph4.U0(ei7Var, xo1Var, 0L, 0L, 0.0f, null, 0, 126);
                }
                return woiVar;
            case 12:
                List list = (List) obj;
                Long l = (Long) list.get(0);
                Long l2 = (Long) list.get(1);
                Object obj4 = list.get(2);
                obj4.getClass();
                int iIntValue = ((Integer) obj4).intValue();
                Object obj5 = list.get(3);
                obj5.getClass();
                u47 u47Var = new u47(iIntValue, ((Integer) obj5).intValue(), 1);
                Object obj6 = list.get(4);
                obj6.getClass();
                return new vs3(l, l2, u47Var, ((Integer) obj6).intValue(), (er3) obj3, (Locale) obj2);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                yz yzVar = (yz) obj3;
                xcd xcdVar = (xcd) obj;
                xcdVar.getClass();
                float fFloatValue = 1.0f - ((Number) yzVar.d()).floatValue();
                float fA = cg5.a(fFloatValue, 0.08f, 1.0f, ((Number) ((c30) obj2).t.getValue()).floatValue());
                xcdVar.c(((Number) yzVar.d()).floatValue());
                xcdVar.o(fA);
                xcdVar.p(fA);
                xcdVar.D(xcdVar.K.b() * 8.0f * fFloatValue);
                return woiVar;
            case 14:
                ((gt5) obj3).j(new cf4(((w04) obj2).h0((int) (((a57) obj).a & 4294967295L))));
                return woiVar;
            case 15:
                Map map2 = (Map) obj3;
                Map map3 = (Map) obj2;
                ccb ccbVar = (ccb) obj;
                ecb ecbVar = ccbVar.b;
                if (ecbVar == null) {
                    return ccbVar;
                }
                mx6<rrc> mx6Var = ecbVar.g;
                ArrayList arrayList = new ArrayList(rl2.t0(mx6Var, 10));
                for (rrc rrcVar : mx6Var) {
                    arrayList.add(jz1.a0(rrcVar, (rb9) (rrcVar.h ? map3 : map2).get(rrcVar.a)));
                }
                v2 v2VarK0 = ayc.k0(arrayList);
                mx6<rrc> mx6Var2 = ecbVar.h;
                ArrayList arrayList2 = new ArrayList(rl2.t0(mx6Var2, 10));
                for (rrc rrcVar2 : mx6Var2) {
                    arrayList2.add(jz1.a0(rrcVar2, (rb9) map3.get(rrcVar2.a)));
                }
                v2 v2VarK1 = ayc.k0(arrayList2);
                mx6<e0d> mx6Var3 = ecbVar.i;
                ArrayList arrayList3 = new ArrayList(rl2.t0(mx6Var3, 10));
                for (e0d e0dVar : mx6Var3) {
                    arrayList3.add(jz1.b0(e0dVar, (rb9) (e0dVar.h ? map3 : map2).get(e0dVar.a)));
                }
                v2 v2VarK2 = ayc.k0(arrayList3);
                mx6<e0d> mx6Var4 = ecbVar.j;
                ArrayList arrayList4 = new ArrayList(rl2.t0(mx6Var4, 10));
                for (e0d e0dVar2 : mx6Var4) {
                    arrayList4.add(jz1.b0(e0dVar2, (rb9) map3.get(e0dVar2.a)));
                }
                v2 v2VarK3 = ayc.k0(arrayList4);
                mx6<n9d> mx6Var5 = ecbVar.d;
                ArrayList arrayList5 = new ArrayList(rl2.t0(mx6Var5, 10));
                for (n9d n9dVar : mx6Var5) {
                    boolean z2 = n9dVar.f;
                    String str5 = n9dVar.a;
                    rb9 rb9Var = (rb9) ((!z2 || n9dVar.h) ? map3 : map2).get(str5);
                    if (rb9Var != null) {
                        String str6 = n9dVar.c;
                        if (str6 == null) {
                            str6 = rb9Var.m;
                        }
                        String str7 = str6;
                        String str8 = n9dVar.d;
                        if (str8 == null) {
                            str8 = rb9Var.n;
                        }
                        String str9 = str8;
                        String str10 = n9dVar.b;
                        int i2 = n9dVar.e;
                        boolean z3 = n9dVar.f;
                        Integer num = n9dVar.g;
                        boolean z4 = n9dVar.h;
                        boolean z5 = n9dVar.i;
                        Integer num2 = n9dVar.j;
                        str5.getClass();
                        str10.getClass();
                        n9dVar = new n9d(str5, str10, str7, str9, i2, z3, num, z4, z5, num2);
                    }
                    arrayList5.add(n9dVar);
                }
                return ccb.a(ccbVar, null, ecb.a(ecbVar, null, ayc.k0(arrayList5), null, null, v2VarK0, v2VarK1, v2VarK2, v2VarK3, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -969, 31), false, null, 13);
            case 16:
                ea4 ea4Var = (ea4) obj3;
                rc5 rc5Var = (rc5) obj;
                rc5Var.getClass();
                int iOrdinal = ((u94) ((e4a) obj2).getValue()).a.ordinal();
                if (iOrdinal == 0) {
                    ea4Var.p(new v84(rc5Var));
                } else if (iOrdinal == 1) {
                    ea4Var.p(new t84(rc5Var));
                } else {
                    if (iOrdinal != 2) {
                        qp3.c();
                        return null;
                    }
                    ea4Var.p(new u84(rc5Var));
                }
                return woiVar;
            case 17:
                k1h k1hVar = (k1h) obj2;
                if (((Boolean) ((tof) obj3).j((hf4) obj)).booleanValue()) {
                    return k1hVar;
                }
                return null;
            case 18:
                e4a e4aVar = (e4a) obj3;
                b41 b41Var = (b41) obj2;
                Uri uri = (Uri) obj;
                String str11 = (String) e4aVar.getValue();
                ja3 ja3Var = null;
                if (str11 != null) {
                    b41Var.getClass();
                    if (uri != null) {
                        i53.A(e9e.r(b41Var), null, null, new l6((Object) b41Var, (Object) str11, (Object) uri, ja3Var, (byte) 4), 3);
                    }
                }
                e4aVar.setValue(null);
                return woiVar;
            case 19:
                kib kibVar2 = (kib) obj;
                kibVar2.getClass();
                kib.s(kibVar2, (lib) obj3, 0, 0, new or4((os4) obj2, b2), 4);
                return woiVar;
            case 20:
                Integer num3 = (Integer) obj;
                num3.getClass();
                ((ut5) obj3).p(num3, Integer.valueOf(((c4b) ((qx3) obj2).e.u).h()));
                return woiVar;
            case 21:
                l8e l8eVar = (l8e) obj;
                l8eVar.getClass();
                j8e.j(l8eVar, ((gvc) obj3).a + " " + ((String) obj2));
                return woiVar;
            case 22:
                v2 v2Var = (v2) obj3;
                mn7 mn7Var = (mn7) obj;
                mn7Var.getClass();
                mn7Var.u0(v2Var.b(), new g6(new qj3((byte) 8), v2Var, (byte) 28), new zb(v2Var, (byte) 4), new cz2(2039820996, true, new tb(v2Var, (h9d) obj2, b4)));
                return woiVar;
            case 23:
                esa esaVar = (esa) obj3;
                x75 x75Var = (x75) obj2;
                f75 f75Var = (f75) obj;
                mx6 mx6Var6 = f75Var.a;
                int iB = mx6Var6 != null ? ((k0) mx6Var6).b() : 0;
                Collection collection = f75Var.a;
                if (collection == null) {
                    collection = dvf.t;
                }
                List list2 = esaVar.a;
                ArrayList arrayList6 = new ArrayList(rl2.t0(list2, 10));
                int i3 = 0;
                for (Object obj7 : list2) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        bn1.b0();
                        throw null;
                    }
                    x75Var.getClass();
                    arrayList6.add(x75.q((rvb) obj7, i3 + iB + 1));
                    i3 = i4;
                }
                return f75.a(f75Var, ayc.k0(ql2.f1(collection, arrayList6)), false, null, esaVar.b != null, false, 6);
            case 24:
                ((Long) obj).longValue();
                ((b4b) obj3).i(((x85) obj2).d());
                return woiVar;
            case 25:
                mx6 mx6Var7 = (mx6) obj3;
                nk7 nk7Var = (nk7) obj;
                nk7Var.getClass();
                nk7Var.t0(((k0) mx6Var7).size(), new g6(new fw4((byte) 17), mx6Var7, (byte) 29), null, new nv1(mx6Var7, (byte) 12), new cz2(-1117249557, true, new tb(mx6Var7, (e4a) obj2, b3)));
                return woiVar;
            case 26:
                ((c3a) obj3).c((oj5) obj2);
                return woiVar;
            case 27:
                rp1 rp1Var = (rp1) obj2;
                if (((AtomicBoolean) obj3).compareAndSet(false, true)) {
                    rp1Var.j(woiVar);
                }
                return woiVar;
            case 28:
                String str12 = (String) obj;
                str12.getClass();
                ((e4a) obj2).setValue(Boolean.FALSE);
                ((vu6) obj3).e(str12);
                return woiVar;
            default:
                c30 c30Var = (c30) obj3;
                xcd xcdVar2 = (xcd) obj;
                xcdVar2.getClass();
                xcdVar2.o(((Number) c30Var.t.getValue()).floatValue());
                xcdVar2.p(((Number) c30Var.t.getValue()).floatValue());
                ((gt5) obj2).j(xcdVar2);
                return woiVar;
        }
    }
}
