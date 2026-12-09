package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class tz0 extends h01 {
    public static final sz0 Companion = new sz0();
    public final fx0 b;

    public /* synthetic */ tz0(int i, fx0 fx0Var) {
        if (1 == (i & 1)) {
            this.b = fx0Var;
        } else {
            n7b.c0(i, 1, rz0.a.e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof tz0) && e77.i(this.b, ((tz0) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override // defpackage.xy4
    public final String toString() {
        return "Checkpoint(event=" + this.b + ')';
    }
}
