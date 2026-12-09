package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class c4h {
    public final b40 a;
    public final long b;
    public final h5h c;

    public c4h(b40 b40Var, long j, h5h h5hVar) {
        h5h h5hVar2;
        this.a = b40Var;
        this.b = ual.s(b40Var.t.length(), j);
        if (h5hVar != null) {
            h5hVar2 = new h5h(ual.s(b40Var.t.length(), h5hVar.a));
        } else {
            h5hVar2 = null;
        }
        this.c = h5hVar2;
    }

    public static c4h a(c4h c4hVar, b40 b40Var, long j, int i) {
        if ((i & 1) != 0) {
            b40Var = c4hVar.a;
        }
        if ((i & 2) != 0) {
            j = c4hVar.b;
        }
        h5h h5hVar = (i & 4) != 0 ? c4hVar.c : null;
        c4hVar.getClass();
        return new c4h(b40Var, j, h5hVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c4h)) {
            return false;
        }
        c4h c4hVar = (c4h) obj;
        return h5h.c(this.b, c4hVar.b) && e77.i(this.c, c4hVar.c) && e77.i(this.a, c4hVar.a);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        int i = h5h.c;
        int iD = bjb.d(iHashCode, 31, this.b);
        h5h h5hVar = this.c;
        return iD + (h5hVar != null ? Long.hashCode(h5hVar.a) : 0);
    }

    public final String toString() {
        return "TextFieldValue(text='" + ((Object) this.a) + "', selection=" + h5h.i(this.b) + ", composition=" + this.c + ")";
    }

    public c4h(int i, long j, String str) {
        this(new b40((i & 1) != 0 ? "" : str), (i & 2) != 0 ? h5h.b : j, (h5h) null);
    }
}
