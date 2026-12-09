package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class r4 extends p4 {
    public static r4 e;
    public static final xad f = xad.t;
    public static final xad g = xad.q;
    public u4h c;
    public d8e d;

    @Override // defpackage.p4
    public final int[] g(int i) {
        int iE;
        if (l().length() > 0 && i < l().length()) {
            try {
                d8e d8eVar = this.d;
                if (d8eVar == null) {
                    e77.X("node");
                    throw null;
                }
                b1d b1dVarG = d8eVar.g();
                int iRound = Math.round(b1dVarG.d - b1dVarG.b);
                if (i <= 0) {
                    i = 0;
                }
                u4h u4hVar = this.c;
                if (u4hVar == null) {
                    e77.X("layoutResult");
                    throw null;
                }
                int iD = u4hVar.b.d(i);
                u4h u4hVar2 = this.c;
                if (u4hVar2 == null) {
                    e77.X("layoutResult");
                    throw null;
                }
                float f2 = u4hVar2.b.f(iD) + iRound;
                u4h u4hVar3 = this.c;
                if (u4hVar3 == null) {
                    e77.X("layoutResult");
                    throw null;
                }
                q1a q1aVar = u4hVar3.b;
                float f3 = q1aVar.f(q1aVar.f - 1);
                u4h u4hVar4 = this.c;
                if (f2 < f3) {
                    if (u4hVar4 == null) {
                        e77.X("layoutResult");
                        throw null;
                    }
                    iE = u4hVar4.b.e(f2);
                } else {
                    if (u4hVar4 == null) {
                        e77.X("layoutResult");
                        throw null;
                    }
                    iE = u4hVar4.b.f;
                }
                return j(i, v(iE - 1, g) + 1);
            } catch (IllegalStateException unused) {
            }
        }
        return null;
    }

    @Override // defpackage.p4
    public final int[] r(int i) {
        int iE;
        if (l().length() > 0 && i > 0) {
            try {
                d8e d8eVar = this.d;
                if (d8eVar == null) {
                    e77.X("node");
                    throw null;
                }
                b1d b1dVarG = d8eVar.g();
                int iRound = Math.round(b1dVarG.d - b1dVarG.b);
                int length = l().length();
                if (length <= i) {
                    i = length;
                }
                u4h u4hVar = this.c;
                if (u4hVar == null) {
                    e77.X("layoutResult");
                    throw null;
                }
                int iD = u4hVar.b.d(i);
                u4h u4hVar2 = this.c;
                if (u4hVar2 == null) {
                    e77.X("layoutResult");
                    throw null;
                }
                float f2 = u4hVar2.b.f(iD) - iRound;
                if (f2 > 0.0f) {
                    u4h u4hVar3 = this.c;
                    if (u4hVar3 == null) {
                        e77.X("layoutResult");
                        throw null;
                    }
                    iE = u4hVar3.b.e(f2);
                } else {
                    iE = 0;
                }
                if (i == l().length() && iE < iD) {
                    iE++;
                }
                return j(v(iE, f), i);
            } catch (IllegalStateException unused) {
            }
        }
        return null;
    }

    public final int v(int i, xad xadVar) {
        u4h u4hVar = this.c;
        if (u4hVar == null) {
            e77.X("layoutResult");
            throw null;
        }
        int iJ = u4hVar.j(i);
        u4h u4hVar2 = this.c;
        if (u4hVar2 == null) {
            e77.X("layoutResult");
            throw null;
        }
        xad xadVarK = u4hVar2.k(iJ);
        u4h u4hVar3 = this.c;
        if (xadVar != xadVarK) {
            if (u4hVar3 != null) {
                return u4hVar3.j(i);
            }
            e77.X("layoutResult");
            throw null;
        }
        if (u4hVar3 != null) {
            return u4hVar3.b.c(i, false) - 1;
        }
        e77.X("layoutResult");
        throw null;
    }

    public final void w(String str, u4h u4hVar, d8e d8eVar) {
        this.a = str;
        this.c = u4hVar;
        this.d = d8eVar;
    }
}
