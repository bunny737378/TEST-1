package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class bf extends kqe {
    public foe a;
    public final f4b b;

    public bf(foe foeVar, b1d b1dVar) {
        this.a = foeVar;
        this.b = tl8.B(b1dVar);
    }

    @Override // defpackage.kqe
    public final kqe a(loe loeVar, foe foeVar, long j, long j2, long j3) {
        Object obj;
        gi giVar = new gi(j, rma.h(j2, j3), j3);
        b1d b1dVarC = c();
        if (b1dVarC == null) {
            foe foeVar2 = this.a;
            if (foeVar2 == null) {
                p3a p3aVar = loeVar.d;
                Object[] objArr = p3aVar.a;
                int i = p3aVar.b;
                int i2 = 0;
                while (true) {
                    if (i2 >= i) {
                        obj = null;
                        break;
                    }
                    obj = objArr[i2];
                    if (loeVar.b().contains((moe) obj)) {
                        break;
                    }
                    i2++;
                }
                moe moeVar = (moe) obj;
                foeVar2 = moeVar != null ? moeVar.G : null;
            }
            b1dVarC = h6e.u0(loeVar, foeVar2);
            if (b1dVarC == null) {
                b1dVarC = qgl.g(j2, j);
            }
        }
        h6e.F0(giVar, j, j2, j3, true);
        return new af(giVar, foeVar, b1dVarC);
    }

    @Override // defpackage.kqe
    public final boolean b() {
        return true;
    }

    @Override // defpackage.kqe
    public final b1d c() {
        return (b1d) this.b.getValue();
    }

    @Override // defpackage.kqe
    public final gi e() {
        return null;
    }

    @Override // defpackage.kqe
    public final b1d f(loe loeVar) {
        Object obj;
        b1d b1dVarC = c();
        if (b1dVarC != null) {
            return b1dVarC;
        }
        if (c() == null) {
            foe foeVar = this.a;
            if (foeVar == null) {
                p3a p3aVar = loeVar.d;
                Object[] objArr = p3aVar.a;
                int i = p3aVar.b;
                int i2 = 0;
                while (true) {
                    if (i2 >= i) {
                        obj = null;
                        break;
                    }
                    obj = objArr[i2];
                    if (loeVar.b().contains((moe) obj)) {
                        break;
                    }
                    i2++;
                }
                moe moeVar = (moe) obj;
                foeVar = moeVar != null ? moeVar.G : null;
            }
            b1d b1dVarU0 = h6e.u0(loeVar, foeVar);
            if (b1dVarU0 != null) {
                this.b.setValue(b1dVarU0);
            }
        }
        return c();
    }

    @Override // defpackage.kqe
    public final kqe g(foe foeVar) {
        if (this.a == null) {
            this.a = foeVar;
        }
        return this;
    }

    @Override // defpackage.kqe
    public final void i(b1d b1dVar) {
        this.b.setValue(b1dVar);
    }
}
