package defpackage;

import java.io.IOException;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class em6 extends cm6 {
    public long w;
    public boolean x;
    public final /* synthetic */ hm6 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public em6(hm6 hm6Var, br6 br6Var) {
        super(hm6Var, br6Var);
        br6Var.getClass();
        this.y = hm6Var;
        this.w = -1L;
        this.x = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x00e9, code lost:
    
        if (r18.x == false) goto L49;
     */
    @Override // defpackage.cm6, defpackage.l1g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long F(defpackage.dp1 r19, long r20) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.em6.F(dp1, long):long");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        boolean zF;
        if (this.u) {
            return;
        }
        if (this.x) {
            TimeZone timeZone = ohk.a;
            TimeUnit.MILLISECONDS.getClass();
            try {
                zF = ohk.f(this, 100);
            } catch (IOException unused) {
                zF = false;
            }
            if (!zF) {
                this.y.b.e();
                c(hm6.f);
            }
        }
        this.u = true;
    }
}
