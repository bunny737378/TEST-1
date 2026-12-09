package defpackage;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public final class ygg extends chg {
    public final /* synthetic */ byte w = 1;
    public final Object x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ygg(rr5 rr5Var, String str) {
        super(rr5Var, str, (byte) 0);
        str.getClass();
        this.x = rr5Var.l(str);
    }

    @Override // defpackage.jjd
    public final void A(int i, String str) {
        byte b = this.w;
        Object obj = this.x;
        switch (b) {
            case 0:
                str.getClass();
                ((zgg) obj).A(i, str);
                return;
            case 1:
                str.getClass();
                c();
                ((yr5) obj).o(i, str);
                return;
            default:
                str.getClass();
                c();
                q7b.j0(25, "column index out of range");
                throw null;
        }
    }

    @Override // defpackage.jjd
    public final boolean C() {
        switch (this.w) {
            case 0:
                return ((zgg) this.x).C();
            default:
                return super.C();
        }
    }

    @Override // defpackage.jjd
    public final String L(int i) {
        switch (this.w) {
            case 0:
                return ((zgg) this.x).L(i);
            case 1:
                c();
                q7b.j0(21, "no row");
                throw null;
            default:
                c();
                q7b.j0(21, "no row");
                throw null;
        }
    }

    @Override // defpackage.jjd
    public final boolean Z() throws IllegalAccessException, InvocationTargetException {
        byte b = this.w;
        rr5 rr5Var = this.t;
        Object obj = this.x;
        switch (b) {
            case 0:
                zgg zggVar = (zgg) obj;
                boolean Z = zggVar.Z();
                if (zggVar.L(0).equalsIgnoreCase("wal")) {
                    rr5Var.q.enableWriteAheadLogging();
                } else {
                    rr5Var.q.disableWriteAheadLogging();
                }
                return Z;
            case 1:
                c();
                ((yr5) obj).c();
                return false;
            default:
                int iOrdinal = ((xgg) obj).ordinal();
                if (iOrdinal == 0) {
                    rr5Var.w();
                    rr5Var.m();
                } else if (iOrdinal == 1) {
                    rr5Var.m();
                } else if (iOrdinal == 2) {
                    rr5Var.c();
                } else if (iOrdinal == 3) {
                    rr5Var.g();
                } else if (iOrdinal == 4) {
                    rr5Var.i();
                } else {
                    qp3.c();
                }
                return false;
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws IOException {
        byte b = this.w;
        Object obj = this.x;
        switch (b) {
            case 0:
                ((zgg) obj).close();
                break;
            case 1:
                ((yr5) obj).close();
                this.v = true;
                break;
            default:
                this.v = true;
                break;
        }
    }

    @Override // defpackage.jjd
    public final void e(int i, long j) {
        byte b = this.w;
        Object obj = this.x;
        switch (b) {
            case 0:
                ((zgg) obj).e(i, j);
                return;
            case 1:
                c();
                ((yr5) obj).e(i, j);
                return;
            default:
                c();
                q7b.j0(25, "column index out of range");
                throw null;
        }
    }

    @Override // defpackage.jjd
    public final void f(int i, byte[] bArr) {
        byte b = this.w;
        Object obj = this.x;
        switch (b) {
            case 0:
                ((zgg) obj).f(i, bArr);
                return;
            case 1:
                c();
                ((yr5) obj).f(i, bArr);
                return;
            default:
                c();
                q7b.j0(25, "column index out of range");
                throw null;
        }
    }

    @Override // defpackage.jjd
    public final byte[] getBlob(int i) {
        switch (this.w) {
            case 0:
                return ((zgg) this.x).getBlob(i);
            case 1:
                c();
                q7b.j0(21, "no row");
                throw null;
            default:
                c();
                q7b.j0(21, "no row");
                throw null;
        }
    }

    @Override // defpackage.jjd
    public final int getColumnCount() {
        switch (this.w) {
            case 0:
                return ((zgg) this.x).getColumnCount();
            case 1:
                c();
                return 0;
            default:
                c();
                return 0;
        }
    }

    @Override // defpackage.jjd
    public final String getColumnName(int i) {
        switch (this.w) {
            case 0:
                return ((zgg) this.x).getColumnName(i);
            case 1:
                c();
                q7b.j0(21, "no row");
                throw null;
            default:
                c();
                q7b.j0(21, "no row");
                throw null;
        }
    }

    @Override // defpackage.jjd
    public final double getDouble(int i) {
        switch (this.w) {
            case 0:
                return ((zgg) this.x).getDouble(i);
            case 1:
                c();
                q7b.j0(21, "no row");
                throw null;
            default:
                c();
                q7b.j0(21, "no row");
                throw null;
        }
    }

    @Override // defpackage.jjd
    public final long getLong(int i) {
        switch (this.w) {
            case 0:
                return ((zgg) this.x).getLong(i);
            case 1:
                c();
                q7b.j0(21, "no row");
                throw null;
            default:
                c();
                q7b.j0(21, "no row");
                throw null;
        }
    }

    @Override // defpackage.jjd
    public final void h(double d, int i) {
        byte b = this.w;
        Object obj = this.x;
        switch (b) {
            case 0:
                ((zgg) obj).h(d, i);
                return;
            case 1:
                c();
                ((yr5) obj).h(d, i);
                return;
            default:
                c();
                q7b.j0(25, "column index out of range");
                throw null;
        }
    }

    @Override // defpackage.jjd
    public final boolean isNull(int i) {
        switch (this.w) {
            case 0:
                return ((zgg) this.x).isNull(i);
            case 1:
                c();
                q7b.j0(21, "no row");
                throw null;
            default:
                c();
                q7b.j0(21, "no row");
                throw null;
        }
    }

    @Override // defpackage.jjd
    public final void j(int i) {
        byte b = this.w;
        Object obj = this.x;
        switch (b) {
            case 0:
                ((zgg) obj).j(i);
                return;
            case 1:
                c();
                ((yr5) obj).j(i);
                return;
            default:
                c();
                q7b.j0(25, "column index out of range");
                throw null;
        }
    }

    @Override // defpackage.chg, defpackage.jjd
    public final void k() {
        byte b = this.w;
        Object obj = this.x;
        switch (b) {
            case 0:
                ((zgg) obj).k();
                break;
            case 1:
                c();
                ((yr5) obj).k();
                break;
            default:
                super.k();
                break;
        }
    }

    @Override // defpackage.chg, defpackage.jjd
    public final void reset() {
        switch (this.w) {
            case 0:
                ((zgg) this.x).reset();
                break;
            default:
                super.reset();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ygg(rr5 rr5Var, String str, xgg xggVar) {
        super(rr5Var, str, (byte) 0);
        str.getClass();
        this.x = xggVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ygg(rr5 rr5Var, String str, zgg zggVar) {
        super(rr5Var, str, (byte) 0);
        str.getClass();
        this.x = zggVar;
    }
}
