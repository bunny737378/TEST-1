package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class y1 implements yn6 {
    public final oo6 a;
    public long b;

    public y1(String str) {
        oo6 oo6Var = str == null ? null : new oo6(str);
        this.b = -1L;
        this.a = oo6Var;
    }

    @Override // defpackage.yn6
    public final String a() {
        oo6 oo6Var = this.a;
        if (oo6Var == null) {
            return null;
        }
        return oo6Var.a();
    }

    @Override // defpackage.yn6
    public final boolean c() {
        return true;
    }

    @Override // defpackage.yn6
    public final long getLength() throws IOException {
        long j = this.b;
        long j2 = -1;
        if (j != -1) {
            return j;
        }
        if (c()) {
            ws1 ws1Var = new ws1();
            try {
                b(ws1Var);
                ws1Var.close();
                j2 = ws1Var.q;
            } catch (Throwable th) {
                ws1Var.close();
                throw th;
            }
        }
        this.b = j2;
        return j2;
    }
}
