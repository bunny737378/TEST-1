package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ir {
    public Object a;
    public Object b;
    public float c = Float.NaN;
    public final /* synthetic */ jr d;

    public ir(jr jrVar) {
        this.d = jrVar;
    }

    public final void a(float f, float f2) {
        jr jrVar = this.d;
        f4b f4bVar = jrVar.g;
        b4b b4bVar = jrVar.j;
        float fH = b4bVar.h();
        b4bVar.i(f);
        jrVar.k.i(f2);
        if (Float.isNaN(fH)) {
            return;
        }
        boolean z = f >= fH;
        if (b4bVar.h() == jrVar.c().f(f4bVar.getValue())) {
            Object objB = jrVar.c().b(b4bVar.h() + (z ? 1.0f : -1.0f), z);
            if (objB == null) {
                objB = f4bVar.getValue();
            }
            if (z) {
                this.a = f4bVar.getValue();
                this.b = objB;
            } else {
                this.a = objB;
                this.b = f4bVar.getValue();
            }
        } else {
            Object objB2 = jrVar.c().b(b4bVar.h(), false);
            if (objB2 == null) {
                objB2 = f4bVar.getValue();
            }
            Object objB3 = jrVar.c().b(b4bVar.h(), true);
            if (objB3 == null) {
                objB3 = f4bVar.getValue();
            }
            this.a = objB2;
            this.b = objB3;
        }
        qw3 qw3VarC = jrVar.c();
        Object obj = this.a;
        obj.getClass();
        float f3 = qw3VarC.f(obj);
        qw3 qw3VarC2 = jrVar.c();
        Object obj2 = this.b;
        obj2.getClass();
        this.c = Math.abs(f3 - qw3VarC2.f(obj2));
        if (Math.abs(b4bVar.h() - jrVar.c().f(f4bVar.getValue())) >= this.c / 2.0f) {
            Object value = z ? this.b : this.a;
            if (value == null) {
                value = f4bVar.getValue();
            }
            if (((Boolean) jrVar.a.j(value)).booleanValue()) {
                f4bVar.setValue(value);
            }
        }
    }
}
