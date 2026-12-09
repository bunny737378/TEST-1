package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public abstract class hgl {
    public static final fgl d = new fgl();
    public final hgl a;
    public final rrf b;
    public boolean c = false;

    public /* synthetic */ hgl(hgl hglVar, rrf rrfVar) {
        if (hglVar != null) {
            qgl.q(hglVar.c);
        }
        this.a = hglVar;
        this.b = rrfVar;
    }

    public final hgl a() {
        if (this.c) {
            ds.r("Already frozen");
            return null;
        }
        this.c = true;
        hgl hglVar = this.a;
        return (hglVar == null || !this.b.isEmpty()) ? this : hglVar;
    }

    public final boolean b() {
        if (this.b.containsKey(d)) {
            return true;
        }
        hgl hglVar = this.a;
        return hglVar != null && hglVar.b();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SpanExtras<");
        for (hgl hglVar = this; hglVar != null; hglVar = hglVar.a) {
            for (int i = 0; i < hglVar.b.u; i++) {
                sb.append('[');
                sb.append(this.b.j(i));
                sb.append("], ");
            }
        }
        sb.append('>');
        return sb.toString();
    }
}
