package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class fd3 implements zs1 {
    public final zs1 b;
    public final ep1 c = new ep1();
    public long d;
    public long e;

    public fd3(zs1 zs1Var) {
        this.b = zs1Var;
    }

    @Override // defpackage.zs1
    public final void a(Throwable th) {
        this.b.a(th);
    }

    @Override // defpackage.zs1
    public final Throwable b() {
        return this.b.b();
    }

    public final void c() {
        e();
        this.d += this.c.r(this.b.h());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.zs1
    public final Object d(int i, la3 la3Var) {
        ed3 ed3Var;
        if (la3Var instanceof ed3) {
            ed3Var = (ed3) la3Var;
            int i2 = ed3Var.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ed3Var.x = i2 - Integer.MIN_VALUE;
            } else {
                ed3Var = new ed3(this, la3Var);
            }
        } else {
            ed3Var = new ed3(this, la3Var);
        }
        Object objD = ed3Var.v;
        int i3 = ed3Var.x;
        if (i3 == 0) {
            d26.N(objD);
            c();
            if (this.c.u >= i) {
                return Boolean.TRUE;
            }
            ed3Var.x = 1;
            objD = this.b.d(i, ed3Var);
            jc3 jc3Var = jc3.q;
            if (objD == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objD);
        }
        if (!((Boolean) objD).booleanValue()) {
            return Boolean.FALSE;
        }
        c();
        return Boolean.TRUE;
    }

    public final void e() {
        long j = this.e;
        long j2 = this.d;
        long j3 = this.c.u;
        this.e = (j2 - j3) + j;
        this.d = j3;
    }

    @Override // defpackage.zs1
    public final ep1 h() {
        c();
        return this.c;
    }

    @Override // defpackage.zs1
    public final boolean i() {
        return this.c.t() && this.b.i();
    }
}
