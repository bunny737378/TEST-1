package defpackage;

import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public final class o6b implements t43 {
    public final wd1 q;
    public final hi1 t;
    public final ReentrantLock u = new ReentrantLock();
    public final v4a v = new v4a();
    public final jy1 w = new jy1((byte) 21);
    public bjd x;
    public volatile boolean y;

    public o6b(wd1 wd1Var, hi1 hi1Var) {
        this.q = wd1Var;
        this.t = hi1Var;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0087  */
    /* JADX WARN: Code duplicated, block: B:45:0x0099  */
    /* JADX WARN: Code duplicated, block: B:47:0x009d  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ad A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(hp3 hp3Var, la3 la3Var) throws Throwable {
        n6b n6bVar;
        b46 b46Var;
        long j;
        if (la3Var instanceof n6b) {
            n6bVar = (n6b) la3Var;
            int i = n6bVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                n6bVar.y = i - Integer.MIN_VALUE;
            } else {
                n6bVar = new n6b(this, la3Var);
            }
        } else {
            n6bVar = new n6b(this, la3Var);
        }
        yb3 yb3Var = n6bVar.t;
        Object obj = n6bVar.w;
        int i2 = n6bVar.y;
        woi woiVar = woi.a;
        ja3 ja3Var = null;
        byte b = 1;
        ReentrantLock reentrantLock = this.u;
        if (i2 == 0) {
            d26.N(obj);
            mkb mkbVar = pkb.a;
            mkb mkbVar2 = mkb.q;
            Object obj2 = jc3.q;
            if (mkbVar == mkbVar2) {
                yb3Var.getClass();
                if (yb3Var.R(xe8.L) != xc4.b) {
                    b46Var = new b46(hp3Var, ja3Var, b);
                    n6bVar.y = 2;
                    if (qt.S(this.v, b46Var, n6bVar) != obj2) {
                        return woiVar;
                    }
                } else {
                    dc3 dc3Var = (dc3) yb3Var.R(dc3.u);
                    if (e77.i(dc3Var != null ? dc3Var.t : null, "RoomSupportSQLiteTransaction")) {
                        long jY0 = a7e.y0();
                        reentrantLock.lock();
                        try {
                            n6bVar.v = jY0;
                            n6bVar.y = 1;
                            if (hp3Var.j(n6bVar) != obj2) {
                                j = jY0;
                                if (j == a7e.y0()) {
                                    reentrantLock.unlock();
                                    return woiVar;
                                }
                            }
                        } catch (Throwable th) {
                            th = th;
                            j = jY0;
                            if (j == a7e.y0()) {
                                reentrantLock.unlock();
                                throw th;
                            }
                        }
                    } else {
                        b46Var = new b46(hp3Var, ja3Var, b);
                        n6bVar.y = 2;
                        if (qt.S(this.v, b46Var, n6bVar) != obj2) {
                            return woiVar;
                        }
                    }
                }
            } else {
                b46Var = new b46(hp3Var, ja3Var, b);
                n6bVar.y = 2;
                if (qt.S(this.v, b46Var, n6bVar) != obj2) {
                    return woiVar;
                }
            }
            return obj2;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                d26.N(obj);
                return woiVar;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        j = n6bVar.v;
        try {
            d26.N(obj);
            if (j == a7e.y0()) {
                reentrantLock.unlock();
                return woiVar;
            }
        } catch (Throwable th2) {
            th = th2;
            if (j == a7e.y0()) {
                reentrantLock.unlock();
                throw th;
            }
        }
        ds.r("Resumed on a different thread during connection pool initialization. This can occur when Room's SupportSQLite wrapper is used with a suspending driver. Please report this issue at https://issuetracker.google.com/issues/new?component=413107&template=1096568.");
        return null;
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws Exception {
        this.y = true;
        bjd bjdVar = this.x;
        if (bjdVar != null) {
            if (bjdVar != null) {
                bjdVar.close();
            } else {
                e77.X("connection");
                throw null;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.t43
    public final Object s(boolean z, ut5 ut5Var, la3 la3Var) {
        m6b m6bVar;
        Object obj;
        if (la3Var instanceof m6b) {
            m6bVar = (m6b) la3Var;
            int i = m6bVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                m6bVar.y = i - Integer.MIN_VALUE;
            } else {
                m6bVar = new m6b(this, la3Var);
            }
        } else {
            m6bVar = new m6b(this, la3Var);
        }
        Object obj2 = m6bVar.w;
        Object obj3 = jc3.q;
        int i2 = m6bVar.y;
        ja3 ja3Var = null;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    Object obj4 = (ut5) m6bVar.v;
                    d26.N(obj2);
                    obj = obj4;
                } else if (i2 != 3) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
            }
            d26.N(obj2);
            return obj2;
        }
        d26.N(obj2);
        if (this.y) {
            q7b.j0(21, "Connection pool is closed");
            throw null;
        }
        yb3 yb3Var = m6bVar.t;
        yb3Var.getClass();
        l6b l6bVar = (l6b) yb3Var.R(this.w);
        k6b k6bVar = l6bVar != null ? l6bVar.t : null;
        if (k6bVar != null) {
            m6bVar.y = 1;
            Object objP = ut5Var.p(k6bVar, m6bVar);
            if (objP != obj3) {
                return objP;
            }
        } else {
            obj = ut5Var;
            if (this.x == null) {
                hp3 hp3Var = new hp3(this, null);
                m6bVar.v = (ojg) ut5Var;
                m6bVar.y = 2;
                obj = ut5Var;
                if (c(hp3Var, m6bVar) != obj3) {
                }
            }
        }
        hi1 hi1Var = this.t;
        bjd bjdVar = this.x;
        if (bjdVar == null) {
            e77.X("connection");
            throw null;
        }
        k6b k6bVar2 = new k6b(hi1Var, bjdVar);
        l6b l6bVar2 = new l6b(this.w, k6bVar2);
        vt vtVar = new vt((byte) 16, ja3Var, obj, (Object) k6bVar2);
        m6bVar.v = null;
        m6bVar.y = 3;
        Object objT = i53.T(l6bVar2, vtVar, m6bVar);
        return objT == obj3 ? obj3 : objT;
    }
}
