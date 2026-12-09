package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class lm0 implements nka {
    public static final lm0 a = new lm0();
    public static final na5 b = na5.a("eventTimeMs");
    public static final na5 c = na5.a("eventCode");
    public static final na5 d = na5.a("complianceData");
    public static final na5 e = na5.a("eventUptimeMs");
    public static final na5 f = na5.a("sourceExtension");
    public static final na5 g = na5.a("sourceExtensionJsonProto3");
    public static final na5 h = na5.a("timezoneOffsetSeconds");
    public static final na5 i = na5.a("networkConnectionInfo");
    public static final na5 j = na5.a("experimentIds");

    @Override // defpackage.zp4
    public final void a(Object obj, Object obj2) {
        me8 me8Var = (me8) obj;
        oka okaVar = (oka) obj2;
        okaVar.g(b, ((uq0) me8Var).a);
        uq0 uq0Var = (uq0) me8Var;
        okaVar.a(c, uq0Var.b);
        okaVar.a(d, uq0Var.c);
        okaVar.g(e, uq0Var.d);
        okaVar.a(f, uq0Var.e);
        okaVar.a(g, uq0Var.f);
        okaVar.g(h, uq0Var.g);
        okaVar.a(i, uq0Var.h);
        okaVar.a(j, uq0Var.i);
    }
}
