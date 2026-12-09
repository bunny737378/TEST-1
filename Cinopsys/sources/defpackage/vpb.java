package defpackage;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class vpb extends rv5 {
    private static final vpb DEFAULT_INSTANCE;
    private static volatile t4b PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private kj8 preferences_ = kj8.t;

    static {
        vpb vpbVar = new vpb();
        DEFAULT_INSTANCE = vpbVar;
        rv5.i(vpb.class, vpbVar);
    }

    public static tpb n() {
        return (tpb) ((lv5) DEFAULT_INSTANCE.b(5));
    }

    public static vpb o(FileInputStream fileInputStream) {
        vpb vpbVar = DEFAULT_INSTANCE;
        fj2 fj2Var = new fj2(fileInputStream);
        i25 i25VarA = i25.a();
        rv5 rv5VarH = vpbVar.h();
        try {
            xfc xfcVar = xfc.b;
            xfcVar.getClass();
            sod sodVarA = xfcVar.a(rv5VarH.getClass());
            hj2 hj2Var = (hj2) fj2Var.c;
            if (hj2Var == null) {
                hj2Var = new hj2(fj2Var);
            }
            sodVarA.f(rv5VarH, hj2Var, i25VarA);
            sodVarA.b(rv5VarH);
            if (rv5.e(rv5VarH, true)) {
                return (vpb) rv5VarH;
            }
            throw new p87(new soi().getMessage());
        } catch (p87 e) {
            if (e.q) {
                throw new p87(e.getMessage(), e);
            }
            throw e;
        } catch (IOException e2) {
            if (e2.getCause() instanceof p87) {
                throw ((p87) e2.getCause());
            }
            throw new p87(e2.getMessage(), e2);
        } catch (soi e3) {
            throw new p87(e3.getMessage());
        } catch (RuntimeException e4) {
            if (e4.getCause() instanceof p87) {
                throw ((p87) e4.getCause());
            }
            throw e4;
        }
    }

    @Override // defpackage.rv5
    public final Object b(int i) {
        t4b ov5Var;
        int iE = lra.E(i);
        if (iE == 0) {
            return (byte) 1;
        }
        if (iE == 2) {
            return new wxc(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", upb.a});
        }
        if (iE == 3) {
            return new vpb();
        }
        if (iE == 4) {
            return new tpb(DEFAULT_INSTANCE);
        }
        if (iE == 5) {
            return DEFAULT_INSTANCE;
        }
        if (iE != 6) {
            throw null;
        }
        t4b t4bVar = PARSER;
        if (t4bVar != null) {
            return t4bVar;
        }
        synchronized (vpb.class) {
            ov5Var = PARSER;
            if (ov5Var == null) {
                ov5Var = new ov5(DEFAULT_INSTANCE);
                PARSER = ov5Var;
            }
        }
        return ov5Var;
    }

    public final Map l() {
        return Collections.unmodifiableMap(this.preferences_);
    }

    public final kj8 m() {
        kj8 kj8Var = this.preferences_;
        if (kj8Var.q) {
            return kj8Var;
        }
        kj8 kj8VarB = kj8Var.b();
        this.preferences_ = kj8VarB;
        return kj8VarB;
    }
}
