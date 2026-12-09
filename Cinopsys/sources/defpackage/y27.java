package defpackage;

import android.os.Build;
import android.view.View;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class y27 extends p42 implements Runnable, una, View.OnAttachStateChangeListener {
    public final mak u;
    public boolean v;
    public int w;
    public hak x;

    public y27(mak makVar) {
        super(!makVar.t ? 1 : 0);
        this.u = makVar;
    }

    @Override // defpackage.p42
    public final void a(n9k n9kVar) {
        this.v = false;
        int iC = n9kVar.a.c();
        hak hakVar = this.x;
        int i = this.w & (~iC);
        this.w = i;
        boolean z = i == 0;
        if (hakVar != null) {
            eak eakVar = hakVar.a;
            mak makVar = this.u;
            if (z || (iC & 8) != 0) {
                makVar.s.f(zsk.Z(eakVar.i(8)));
                makVar.r.f(zsk.Z(eakVar.i(8)));
            }
            if (z) {
                mak.b(makVar, hakVar);
            }
        }
        if (z) {
            this.x = null;
        }
    }

    @Override // defpackage.p42
    public final void b(n9k n9kVar) {
        this.v = true;
    }

    @Override // defpackage.p42
    public final hak c(hak hakVar, List list) {
        mak makVar = this.u;
        mak.b(makVar, hakVar);
        return makVar.t ? hak.b : hakVar;
    }

    @Override // defpackage.p42
    public final j27 d(n9k n9kVar, j27 j27Var) {
        this.v = false;
        m9k m9kVar = n9kVar.a;
        if (m9kVar.a() != 0) {
            this.w |= m9kVar.c();
        }
        return j27Var;
    }

    @Override // defpackage.una
    public final hak j(View view, hak hakVar) {
        this.x = hakVar;
        mak makVar = this.u;
        owi owiVar = makVar.r;
        eak eakVar = hakVar.a;
        owiVar.f(zsk.Z(eakVar.i(8)));
        if (this.v) {
            if (Build.VERSION.SDK_INT == 30) {
                view.post(this);
            }
        } else if (this.w == 0) {
            makVar.s.f(zsk.Z(eakVar.i(8)));
            mak.b(makVar, hakVar);
        }
        return makVar.t ? hak.b : hakVar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        view.requestApplyInsets();
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.v) {
            this.w = 0;
            this.v = false;
            hak hakVar = this.x;
            if (hakVar != null) {
                mak makVar = this.u;
                makVar.s.f(zsk.Z(hakVar.a.i(8)));
                mak.b(makVar, hakVar);
                this.x = null;
            }
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
