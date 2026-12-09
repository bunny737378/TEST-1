package defpackage;

import java.io.FileInputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class jj7 extends pv5 {
    private static final jj7 DEFAULT_INSTANCE;
    public static final int LAYOUT_FIELD_NUMBER = 1;
    public static final int NEXT_INDEX_FIELD_NUMBER = 2;
    private static volatile r4b PARSER;
    private h67 layout_ = yfc.v;
    private int nextIndex_;

    static {
        jj7 jj7Var = new jj7();
        DEFAULT_INSTANCE = jj7Var;
        pv5.j(jj7.class, jj7Var);
    }

    public static jj7 o() {
        return DEFAULT_INSTANCE;
    }

    public static jj7 r(FileInputStream fileInputStream) throws n87 {
        jj7 jj7Var = DEFAULT_INSTANCE;
        ej2 ej2Var = new ej2(fileInputStream);
        g25 g25VarA = g25.a();
        pv5 pv5VarI = jj7Var.i();
        try {
            ufc ufcVar = ufc.c;
            ufcVar.getClass();
            qod qodVarA = ufcVar.a(pv5VarI.getClass());
            lj1 lj1Var = ej2Var.b;
            if (lj1Var == null) {
                lj1Var = new lj1(ej2Var);
            }
            qodVarA.f(pv5VarI, lj1Var, g25VarA);
            qodVarA.b(pv5VarI);
            if (pv5.f(pv5VarI, true)) {
                return (jj7) pv5VarI;
            }
            throw new n87(new roi().getMessage());
        } catch (n87 e) {
            if (e.q) {
                throw new n87(e.getMessage(), e);
            }
            throw e;
        } catch (IOException e2) {
            if (e2.getCause() instanceof n87) {
                throw ((n87) e2.getCause());
            }
            throw new n87(e2.getMessage(), e2);
        } catch (roi e3) {
            throw new n87(e3.getMessage());
        } catch (RuntimeException e4) {
            if (e4.getCause() instanceof n87) {
                throw ((n87) e4.getCause());
            }
            throw e4;
        }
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
                return new uxc(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002\u0004", new Object[]{"layout_", lj7.class, "nextIndex_"});
            case 3:
                return new jj7();
            case 4:
                return new ij7(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                r4b r4bVar = PARSER;
                if (r4bVar != null) {
                    return r4bVar;
                }
                synchronized (jj7.class) {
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

    public final void m(lj7 lj7Var) {
        h67 h67VarC = this.layout_;
        if (!((z2) h67VarC).q) {
            int size = h67VarC.size();
            h67VarC = h67VarC.c(size == 0 ? 10 : size << 1);
            this.layout_ = h67VarC;
        }
        h67VarC.add(lj7Var);
    }

    public final void n() {
        this.layout_ = yfc.v;
    }

    public final h67 p() {
        return this.layout_;
    }

    public final int q() {
        return this.nextIndex_;
    }

    public final void s(int i) {
        this.nextIndex_ = i;
    }
}
