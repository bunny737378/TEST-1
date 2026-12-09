package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class ad0 extends qv5 {
    public static final int ANDROID_APP_INFO_FIELD_NUMBER = 3;
    public static final int APPLICATION_PROCESS_STATE_FIELD_NUMBER = 5;
    public static final int APP_INSTANCE_ID_FIELD_NUMBER = 2;
    public static final int CUSTOM_ATTRIBUTES_FIELD_NUMBER = 6;
    private static final ad0 DEFAULT_INSTANCE;
    public static final int GOOGLE_APP_ID_FIELD_NUMBER = 1;
    private static volatile s4b PARSER;
    private yr androidAppInfo_;
    private int applicationProcessState_;
    private int bitField0_;
    private jj8 customAttributes_ = jj8.t;
    private String googleAppId_ = "";
    private String appInstanceId_ = "";

    static {
        ad0 ad0Var = new ad0();
        DEFAULT_INSTANCE = ad0Var;
        qv5.p(ad0.class, ad0Var);
    }

    public static ad0 s() {
        return DEFAULT_INSTANCE;
    }

    public static xc0 y() {
        return (xc0) DEFAULT_INSTANCE.i();
    }

    public final void A(String str) {
        Objects.requireNonNull(str);
        this.bitField0_ |= 2;
        this.appInstanceId_ = str;
    }

    public final void B(bd0 bd0Var) {
        this.applicationProcessState_ = bd0Var.q;
        this.bitField0_ |= 8;
    }

    public final void C(String str) {
        Objects.requireNonNull(str);
        this.bitField0_ |= 1;
        this.googleAppId_ = str;
    }

    @Override // defpackage.qv5
    public final Object j(int i) {
        s4b nv5Var;
        int iE = lra.E(i);
        if (iE == 0) {
            return (byte) 1;
        }
        if (iE == 2) {
            return new vxc(DEFAULT_INSTANCE, "\u0001\u0005\u0000\u0001\u0001\u0006\u0005\u0001\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဉ\u0002\u0005᠌\u0003\u00062", new Object[]{"bitField0_", "googleAppId_", "appInstanceId_", "androidAppInfo_", "applicationProcessState_", akd.t, "customAttributes_", yc0.a});
        }
        if (iE == 3) {
            return new ad0();
        }
        if (iE == 4) {
            return new xc0(DEFAULT_INSTANCE);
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
        synchronized (ad0.class) {
            nv5Var = PARSER;
            if (nv5Var == null) {
                nv5Var = new nv5(DEFAULT_INSTANCE);
                PARSER = nv5Var;
            }
        }
        return nv5Var;
    }

    public final yr r() {
        yr yrVar = this.androidAppInfo_;
        return yrVar == null ? yr.r() : yrVar;
    }

    public final boolean t() {
        return (this.bitField0_ & 4) != 0;
    }

    public final boolean u() {
        return (this.bitField0_ & 2) != 0;
    }

    public final boolean v() {
        return (this.bitField0_ & 8) != 0;
    }

    public final boolean w() {
        return (this.bitField0_ & 1) != 0;
    }

    public final jj8 x() {
        jj8 jj8Var = this.customAttributes_;
        if (jj8Var.q) {
            return jj8Var;
        }
        jj8 jj8VarC = jj8Var.c();
        this.customAttributes_ = jj8VarC;
        return jj8VarC;
    }

    public final void z(yr yrVar) {
        this.androidAppInfo_ = yrVar;
        this.bitField0_ |= 4;
    }
}
