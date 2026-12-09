package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class phi extends qv5 {
    private static final phi DEFAULT_INSTANCE;
    public static final int DISPATCH_DESTINATION_FIELD_NUMBER = 1;
    private static volatile s4b PARSER;
    private int bitField0_;
    private int dispatchDestination_;

    static {
        phi phiVar = new phi();
        DEFAULT_INSTANCE = phiVar;
        qv5.p(phi.class, phiVar);
    }

    @Override // defpackage.qv5
    public final Object j(int i) {
        s4b nv5Var;
        int iE = lra.E(i);
        if (iE == 0) {
            return (byte) 1;
        }
        if (iE == 2) {
            return new vxc(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"bitField0_", "dispatchDestination_", bgd.N});
        }
        if (iE == 3) {
            return new phi();
        }
        if (iE == 4) {
            return new ohi();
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
        synchronized (phi.class) {
            nv5Var = PARSER;
            if (nv5Var == null) {
                nv5Var = new nv5(DEFAULT_INSTANCE);
                PARSER = nv5Var;
            }
        }
        return nv5Var;
    }
}
