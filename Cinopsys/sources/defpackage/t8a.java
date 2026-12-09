package defpackage;

/* JADX INFO: loaded from: classes.dex */
final class t8a extends wr9 {
    public final p8a q;
    public final s8a t;

    public t8a(p8a p8aVar, s8a s8aVar) {
        this.q = p8aVar;
        this.t = s8aVar;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        return new w8a(this.q, this.t);
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        w8a w8aVar = (w8a) rr9Var;
        w8aVar.G = this.q;
        s8a s8aVar = w8aVar.H;
        if (s8aVar.a == w8aVar) {
            s8aVar.a = null;
            s8aVar.d = null;
            s8aVar.c = x8a.a;
        }
        s8a s8aVar2 = this.t;
        if (s8aVar2 == null) {
            s8aVar = new s8a();
            w8aVar.H = s8aVar;
        } else if (s8aVar2 != s8aVar) {
            w8aVar.H = s8aVar2;
            s8aVar = s8aVar2;
        }
        if (w8aVar.F) {
            s8aVar.a = w8aVar;
            s8aVar.b = null;
            w8aVar.I = null;
            s8aVar.c = new qs7(w8aVar, (byte) 6);
            s8aVar.d = w8aVar.h1();
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof t8a)) {
            return false;
        }
        t8a t8aVar = (t8a) obj;
        return e77.i(t8aVar.q, this.q) && e77.i(t8aVar.t, this.t);
    }

    public final int hashCode() {
        int iHashCode = this.q.hashCode() * 31;
        s8a s8aVar = this.t;
        return iHashCode + (s8aVar != null ? s8aVar.hashCode() : 0);
    }
}
