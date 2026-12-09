package defpackage;

import android.content.Context;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zh implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;

    public /* synthetic */ zh(Object obj, Object obj2, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
    }

    @Override // defpackage.et5
    public final Object b() {
        Object value;
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj = this.u;
        Object obj2 = this.t;
        switch (b) {
            case 0:
                li liVar = (li) obj2;
                String str = ((mi) obj).a;
                liVar.getClass();
                str.getClass();
                n5g n5gVar = liVar.h;
                ei eiVar = (ei) n5gVar.getValue();
                if (!str.equals(eiVar.d) || eiVar.e == null) {
                    do {
                        value = n5gVar.getValue();
                    } while (!n5gVar.i(value, ei.a((ei) value, null, null, str, null, false, null, null, false, false, 1991)));
                    liVar.f(str);
                }
                return woiVar;
            case 1:
                StringBuilder sb = new StringBuilder(ql2.R0(((qe8) obj2).a(), "", null, null, null, 62));
                sb.append(' ');
                return tb2.r(new Object[]{((JSONObject) obj).toString()}, 1, "Received receipt data: \n %s", sb);
            case 2:
                ((gt5) obj2).j(((hf0) obj).b);
                return woiVar;
            case 3:
                StringBuilder sb2 = new StringBuilder(ql2.R0(((qe8) obj2).a(), "", null, null, null, 62));
                sb2.append(' ');
                return tb2.r(new Object[]{Boolean.valueOf(((zg1) obj).a.a())}, 1, "Billing is unavailable. Will retry with backoff. App is in background: %s", sb2);
            case 4:
                StringBuilder sb3 = new StringBuilder(ql2.R0(((qe8) obj2).a(), "", null, null, null, 62));
                sb3.append(' ');
                return tb2.r(new Object[]{(xg1) obj}, 1, "Ending connection for %s", sb3);
            case 5:
                StringBuilder sb4 = new StringBuilder(ql2.R0(((qe8) obj2).a(), "", null, null, null, 62));
                sb4.append(' ');
                return tb2.r(new Object[]{((o46) obj).a}, 1, "Found active purchase for %s. Not setting obfuscatedAccountId so Google Play can apply the subscription's default replacement mode.", sb4);
            case 6:
                StringBuilder sb5 = new StringBuilder(ql2.R0(((qe8) obj2).a(), "", null, null, null, 62));
                sb5.append(' ');
                return tb2.r(new Object[]{((p46) obj).a()}, 1, "Purchasing product: %s", sb5);
            case 7:
                StringBuilder sb6 = new StringBuilder(ql2.R0(((qe8) obj2).a(), "", null, null, null, 62));
                sb6.append(' ');
                return tb2.r(new Object[]{(IllegalStateException) obj}, 1, "There was an IllegalStateException when connecting to BillingClient. This has been reported to occur on Samsung devices in unknown circumstances.\nException: %s", sb6);
            case 8:
                ((yj1) obj2).e(new oj1(((zb6) obj).a));
                return woiVar;
            case 9:
                ((yj1) obj2).e(new nj1(((mj1) obj).a));
                return woiVar;
            case 10:
                ((gt5) obj2).j(new fs2((wq2) obj));
                return woiVar;
            case 11:
                e4a e4aVar = (e4a) obj;
                Set set = (Set) e4aVar.getValue();
                long j = ((yth) obj2).a;
                e4aVar.setValue(set.contains(Long.valueOf(j)) ? cce.k0(set, Long.valueOf(j)) : cce.o0(set, Long.valueOf(j)));
                return woiVar;
            case 12:
                gt5 gt5Var = (gt5) obj2;
                s22 s22Var = (s22) obj;
                c12 c12Var = s22Var.b;
                if9 if9Var = s22Var.a;
                gt5Var.j(c12Var == c12.q ? new pgb(if9Var.b, if9Var.d, null, if9Var.f) : aab.s0(if9Var));
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                StringBuilder sb7 = new StringBuilder(ql2.R0(((qe8) obj2).a(), "", null, null, null, 62));
                sb7.append(' ');
                return tb2.r(new Object[]{(v66) obj}, 1, "We can't find the cached response, but call has already been retried. Returning result from backend: %s", sb7);
            case 14:
                ((gt5) obj2).j((w35) obj);
                return woiVar;
            case 15:
                e4a e4aVar2 = (e4a) obj;
                Set set2 = (Set) e4aVar2.getValue();
                int i = ((ac4) obj2).a;
                e4aVar2.setValue(set2.contains(Integer.valueOf(i)) ? cce.k0((Set) e4aVar2.getValue(), Integer.valueOf(i)) : cce.o0((Set) e4aVar2.getValue(), Integer.valueOf(i)));
                return woiVar;
            case 16:
                sk5 sk5Var = (sk5) obj;
                ((ut5) obj2).p(Long.valueOf(sk5Var.a), sk5Var.c.d);
                return woiVar;
            case 17:
                ((gt5) obj2).j((qw5) obj);
                return woiVar;
            case 18:
                ((gt5) obj2).j(((uw5) obj).e);
                return woiVar;
            case 19:
                ((gt5) obj2).j(((i85) obj).a);
                return woiVar;
            case 20:
                String str2 = (String) obj2;
                if (str2 != null) {
                    ez1.P((Context) obj, str2);
                }
                return woiVar;
            case 21:
                StringBuilder sb8 = new StringBuilder(ql2.R0(((qe8) obj2).a(), "", null, null, null, 62));
                sb8.append(' ');
                return tb2.r(new Object[]{Integer.valueOf(((Map) obj).size())}, 1, "Building offerings response with %d products", sb8);
            case 22:
                StringBuilder sb9 = new StringBuilder(ql2.R0(((qe8) obj2).a(), "", null, null, null, 62));
                sb9.append(' ');
                return tb2.r(new Object[]{((JSONException) obj).getLocalizedMessage()}, 1, "JSONException when building Offerings object. Message: %s", sb9);
            case 23:
                prc prcVar = (prc) obj;
                ((vt5) obj2).g(prcVar.c, Integer.valueOf(prcVar.d), prcVar.i);
                return woiVar;
            case 24:
                nrc nrcVar = (nrc) obj;
                ((wt5) obj2).n(nrcVar.c, Integer.valueOf(nrcVar.d), Integer.valueOf(nrcVar.e), nrcVar.l);
                return woiVar;
            case 25:
                ((gt5) obj2).j((rvb) obj);
                return woiVar;
            case 26:
                ((gt5) obj2).j((ne6) obj);
                return woiVar;
            case 27:
                ((gt5) obj2).j(Integer.valueOf(((rgc) obj).b));
                return woiVar;
            case 28:
                StringBuilder sb10 = new StringBuilder(ql2.R0(((qe8) obj2).a(), "", null, null, null, 62));
                sb10.append(' ');
                return tb2.r(new Object[]{((oag) obj).getId()}, 1, "Purchasing product: %s", sb10);
            default:
                StringBuilder sb11 = new StringBuilder(ql2.R0(((qe8) obj2).a(), "", null, null, null, 62));
                sb11.append(' ');
                return tb2.r(new Object[]{((k90) obj).j}, 1, "Package name - %s", sb11);
        }
    }
}
