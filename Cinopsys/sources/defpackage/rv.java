package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class rv extends qv5 {
    public static final int CLIENT_TIME_US_FIELD_NUMBER = 1;
    private static final rv DEFAULT_INSTANCE;
    private static volatile s4b PARSER = null;
    public static final int USED_APP_JAVA_HEAP_MEMORY_KB_FIELD_NUMBER = 2;
    private int bitField0_;
    private long clientTimeUs_;
    private int usedAppJavaHeapMemoryKb_;

    static {
        rv rvVar = new rv();
        DEFAULT_INSTANCE = rvVar;
        qv5.p(rv.class, rvVar);
    }

    public static qv r() {
        return (qv) DEFAULT_INSTANCE.i();
    }

    @Override // defpackage.qv5
    public final Object j(int i) {
        s4b nv5Var;
        int iE = lra.E(i);
        if (iE == 0) {
            return (byte) 1;
        }
        if (iE == 2) {
            return new vxc(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002င\u0001", new Object[]{"bitField0_", "clientTimeUs_", "usedAppJavaHeapMemoryKb_"});
        }
        if (iE == 3) {
            return new rv();
        }
        if (iE == 4) {
            return new qv(DEFAULT_INSTANCE);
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
        synchronized (rv.class) {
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

    public final void t(int i) {
        this.bitField0_ |= 2;
        this.usedAppJavaHeapMemoryKb_ = i;
    }
}
