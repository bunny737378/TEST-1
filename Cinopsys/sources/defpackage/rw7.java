package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class rw7 implements gt5 {
    public final /* synthetic */ byte q;

    public /* synthetic */ rw7(byte b) {
        this.q = b;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        Context context = null;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((l8e) obj).getClass();
                return woiVar;
            case 1:
                ((n00) obj).getClass();
                return rn3.e0(qr4.f(ayc.o0(200, 0, null, 6), 0.0f, 2), qr4.g(ayc.o0(200, 0, null, 6), 0.0f, 2));
            case 2:
                za8 za8Var = (za8) obj;
                za8Var.getClass();
                return za8Var.b;
            case 3:
                pz7 pz7Var = (pz7) obj;
                pz7Var.getClass();
                return pz7Var.b + "_" + pz7Var.a;
            case 4:
                ((pz7) obj).getClass();
                return woiVar;
            case 5:
                h38 h38Var = (h38) obj;
                h38Var.getClass();
                return h38.a(h38Var, false, false, false, null, 24);
            case 6:
                h38 h38Var2 = (h38) obj;
                h38Var2.getClass();
                return h38.a(h38Var2, false, false, false, null, 30);
            case 7:
                h38 h38Var3 = (h38) obj;
                h38Var3.getClass();
                return h38.a(h38Var3, true, false, false, null, 30);
            case 8:
                h38 h38Var4 = (h38) obj;
                h38Var4.getClass();
                return h38.a(h38Var4, false, true, false, null, 25);
            case 9:
                return h38.a((h38) obj, false, false, true, null, 25);
            case 10:
                ((fl7) obj).getClass();
                return new x56(v76.e(fl7.b));
            case 11:
                ((fl7) obj).getClass();
                return new x56(v76.e(fl7.b));
            case 12:
                ((fl7) obj).getClass();
                return new x56(v76.e(fl7.b));
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                ((fl7) obj).getClass();
                return new x56(v76.e(fl7.b));
            case 14:
                i85 i85Var = (i85) obj;
                i85Var.getClass();
                return i85Var.a;
            case 15:
                ((fl7) obj).getClass();
                return new x56(v76.e(fl7.b));
            case 16:
                ((fl7) obj).getClass();
                return new x56(v76.e(fl7.b));
            case 17:
                ((fl7) obj).getClass();
                return new x56(v76.e(fl7.b));
            case 18:
                ((l8e) obj).getClass();
                return woiVar;
            case 19:
                ol8 ol8Var = (ol8) obj;
                ol8Var.getClass();
                return bjb.m(((ml8) ol8Var.a()).get(1), "\"listBackendId\":\"", "\"");
            case 20:
                ol8 ol8Var2 = (ol8) obj;
                ol8Var2.getClass();
                return bjb.m(((ml8) ol8Var2.a()).get(1), "\"backendId\":\"", "\"");
            case 21:
                scb scbVar = (scb) obj;
                l6g l6gVar = st.b;
                scbVar.getClass();
                for (Context baseContext = (Context) e9e.z(scbVar, l6gVar); baseContext instanceof ContextWrapper; baseContext = ((ContextWrapper) baseContext).getBaseContext()) {
                    if (baseContext instanceof Activity) {
                        context = baseContext;
                        return (Activity) context;
                    }
                }
                return (Activity) context;
            case 22:
                return Long.valueOf(((Long) obj).longValue() + 1);
            case 23:
                kt3 kt3Var = (kt3) obj;
                kt3Var.getClass();
                sy1.B(kt3Var, 't');
                return woiVar;
            case 24:
                kt3 kt3Var2 = (kt3) obj;
                kt3Var2.getClass();
                sy1.B(kt3Var2, 'T');
                return woiVar;
            case 25:
                ((lt3) obj).getClass();
                return woiVar;
            case 26:
                lt3 lt3Var = (lt3) obj;
                lt3Var.getClass();
                sy1.B(lt3Var, ':');
                lt3.j(lt3Var);
                sy1.Z(lt3Var, "", new rw7((byte) 27));
                return woiVar;
            case 27:
                lt3 lt3Var2 = (lt3) obj;
                lt3Var2.getClass();
                sy1.B(lt3Var2, '.');
                lt3Var2.e();
                return woiVar;
            case 28:
                ((Long) obj).getClass();
                return woiVar;
            default:
                w04 w04Var = (w04) obj;
                w04Var.getClass();
                return new a57((((long) w04Var.N0(128.0f)) << 32) | (((long) w04Var.N0(128.0f)) & 4294967295L));
        }
    }
}
