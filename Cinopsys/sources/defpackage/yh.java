package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class yh extends fu5 implements et5 {
    public final /* synthetic */ byte z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yh() {
        super(0, ai2.A, fg3.class, "isBlockingThread", "isBlockingThread()Z", 0);
        this.z = (byte) 15;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0184 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:101:0x0186 A[LOOP:4: B:91:0x0158->B:101:0x0186, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:203:0x0189 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:220:0x0189 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x00cf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x00d1 A[LOOP:0: B:44:0x009c->B:54:0x00d1, LOOP_END] */
    @Override // defpackage.et5
    public final Object b() {
        Object value;
        Object value2;
        Object value3;
        uj4 uj4Var;
        Object value4;
        aca acaVar;
        ja3 ja3Var = null;
        int i = 0;
        switch (this.z) {
            case 0:
                li liVar = (li) this.t;
                LinkedHashMap linkedHashMap = liVar.j;
                n5g n5gVar = liVar.h;
                za8 za8Var = liVar.k;
                uoe uoeVar = liVar.l;
                if ((za8Var != null || uoeVar != null) && !((ei) n5gVar.getValue()).i && !linkedHashMap.isEmpty()) {
                    Collection collectionValues = linkedHashMap.values();
                    collectionValues.getClass();
                    List listY1 = ql2.y1(collectionValues);
                    do {
                        value = n5gVar.getValue();
                    } while (!n5gVar.i(value, ei.a((ei) value, null, null, null, null, false, null, null, true, false, 1279)));
                    i53.A(e9e.r(liVar), null, null, new ii(uoeVar, liVar, listY1, za8Var, null, (byte) 0), 3);
                }
                return woi.a;
            case 1:
                li liVar2 = (li) this.t;
                LinkedHashMap linkedHashMap2 = liVar2.j;
                ei eiVar = (ei) liVar2.h.getValue();
                ArrayList arrayListC = eiVar.c();
                if (!arrayListC.isEmpty()) {
                    if (eiVar.b()) {
                        int size = arrayListC.size();
                        while (i < size) {
                            Object obj = arrayListC.get(i);
                            i++;
                            linkedHashMap2.remove(wj7.H((pz7) obj));
                        }
                    } else {
                        int size2 = arrayListC.size();
                        while (i < size2) {
                            Object obj2 = arrayListC.get(i);
                            i++;
                            pz7 pz7Var = (pz7) obj2;
                            String strH = wj7.H(pz7Var);
                            if (linkedHashMap2.get(strH) == null) {
                                linkedHashMap2.put(strH, pz7Var);
                            }
                        }
                    }
                    liVar2.h();
                }
                return woi.a;
            case 2:
                li liVar3 = (li) this.t;
                n5g n5gVar2 = liVar3.h;
                String str = ((ei) n5gVar2.getValue()).d;
                do {
                    value2 = n5gVar2.getValue();
                } while (!n5gVar2.i(value2, ei.a((ei) value2, null, null, null, null, false, null, null, false, false, 1999)));
                liVar3.f(str);
                return woi.a;
            case 3:
                ((Runnable) this.t).run();
                return woi.a;
            case 4:
                ((zm1) this.t).a();
                return woi.a;
            case 5:
                ((zm1) this.t).a();
                return woi.a;
            case 6:
                ((tme) this.t).g();
                return woi.a;
            case 7:
                ((tme) this.t).e();
                return woi.a;
            case 8:
                ((tme) this.t).e();
                return woi.a;
            case 9:
                ((nb1) this.t).a();
                return woi.a;
            case 10:
                ((nb1) this.t).a();
                return woi.a;
            case 11:
                ((nb1) this.t).b();
                return woi.a;
            case 12:
                ((wd3) this.t).e();
                return woi.a;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                ((wd3) this.t).e();
                return woi.a;
            case 14:
                wd3 wd3Var = (wd3) this.t;
                wd3Var.h(xcg.y1(((rd3) wd3Var.d.getValue()).a).toString());
                return woi.a;
            case 15:
                ((fg3) this.t).getClass();
                String name = Thread.currentThread().getName();
                name.getClass();
                return Boolean.valueOf(xcg.K0(name, "Firebase Blocking Thread #", false));
            case 16:
                return ((qzg) this.t).i0();
            case 17:
                ((b41) this.t).g();
                return woi.a;
            case 18:
                ((b41) this.t).e();
                return woi.a;
            case 19:
                b41 b41Var = (b41) this.t;
                n5g n5gVar3 = b41Var.c;
                String str2 = ((uj4) n5gVar3.getValue()).c;
                if (str2 != null) {
                    boolean zU = ((c46) b41Var.b).u(str2, ((uj4) n5gVar3.getValue()).d);
                    do {
                        value3 = n5gVar3.getValue();
                        uj4Var = (uj4) value3;
                    } while (!n5gVar3.i(value3, uj4.a(uj4Var, null, null, null, false, null, zU, false, zU ? uj4Var.h : tj4.x, 83)));
                }
                return woi.a;
            case 20:
                ((b41) this.t).e();
                return woi.a;
            case 21:
                ((b41) this.t).e();
                return woi.a;
            case 22:
                b41 b41Var2 = (b41) this.t;
                n5g n5gVar4 = b41Var2.c;
                String str3 = ((uj4) n5gVar4.getValue()).e;
                if (str3 != null) {
                    do {
                        value4 = n5gVar4.getValue();
                    } while (!n5gVar4.i(value4, uj4.a((uj4) value4, null, null, null, false, null, false, false, null, 239)));
                    i53.A(e9e.r(b41Var2), null, null, new cr((byte) 4, ja3Var, b41Var2, str3), 3);
                }
                return woi.a;
            case 23:
                ((b41) this.t).e();
                return woi.a;
            case 24:
                gk5 gk5Var = gk5.u;
                qj5 qj5Var = (qj5) this.t;
                z3a z3aVar = qj5Var.c;
                z3a z3aVar2 = qj5Var.d;
                uj5 uj5Var = qj5Var.a;
                lk5 lk5VarG = uj5Var.g();
                if (lk5VarG == null) {
                    Object[] objArr = z3aVar2.b;
                    long[] jArr = z3aVar2.a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i2 = 0;
                        while (true) {
                            long j = jArr[i2];
                            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i3 = 8 - ((~(i2 - length)) >>> 31);
                                for (int i4 = 0; i4 < i3; i4++) {
                                    if ((j & 255) < 128) {
                                        ((gj5) objArr[(i2 << 3) + i4]).T(gk5Var);
                                    }
                                    j >>= 8;
                                }
                                if (i3 == 8) {
                                    if (i2 != length) {
                                        i2++;
                                    }
                                }
                            } else if (i2 != length) {
                                i2++;
                            }
                        }
                    }
                } else if (lk5VarG.F) {
                    if (z3aVar.c(lk5VarG)) {
                        lk5VarG.z1();
                    }
                    gk5 gk5VarY1 = lk5VarG.y1();
                    if (!lk5VarG.q.F) {
                        j17.c("visitAncestors called on an unattached node");
                    }
                    rr9 rr9Var = lk5VarG.q;
                    ci7 ci7VarS = rn3.S(lk5VarG);
                    int i5 = 0;
                    while (ci7VarS != null) {
                        if ((((rr9) ci7VarS.Y.g).v & 5120) != 0) {
                            while (rr9Var != null) {
                                int i6 = rr9Var.u;
                                if ((i6 & 5120) != 0) {
                                    if ((i6 & 1024) != 0) {
                                        i5++;
                                    }
                                    if ((rr9Var instanceof gj5) && z3aVar2.c(rr9Var)) {
                                        if (i5 <= 1) {
                                            ((gj5) rr9Var).T(gk5VarY1);
                                        } else {
                                            ((gj5) rr9Var).T(gk5.t);
                                        }
                                        z3aVar2.l(rr9Var);
                                    }
                                }
                                rr9Var = rr9Var.w;
                            }
                        }
                        ci7VarS = ci7VarS.v();
                        rr9Var = (ci7VarS == null || (acaVar = ci7VarS.Y) == null) ? null : (oxg) acaVar.f;
                    }
                    Object[] objArr2 = z3aVar2.b;
                    long[] jArr2 = z3aVar2.a;
                    int length2 = jArr2.length - 2;
                    if (length2 >= 0) {
                        int i7 = 0;
                        while (true) {
                            long j2 = jArr2[i7];
                            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i8 = 8 - ((~(i7 - length2)) >>> 31);
                                for (int i9 = 0; i9 < i8; i9++) {
                                    if ((j2 & 255) < 128) {
                                        ((gj5) objArr2[(i7 << 3) + i9]).T(gk5Var);
                                    }
                                    j2 >>= 8;
                                }
                                if (i8 == 8) {
                                    if (i7 != length2) {
                                        i7++;
                                    }
                                }
                            } else if (i7 != length2) {
                                i7++;
                            }
                        }
                    }
                }
                if (uj5Var.g() == null || uj5Var.d.y1() == gk5Var) {
                    uj5Var.d();
                }
                z3aVar.b();
                z3aVar2.b();
                qj5Var.e = false;
                return woi.a;
            case 25:
                ((cx5) this.t).f();
                return woi.a;
            case 26:
                ((cx5) this.t).h();
                return woi.a;
            case 27:
                ((cx5) this.t).h();
                return woi.a;
            case 28:
                x87 x87Var = (x87) this.t;
                synchronized (x87Var.f) {
                    yka ykaVar = x87Var.b.g;
                    ReentrantLock reentrantLock = ykaVar.a;
                    reentrantLock.lock();
                    try {
                        boolean[] zArr = ykaVar.c;
                        Arrays.fill(zArr, 0, zArr.length, false);
                        ykaVar.d = true;
                        reentrantLock.unlock();
                    } catch (Throwable th) {
                        reentrantLock.unlock();
                        throw th;
                    }
                }
                return woi.a;
            default:
                bu7 bu7Var = (bu7) this.t;
                xt7 xt7Var = (xt7) bu7Var.e.getValue();
                if (!xt7Var.b && !xt7Var.c && xt7Var.d && !xt7Var.f && !xt7Var.e && !xt7Var.g) {
                    bu7Var.e(false);
                }
                return woi.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yh(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.z = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yh(qj5 qj5Var) {
        super(0, qj5Var, qj5.class, "invalidateNodes", "invalidateNodes()V", 0);
        this.z = (byte) 24;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yh(x87 x87Var) {
        super(0, x87Var, x87.class, "onAutoCloseCallback", "onAutoCloseCallback()V", 0);
        this.z = (byte) 28;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yh(Runnable runnable) {
        super(0, runnable, Runnable.class, "run", "run()V", 0);
        this.z = (byte) 3;
    }
}
