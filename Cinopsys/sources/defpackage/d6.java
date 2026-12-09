package defpackage;

import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d6 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ e4a t;

    public /* synthetic */ d6(e4a e4aVar, byte b) {
        this.q = b;
        this.t = e4aVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        e4a e4aVar = this.t;
        switch (b) {
            case 0:
                mn7 mn7Var = (mn7) obj;
                mn7Var.getClass();
                v2 v2Var = ((j6) e4aVar.getValue()).a;
                byte b2 = 0;
                mn7Var.u0(v2Var.b(), new g6(new k5((byte) 2), v2Var, b2), new h6(v2Var, (byte) 0), new cz2(802480018, true, new i6(v2Var, b2)));
                if (!((j6) e4aVar.getValue()).a.isEmpty()) {
                    mn7.t0(mn7Var, "footer", lyb.b, 2);
                }
                break;
            case 1:
                List list = (List) obj;
                list.getClass();
                e4aVar.setValue(list);
                break;
            case 2:
                List list2 = (List) obj;
                list2.getClass();
                e4aVar.setValue(list2);
                break;
            case 3:
                List list3 = (List) obj;
                list3.getClass();
                e4aVar.setValue(list3);
                break;
            case 4:
                e4aVar.setValue((dh7) obj);
                break;
            case 5:
                kf0 kf0Var = (kf0) obj;
                kf0Var.getClass();
                e4aVar.setValue(kf0Var);
                break;
            case 6:
                long j = ((a57) obj).a;
                e4aVar.setValue(new ysf((((long) Float.floatToRawIntBits((int) (j >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (j & 4294967295L))) & 4294967295L)));
                break;
            case 7:
                bu0 bu0Var = (bu0) obj;
                bu0Var.getClass();
                e4aVar.setValue(bu0Var.b());
                break;
            case 8:
                bu0 bu0Var2 = (bu0) obj;
                bu0Var2.getClass();
                e4aVar.setValue(bu0Var2.b());
                break;
            case 9:
                m71 m71Var = (m71) obj;
                m71Var.getClass();
                e4aVar.setValue(m71Var);
                break;
            case 10:
                dh7 dh7Var = (dh7) obj;
                dh7Var.getClass();
                e4aVar.setValue(new rma(dh7Var.F(0L)));
                break;
            case 11:
                e4aVar.setValue((dh7) obj);
                break;
            case 12:
                czg czgVar = (czg) obj;
                e4aVar.setValue(czgVar.c ? czgVar.b : czgVar.a);
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                List list4 = (List) obj;
                if (e4aVar != null) {
                    e4aVar.setValue(list4);
                }
                break;
            case 14:
                Integer num = (Integer) obj;
                num.getClass();
                List list5 = tz1.a;
                ((gt5) e4aVar.getValue()).j(num);
                break;
            case 15:
                pgb pgbVar = (pgb) obj;
                pgbVar.getClass();
                e4aVar.setValue(pgbVar);
                break;
            case 16:
                Long l = (Long) obj;
                l.getClass();
                e4aVar.setValue(cce.o0((Set) e4aVar.getValue(), l));
                break;
            case 17:
                m58 m58Var = (m58) obj;
                m58Var.getClass();
                e4aVar.setValue(m58Var);
                break;
            case 18:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                e4aVar.setValue(bool);
                break;
            case 19:
                s58 s58Var = (s58) obj;
                s58Var.getClass();
                e4aVar.setValue(s58Var);
                break;
            case 20:
                t58 t58Var = (t58) obj;
                t58Var.getClass();
                e4aVar.setValue(t58Var);
                break;
            case 21:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                e4aVar.setValue(bool2);
                break;
            case 22:
                Boolean bool3 = (Boolean) obj;
                bool3.booleanValue();
                e4aVar.setValue(bool3);
                break;
            case 23:
                x68 x68Var = (x68) obj;
                x68Var.getClass();
                e4aVar.setValue(x68Var);
                break;
            case 24:
                ym4 ym4Var = (ym4) obj;
                ym4Var.getClass();
                e4aVar.setValue(ym4Var);
                break;
            case 25:
                String str = (String) obj;
                str.getClass();
                e4aVar.setValue(str);
                break;
            case 26:
                String str2 = (String) obj;
                str2.getClass();
                e4aVar.setValue(str2);
                break;
            case 27:
                String str3 = (String) obj;
                str3.getClass();
                e4aVar.setValue(str3);
                break;
            case 28:
                t48 t48Var = (t48) obj;
                t48Var.getClass();
                e4aVar.setValue(t48Var);
                break;
            default:
                e4aVar.setValue((String) obj);
                break;
        }
        return woiVar;
    }
}
