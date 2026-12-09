package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class p0d extends l13 {
    public static final n5g A = o5g.a(eeb.v);
    public static final AtomicReference B = new AtomicReference(Boolean.FALSE);
    public long a;
    public final yy b;
    public final ai2 c;
    public final Object d;
    public u97 e;
    public Throwable f;
    public final ArrayList g;
    public List h;
    public z3a i;
    public final h4a j;
    public final ArrayList k;
    public final ArrayList l;
    public final y3a m;
    public final pq6 n;
    public final y3a o;
    public final y3a p;
    public ArrayList q;
    public z3a r;
    public fy1 s;
    public final n5g t;
    public boolean u;
    public final n5g v;
    public final fsc w;
    public final w97 x;
    public final yb3 y;
    public final jy1 z;

    public p0d(yb3 yb3Var) {
        yy yyVar = new yy(new h0d(this, (byte) 0));
        this.b = yyVar;
        this.c = new ai2(new h0d(this, (byte) 1));
        this.d = new Object();
        this.g = new ArrayList();
        this.i = new z3a();
        this.j = new h4a(0, new r13[16]);
        this.k = new ArrayList();
        this.l = new ArrayList();
        this.m = new y3a();
        this.n = new pq6((byte) 13);
        this.o = new y3a();
        this.p = new y3a();
        this.t = o5g.a(null);
        this.v = o5g.a(j0d.u);
        this.w = new fsc((byte) 7);
        w97 w97Var = new w97((u97) yb3Var.R(akd.H));
        w97Var.W(new pn6(this, (byte) 28));
        this.x = w97Var;
        this.y = yb3Var.O(yyVar).O(w97Var);
        this.z = new jy1((byte) 25);
    }

    public static final void C(p0d p0dVar, ut9 ut9Var, ut9 ut9Var2) {
        ArrayList arrayList = ut9Var2.h;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ut9 ut9Var3 = (ut9) arrayList.get(i);
                pq6 pq6Var = p0dVar.n;
                st9 st9Var = ut9Var3.a;
                m8a m8aVar = new m8a(ut9Var3, ut9Var);
                f2a.a((y3a) pq6Var.t, st9Var, m8aVar);
                f2a.a((y3a) pq6Var.u, m8aVar.a(), st9Var);
                C(p0dVar, ut9Var, ut9Var3);
            }
        }
    }

    public static final void M(ArrayList arrayList, p0d p0dVar, r13 r13Var) {
        arrayList.clear();
        synchronized (p0dVar.d) {
            Iterator it = p0dVar.l.iterator();
            while (it.hasNext()) {
                ut9 ut9Var = (ut9) it.next();
                if (ut9Var.c.equals(r13Var)) {
                    arrayList.add(ut9Var);
                    it.remove();
                }
            }
        }
    }

    public static void z(d4a d4aVar) {
        try {
            if (d4aVar.w() instanceof tyf) {
                throw new IllegalStateException("Unsupported concurrent change during composition. A state object was modified by composition as well as being modified outside composition.");
            }
            d4aVar.c();
        } catch (Throwable th) {
            d4aVar.c();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object A(la3 la3Var) {
        k0d k0dVar;
        if (la3Var instanceof k0d) {
            k0dVar = (k0d) la3Var;
            int i = k0dVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                k0dVar.x = i - Integer.MIN_VALUE;
            } else {
                k0dVar = new k0d(this, la3Var);
            }
        } else {
            k0dVar = new k0d(this, la3Var);
        }
        Object obj = k0dVar.v;
        jc3 jc3Var = jc3.q;
        int i2 = k0dVar.x;
        fy1 fy1Var = null;
        if (i2 == 0) {
            d26.N(obj);
            if (H()) {
                return woi.a;
            }
            k0dVar.x = 1;
            fy1 fy1Var2 = new fy1(1, ayc.J(k0dVar));
            fy1Var2.w();
            synchronized (this.d) {
                if (H()) {
                    fy1Var = fy1Var2;
                } else {
                    this.s = fy1Var2;
                }
            }
            if (fy1Var != null) {
                fy1Var.f(woi.a);
            }
            if (fy1Var2.t() == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    public final void B() {
        synchronized (this.d) {
            if (((j0d) this.v.getValue()).compareTo(j0d.w) >= 0) {
                n5g n5gVar = this.v;
                j0d j0dVar = j0d.t;
                n5gVar.getClass();
                n5gVar.n(null, j0dVar);
            }
        }
        this.x.l(null);
    }

    public final ey1 D() {
        n5g n5gVar = this.v;
        int iCompareTo = ((j0d) n5gVar.getValue()).compareTo(j0d.t);
        n5g n5gVar2 = this.t;
        ArrayList arrayList = this.l;
        ArrayList arrayList2 = this.k;
        h4a h4aVar = this.j;
        if (iCompareTo > 0) {
            Object value = n5gVar2.getValue();
            j0d j0dVar = j0d.x;
            j0d j0dVar2 = j0d.u;
            if (value == null) {
                if (this.e == null) {
                    this.i = new z3a();
                    h4aVar.i();
                    if (E() || G()) {
                        j0dVar2 = j0d.v;
                    }
                } else {
                    j0dVar2 = (h4aVar.u == 0 && !this.i.h() && arrayList2.isEmpty() && arrayList.isEmpty() && !E() && !G() && this.m.e == 0) ? j0d.w : j0dVar;
                }
            }
            n5gVar.n(null, j0dVar2);
            if (j0dVar2 != j0dVar) {
                return null;
            }
            fy1 fy1Var = this.s;
            this.s = null;
            return fy1Var;
        }
        List listJ = J();
        int size = listJ.size();
        for (int i = 0; i < size; i++) {
        }
        this.g.clear();
        this.h = mp4.q;
        this.i = new z3a();
        h4aVar.i();
        arrayList2.clear();
        arrayList.clear();
        this.q = null;
        fy1 fy1Var2 = this.s;
        if (fy1Var2 != null) {
            fy1Var2.a(null);
        }
        this.s = null;
        n5gVar2.j(null);
        return null;
    }

    public final boolean E() {
        return !this.u && (((vk0) ((bm2) this.b.u).v).get() & 134217727) > 0;
    }

    public final boolean F() {
        return this.j.u != 0 || E() || G() || this.m.e != 0;
    }

    public final boolean G() {
        return !this.u && (((vk0) ((bm2) this.c.u).v).get() & 134217727) > 0;
    }

    public final boolean H() {
        boolean z;
        synchronized (this.d) {
            z = this.i.h() || this.j.u != 0 || E() || G();
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object I(la3 la3Var) {
        l0d l0dVar;
        if (la3Var instanceof l0d) {
            l0dVar = (l0d) la3Var;
            int i = l0dVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                l0dVar.x = i - Integer.MIN_VALUE;
            } else {
                l0dVar = new l0d(this, la3Var);
            }
        } else {
            l0dVar = new l0d(this, la3Var);
        }
        Object obj = l0dVar.v;
        int i2 = l0dVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            p90 p90Var = new p90(2, ja3Var, (byte) 26);
            l0dVar.x = 1;
            Object objW = bf3.w(this.v, p90Var, l0dVar);
            jc3 jc3Var = jc3.q;
            if (objW == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    public final List J() {
        List list = this.h;
        if (list != null) {
            return list;
        }
        ArrayList arrayList = this.g;
        List arrayList2 = arrayList.isEmpty() ? mp4.q : new ArrayList(arrayList);
        this.h = arrayList2;
        return arrayList2;
    }

    public final void K() {
        ey1 ey1VarD;
        synchronized (this.d) {
            ey1VarD = D();
            if (((j0d) this.v.getValue()).compareTo(j0d.t) <= 0) {
                throw v76.b("Recomposer shutdown; frame clock awaiter will never resume", this.f);
            }
        }
        if (ey1VarD != null) {
            ((fy1) ey1VarD).f(woi.a);
        }
    }

    public final void L(r13 r13Var) {
        synchronized (this.d) {
            ArrayList arrayList = this.l;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((ut9) arrayList.get(i)).c.equals(r13Var)) {
                    ArrayList arrayList2 = new ArrayList();
                    M(arrayList2, this, r13Var);
                    while (!arrayList2.isEmpty()) {
                        N(arrayList2, null);
                        M(arrayList2, this, r13Var);
                    }
                    return;
                }
            }
        }
    }

    public final List N(ArrayList arrayList, z3a z3aVar) {
        d4a d4aVarC;
        ArrayList arrayList2;
        HashMap map = new HashMap(arrayList.size());
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Object obj = arrayList.get(i);
            r13 r13Var = ((ut9) obj).c;
            Object arrayList3 = map.get(r13Var);
            if (arrayList3 == null) {
                arrayList3 = new ArrayList();
                map.put(r13Var, arrayList3);
            }
            ((ArrayList) arrayList3).add(obj);
        }
        for (Map.Entry entry : map.entrySet()) {
            r13 r13Var2 = (r13) entry.getKey();
            List list = (List) entry.getValue();
            if (r13Var2.O.G) {
                g13.a("Check failed");
            }
            pn6 pn6Var = new pn6(r13Var2, (byte) 27);
            i2b i2bVar = new i2b(r13Var2, z3aVar, (byte) 4);
            syf syfVarH = xyf.h();
            d4a d4aVar = syfVarH instanceof d4a ? (d4a) syfVarH : null;
            if (d4aVar == null || (d4aVarC = d4aVar.C(pn6Var, i2bVar)) == null) {
                ds.r("Cannot create a mutable snapshot of a read-only snapshot");
                return null;
            }
            try {
                syf syfVarJ = d4aVarC.j();
                try {
                    synchronized (this.d) {
                        arrayList2 = new ArrayList(list.size());
                        int size2 = list.size();
                        for (int i2 = 0; i2 < size2; i2++) {
                            ut9 ut9Var = (ut9) list.get(i2);
                            Object objB = f2a.b(this.m, ut9Var.a);
                            ut9 ut9Var2 = (ut9) objB;
                            if (ut9Var2 != null) {
                                this.n.N(ut9Var2);
                            }
                            arrayList2.add(new k3b(ut9Var, objB));
                        }
                        int size3 = arrayList2.size();
                        for (int i3 = 0; i3 < size3; i3++) {
                            k3b k3bVar = (k3b) arrayList2.get(i3);
                            if (k3bVar.t == null) {
                                if (((y3a) this.n.t).b(((ut9) k3bVar.q).a)) {
                                    ArrayList arrayList4 = new ArrayList(arrayList2.size());
                                    int size4 = arrayList2.size();
                                    for (int i4 = 0; i4 < size4; i4++) {
                                        k3b k3bVar2 = (k3b) arrayList2.get(i4);
                                        if (k3bVar2.t == null) {
                                            pq6 pq6Var = this.n;
                                            st9 st9Var = ((ut9) k3bVar2.q).a;
                                            y3a y3aVar = (y3a) pq6Var.t;
                                            m8a m8aVar = (m8a) f2a.b(y3aVar, st9Var);
                                            if (y3aVar.i()) {
                                                ((y3a) pq6Var.u).a();
                                            }
                                            if (m8aVar != null) {
                                                ut9 ut9VarB = m8aVar.b();
                                                f2a.a(this.p, m8aVar.a(), ut9VarB);
                                                k3bVar2 = new k3b(k3bVar2.q, ut9VarB);
                                            }
                                        }
                                        arrayList4.add(k3bVar2);
                                    }
                                    arrayList2 = arrayList4;
                                    break;
                                }
                            }
                        }
                    }
                    int size5 = arrayList2.size();
                    for (int i5 = 0; i5 < size5; i5++) {
                        if (((k3b) arrayList2.get(i5)).t != null) {
                            int size6 = arrayList2.size();
                            for (int i6 = 0; i6 < size6; i6++) {
                                if (((k3b) arrayList2.get(i6)).t == null) {
                                    ArrayList arrayList5 = new ArrayList(arrayList2.size());
                                    int size7 = arrayList2.size();
                                    for (int i7 = 0; i7 < size7; i7++) {
                                        k3b k3bVar3 = (k3b) arrayList2.get(i7);
                                        ut9 ut9Var3 = k3bVar3.t == null ? (ut9) k3bVar3.q : null;
                                        if (ut9Var3 != null) {
                                            arrayList5.add(ut9Var3);
                                        }
                                    }
                                    synchronized (this.d) {
                                        vl2.x0(this.l, arrayList5);
                                    }
                                    ArrayList arrayList6 = new ArrayList(arrayList2.size());
                                    int size8 = arrayList2.size();
                                    for (int i8 = 0; i8 < size8; i8++) {
                                        Object obj2 = arrayList2.get(i8);
                                        if (((k3b) obj2).t != null) {
                                            arrayList6.add(obj2);
                                        }
                                    }
                                    arrayList2 = arrayList6;
                                    break;
                                }
                            }
                            break;
                        }
                    }
                    r13Var2.u(arrayList2);
                    syf.q(syfVarJ);
                    z(d4aVarC);
                } catch (Throwable th) {
                    syf.q(syfVarJ);
                    throw th;
                }
            } catch (Throwable th2) {
                z(d4aVarC);
                throw th2;
            }
        }
        return ql2.y1(map.keySet());
    }

    public final r13 O(r13 r13Var, z3a z3aVar) {
        z3a z3aVar2;
        d4a d4aVarC;
        if (!r13Var.O.G && !r13Var.x() && ((z3aVar2 = this.r) == null || !z3aVar2.c(r13Var))) {
            pn6 pn6Var = new pn6(r13Var, (byte) 27);
            i2b i2bVar = new i2b(r13Var, z3aVar, (byte) 4);
            syf syfVarH = xyf.h();
            d4a d4aVar = syfVarH instanceof d4a ? (d4a) syfVarH : null;
            if (d4aVar == null || (d4aVarC = d4aVar.C(pn6Var, i2bVar)) == null) {
                ds.r("Cannot create a mutable snapshot of a read-only snapshot");
            } else {
                try {
                    syf syfVarJ = d4aVarC.j();
                    if (z3aVar != null) {
                        try {
                            if (z3aVar.h()) {
                                f6a f6aVar = new f6a((Object) z3aVar, (Object) r13Var, (byte) 6);
                                uu5 uu5Var = r13Var.O;
                                if (uu5Var.G) {
                                    g13.a("Preparing a composition while composing is not supported");
                                }
                                uu5Var.G = true;
                                try {
                                    f6aVar.b();
                                    uu5Var.G = false;
                                } catch (Throwable th) {
                                    uu5Var.G = false;
                                    throw th;
                                }
                            }
                        } catch (Throwable th2) {
                            syf.q(syfVarJ);
                            throw th2;
                        }
                    }
                    boolean z = r13Var.z();
                    syf.q(syfVarJ);
                    z(d4aVarC);
                    if (z) {
                        return r13Var;
                    }
                } catch (Throwable th3) {
                    z(d4aVarC);
                    throw th3;
                }
            }
        }
        return null;
    }

    public final void P(Throwable th, r13 r13Var) throws Throwable {
        l13 l13Var;
        if (!((Boolean) B.get()).booleanValue() || (th instanceof l03)) {
            synchronized (this.d) {
                sqh.y("Error was captured in composition.", th);
                i0d i0dVar = (i0d) this.t.getValue();
                if (i0dVar != null) {
                    throw i0dVar.a();
                }
                n5g n5gVar = this.t;
                i0d i0dVar2 = new i0d(th);
                n5gVar.getClass();
                n5gVar.n(null, i0dVar2);
            }
            throw th;
        }
        synchronized (this.d) {
            sqh.y("Error was captured in composition while live edit was enabled.", th);
            this.k.clear();
            this.j.i();
            this.i = new z3a();
            this.l.clear();
            this.m.a();
            this.o.a();
            n5g n5gVar2 = this.t;
            i0d i0dVar3 = new i0d(th);
            n5gVar2.getClass();
            n5gVar2.n(null, i0dVar3);
            if (r13Var != null) {
                while (r13Var != null) {
                    R(r13Var);
                    if (!(r13Var instanceof r13)) {
                        r13Var = null;
                    }
                    k13 k13VarI = (r13Var == null || (l13Var = r13Var.q) == null) ? null : l13Var.i();
                    r13Var = k13VarI instanceof r13 ? (r13) k13VarI : null;
                }
            }
            if (D() != null) {
                g13.a("expected to go to inactive state due to composition error");
            }
        }
    }

    public final boolean Q() {
        boolean zF;
        synchronized (this.d) {
            if (this.i.g()) {
                return F();
            }
            List listJ = J();
            fod fodVar = new fod(this.i);
            this.i = new z3a();
            try {
                int size = listJ.size();
                for (int i = 0; i < size; i++) {
                    ((r13) listJ.get(i)).A(fodVar);
                    if (((j0d) this.v.getValue()).compareTo(j0d.t) <= 0) {
                        break;
                    }
                }
                synchronized (this.d) {
                    if (D() != null) {
                        throw new IllegalStateException("called outside of runRecomposeAndApplyChanges");
                    }
                    zF = F();
                }
                return zF;
            } catch (Throwable th) {
                synchronized (this.d) {
                    z3a z3aVar = this.i;
                    int i2 = z3aVar.d;
                    Iterator<E> it = fodVar.iterator();
                    while (it.hasNext()) {
                        z3aVar.k(it.next());
                    }
                    throw th;
                }
            }
        }
    }

    public final void R(r13 r13Var) {
        ArrayList arrayList = this.q;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.q = arrayList;
        }
        if (!arrayList.contains(r13Var)) {
            arrayList.add(r13Var);
        }
        if (this.g.remove(r13Var)) {
            this.h = null;
        }
    }

    public final Object S(ojg ojgVar) {
        o0d o0dVar = new o0d(this, null);
        yb3 yb3Var = ojgVar.t;
        yb3Var.getClass();
        Object objT = i53.T(this.b, new m0d(this, o0dVar, rn3.B(yb3Var), null), ojgVar);
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        if (objT != jc3Var) {
            objT = woiVar;
        }
        return objT == jc3Var ? objT : woiVar;
    }

    @Override // defpackage.l13
    public final void a(r13 r13Var, ut5 ut5Var) throws Throwable {
        j0d j0dVar;
        boolean zContains;
        d4a d4aVarC;
        boolean z = r13Var.O.G;
        synchronized (this.d) {
            j0d j0dVar2 = (j0d) this.v.getValue();
            j0dVar = j0d.t;
            zContains = j0dVar2.compareTo(j0dVar) > 0 ? true ^ J().contains(r13Var) : true;
        }
        try {
            pn6 pn6Var = new pn6(r13Var, (byte) 27);
            i2b i2bVar = new i2b(r13Var, null, (byte) 4);
            syf syfVarH = xyf.h();
            d4a d4aVar = syfVarH instanceof d4a ? (d4a) syfVarH : null;
            if (d4aVar == null || (d4aVarC = d4aVar.C(pn6Var, i2bVar)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of a read-only snapshot");
            }
            try {
                syf syfVarJ = d4aVarC.j();
                try {
                    r13Var.n(ut5Var);
                    syf.q(syfVarJ);
                    z(d4aVarC);
                    synchronized (this.d) {
                        if (((j0d) this.v.getValue()).compareTo(j0dVar) > 0 && !J().contains(r13Var)) {
                            this.g.add(r13Var);
                            this.h = null;
                        }
                    }
                    if (!z) {
                        xyf.h().m();
                    }
                    try {
                        L(r13Var);
                        try {
                            r13Var.h();
                            r13Var.j();
                            if (z) {
                                return;
                            }
                            xyf.h().m();
                        } catch (Throwable th) {
                            P(th, null);
                        }
                    } catch (Throwable th2) {
                        P(th2, r13Var);
                    }
                } catch (Throwable th3) {
                    syf.q(syfVarJ);
                    throw th3;
                }
            } catch (Throwable th4) {
                z(d4aVarC);
                throw th4;
            }
        } catch (Throwable th5) {
            if (zContains) {
                synchronized (this.d) {
                }
            }
            P(th5, r13Var);
        }
    }

    @Override // defpackage.l13
    public final z3a b(r13 r13Var, nre nreVar, ut5 ut5Var) {
        fsc fscVar = this.w;
        try {
            nre nreVar2 = r13Var.I;
            r13Var.I = nreVar;
            try {
                a(r13Var, ut5Var);
                z3a z3aVar = (z3a) fscVar.get();
                if (z3aVar == null) {
                    z3aVar = eod.a;
                    z3aVar.getClass();
                }
                r13Var.I = nreVar2;
                fscVar.s(null);
                return z3aVar;
            } catch (Throwable th) {
                r13Var.I = nreVar2;
                throw th;
            }
        } catch (Throwable th2) {
            fscVar.s(null);
            throw th2;
        }
    }

    @Override // defpackage.l13
    public final void c(ut9 ut9Var) {
        ey1 ey1VarD;
        synchronized (this.d) {
            f2a.a(this.m, ut9Var.a, ut9Var);
            if (ut9Var.h != null) {
                C(this, ut9Var, ut9Var);
            }
            ey1VarD = D();
        }
        if (ey1VarD != null) {
            ((fy1) ey1VarD).f(woi.a);
        }
    }

    @Override // defpackage.l13
    public final yb3 k() {
        return this.y;
    }

    @Override // defpackage.l13
    public final void m(ut9 ut9Var) {
        ey1 ey1VarD;
        synchronized (this.d) {
            this.l.add(ut9Var);
            ey1VarD = D();
        }
        if (ey1VarD != null) {
            ((fy1) ey1VarD).f(woi.a);
        }
    }

    @Override // defpackage.l13
    public final void n(r13 r13Var) {
        ey1 ey1VarD;
        synchronized (this.d) {
            if (this.j.j(r13Var)) {
                ey1VarD = null;
            } else {
                this.j.b(r13Var);
                ey1VarD = D();
            }
        }
        if (ey1VarD != null) {
            ((fy1) ey1VarD).f(woi.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0087 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0089 A[LOOP:0: B:16:0x004c->B:26:0x0089, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:35:0x008c A[EDGE_INSN: B:35:0x008c->B:27:0x008c BREAK  A[LOOP:0: B:16:0x004c->B:26:0x0089], SYNTHETIC] */
    @Override // defpackage.l13
    public final void o(ut9 ut9Var, tt9 tt9Var, dd0 dd0Var) {
        p3a p3aVar;
        synchronized (this.d) {
            this.o.m(ut9Var, tt9Var);
            Object objG = this.p.g(ut9Var);
            if (objG == null) {
                p3aVar = rka.b;
                p3aVar.getClass();
            } else if (objG instanceof p3a) {
                p3aVar = (p3a) objG;
            } else {
                Object[] objArr = rka.a;
                p3a p3aVar2 = new p3a(1);
                p3aVar2.b(objG);
                p3aVar = p3aVar2;
            }
            if (p3aVar.k()) {
                y3a y3aVarF = tt9Var.a().f(dd0Var, p3aVar);
                Object[] objArr2 = y3aVarF.b;
                Object[] objArr3 = y3aVarF.c;
                long[] jArr = y3aVarF.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i = 0;
                    while (true) {
                        long j = jArr[i];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i != length) {
                                break;
                                break;
                            }
                            i++;
                        } else {
                            int i2 = 8 - ((~(i - length)) >>> 31);
                            for (int i3 = 0; i3 < i2; i3++) {
                                if ((255 & j) < 128) {
                                    int i4 = (i << 3) + i3;
                                    Object obj = objArr2[i4];
                                    this.o.m((ut9) obj, (tt9) objArr3[i4]);
                                }
                                j >>= 8;
                            }
                            if (i2 != 8) {
                                break;
                            } else if (i != length) {
                                break;
                            } else {
                                i++;
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // defpackage.l13
    public final tt9 p(ut9 ut9Var) {
        tt9 tt9Var;
        synchronized (this.d) {
            tt9Var = (tt9) this.o.k(ut9Var);
        }
        return tt9Var;
    }

    @Override // defpackage.l13
    public final z3a q(r13 r13Var, nre nreVar, z3a z3aVar) {
        fsc fscVar = this.w;
        try {
            Q();
            r13Var.A(new fod(z3aVar));
            nre nreVar2 = r13Var.I;
            r13Var.I = nreVar;
            try {
                r13 r13VarO = O(r13Var, null);
                if (r13VarO != null) {
                    L(r13Var);
                    r13VarO.h();
                    r13VarO.j();
                }
                z3a z3aVar2 = (z3a) fscVar.get();
                if (z3aVar2 == null) {
                    z3aVar2 = eod.a;
                    z3aVar2.getClass();
                }
                r13Var.I = nreVar2;
                fscVar.s(null);
                return z3aVar2;
            } catch (Throwable th) {
                r13Var.I = nreVar2;
                throw th;
            }
        } catch (Throwable th2) {
            fscVar.s(null);
            throw th2;
        }
    }

    @Override // defpackage.l13
    public final void t(f0d f0dVar) {
        fsc fscVar = this.w;
        z3a z3aVar = (z3a) fscVar.get();
        if (z3aVar == null) {
            z3a z3aVar2 = eod.a;
            z3aVar = new z3a();
            fscVar.s(z3aVar);
        }
        z3aVar.a(f0dVar);
    }

    @Override // defpackage.l13
    public final void u(r13 r13Var) {
        synchronized (this.d) {
            z3a z3aVar = this.r;
            if (z3aVar == null) {
                z3a z3aVar2 = eod.a;
                z3aVar = new z3a();
                this.r = z3aVar;
            }
            z3aVar.a(r13Var);
        }
    }

    @Override // defpackage.l13
    public final hy1 v(qs7 qs7Var) {
        ai2 ai2Var = this.c;
        return ((bm2) ai2Var.u).c(new rba(qs7Var), (f6a) ai2Var.v);
    }

    @Override // defpackage.l13
    public final void y(r13 r13Var) {
        synchronized (this.d) {
            if (this.g.remove(r13Var)) {
                this.h = null;
            }
            this.j.l(r13Var);
            this.k.remove(r13Var);
        }
    }
}
