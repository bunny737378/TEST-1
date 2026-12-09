package defpackage;

import android.util.Log;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ln implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ gt5 t;

    public /* synthetic */ ln(gt5 gt5Var, byte b) {
        this.q = b;
        this.t = gt5Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        gt5 gt5Var = this.t;
        switch (b) {
            case 0:
                ujc ujcVar = (ujc) obj;
                ujcVar.getClass();
                Log.e("[Purchases] - ERROR", String.format("Error obtaining storefront in Amazon: %s", Arrays.copyOf(new Object[]{ujcVar}, 1)));
                gt5Var.j(ujcVar);
                break;
            case 1:
                Map map = (Map) obj;
                map.getClass();
                gt5Var.j(ql2.y1(map.values()));
                break;
            case 2:
                gt5Var.j(Integer.valueOf((int) (((a57) obj).a & 4294967295L)));
                break;
            case 3:
                ei7 ei7Var = (ei7) obj;
                gt5Var.j(ei7Var);
                ei7Var.a();
                break;
            case 4:
                String str = (String) obj;
                str.getClass();
                gt5Var.j(new c0g(str, i0g.u));
                break;
            case 5:
                String str2 = (String) obj;
                str2.getClass();
                gt5Var.j(new c0g(str2, i0g.v));
                break;
            case 6:
                vrc vrcVar = (vrc) obj;
                vrcVar.getClass();
                gt5Var.j(vrcVar);
                break;
            case 7:
                w55 w55Var = (w55) obj;
                w55Var.getClass();
                gt5Var.j(w55Var);
                break;
            case 8:
                f44 f44Var = (f44) obj;
                f44Var.getClass();
                gt5Var.j(f44Var);
                break;
            case 9:
                uc2 uc2Var = (uc2) obj;
                uc2Var.getClass();
                gt5Var.j(uc2Var);
                break;
            case 10:
                String str3 = (String) obj;
                str3.getClass();
                gt5Var.j(new qvb(str3));
                break;
            case 11:
                String str4 = (String) obj;
                str4.getClass();
                gt5Var.j(new c0g(str4, i0g.t));
                break;
            case 12:
                euh euhVar = (euh) obj;
                euhVar.getClass();
                gt5Var.j(new ts2(euhVar));
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                yth ythVar = (yth) obj;
                ythVar.getClass();
                gt5Var.j(new vs2(ythVar));
                break;
            case 14:
                yth ythVar2 = (yth) obj;
                ythVar2.getClass();
                gt5Var.j(new bs2(ythVar2));
                break;
            case 15:
                String str5 = (String) obj;
                str5.getClass();
                gt5Var.j(new gt2(str5));
                break;
            case 16:
                gt5Var.j(new et2(((Long) obj).longValue()));
                break;
            case 17:
                gt5Var.j(new xs2(((Long) obj).longValue()));
                break;
            case 18:
                gt5Var.j(new qs2(((Long) obj).longValue()));
                break;
            case 19:
                yth ythVar3 = (yth) obj;
                ythVar3.getClass();
                gt5Var.j(new bt2(ythVar3));
                break;
            case 20:
                yth ythVar4 = (yth) obj;
                ythVar4.getClass();
                gt5Var.j(new at2(ythVar4));
                break;
            case 21:
                gt5Var.j(new ws2(((Long) obj).longValue()));
                break;
            case 22:
                gt5Var.j(new ht2(((Boolean) obj).booleanValue()));
                break;
            case 23:
                String str6 = (String) obj;
                str6.getClass();
                gt5Var.j(new gt2(str6));
                break;
            case 24:
                gt5Var.j(new ht2(((Boolean) obj).booleanValue()));
                break;
            case 25:
                m58 m58Var = (m58) obj;
                if (m58Var != null) {
                    gt5Var.j(m58Var);
                }
                break;
            case 26:
                s58 s58Var = (s58) obj;
                if (s58Var != null) {
                    gt5Var.j(s58Var);
                }
                break;
            case 27:
                z9h z9hVar = (z9h) obj;
                z9hVar.getClass();
                gt5Var.j(new u24(z9hVar));
                break;
            case 28:
                zd9 zd9Var = (zd9) obj;
                zd9Var.getClass();
                gt5Var.j(new h34(zd9Var));
                break;
            default:
                gvc gvcVar = (gvc) obj;
                gvcVar.getClass();
                Integer num = gvcVar.e;
                Integer num2 = gvcVar.f;
                if (num != null && num2 != null) {
                    gt5Var.j(new k3b(num, num2));
                }
                break;
        }
        return woiVar;
    }
}
