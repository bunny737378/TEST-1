package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class ej7 extends pv5 {
    private static final ej7 DEFAULT_INSTANCE;
    public static final int DELETE_FIELD_NUMBER = 3;
    public static final int LAMBDA_FIELD_NUMBER = 4;
    public static final int MY_PACKAGE_REPLACED_FIELD_NUMBER = 6;
    public static final int OPTIONS_CHANGED_FIELD_NUMBER = 2;
    private static volatile r4b PARSER = null;
    public static final int RUN_CALLBACK_FIELD_NUMBER = 5;
    public static final int UPDATE_FIELD_NUMBER = 1;
    private int requestCase_ = 0;
    private Object request_;

    static {
        ej7 ej7Var = new ej7();
        DEFAULT_INSTANCE = ej7Var;
        pv5.j(ej7.class, ej7Var);
    }

    public static ri7 x() {
        return (ri7) DEFAULT_INSTANCE.b();
    }

    public static ej7 y(byte[] bArr) throws n87 {
        pv5 pv5Var = DEFAULT_INSTANCE;
        int length = bArr.length;
        g25 g25VarA = g25.a();
        if (length != 0) {
            pv5 pv5VarI = pv5Var.i();
            try {
                ufc ufcVar = ufc.c;
                ufcVar.getClass();
                qod qodVarA = ufcVar.a(pv5VarI.getClass());
                ie0 ie0Var = new ie0();
                g25VarA.getClass();
                qodVarA.i(pv5VarI, bArr, 0, length, ie0Var);
                qodVarA.b(pv5VarI);
                pv5Var = pv5VarI;
            } catch (IOException e) {
                if (e.getCause() instanceof n87) {
                    throw ((n87) e.getCause());
                }
                throw new n87(e.getMessage(), e);
            } catch (IndexOutOfBoundsException unused) {
                throw n87.f();
            } catch (n87 e2) {
                if (e2.q) {
                    throw new n87(e2.getMessage(), e2);
                }
                throw e2;
            } catch (roi e3) {
                throw new n87(e3.getMessage());
            }
        }
        if (pv5Var == null || pv5.f(pv5Var, true)) {
            return (ej7) pv5Var;
        }
        throw new n87(new roi().getMessage());
    }

    public final void A(vi7 vi7Var) {
        this.request_ = vi7Var;
        this.requestCase_ = 4;
    }

    public final void B(xi7 xi7Var) {
        this.request_ = xi7Var;
        this.requestCase_ = 6;
    }

    public final void C(zi7 zi7Var) {
        this.request_ = zi7Var;
        this.requestCase_ = 2;
    }

    public final void D(bj7 bj7Var) {
        this.request_ = bj7Var;
        this.requestCase_ = 5;
    }

    public final void E(dj7 dj7Var) {
        this.request_ = dj7Var;
        this.requestCase_ = 1;
    }

    @Override // defpackage.pv5
    public final Object c(int i) {
        r4b mv5Var;
        switch (lra.E(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new uxc(DEFAULT_INSTANCE, "\u0000\u0006\u0001\u0000\u0001\u0006\u0006\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006<\u0000", new Object[]{"request_", "requestCase_", dj7.class, zi7.class, ti7.class, vi7.class, bj7.class, xi7.class});
            case 3:
                return new ej7();
            case 4:
                return new ri7(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                r4b r4bVar = PARSER;
                if (r4bVar != null) {
                    return r4bVar;
                }
                synchronized (ej7.class) {
                    mv5Var = PARSER;
                    if (mv5Var == null) {
                        mv5Var = new mv5();
                        PARSER = mv5Var;
                    }
                    break;
                }
                return mv5Var;
            default:
                vbd.i();
                return null;
        }
    }

    public final ti7 m() {
        return this.requestCase_ == 3 ? (ti7) this.request_ : ti7.o();
    }

    public final vi7 n() {
        return this.requestCase_ == 4 ? (vi7) this.request_ : vi7.o();
    }

    public final zi7 o() {
        return this.requestCase_ == 2 ? (zi7) this.request_ : zi7.o();
    }

    public final bj7 p() {
        return this.requestCase_ == 5 ? (bj7) this.request_ : bj7.p();
    }

    public final dj7 q() {
        return this.requestCase_ == 1 ? (dj7) this.request_ : dj7.o();
    }

    public final boolean r() {
        return this.requestCase_ == 3;
    }

    public final boolean s() {
        return this.requestCase_ == 4;
    }

    public final boolean t() {
        return this.requestCase_ == 6;
    }

    public final boolean u() {
        return this.requestCase_ == 2;
    }

    public final boolean v() {
        return this.requestCase_ == 5;
    }

    public final boolean w() {
        return this.requestCase_ == 1;
    }

    public final void z(ti7 ti7Var) {
        this.request_ = ti7Var;
        this.requestCase_ = 3;
    }
}
