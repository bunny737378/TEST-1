package defpackage;

import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class fw4 implements gt5 {
    public final /* synthetic */ byte q;

    public /* synthetic */ fw4(byte b) {
        this.q = b;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        List listO;
        byte b = this.q;
        float fIntBitsToFloat = 0.0f;
        byte b2 = 0;
        byte b3 = 2;
        byte b4 = 1;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((n00) obj).getClass();
                return rn3.e0(qr4.f(ayc.o0(300, 0, null, 6), 0.0f, 2), qr4.g(ayc.o0(200, 0, null, 6), 0.0f, 2));
            case 1:
                return Integer.valueOf(((Integer) obj).intValue() / 4);
            case 2:
                String str = (String) obj;
                str.getClass();
                return new JSONObject(str);
            case 3:
                xcd xcdVar = (xcd) obj;
                xcdVar.getClass();
                xcdVar.g(1);
                return woiVar;
            case 4:
                xcd xcdVar2 = (xcd) obj;
                xcdVar2.getClass();
                xcdVar2.g(1);
                return woiVar;
            case 5:
                ei7 ei7Var = (ei7) obj;
                ei7Var.getClass();
                ei7Var.a();
                float fY0 = ei7Var.y0(24.0f);
                oy1 oy1Var = ei7Var.q;
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (oy1Var.i() >> 32));
                if (fY0 > fIntBitsToFloat2) {
                    fY0 = fIntBitsToFloat2;
                }
                long j = 0;
                long j2 = -72057594037927936L;
                if (ei7Var.getLayoutDirection() == eh7.q) {
                    listO = bn1.O(new wl2(j2), new wl2(j));
                    fIntBitsToFloat = Float.intBitsToFloat((int) (oy1Var.i() >> 32)) - fY0;
                    fY0 = Float.intBitsToFloat((int) (oy1Var.i() >> 32));
                } else {
                    listO = bn1.O(new wl2(j), new wl2(j2));
                }
                ph4.U0(ei7Var, new fv7(listO, null, ((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32, ((long) Float.floatToRawIntBits(fY0)) << 32), 0L, 0L, 0.0f, null, 6, 62);
                return woiVar;
            case 6:
                w35 w35Var = (w35) obj;
                w35Var.getClass();
                return w35Var.c + "_" + w35Var.a;
            case 7:
                f75 f75Var = (f75) obj;
                f75Var.getClass();
                return f75.a(f75Var, null, false, null, false, true, 15);
            case 8:
                f75 f75Var2 = (f75) obj;
                f75Var2.getClass();
                return f75.a(f75Var2, null, true, null, false, false, 9);
            case 9:
                return f75.a((f75) obj, null, false, null, false, false, 7);
            case 10:
                return f75.a((f75) obj, null, false, null, false, false, 15);
            case 11:
                rh3 rh3Var = (rh3) obj;
                rh3Var.getClass();
                return "[" + rh3Var + ']';
            case 12:
                ma7 ma7Var = (ma7) obj;
                ma7Var.getClass();
                ma7Var.c = true;
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                ((l8e) obj).getClass();
                return woiVar;
            case 14:
                ((l8e) obj).getClass();
                return woiVar;
            case 15:
            case 16:
                ((Long) obj).getClass();
                return woiVar;
            case 17:
                ac4 ac4Var = (ac4) obj;
                ac4Var.getClass();
                return Integer.valueOf(ac4Var.a());
            case 18:
            case 19:
                return woiVar;
            case 20:
            case 21:
                return woiVar;
            case 22:
                sk5 sk5Var = (sk5) obj;
                sk5Var.getClass();
                return Long.valueOf(sk5Var.a);
            case 23:
                sk5 sk5Var2 = (sk5) obj;
                sk5Var2.getClass();
                return Long.valueOf(sk5Var2.a);
            case 24:
                ((n00) obj).getClass();
                return rn3.e0(qr4.f(ayc.o0(200, 0, null, 6), 0.0f, 2), qr4.g(ayc.o0(200, 0, null, 6), 0.0f, 2));
            case 25:
                an5 an5Var = (an5) obj;
                an5Var.getClass();
                return Integer.valueOf(an5Var.a);
            case 26:
                eo5 eo5Var = (eo5) obj;
                eo5Var.getClass();
                int i = go5.a[eo5Var.ordinal()];
                if (i == 1) {
                    return "normal";
                }
                if (i == 2) {
                    return "italic";
                }
                qp3.c();
                return null;
            case 27:
                oo5 oo5Var = (oo5) obj;
                oo5Var.getClass();
                switch (ro5.a[oo5Var.ordinal()]) {
                    case 1:
                        return "extra_light";
                    case 2:
                        return "thin";
                    case 3:
                        return "light";
                    case 4:
                        return "regular";
                    case 5:
                        return "medium";
                    case 6:
                        return "semibold";
                    case 7:
                        return "bold";
                    case 8:
                        return "extra_bold";
                    case 9:
                        return "black";
                    default:
                        qp3.c();
                        return null;
                }
            case 28:
                ued uedVar = (ued) obj;
                uedVar.getClass();
                byte b5 = 3;
                return new z8a(new cz2(-373393724, true, new b6(uedVar, new gt5[]{new sp5(b2), new sp5(b4), new sp5(b3), new sp5(b5)}, b5)), b4);
            default:
                ued uedVar2 = (ued) obj;
                uedVar2.getClass();
                return new vmb((Object) new cz2(15273025, true, new nb(uedVar2, new String[]{"•", "◦", "▸", "▹"}, (byte) 25)), (byte) 13);
        }
    }
}
