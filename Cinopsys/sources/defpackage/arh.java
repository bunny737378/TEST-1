package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class arh extends qv5 {
    public static final int CLIENT_START_TIME_US_FIELD_NUMBER = 4;
    public static final int COUNTERS_FIELD_NUMBER = 6;
    public static final int CUSTOM_ATTRIBUTES_FIELD_NUMBER = 8;
    private static final arh DEFAULT_INSTANCE;
    public static final int DURATION_US_FIELD_NUMBER = 5;
    public static final int IS_AUTO_FIELD_NUMBER = 2;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile s4b PARSER = null;
    public static final int PERF_SESSIONS_FIELD_NUMBER = 9;
    public static final int SUBTRACES_FIELD_NUMBER = 7;
    private int bitField0_;
    private long clientStartTimeUs_;
    private jj8 counters_;
    private jj8 customAttributes_;
    private long durationUs_;
    private boolean isAuto_;
    private String name_;
    private i67 perfSessions_;
    private i67 subtraces_;

    static {
        arh arhVar = new arh();
        DEFAULT_INSTANCE = arhVar;
        qv5.p(arh.class, arhVar);
    }

    public arh() {
        jj8 jj8Var = jj8.t;
        this.counters_ = jj8Var;
        this.customAttributes_ = jj8Var;
        this.name_ = "";
        zfc zfcVar = zfc.w;
        this.subtraces_ = zfcVar;
        this.perfSessions_ = zfcVar;
    }

    public static xqh H() {
        return (xqh) DEFAULT_INSTANCE.i();
    }

    public static arh z() {
        return DEFAULT_INSTANCE;
    }

    public final long A() {
        return this.durationUs_;
    }

    public final String B() {
        return this.name_;
    }

    public final i67 C() {
        return this.perfSessions_;
    }

    public final i67 D() {
        return this.subtraces_;
    }

    public final boolean E() {
        return (this.bitField0_ & 4) != 0;
    }

    public final jj8 F() {
        jj8 jj8Var = this.counters_;
        if (jj8Var.q) {
            return jj8Var;
        }
        jj8 jj8VarC = jj8Var.c();
        this.counters_ = jj8VarC;
        return jj8VarC;
    }

    public final jj8 G() {
        jj8 jj8Var = this.customAttributes_;
        if (jj8Var.q) {
            return jj8Var;
        }
        jj8 jj8VarC = jj8Var.c();
        this.customAttributes_ = jj8VarC;
        return jj8VarC;
    }

    public final void I(long j) {
        this.bitField0_ |= 4;
        this.clientStartTimeUs_ = j;
    }

    public final void J(long j) {
        this.bitField0_ |= 8;
        this.durationUs_ = j;
    }

    public final void K(String str) {
        Objects.requireNonNull(str);
        this.bitField0_ |= 1;
        this.name_ = str;
    }

    @Override // defpackage.qv5
    public final Object j(int i) {
        s4b nv5Var;
        int iE = lra.E(i);
        if (iE == 0) {
            return (byte) 1;
        }
        if (iE == 2) {
            return new vxc(DEFAULT_INSTANCE, "\u0001\b\u0000\u0001\u0001\t\b\u0002\u0002\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0004ဂ\u0002\u0005ဂ\u0003\u00062\u0007\u001b\b2\t\u001b", new Object[]{"bitField0_", "name_", "isAuto_", "clientStartTimeUs_", "durationUs_", "counters_", yqh.a, "subtraces_", arh.class, "customAttributes_", zqh.a, "perfSessions_", rbb.class});
        }
        if (iE == 3) {
            return new arh();
        }
        if (iE == 4) {
            return new xqh(DEFAULT_INSTANCE);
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
        synchronized (arh.class) {
            nv5Var = PARSER;
            if (nv5Var == null) {
                nv5Var = new nv5(DEFAULT_INSTANCE);
                PARSER = nv5Var;
            }
        }
        return nv5Var;
    }

    public final void r(List list) {
        i67 i67VarC = this.perfSessions_;
        if (!((a3) i67VarC).q) {
            i67VarC = i67VarC.c(i67VarC.size() << 1);
            this.perfSessions_ = i67VarC;
        }
        kv5.g(list, i67VarC);
    }

    public final void s(ArrayList arrayList) {
        i67 i67VarC = this.subtraces_;
        if (!((a3) i67VarC).q) {
            i67VarC = i67VarC.c(i67VarC.size() << 1);
            this.subtraces_ = i67VarC;
        }
        kv5.g(arrayList, i67VarC);
    }

    public final void t(rbb rbbVar) {
        i67 i67VarC = this.perfSessions_;
        if (!((a3) i67VarC).q) {
            i67VarC = i67VarC.c(i67VarC.size() << 1);
            this.perfSessions_ = i67VarC;
        }
        i67VarC.add(rbbVar);
    }

    public final void u(arh arhVar) {
        Objects.requireNonNull(arhVar);
        i67 i67VarC = this.subtraces_;
        if (!((a3) i67VarC).q) {
            i67VarC = i67VarC.c(i67VarC.size() << 1);
            this.subtraces_ = i67VarC;
        }
        i67VarC.add(arhVar);
    }

    public final boolean v() {
        return this.customAttributes_.containsKey("Hosting_activity");
    }

    public final int w() {
        return this.counters_.size();
    }

    public final Map x() {
        return Collections.unmodifiableMap(this.counters_);
    }

    public final Map y() {
        return Collections.unmodifiableMap(this.customAttributes_);
    }
}
