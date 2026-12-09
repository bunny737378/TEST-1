package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class nx3 implements po1 {
    public final u2b b;
    public final po1 c;
    public final eh7 d;

    public nx3(u2b u2bVar, po1 po1Var, eh7 eh7Var) {
        this.b = u2bVar;
        this.c = po1Var;
        this.d = eh7Var;
    }

    @Override // defpackage.po1
    public final float a(float f, float f2, float f3) {
        int iO;
        int iO2;
        int iO3;
        float fA = this.c.a(f, f2, f3);
        boolean z = false;
        float f4 = f + f2;
        if (f <= 0.0f ? f4 <= 1.0f : f4 > f3) {
            z = true;
        }
        float fAbs = Math.abs(fA);
        eh7 eh7Var = eh7.t;
        dsa dsaVar = dsa.t;
        eh7 eh7Var2 = this.d;
        u2b u2bVar = this.b;
        if (fAbs != 0.0f && z) {
            if (eh7Var2 == eh7Var && u2bVar.l().e == dsaVar) {
                iO3 = u2bVar.o() + (-u2bVar.g);
            } else {
                iO3 = u2bVar.g;
            }
            float fO = iO3 * (-1.0f);
            while (fA > 0.0f && fO < fA) {
                fO += u2bVar.o();
            }
            while (fA < 0.0f && fO > fA) {
                fO -= u2bVar.o();
            }
            return fO;
        }
        int i = u2bVar.g;
        f4b f4bVar = u2bVar.G;
        if (Math.abs(i) < 1.0E-6d) {
            return 0.0f;
        }
        if (eh7Var2 == eh7Var && u2bVar.l().e == dsaVar) {
            iO = u2bVar.o() + (-u2bVar.g);
        } else {
            iO = u2bVar.g;
        }
        float f5 = iO * (-1.0f);
        if (eh7Var2 == eh7Var && u2bVar.l().e == dsaVar) {
            if (!((Boolean) f4bVar.getValue()).booleanValue()) {
                iO2 = u2bVar.o();
                f5 += iO2;
            }
        } else if (((Boolean) f4bVar.getValue()).booleanValue()) {
            iO2 = u2bVar.o();
            f5 += iO2;
        }
        return zsk.t(f5, -f3, f3);
    }
}
