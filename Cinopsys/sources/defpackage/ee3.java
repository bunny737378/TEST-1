package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ee3 extends qv5 {
    public static final int CLIENT_TIME_US_FIELD_NUMBER = 1;
    private static final ee3 DEFAULT_INSTANCE;
    private static volatile s4b PARSER = null;
    public static final int SYSTEM_TIME_US_FIELD_NUMBER = 3;
    public static final int USER_TIME_US_FIELD_NUMBER = 2;
    private int bitField0_;
    private long clientTimeUs_;
    private long systemTimeUs_;
    private long userTimeUs_;

    static {
        ee3 ee3Var = new ee3();
        DEFAULT_INSTANCE = ee3Var;
        qv5.p(ee3.class, ee3Var);
    }

    public static de3 r() {
        return (de3) DEFAULT_INSTANCE.i();
    }

    @Override // defpackage.qv5
    public final Object j(int i) {
        s4b nv5Var;
        int iE = lra.E(i);
        if (iE == 0) {
            return (byte) 1;
        }
        if (iE == 2) {
            return new vxc(DEFAULT_INSTANCE, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001\u0003ဂ\u0002", new Object[]{"bitField0_", "clientTimeUs_", "userTimeUs_", "systemTimeUs_"});
        }
        if (iE == 3) {
            return new ee3();
        }
        if (iE == 4) {
            return new de3(DEFAULT_INSTANCE);
        }
        if (iE == 5) {
            return DEFAULT_INSTANCE;
        }
        if (iE != 6) {
            throw null;
        }
        s4b s4bVar = PARSER;
        if (s4bVar != null) {
            return s4bVar;
        }
        synchronized (ee3.class) {
            nv5Var = PARSER;
            if (nv5Var == null) {
                nv5Var = new nv5(DEFAULT_INSTANCE);
                PARSER = nv5Var;
            }
        }
        return nv5Var;
    }

    public final void s(long j) {
        this.bitField0_ |= 1;
        this.clientTimeUs_ = j;
    }

    public final void t(long j) {
        this.bitField0_ |= 4;
        this.systemTimeUs_ = j;
    }

    public final void u(long j) {
        this.bitField0_ |= 2;
        this.userTimeUs_ = j;
    }
}
