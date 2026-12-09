package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class jm9 {
    public final eh7 a;
    public final t5h b;
    public final z04 c;
    public final fn5 d;
    public final pd8 e;
    public final t5h f;
    public float g = Float.NaN;
    public float h = Float.NaN;

    public jm9(eh7 eh7Var, t5h t5hVar, z04 z04Var, fn5 fn5Var, pd8 pd8Var) {
        this.a = eh7Var;
        this.b = t5hVar;
        this.c = z04Var;
        this.d = fn5Var;
        this.e = pd8Var;
        this.f = qgl.h0(t5hVar, eh7Var);
    }

    public final long a(int i, long j) {
        int i2;
        float f = this.h;
        float f2 = this.g;
        if (Float.isNaN(f) || Float.isNaN(f2)) {
            String str = km9.a;
            t5h t5hVar = this.f;
            mp4 mp4Var = mp4.q;
            fn5 fn5Var = this.d;
            pd8 pd8Var = this.e;
            z04 z04Var = this.c;
            zv zvVar = new zv(new dw(str, t5hVar, mp4Var, mp4Var, fn5Var, pd8Var, z04Var, false), 1, 1, h63.b(0, 0, 0, 0, 15));
            float f3 = new zv(new dw(km9.b, t5hVar, mp4Var, mp4Var, this.d, this.e, z04Var, true), 2, 1, h63.b(0, 0, 0, 0, 15)).f;
            float f4 = zvVar.f;
            float f5 = f3 - f4;
            this.h = f4;
            this.g = f5;
            f2 = f5;
            f = f4;
        }
        if (i != 1) {
            int iRound = Math.round((f2 * (i - 1)) + f);
            i2 = iRound >= 0 ? iRound : 0;
            int iG = g63.g(j);
            if (i2 > iG) {
                i2 = iG;
            }
        } else {
            i2 = g63.i(j);
        }
        return h63.a(g63.j(j), g63.h(j), i2, g63.g(j));
    }
}
