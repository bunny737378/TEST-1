package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class wr5 implements rgg {
    public final Context q;
    public final String t;
    public final xv2 u;
    public final boolean v;
    public final boolean w;
    public final cvg x;
    public boolean y;

    public wr5(Context context, String str, xv2 xv2Var, boolean z, boolean z2) {
        xv2Var.getClass();
        this.q = context;
        this.t = str;
        this.u = xv2Var;
        this.v = z;
        this.w = z2;
        this.x = new cvg(new bf0(this, (byte) 14));
    }

    @Override // defpackage.rgg
    public final rr5 J() {
        return ((vr5) this.x.getValue()).c(true);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        cvg cvgVar = this.x;
        if (cvgVar.a()) {
            ((vr5) cvgVar.getValue()).close();
        }
    }

    @Override // defpackage.rgg
    public final String getDatabaseName() {
        return this.t;
    }

    @Override // defpackage.rgg
    public final void setWriteAheadLoggingEnabled(boolean z) {
        cvg cvgVar = this.x;
        if (cvgVar.a()) {
            ((vr5) cvgVar.getValue()).setWriteAheadLoggingEnabled(z);
        }
        this.y = z;
    }
}
