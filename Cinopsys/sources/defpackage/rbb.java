package defpackage;

import java.util.Objects;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class rbb extends qv5 {
    private static final rbb DEFAULT_INSTANCE;
    private static volatile s4b PARSER = null;
    public static final int SESSION_ID_FIELD_NUMBER = 1;
    public static final int SESSION_VERBOSITY_FIELD_NUMBER = 2;
    private static final g67 sessionVerbosity_converter_ = new xw2((byte) 21);
    private int bitField0_;
    private String sessionId_ = "";
    private e67 sessionVerbosity_ = g47.w;

    static {
        rbb rbbVar = new rbb();
        DEFAULT_INSTANCE = rbbVar;
        qv5.p(rbb.class, rbbVar);
    }

    public static qbb u() {
        return (qbb) DEFAULT_INSTANCE.i();
    }

    @Override // defpackage.qv5
    public final Object j(int i) {
        s4b nv5Var;
        int iE = lra.E(i);
        if (iE == 0) {
            return (byte) 1;
        }
        if (iE == 2) {
            return new vxc(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဈ\u0000\u0002ࠞ", new Object[]{"bitField0_", "sessionId_", "sessionVerbosity_", ya6.K});
        }
        if (iE == 3) {
            return new rbb();
        }
        if (iE == 4) {
            return new qbb(DEFAULT_INSTANCE);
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
        synchronized (rbb.class) {
            nv5Var = PARSER;
            if (nv5Var == null) {
                nv5Var = new nv5(DEFAULT_INSTANCE);
                PARSER = nv5Var;
            }
        }
        return nv5Var;
    }

    public final void r() {
        RandomAccess randomAccess = this.sessionVerbosity_;
        boolean z = ((a3) randomAccess).q;
        RandomAccess randomAccess2 = randomAccess;
        if (!z) {
            g47 g47Var = (g47) randomAccess;
            g47 g47VarC = g47Var.c(g47Var.u << 1);
            this.sessionVerbosity_ = g47VarC;
            randomAccess2 = g47VarC;
        }
        ((g47) randomAccess2).d(1);
    }

    public final nbe s() {
        nbe nbeVar;
        int iF = ((g47) this.sessionVerbosity_).f(0);
        nbe nbeVar2 = nbe.t;
        if (iF != 0) {
            nbeVar = iF != 1 ? null : nbe.u;
        } else {
            nbeVar = nbeVar2;
        }
        return nbeVar == null ? nbeVar2 : nbeVar;
    }

    public final int t() {
        return ((g47) this.sessionVerbosity_).size();
    }

    public final void v(String str) {
        Objects.requireNonNull(str);
        this.bitField0_ |= 1;
        this.sessionId_ = str;
    }
}
