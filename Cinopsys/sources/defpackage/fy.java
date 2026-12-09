package defpackage;

import android.view.ActionMode;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public final class fy implements c0h {
    public final View a;
    public final gt5 b;
    public final et5 c;
    public final r4a d = new r4a();
    public final pzf e = new pzf(new wx(this, 0));
    public final wx f = new wx(this, 1);
    public final wx g = new wx(this, 2);
    public ActionMode h;
    public ey i;
    public Runnable j;

    public fy(View view, gt5 gt5Var, et5 et5Var) {
        this.a = view;
        this.b = gt5Var;
        this.c = et5Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.c0h
    public final Object a(qzg qzgVar, la3 la3Var) {
        dy dyVar;
        if (la3Var instanceof dy) {
            dyVar = (dy) la3Var;
            int i = dyVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                dyVar.x = i - Integer.MIN_VALUE;
            } else {
                dyVar = new dy(this, la3Var);
            }
        } else {
            dyVar = new dy(this, la3Var);
        }
        Object obj = dyVar.v;
        int i2 = dyVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            c8 c8Var = new c8((byte) 3, ja3Var, this, qzgVar);
            dyVar.x = 1;
            Object objA = this.d.a(k4a.q, c8Var, dyVar);
            jc3 jc3Var = jc3.q;
            if (objA == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }
}
