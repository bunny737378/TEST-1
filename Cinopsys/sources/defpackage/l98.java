package defpackage;

import android.content.Context;
import com.cinopsys.movieshows.data.worker.LocalBackupWorker;

/* JADX INFO: loaded from: classes.dex */
public final class l98 {
    public final Context a;
    public final n61 b;
    public final s98 c;

    public l98(Context context, n61 n61Var, s98 s98Var) {
        context.getClass();
        n61Var.getClass();
        s98Var.getClass();
        this.a = context;
        this.b = n61Var;
        this.c = s98Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0061, code lost:
    
        if (r6.c.d(r7, r0) == r5) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(android.net.Uri r7, defpackage.la3 r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof defpackage.h98
            if (r0 == 0) goto L13
            r0 = r8
            h98 r0 = (defpackage.h98) r0
            int r1 = r0.y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.y = r1
            goto L18
        L13:
            h98 r0 = new h98
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.w
            int r1 = r0.y
            r2 = 0
            r3 = 2
            r4 = 1
            jc3 r5 = defpackage.jc3.q
            if (r1 == 0) goto L37
            if (r1 == r4) goto L31
            if (r1 != r3) goto L2b
            defpackage.d26.N(r8)
            goto L64
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r6)
            return r2
        L31:
            android.net.Uri r7 = r0.v
            defpackage.d26.N(r8)
            goto L4c
        L37:
            defpackage.d26.N(r8)
            ef8 r8 = com.cinopsys.movieshows.data.worker.SyncWorker.i
            android.content.Context r8 = r6.a
            ba0 r8 = defpackage.uug.d(r8)
            r0.v = r7
            r0.y = r4
            java.lang.Object r8 = defpackage.bf3.v(r8, r0)
            if (r8 == r5) goto L63
        L4c:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L57
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            return r6
        L57:
            r0.v = r2
            r0.y = r3
            s98 r6 = r6.c
            java.lang.Object r6 = r6.d(r7, r0)
            if (r6 != r5) goto L64
        L63:
            return r5
        L64:
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l98.a(android.net.Uri, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(x05 x05Var, la3 la3Var) {
        i98 i98Var;
        if (la3Var instanceof i98) {
            i98Var = (i98) la3Var;
            int i = i98Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                i98Var.y = i - Integer.MIN_VALUE;
            } else {
                i98Var = new i98(this, la3Var);
            }
        } else {
            i98Var = new i98(this, la3Var);
        }
        Object objV = i98Var.w;
        int i2 = i98Var.y;
        if (i2 == 0) {
            d26.N(objV);
            nj njVar = this.b.h;
            i98Var.v = x05Var;
            i98Var.y = 1;
            objV = bf3.v(njVar, i98Var);
            jc3 jc3Var = jc3.q;
            if (objV == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x05Var = i98Var.v;
            d26.N(objV);
        }
        ef8 ef8Var = LocalBackupWorker.k;
        yg7.V(this.a, (i41) objV, x05Var);
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(boolean z, la3 la3Var) {
        j98 j98Var;
        if (la3Var instanceof j98) {
            j98Var = (j98) la3Var;
            int i = j98Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                j98Var.y = i - Integer.MIN_VALUE;
            } else {
                j98Var = new j98(this, la3Var);
            }
        } else {
            j98Var = new j98(this, la3Var);
        }
        Object obj = j98Var.w;
        int i2 = j98Var.y;
        woi woiVar = woi.a;
        Object obj2 = jc3.q;
        if (i2 == 0) {
            d26.N(obj);
            j98Var.v = z;
            j98Var.y = 1;
            if (this.b.n(z, j98Var) != obj2) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                d26.N(obj);
                return woiVar;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        z = j98Var.v;
        d26.N(obj);
        if (z) {
            j98Var.v = z;
            j98Var.y = 2;
            return b(x05.t, j98Var) == obj2 ? obj2 : woiVar;
        }
        ef8 ef8Var = LocalBackupWorker.k;
        yg7.B(this.a);
        return woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(i41 i41Var, la3 la3Var) {
        k98 k98Var;
        if (la3Var instanceof k98) {
            k98Var = (k98) la3Var;
            int i = k98Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                k98Var.x = i - Integer.MIN_VALUE;
            } else {
                k98Var = new k98(this, la3Var);
            }
        } else {
            k98Var = new k98(this, la3Var);
        }
        Object objV = k98Var.v;
        int i2 = k98Var.x;
        woi woiVar = woi.a;
        n61 n61Var = this.b;
        Object obj = jc3.q;
        if (i2 == 0) {
            d26.N(objV);
            k98Var.x = 1;
            if (n61Var.p(i41Var, k98Var) != obj) {
            }
            return obj;
        }
        if (i2 == 1) {
            d26.N(objV);
        } else {
            if (i2 != 2) {
                if (i2 == 3) {
                    d26.N(objV);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objV);
        }
        if (((Boolean) objV).booleanValue()) {
            k98Var.x = 3;
            if (b(x05.t, k98Var) == obj) {
                return obj;
            }
        }
        return woiVar;
        nj njVar = n61Var.g;
        k98Var.x = 2;
        objV = bf3.v(njVar, k98Var);
        if (objV != obj) {
            if (((Boolean) objV).booleanValue()) {
                k98Var.x = 3;
                if (b(x05.t, k98Var) == obj) {
                }
            }
            return woiVar;
        }
        return obj;
    }
}
