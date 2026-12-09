package defpackage;

import java.io.IOException;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class gi1 implements et5 {
    public final /* synthetic */ byte q;
    public final Object t;
    public final /* synthetic */ Object u;

    public gi1(pm6 pm6Var, sm6 sm6Var) {
        this.q = (byte) 2;
        this.u = pm6Var;
        this.t = sm6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v17 */
    @Override // defpackage.et5
    public final Object b() throws Throwable {
        byte b = this.q;
        Object obj = this.t;
        Object obj2 = this.u;
        switch (b) {
            case 0:
                StringBuilder sb = new StringBuilder(ql2.R0(((qe8) obj).a(), "", null, null, null, 62));
                sb.append(' ');
                return tb2.r(new Object[]{(xg1) obj2}, 1, "Starting connection for %s", sb);
            case 1:
                StringBuilder sb2 = new StringBuilder(ql2.R0(((qe8) obj).a(), "", null, null, null, 62));
                sb2.append(' ');
                return tb2.r(new Object[]{ql2.R0((Set) obj2, null, null, null, null, 63)}, 1, "Requesting products from the store with identifiers: %s", sb2);
            default:
                pm6 pm6Var = (pm6) obj2;
                sm6 sm6Var = (sm6) obj;
                zx4 zx4Var = zx4.w;
                IOException iOException = null;
                try {
                    try {
                        try {
                            if (sm6Var.c(true, this)) {
                                while (sm6Var.c(false, this)) {
                                }
                                zx4 zx4Var2 = zx4.u;
                                try {
                                    pm6Var.c(zx4Var2, zx4.z, null);
                                    this = zx4Var2;
                                } catch (IOException e) {
                                    iOException = e;
                                    zx4 zx4Var3 = zx4.v;
                                    pm6Var.c(zx4Var3, zx4Var3, iOException);
                                    this = zx4Var3;
                                }
                                mhk.b(sm6Var);
                                return woi.a;
                            }
                            try {
                                throw new IOException("Required SETTINGS preface not received");
                            } catch (Throwable th) {
                                th = th;
                            }
                        } catch (IOException e2) {
                            iOException = e2;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    this = zx4Var;
                } catch (Throwable th3) {
                    th = th3;
                }
                pm6Var.c(this, zx4Var, iOException);
                mhk.b(sm6Var);
                throw th;
        }
    }

    public /* synthetic */ gi1(qe8 qe8Var, Object obj, byte b) {
        this.q = b;
        this.t = qe8Var;
        this.u = obj;
    }
}
