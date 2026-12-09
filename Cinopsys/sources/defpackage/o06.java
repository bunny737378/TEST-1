package defpackage;

import android.graphics.RenderEffect;

/* JADX INFO: loaded from: classes.dex */
public final class o06 {
    public final RenderEffect a;
    public final RenderEffect b;

    public o06(RenderEffect renderEffect, RenderEffect renderEffect2) {
        renderEffect.getClass();
        this.a = renderEffect;
        this.b = renderEffect2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o06)) {
            return false;
        }
        o06 o06Var = (o06) obj;
        return e77.i(this.a, o06Var.a) && e77.i(this.b, o06Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 961;
        RenderEffect renderEffect = this.b;
        return iHashCode + (renderEffect == null ? 0 : renderEffect.hashCode());
    }

    public final String toString() {
        return "GlassRenderEffects(blur=null, optical=" + this.a + ", refractionDetail=null, rim=" + this.b + ")";
    }
}
