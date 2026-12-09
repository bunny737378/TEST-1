package defpackage;

import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
public final class i2 extends j2 implements RandomAccess {
    public final /* synthetic */ byte q = 1;
    public int t;
    public int u;
    public final j2 v;

    public i2(j2 j2Var, int i, int i2) {
        this.v = j2Var;
        this.t = i;
        e9e.h(i, i2, j2Var.b());
        this.u = i2 - i;
    }

    @Override // defpackage.k0
    public final int b() {
        switch (this.q) {
            case 0:
                break;
        }
        return this.u;
    }

    @Override // java.util.List
    public final Object get(int i) {
        byte b = this.q;
        j2 j2Var = this.v;
        switch (b) {
            case 0:
                int i2 = this.u;
                if (i >= 0 && i < i2) {
                    return j2Var.get(this.t + i);
                }
                ds.l(bjb.i(i, i2, "index: ", ", size: "));
                return null;
            default:
                int i3 = this.u;
                if (i >= 0 && i < i3) {
                    return ((af0) j2Var).get(this.t + i);
                }
                ds.l(bjb.i(i, i3, "index: ", ", size: "));
                return null;
        }
    }

    @Override // defpackage.j2, java.util.List
    public final List subList(int i, int i2) {
        switch (this.q) {
            case 0:
                e9e.h(i, i2, this.u);
                int i3 = this.t;
                return new i2(this.v, i + i3, i3 + i2);
            default:
                return super.subList(i, i2);
        }
    }

    public i2(af0 af0Var) {
        this.v = af0Var;
    }
}
