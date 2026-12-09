package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public final class k6e implements ay1, u0j {
    public static final /* synthetic */ long x = gf0.a.objectFieldOffset(k6e.class.getDeclaredField("state$volatile"));
    public static final /* synthetic */ int y = 0;
    public final yb3 q;
    public Object u;
    private volatile /* synthetic */ Object state$volatile = m6e.a;
    public ArrayList t = new ArrayList(2);
    public int v = -1;
    public Object w = m6e.d;

    public k6e(yb3 yb3Var) {
        this.q = yb3Var;
    }

    @Override // defpackage.ay1
    public final void a(Throwable th) {
        k6e k6eVar;
        while (true) {
            Unsafe unsafe = gf0.a;
            long j = x;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile == m6e.b) {
                return;
            }
            while (true) {
                Unsafe unsafe2 = gf0.a;
                k6eVar = this;
                if (unsafe2.compareAndSwapObject(k6eVar, x, objectVolatile, m6e.c)) {
                    ArrayList arrayList = k6eVar.t;
                    if (arrayList == null) {
                        return;
                    }
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((i6e) obj).a();
                    }
                    k6eVar.w = m6e.d;
                    k6eVar.t = null;
                    return;
                }
                if (unsafe2.getObjectVolatile(k6eVar, j) != objectVolatile) {
                    break;
                } else {
                    this = k6eVar;
                }
            }
            this = k6eVar;
        }
    }

    @Override // defpackage.u0j
    public final void b(r5e r5eVar, int i) {
        this.u = r5eVar;
        this.v = i;
    }

    public final Object c(la3 la3Var) {
        Unsafe unsafe = gf0.a;
        long j = x;
        Object objectVolatile = unsafe.getObjectVolatile(this, j);
        objectVolatile.getClass();
        i6e i6eVar = (i6e) objectVolatile;
        Object obj = i6eVar.d;
        Object obj2 = this.w;
        ArrayList arrayList = this.t;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj3 = arrayList.get(i);
                i++;
                i6e i6eVar2 = (i6e) obj3;
                if (i6eVar2 != i6eVar) {
                    i6eVar2.a();
                }
            }
            gf0.a.putObjectVolatile(this, j, m6e.b);
            this.w = m6e.d;
            this.t = null;
        }
        Object objG = i6eVar.c.g(i6eVar.a, obj, obj2);
        qt5 qt5Var = i6eVar.e;
        return obj == m6e.e ? ((gt5) qt5Var).j(la3Var) : ((ut5) qt5Var).p(objG, la3Var);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public final Object d(la3 la3Var) {
        j6e j6eVar;
        Object obj;
        fy1 fy1Var;
        Unsafe unsafe;
        if (la3Var instanceof j6e) {
            j6eVar = (j6e) la3Var;
            int i = j6eVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                j6eVar.x = i - Integer.MIN_VALUE;
            } else {
                j6eVar = new j6e(this, la3Var);
            }
        } else {
            j6eVar = new j6e(this, la3Var);
        }
        j6e j6eVar2 = j6eVar;
        Object obj2 = j6eVar2.v;
        int i2 = j6eVar2.x;
        Object obj3 = jc3.q;
        if (i2 == 0) {
            d26.N(obj2);
            j6eVar2.x = 1;
            fy1 fy1Var2 = new fy1(1, ayc.J(j6eVar2));
            fy1Var2.w();
            loop0: while (true) {
                Unsafe unsafe2 = gf0.a;
                long j = x;
                Object objectVolatile = unsafe2.getObjectVolatile(this, j);
                obj = woi.a;
                fy1 fy1Var3 = fy1Var2;
                mu5 mu5Var = m6e.a;
                if (objectVolatile == mu5Var) {
                    fy1 fy1Var4 = fy1Var3;
                    while (true) {
                        Unsafe unsafe3 = gf0.a;
                        fy1Var = fy1Var4;
                        if (!unsafe3.compareAndSwapObject(this, x, objectVolatile, fy1Var4)) {
                            if (unsafe3.getObjectVolatile(this, j) != objectVolatile) {
                                break;
                            }
                            fy1Var4 = fy1Var;
                        } else {
                            fy1Var.z(this);
                            break loop0;
                        }
                    }
                    fy1Var2 = fy1Var;
                } else {
                    fy1Var = fy1Var3;
                    if (!(objectVolatile instanceof List)) {
                        if (!(objectVolatile instanceof i6e)) {
                            qp3.i("unexpected state: ", objectVolatile);
                            return null;
                        }
                        i6e i6eVar = (i6e) objectVolatile;
                        Object obj4 = this.w;
                        vt5 vt5Var = i6eVar.f;
                        fy1Var.u(obj, vt5Var != null ? (vt5) vt5Var.g(this, i6eVar.d, obj4) : null);
                        break;
                    }
                    do {
                        unsafe = gf0.a;
                        if (unsafe.compareAndSwapObject(this, x, objectVolatile, mu5Var)) {
                            Iterator it = ((Iterable) objectVolatile).iterator();
                            while (it.hasNext()) {
                                i6e i6eVarE = e(it.next());
                                i6eVarE.getClass();
                                i6eVarE.g = null;
                                i6eVarE.h = -1;
                                g(i6eVarE, true);
                            }
                            break;
                        }
                    } while (unsafe.getObjectVolatile(this, j) == objectVolatile);
                    fy1Var2 = fy1Var;
                }
            }
            Object objT = fy1Var.t();
            if (objT == obj3) {
                obj = objT;
            }
            if (obj != obj3) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                d26.N(obj2);
                return obj2;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(obj2);
        j6eVar2.x = 2;
        Object objC = c(j6eVar2);
        return objC == obj3 ? obj3 : objC;
    }

    public final i6e e(Object obj) {
        Object obj2;
        ArrayList arrayList = this.t;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        do {
            if (i >= size) {
                obj2 = null;
                break;
            }
            obj2 = arrayList.get(i);
            i++;
        } while (((i6e) obj2).a != obj);
        i6e i6eVar = (i6e) obj2;
        if (i6eVar != null) {
            return i6eVar;
        }
        w46.i(obj, " is not found", "Clause with object ");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f(gy0 gy0Var, ut5 ut5Var) {
        g(new i6e(this, (rp1) gy0Var.t, (vt5) gy0Var.u, (vt5) gy0Var.v, null, (ojg) ut5Var, (gv0) gy0Var.w), false);
    }

    public final void g(i6e i6eVar, boolean z) {
        Object obj = i6eVar.a;
        Unsafe unsafe = gf0.a;
        long j = x;
        if (unsafe.getObjectVolatile(this, j) instanceof i6e) {
            return;
        }
        if (!z) {
            ArrayList arrayList = this.t;
            arrayList.getClass();
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    if (((i6e) obj2).a == obj) {
                        w46.h(bjb.o("Cannot use select clauses on the same object: ", obj));
                        return;
                    }
                }
            }
        }
        i6eVar.b.g(obj, this, i6eVar.d);
        if (this.w != m6e.d) {
            gf0.a.putObjectVolatile(this, j, i6eVar);
            return;
        }
        if (!z) {
            ArrayList arrayList2 = this.t;
            arrayList2.getClass();
            arrayList2.add(i6eVar);
        }
        i6eVar.g = this.u;
        i6eVar.h = this.v;
        this.u = null;
        this.v = -1;
    }

    public final int h(Object obj, Object obj2) {
        k6e k6eVar;
        Unsafe unsafe;
        Unsafe unsafe2;
        while (true) {
            Unsafe unsafe3 = gf0.a;
            long j = x;
            Object objectVolatile = unsafe3.getObjectVolatile(this, j);
            if (objectVolatile instanceof ey1) {
                i6e i6eVarE = this.e(obj);
                if (i6eVarE != null) {
                    vt5 vt5Var = i6eVarE.f;
                    vt5 vt5Var2 = vt5Var != null ? (vt5) vt5Var.g(this, i6eVarE.d, obj2) : null;
                    while (true) {
                        Unsafe unsafe4 = gf0.a;
                        k6eVar = this;
                        if (!unsafe4.compareAndSwapObject(k6eVar, x, objectVolatile, i6eVarE)) {
                            if (unsafe4.getObjectVolatile(k6eVar, j) != objectVolatile) {
                                break;
                            }
                            this = k6eVar;
                        } else {
                            ey1 ey1Var = (ey1) objectVolatile;
                            k6eVar.w = obj2;
                            mu5 mu5VarH = ey1Var.h(woi.a, vt5Var2);
                            if (mu5VarH == null) {
                                k6eVar.w = m6e.d;
                                return 2;
                            }
                            ey1Var.D(mu5VarH);
                            return 0;
                        }
                    }
                } else {
                    continue;
                }
            } else {
                k6eVar = this;
                if (e77.i(objectVolatile, m6e.b) || (objectVolatile instanceof i6e)) {
                    return 3;
                }
                if (e77.i(objectVolatile, m6e.c)) {
                    return 2;
                }
                if (e77.i(objectVolatile, m6e.a)) {
                    List listN = bn1.N(obj);
                    do {
                        unsafe2 = gf0.a;
                        if (unsafe2.compareAndSwapObject(k6eVar, x, objectVolatile, listN)) {
                            return 1;
                        }
                    } while (unsafe2.getObjectVolatile(k6eVar, j) == objectVolatile);
                } else {
                    if (!(objectVolatile instanceof List)) {
                        qp3.i("Unexpected state: ", objectVolatile);
                        return 0;
                    }
                    ArrayList arrayListG1 = ql2.g1((Collection) objectVolatile, obj);
                    do {
                        unsafe = gf0.a;
                        if (unsafe.compareAndSwapObject(k6eVar, x, objectVolatile, arrayListG1)) {
                            return 1;
                        }
                    } while (unsafe.getObjectVolatile(k6eVar, j) == objectVolatile);
                }
            }
            this = k6eVar;
        }
    }
}
