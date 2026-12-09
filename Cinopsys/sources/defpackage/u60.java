package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class u60 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;

    public /* synthetic */ u60(Object obj, byte b) {
        this.q = b;
        this.t = obj;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        Object obj = this.t;
        switch (b) {
            case 0:
                mqh mqhVar = (mqh) obj;
                return new wl2(rn3.G(mqhVar.a, mqhVar.b, ol4.c.b(0.0f)));
            default:
                ((et5) obj).b();
                return woi.a;
        }
    }
}
