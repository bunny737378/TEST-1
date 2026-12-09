package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class m6a {
    public final n5g a = o5g.a(o6a.a);
    public final n5g b;
    public final oyc c;
    public final je0 d;
    public final je0 e;
    public e6a f;
    public int g;
    public l6a h;
    public final q3a i;
    public final q3a j;
    public final q3a k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;
    public boolean t;

    public m6a() {
        n5g n5gVarA = o5g.a(new i6a());
        this.b = n5gVarA;
        this.c = rn3.s(n5gVarA);
        this.d = new je0();
        this.e = new je0();
        this.i = bsa.a();
        this.j = bsa.a();
        this.k = bsa.a();
    }

    public final void a(c6a c6aVar, l6a l6aVar, int i) {
        q3a q3aVar;
        boolean z;
        boolean z2;
        c6aVar.getClass();
        if (i != 0) {
            q3aVar = i != 1 ? this.i : this.j;
        } else {
            q3aVar = this.k;
        }
        q3aVar.g(l6aVar);
        c6a c6aVar2 = l6aVar.a;
        if (c6aVar2 != null) {
            vbd.o("Input '", l6aVar, "' is already added to dispatcher ", c6aVar2, ".");
            return;
        }
        l6aVar.a = c6aVar;
        ((i6a) this.c.q.getValue()).getClass();
        if (i != 0) {
            z = i != 1 ? this.r : this.l;
        } else {
            z = this.o;
        }
        if (i != 0) {
            z2 = i != 1 ? this.s : this.m;
        } else {
            z2 = this.p;
        }
        l6aVar.c(z);
        l6aVar.b(z2);
    }

    public final void b() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        je0 je0Var = this.d;
        if (!je0Var.isEmpty()) {
            Iterator it = je0Var.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                } else if (((e6a) it.next()).a()) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        if (!je0Var.isEmpty()) {
            Iterator it2 = je0Var.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z2 = false;
                    break;
                } else if (((e6a) it2.next()).b()) {
                    z2 = true;
                    break;
                }
            }
        } else {
            z2 = false;
            break;
        }
        boolean z5 = z || z2;
        je0 je0Var2 = this.e;
        if (!je0Var2.isEmpty()) {
            Iterator it3 = je0Var2.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    z3 = false;
                    break;
                } else if (((e6a) it3.next()).a()) {
                    z3 = true;
                    break;
                }
            }
        } else {
            z3 = false;
            break;
        }
        if (!je0Var2.isEmpty()) {
            Iterator it4 = je0Var2.iterator();
            while (true) {
                if (!it4.hasNext()) {
                    z4 = false;
                    break;
                } else if (((e6a) it4.next()).b()) {
                    z4 = true;
                    break;
                }
            }
        } else {
            z4 = false;
            break;
        }
        boolean z6 = z3 || z4;
        boolean z7 = z || z3;
        boolean z8 = z2 || z4;
        boolean z9 = z7 || z8;
        boolean z10 = this.o != z5;
        boolean z11 = this.p != z;
        boolean z12 = this.q != z2;
        boolean z13 = this.l != z6;
        boolean z14 = this.m != z3;
        boolean z15 = this.n != z4;
        boolean z16 = z14;
        boolean z17 = this.r != z9;
        boolean z18 = this.s != z7;
        boolean z19 = this.t != z8;
        if (z10 || z11 || z12) {
            q3a q3aVar = this.k;
            Object[] objArr = q3aVar.b;
            long[] jArr = q3aVar.c;
            int i = q3aVar.e;
            while (i != Integer.MAX_VALUE) {
                int i2 = i;
                i = (int) ((jArr[i] >> 31) & 2147483647L);
                l6a l6aVar = (l6a) objArr[i2];
                if (z10) {
                    l6aVar.c(z5);
                }
                if (z11) {
                    l6aVar.b(z);
                }
                if (z12) {
                    l6aVar.getClass();
                }
            }
        }
        if (z13 || z16 || z15) {
            q3a q3aVar2 = this.j;
            Object[] objArr2 = q3aVar2.b;
            long[] jArr2 = q3aVar2.c;
            int i3 = q3aVar2.e;
            while (i3 != Integer.MAX_VALUE) {
                int i4 = (int) ((jArr2[i3] >> 31) & 2147483647L);
                l6a l6aVar2 = (l6a) objArr2[i3];
                if (z13) {
                    l6aVar2.c(z6);
                }
                if (z16) {
                    l6aVar2.b(z3);
                }
                if (z15 != 0) {
                    l6aVar2.getClass();
                }
                i3 = i4;
            }
        }
        if (z17 || z18 || z19) {
            q3a q3aVar3 = this.i;
            Object[] objArr3 = q3aVar3.b;
            long[] jArr3 = q3aVar3.c;
            int i5 = q3aVar3.e;
            while (i5 != Integer.MAX_VALUE) {
                int i6 = (int) ((jArr3[i5] >> 31) & 2147483647L);
                l6a l6aVar3 = (l6a) objArr3[i5];
                if (z17) {
                    l6aVar3.c(z9);
                }
                if (z18) {
                    l6aVar3.b(z7);
                }
                if (z19) {
                    l6aVar3.getClass();
                }
                i5 = i6;
            }
        }
        this.o = z5;
        this.p = z;
        this.q = z2;
        this.l = z6;
        this.m = z3;
        this.n = z4;
        this.r = z9;
        this.s = z7;
        this.t = z8;
        e6a e6aVarC = this.f;
        if (e6aVarC == null) {
            e6aVarC = c(0);
        }
        d(e6aVarC);
    }

    public final e6a c(int i) {
        Object next;
        Object next2;
        e6a e6aVar;
        Object next3;
        je0 je0Var = this.e;
        je0 je0Var2 = this.d;
        Object obj = null;
        if (i == -1) {
            Iterator it = je0Var2.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!((e6a) next).a());
            e6a e6aVar2 = (e6a) next;
            if (e6aVar2 != null) {
                return e6aVar2;
            }
            for (Object obj2 : je0Var) {
                if (((e6a) obj2).a()) {
                    obj = obj2;
                    break;
                }
            }
            return (e6a) obj;
        }
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException(("Unsupported direction: '" + i + "'.").toString());
            }
            Iterator it2 = je0Var2.iterator();
            do {
                if (!it2.hasNext()) {
                    next3 = null;
                    break;
                }
                next3 = it2.next();
            } while (!((e6a) next3).b());
            e6a e6aVar3 = (e6a) next3;
            if (e6aVar3 != null) {
                return e6aVar3;
            }
            for (Object obj3 : je0Var) {
                if (((e6a) obj3).b()) {
                    obj = obj3;
                    break;
                }
            }
            return (e6a) obj;
        }
        Iterator it3 = je0Var2.iterator();
        do {
            if (!it3.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it3.next();
            e6aVar = (e6a) next2;
            if (e6aVar.a()) {
                break;
            }
        } while (!e6aVar.b());
        e6a e6aVar4 = (e6a) next2;
        if (e6aVar4 != null) {
            return e6aVar4;
        }
        for (Object obj4 : je0Var) {
            e6a e6aVar5 = (e6a) obj4;
            if (e6aVar5.a() || e6aVar5.b()) {
                obj = obj4;
                break;
            }
        }
        return (e6a) obj;
    }

    public final void d(e6a e6aVar) {
        i6a i6aVar;
        e6a e6aVarC = this.f;
        if (e6aVarC == null) {
            e6aVarC = c(0);
        }
        if (e77.i(e6aVarC, e6aVar)) {
            if (e6aVarC == null) {
                i6aVar = new i6a();
            } else {
                ArrayList arrayList = new ArrayList();
                for (e6a e6aVar2 : this.d) {
                    if (e6aVar2.a() && !e6aVar2.b.isEmpty()) {
                        arrayList.addAll(e6aVar2.b);
                    }
                }
                for (e6a e6aVar3 : this.e) {
                    if (e6aVar3.a() && !e6aVar3.b.isEmpty()) {
                        arrayList.addAll(e6aVar3.b);
                    }
                }
                k6a k6aVar = e6aVarC.a;
                List list = e6aVarC.c;
                k6aVar.getClass();
                list.getClass();
                i6aVar = new i6a(k6aVar, arrayList, list, arrayList.size());
            }
            n5g n5gVar = this.b;
            if (e77.i((i6a) n5gVar.getValue(), i6aVar)) {
                return;
            }
            n5gVar.n(null, i6aVar);
            q3a q3aVar = this.k;
            Object[] objArr = q3aVar.b;
            long[] jArr = q3aVar.c;
            int i = q3aVar.e;
            while (i != Integer.MAX_VALUE) {
                int i2 = (int) ((jArr[i] >> 31) & 2147483647L);
                ((l6a) objArr[i]).getClass();
                i = i2;
            }
            q3a q3aVar2 = this.j;
            Object[] objArr2 = q3aVar2.b;
            long[] jArr2 = q3aVar2.c;
            int i3 = q3aVar2.e;
            while (i3 != Integer.MAX_VALUE) {
                int i4 = (int) ((jArr2[i3] >> 31) & 2147483647L);
                ((l6a) objArr2[i3]).getClass();
                i3 = i4;
            }
            q3a q3aVar3 = this.i;
            Object[] objArr3 = q3aVar3.b;
            long[] jArr3 = q3aVar3.c;
            int i5 = q3aVar3.e;
            while (i5 != Integer.MAX_VALUE) {
                int i6 = (int) ((jArr3[i5] >> 31) & 2147483647L);
                ((l6a) objArr3[i5]).getClass();
                i5 = i6;
            }
        }
    }
}
