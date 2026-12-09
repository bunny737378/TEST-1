package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class c5h {
    public final fn5 a;
    public final pd8 b;
    public final w04 c;
    public final eh7 d;
    public final fsc e;

    public c5h(fn5 fn5Var, pd8 pd8Var, w04 w04Var, eh7 eh7Var, int i) {
        this.a = fn5Var;
        this.b = pd8Var;
        this.c = w04Var;
        this.d = eh7Var;
        this.e = i > 0 ? new fsc(i) : null;
    }

    public static u4h a(c5h c5hVar, String str, t5h t5hVar, boolean z, int i, long j, eh7 eh7Var, w04 w04Var, int i2) {
        int i3 = (i2 & 4) != 0 ? 1 : 2;
        boolean z2 = (i2 & 8) != 0 ? true : z;
        int i4 = (i2 & 16) != 0 ? Integer.MAX_VALUE : i;
        long jB = (i2 & 32) != 0 ? h63.b(0, 0, 0, 0, 15) : j;
        eh7 eh7Var2 = (i2 & 64) != 0 ? c5hVar.d : eh7Var;
        w04 w04Var2 = (i2 & 128) != 0 ? c5hVar.c : w04Var;
        fn5 fn5Var = c5hVar.a;
        pd8 pd8Var = c5hVar.b;
        c5hVar.getClass();
        return b(c5hVar, new b40(str), t5hVar, i3, z2, i4, jB, eh7Var2, w04Var2, fn5Var, pd8Var, 32);
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0095  */
    public static u4h b(c5h c5hVar, b40 b40Var, t5h t5hVar, int i, boolean z, int i2, long j, eh7 eh7Var, w04 w04Var, fn5 fn5Var, pd8 pd8Var, int i3) {
        u4h u4hVar;
        int i4 = 1;
        int i5 = (i3 & 4) != 0 ? 1 : i;
        boolean z2 = (i3 & 8) != 0 ? true : z;
        int iH = Integer.MAX_VALUE;
        int i6 = (i3 & 16) != 0 ? Integer.MAX_VALUE : i2;
        long jB = (i3 & 64) != 0 ? h63.b(0, 0, 0, 0, 15) : j;
        eh7 eh7Var2 = (i3 & 128) != 0 ? c5hVar.d : eh7Var;
        w04 w04Var2 = (i3 & 256) != 0 ? c5hVar.c : w04Var;
        fn5 fn5Var2 = (i3 & 512) != 0 ? c5hVar.a : fn5Var;
        pd8 pd8Var2 = (i3 & 2048) != 0 ? c5hVar.b : pd8Var;
        fsc fscVar = c5hVar.e;
        mp4 mp4Var = mp4.q;
        t4h t4hVar = new t4h(b40Var, t5hVar, mp4Var, i6, z2, i5, w04Var2, eh7Var2, fn5Var2, pd8Var2, jB);
        long j2 = jB;
        if (fscVar != null) {
            wu1 wu1Var = new wu1(t4hVar);
            ch8 ch8Var = (ch8) fscVar.t;
            if (ch8Var != null) {
                u4hVar = (u4h) ch8Var.c(wu1Var);
            } else if (e77.i((wu1) fscVar.u, wu1Var)) {
                u4hVar = (u4h) fscVar.v;
            } else {
                u4hVar = null;
            }
            if (u4hVar == null || u4hVar.b.a.h()) {
                u4hVar = null;
            }
        } else {
            u4hVar = null;
        }
        if (u4hVar != null) {
            q1a q1aVar = u4hVar.b;
            return new u4h(t4hVar, q1aVar, h63.d(j2, (((long) ((int) Math.ceil(q1aVar.d))) << 32) | (((long) ((int) Math.ceil(q1aVar.e))) & 4294967295L)));
        }
        bm2 bm2Var = new bm2(b40Var, qgl.h0(t5hVar, eh7Var2), mp4Var, w04Var2, fn5Var2, z2, pd8Var2);
        int iJ = g63.j(j2);
        if ((z2 || i5 == 2 || i5 == 4 || i5 == 5) && g63.d(j2)) {
            iH = g63.h(j2);
        }
        int iU = iH;
        if (z2 || (i5 != 2 && i5 != 4 && i5 != 5)) {
            i4 = i6;
        }
        if (iJ != iU) {
            iU = zsk.u((int) Math.ceil(bm2Var.i()), iJ, iU);
        }
        q1a q1aVar2 = new q1a(bm2Var, ual.A(0, iU, 0, g63.g(j2)), i4, i5);
        u4h u4hVar2 = new u4h(t4hVar, q1aVar2, h63.d(j2, (((long) ((int) Math.ceil(q1aVar2.d))) << 32) | (((long) ((int) Math.ceil(q1aVar2.e))) & 4294967295L)));
        if (fscVar != null) {
            ch8 ch8Var2 = (ch8) fscVar.t;
            if (ch8Var2 != null) {
                ch8Var2.d(new wu1(t4hVar), u4hVar2);
                return u4hVar2;
            }
            fscVar.u = new wu1(t4hVar);
            fscVar.v = u4hVar2;
        }
        return u4hVar2;
    }
}
