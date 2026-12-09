package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class yr extends qv5 {
    private static final yr DEFAULT_INSTANCE;
    public static final int PACKAGE_NAME_FIELD_NUMBER = 1;
    private static volatile s4b PARSER = null;
    public static final int SDK_VERSION_FIELD_NUMBER = 2;
    public static final int VERSION_NAME_FIELD_NUMBER = 3;
    private int bitField0_;
    private String packageName_ = "";
    private String sdkVersion_ = "";
    private String versionName_ = "";

    static {
        yr yrVar = new yr();
        DEFAULT_INSTANCE = yrVar;
        qv5.p(yr.class, yrVar);
    }

    public static yr r() {
        return DEFAULT_INSTANCE;
    }

    public static wr u() {
        return (wr) DEFAULT_INSTANCE.i();
    }

    @Override // defpackage.qv5
    public final Object j(int i) {
        s4b nv5Var;
        int iE = lra.E(i);
        if (iE == 0) {
            return (byte) 1;
        }
        if (iE == 2) {
            return new vxc(DEFAULT_INSTANCE, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002", new Object[]{"bitField0_", "packageName_", "sdkVersion_", "versionName_"});
        }
        if (iE == 3) {
            return new yr();
        }
        if (iE == 4) {
            return new wr(DEFAULT_INSTANCE);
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
        synchronized (yr.class) {
            nv5Var = PARSER;
            if (nv5Var == null) {
                nv5Var = new nv5(DEFAULT_INSTANCE);
                PARSER = nv5Var;
            }
        }
        return nv5Var;
    }

    public final boolean s() {
        return (this.bitField0_ & 1) != 0;
    }

    public final boolean t() {
        return (this.bitField0_ & 2) != 0;
    }

    public final void v(String str) {
        Objects.requireNonNull(str);
        this.bitField0_ |= 1;
        this.packageName_ = str;
    }

    public final void w() {
        this.bitField0_ |= 2;
        this.sdkVersion_ = "23.0.1";
    }

    public final void x(String str) {
        this.bitField0_ |= 4;
        this.versionName_ = str;
    }
}
