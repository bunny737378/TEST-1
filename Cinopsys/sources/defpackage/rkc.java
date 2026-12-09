package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class rkc implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;

    public rkc(qe8 qe8Var, ooi ooiVar, wlc wlcVar) {
        this.q = (byte) 2;
        this.t = qe8Var;
        this.u = ooiVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        String strC;
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj = this.u;
        Object obj2 = this.t;
        switch (b) {
            case 0:
                StringBuilder sb = new StringBuilder(ql2.R0(((qe8) obj2).a(), "", null, null, null, 62));
                sb.append(' ');
                return tb2.r(new Object[]{((o1d) obj).q}, 1, "Found existing purchase for SKU: %s", sb);
            case 1:
                StringBuilder sb2 = new StringBuilder(ql2.R0(((qe8) obj2).a(), "", null, null, null, 62));
                sb2.append(' ');
                return tb2.r(new Object[]{ql2.R0(((xlc) ((wlc) obj).i).c, null, null, null, null, 63)}, 1, "Products request finished for %s", sb2);
            case 2:
                StringBuilder sb3 = new StringBuilder(ql2.R0(((qe8) obj2).a(), "", null, null, null, 62));
                sb3.append(' ');
                ooi ooiVar = (ooi) obj;
                String str = ooiVar.b;
                String str2 = ooiVar.c;
                int i = ooiVar.d;
                if (i == 0) {
                    strC = "UNKNOWN";
                } else if (i == 2) {
                    strC = "INVALID_PRODUCT_ID_FORMAT";
                } else if (i != 3) {
                    strC = i != 4 ? bjb.C(i, "UNKNOWN_STATUS_CODE: ") : "NO_ELIGIBLE_OFFER";
                } else {
                    strC = "PRODUCT_NOT_FOUND";
                }
                return tb2.r(new Object[]{str, str2, strC, ooiVar.e}, 4, "Product not found: %s - Product Type: %s, Reason: %s, Serialized doc ID: %s", sb3);
            case 3:
                ((gt5) obj2).j(((nfh) obj).a);
                return woiVar;
            case 4:
                ((gt5) obj2).j(Integer.valueOf(((h0e) obj).a));
                return woiVar;
            case 5:
                ((gt5) obj2).j((mui) obj);
                return woiVar;
            case 6:
                ((gt5) obj2).j((jce) obj);
                return woiVar;
            case 7:
                ((gt5) obj2).j((kb0) obj);
                return woiVar;
            case 8:
                StringBuilder sb4 = new StringBuilder(ql2.R0(((qe8) obj2).a(), "", null, null, null, 62));
                sb4.append(' ');
                StringBuilder sb5 = new StringBuilder("Found ");
                ArrayList arrayList = (ArrayList) obj;
                sb5.append(arrayList.size());
                sb5.append(" RevenueCat keys to migrate: ");
                sb5.append(arrayList);
                sb4.append(sb5.toString());
                return sb4.toString();
            case 9:
                ((gt5) obj2).j(((twf) obj).a);
                return woiVar;
            case 10:
                ((gt5) obj2).j(((uwf) obj).a);
                return woiVar;
            case 11:
                ((gt5) obj2).j(Integer.valueOf(((lgb) obj).a));
                return woiVar;
            case 12:
                w9h w9hVar = (w9h) obj;
                ((ut5) obj2).p(Integer.valueOf(w9hVar.a), Integer.valueOf(w9hVar.b));
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                ((gt5) obj2).j(Integer.valueOf(((x9h) obj).a));
                return woiVar;
            case 14:
                StringBuilder sb6 = new StringBuilder(ql2.R0(((qe8) obj2).a(), "", null, null, null, 62));
                sb6.append(' ');
                return tb2.r(new Object[]{(List) obj}, 1, "There were some subscriber attributes errors: %s", sb6);
            default:
                ((gt5) obj2).j(((snh) obj).c);
                return woiVar;
        }
    }

    public /* synthetic */ rkc(Object obj, Object obj2, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
    }
}
