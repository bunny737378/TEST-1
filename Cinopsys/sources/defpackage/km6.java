package defpackage;

import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class km6 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ pm6 t;
    public final /* synthetic */ int u;

    public /* synthetic */ km6(pm6 pm6Var, int i, List list, boolean z) {
        this.q = (byte) 2;
        this.t = pm6Var;
        this.u = i;
    }

    @Override // defpackage.et5
    public final Object b() {
        switch (this.q) {
            case 0:
                pm6 pm6Var = this.t;
                int i = this.u;
                pm6Var.C.getClass();
                try {
                    pm6Var.O.r(i, zx4.z);
                    synchronized (pm6Var) {
                        pm6Var.Q.remove(Integer.valueOf(i));
                    }
                } catch (IOException unused) {
                }
                return woi.a;
            case 1:
                pm6 pm6Var2 = this.t;
                int i2 = this.u;
                pm6Var2.C.getClass();
                synchronized (pm6Var2) {
                    pm6Var2.Q.remove(Integer.valueOf(i2));
                }
                return woi.a;
            default:
                pm6 pm6Var3 = this.t;
                int i3 = this.u;
                pm6Var3.C.getClass();
                try {
                    pm6Var3.O.r(i3, zx4.z);
                    synchronized (pm6Var3) {
                        pm6Var3.Q.remove(Integer.valueOf(i3));
                    }
                } catch (IOException unused2) {
                }
                return woi.a;
        }
    }

    public /* synthetic */ km6(pm6 pm6Var, int i, Object obj, byte b) {
        this.q = b;
        this.t = pm6Var;
        this.u = i;
    }
}
