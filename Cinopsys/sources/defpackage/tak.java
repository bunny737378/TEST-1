package defpackage;

import android.graphics.Rect;

/* JADX INFO: loaded from: classes2.dex */
public final class tak {
    public final dn1 a;
    public final float b;

    public tak(Rect rect, float f) {
        this.a = new dn1(rect);
        this.b = f;
    }

    public final Rect a() {
        dn1 dn1Var = this.a;
        dn1Var.getClass();
        return new Rect(dn1Var.a, dn1Var.b, dn1Var.c, dn1Var.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!tak.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        tak takVar = (tak) obj;
        return e77.i(this.a, takVar.a) && this.b == takVar.b;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "WindowMetrics(_bounds=" + this.a + ", density=" + this.b + ')';
    }

    public tak(dn1 dn1Var, float f) {
        this.a = dn1Var;
        this.b = f;
    }
}
