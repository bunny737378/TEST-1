package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class ev5 extends qv5 {
    public static final int ANDROID_MEMORY_READINGS_FIELD_NUMBER = 4;
    public static final int CPU_METRIC_READINGS_FIELD_NUMBER = 2;
    private static final ev5 DEFAULT_INSTANCE;
    public static final int GAUGE_METADATA_FIELD_NUMBER = 3;
    private static volatile s4b PARSER = null;
    public static final int SESSION_ID_FIELD_NUMBER = 1;
    private i67 androidMemoryReadings_;
    private int bitField0_;
    private i67 cpuMetricReadings_;
    private bv5 gaugeMetadata_;
    private String sessionId_ = "";

    static {
        ev5 ev5Var = new ev5();
        DEFAULT_INSTANCE = ev5Var;
        qv5.p(ev5.class, ev5Var);
    }

    public ev5() {
        zfc zfcVar = zfc.w;
        this.cpuMetricReadings_ = zfcVar;
        this.androidMemoryReadings_ = zfcVar;
    }

    public static dv5 A() {
        return (dv5) DEFAULT_INSTANCE.i();
    }

    public static ev5 w() {
        return DEFAULT_INSTANCE;
    }

    public final void B(bv5 bv5Var) {
        Objects.requireNonNull(bv5Var);
        this.gaugeMetadata_ = bv5Var;
        this.bitField0_ |= 2;
    }

    public final void C(String str) {
        Objects.requireNonNull(str);
        this.bitField0_ |= 1;
        this.sessionId_ = str;
    }

    @Override // defpackage.qv5
    public final Object j(int i) {
        s4b nv5Var;
        int iE = lra.E(i);
        if (iE == 0) {
            return (byte) 1;
        }
        if (iE == 2) {
            return new vxc(DEFAULT_INSTANCE, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဈ\u0000\u0002\u001b\u0003ဉ\u0001\u0004\u001b", new Object[]{"bitField0_", "sessionId_", "cpuMetricReadings_", ee3.class, "gaugeMetadata_", "androidMemoryReadings_", rv.class});
        }
        if (iE == 3) {
            return new ev5();
        }
        if (iE == 4) {
            return new dv5();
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
        synchronized (ev5.class) {
            nv5Var = PARSER;
            if (nv5Var == null) {
                nv5Var = new nv5(DEFAULT_INSTANCE);
                PARSER = nv5Var;
            }
        }
        return nv5Var;
    }

    public final void s(rv rvVar) {
        Objects.requireNonNull(rvVar);
        i67 i67VarC = this.androidMemoryReadings_;
        if (!((a3) i67VarC).q) {
            i67VarC = i67VarC.c(i67VarC.size() << 1);
            this.androidMemoryReadings_ = i67VarC;
        }
        i67VarC.add(rvVar);
    }

    public final void t(ee3 ee3Var) {
        Objects.requireNonNull(ee3Var);
        i67 i67VarC = this.cpuMetricReadings_;
        if (!((a3) i67VarC).q) {
            i67VarC = i67VarC.c(i67VarC.size() << 1);
            this.cpuMetricReadings_ = i67VarC;
        }
        i67VarC.add(ee3Var);
    }

    public final int u() {
        return this.androidMemoryReadings_.size();
    }

    public final int v() {
        return this.cpuMetricReadings_.size();
    }

    public final bv5 x() {
        bv5 bv5Var = this.gaugeMetadata_;
        return bv5Var == null ? bv5.r() : bv5Var;
    }

    public final boolean y() {
        return (this.bitField0_ & 2) != 0;
    }

    public final boolean z() {
        return (this.bitField0_ & 1) != 0;
    }
}
