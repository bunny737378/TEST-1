package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public final class tw implements gt5 {
    public final /* synthetic */ byte q;
    public static final tw t = new tw(0);
    public static final tw u = new tw(1);
    public static final tw v = new tw(2);
    public static final tw w = new tw(3);
    public static final tw x = new tw(4);
    public static final tw y = new tw(5);
    public static final tw z = new tw(6);
    public static final tw A = new tw(7);
    public static final tw B = new tw(8);
    public static final tw C = new tw(9);
    public static final tw D = new tw(10);
    public static final tw E = new tw(11);
    public static final tw F = new tw(12);
    public static final tw G = new tw(13);
    public static final tw H = new tw(14);
    public static final tw I = new tw(15);
    public static final tw J = new tw(16);
    public static final tw K = new tw(17);
    public static final tw L = new tw(18);
    public static final tw M = new tw(19);
    public static final tw N = new tw(20);
    public static final tw O = new tw(21);
    public static final tw P = new tw(22);
    public static final tw Q = new tw(23);
    public static final tw R = new tw(24);
    public static final tw S = new tw(25);
    public static final tw T = new tw(26);

    public /* synthetic */ tw(byte b) {
        this.q = b;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        Context context;
        x03 composeViewContext;
        x03 composeViewContext2;
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return woiVar;
            case 1:
                return Boolean.valueOf(obj instanceof pb7);
            case 2:
                ((kad) obj).getClass();
                return woiVar;
            case 3:
                di0 di0Var = (di0) obj;
                di0Var.getClass();
                return Boolean.valueOf(di0Var.a instanceof ci0);
            case 4:
                di0 di0Var2 = (di0) obj;
                di0Var2.getClass();
                return Boolean.valueOf(di0Var2.a instanceof ci0);
            case 5:
                yhc yhcVar = (yhc) obj;
                yhcVar.getClass();
                return vbb.a1(yhcVar);
            case 6:
                return new wl2(wl2.c(0.25f, ((wl2) obj).a));
            case 7:
                return ck7.t(obj);
            case 8:
                return ck7.t(obj);
            case 9:
                return ck7.t(obj);
            case 10:
                return ck7.t(obj);
            case 11:
                float[] fArr = ((vl8) obj).a;
                return woiVar;
            case 12:
                ((Number) obj).intValue();
                return null;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                ((Number) obj).intValue();
                return null;
            case 14:
                ((Number) obj).intValue();
                return null;
            case 15:
                return Boolean.valueOf(((ux5) obj) instanceof le);
            case 16:
                return Boolean.valueOf(((ux5) obj) instanceof d21);
            case 17:
                return Boolean.valueOf(((ux5) obj) instanceof le);
            case 18:
                sgc sgcVar = (sgc) obj;
                sgcVar.getClass();
                return Integer.valueOf(sgcVar.d);
            case 19:
                return ((jtb) obj).toString();
            case 20:
                return ((ooi) obj).toString();
            case 21:
                di0 di0Var3 = (di0) obj;
                di0Var3.getClass();
                return Boolean.valueOf(di0Var3.a instanceof qi0);
            case 22:
                di0 di0Var4 = (di0) obj;
                di0Var4.getClass();
                return Boolean.valueOf(di0Var4.a instanceof si0);
            case 23:
                di0 di0Var5 = (di0) obj;
                di0Var5.getClass();
                return Boolean.valueOf(di0Var5.a instanceof oi0);
            case 24:
                di0 di0Var6 = (di0) obj;
                di0Var6.getClass();
                return Boolean.valueOf(di0Var6.a instanceof ni0);
            case 25:
                di0 di0Var7 = (di0) obj;
                di0Var7.getClass();
                return Boolean.valueOf(di0Var7.a instanceof si0);
            case 26:
                di0 di0Var8 = (di0) obj;
                di0Var8.getClass();
                return Boolean.valueOf(di0Var8.a instanceof oi0);
            case 27:
                scb scbVar = (scb) obj;
                zk4 zk4Var = y03.a;
                scbVar.getClass();
                gt gtVar = (gt) e9e.z(scbVar, zk4Var);
                if (gtVar != null && (context = gtVar.getContext()) != null) {
                    return context;
                }
                st.a("LocalContext");
                throw null;
            case 28:
                scb scbVar2 = (scb) obj;
                zk4 zk4Var2 = y03.a;
                scbVar2.getClass();
                gt gtVar2 = (gt) e9e.z(scbVar2, zk4Var2);
                if (gtVar2 != null && (composeViewContext = gtVar2.getComposeViewContext()) != null) {
                    return composeViewContext.g;
                }
                st.a("LocalImageVectorCache");
                throw null;
            default:
                scb scbVar3 = (scb) obj;
                zk4 zk4Var3 = y03.a;
                scbVar3.getClass();
                gt gtVar3 = (gt) e9e.z(scbVar3, zk4Var3);
                if (gtVar3 != null && (composeViewContext2 = gtVar3.getComposeViewContext()) != null) {
                    return composeViewContext2.h;
                }
                st.a("LocalResourceIdCache");
                throw null;
        }
    }
}
