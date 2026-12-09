package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class fo0 implements nka {
    public static final fo0 a = new fo0();
    public static final na5 b = na5.a("processName");
    public static final na5 c = na5.a("pid");
    public static final na5 d = na5.a("importance");
    public static final na5 e = na5.a("defaultProcess");

    @Override // defpackage.zp4
    public final void a(Object obj, Object obj2) {
        jsb jsbVar = (jsb) obj;
        oka okaVar = (oka) obj2;
        okaVar.a(b, jsbVar.a);
        okaVar.e(c, jsbVar.b);
        okaVar.e(d, jsbVar.c);
        okaVar.d(e, jsbVar.d);
    }
}
