package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ic3 extends r0 implements bc3 {
    public final /* synthetic */ byte t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ic3(xb3 xb3Var, byte b) {
        super(xb3Var);
        this.t = b;
    }

    @Override // defpackage.bc3
    public final void w(yb3 yb3Var, Throwable th) {
        switch (this.t) {
            case 0:
                leg.g0("ApplicationScope", "Unhandled coroutine exception", th);
                break;
        }
    }

    private final void N(yb3 yb3Var, Throwable th) {
    }

    private final void h0(yb3 yb3Var, Throwable th) {
    }

    private final void y(yb3 yb3Var, Throwable th) {
    }
}
