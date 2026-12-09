package defpackage;

import android.graphics.Bitmap;
import android.os.Looper;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public final class o0j implements View.OnAttachStateChangeListener {
    public m0j q;
    public p4g t;
    public n0j u;
    public boolean v;

    public final synchronized m0j a(az3 az3Var) {
        m0j m0jVar = this.q;
        if (m0jVar != null) {
            Bitmap.Config[] configArr = ewi.a;
            if (e77.i(Looper.myLooper(), Looper.getMainLooper()) && this.v) {
                this.v = false;
                m0jVar.q = az3Var;
                return m0jVar;
            }
        }
        p4g p4gVar = this.t;
        if (p4gVar != null) {
            p4gVar.l(null);
        }
        this.t = null;
        m0j m0jVar2 = new m0j();
        m0jVar2.q = az3Var;
        this.q = m0jVar2;
        return m0jVar2;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        n0j n0jVar = this.u;
        if (n0jVar == null) {
            return;
        }
        this.v = true;
        bzc bzcVar = n0jVar.q;
        kv6 kv6Var = n0jVar.t;
        az3 az3VarC = i53.c(bzcVar.b, (yb3) bzcVar.a.c.getValue(), new zyc(bzcVar, kv6Var, null, (byte) 0), 2);
        gi2 gi2Var = kv6Var.c;
        if (gi2Var instanceof l0j) {
            rqh.y(((l0j) gi2Var).getView()).a(az3VarC);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        n0j n0jVar = this.u;
        if (n0jVar != null) {
            n0jVar.e();
        }
    }
}
