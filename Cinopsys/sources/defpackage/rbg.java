package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class rbg extends ead {
    public final yb3 b;
    public final Long c;
    public final ok5 d;

    public rbg(yb3 yb3Var, Long l, ok5 ok5Var) {
        yb3Var.getClass();
        this.b = yb3Var;
        this.c = l;
        this.d = ok5Var;
    }

    @Override // defpackage.ead
    public final long a() {
        Long l = this.c;
        if (l != null) {
            return l.longValue();
        }
        return -1L;
    }

    @Override // defpackage.ead
    public final xh9 b() {
        return null;
    }

    @Override // defpackage.ead
    public final boolean c() {
        return false;
    }

    @Override // defpackage.ead
    public final void e(vp1 vp1Var) throws IOException {
        try {
            zs1 zs1Var = (zs1) this.d.b();
            try {
                ((Number) bf3.b0(ick.X(this.b), new sbe((byte) 19, (ja3) null, (Object) zs1Var, (Object) vp1Var))).longValue();
            } catch (Throwable th) {
                zs1Var.a(th);
                throw th;
            }
        } catch (IOException e) {
            throw e;
        } catch (Throwable th2) {
            throw new qbg(th2);
        }
    }
}
