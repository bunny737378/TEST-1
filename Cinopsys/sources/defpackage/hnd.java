package defpackage;

import android.content.res.Resources;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hnd implements gt5 {
    public final /* synthetic */ byte q;

    public /* synthetic */ hnd(byte b) {
        this.q = b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [ja3] */
    /* JADX WARN: Type inference failed for: r6v52 */
    @Override // defpackage.gt5
    public final Object j(Object obj) throws Exception {
        byte b = this.q;
        boolean z = false;
        byte b2 = 1;
        woi woiVar = woi.a;
        wu7 wu7Var = 0;
        e5hVar = null;
        e5h e5hVar = null;
        x30Var = null;
        x30 x30Var = null;
        x30Var = null;
        x30 x30Var2 = null;
        x30Var = null;
        x30 x30Var3 = null;
        x30Var = null;
        x30 x30Var4 = null;
        x30Var = null;
        x30 x30Var5 = null;
        x30Var = null;
        x30 x30Var6 = null;
        switch (b) {
            case 0:
                obj.getClass();
                return new kd8(xg7.X((String) obj));
            case 1:
                obj.getClass();
                List list = (List) obj;
                Object obj2 = list.get(0);
                jnd jndVar = knd.C;
                Boolean bool = Boolean.FALSE;
                e77.i(obj2, bool);
                vu7 vu7Var = obj2 != null ? (vu7) jndVar.t.j(obj2) : null;
                vu7Var.getClass();
                float f = vu7Var.a;
                Object obj3 = list.get(1);
                jnd jndVar2 = knd.D;
                e77.i(obj3, bool);
                xu7 xu7Var = obj3 != null ? (xu7) jndVar2.t.j(obj3) : null;
                xu7Var.getClass();
                int i = xu7Var.a;
                Object obj4 = list.get(2);
                jnd jndVar3 = knd.E;
                e77.i(obj4, bool);
                wu7Var = obj4 != null ? (wu7) jndVar3.t.j(obj4) : 0;
                wu7Var.getClass();
                return new yu7(f, i, wu7Var.a);
            case 2:
                obj.getClass();
                float fFloatValue = ((Float) obj).floatValue();
                vu7.a(fFloatValue);
                return new vu7(fFloatValue);
            case 3:
                obj.getClass();
                List list2 = (List) obj;
                Object obj5 = list2.get(0);
                x30 x30Var7 = (e77.i(obj5, Boolean.FALSE) || obj5 == null) ? null : (x30) ((gt5) knd.c.u).j(obj5);
                x30Var7.getClass();
                Object obj6 = list2.get(1);
                Integer num = obj6 != null ? (Integer) obj6 : null;
                num.getClass();
                int iIntValue = num.intValue();
                Object obj7 = list2.get(2);
                Integer num2 = obj7 != null ? (Integer) obj7 : null;
                num2.getClass();
                int iIntValue2 = num2.intValue();
                Object obj8 = list2.get(3);
                String str = obj8 != null ? (String) obj8 : null;
                str.getClass();
                return new a40(iIntValue, iIntValue2, x30Var7, str);
            case 4:
                obj.getClass();
                return new xu7(((Integer) obj).intValue());
            case 5:
                obj.getClass();
                return new wu7(((Integer) obj).intValue());
            case 6:
                obj.getClass();
                List list3 = (List) obj;
                Object obj9 = list3.get(0);
                h40 h40Var = obj9 != null ? (h40) obj9 : null;
                h40Var.getClass();
                switch (h40Var.ordinal()) {
                    case 0:
                        Object obj10 = list3.get(1);
                        pq6 pq6Var = knd.h;
                        if (!e77.i(obj10, Boolean.FALSE) && obj10 != null) {
                            x30Var6 = (x30) ((gt5) pq6Var.u).j(obj10);
                        }
                        x30Var6.getClass();
                        return x30Var6;
                    case 1:
                        Object obj11 = list3.get(1);
                        pq6 pq6Var2 = knd.i;
                        if (!e77.i(obj11, Boolean.FALSE) && obj11 != null) {
                            x30Var5 = (x30) ((gt5) pq6Var2.u).j(obj11);
                        }
                        x30Var5.getClass();
                        return x30Var5;
                    case 2:
                        Object obj12 = list3.get(1);
                        pq6 pq6Var3 = knd.d;
                        if (!e77.i(obj12, Boolean.FALSE) && obj12 != null) {
                            x30Var4 = (x30) ((gt5) pq6Var3.u).j(obj12);
                        }
                        x30Var4.getClass();
                        return x30Var4;
                    case 3:
                        Object obj13 = list3.get(1);
                        pq6 pq6Var4 = knd.e;
                        if (!e77.i(obj13, Boolean.FALSE) && obj13 != null) {
                            x30Var3 = (x30) ((gt5) pq6Var4.u).j(obj13);
                        }
                        x30Var3.getClass();
                        return x30Var3;
                    case 4:
                        Object obj14 = list3.get(1);
                        pq6 pq6Var5 = knd.f;
                        if (!e77.i(obj14, Boolean.FALSE) && obj14 != null) {
                            x30Var2 = (x30) ((gt5) pq6Var5.u).j(obj14);
                        }
                        x30Var2.getClass();
                        return x30Var2;
                    case 5:
                        Object obj15 = list3.get(1);
                        pq6 pq6Var6 = knd.g;
                        if (!e77.i(obj15, Boolean.FALSE) && obj15 != null) {
                            x30Var = (x30) ((gt5) pq6Var6.u).j(obj15);
                        }
                        x30Var.getClass();
                        return x30Var;
                    case 6:
                        Object obj16 = list3.get(1);
                        String str2 = obj16 != null ? (String) obj16 : null;
                        str2.getClass();
                        return jcg.a(str2);
                    default:
                        qp3.c();
                        return null;
                }
            case 7:
                String str3 = obj != null ? (String) obj : null;
                str3.getClass();
                return new wxi(str3);
            case 8:
                obj.getClass();
                List list4 = (List) obj;
                Object obj17 = list4.get(0);
                String str4 = obj17 != null ? (String) obj17 : null;
                str4.getClass();
                Object obj18 = list4.get(1);
                return new nv7(str4, (e77.i(obj18, Boolean.FALSE) || obj18 == null) ? null : (a5h) ((gt5) knd.j.u).j(obj18), null);
            case 9:
                obj.getClass();
                List list5 = (List) obj;
                Object obj19 = list5.get(0);
                jnd jndVar4 = knd.r;
                Boolean bool2 = Boolean.FALSE;
                e77.i(obj19, bool2);
                xyg xygVar = obj19 != null ? (xyg) jndVar4.t.j(obj19) : null;
                xygVar.getClass();
                int i2 = xygVar.a;
                Object obj20 = list5.get(1);
                jnd jndVar5 = knd.s;
                e77.i(obj20, bool2);
                n0h n0hVar = obj20 != null ? (n0h) jndVar5.t.j(obj20) : null;
                n0hVar.getClass();
                int i3 = n0hVar.a;
                Object obj21 = list5.get(2);
                jnd jndVar6 = knd.w;
                e77.i(obj21, bool2);
                e6h e6hVar = obj21 != null ? (e6h) jndVar6.t.j(obj21) : null;
                e6hVar.getClass();
                long j = e6hVar.a;
                Object obj22 = list5.get(3);
                h4h h4hVar = h4h.c;
                h4h h4hVar2 = (e77.i(obj22, bool2) || obj22 == null) ? null : (h4h) ((gt5) knd.m.u).j(obj22);
                Object obj23 = list5.get(4);
                pjb pjbVar = (e77.i(obj23, bool2) || obj23 == null) ? null : (pjb) ((gt5) dok.J0.u).j(obj23);
                Object obj24 = list5.get(5);
                yu7 yu7Var = yu7.d;
                yu7 yu7Var2 = (e77.i(obj24, bool2) || obj24 == null) ? null : (yu7) ((gt5) knd.B.u).j(obj24);
                Object obj25 = list5.get(6);
                ku7 ku7Var = (e77.i(obj25, bool2) || obj25 == null) ? null : (ku7) ((gt5) dok.L0.u).j(obj25);
                ku7Var.getClass();
                int i4 = ku7Var.a;
                Object obj26 = list5.get(7);
                jnd jndVar7 = knd.t;
                e77.i(obj26, bool2);
                fr6 fr6Var = obj26 != null ? (fr6) jndVar7.t.j(obj26) : null;
                fr6Var.getClass();
                int i5 = fr6Var.a;
                Object obj27 = list5.get(8);
                pq6 pq6Var7 = dok.M0;
                if (!e77.i(obj27, bool2) && obj27 != null) {
                    e5hVar = (e5h) ((gt5) pq6Var7.u).j(obj27);
                }
                return new t3b(i2, i3, j, h4hVar2, pjbVar, yu7Var2, i4, i5, e5hVar);
            case 10:
                return new lqd(((Integer) obj).intValue());
            case 11:
                ma7 ma7Var = (ma7) obj;
                ma7Var.getClass();
                ma7Var.c = true;
                return woiVar;
            case 12:
                k3b k3bVar = (k3b) obj;
                k3bVar.getClass();
                return ((pb8) k3bVar.t).b;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                k3b k3bVar2 = (k3b) obj;
                k3bVar2.getClass();
                return Long.valueOf(((pb8) k3bVar2.t).o);
            case 14:
                x1j x1jVar = (x1j) obj;
                x1jVar.getClass();
                String str5 = x1jVar.c;
                return e77.i(str5, "unknown") ? "" : str5;
            case 15:
                x1j x1jVar2 = (x1j) obj;
                x1jVar2.getClass();
                return Long.valueOf(x1jVar2.a);
            case 16:
                zh2 zh2Var = (zh2) obj;
                zh2Var.getClass();
                amf amfVar = (amf) zh2Var.b;
                if (amfVar.a != null) {
                    oqc oqcVar = amfVar.b;
                    if (oqcVar != null) {
                        zh2Var.a(pp6.L, new fhf(new ef8("SimklRetry"), oqcVar, null));
                        return woiVar;
                    }
                    ds.i("SimklRetry needs a RateLimitStateHolder");
                } else {
                    ds.i("SimklRetry needs a SimklGlobalRateLimiter");
                }
                return null;
            case 17:
                zh2 zh2Var2 = (zh2) obj;
                zh2Var2.getClass();
                zh2Var2.a(pp6.L, new uy8(b2, wu7Var, ((i4f) zh2Var2.b).a));
                return woiVar;
            case 18:
                zh2 zh2Var3 = (zh2) obj;
                zh2Var3.getClass();
                i9a i9aVar = ((k6f) zh2Var3.b).a;
                if (i9aVar != null) {
                    zh2Var3.a(pp6.L, new ahf(i9aVar, wu7Var, b2));
                    return woiVar;
                }
                ds.i("SimklCommonQuery needs an ApiKeyProvider");
                return null;
            case 19:
                zh2 zh2Var4 = (zh2) obj;
                zh2Var4.getClass();
                okf okfVar = (okf) zh2Var4.b;
                eaf eafVar = okfVar.a;
                if (eafVar != null) {
                    p8f p8fVar = okfVar.b;
                    if (p8fVar != null) {
                        zh2Var4.a(pp6.L, new dhf(okfVar.d, eafVar, okfVar.c, p8fVar, null));
                        return woiVar;
                    }
                    ds.i("SimklRateLimit needs a SimklQuotaSink");
                } else {
                    ds.i("SimklRateLimit needs a SimklGlobalRateLimiter");
                }
                return null;
            case 20:
                zh2 zh2Var5 = (zh2) obj;
                zh2Var5.getClass();
                i9a i9aVar2 = ((t5f) zh2Var5.b).a;
                if (i9aVar2 != null) {
                    zh2Var5.a(pp6.L, new ahf(i9aVar2, wu7Var, z ? 1 : 0));
                    return woiVar;
                }
                ds.i("SimklCdnQuery needs an ApiKeyProvider");
                return null;
            case 21:
                return woiVar;
            case 22:
                return woiVar;
            case 23:
                j8e.h((l8e) obj);
                return woiVar;
            case 24:
                Resources resources = (Resources) obj;
                resources.getClass();
                return Boolean.valueOf((resources.getConfiguration().uiMode & 48) == 32);
            case 25:
                bjd bjdVar = (bjd) obj;
                bjdVar.getClass();
                jjd jjdVarF0 = bjdVar.f0("SELECT DISTINCT work_spec_id FROM SystemIdInfo");
                try {
                    ArrayList arrayList = new ArrayList();
                    while (jjdVarF0.Z()) {
                        arrayList.add(jjdVarF0.L(0));
                    }
                    jjdVarF0.close();
                    return arrayList;
                } catch (Throwable th) {
                    jjdVarF0.close();
                    throw th;
                }
            case 26:
                qih qihVar = (qih) obj;
                qihVar.getClass();
                qihVar.a = "eyJhbGciOiJIUzI1NiJ9.eyJhdWQiOiI5NWJlN2Q5NTZjMWYxZmM5ZThlNDRjMmZlYjQ1NzFlNSIsIm5iZiI6MTUzMjE5OTQ0MC40MjcsInN1YiI6IjViNTM4MjEwMGUwYTI2MjMxZjAxNjY2NyIsInNjb3BlcyI6WyJhcGlfcmVhZCJdLCJ2ZXJzaW9uIjoxfQ.yHXGurh7juRMoqaXWWDkQN-cUa4BYtmevZPAqg4SWnE";
                return woiVar;
            case 27:
                zh2 zh2Var6 = (zh2) obj;
                zh2Var6.getClass();
                zh2Var6.a(pp6.L, new wi((Object) ((qih) zh2Var6.b).a, (ja3) wu7Var, (byte) 14));
                return woiVar;
            case 28:
                zh2 zh2Var7 = (zh2) obj;
                zh2Var7.getClass();
                zh2Var7.a(pp6.L, new wi((Object) ((eeh) zh2Var7.b).a, (ja3) wu7Var, (byte) 13));
                return woiVar;
            default:
                zh2 zh2Var8 = (zh2) obj;
                zh2Var8.getClass();
                ulh ulhVar = ((rlh) zh2Var8.b).a;
                if (ulhVar != null) {
                    zh2Var8.a(pp6.L, new glh(ulhVar, null));
                    return woiVar;
                }
                ds.i("TmdbRateLimit needs a TmdbRateLimiter");
                return null;
        }
    }
}
