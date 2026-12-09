package defpackage;

import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes2.dex */
public final class c10 extends ojg implements ut5 {
    public final /* synthetic */ Drawable w;
    public final /* synthetic */ et5 x;
    public final /* synthetic */ et5 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c10(Drawable drawable, et5 et5Var, et5 et5Var2, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = drawable;
        this.x = et5Var;
        this.y = et5Var2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        c10 c10Var = (c10) v((ja3) obj2, (hc3) obj);
        woi woiVar = woi.a;
        c10Var.x(woiVar);
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        return new c10(this.w, this.x, this.y, ja3Var);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        d26.N(obj);
        ((AnimatedImageDrawable) this.w).registerAnimationCallback(new xvi(this.x, this.y));
        return woi.a;
    }
}
