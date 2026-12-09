package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class q0b {
    public final utg a;
    public final w1j b;
    public final rza c;
    public final wv0 d;
    public final zsg e;

    public q0b(utg utgVar, w1j w1jVar, rza rzaVar, wv0 wv0Var, zsg zsgVar) {
        utgVar.getClass();
        w1jVar.getClass();
        rzaVar.getClass();
        wv0Var.getClass();
        zsgVar.getClass();
        this.a = utgVar;
        this.b = w1jVar;
        this.c = rzaVar;
        this.d = wv0Var;
        this.e = zsgVar;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:42:0x011e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x011f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object a(la3 la3Var, String str, boolean z) {
        uza uzaVar;
        long jA;
        boolean z2;
        String str2;
        boolean z3;
        tza tzaVar;
        long j;
        String str3;
        boolean z4;
        tza tzaVar2;
        long j2;
        String str4;
        Object objM0;
        Object objM1;
        if (la3Var instanceof uza) {
            uzaVar = (uza) la3Var;
            int i = uzaVar.B;
            if ((i & Integer.MIN_VALUE) != 0) {
                uzaVar.B = i - Integer.MIN_VALUE;
            } else {
                uzaVar = new uza(this, la3Var);
            }
        } else {
            uzaVar = new uza(this, la3Var);
        }
        Object obj = uzaVar.z;
        int i2 = uzaVar.B;
        w1j w1jVar = this.b;
        Object obj2 = jc3.q;
        if (i2 == 0) {
            d26.N(obj);
            jA = gu3.A() - 172800000;
            uzaVar.v = str;
            z2 = z;
            uzaVar.x = z2;
            uzaVar.y = jA;
            uzaVar.B = 1;
            Object objS = s(uzaVar);
            if (objS != obj2) {
                str2 = str;
                obj = objS;
            }
            return obj2;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                j2 = uzaVar.y;
                z4 = uzaVar.x;
                tzaVar2 = uzaVar.w;
                String str5 = uzaVar.v;
                d26.N(obj);
                str4 = str5;
                if (((Number) obj).intValue() <= 0) {
                    long jB = tzaVar2.b();
                    long jA2 = tzaVar2.a();
                    uzaVar.v = null;
                    uzaVar.w = null;
                    uzaVar.x = z4;
                    uzaVar.y = j2;
                    uzaVar.B = 3;
                    objM0 = leg.M0(uzaVar, new u1j(str4, j2, jB, jA2, null, (byte) 0), w1jVar.a, true, false);
                    if (objM0 != obj2) {
                        return objM0;
                    }
                    return obj2;
                }
                return Boolean.TRUE;
            }
            if (i2 != 3) {
                if (i2 == 4) {
                    j = uzaVar.y;
                    z3 = uzaVar.x;
                    tzaVar = uzaVar.w;
                    String str6 = uzaVar.v;
                    d26.N(obj);
                    str3 = str6;
                    if (((Number) obj).intValue() <= 0) {
                        long jB2 = tzaVar.b();
                        long jA3 = tzaVar.a();
                        uzaVar.v = null;
                        uzaVar.w = null;
                        uzaVar.x = z3;
                        uzaVar.y = j;
                        uzaVar.B = 5;
                        objM1 = leg.M0(uzaVar, new u1j(str3, j, jB2, jA3, null, (byte) 1), w1jVar.a, true, false);
                        if (objM1 != obj2) {
                            return obj2;
                        }
                        return objM1;
                    }
                    return Boolean.TRUE;
                }
                if (i2 != 5) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
            }
            d26.N(obj);
            return obj;
        }
        jA = uzaVar.y;
        z2 = uzaVar.x;
        str2 = uzaVar.v;
        d26.N(obj);
        tza tzaVar3 = (tza) obj;
        utg utgVar = this.a;
        if (z2) {
            wh9 wh9Var = wh9.t;
            uzaVar.v = str2;
            uzaVar.w = tzaVar3;
            uzaVar.x = z2;
            uzaVar.y = jA;
            uzaVar.B = 2;
            Object objB = utgVar.b(rmg.u, wh9Var, str2, uzaVar);
            if (objB != obj2) {
                obj = objB;
                z4 = z2;
                tzaVar2 = tzaVar3;
                j2 = jA;
                str4 = str2;
                if (((Number) obj).intValue() <= 0) {
                    long jB3 = tzaVar2.b();
                    long jA4 = tzaVar2.a();
                    uzaVar.v = null;
                    uzaVar.w = null;
                    uzaVar.x = z4;
                    uzaVar.y = j2;
                    uzaVar.B = 3;
                    objM0 = leg.M0(uzaVar, new u1j(str4, j2, jB3, jA4, null, (byte) 0), w1jVar.a, true, false);
                    if (objM0 != obj2) {
                        return objM0;
                    }
                }
                return Boolean.TRUE;
            }
        } else {
            uzaVar.v = str2;
            uzaVar.w = tzaVar3;
            uzaVar.x = z2;
            uzaVar.y = jA;
            uzaVar.B = 4;
            Object objM2 = leg.M0(uzaVar, new jtg(utgVar, str2, null), utgVar.a, true, false);
            if (objM2 != obj2) {
                obj = objM2;
                z3 = z2;
                tzaVar = tzaVar3;
                j = jA;
                str3 = str2;
                if (((Number) obj).intValue() <= 0) {
                    long jB4 = tzaVar.b();
                    long jA5 = tzaVar.a();
                    uzaVar.v = null;
                    uzaVar.w = null;
                    uzaVar.x = z3;
                    uzaVar.y = j;
                    uzaVar.B = 5;
                    objM1 = leg.M0(uzaVar, new u1j(str3, j, jB4, jA5, null, (byte) 1), w1jVar.a, true, false);
                    if (objM1 != obj2) {
                        return objM1;
                    }
                }
                return Boolean.TRUE;
            }
        }
        return obj2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(wh9 wh9Var, la3 la3Var) {
        vza vzaVar;
        if (la3Var instanceof vza) {
            vzaVar = (vza) la3Var;
            int i = vzaVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                vzaVar.x = i - Integer.MIN_VALUE;
            } else {
                vzaVar = new vza(this, la3Var);
            }
        } else {
            vzaVar = new vza(this, la3Var);
        }
        Object objO = vzaVar.v;
        int i2 = vzaVar.x;
        if (i2 == 0) {
            d26.N(objO);
            vzaVar.x = 1;
            objO = this.a.o(rmg.T, wh9Var, vzaVar);
            jc3 jc3Var = jc3.q;
            if (objO == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objO);
        }
        return ql2.D1((Iterable) objO);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(la3 la3Var) {
        wza wzaVar;
        if (la3Var instanceof wza) {
            wzaVar = (wza) la3Var;
            int i = wzaVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                wzaVar.x = i - Integer.MIN_VALUE;
            } else {
                wzaVar = new wza(this, la3Var);
            }
        } else {
            wzaVar = new wza(this, la3Var);
        }
        Object objQ = wzaVar.v;
        int i2 = wzaVar.x;
        if (i2 == 0) {
            d26.N(objQ);
            vh9 vh9Var = wh9.Companion;
            wzaVar.x = 1;
            objQ = this.a.q(rmg.y, wzaVar);
            jc3 jc3Var = jc3.q;
            if (objQ == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objQ);
        }
        return ql2.D1((Iterable) objQ);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(wh9 wh9Var, la3 la3Var) {
        xza xzaVar;
        if (la3Var instanceof xza) {
            xzaVar = (xza) la3Var;
            int i = xzaVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                xzaVar.x = i - Integer.MIN_VALUE;
            } else {
                xzaVar = new xza(this, la3Var);
            }
        } else {
            xzaVar = new xza(this, la3Var);
        }
        Object objO = xzaVar.v;
        int i2 = xzaVar.x;
        if (i2 == 0) {
            d26.N(objO);
            xzaVar.x = 1;
            objO = this.a.o(rmg.V, wh9Var, xzaVar);
            jc3 jc3Var = jc3.q;
            if (objO == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objO);
        }
        return ql2.D1((Iterable) objO);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(de6 de6Var, wh9 wh9Var, la3 la3Var) {
        yza yzaVar;
        if (la3Var instanceof yza) {
            yzaVar = (yza) la3Var;
            int i = yzaVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                yzaVar.x = i - Integer.MIN_VALUE;
            } else {
                yzaVar = new yza(this, la3Var);
            }
        } else {
            yzaVar = new yza(this, la3Var);
        }
        Object objM0 = yzaVar.v;
        int i2 = yzaVar.x;
        if (i2 == 0) {
            d26.N(objM0);
            String strName = de6Var.name();
            yzaVar.x = 1;
            utg utgVar = this.a;
            objM0 = leg.M0(yzaVar, new ktg(utgVar, wh9Var, strName, null, (byte) 1), utgVar.a, true, false);
            jc3 jc3Var = jc3.q;
            if (objM0 == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objM0);
        }
        return ql2.D1((Iterable) objM0);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(la3 la3Var) {
        zza zzaVar;
        if (la3Var instanceof zza) {
            zzaVar = (zza) la3Var;
            int i = zzaVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzaVar.x = i - Integer.MIN_VALUE;
            } else {
                zzaVar = new zza(this, la3Var);
            }
        } else {
            zzaVar = new zza(this, la3Var);
        }
        Object objT = zzaVar.v;
        int i2 = zzaVar.x;
        if (i2 == 0) {
            d26.N(objT);
            vh9 vh9Var = wh9.Companion;
            zzaVar.x = 1;
            objT = this.a.t(rmg.K, zzaVar);
            jc3 jc3Var = jc3.q;
            if (objT == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objT);
        }
        return ql2.D1((Iterable) objT);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(wh9 wh9Var, la3 la3Var) {
        a0b a0bVar;
        if (la3Var instanceof a0b) {
            a0bVar = (a0b) la3Var;
            int i = a0bVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                a0bVar.x = i - Integer.MIN_VALUE;
            } else {
                a0bVar = new a0b(this, la3Var);
            }
        } else {
            a0bVar = new a0b(this, la3Var);
        }
        Object objO = a0bVar.v;
        int i2 = a0bVar.x;
        if (i2 == 0) {
            d26.N(objO);
            a0bVar.x = 1;
            objO = this.a.o(rmg.y, wh9Var, a0bVar);
            jc3 jc3Var = jc3.q;
            if (objO == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objO);
        }
        return ql2.D1((Iterable) objO);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(la3 la3Var) {
        b0b b0bVar;
        if (la3Var instanceof b0b) {
            b0bVar = (b0b) la3Var;
            int i = b0bVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                b0bVar.x = i - Integer.MIN_VALUE;
            } else {
                b0bVar = new b0b(this, la3Var);
            }
        } else {
            b0bVar = new b0b(this, la3Var);
        }
        Object objT = b0bVar.v;
        int i2 = b0bVar.x;
        if (i2 == 0) {
            d26.N(objT);
            vh9 vh9Var = wh9.Companion;
            b0bVar.x = 1;
            objT = this.a.t(rmg.y, b0bVar);
            jc3 jc3Var = jc3.q;
            if (objT == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objT);
        }
        return ql2.D1((Iterable) objT);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(wh9 wh9Var, la3 la3Var) {
        c0b c0bVar;
        if (la3Var instanceof c0b) {
            c0bVar = (c0b) la3Var;
            int i = c0bVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0bVar.x = i - Integer.MIN_VALUE;
            } else {
                c0bVar = new c0b(this, la3Var);
            }
        } else {
            c0bVar = new c0b(this, la3Var);
        }
        Object objO = c0bVar.v;
        int i2 = c0bVar.x;
        if (i2 == 0) {
            d26.N(objO);
            c0bVar.x = 1;
            objO = this.a.o(rmg.t, wh9Var, c0bVar);
            jc3 jc3Var = jc3.q;
            if (objO == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objO);
        }
        return ql2.D1((Iterable) objO);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(long j, la3 la3Var) {
        d0b d0bVar;
        if (la3Var instanceof d0b) {
            d0bVar = (d0b) la3Var;
            int i = d0bVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                d0bVar.y = i - Integer.MIN_VALUE;
            } else {
                d0bVar = new d0b(this, la3Var);
            }
        } else {
            d0bVar = new d0b(this, la3Var);
        }
        Object objN = d0bVar.w;
        int i2 = d0bVar.y;
        if (i2 == 0) {
            d26.N(objN);
            d0bVar.v = (int) j;
            d0bVar.y = 1;
            objN = this.a.n(rmg.S, d0bVar);
            jc3 jc3Var = jc3.q;
            if (objN == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = d0bVar.v;
            d26.N(objN);
        }
        return ql2.D1(ql2.f1((Collection) objN, this.c.a(dlc.u, this.d, j)));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object k(long j, la3 la3Var) {
        e0b e0bVar;
        if (la3Var instanceof e0b) {
            e0bVar = (e0b) la3Var;
            int i = e0bVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                e0bVar.y = i - Integer.MIN_VALUE;
            } else {
                e0bVar = new e0b(this, la3Var);
            }
        } else {
            e0bVar = new e0b(this, la3Var);
        }
        Object objQ = e0bVar.w;
        int i2 = e0bVar.y;
        if (i2 == 0) {
            d26.N(objQ);
            vh9 vh9Var = wh9.Companion;
            e0bVar.v = (int) j;
            e0bVar.y = 1;
            objQ = this.a.q(rmg.x, e0bVar);
            jc3 jc3Var = jc3.q;
            if (objQ == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = e0bVar.v;
            d26.N(objQ);
        }
        Collection collection = (Collection) objQ;
        Set setA = this.c.a(dlc.t, this.d, j);
        ArrayList arrayList = new ArrayList();
        for (Object obj : setA) {
            String str = (String) obj;
            int i3 = 0;
            for (int i4 = 0; i4 < str.length(); i4++) {
                if (str.charAt(i4) == ':') {
                    i3++;
                }
            }
            if (i3 == 2) {
                arrayList.add(obj);
            }
        }
        return ql2.D1(ql2.f1(collection, arrayList));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object l(long j, la3 la3Var) {
        f0b f0bVar;
        if (la3Var instanceof f0b) {
            f0bVar = (f0b) la3Var;
            int i = f0bVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                f0bVar.y = i - Integer.MIN_VALUE;
            } else {
                f0bVar = new f0b(this, la3Var);
            }
        } else {
            f0bVar = new f0b(this, la3Var);
        }
        Object objN = f0bVar.w;
        int i2 = f0bVar.y;
        if (i2 == 0) {
            d26.N(objN);
            f0bVar.v = (int) j;
            f0bVar.y = 1;
            objN = this.a.n(rmg.U, f0bVar);
            jc3 jc3Var = jc3.q;
            if (objN == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = f0bVar.v;
            d26.N(objN);
        }
        return ql2.D1(ql2.f1((Collection) objN, this.c.a(dlc.w, this.d, j)));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object m(long j, wh9 wh9Var, la3 la3Var) {
        g0b g0bVar;
        int i;
        ArrayList arrayList;
        if (la3Var instanceof g0b) {
            g0bVar = (g0b) la3Var;
            int i2 = g0bVar.y;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                g0bVar.y = i2 - Integer.MIN_VALUE;
            } else {
                g0bVar = new g0b(this, la3Var);
            }
        } else {
            g0bVar = new g0b(this, la3Var);
        }
        Object objO = g0bVar.w;
        int i3 = g0bVar.y;
        if (i3 == 0) {
            d26.N(objO);
            String strD = bjb.D(wh9Var.name(), ":");
            Set setA = this.c.a(dlc.w, this.d, j);
            ArrayList arrayList2 = new ArrayList();
            Iterator it = setA.iterator();
            while (true) {
                i = 0;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (edg.E0((String) next, strD, false)) {
                    arrayList2.add(next);
                }
            }
            ArrayList arrayList3 = new ArrayList(rl2.t0(arrayList2, 10));
            int size = arrayList2.size();
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                arrayList3.add(xcg.f1((String) obj, strD));
            }
            g0bVar.v = arrayList3;
            g0bVar.y = 1;
            objO = this.a.o(rmg.U, wh9Var, g0bVar);
            jc3 jc3Var = jc3.q;
            if (objO == jc3Var) {
                return jc3Var;
            }
            arrayList = arrayList3;
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            arrayList = g0bVar.v;
            d26.N(objO);
        }
        return ql2.D1(ql2.f1((Collection) objO, arrayList));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object n(long j, la3 la3Var) {
        h0b h0bVar;
        if (la3Var instanceof h0b) {
            h0bVar = (h0b) la3Var;
            int i = h0bVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                h0bVar.y = i - Integer.MIN_VALUE;
            } else {
                h0bVar = new h0b(this, la3Var);
            }
        } else {
            h0bVar = new h0b(this, la3Var);
        }
        Object objN = h0bVar.w;
        int i2 = h0bVar.y;
        if (i2 == 0) {
            d26.N(objN);
            h0bVar.v = (int) j;
            h0bVar.y = 1;
            objN = this.a.n(rmg.J, h0bVar);
            jc3 jc3Var = jc3.q;
            if (objN == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = h0bVar.v;
            d26.N(objN);
        }
        return ql2.D1(ql2.f1((Collection) objN, this.c.a(dlc.v, this.d, j)));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object o(long j, la3 la3Var) {
        i0b i0bVar;
        if (la3Var instanceof i0b) {
            i0bVar = (i0b) la3Var;
            int i = i0bVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                i0bVar.y = i - Integer.MIN_VALUE;
            } else {
                i0bVar = new i0b(this, la3Var);
            }
        } else {
            i0bVar = new i0b(this, la3Var);
        }
        Object objT = i0bVar.w;
        int i2 = i0bVar.y;
        if (i2 == 0) {
            d26.N(objT);
            vh9 vh9Var = wh9.Companion;
            i0bVar.v = (int) j;
            i0bVar.y = 1;
            objT = this.a.t(rmg.J, i0bVar);
            jc3 jc3Var = jc3.q;
            if (objT == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = i0bVar.v;
            d26.N(objT);
        }
        Collection collection = (Collection) objT;
        Set setA = this.c.a(dlc.v, this.d, j);
        ArrayList arrayList = new ArrayList();
        for (Object obj : setA) {
            String str = (String) obj;
            int i3 = 0;
            for (int i4 = 0; i4 < str.length(); i4++) {
                if (str.charAt(i4) == ':') {
                    i3++;
                }
            }
            if (i3 == 1) {
                arrayList.add(obj);
            }
        }
        return ql2.D1(ql2.f1(collection, arrayList));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object p(long j, la3 la3Var) {
        j0b j0bVar;
        if (la3Var instanceof j0b) {
            j0bVar = (j0b) la3Var;
            int i = j0bVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                j0bVar.y = i - Integer.MIN_VALUE;
            } else {
                j0bVar = new j0b(this, la3Var);
            }
        } else {
            j0bVar = new j0b(this, la3Var);
        }
        Object objN = j0bVar.w;
        int i2 = j0bVar.y;
        if (i2 == 0) {
            d26.N(objN);
            j0bVar.v = (int) j;
            j0bVar.y = 1;
            objN = this.a.n(rmg.x, j0bVar);
            jc3 jc3Var = jc3.q;
            if (objN == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = j0bVar.v;
            d26.N(objN);
        }
        return ql2.D1(ql2.f1((Collection) objN, this.c.a(dlc.t, this.d, j)));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object q(long j, la3 la3Var) {
        k0b k0bVar;
        if (la3Var instanceof k0b) {
            k0bVar = (k0b) la3Var;
            int i = k0bVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                k0bVar.y = i - Integer.MIN_VALUE;
            } else {
                k0bVar = new k0b(this, la3Var);
            }
        } else {
            k0bVar = new k0b(this, la3Var);
        }
        Object objT = k0bVar.w;
        int i2 = k0bVar.y;
        if (i2 == 0) {
            d26.N(objT);
            vh9 vh9Var = wh9.Companion;
            k0bVar.v = (int) j;
            k0bVar.y = 1;
            objT = this.a.t(rmg.x, k0bVar);
            jc3 jc3Var = jc3.q;
            if (objT == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = k0bVar.v;
            d26.N(objT);
        }
        Collection collection = (Collection) objT;
        Set setA = this.c.a(dlc.t, this.d, j);
        ArrayList arrayList = new ArrayList();
        for (Object obj : setA) {
            String str = (String) obj;
            int i3 = 0;
            for (int i4 = 0; i4 < str.length(); i4++) {
                if (str.charAt(i4) == ':') {
                    i3++;
                }
            }
            if (i3 == 1) {
                arrayList.add(obj);
            }
        }
        return ql2.D1(ql2.f1(collection, arrayList));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object r(long j, la3 la3Var) {
        l0b l0bVar;
        if (la3Var instanceof l0b) {
            l0bVar = (l0b) la3Var;
            int i = l0bVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                l0bVar.y = i - Integer.MIN_VALUE;
            } else {
                l0bVar = new l0b(this, la3Var);
            }
        } else {
            l0bVar = new l0b(this, la3Var);
        }
        Object objN = l0bVar.w;
        int i2 = l0bVar.y;
        if (i2 == 0) {
            d26.N(objN);
            l0bVar.v = (int) j;
            l0bVar.y = 1;
            objN = this.a.n(rmg.q, l0bVar);
            jc3 jc3Var = jc3.q;
            if (objN == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = l0bVar.v;
            d26.N(objN);
        }
        return ql2.D1(ql2.f1((Collection) objN, this.c.a(dlc.q, this.d, j)));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object s(la3 la3Var) {
        m0b m0bVar;
        if (la3Var instanceof m0b) {
            m0bVar = (m0b) la3Var;
            int i = m0bVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                m0bVar.x = i - Integer.MIN_VALUE;
            } else {
                m0bVar = new m0b(this, la3Var);
            }
        } else {
            m0bVar = new m0b(this, la3Var);
        }
        Object objV = m0bVar.v;
        int i2 = m0bVar.x;
        if (i2 == 0) {
            d26.N(objV);
            wv0 wv0Var = wv0.u;
            wv0 wv0Var2 = this.d;
            if (wv0Var2 != wv0Var) {
                return tza.c;
            }
            m0bVar.x = 1;
            zsg zsgVar = this.e;
            objV = bf3.v(new aog(zsgVar.a.b(), zsgVar, wv0Var2, (byte) 8), m0bVar);
            jc3 jc3Var = jc3.q;
            if (objV == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objV);
        }
        long jLongValue = ((Number) objV).longValue();
        gu3 gu3Var = gu3.a;
        return new tza(jLongValue, gu3.A() - 3600000);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0076  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable t(la3 la3Var) {
        n0b n0bVar;
        Set set;
        LinkedHashSet linkedHashSetN0;
        Object objN;
        Set set2;
        if (la3Var instanceof n0b) {
            n0bVar = (n0b) la3Var;
            int i = n0bVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                n0bVar.y = i - Integer.MIN_VALUE;
            } else {
                n0bVar = new n0b(this, la3Var);
            }
        } else {
            n0bVar = new n0b(this, la3Var);
        }
        Object objV = n0bVar.w;
        int i2 = n0bVar.y;
        utg utgVar = this.a;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(objV);
            n0bVar.y = 1;
            objV = v(n0bVar);
            if (objV != jc3Var) {
            }
            return jc3Var;
        }
        if (i2 == 1) {
            d26.N(objV);
        } else {
            if (i2 == 2) {
                set = n0bVar.v;
                d26.N(objV);
                linkedHashSetN0 = cce.n0(set, (Iterable) objV);
                n0bVar.v = linkedHashSetN0;
                n0bVar.y = 3;
                objN = utgVar.n(rmg.w, n0bVar);
                if (objN != jc3Var) {
                    set2 = linkedHashSetN0;
                    objV = objN;
                }
                return jc3Var;
            }
            if (i2 != 3) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            set2 = n0bVar.v;
            d26.N(objV);
        }
        return cce.n0(cce.n0(set2, (Iterable) objV), this.c.a(dlc.x, this.d, 172800000L));
        set = (Set) objV;
        n0bVar.v = set;
        n0bVar.y = 2;
        objV = utgVar.n(rmg.v, n0bVar);
        if (objV != jc3Var) {
            linkedHashSetN0 = cce.n0(set, (Iterable) objV);
            n0bVar.v = linkedHashSetN0;
            n0bVar.y = 3;
            objN = utgVar.n(rmg.w, n0bVar);
            if (objN != jc3Var) {
                set2 = linkedHashSetN0;
                objV = objN;
                return cce.n0(cce.n0(set2, (Iterable) objV), this.c.a(dlc.x, this.d, 172800000L));
            }
        }
        return jc3Var;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0095  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object u(la3 la3Var) {
        o0b o0bVar;
        tza tzaVar;
        Collection collection;
        Object objM0;
        Collection collection2;
        if (la3Var instanceof o0b) {
            o0bVar = (o0b) la3Var;
            int i = o0bVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                o0bVar.z = i - Integer.MIN_VALUE;
            } else {
                o0bVar = new o0b(this, la3Var);
            }
        } else {
            o0bVar = new o0b(this, la3Var);
        }
        Object objS = o0bVar.x;
        int i2 = o0bVar.z;
        Object obj = jc3.q;
        if (i2 == 0) {
            d26.N(objS);
            o0bVar.z = 1;
            objS = s(o0bVar);
            if (objS != obj) {
            }
            return obj;
        }
        if (i2 == 1) {
            d26.N(objS);
        } else {
            if (i2 == 2) {
                tzaVar = o0bVar.v;
                d26.N(objS);
                collection = (Collection) objS;
                long jA = gu3.A() - 172800000;
                long jB = tzaVar.b();
                long jA2 = tzaVar.a();
                o0bVar.v = null;
                o0bVar.w = collection;
                o0bVar.z = 3;
                objM0 = leg.M0(o0bVar, new s1j(jA, jB, jA2, null, (byte) 0), this.b.a, true, false);
                if (objM0 != obj) {
                    objS = objM0;
                    collection2 = collection;
                }
                return obj;
            }
            if (i2 != 3) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            collection2 = o0bVar.w;
            d26.N(objS);
        }
        return ql2.D1(ql2.f1(collection2, (Iterable) objS));
        tzaVar = (tza) objS;
        wh9 wh9Var = wh9.t;
        o0bVar.v = tzaVar;
        o0bVar.z = 2;
        objS = this.a.o(rmg.u, wh9Var, o0bVar);
        if (objS != obj) {
            collection = (Collection) objS;
            long jA3 = gu3.A() - 172800000;
            long jB2 = tzaVar.b();
            long jA4 = tzaVar.a();
            o0bVar.v = null;
            o0bVar.w = collection;
            o0bVar.z = 3;
            objM0 = leg.M0(o0bVar, new s1j(jA3, jB2, jA4, null, (byte) 0), this.b.a, true, false);
            if (objM0 != obj) {
                objS = objM0;
                collection2 = collection;
                return ql2.D1(ql2.f1(collection2, (Iterable) objS));
            }
        }
        return obj;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0093  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object v(la3 la3Var) {
        p0b p0bVar;
        tza tzaVar;
        Collection collection;
        Object objM0;
        Collection collection2;
        if (la3Var instanceof p0b) {
            p0bVar = (p0b) la3Var;
            int i = p0bVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                p0bVar.z = i - Integer.MIN_VALUE;
            } else {
                p0bVar = new p0b(this, la3Var);
            }
        } else {
            p0bVar = new p0b(this, la3Var);
        }
        Object objS = p0bVar.x;
        int i2 = p0bVar.z;
        Object obj = jc3.q;
        if (i2 == 0) {
            d26.N(objS);
            p0bVar.z = 1;
            objS = s(p0bVar);
            if (objS != obj) {
            }
            return obj;
        }
        if (i2 == 1) {
            d26.N(objS);
        } else {
            if (i2 == 2) {
                tzaVar = p0bVar.v;
                d26.N(objS);
                collection = (Collection) objS;
                long jA = gu3.A() - 172800000;
                long jB = tzaVar.b();
                long jA2 = tzaVar.a();
                p0bVar.v = null;
                p0bVar.w = collection;
                p0bVar.z = 3;
                objM0 = leg.M0(p0bVar, new s1j(jA, jB, jA2, null, (byte) 1), this.b.a, true, false);
                if (objM0 != obj) {
                    objS = objM0;
                    collection2 = collection;
                }
                return obj;
            }
            if (i2 != 3) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            collection2 = p0bVar.w;
            d26.N(objS);
        }
        return ql2.D1(ql2.f1(collection2, (Iterable) objS));
        tzaVar = (tza) objS;
        p0bVar.v = tzaVar;
        p0bVar.z = 2;
        objS = this.a.n(rmg.u, p0bVar);
        if (objS != obj) {
            collection = (Collection) objS;
            long jA3 = gu3.A() - 172800000;
            long jB2 = tzaVar.b();
            long jA4 = tzaVar.a();
            p0bVar.v = null;
            p0bVar.w = collection;
            p0bVar.z = 3;
            objM0 = leg.M0(p0bVar, new s1j(jA3, jB2, jA4, null, (byte) 1), this.b.a, true, false);
            if (objM0 != obj) {
                objS = objM0;
                collection2 = collection;
                return ql2.D1(ql2.f1(collection2, (Iterable) objS));
            }
        }
        return obj;
    }
}
