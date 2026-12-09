package defpackage;

import android.view.View;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class qvg extends b37 {
    public gt5 J;
    public mak K;

    @Override // defpackage.w27, defpackage.rr9
    public final void l1() {
        View viewY0 = yy1.y0(this);
        WeakHashMap weakHashMap = mak.w;
        mak makVarP = e9e.p(viewY0);
        makVarP.a(viewY0);
        e9k e9kVar = (e9k) this.J.j(makVarP);
        if (!e77.i(e9kVar, this.I)) {
            this.I = e9kVar;
            u1();
        }
        this.K = makVarP;
        super.l1();
    }

    @Override // defpackage.w27, defpackage.rr9
    public final void m1() {
        View viewY0 = yy1.y0(this);
        mak makVar = this.K;
        if (makVar != null) {
            int i = makVar.u - 1;
            makVar.u = i;
            if (i == 0) {
                WeakHashMap weakHashMap = dzi.a;
                wyi.c(viewY0, null);
                n9k.a(viewY0, null);
                viewY0.removeOnAttachStateChangeListener(makVar.v);
            }
        }
        super.m1();
    }
}
