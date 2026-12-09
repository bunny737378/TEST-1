package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ee2 implements gt5 {
    public final /* synthetic */ byte q;
    public static final ee2 t = new ee2(0);
    public static final ee2 u = new ee2(1);
    public static final ee2 v = new ee2(2);
    public static final ee2 w = new ee2(3);
    public static final ee2 x = new ee2(4);
    public static final ee2 y = new ee2(5);
    public static final ee2 z = new ee2(6);
    public static final ee2 A = new ee2(7);
    public static final ee2 B = new ee2(8);
    public static final ee2 C = new ee2(9);
    public static final ee2 D = new ee2(10);
    public static final ee2 E = new ee2(11);
    public static final ee2 F = new ee2(12);
    public static final ee2 G = new ee2(13);
    public static final ee2 H = new ee2(14);
    public static final ee2 I = new ee2(15);
    public static final ee2 J = new ee2(16);
    public static final ee2 K = new ee2(17);
    public static final ee2 L = new ee2(18);
    public static final ee2 M = new ee2(19);
    public static final ee2 N = new ee2(20);
    public static final ee2 O = new ee2(21);
    public static final ee2 P = new ee2(22);

    public /* synthetic */ ee2(byte b) {
        this.q = b;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        np4 np4Var = np4.q;
        switch (b) {
            case 0:
                return ck7.t(obj);
            case 1:
                return ck7.t(obj);
            case 2:
                return ck7.t(obj);
            case 3:
                return ck7.t(obj);
            case 4:
                return ck7.t(obj);
            case 5:
                return ck7.t(obj);
            case 6:
                return ck7.t(obj);
            case 7:
                return ck7.t(obj);
            case 8:
                return ck7.t(obj);
            case 9:
                return ck7.t(obj);
            case 10:
                return ck7.t(obj);
            case 11:
                return ck7.t(obj);
            case 12:
                return ck7.t(obj);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return ck7.t(obj);
            case 14:
                return ck7.t(obj);
            case 15:
                return ck7.t(obj);
            case 16:
                return ck7.t(obj);
            case 17:
                return ck7.t(obj);
            case 18:
                return ck7.t(obj);
            case 19:
                long jB = wl2.b(((wl2) obj).a, in2.x);
                return new i30(wl2.d(jB), wl2.h(jB), wl2.g(jB), wl2.e(jB));
            case 20:
                float[] fArr = ((vl8) obj).a;
                return woi.a;
            case 21:
                if (e77.i(obj, Boolean.FALSE)) {
                    return new wl2(rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u));
                }
                obj.getClass();
                return new wl2(((long) ((Integer) obj).intValue()) << 32);
            case 22:
                return null;
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            default:
                return np4Var;
        }
    }
}
