package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class vq5 implements uq5 {
    public final int a;
    public final /* synthetic */ wq5 b;

    public vq5(wq5 wq5Var, int i) {
        this.b = wq5Var;
        this.a = i;
    }

    @Override // defpackage.uq5
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        wq5 wq5Var = this.b;
        iq5 iq5Var = wq5Var.w;
        int i = this.a;
        if (iq5Var == null || i >= 0 || !iq5Var.l().L()) {
            return wq5Var.M(arrayList, arrayList2, i, 1);
        }
        return false;
    }
}
