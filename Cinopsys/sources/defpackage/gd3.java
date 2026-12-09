package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class gd3 {
    public final Object a;
    public int b;
    public int c;

    public gd3(gd3 gd3Var) {
        this(false);
        gd3Var.getClass();
        this.b = gd3Var.b;
        this.c = gd3Var.c;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof gd3) && obj.hashCode() == hashCode();
    }

    public final int hashCode() {
        return this.a.hashCode() + 527;
    }

    public final String toString() {
        if (!(this instanceof gd3)) {
            qp3.c();
            return null;
        }
        StringBuilder sb = new StringBuilder("Bit32[lo=");
        sb.append(this.b);
        sb.append(", hi=");
        return "Counter." + bjb.r(sb, this.c, ", incrementBy=64]") + '@' + hashCode();
    }

    public gd3() {
        this(false);
        this.b = 0;
        this.c = 0;
    }

    public gd3(boolean z) {
        this.a = new Object();
    }
}
