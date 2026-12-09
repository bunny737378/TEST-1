package defpackage;

import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
public final class m75 implements Comparator {
    public final /* synthetic */ byte q;
    public final /* synthetic */ h75 t;

    public /* synthetic */ m75(h75 h75Var, byte b) {
        this.q = b;
        this.t = h75Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.q;
        h75 h75Var = this.t;
        switch (b) {
            case 0:
                return v76.z(ul8.X(((w35) obj).d, h75Var.r), ul8.X(((w35) obj2).d, h75Var.r));
            default:
                return v76.z(ul8.X(((w35) obj2).d, h75Var.r), ul8.X(((w35) obj).d, h75Var.r));
        }
    }
}
