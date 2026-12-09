package defpackage;

import android.graphics.RenderEffect;

/* JADX INFO: loaded from: classes2.dex */
public final class ik1 extends k5d {
    public final float b;
    public final float c;
    public final byte d;

    /* JADX WARN: Multi-variable type inference failed */
    public ik1(float f, float f2, int i) {
        this.b = f;
        this.c = f2;
        this.d = i;
    }

    @Override // defpackage.k5d
    public final RenderEffect b() {
        return zt.e(this.b, this.c, this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ik1)) {
            return false;
        }
        ik1 ik1Var = (ik1) obj;
        return this.b == ik1Var.b && this.c == ik1Var.c && this.d == ik1Var.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + fk2.b(this.c, Float.hashCode(this.b) * 31, 31);
    }

    public final String toString() {
        return tb2.q(cg5.t("BlurEffect(renderEffect=null, radiusX=", this.b, ", radiusY=", this.c, ", edgeTreatment="), i53.R(this.d), ")");
    }
}
