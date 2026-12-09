package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class kkc implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ vkc t;

    public /* synthetic */ kkc(vkc vkcVar, byte b) {
        this.q = b;
        this.t = vkcVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        vkc vkcVar = this.t;
        switch (b) {
            case 0:
                ((ns7) vkcVar.S.b()).h().f((lb0) vkcVar.f0.getValue());
                return woiVar;
            case 1:
                return new lb0(vkcVar);
            case 2:
                return vkcVar.w.f();
            case 3:
                vkcVar.d0.getClass();
                return woiVar;
            default:
                ((ns7) vkcVar.S.b()).h().a((lb0) vkcVar.f0.getValue());
                vkcVar.q.registerActivityLifecycleCallbacks(vkcVar);
                return woiVar;
        }
    }
}
