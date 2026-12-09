package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ky1 implements wb3, xb3 {
    public static final jy1 t = new jy1((byte) 0);
    public static final ky1 u = new ky1(1);
    public static final ky1 v = new ky1(2);
    public final /* synthetic */ byte q;

    public /* synthetic */ ky1(byte b) {
        this.q = b;
    }

    @Override // defpackage.yb3
    public final Object B(ut5 ut5Var, Object obj) {
        switch (this.q) {
            case 0:
                break;
            case 1:
                break;
        }
        return ut5Var.p(obj, this);
    }

    @Override // defpackage.yb3
    public final /* bridge */ yb3 E(xb3 xb3Var) {
        switch (this.q) {
            case 0:
                break;
            case 1:
                break;
        }
        return i53.D(this, xb3Var);
    }

    @Override // defpackage.yb3
    public final /* bridge */ yb3 O(yb3 yb3Var) {
        switch (this.q) {
            case 0:
                break;
            case 1:
                break;
        }
        return i53.G(this, yb3Var);
    }

    @Override // defpackage.yb3
    public final /* bridge */ wb3 R(xb3 xb3Var) {
        switch (this.q) {
            case 0:
                break;
            case 1:
                break;
        }
        return i53.u(this, xb3Var);
    }

    @Override // defpackage.wb3
    public final xb3 getKey() {
        switch (this.q) {
            case 0:
                return t;
            case 1:
                return u;
            default:
                return this;
        }
    }
}
