package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class vu0 extends boa {
    public final /* synthetic */ byte d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vu0(Object obj, byte b) {
        super(false);
        this.d = b;
        this.e = obj;
    }

    @Override // defpackage.boa
    public final void a() {
        switch (this.d) {
            case 0:
                ((wu0) this.e).b();
                break;
        }
    }

    @Override // defpackage.boa
    public final void b() {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                ((wu0) obj).c();
                break;
            default:
                wq5 wq5Var = (wq5) obj;
                wq5Var.y(true);
                if (!wq5Var.h.b) {
                    wq5Var.g.b().a();
                } else {
                    wq5Var.L();
                }
                break;
        }
    }

    @Override // defpackage.boa
    public final void c(tu0 tu0Var) {
        switch (this.d) {
            case 0:
                ((wu0) this.e).d(tu0Var);
                break;
        }
    }

    @Override // defpackage.boa
    public final void d(tu0 tu0Var) {
        switch (this.d) {
            case 0:
                ((wu0) this.e).e();
                break;
        }
    }
}
