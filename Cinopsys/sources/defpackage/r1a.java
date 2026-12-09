package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class r1a implements w04 {
    public u4h q;
    public final /* synthetic */ s1a t;

    public r1a(s1a s1aVar) {
        this.t = s1aVar;
    }

    @Override // defpackage.w04
    public final float W0(long j) {
        if (!e6h.d(j)) {
            return b() * N(j);
        }
        s1a s1aVar = this.t;
        if (e6h.d(s1aVar.m.a.c)) {
            ds.r("InternalAutoSize -> toPx(): Cannot convert Em to Px when style.fontSize is Em\nDeclare the composable's style.fontSize with Sp units instead.");
            return 0.0f;
        }
        if (e6h.a(s1aVar.m.a.c, qt.M(Float.NaN, 0L))) {
            ds.r("InternalAutoSize -> toPx(): Cannot convert Em to Px when style.fontSize is not set. Please specify a font size.");
            return 0.0f;
        }
        return e6h.c(j) * W0(s1aVar.m.a.c);
    }

    public final u4h a() {
        return this.q;
    }

    @Override // defpackage.w04
    public final float b() {
        w04 w04Var = this.t.l;
        w04Var.getClass();
        return w04Var.b();
    }

    public final u4h c(long j, long j2) {
        long jI;
        s1a s1aVar = this.t;
        t5h t5hVar = s1aVar.m;
        long jA0 = e6h.d(j2) ? yg7.a0(s1aVar.m.a.c, j2) : j2;
        if (!e6h.a(jA0, s1aVar.m.a.c)) {
            s1aVar.f(t5h.a(s1aVar.m, 0L, jA0, null, null, 0L, null, 0L, null, null, 0, 16777213));
        }
        if (s1aVar.g > 1) {
            eh7 eh7Var = s1aVar.o;
            eh7Var.getClass();
            jI = s1aVar.i(j, eh7Var);
        } else {
            jI = j;
        }
        eh7 eh7Var2 = s1aVar.o;
        eh7Var2.getClass();
        q1a q1aVarB = s1aVar.b(jI, eh7Var2);
        eh7 eh7Var3 = s1aVar.o;
        eh7Var3.getClass();
        u4h u4hVarG = s1aVar.g(eh7Var3, jI, q1aVarB);
        this.q = u4hVarG;
        s1aVar.f(t5hVar);
        return u4hVarG;
    }

    @Override // defpackage.w04
    public final float r0() {
        w04 w04Var = this.t.l;
        w04Var.getClass();
        return w04Var.r0();
    }
}
