package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public abstract class j1h {
    public static final String a = edg.A0(10, "H");

    public static long a(t5h t5hVar, w04 w04Var, fn5 fn5Var, pd8 pd8Var) {
        zv zvVarB = b(t5hVar, w04Var, fn5Var, pd8Var, 1, false);
        return (((long) ick.A(zvVarB.a.b())) << 32) | (((long) ick.A(zvVarB.f)) & 4294967295L);
    }

    public static final zv b(t5h t5hVar, w04 w04Var, fn5 fn5Var, pd8 pd8Var, int i, boolean z) {
        String strR0 = ql2.R0(zsk.b0(0, i), "\n", null, null, new f9g((byte) 19), 30);
        mp4 mp4Var = mp4.q;
        return new zv(new dw(strR0, t5hVar, mp4Var, mp4Var, fn5Var, pd8Var, w04Var, z), i, 1, h63.b(0, 0, 0, 0, 15));
    }
}
