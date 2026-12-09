package defpackage;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class pzf {
    public final gt5 a;
    public boolean c;
    public bh h;
    public ozf i;
    public final AtomicReference b = new AtomicReference(null);
    public final m0 d = new m0(this, 12);
    public final iqd e = new iqd((Object) this, (byte) 10);
    public final h4a f = new h4a(0, new ozf[16]);
    public final Object g = new Object();
    public long j = -1;

    public pzf(gt5 gt5Var) {
        this.a = gt5Var;
    }

    public final void a() {
        synchronized (this.g) {
            h4a h4aVar = this.f;
            Object[] objArr = h4aVar.q;
            int i = h4aVar.u;
            for (int i2 = 0; i2 < i; i2++) {
                ozf ozfVar = (ozf) objArr[i2];
                ozfVar.c().a();
                ozfVar.a().a();
                ozfVar.n.a();
                ozfVar.p.a();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0072 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x0074 A[Catch: all -> 0x00a1, LOOP:1: B:12:0x002d->B:24:0x0074, LOOP_END, TryCatch #0 {, blocks: (B:4:0x0007, B:5:0x000d, B:7:0x0011, B:9:0x0021, B:12:0x002d, B:14:0x0041, B:16:0x004f, B:18:0x0059, B:20:0x0069, B:26:0x0079, B:31:0x0086, B:34:0x0093, B:33:0x008b, B:24:0x0074, B:35:0x0097), top: B:41:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0078  */
    /* JADX WARN: Code duplicated, block: B:48:0x0079 A[EDGE_INSN: B:48:0x0079->B:26:0x0079 BREAK  A[LOOP:1: B:12:0x002d->B:24:0x0074], SYNTHETIC] */
    public final void b(Object obj) {
        int i;
        synchronized (this.g) {
            h4a h4aVar = this.f;
            int i2 = h4aVar.u;
            int i3 = 0;
            int i4 = 0;
            while (true) {
                Object[] objArr = h4aVar.q;
                if (i3 < i2) {
                    ozf ozfVar = (ozf) objArr[i3];
                    l3a l3aVar = (l3a) ozfVar.a().k(obj);
                    if (l3aVar != null) {
                        Object[] objArr2 = l3aVar.b;
                        int[] iArr = l3aVar.c;
                        long[] jArr = l3aVar.a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i5 = 0;
                            while (true) {
                                long j = jArr[i5];
                                i = i3;
                                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i6 = 8 - ((~(i5 - length)) >>> 31);
                                    for (int i7 = 0; i7 < i6; i7++) {
                                        if ((j & 255) < 128) {
                                            int i8 = (i5 << 3) + i7;
                                            Object obj2 = objArr2[i8];
                                            int i9 = iArr[i8];
                                            ozfVar.f(obj, obj2);
                                        }
                                        j >>= 8;
                                    }
                                    if (i6 != 8) {
                                        break;
                                    }
                                    if (i5 != length) {
                                        break;
                                    }
                                    i5++;
                                    i3 = i;
                                } else if (i5 != length) {
                                    break;
                                    break;
                                } else {
                                    i5++;
                                    i3 = i;
                                }
                            }
                        } else {
                            i = i3;
                        }
                    } else {
                        i = i3;
                    }
                    if (!(ozfVar.a().e != 0)) {
                        i4++;
                    } else if (i4 > 0) {
                        Object[] objArr3 = h4aVar.q;
                        objArr3[i - i4] = objArr3[i];
                    }
                    i3 = i + 1;
                } else {
                    int i10 = i2 - i4;
                    Arrays.fill(objArr, i10, i2, (Object) null);
                    h4aVar.u = i10;
                }
            }
        }
    }

    public final boolean c() {
        boolean z;
        Set set;
        Set set2;
        synchronized (this.g) {
            z = this.c;
        }
        if (z) {
            return false;
        }
        boolean z2 = false;
        while (true) {
            AtomicReference atomicReference = this.b;
            while (true) {
                Object obj = atomicReference.get();
                set = null;
                Object obj2 = null;
                Object objSubList = null;
                if (obj == null) {
                    break;
                }
                if (obj instanceof Set) {
                    set2 = (Set) obj;
                } else {
                    if (!(obj instanceof List)) {
                        throw tb2.f("Unexpected notification");
                    }
                    List list = (List) obj;
                    Set set3 = (Set) list.get(0);
                    if (list.size() == 2) {
                        objSubList = list.get(1);
                    } else if (list.size() > 2) {
                        objSubList = list.subList(1, list.size());
                    }
                    set2 = set3;
                    obj2 = objSubList;
                }
                do {
                    if (atomicReference.compareAndSet(obj, obj2)) {
                        set = set2;
                        break;
                    }
                } while (atomicReference.get() == obj);
            }
            if (set == null) {
                return z2;
            }
            synchronized (this.g) {
                h4a h4aVar = this.f;
                Object[] objArr = h4aVar.q;
                int i = h4aVar.u;
                for (int i2 = 0; i2 < i; i2++) {
                    z2 = ((ozf) objArr[i2]).d(set) || z2;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:120:0x01fb A[Catch: all -> 0x0201, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0201, blocks: (B:120:0x01fb, B:89:0x01c8), top: B:129:0x0079 }] */
    /* JADX WARN: Code duplicated, block: B:142:0x0156 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:152:0x01bf A[EDGE_INSN: B:152:0x01bf->B:86:0x01bf BREAK  A[LOOP:1: B:66:0x015f->B:82:0x01b4], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:153:0x01bf A[EDGE_INSN: B:153:0x01bf->B:86:0x01bf BREAK  A[LOOP:1: B:66:0x015f->B:82:0x01b4], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:156:0x01a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x015d  */
    /* JADX WARN: Code duplicated, block: B:69:0x0174  */
    /* JADX WARN: Code duplicated, block: B:71:0x0182  */
    /* JADX WARN: Code duplicated, block: B:73:0x018c  */
    /* JADX WARN: Code duplicated, block: B:76:0x019e A[Catch: all -> 0x01d0, TryCatch #4 {all -> 0x01d0, blocks: (B:74:0x0194, B:76:0x019e, B:78:0x01a9, B:86:0x01bf, B:82:0x01b4), top: B:135:0x0194 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:81:0x01b2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x01b4 A[Catch: all -> 0x01d0, LOOP:1: B:66:0x015f->B:82:0x01b4, LOOP_END, TryCatch #4 {all -> 0x01d0, blocks: (B:74:0x0194, B:76:0x019e, B:78:0x01a9, B:86:0x01bf, B:82:0x01b4), top: B:135:0x0194 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:89:0x01c8 A[Catch: all -> 0x0201, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0201, blocks: (B:120:0x01fb, B:89:0x01c8), top: B:129:0x0079 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1, types: [ozf] */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void d(Object obj, gt5 gt5Var, et5 et5Var) {
        long j;
        ozf ozfVar;
        long j2;
        int i;
        syf ihiVar;
        Object obj2;
        int i2;
        l3a l3aVar;
        long j3;
        long[] jArr;
        int length;
        int i3;
        long j4;
        int i4;
        int i5;
        int i6;
        long j5;
        int i7;
        Object obj3;
        long jZ = bn1.z();
        synchronized (this.g) {
            h4a h4aVar = this.f;
            ozf ozfVar2 = this.i;
            Object obj4 = null;
            gt5 gt5Var2 = ozfVar2 != null ? ozfVar2.a : null;
            j = ozfVar2;
            if (gt5Var2 != gt5Var) {
                Object[] objArr = h4aVar.q;
                int i8 = h4aVar.u;
                for (int i9 = 0; i9 < i8; i9++) {
                    Object obj5 = objArr[i9];
                    if (((ozf) obj5).a == gt5Var) {
                        obj4 = obj5;
                        break;
                    }
                }
                ozf ozfVar3 = (ozf) obj4;
                j = ozfVar3;
                if (ozfVar3 == null) {
                    gt5Var.getClass();
                    bki.h(1, gt5Var);
                    ozf ozfVar4 = new ozf(gt5Var);
                    h4aVar.b(ozfVar4);
                    j = ozfVar4;
                }
            }
            ozfVar = this.i;
            j2 = this.j;
        }
        if (j2 != -1 && j2 != jZ) {
            String name = Thread.currentThread().getName();
            StringBuilder sbU = bjb.u(j2, "Detected multithreaded access to SnapshotStateObserver: previousThreadId=", "), currentThread={id=");
            sbU.append(jZ);
            sbU.append(", name=");
            sbU.append(name);
            sbU.append("}. Note that observation on multiple threads in layout/draw is not supported. Make sure your measure/layout/draw for each Owner (AndroidComposeView) is executed on the same thread.");
            gpb.a(sbU.toString());
        }
        try {
            try {
                synchronized (this.g) {
                    try {
                        this.i = j;
                        this.j = jZ;
                    } catch (Throwable th) {
                        th = th;
                    }
                }
                iqd iqdVar = this.e;
                Object obj6 = j.b;
                l3a l3aVar2 = j.c;
                int i10 = j.d;
                j.b = obj;
                j.c = (l3a) j.a().g(obj);
                if (j.d == -1) {
                    j.d = Long.hashCode(xyf.h().g());
                }
                nzf nzfVar = j.j;
                h4a h4aVarA = g07.a();
                h4aVarA.b(nzfVar);
                try {
                    if (iqdVar != null) {
                        syf syfVar = (syf) xyf.b.get();
                        if ((syfVar instanceof ihi) && ((ihi) syfVar).t == bn1.z()) {
                            gt5 gt5Var3 = ((ihi) syfVar).r;
                            gt5 gt5Var4 = ((ihi) syfVar).s;
                            try {
                                ((ihi) syfVar).r = xyf.i(iqdVar, gt5Var3, true);
                                ((ihi) syfVar).s = gt5Var4;
                                et5Var.b();
                                ((ihi) syfVar).r = gt5Var3;
                                ((ihi) syfVar).s = gt5Var4;
                            } catch (Throwable th2) {
                                ((ihi) syfVar).r = gt5Var3;
                                ((ihi) syfVar).s = gt5Var4;
                                throw th2;
                            }
                        } else {
                            if (syfVar == null || (syfVar instanceof d4a)) {
                                ihi ihiVar2 = (ihi) xyf.c.r();
                                if (ihiVar2 != null) {
                                    i = 0;
                                    ihiVar2.E((d4a) syfVar, iqdVar, true, false);
                                    ihiVar = ihiVar2;
                                } else {
                                    i = 0;
                                    ihiVar = new ihi((d4a) syfVar, iqdVar, null, true, false);
                                }
                            } else {
                                i = 0;
                                ihiVar = syfVar.u(iqdVar);
                            }
                            syf syfVar2 = ihiVar;
                            try {
                                syf syfVarJ = syfVar2.j();
                                try {
                                    et5Var.b();
                                    syf.q(syfVarJ);
                                    syfVar2.c();
                                } catch (Throwable th3) {
                                    try {
                                        syf.q(syfVarJ);
                                        throw th3;
                                    } catch (Throwable th4) {
                                        th = th4;
                                        try {
                                            syfVar2.c();
                                            throw th;
                                        } catch (Throwable th5) {
                                            th = th5;
                                            h4aVarA.m(h4aVarA.u - 1);
                                            throw th;
                                        }
                                    }
                                }
                            } catch (Throwable th6) {
                                th = th6;
                            }
                        }
                        h4aVarA.m(h4aVarA.u - 1);
                        obj2 = j.b;
                        obj2.getClass();
                        i2 = j.d;
                        l3aVar = j.c;
                        if (l3aVar != null) {
                            try {
                                jArr = l3aVar.a;
                                length = jArr.length - 2;
                                if (length >= 0) {
                                    i3 = i;
                                    while (true) {
                                        j4 = jArr[i3];
                                        j3 = j2;
                                        if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            i4 = 8 - ((~(i3 - length)) >>> 31);
                                            i5 = 0;
                                            while (i5 < i4) {
                                                if ((j4 & 255) < 128) {
                                                    i6 = i5;
                                                    i7 = (i3 << 3) + i6;
                                                    j5 = j4;
                                                    try {
                                                        obj3 = l3aVar.b[i7];
                                                        if (l3aVar.c[i7] != i2) {
                                                            j.f(obj2, obj3);
                                                            l3aVar.f(i7);
                                                        }
                                                    } catch (Throwable th7) {
                                                        th = th7;
                                                        j = j3;
                                                        synchronized (this.g) {
                                                            this.i = ozfVar;
                                                            this.j = j;
                                                        }
                                                        throw th;
                                                    }
                                                } else {
                                                    i6 = i5;
                                                    j5 = j4;
                                                }
                                                j4 = j5 >> 8;
                                                i5 = i6 + 1;
                                            }
                                            if (i4 == 8) {
                                                break;
                                            }
                                            if (i3 != length) {
                                                break;
                                            }
                                            i3++;
                                            j2 = j3;
                                        } else if (i3 != length) {
                                            break;
                                            break;
                                        } else {
                                            i3++;
                                            j2 = j3;
                                        }
                                    }
                                } else {
                                    j3 = j2;
                                }
                            } catch (Throwable th8) {
                                th = th8;
                                j3 = j2;
                                j = j3;
                                synchronized (this.g) {
                                    this.i = ozfVar;
                                    this.j = j;
                                    throw th;
                                }
                            }
                        } else {
                            j3 = j2;
                        }
                        j.b = obj6;
                        j.c = l3aVar2;
                        j.d = i10;
                        synchronized (this.g) {
                            this.i = ozfVar;
                            this.j = j3;
                        }
                    }
                    et5Var.b();
                    i = 0;
                    h4aVarA.m(h4aVarA.u - 1);
                    obj2 = j.b;
                    obj2.getClass();
                    i2 = j.d;
                    l3aVar = j.c;
                    if (l3aVar != null) {
                        jArr = l3aVar.a;
                        length = jArr.length - 2;
                        if (length >= 0) {
                            i3 = i;
                            while (true) {
                                j4 = jArr[i3];
                                j3 = j2;
                                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    i4 = 8 - ((~(i3 - length)) >>> 31);
                                    i5 = 0;
                                    while (i5 < i4) {
                                        if ((j4 & 255) < 128) {
                                            i6 = i5;
                                            i7 = (i3 << 3) + i6;
                                            j5 = j4;
                                            obj3 = l3aVar.b[i7];
                                            if (l3aVar.c[i7] != i2) {
                                                j.f(obj2, obj3);
                                                l3aVar.f(i7);
                                            }
                                        } else {
                                            i6 = i5;
                                            j5 = j4;
                                        }
                                        j4 = j5 >> 8;
                                        i5 = i6 + 1;
                                    }
                                    if (i4 == 8) {
                                        break;
                                        break;
                                    } else if (i3 != length) {
                                        break;
                                        break;
                                    } else {
                                        i3++;
                                        j2 = j3;
                                    }
                                } else if (i3 != length) {
                                    break;
                                    break;
                                } else {
                                    i3++;
                                    j2 = j3;
                                }
                            }
                        } else {
                            j3 = j2;
                        }
                    } else {
                        j3 = j2;
                    }
                    j.b = obj6;
                    j.c = l3aVar2;
                    j.d = i10;
                    synchronized (this.g) {
                        this.i = ozfVar;
                        this.j = j3;
                    }
                } catch (Throwable th9) {
                    th = th9;
                }
            } catch (Throwable th10) {
                throw th10;
            }
        } catch (Throwable th11) {
            th = th11;
            j = j2;
        }
    }

    public final void e() {
        m0 m0Var = this.d;
        xyf.b(xyf.a);
        synchronized (xyf.d) {
            xyf.i = ql2.g1(xyf.i, m0Var);
        }
        this.h = new bh(m0Var, (byte) 9);
    }

    public final void f() {
        bh bhVar = this.h;
        if (bhVar != null) {
            bhVar.d();
        }
    }
}
