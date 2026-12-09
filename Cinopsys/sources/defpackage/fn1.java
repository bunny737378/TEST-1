package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class fn1 {
    public final eqe a;
    public final qgi b;
    public final qie c;
    public final f4b d;
    public final f4b e;
    public final en1 g;
    public b1d i;
    public b1d j;
    public final en1 k;
    public id5 f = hn1.a;
    public final f4b h = tl8.B(null);

    /* JADX WARN: Type inference failed for: r1v4, types: [en1] */
    /* JADX WARN: Type inference failed for: r1v7, types: [en1] */
    public fn1(eqe eqeVar, qgi qgiVar, jgi jgiVar, c00 c00Var, qie qieVar) {
        this.a = eqeVar;
        this.b = qgiVar;
        this.c = qieVar;
        this.d = tl8.B(jgiVar);
        this.e = tl8.B(c00Var);
        final byte b = 0;
        this.g = new gt5(this) { // from class: en1
            public final /* synthetic */ fn1 t;

            {
                this.t = this;
            }

            @Override // defpackage.gt5
            public final Object j(Object obj) {
                byte b2 = b;
                fn1 fn1Var = this.t;
                switch (b2) {
                    case 0:
                        return fn1Var.f;
                    default:
                        if (((Boolean) obj).booleanValue() == ((Boolean) fn1Var.b.c.getValue()).booleanValue()) {
                            b1d b1dVar = fn1Var.j;
                            b1dVar.getClass();
                            return b1dVar;
                        }
                        b1d b1dVar2 = fn1Var.i;
                        b1dVar2.getClass();
                        return b1dVar2;
                }
            }
        };
        final byte b2 = 1;
        this.k = new gt5(this) { // from class: en1
            public final /* synthetic */ fn1 t;

            {
                this.t = this;
            }

            @Override // defpackage.gt5
            public final Object j(Object obj) {
                byte b3 = b2;
                fn1 fn1Var = this.t;
                switch (b3) {
                    case 0:
                        return fn1Var.f;
                    default:
                        if (((Boolean) obj).booleanValue() == ((Boolean) fn1Var.b.c.getValue()).booleanValue()) {
                            b1d b1dVar = fn1Var.j;
                            b1dVar.getClass();
                            return b1dVar;
                        }
                        b1d b1dVar2 = fn1Var.i;
                        b1dVar2.getClass();
                        return b1dVar2;
                }
            }
        };
    }

    public final void a(b1d b1dVar, b1d b1dVar2, c00 c00Var, b1d b1dVar3, i30 i30Var) {
        x3g x3gVar;
        if (this.a.b()) {
            this.i = b1dVar;
            this.j = b1dVar2;
            f4b f4bVar = this.h;
            if (((d5g) f4bVar.getValue()) == null) {
                if (c00Var == null) {
                    c00Var = (c00) this.e.getValue();
                }
                switch (c00Var.a) {
                    case 0:
                        x3gVar = new x3g(1.0f, 400.0f, dtk.C);
                        break;
                    case 1:
                        x3gVar = ayc.e0(0.0f, 0.0f, dtk.C, 3);
                        break;
                    default:
                        x3gVar = hqe.a;
                        break;
                }
                this.f = x3gVar;
            }
            f4bVar.setValue(((jgi) this.d.getValue()).b(this.g, b1dVar3, i30Var, this.k));
        }
    }

    public final boolean b() {
        return ((Boolean) this.b.c.getValue()).booleanValue();
    }

    public final b1d c() {
        d5g d5gVar;
        b1d b1dVar;
        if (!this.a.b() || (d5gVar = (d5g) this.h.getValue()) == null || (b1dVar = (b1d) d5gVar.getValue()) == null) {
            return null;
        }
        long j = ((rma) this.c.b()).a;
        return !rma.c(j, 0L) ? b1dVar.m(j) : b1dVar;
    }

    public final boolean d() {
        qgi qgiVar = this.b;
        while (true) {
            qgi qgiVar2 = qgiVar.b;
            if (qgiVar2 == null) {
                return !e77.i(qgiVar.a.q(), qgiVar.c.getValue());
            }
            qgiVar = qgiVar2;
        }
    }
}
