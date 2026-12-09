package defpackage;

import android.view.DragEvent;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class ru implements View.OnDragListener, mf4 {
    public final nf4 a = new nf4(null, 3);
    public final xe0 b = new xe0(0);
    public final qu c = new qu(this);

    @Override // android.view.View.OnDragListener
    public final boolean onDrag(View view, DragEvent dragEvent) {
        hf4 hf4Var = new hf4(dragEvent);
        int action = dragEvent.getAction();
        xe0 xe0Var = this.b;
        nf4 nf4Var = this.a;
        switch (action) {
            case 1:
                j1d j1dVar = new j1d();
                jz1.o(nf4Var, new f5((Object) hf4Var, (Object) nf4Var, (Object) j1dVar, (byte) 28));
                boolean z = j1dVar.q;
                pe0 pe0Var = new pe0(xe0Var);
                while (pe0Var.hasNext()) {
                    ((of4) pe0Var.next()).J0(hf4Var);
                }
                return z;
            case 2:
                nf4Var.L0(hf4Var);
                return false;
            case 3:
                return nf4Var.c1(hf4Var);
            case 4:
                nf4Var.P(hf4Var);
                xe0Var.clear();
                return false;
            case 5:
                nf4Var.D(hf4Var);
                return false;
            case 6:
                nf4Var.A0(hf4Var);
                return false;
            default:
                return false;
        }
    }
}
