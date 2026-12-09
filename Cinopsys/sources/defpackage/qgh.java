package defpackage;

import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class qgh {
    public final jhh a;
    public final h4d b;
    public final yia c;
    public final ate d;
    public final mv9 e;
    public final ob8 f;
    public final ef8 g;

    public qgh(jhh jhhVar, h4d h4dVar, yia yiaVar, ate ateVar, mv9 mv9Var, ob8 ob8Var) {
        jhhVar.getClass();
        h4dVar.getClass();
        yiaVar.getClass();
        ateVar.getClass();
        mv9Var.getClass();
        ob8Var.getClass();
        this.a = jhhVar;
        this.b = h4dVar;
        this.c = yiaVar;
        this.d = ateVar;
        this.e = mv9Var;
        this.f = ob8Var;
        this.g = new ef8("TmdbExtrasSweep");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object a(la3 la3Var) {
        jgh jghVar;
        long jA;
        long jA2;
        mv9 mv9Var;
        String str;
        String str2;
        if (la3Var instanceof jgh) {
            jghVar = (jgh) la3Var;
            int i = jghVar.B;
            if ((i & Integer.MIN_VALUE) != 0) {
                jghVar.B = i - Integer.MIN_VALUE;
            } else {
                jghVar = new jgh(this, la3Var);
            }
        } else {
            jghVar = new jgh(this, la3Var);
        }
        Object objM0 = jghVar.z;
        int i2 = jghVar.B;
        byte b = 0;
        h4d h4dVar = this.b;
        ja3 ja3Var = null;
        jc3 jc3Var = jc3.q;
        if (i2 != 0) {
            if (i2 == 1) {
                jA2 = jghVar.y;
                jA = jghVar.x;
                mv9Var = jghVar.w;
                str = jghVar.v;
                d26.N(objM0);
            } else {
                if (i2 != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                str2 = jghVar.v;
                d26.N(objM0);
            }
            List list = (List) objM0;
            list.size();
            return new z25(ql2.D1(list), new lgh(this, str2, ja3Var, b));
        }
        d26.N(objM0);
        String strH = this.a.h();
        jA = gu3.A() - h4dVar.c();
        jA2 = gu3.A() - h4dVar.b();
        jghVar.v = strH;
        mv9Var = this.e;
        jghVar.w = mv9Var;
        jghVar.x = jA;
        jghVar.y = jA2;
        jghVar.B = 1;
        Object objV = bf3.v(this.c.j, jghVar);
        if (objV != jc3Var) {
            str = strH;
            objM0 = objV;
        }
        return jc3Var;
        long j = jA2;
        long j2 = jA;
        boolean zBooleanValue = ((Boolean) objM0).booleanValue();
        long jA3 = gu3.A() - h4dVar.a();
        jghVar.v = str;
        jghVar.w = null;
        jghVar.B = 2;
        objM0 = leg.M0(jghVar, new zu9(zBooleanValue, jA3, j, j2, null, (byte) 0), mv9Var.a, true, false);
        if (objM0 != jc3Var) {
            str2 = str;
            List list2 = (List) objM0;
            list2.size();
            return new z25(ql2.D1(list2), new lgh(this, str2, ja3Var, b));
        }
        return jc3Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object b(la3 la3Var) {
        mgh mghVar;
        long jA;
        long jA2;
        ate ateVar;
        String str;
        String str2;
        if (la3Var instanceof mgh) {
            mghVar = (mgh) la3Var;
            int i = mghVar.B;
            if ((i & Integer.MIN_VALUE) != 0) {
                mghVar.B = i - Integer.MIN_VALUE;
            } else {
                mghVar = new mgh(this, la3Var);
            }
        } else {
            mghVar = new mgh(this, la3Var);
        }
        Object objM0 = mghVar.z;
        int i2 = mghVar.B;
        h4d h4dVar = this.b;
        ja3 ja3Var = null;
        byte b = 1;
        jc3 jc3Var = jc3.q;
        if (i2 != 0) {
            if (i2 == 1) {
                jA2 = mghVar.y;
                jA = mghVar.x;
                ateVar = mghVar.w;
                str = mghVar.v;
                d26.N(objM0);
            } else {
                if (i2 != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                str2 = mghVar.v;
                d26.N(objM0);
            }
            List list = (List) objM0;
            list.size();
            return new z25(ql2.D1(list), new lgh(this, str2, ja3Var, b));
        }
        d26.N(objM0);
        String strH = this.a.h();
        jA = gu3.A() - h4dVar.c();
        jA2 = gu3.A() - h4dVar.b();
        mghVar.v = strH;
        ateVar = this.d;
        mghVar.w = ateVar;
        mghVar.x = jA;
        mghVar.y = jA2;
        mghVar.B = 1;
        Object objV = bf3.v(this.c.j, mghVar);
        if (objV != jc3Var) {
            str = strH;
            objM0 = objV;
        }
        return jc3Var;
        long j = jA2;
        long j2 = jA;
        boolean zBooleanValue = ((Boolean) objM0).booleanValue();
        long jA3 = gu3.A() - h4dVar.a();
        mghVar.v = str;
        mghVar.w = null;
        mghVar.B = 2;
        objM0 = leg.M0(mghVar, new zu9(zBooleanValue, jA3, j, j2, null, (byte) 1), ateVar.a, true, false);
        if (objM0 != jc3Var) {
            str2 = str;
            List list2 = (List) objM0;
            list2.size();
            return new z25(ql2.D1(list2), new lgh(this, str2, ja3Var, b));
        }
        return jc3Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v9 */
    public final Object c(String str, gt5 gt5Var, la3 la3Var) {
        ngh nghVar;
        if (la3Var instanceof ngh) {
            nghVar = (ngh) la3Var;
            int i = nghVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                nghVar.y = i - Integer.MIN_VALUE;
            } else {
                nghVar = new ngh(this, la3Var);
            }
        } else {
            nghVar = new ngh(this, la3Var);
        }
        Object obj = nghVar.w;
        int i2 = nghVar.y;
        try {
            if (i2 == 0) {
                d26.N(obj);
                nghVar.v = str;
                nghVar.y = 1;
                Object objJ = gt5Var.j(nghVar);
                jc3 jc3Var = jc3.q;
                this = objJ;
                str = jc3Var;
                if (objJ == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                String str2 = nghVar.v;
                d26.N(obj);
                this = this;
                str = str2;
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            leg.X0(this.g.a, null, cg5.m(str, " failed: ", e2.getMessage()), false);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0082, code lost:
    
        if (r0 == r6) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(defpackage.ut5 r17, defpackage.la3 r18) {
        /*
            Method dump skipped, instruction units count: 215
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qgh.d(ut5, la3):java.lang.Object");
    }
}
