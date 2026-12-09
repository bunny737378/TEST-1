package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class f07 {
    public int a;
    public boolean b;
    public Object c;
    public Object d;
    public Object e;
    public final Object f;

    public f07(gt gtVar, us usVar) {
        this.c = gtVar;
        this.d = usVar;
        this.a = 0;
        this.f = new e07(this);
    }

    public final boolean a(int i, int i2) {
        qr9 qr9Var = (qr9) ((p3a) this.d).h(this.a + i);
        qr9 qr9Var2 = (qr9) ((p3a) this.e).h(this.a + i2);
        return e77.i(qr9Var, qr9Var2) || qr9Var.getClass() == qr9Var2.getClass();
    }

    public f07(aca acaVar, rr9 rr9Var, int i, p3a p3aVar, p3a p3aVar2, boolean z) {
        this.f = acaVar;
        this.c = rr9Var;
        this.a = i;
        this.d = p3aVar;
        this.e = p3aVar2;
        this.b = z;
    }
}
