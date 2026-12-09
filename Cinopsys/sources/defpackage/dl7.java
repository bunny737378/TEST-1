package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class dl7 implements hqd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hqd b;
    public final /* synthetic */ yqd c;

    public /* synthetic */ dl7(hqd hqdVar, yqd yqdVar, byte b) {
        this.a = b;
        this.c = yqdVar;
        this.b = hqdVar;
    }

    @Override // defpackage.hqd
    public final float a(float f) {
        switch (this.a) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return this.b.a(f);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x007c  */
    /* JADX WARN: Code duplicated, block: B:17:0x009e  */
    /* JADX WARN: Code duplicated, block: B:19:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:21:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:36:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:75:? A[RETURN, SYNTHETIC] */
    public final int b(int i) {
        Object obj;
        xn7 xn7Var;
        ap7 ap7Var;
        dsa dsaVar;
        long j;
        long j2;
        byte b = this.a;
        dsa dsaVar2 = dsa.q;
        Integer numValueOf = null;
        Object obj2 = null;
        Object obj3 = null;
        numValueOf = null;
        yqd yqdVar = this.c;
        switch (b) {
            case 0:
                ml7 ml7Var = (ml7) yqdVar;
                xk7 xk7VarH = ml7Var.h();
                if (xk7VarH.p.isEmpty()) {
                    return 0;
                }
                int iC = c();
                if (i > f() || iC > i) {
                    int i2 = ((xk7) ml7Var.d.getValue()).j;
                    return (((((i2 - 1) * ((i < c() ? 1 : 0) != 0 ? -1 : 1)) + (i - c())) / i2) * k2a.b0(xk7VarH)) - d();
                }
                List list = xk7VarH.p;
                int size = list.size();
                int i3 = 0;
                while (true) {
                    if (i3 < size) {
                        obj = list.get(i3);
                        if (((yk7) obj).a != i) {
                            i3++;
                        }
                    } else {
                        obj = null;
                    }
                }
                yk7 yk7Var = (yk7) obj;
                if (xk7VarH.t == dsaVar2) {
                    if (yk7Var != null) {
                        numValueOf = Integer.valueOf((int) (yk7Var.w & 4294967295L));
                    }
                } else if (yk7Var != null) {
                    numValueOf = Integer.valueOf((int) (yk7Var.w >> 32));
                }
                if (numValueOf != null) {
                    return numValueOf.intValue();
                }
                return 0;
            case 1:
                wn7 wn7VarH = ((do7) yqdVar).h();
                if (wn7VarH.n.isEmpty()) {
                    return 0;
                }
                int iC2 = c();
                if (i > f() || iC2 > i) {
                    return ((i - c()) * xg7.N0(wn7VarH)) - d();
                }
                List list2 = wn7VarH.n;
                int size2 = list2.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    Object obj4 = list2.get(i4);
                    if (((xn7) obj4).a == i) {
                        obj3 = obj4;
                        xn7Var = (xn7) obj3;
                        if (xn7Var != null) {
                            return xn7Var.o;
                        }
                        return 0;
                    }
                }
                xn7Var = (xn7) obj3;
                if (xn7Var != null) {
                    return xn7Var.o;
                }
                return 0;
            case 2:
                fp7 fp7Var = (fp7) yqdVar;
                yo7 yo7VarH = fp7Var.h();
                if (yo7VarH.n.isEmpty()) {
                    return 0;
                }
                List list3 = yo7VarH.n;
                int size3 = list3.size();
                for (int i5 = 0; i5 < size3; i5++) {
                    Object obj5 = list3.get(i5);
                    if (((ap7) obj5).a == i) {
                        obj2 = obj5;
                        ap7Var = (ap7) obj2;
                        if (ap7Var == null) {
                            int iA = zo7.a(yo7VarH);
                            int length = ((int[]) ((yo7) fp7Var.d.getValue()).i.u).length;
                            return (((i / length) - (c() / length)) * iA) - d();
                        }
                        dsaVar = yo7VarH.v;
                        j = ap7Var.w;
                        if (dsaVar == dsaVar2) {
                            j2 = j & 4294967295L;
                        } else {
                            j2 = j >> 32;
                        }
                        return (int) j2;
                    }
                }
                ap7Var = (ap7) obj2;
                if (ap7Var == null) {
                    int iA2 = zo7.a(yo7VarH);
                    int length2 = ((int[]) ((yo7) fp7Var.d.getValue()).i.u).length;
                    return (((i / length2) - (c() / length2)) * iA2) - d();
                }
                dsaVar = yo7VarH.v;
                j = ap7Var.w;
                if (dsaVar == dsaVar2) {
                    j2 = j & 4294967295L;
                } else {
                    j2 = j >> 32;
                }
                return (int) j2;
            default:
                u2b u2bVar = (u2b) yqdVar;
                return (int) (zsk.v(xg7.g0(u2bVar) + ((long) ul8.R(((u2bVar.o() * (i - ((c4b) u2bVar.e.u).h())) - (((b4b) u2bVar.e.v).h() * u2bVar.o())) + 0.0f)), u2bVar.i, u2bVar.h) - xg7.g0(u2bVar));
        }
    }

    public final int c() {
        byte b = this.a;
        yqd yqdVar = this.c;
        switch (b) {
            case 0:
                return ((c4b) ((ml7) yqdVar).c.b).h();
            case 1:
                return ((c4b) ((do7) yqdVar).d.b).h();
            case 2:
                return ((c4b) ((fp7) yqdVar).c.d).h();
            default:
                return ((u2b) yqdVar).f;
        }
    }

    public final int d() {
        byte b = this.a;
        yqd yqdVar = this.c;
        switch (b) {
            case 0:
                return ((c4b) ((ml7) yqdVar).c.c).h();
            case 1:
                return ((c4b) ((do7) yqdVar).d.c).h();
            case 2:
                return ((c4b) ((fp7) yqdVar).c.f).h();
            default:
                return ((u2b) yqdVar).g;
        }
    }

    public final int e() {
        byte b = this.a;
        yqd yqdVar = this.c;
        switch (b) {
            case 0:
                return ((ml7) yqdVar).h().s;
            case 1:
                return ((do7) yqdVar).h().q;
            case 2:
                return ((fp7) yqdVar).h().m;
            default:
                return ((u2b) yqdVar).m();
        }
    }

    public final int f() {
        byte b = this.a;
        yqd yqdVar = this.c;
        switch (b) {
            case 0:
                yk7 yk7Var = (yk7) ql2.T0(((ml7) yqdVar).h().p);
                if (yk7Var != null) {
                    return yk7Var.a;
                }
                return 0;
            case 1:
                xn7 xn7Var = (xn7) ql2.T0(((do7) yqdVar).h().n);
                if (xn7Var != null) {
                    return xn7Var.a;
                }
                return 0;
            case 2:
                ap7 ap7Var = (ap7) ql2.T0(((fp7) yqdVar).h().n);
                if (ap7Var != null) {
                    return ap7Var.a;
                }
                return 0;
            default:
                return ((bb9) ql2.S0(((u2b) yqdVar).l().a)).a;
        }
    }

    public final void g(int i, int i2) {
        byte b = this.a;
        yqd yqdVar = this.c;
        switch (b) {
            case 0:
                ((ml7) yqdVar).l(i, i2, true);
                break;
            case 1:
                ((do7) yqdVar).l(i, i2, true);
                break;
            case 2:
                ((fp7) yqdVar).i(i, i2);
                break;
            default:
                u2b u2bVar = (u2b) yqdVar;
                float fO = u2bVar.o();
                u2bVar.v(fO != 0.0f ? i2 / fO : 0.0f, i, true);
                break;
        }
    }
}
