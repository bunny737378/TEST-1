package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class wra implements hgc {
    public static final w46 c = new w46();
    public static final ry2 d = new ry2(8);
    public yy3 a;
    public volatile hgc b;

    public wra(w46 w46Var, hgc hgcVar) {
        this.a = w46Var;
        this.b = hgcVar;
    }

    public final void a(yy3 yy3Var) {
        hgc hgcVar;
        hgc hgcVar2;
        hgc hgcVar3 = this.b;
        ry2 ry2Var = d;
        if (hgcVar3 != ry2Var) {
            yy3Var.a(hgcVar3);
            return;
        }
        synchronized (this) {
            hgcVar = this.b;
            if (hgcVar != ry2Var) {
                hgcVar2 = hgcVar;
            } else {
                this.a = new ww2(this.a, yy3Var, (byte) 5);
                hgcVar2 = null;
            }
        }
        if (hgcVar2 != null) {
            yy3Var.a(hgcVar);
        }
    }

    @Override // defpackage.hgc
    public final Object get() {
        return this.b.get();
    }
}
