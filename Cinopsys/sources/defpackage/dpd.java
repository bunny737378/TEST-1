package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class dpd implements f56 {
    public p3a a;
    public f56 b;

    @Override // defpackage.f56
    public final void a(j56 j56Var) {
        f56 f56Var = this.b;
        if (f56Var != null) {
            f56Var.a(j56Var);
        }
    }

    @Override // defpackage.f56
    public final j56 b() {
        f56 f56Var = this.b;
        if (f56Var == null) {
            j17.c("GraphicsContext not provided");
        }
        j56 j56VarB = f56Var.b();
        p3a p3aVar = this.a;
        if (p3aVar != null) {
            p3aVar.b(j56VarB);
            return j56VarB;
        }
        Object[] objArr = rka.a;
        p3a p3aVar2 = new p3a(1);
        p3aVar2.b(j56VarB);
        this.a = p3aVar2;
        return j56VarB;
    }

    public final f56 c() {
        return this.b;
    }

    public final void d() {
        p3a p3aVar = this.a;
        if (p3aVar != null) {
            Object[] objArr = p3aVar.a;
            int i = p3aVar.b;
            for (int i2 = 0; i2 < i; i2++) {
                a((j56) objArr[i2]);
            }
            p3aVar.e();
        }
    }

    public final void e(f56 f56Var) {
        d();
        this.b = f56Var;
    }
}
