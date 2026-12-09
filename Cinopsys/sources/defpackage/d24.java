package defpackage;

import android.net.Uri;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d24 implements gt5 {
    public final /* synthetic */ byte q;

    public /* synthetic */ d24(byte b) {
        this.q = b;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                String str = (String) obj;
                str.getClass();
                if (str.length() <= 0) {
                    return str;
                }
                StringBuilder sb = new StringBuilder();
                String strValueOf = String.valueOf(str.charAt(0));
                strValueOf.getClass();
                String upperCase = strValueOf.toUpperCase(Locale.ROOT);
                upperCase.getClass();
                sb.append((Object) upperCase);
                sb.append(str.substring(1));
                return sb.toString();
            case 1:
                return ((lv1) t94.a.get(((Integer) obj).intValue())).name();
            case 2:
                ((fl7) obj).getClass();
                return new x56(v76.e(fl7.b));
            case 3:
                ((fl7) obj).getClass();
                return new x56(v76.e(fl7.b));
            case 4:
                ((fl7) obj).getClass();
                return new x56(v76.e(fl7.b));
            case 5:
                fw1 fw1Var = (fw1) obj;
                fw1Var.getClass();
                return fw1.a(fw1Var, false, false, 59);
            case 6:
                fw1 fw1Var2 = (fw1) obj;
                fw1Var2.getClass();
                return fw1.a(fw1Var2, true, false, 47);
            case 7:
                fw1 fw1Var3 = (fw1) obj;
                fw1Var3.getClass();
                return fw1.a(fw1Var3, false, false, 55);
            case 8:
                fw1 fw1Var4 = (fw1) obj;
                fw1Var4.getClass();
                return fw1.a(fw1Var4, false, true, 31);
            case 9:
                return fw1.a((fw1) obj, false, false, 31);
            case 10:
                ev1 ev1Var = (ev1) obj;
                return new iji(ev1Var.a, Integer.valueOf(ev1Var.i), Integer.valueOf(ev1Var.j));
            case 11:
                ev1 ev1Var2 = (ev1) obj;
                return new iji(ev1Var2.a, Integer.valueOf(ev1Var2.i), Integer.valueOf(ev1Var2.j));
            case 12:
                cw1 cw1Var = (cw1) obj;
                return new k3b(cw1Var.a, cw1Var.i);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return fw1.a((fw1) obj, false, false, 47);
            case 14:
                ev1 ev1Var3 = (ev1) obj;
                return new iji(ev1Var3.a, Integer.valueOf(ev1Var3.i), Integer.valueOf(ev1Var3.j));
            case 15:
                ev1 ev1Var4 = (ev1) obj;
                return new iji(ev1Var4.a, Integer.valueOf(ev1Var4.i), Integer.valueOf(ev1Var4.j));
            case 16:
                cw1 cw1Var2 = (cw1) obj;
                return new k3b(cw1Var2.a, cw1Var2.i);
            case 17:
                nab nabVar = (nab) obj;
                nabVar.getClass();
                int i = yc4.a[nabVar.ordinal()];
                if (i == 1) {
                    return "greedy";
                }
                if (i == 2) {
                    return "lazy";
                }
                qp3.c();
                return null;
            case 18:
                rag ragVar = (rag) obj;
                ragVar.getClass();
                String lowerCase = ragVar.q.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                return lowerCase;
            case 19:
            case 20:
                return woiVar;
            case 21:
                return Integer.valueOf(((Integer) obj).intValue() / 10);
            case 22:
                String str2 = (String) obj;
                str2.getClass();
                String strEncode = Uri.encode(str2);
                strEncode.getClass();
                return strEncode;
            case 23:
                return new a57(0L);
            case 24:
            case 25:
            case 26:
            case 27:
                ((Integer) obj).getClass();
                return 0;
            case 28:
                return new a57(0L);
            default:
                Enum r8 = (Enum) obj;
                r8.getClass();
                String lowerCase2 = r8.name().toLowerCase(Locale.ROOT);
                lowerCase2.getClass();
                return lowerCase2;
        }
    }
}
