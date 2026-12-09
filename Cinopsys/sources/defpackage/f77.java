package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class f77 extends xbd {
    public byte t;
    public final /* synthetic */ un u;

    /* JADX WARN: Illegal instructions before constructor call */
    public f77(un unVar) {
        uv2 uv2Var = ul8.a;
        this.u = unVar;
        super(uv2Var);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.t;
        if (b == 0) {
            this.t = (byte) 1;
            d26.N(obj);
            un unVar = this.u;
            bki.h(1, unVar);
            return unVar.j(this);
        }
        if (b != 1) {
            ds.r("This coroutine had already completed");
            return null;
        }
        this.t = (byte) 2;
        d26.N(obj);
        return obj;
    }
}
