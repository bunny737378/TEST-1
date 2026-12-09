package defpackage;

import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class v52 implements gt5 {
    public final /* synthetic */ byte q;

    public /* synthetic */ v52(byte b) {
        this.q = b;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
            case 1:
                return Integer.valueOf(-((Integer) obj).intValue());
            case 2:
                ((l8e) obj).getClass();
                return woiVar;
            case 3:
                ((l8e) obj).getClass();
                return woiVar;
            case 4:
                uhi uhiVar = (uhi) obj;
                uhiVar.getClass();
                i4b i4bVar = (i4b) uhiVar;
                i4bVar.H = false;
                leg.v0(i4bVar);
                return Boolean.FALSE;
            case 5:
                j8e.r((l8e) obj, 1);
                return woiVar;
            case 6:
                j8e.r((l8e) obj, 0);
                return woiVar;
            case 7:
                ((l8e) obj).getClass();
                return woiVar;
            case 8:
                l8e l8eVar = (l8e) obj;
                l8eVar.getClass();
                j8e.d(l8eVar);
                return woiVar;
            case 9:
                float fFloatValue = ((Float) obj).floatValue();
                wj2 wj2Var = new wj2();
                wj2Var.t.i(fFloatValue);
                return wj2Var;
            case 10:
                return Float.valueOf(((Float) obj).floatValue() - 0.1f);
            case 11:
                ((String) obj).getClass();
                return woiVar;
            case 12:
                yth ythVar = (yth) obj;
                ythVar.getClass();
                return Long.valueOf(ythVar.a);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                ((ym4) obj).getClass();
                return woiVar;
            case 14:
                ((Long) obj).getClass();
                return woiVar;
            case 15:
                ((String) obj).getClass();
                return xx2.INSTANCE;
            case 16:
                ((n00) obj).getClass();
                return rn3.e0(qr4.f(null, 0.0f, 3), qr4.g(null, 0.0f, 3));
            case 17:
                x73 x73Var = (x73) obj;
                x73Var.getClass();
                return x73Var.name();
            case 18:
                x73 x73Var2 = (x73) obj;
                x73Var2.getClass();
                return x73Var2.name();
            case 19:
                ((l8e) obj).getClass();
                return woiVar;
            case 20:
                return woiVar;
            case 21:
                String str = (String) obj;
                str.getClass();
                return Long.valueOf(str.length() < 2 ? 0L : 400L);
            case 22:
                j31 j31Var = (j31) obj;
                j31Var.getClass();
                return j31Var.b + "-" + j31Var.a;
            case 23:
                hf0 hf0Var = (hf0) obj;
                hf0Var.getClass();
                return hf0Var.b;
            case 24:
                ((jg3) obj).getClass();
                return woiVar;
            case 25:
                za8 za8Var = (za8) obj;
                za8Var.getClass();
                return za8Var.b;
            case 26:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                String str2 = (String) entry.getKey();
                Object value = entry.getValue();
                if (value instanceof Object[]) {
                    value = Arrays.toString((Object[]) value);
                    value.getClass();
                }
                return str2 + " : " + value;
            case 27:
                return woiVar;
            case 28:
                j8e.h((l8e) obj);
                return woiVar;
            default:
                Integer num = (Integer) obj;
                num.intValue();
                return num;
        }
    }
}
