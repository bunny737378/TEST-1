package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class be4 extends u {
    public final /* synthetic */ byte a;
    public final aj1 b;

    public be4(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new k6h();
                break;
            default:
                this.b = new ae4();
                break;
        }
    }

    @Override // defpackage.u
    public final void a(v1g v1gVar) {
        byte b = this.a;
    }

    @Override // defpackage.u
    public final boolean c(aj1 aj1Var) {
        switch (this.a) {
            case 0:
                return true;
            default:
                return super.c(aj1Var);
        }
    }

    @Override // defpackage.u
    public final aj1 f() {
        byte b = this.a;
        aj1 aj1Var = this.b;
        switch (b) {
            case 0:
                return (ae4) aj1Var;
            default:
                return (k6h) aj1Var;
        }
    }

    @Override // defpackage.u
    public final boolean h() {
        switch (this.a) {
            case 0:
                return true;
            default:
                return super.h();
        }
    }

    @Override // defpackage.u
    public final bj1 j(de4 de4Var) {
        switch (this.a) {
            case 0:
                return bj1.a(de4Var.c);
            default:
                return null;
        }
    }

    private final void k(v1g v1gVar) {
    }
}
