package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class wm7 {
    public final int a;
    public final ArrayList b = new ArrayList();
    public final /* synthetic */ ym7 c;

    public wm7(ym7 ym7Var, int i) {
        this.c = ym7Var;
        this.a = i;
    }

    public final void a(int i) {
        ym7 ym7Var = this.c;
        bc4 bc4Var = ym7Var.c;
        if (bc4Var == null) {
            return;
        }
        this.b.add(new bqb(bc4Var, i, ym7Var.b, null));
    }
}
