package defpackage;

import android.graphics.RenderEffect;

/* JADX INFO: loaded from: classes2.dex */
public final class lk1 {
    public int a;
    public float b;
    public r5d c;
    public RenderEffect d;
    public RenderEffect e;
    public bx f;
    public j56 g;
    public bx h;

    public final void a(j56 j56Var, RenderEffect renderEffect) {
        bx bxVar;
        j56Var.getClass();
        if (renderEffect == null) {
            bxVar = null;
        } else {
            if (renderEffect != this.e) {
                this.f = new bx(renderEffect);
                this.e = renderEffect;
            }
            bxVar = this.f;
        }
        if (j56Var == this.g && bxVar == this.h) {
            return;
        }
        j56Var.l(bxVar);
        this.g = j56Var;
        this.h = bxVar;
    }
}
