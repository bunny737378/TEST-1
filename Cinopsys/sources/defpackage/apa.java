package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class apa extends fu5 implements vt5 {
    public static final apa z = new apa(3, bpa.class, "register", "register(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        bpa bpaVar = (bpa) obj;
        k6e k6eVar = (k6e) obj2;
        long j = bpaVar.a;
        woi woiVar = woi.a;
        if (j <= 0) {
            k6eVar.w = woiVar;
            return woiVar;
        }
        yt ytVar = new yt(k6eVar, bpaVar, (byte) 8);
        k6eVar.getClass();
        yb3 yb3Var = k6eVar.q;
        k6eVar.u = bf3.D(yb3Var).g(j, ytVar, yb3Var);
        return woiVar;
    }
}
