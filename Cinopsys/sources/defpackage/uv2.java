package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class uv2 implements ja3 {
    public static final uv2 t = new uv2(0);
    public static final uv2 u = new uv2(1);
    public final /* synthetic */ byte q;

    public /* synthetic */ uv2(byte b) {
        this.q = b;
    }

    @Override // defpackage.ja3
    public final void f(Object obj) {
        switch (this.q) {
            case 0:
                throw new IllegalStateException("This continuation is already complete");
            case 1:
            default:
                return;
        }
    }

    @Override // defpackage.ja3
    public final yb3 s() {
        byte b = this.q;
        ip4 ip4Var = ip4.q;
        switch (b) {
            case 0:
                throw new IllegalStateException("This continuation is already complete");
            case 1:
            default:
                return ip4Var;
        }
    }

    public final String toString() {
        switch (this.q) {
            case 0:
                return "This continuation is already complete";
            default:
                return super.toString();
        }
    }

    private final void b(Object obj) {
    }

    private final void d(Object obj) {
    }
}
