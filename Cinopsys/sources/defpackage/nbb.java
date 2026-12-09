package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class nbb extends qv5 implements obb {
    public static final int APPLICATION_INFO_FIELD_NUMBER = 1;
    private static final nbb DEFAULT_INSTANCE;
    public static final int GAUGE_METRIC_FIELD_NUMBER = 4;
    public static final int NETWORK_REQUEST_METRIC_FIELD_NUMBER = 3;
    private static volatile s4b PARSER = null;
    public static final int TRACE_METRIC_FIELD_NUMBER = 2;
    public static final int TRANSPORT_INFO_FIELD_NUMBER = 5;
    private ad0 applicationInfo_;
    private int bitField0_;
    private ev5 gaugeMetric_;
    private jaa networkRequestMetric_;
    private arh traceMetric_;
    private phi transportInfo_;

    static {
        nbb nbbVar = new nbb();
        DEFAULT_INSTANCE = nbbVar;
        qv5.p(nbb.class, nbbVar);
    }

    public static mbb t() {
        return (mbb) DEFAULT_INSTANCE.i();
    }

    @Override // defpackage.obb
    public final boolean a() {
        return (this.bitField0_ & 8) != 0;
    }

    @Override // defpackage.obb
    public final boolean b() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // defpackage.obb
    public final arh c() {
        arh arhVar = this.traceMetric_;
        return arhVar == null ? arh.z() : arhVar;
    }

    @Override // defpackage.obb
    public final boolean d() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // defpackage.obb
    public final jaa e() {
        jaa jaaVar = this.networkRequestMetric_;
        return jaaVar == null ? jaa.u() : jaaVar;
    }

    @Override // defpackage.obb
    public final ev5 f() {
        ev5 ev5Var = this.gaugeMetric_;
        return ev5Var == null ? ev5.w() : ev5Var;
    }

    @Override // defpackage.qv5
    public final Object j(int i) {
        s4b nv5Var;
        int iE = lra.E(i);
        if (iE == 0) {
            return (byte) 1;
        }
        if (iE == 2) {
            return new vxc(DEFAULT_INSTANCE, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဉ\u0003\u0005ဉ\u0004", new Object[]{"bitField0_", "applicationInfo_", "traceMetric_", "networkRequestMetric_", "gaugeMetric_", "transportInfo_"});
        }
        if (iE == 3) {
            return new nbb();
        }
        if (iE == 4) {
            return new mbb(DEFAULT_INSTANCE);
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
        synchronized (nbb.class) {
            nv5Var = PARSER;
            if (nv5Var == null) {
                nv5Var = new nv5(DEFAULT_INSTANCE);
                PARSER = nv5Var;
            }
        }
        return nv5Var;
    }

    public final ad0 r() {
        ad0 ad0Var = this.applicationInfo_;
        return ad0Var == null ? ad0.s() : ad0Var;
    }

    public final boolean s() {
        return (this.bitField0_ & 1) != 0;
    }

    public final void u(ad0 ad0Var) {
        this.applicationInfo_ = ad0Var;
        this.bitField0_ |= 1;
    }

    public final void v(ev5 ev5Var) {
        this.gaugeMetric_ = ev5Var;
        this.bitField0_ |= 8;
    }

    public final void w(jaa jaaVar) {
        this.networkRequestMetric_ = jaaVar;
        this.bitField0_ |= 4;
    }

    public final void x(arh arhVar) {
        this.traceMetric_ = arhVar;
        this.bitField0_ |= 2;
    }
}
