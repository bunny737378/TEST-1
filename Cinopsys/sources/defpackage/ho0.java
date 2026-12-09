package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ho0 implements nka {
    public static final ho0 a = new ho0();
    public static final na5 b = na5.a("sessionId");
    public static final na5 c = na5.a("firstSessionId");
    public static final na5 d = na5.a("sessionIndex");
    public static final na5 e = na5.a("eventTimestampUs");
    public static final na5 f = na5.a("dataCollectionStatus");
    public static final na5 g = na5.a("firebaseInstallationId");
    public static final na5 h = na5.a("firebaseAuthenticationToken");

    @Override // defpackage.zp4
    public final void a(Object obj, Object obj2) {
        vae vaeVar = (vae) obj;
        oka okaVar = (oka) obj2;
        okaVar.a(b, vaeVar.a);
        okaVar.a(c, vaeVar.b);
        okaVar.e(d, vaeVar.c);
        okaVar.g(e, vaeVar.d);
        okaVar.a(f, vaeVar.e);
        okaVar.a(g, vaeVar.f);
        okaVar.a(h, vaeVar.g);
    }
}
