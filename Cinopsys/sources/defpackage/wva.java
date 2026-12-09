package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class wva implements gt5 {
    public final /* synthetic */ byte q;

    public /* synthetic */ wva(a14 a14Var) {
        this.q = (byte) 20;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0090  */
    @Override // defpackage.gt5
    public final Object j(Object obj) {
        String str;
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ym9 ym9Var = (ym9) obj;
                ym9Var.getClass();
                return ym9Var;
            case 1:
                ym9 ym9Var2 = (ym9) obj;
                ym9Var2.getClass();
                return ym9.b(ym9Var2, null, false, null, null, null, null, null, null, null, false, null, false, null, 8388351);
            case 2:
                return awa.n(false, null, (ym9) obj);
            case 3:
                ym9 ym9Var3 = (ym9) obj;
                ym9Var3.getClass();
                return ym9.b(ym9Var3, null, false, null, null, null, null, null, null, null, false, null, false, null, 8388351);
            case 4:
                k3b k3bVar = (k3b) obj;
                k3bVar.getClass();
                return (Comparable) k3bVar.q;
            case 5:
                k3b k3bVar2 = (k3b) obj;
                k3bVar2.getClass();
                return (Comparable) k3bVar2.t;
            case 6:
                qti qtiVar = (qti) obj;
                qtiVar.getClass();
                return Long.valueOf(qtiVar.a);
            case 7:
                bea beaVar = (bea) obj;
                beaVar.getClass();
                return Long.valueOf(beaVar.a);
            case 8:
                an5 an5Var = (an5) obj;
                an5Var.getClass();
                return Integer.valueOf(an5Var.a);
            case 9:
                m4b m4bVar = (m4b) obj;
                m4bVar.getClass();
                StringBuilder sb = new StringBuilder("position ");
                sb.append(m4bVar.a);
                sb.append(": '");
                return tb2.p(sb, (String) m4bVar.b.b(), '\'');
            case 10:
                lg2 lg2Var = (lg2) obj;
                lg2Var.getClass();
                id7 id7Var = z9b.b;
                lg2Var.a("paywallIdentifier", id7Var.e(), (12 & 8) == 0);
                lg2Var.a("presentedOfferingContext", iqb.d, (12 & 8) == 0);
                lg2Var.a("paywallRevision", y47.b, (12 & 8) == 0);
                lg2Var.a("sessionIdentifier", wli.b, (12 & 8) == 0);
                crb crbVar = ocg.b;
                lg2Var.a("displayMode", crbVar, (12 & 8) == 0);
                lg2Var.a("localeIdentifier", crbVar, (12 & 8) == 0);
                lg2Var.a("darkMode", al1.b, (12 & 8) == 0);
                lg2Var.a("exitOfferType", z9b.d.e(), (12 & 8) == 0);
                lg2Var.a("exitOfferingIdentifier", id7Var.e(), (12 & 8) == 0);
                lg2Var.a("packageIdentifier", id7Var.e(), (12 & 8) == 0);
                lg2Var.a("productIdentifier", id7Var.e(), (12 & 8) == 0);
                lg2Var.a("errorCode", z9b.c.e(), (12 & 8) == 0);
                lg2Var.a("errorMessage", id7Var.e(), (12 & 8) == 0);
                lg2Var.a("offeringIdentifier", crbVar, (12 & 8) == 0);
                lg2Var.a("workflowId", id7Var.e(), (12 & 8) == 0);
                lg2Var.a("stepId", id7Var.e(), (12 & 8) == 0);
                lg2Var.a("traceId", id7Var.e(), (12 & 8) == 0);
                return woiVar;
            case 11:
                Integer numG0 = edg.G0(10, xcg.N0((String) obj));
                return Integer.valueOf(numG0 != null ? numG0.intValue() : 0);
            case 12:
                e9g e9gVar = (e9g) obj;
                e9gVar.getClass();
                return e9gVar.a();
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                ((n00) obj).getClass();
                return rn3.e0(qr4.f(ayc.o0(300, 0, null, 6), 0.0f, 2), qr4.g(ayc.o0(200, 0, null, 6), 0.0f, 2));
            case 14:
                ((fc5) obj).getClass();
                return woiVar;
            case 15:
                String str2 = (String) obj;
                str2.getClass();
                gu3 gu3Var = gu3.a;
                ea8 ea8VarF = gu3.F(str2);
                if (ea8VarF != null) {
                    return Long.valueOf(ea8VarF.q.toEpochDay());
                }
                return null;
            case 16:
                String str3 = (String) obj;
                str3.getClass();
                gu3 gu3Var2 = gu3.a;
                ea8 ea8VarF2 = gu3.F(str3);
                if (ea8VarF2 != null) {
                    return Long.valueOf(ea8VarF2.q.toEpochDay());
                }
                return null;
            case 17:
                phb phbVar = (phb) obj;
                phbVar.getClass();
                return new k3b(Integer.valueOf(phbVar.b), Boolean.valueOf(phbVar.c));
            case 18:
                nx4 nx4Var = (nx4) obj;
                nx4Var.getClass();
                return nx4Var.f;
            case 19:
                Integer num = (Integer) obj;
                num.intValue();
                return String.format("E%02d", Arrays.copyOf(new Object[]{num}, 1));
            case 20:
                throw lra.k(obj);
            case 21:
                nnb nnbVar = (nnb) obj;
                if (nnbVar.isAttachedToWindow()) {
                    nnbVar.r();
                }
                return woiVar;
            case 22:
                lg2 lg2Var2 = (lg2) obj;
                lg2Var2.getClass();
                lg2Var2.a("offeringIdentifier", ocg.b, (12 & 8) == 0);
                id7 id7Var2 = iqb.b;
                lg2Var2.a("placementIdentifier", id7Var2.e(), (12 & 8) == 0);
                lg2Var2.a("targetingContext", iqb.c.e(), (12 & 8) == 0);
                lg2Var2.a("checkpointIdentifier", id7Var2.e(), (12 & 8) == 0);
                lg2Var2.a("traceId", id7Var2.e(), (12 & 8) == 0);
                lg2Var2.a("workflowId", id7Var2.e(), (12 & 8) == 0);
                lg2Var2.a("stepId", id7Var2.e(), (12 & 8) == 0);
                lg2Var2.a("blobRef", id7Var2.e(), (12 & 8) == 0);
                return woiVar;
            case 23:
                lg2 lg2Var3 = (lg2) obj;
                lg2Var3.getClass();
                lg2Var3.a("billing_period", dcb.b, (12 & 8) == 0);
                lg2Var3.a("recurrence_mode", f1d.b, (12 & 8) == 0);
                lg2Var3.a("billing_cycle_count", vqb.b.e(), (12 & 8) == 0);
                lg2Var3.a("price", tqb.b, (12 & 8) == 0);
                return woiVar;
            case 24:
                vtg vtgVar = (vtg) obj;
                vtgVar.getClass();
                return vtgVar.l();
            case 25:
                Context context = (Context) obj;
                List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(new Intent().setAction("android.intent.action.PROCESS_TEXT").setType("text/plain"), 0);
                ArrayList arrayList = new ArrayList(listQueryIntentActivities.size());
                int size = listQueryIntentActivities.size();
                for (int i = 0; i < size; i++) {
                    ResolveInfo resolveInfo = listQueryIntentActivities.get(i);
                    ResolveInfo resolveInfo2 = resolveInfo;
                    if (context.getPackageName().equals(resolveInfo2.activityInfo.packageName)) {
                        arrayList.add(resolveInfo);
                    } else {
                        ActivityInfo activityInfo = resolveInfo2.activityInfo;
                        if (activityInfo.exported && ((str = activityInfo.permission) == null || context.checkSelfPermission(str) == 0)) {
                            arrayList.add(resolveInfo);
                        }
                    }
                }
                return arrayList;
            case 26:
                return new cf4((((cf4) obj).q * 0.65f) + 0.0f);
            case 27:
                ((Float) obj).getClass();
                return woiVar;
            case 28:
                ((l8e) obj).getClass();
                return woiVar;
            default:
                ((l8e) obj).getClass();
                return woiVar;
        }
    }

    public /* synthetic */ wva(byte b) {
        this.q = b;
    }
}
