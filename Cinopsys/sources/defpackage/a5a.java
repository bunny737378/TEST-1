package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class a5a implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ f5a t;
    public final /* synthetic */ qti u;

    public /* synthetic */ a5a(f5a f5aVar, qti qtiVar, byte b) {
        this.q = b;
        this.t = f5aVar;
        this.u = qtiVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        Object value;
        c5a c5aVar;
        qti qtiVar;
        String str;
        boolean z;
        euh euhVar;
        xq2 xq2Var;
        Object value2;
        byte b = this.q;
        qti qtiVar2 = this.u;
        woi woiVar = woi.a;
        f5a f5aVar = this.t;
        switch (b) {
            case 0:
                f5aVar.f(qtiVar2.a);
                break;
            case 1:
                f5aVar.f(qtiVar2.a);
                break;
            case 2:
                n5g n5gVar = f5aVar.e;
                do {
                    value = n5gVar.getValue();
                    c5aVar = (c5a) value;
                    qtiVar = this.u;
                    str = qtiVar.c;
                    z = qtiVar.d;
                    euhVar = qtiVar.x;
                    xq2Var = (xq2) f5aVar.c.b().t;
                } while (!n5gVar.i(value, c5a.a(c5aVar, null, null, null, null, false, null, qtiVar, str, z, euhVar, xq2Var.k() && xq2Var.Y(), false, null, false, null, 61567)));
                break;
            default:
                long j = qtiVar2.a;
                n5g n5gVar2 = f5aVar.e;
                do {
                    value2 = n5gVar2.getValue();
                } while (!n5gVar2.i(value2, c5a.a((c5a) value2, null, null, null, null, false, null, null, null, false, null, false, false, Long.valueOf(j), false, null, 57343)));
                break;
        }
        return woiVar;
    }
}
