package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class s77 {
    public static final qpb d = new qpb("intro_completed");
    public static final qpb e = new qpb("has_seen_intro");
    public static final qpb f = new qpb("trakt_access_token");
    public static final qpb g = new qpb("last_seen_version_code");
    public final eo3 a;
    public final ba1 b;
    public final ba1 c;

    public s77(eo3 eo3Var) {
        eo3Var.getClass();
        this.a = eo3Var;
        this.b = new ba1(eo3Var.b(), (byte) 23);
        this.c = new ba1(eo3Var.b(), (byte) 24);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(la3 la3Var) {
        m77 m77Var;
        if (la3Var instanceof m77) {
            m77Var = (m77) la3Var;
            int i = m77Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                m77Var.x = i - Integer.MIN_VALUE;
            } else {
                m77Var = new m77(this, la3Var);
            }
        } else {
            m77Var = new m77(this, la3Var);
        }
        Object obj = m77Var.v;
        int i2 = m77Var.x;
        if (i2 == 0) {
            d26.N(obj);
            mu4 mu4Var = new mu4();
            m77Var.x = 1;
            Object objE = jn4.E(this.a, mu4Var, m77Var);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(int i, la3 la3Var) {
        n77 n77Var;
        if (la3Var instanceof n77) {
            n77Var = (n77) la3Var;
            int i2 = n77Var.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                n77Var.x = i2 - Integer.MIN_VALUE;
            } else {
                n77Var = new n77(this, la3Var);
            }
        } else {
            n77Var = new n77(this, la3Var);
        }
        Object obj = n77Var.v;
        int i3 = n77Var.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            a7 a7Var = new a7(i, ja3Var, (byte) 17);
            n77Var.x = 1;
            Object objE = jn4.E(this.a, a7Var, n77Var);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }
}
